package com.example.examplemod.skilltree.heavymelee;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.data.ModAttachments;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

import java.util.function.Predicate;

@EventBusSubscriber(modid = ExampleMod.MODID)
public class AxeSmashHandler {
    public static final float SMASH_ATTACK_FALL_THRESHOLD = 1.5F;
    public static final float SMASH_ATTACK_KNOCKBACK_RADIUS = 3.5F;
    private static final float SMASH_ATTACK_KNOCKBACK_POWER = 0.7F;
    public static final String SKILL = "Cleaving";

    public static boolean isActive(Player p) {
        return p.getMainHandItem().is(ItemTags.AXES) &&
                p.getData(ModAttachments.SKILLS).unlocked().contains(SKILL);
    }

    @SubscribeEvent
    public static void onDamage(LivingDamageEvent.Pre event) {
        if(!(event.getSource().getEntity() instanceof Player)) return;
        else if(!isActive((Player)event.getSource().getEntity())) return;

        Entity victim = event.getEntity();
        Player p = (Player)event.getSource().getEntity();
        ServerLevel level = (ServerLevel)p.level();
        if(canSmashAttack(p)) {
            float bonus = getAtkDmgBonus(victim, event.getSource());
            event.setNewDamage(event.getNewDamage() + bonus);

            p.fallDistance /= 2;

            if(victim.onGround()) {
                if(p instanceof ServerPlayer player) player.setSpawnExtraParticlesOnFall(true);
                SoundEvent sound = SoundEvents.MACE_SMASH_GROUND;
                level.playSound(null, p.getX(), p.getY(), p.getZ(), sound, p.getSoundSource(), 1.0F, 1.0F);
            } else {
                level.playSound(null, p.getX(), p.getY(), p.getZ(), SoundEvents.MACE_SMASH_AIR, p.getSoundSource(), 1.0F, 1.0F);
            }
        }

        kb(level, p, victim);
    }

    public static boolean canSmashAttack(final LivingEntity attacker) {
        return attacker.fallDistance > SMASH_ATTACK_FALL_THRESHOLD && !attacker.isFallFlying();
    }

    public static float getAtkDmgBonus(final Entity victim, final DamageSource dmgsrc) {
        if(dmgsrc.getDirectEntity() instanceof LivingEntity attacker) {
            if(!canSmashAttack(attacker)) return 0;

            double fallBreakpoint1 = 3.0;
            double fallBreakpoint2 = 8.0;
            double fallDistance = attacker.fallDistance;
            double damage;

            if(fallDistance <= fallBreakpoint1) {
                damage = 2.0 * fallDistance;
            } else if(fallDistance <= fallBreakpoint2) {
                damage = 6.0 + (fallDistance - 3.0);
            } else {
                damage = 11.0;
            }
            return (float)damage;
        } else {
            return 0;
        }
    }

    private static void kb(final Level level, final Entity attacker, final Entity entity) {
        level.levelEvent(2013, entity.getOnPos(), 750);
        level.getEntitiesOfClass(LivingEntity.class, entity.getBoundingBox().inflate(SMASH_ATTACK_KNOCKBACK_RADIUS),
                kbPredicate(attacker, entity)).forEach(nearby -> {
                    Vec3 direction = nearby.position().subtract(entity.position());
                    double kbPow = getKnockbackPower(attacker, nearby, direction);
                    Vec3 kbVec = direction.normalize().scale(kbPow);
                    if(kbPow > 0.0) {
                        nearby.push(kbVec.x, SMASH_ATTACK_KNOCKBACK_POWER, kbVec.z);
                        if(nearby instanceof ServerPlayer otherPlayer) {
                            otherPlayer.connection.send(new ClientboundSetEntityMotionPacket(otherPlayer));
                        }
                    }
        });
    }

    private static Predicate<LivingEntity> kbPredicate(final Entity atk, final Entity entity) {
        return nearby -> {
            boolean notSpectator = !nearby.isSpectator();
            boolean notPlayer = nearby != atk && nearby != entity;
            boolean notAlliedToPlayer = !atk.isAlliedTo(nearby);
            boolean notTamedByPlayer = !(
                    nearby instanceof TamableAnimal animal && entity instanceof LivingEntity livingAttacker && animal.isTame() && animal.isOwnedBy(livingAttacker)
                    );
            boolean notArmorStand = !(nearby instanceof ArmorStand armorStand && armorStand.isMarker());
            boolean withinRange = entity.distanceToSqr(nearby) <= Math.pow(3.5, 2.0);
            boolean notFlyingInCreative = !(nearby instanceof Player player && player.isCreative() && player.getAbilities().flying);
            return notSpectator && notPlayer && notAlliedToPlayer && notTamedByPlayer && notArmorStand && withinRange && notFlyingInCreative;
        };
    }

    private static double getKnockbackPower(final Entity attacker, final LivingEntity nearby, final Vec3 direction) {
        return (SMASH_ATTACK_KNOCKBACK_RADIUS - direction.length()) * SMASH_ATTACK_KNOCKBACK_POWER * (attacker.fallDistance > 5.0 ? 2 : 1) * (1.0 - nearby.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
    }
}
