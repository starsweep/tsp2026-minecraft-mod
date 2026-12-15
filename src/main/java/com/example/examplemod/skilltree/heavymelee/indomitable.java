package com.example.examplemod.skilltree.heavymelee;

import com.example.examplemod.ExampleMod;
import net.minecraft.resources.Identifier;
import com.example.examplemod.data.ModAttachments;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = ExampleMod.MODID)
public final class indomitable {

    public static final String SKILL = "Indomitable";

    private static final Identifier ARMOR_MODIFER_ID = Identifier.fromNamespaceAndPath(ExampleMod.MODID, "indomitable");

    private static final AttributeModifier ARMOR_MODIFIER = new AttributeModifier(ARMOR_MODIFER_ID, 4.0, AttributeModifier.Operation.ADD_VALUE);

    public static boolean isShield(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() instanceof ShieldItem;
    }

    public static boolean isActive(Player player) {
        return player.getData(ModAttachments.SKILLS).unlocked().contains(SKILL) && (isShield(player.getMainHandItem()) || isShield(player.getOffhandItem()));
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();;

        if(player.level().isClientSide()) return;

        AttributeInstance armor = player.getAttribute(Attributes.ARMOR);
        if(armor == null) return;

        if(isActive(player)){
            if(!armor.hasModifier(ARMOR_MODIFER_ID)){
                armor.addTransientModifier(ARMOR_MODIFIER);
            }
        }
        else if(armor.hasModifier(ARMOR_MODIFER_ID)){
            armor.removeModifier(ARMOR_MODIFIER);
        }
    }
}
