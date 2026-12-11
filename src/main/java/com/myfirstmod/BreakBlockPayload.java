package com.myfirstmod;

import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record BreakBlockPayload(BlockPos pos) implements CustomPacketPayload {
    public static final Type<BreakBlockPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath("sneakbreaker", "break_block"));

    public static final StreamCodec<RegistryFriendlyByteBuf, BreakBlockPayload> CODEC =
            StreamCodec.composite(BlockPos.STREAM_CODEC, BreakBlockPayload::pos, BreakBlockPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
