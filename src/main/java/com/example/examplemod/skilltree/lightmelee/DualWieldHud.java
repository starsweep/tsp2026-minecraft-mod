package com.example.examplemod.skilltree.lightmelee;

import com.example.examplemod.ExampleMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

@EventBusSubscriber(modid = ExampleMod.MODID, value = Dist.CLIENT)
public class DualWieldHud {
    private static final Identifier BG =
            Identifier.withDefaultNamespace("hud/crosshair_attack_indicator_background");
    private static final Identifier FILL =
            Identifier.withDefaultNamespace("hud/crosshair_attack_indicator_progress");
    private static final Identifier FULL =
            Identifier.withDefaultNamespace("hud/crosshair_attack_indicator_full");

    // how far below existing bar new one is
    private static final int OFFSET = 12;

    @SubscribeEvent
    public static void registerLayer(RegisterGuiLayersEvent event) {
        event.registerAboveAll(
                Identifier.fromNamespaceAndPath(ExampleMod.MODID, "offhand_cooldown"),
                (g, deltaTracker) -> {
                    Minecraft mc = Minecraft.getInstance();
                    Player p = mc.player;
                    if (p == null || !DualWield.isActive(p)) return;

                    // the plus only shows while the crosshair is on a mob
                    boolean onEnemy = mc.hitResult instanceof EntityHitResult hit
                            && hit.getEntity() instanceof LivingEntity target
                            && target.isAlive()
                            && !(target instanceof AbstractVillager);

                    float progress = DualWieldClient.offhandProgress(p);
                    if (progress >= 1f && !onEnemy) return;

                    int x = mc.getWindow().getGuiScaledWidth() / 2 - 8;
                    int y = mc.getWindow().getGuiScaledHeight() / 2 - 7 + 16 + OFFSET;

                    if (progress >= 1f) {
                        g.blitSprite(RenderPipelines.GUI_TEXTURED, FULL, x, y, 16, 16); // little plus on ready
                    } else {
                        int filled = (int) (progress * 17f);
                        g.blitSprite(RenderPipelines.GUI_TEXTURED, BG, x, y, 16, 4);
                        g.blitSprite(RenderPipelines.GUI_TEXTURED, FILL, 16, 4, 0, 0, x, y, filled, 4);
                    }
                });
    }
}