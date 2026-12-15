package com.example.examplemod.skilltree.ranged;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.data.ModAttachments;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;

@EventBusSubscriber(modid = ExampleMod.MODID, value = Dist.CLIENT)
public final class BowFluency {
    //connecting the Mod to the tree
    public static final String SKILL = "Bow Fluency";

    //checking if the player is active with in the skill
    public static boolean isActive(Player player) {
        return player.getData(ModAttachments.SKILLS).unlocked().contains(SKILL) && player.isUsingItem() && player.getUseItem().getItem() instanceof BowItem;
    }

    //adds effect to the player if they have the skill
    @SubscribeEvent
    public static void onMovementInputUpdate(MovementInputUpdateEvent event) {
        Player player = event.getEntity();
        
        if (isActive(player)) {
            event.getInput().moveVector = event.getInput().getMoveVector().scale(5.0f);
        }
    }



}
