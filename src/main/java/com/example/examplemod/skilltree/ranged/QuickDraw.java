package com.example.examplemod.skilltree.ranged;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.data.ModAttachments;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;

@EventBusSubscriber(modid = ExampleMod.MODID)
public final class QuickDraw {

    public static final String SKILL = "Quick Draw";

    public static boolean isActive(Player player) {
        return player.getData(ModAttachments.SKILLS).unlocked().contains(SKILL) && player.isUsingItem() && player.getUseItem().getItem() instanceof BowItem;
    }

    @SubscribeEvent
    public static void onUseItem(LivingEntityUseItemEvent.Tick event) {

        if(!(event.getEntity() instanceof Player player)) return;

        if(!isActive(player)) return;

        int duration = event.getDuration();
        if(duration > 1){
            event.setDuration(duration - 1);
        }


    }

}
