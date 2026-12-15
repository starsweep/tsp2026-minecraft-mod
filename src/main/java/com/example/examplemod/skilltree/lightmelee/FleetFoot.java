package com.example.examplemod.skilltree.lightmelee;


import com.example.examplemod.ExampleMod;
import com.example.examplemod.data.ModAttachments;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = ExampleMod.MODID)
public class FleetFoot {

    public static final String Skill = "Fleet-footed";

    public static boolean isSpear(ItemStack stack) {
        return !stack.isEmpty() && (stack.is(ItemTags.SPEARS) || stack.has(DataComponents.PIERCING_WEAPON));
    }

    public static boolean isActive(Player player) {
        return player.getData(ModAttachments.SKILLS).unlocked().contains(Skill) && (isSpear(player.getOffhandItem()) || isSpear(player.getMainHandItem()));
    }

    @SubscribeEvent
    public static void onMovmentUpdate(MovementInputUpdateEvent event) {
        Player player = event.getEntity();;

        if(isActive(player)){
            event.getInput().moveVector = event.getInput().getMoveVector().scale(1.20f);
        }
    }
}
