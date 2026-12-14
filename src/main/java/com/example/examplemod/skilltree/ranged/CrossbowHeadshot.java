package com.example.examplemod.skilltree.ranged;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.data.ModAttachments;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber(modid = ExampleMod.MODID)
public final class CrossbowHeadshot {
    public static final String SKILL = "Crossbow Fluency";
    public static final float HEADSHOT_MULT = 1.5f;
    public static final double HEAD_FRACTION = 0.78;
    private static final TagKey<EntityType<?>> NO_HEADSHOT =
            TagKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(ExampleMod.MODID, "no_headshots"));

    @SubscribeEvent
    public static void onIncoming(LivingIncomingDamageEvent e) {
        LivingEntity target = e.getEntity();
        if (BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(target.getType()).is(NO_HEADSHOT)) return;
        if (target.level().isClientSide()) return;
        if (!(e.getSource().getDirectEntity() instanceof AbstractArrow arrow)) return;
        if (!(arrow.getOwner() instanceof ServerPlayer shooter)) return;
        if (!shooter.getData(ModAttachments.SKILLS).unlocked().contains(SKILL)) return;

        ItemStack weapon = arrow.getWeaponItem();
        if (weapon == null || !weapon.is(Items.CROSSBOW)) return;

        double headLine = target.getY() + target.getBbHeight() * HEAD_FRACTION;
        if (arrow.getY() < headLine) return;

        e.setAmount(e.getAmount() * HEADSHOT_MULT);

        if (target.level() instanceof ServerLevel level) {
            level.sendParticles(ParticleTypes.CRIT, arrow.getX(), arrow.getY(), arrow.getZ(),
                    10, 0.2, 0.2, 0.2, 0.3);
            level.playSound(null, shooter.getX(), shooter.getY(), shooter.getZ(),
                    SoundEvents.ARROW_HIT_PLAYER, shooter.getSoundSource(), 1.0f, 1.2f);
        }
    }
}