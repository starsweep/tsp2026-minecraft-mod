package com.example.examplemod.skilltree.lightmelee.records;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public record OffhandAttackPayload(int targetId) implements CustomPacketPayload {
    public static final Type<OffhandAttackPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath("examplemod", "offhand_attack"));
    public static final StreamCodec<ByteBuf, OffhandAttackPayload> STREAM_CODEC =
            ByteBufCodecs.VAR_INT.map(OffhandAttackPayload::new, OffhandAttackPayload::targetId);

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() { return TYPE; }
}