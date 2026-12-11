package com.myfirstmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.state.BlockState;

public class SneakBreakerMod implements ModInitializer {
    @Override
    public void onInitialize() {
        PayloadTypeRegistry.serverboundPlay().register(BreakBlockPayload.TYPE, BreakBlockPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(BreakBlockPayload.TYPE, (payload, context) -> {
            ServerPlayer player = context.player();
            BlockPos pos = payload.pos();

            context.server().execute(() -> {
                if (!player.isShiftKeyDown()) {
                    return;
                }
                if (player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > 64.0) {
                    return;
                }

                ServerLevel level = player.level();
                BlockState state = level.getBlockState(pos);
                if (state.isAir()) {
                    return;
                }
                if (state.getDestroySpeed(level, pos) < 0 && !player.isCreative()) {
                    return;
                }

                level.destroyBlock(pos, !player.isCreative(), player);
            });
        });
    }
}
