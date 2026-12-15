package com.example.examplemod.skilltree.lightmelee;


import com.example.examplemod.ExampleMod;
import com.example.examplemod.data.ModAttachments;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.Identifier;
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
public final class FleetFoot {

    public static final String Skill = "Fleet-footed";

    private static final Identifier SPEED_MOD_ID = Identifier.fromNamespaceAndPath(ExampleMod.MODID, "fleet_footed");

    private static final AttributeModifier SPEED_MOD = new AttributeModifier(SPEED_MOD_ID, .20, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);

    public static boolean isSpear(ItemStack stack) {
        return !stack.isEmpty() && (stack.is(ItemTags.SPEARS) || stack.has(DataComponents.PIERCING_WEAPON));
    }

    public static boolean isActive(Player player) {
        return player.getData(ModAttachments.SKILLS).unlocked().contains(Skill) && (isSpear(player.getOffhandItem()) || isSpear(player.getMainHandItem()));
    }

    @SubscribeEvent
    public static void onMovmentUpdate(MovementInputUpdateEvent event) {
        Player player = event.getEntity();

        if(player.level().isClientSide()) return;

        AttributeInstance speed = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if(speed == null) return;

        if(isActive(player)){
            if(!speed.hasModifier(SPEED_MOD_ID)){
                speed.addTransientModifier(SPEED_MOD);
            }
        }
        else if(speed.hasModifier(SPEED_MOD_ID)){
            speed.removeModifier(SPEED_MOD);
        }
    }
}
