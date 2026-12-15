package com.example.examplemod.skilltree;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.data.ModAttachments;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.ArrowLooseEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;
import net.neoforged.neoforge.event.entity.player.PlayerXpEvent;

@EventBusSubscriber(modid = ExampleMod.MODID)
public class SkillEffects {
    private static final float CHANCE = 0.05f;

    private static boolean has(Player p, String id) {
        return p.getData(ModAttachments.SKILLS).unlocked().contains(id);
    }

    private static boolean roll(Player p) {
        return p.getRandom().nextFloat() < CHANCE;
    }

    // Magic: 5% chance to get bonus XP from an orb
    @SubscribeEvent
    public static void onXpPickup(PlayerXpEvent.PickupXp e) {
        Player p = e.getEntity();
        if (p.level().isClientSide() || !has(p, SkillIds.MAGIC) || !roll(p)) return;
        p.giveExperiencePoints(Math.max(1, e.getOrb().getValue() / 2)); // +50% bonus
    }

    // Heavy Melee: crits have a 5% chance to hit harder
    // Crushing: crits do 175% instead of 150%
    @SubscribeEvent
    public static void onCrit(CriticalHitEvent e) {
        Player p = e.getEntity();
        if (p.level().isClientSide() || !e.isVanillaCritical()) return;
        if(has(p, "Crushing")) {
            e.setDamageMultiplier(1.75F);
        }
        if (has(p, SkillIds.HEAVY_MELEE) && roll(p)) {
            e.setDamageMultiplier(e.getDamageMultiplier() * 1.5f);
        }
    }

    // Frenzy: 20% cooldown reduction on sword swing
    @SubscribeEvent
    public static void onAttack(AttackEntityEvent e) {
        Player p = e.getEntity();
        if (has(p, "Frenzy")) {
            ItemStack s = p.getMainHandItem();
            if (!(s.is(ItemTags.SWORDS))) return;
            AttributeInstance atkSpd = p.getAttribute(Attributes.ATTACK_SPEED);
            if (atkSpd != null) {
                Identifier id = Identifier.fromNamespaceAndPath(ExampleMod.MODID, "bonus_attack_speed");

                atkSpd.removeModifier(id); // avoid duplicates / "already present" errors
                atkSpd.addPermanentModifier(new AttributeModifier(
                        id,
                        0.2,
                        AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                ));
            }
        }
    }

    // Light Melee: 5% chance to dodge incoming attack
    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent e) {
        if (!(e.getEntity() instanceof Player p) || p.level().isClientSide()) return;
        if (e.getSource().getEntity() == null) return;
        if (has(p, SkillIds.LIGHT_MELEE) && roll(p)) {
            e.setCanceled(true);
        }
    }

    // Ranged: 5% chance to not use a fired arrow (from a bow for now)
    @SubscribeEvent
    public static void onArrowLoose(ArrowLooseEvent e) {
        Player p = e.getEntity();
        if (p.level().isClientSide() || p.getAbilities().instabuild) return;
        if (has(p, SkillIds.RANGED) && roll(p)) {
            ItemStack ammo = p.getProjectile(e.getBow());
            if (!ammo.isEmpty()) ammo.grow(1);
        }
    }

    // Heavy Draw: increase velocity of arrows from a crossbow
    @SubscribeEvent
    public static void onArrowJoin(EntityJoinLevelEvent e) {
        if(e.getLevel().isClientSide()) return;
        if(e.loadedFromDisk()) return;
        if(!(e.getEntity() instanceof AbstractArrow arrow)) return;
        if(!(arrow.getOwner() instanceof Player p)) return;
        if(has(p, "Heavy Draw")) {
            ItemStack weapon = arrow.getWeaponItem();
            if(weapon == null || !(weapon.getItem() instanceof CrossbowItem)) return;

            arrow.setDeltaMovement(arrow.getDeltaMovement().scale(1.25));
        }
    }
}