package com.example.examplemod.skilltree.range;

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
    public static final String SKILL = "Bow Fluency";
    
    public static boolean isActive(Player player) {
        return player.getData(ModAttachments.SKILLS).unlocked().contains(SKILL) && player.isUsingItem() && player.getUseItem().getItem() instanceof BowItem;
    }
    
    @SubscribeEvent
    public static void onMovementInputUpdate(MovementInputUpdateEvent event) {
        Player player = event.getEntity();
        
        if (isActive(player)) {
            event.getInput().moveVector = event.getInput().getMoveVector().scale(5.0f);
        }
    }



}
