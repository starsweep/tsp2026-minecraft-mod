package com.example.examplemod.skilltree.lightmelee;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.data.ModAttachments;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@EventBusSubscriber(modid = ExampleMod.MODID)
public final class DualWield {
    public static final String SKILL = "Dual Wielding";
    public static final float DAMAGE_MULT = 0.65f;
    public static final float MIN_SWING = 0.5f;   // swings below this charge do nothing

    private static final Map<UUID, Long> LAST_OFFHAND = new HashMap<>();

    public static final ResourceKey<DamageType> OFFHAND_ATTACK = ResourceKey.create(
            Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(ExampleMod.MODID, "offhand_attack"));

    public static boolean isActive(Player p) {
        return p.getData(ModAttachments.SKILLS).unlocked().contains(SKILL)
                && p.getMainHandItem().is(ItemTags.SWORDS)
                && p.getOffhandItem().is(ItemTags.SWORDS);
    }

    private static double weaponDamage(ItemStack s) {
        return s.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY)
                .compute(Attributes.ATTACK_DAMAGE, 0.0, EquipmentSlot.MAINHAND);
    }

    public static void offhandAttack(ServerPlayer p, int targetId) {
        if (!isActive(p) || !(p.level() instanceof ServerLevel level)) return;
        if (!(level.getEntity(targetId) instanceof LivingEntity target) || !target.isAlive() || target == p) return;
        if (target.getBoundingBox().distanceToSqr(p.getEyePosition()) > 5.0 * 5.0) return;  // eye to hitbox

        // separate offhand cooldown
        long now = level.getGameTime();
        double period = 20.0 / p.getAttributeValue(Attributes.ATTACK_SPEED);
        double ticks = now - LAST_OFFHAND.getOrDefault(p.getUUID(), now - 100L);
        float scale = (float) Math.clamp((ticks + 0.5) / period, 0.0, 1.0);
        if (scale < MIN_SWING - 0.05f) return;

        ItemStack main = p.getMainHandItem(), off = p.getOffhandItem();

        float dmg = (float) (p.getAttributeValue(Attributes.ATTACK_DAMAGE)
                - weaponDamage(main) + weaponDamage(off));
        dmg *= 0.2f + scale * scale * 0.8f;

        DamageSource source = new DamageSource(
                level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(OFFHAND_ATTACK), p);
        dmg = EnchantmentHelper.modifyDamage(level, off, target, source, dmg);

        p.swing(InteractionHand.OFF_HAND, SwingAnimation.DEFAULT, true);

        boolean canSweep = scale > 0.9f && p.onGround() && !p.isSprinting() && off.is(ItemTags.SWORDS);

        float hpBefore = target.getHealth();
        target.setInvulnerableTime(0);
        boolean returned = target.hurtServer(level, source, dmg);
        boolean landed = returned || target.getHealth() < hpBefore || target.isDeadOrDying();

        if (landed) {
            if (canSweep) sweep(p, level, target, source);
            off.hurtAndBreak(1, p, EquipmentSlot.OFFHAND);
            LAST_OFFHAND.put(p.getUUID(), now);
        }
    }

    private static void sweep(ServerPlayer p, ServerLevel level, LivingEntity primary, DamageSource source) {
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class,
                primary.getBoundingBox().inflate(1.0, 0.25, 1.0))) {
            if (e == p || e == primary || p.isAlliedTo(e)) continue;
            if (e instanceof ArmorStand a && a.isMarker()) continue;
            if (e instanceof TamableAnimal t && t.isOwnedBy(p)) continue;
            if (p.distanceToSqr(e) >= 9.0) continue;
            e.setInvulnerableTime(0);
            e.hurtServer(level, source, 1.0f);
        }

        level.playSound(null, p.getX(), p.getY(), p.getZ(),
                SoundEvents.PLAYER_ATTACK_SWEEP, p.getSoundSource(), 1.0f, 1.0f);

        float yaw = p.getYRot() * ((float) Math.PI / 180F);
        double dx = -Mth.sin(yaw), dz = Mth.cos(yaw);
        level.sendParticles(ParticleTypes.SWEEP_ATTACK, p.getX() + dx, p.getY(0.5), p.getZ() + dz, 0, dx, 0, dz, 0);
    }

    // damage penalty for dual wield
    @SubscribeEvent
    public static void onIncoming(LivingIncomingDamageEvent e) {
        if (!(e.getSource().getEntity() instanceof Player p) || !isActive(p)) return;

        boolean mainHand = e.getSource().is(DamageTypes.PLAYER_ATTACK);
        boolean offHand = e.getSource().is(OFFHAND_ATTACK);
        if (!mainHand && !offHand) return;

        e.setAmount(e.getAmount() * DAMAGE_MULT);

        if (mainHand && p.getAttackStrengthScale(0.5f) >= MIN_SWING) {
            e.getEntity().setInvulnerableTime(0);
        }
    }

    @SubscribeEvent
    public static void onDamaged(LivingDamageEvent.Post e) {
        if (e.getSource().getEntity() instanceof Player p
                && e.getSource().is(DamageTypes.PLAYER_ATTACK) && isActive(p)) {
            e.getEntity().setInvulnerableTime(0);
        }
    }

    @SubscribeEvent
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent e) {
        LAST_OFFHAND.remove(e.getEntity().getUUID());
    }
}