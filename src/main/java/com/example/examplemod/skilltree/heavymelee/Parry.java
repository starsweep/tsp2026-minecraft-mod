package com.example.examplemod.skilltree.heavymelee;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.data.ModAttachments;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.living.LivingShieldBlockEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@EventBusSubscriber(modid = ExampleMod.MODID)
public final class Parry {
    public static final String SKILL = "Parry";
    public static final long WINDOW_TICKS = 8;
    public static final float RETURN_FRACTION = 0.5f;
    public static final float PARRY_SPEED = 3.0f; // shoot like a bow,  go up for faster

    private record Pending(long tick, float blocked, int damageBefore, UUID attacker, UUID projectile) {}
    private static final Map<UUID, Pending> PENDING = new HashMap<>();

    private static boolean hasSkill(ServerPlayer p) {
        return p.getData(ModAttachments.SKILLS).unlocked().contains(SKILL);
    }

    @SubscribeEvent
    public static void onShieldBlock(LivingShieldBlockEvent e) {
        if (!(e.getEntity() instanceof ServerPlayer p) || !hasSkill(p)) return;

        DamageSource src = e.getDamageSource();
        Entity attacker = src.getEntity();
        Entity direct = src.getDirectEntity();
        UUID projectile = direct instanceof Projectile ? direct.getUUID() : null;

        PENDING.put(p.getUUID(), new Pending(
                p.level().getGameTime(),
                e.getBlockedDamage(),
                p.getUseItem().getDamageValue(),
                attacker != null ? attacker.getUUID() : null,
                projectile));
    }

    @SubscribeEvent
    public static void onRelease(LivingEntityUseItemEvent.Stop e) {
        if (!(e.getEntity() instanceof ServerPlayer p) || !(p.level() instanceof ServerLevel level)) return;

        Pending pend = PENDING.remove(p.getUUID());
        ItemStack shield = e.getItem();
        if (pend == null || !shield.has(DataComponents.BLOCKS_ATTACKS)) return;
        if (level.getGameTime() - pend.tick() > WINDOW_TICKS) return;

        // refund durability
        if (!shield.isEmpty()) {
            shield.setDamageValue(Math.min(shield.getDamageValue(), pend.damageBefore()));
        }

        Entity projectile = pend.projectile() != null ? level.getEntity(pend.projectile()) : null;

        if (projectile instanceof Projectile pr && pr.isAlive()) {
            // reflect projectile
            Vec3 eye = p.getEyePosition();
            Vec3 look = p.getLookAngle();

            pr.setPos(eye.x + look.x * 0.6, eye.y - 0.1 + look.y * 0.6, eye.z + look.z * 0.6);
            pr.setOwner(p);
            pr.shoot(look.x, look.y, look.z, PARRY_SPEED, 0.0f);

            level.sendParticles(ParticleTypes.ELECTRIC_SPARK,
                    pr.getX(), pr.getY(), pr.getZ(), 12, 0.15, 0.15, 0.15, 0.2);

        } else if (pend.attacker() != null
                && level.getEntity(pend.attacker()) instanceof LivingEntity target && target.isAlive()) {
            // counterattack melee
            target.hurtServer(level, p.damageSources().playerAttack(p), pend.blocked() * RETURN_FRACTION);

            Vec3 toward = target.position().subtract(p.position()).multiply(1, 0, 1).normalize();
            level.sendParticles(ParticleTypes.SWEEP_ATTACK,
                    p.getX() + toward.x * 1.2, p.getY(0.5), p.getZ() + toward.z * 1.2,
                    0, toward.x, 0, toward.z, 0);
        }

        level.playSound(null, p.getX(), p.getY(), p.getZ(),
                SoundEvents.SHIELD_BLOCK, p.getSoundSource(), 1.0f, 1.6f);
    }

    @SubscribeEvent
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent e) {
        PENDING.remove(e.getEntity().getUUID());
    }
}