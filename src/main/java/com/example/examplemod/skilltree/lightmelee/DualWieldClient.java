package com.example.examplemod.skilltree.lightmelee;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.skilltree.lightmelee.records.OffhandAttackPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

@EventBusSubscriber(modid = ExampleMod.MODID, value = Dist.CLIENT)
public class DualWieldClient {
    private static long lastOffhand = -100;

    public static float offhandProgress(Player p) {
        double period = 20.0 / p.getAttributeValue(Attributes.ATTACK_SPEED);
        double ticks = p.level().getGameTime() - lastOffhand;
        return (float) Math.clamp((ticks + 0.5) / period, 0.0, 1.0);
    }

    @SubscribeEvent
    public static void onUse(InputEvent.InteractionKeyMappingTriggered e) {
        if (!e.isUseItem()) return;
        Minecraft mc = Minecraft.getInstance();
        Player p = mc.player;
        if (p == null || !DualWield.isActive(p)) return;

        int targetId = -1; // -1 = swung at air
        if (mc.hitResult instanceof BlockHitResult) return; // let block interactions work
        if (mc.hitResult instanceof EntityHitResult hit) {
            if (!(hit.getEntity() instanceof LivingEntity target)
                    || target instanceof AbstractVillager) return; // items frames, villagers etc. keep normal interaction
            targetId = target.getId();
        }

        e.setCanceled(true);
        e.setSwingHand(false);
        ClientPacketDistributor.sendToServer(new OffhandAttackPayload(targetId));
        lastOffhand = p.level().getGameTime();
    }
}