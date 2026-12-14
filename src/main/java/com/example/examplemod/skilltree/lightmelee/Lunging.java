package com.example.examplemod.skilltree.lightmelee;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.data.ModAttachments;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import java.lang.classfile.Attributes;

@EventBusSubscriber(modid = ExampleMod.MODID)
public final class Lunging {

    //adds to lunging skill and making it so that it is compatable to the vanilla lunge
    public static final String SKILL = "Lunging";
    public static final double LUNGING_STRENGTH = 0.458;

    //tracks ticks
    private static long lastLunge = -100L;

    public static boolean isSpear(ItemStack stack) {
        return stack.is(ItemTags.SPEARS) || stack.has(DataComponents.PIERCING_WEAPON);
    }

    //checks if the player has unlocked the skill and has the correct item
    public static boolean isActive(Player player) {
        return player.getData(ModAttachments.SKILLS).unlocked().contains(SKILL) && isSpear(player.getMainHandItem()) && player.getMainHandItem().is(ItemTags.SPEARS) && !player.isPassenger() && !player.isInWater() && !player.isFallFlying();
    }

    //applys lunging skill
    private static void applyLunging(Player player) {
        long now = player.level().getGameTime();
        double period = player.getCurrentItemAttackStrengthDelay();

        //prevents spam attacks
        if (now - lastLunge < period * 0.8f) {
            return;
        }

        //flattens players so it cant launch into air
        Vec3 look = player.getLookAngle();
        Vec3 horizontal = new Vec3(look.x, 0.0, look.z);

        //guards againts zero length vector in case player is looking straigh up or down
        if (horizontal.lengthSqr() < 1.0E-5) {
            return;
        }

        //record cooldown
        lastLunge = now;

        //apply the horizontal movement
        Vec3 impulse = horizontal.normalize().scale(LUNGING_STRENGTH);
        player.setDeltaMovement(player.getDeltaMovement().add(impulse.x, 0.0, impulse.z));

        //play spear audio for audible output
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.SPEAR_USE.value(), SoundSource.PLAYERS, .8f, 1.1f );
    }

    //runs event for player
    @SubscribeEvent
    public static void onAttackInput(InputEvent.InteractionKeyMappingTriggered event) {

        //ignores anything but attack click
        if(!event.isAttack()){
            return;
        }

        //gets player
        Player player = Minecraft.getInstance().player;

        //triggers if player is real and if they have the tier unlocked
        if(player != null && isActive(player)){
            applyLunging(player);
        }
    }
}
