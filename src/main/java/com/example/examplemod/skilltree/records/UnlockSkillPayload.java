package com.example.examplemod.skilltree.records;

import com.example.examplemod.data.ModAttachments;
import com.example.examplemod.skilltree.SkillRegistry;
import com.example.examplemod.skilltree.SkillRules;
import com.example.examplemod.skilltree.lightmelee.DualWield;
import com.example.examplemod.skilltree.lightmelee.records.OffhandAttackPayload;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jspecify.annotations.NonNull;

@EventBusSubscriber(modid = "examplemod")
public record UnlockSkillPayload(String skillId) implements CustomPacketPayload {
    public static final Type<UnlockSkillPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath("examplemod", "unlock_skill"));
    public static final StreamCodec<ByteBuf, UnlockSkillPayload> STREAM_CODEC =
            ByteBufCodecs.STRING_UTF8.map(UnlockSkillPayload::new, UnlockSkillPayload::skillId);

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() { return TYPE; }

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1")
                .playToServer(TYPE, STREAM_CODEC, UnlockSkillPayload::handle)
                .playToServer(OffhandAttackPayload.TYPE, OffhandAttackPayload.STREAM_CODEC,
                        (p, ctx) -> ctx.enqueueWork(() -> {
                            if (ctx.player() instanceof ServerPlayer sp) DualWield.offhandAttack(sp, p.targetId());
                        }));
    }

    private static void handle(UnlockSkillPayload payload, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            if (!(ctx.player() instanceof ServerPlayer player)) return;

            SkillNode node = SkillRegistry.NODES.get(payload.skillId());
            if (node == null) return;

            SkillData data = player.getData(ModAttachments.SKILLS);
            if (data.unlocked().contains(node.id())) return;
            if (!SkillRules.isUnlockable(data.unlocked(), node)) return;

            boolean free = player.getAbilities().instabuild;
            if (!free && player.experienceLevel < node.cost()) {
                player.sendSystemMessage(Component.literal(
                        "Not enough experience: " + node.id() + " costs " + node.cost() + " levels."));
                return;
            }

            if (!free) player.giveExperienceLevels(-node.cost());
            player.setData(ModAttachments.SKILLS, data.with(node.id()));
        });
    }
}