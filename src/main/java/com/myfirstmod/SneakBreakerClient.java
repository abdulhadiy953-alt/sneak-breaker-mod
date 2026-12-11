package com.myfirstmod;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class SneakBreakerClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("sneakbreaker", "main"));

    private static KeyMapping breakKey;

    @Override
    public void onInitializeClient() {
        breakKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.sneakbreaker.break_block",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_G,
                CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (breakKey.consumeClick()) {
                if (client.player == null || client.level == null) {
                    continue;
                }
                if (!client.player.isShiftKeyDown()) {
                    continue;
                }
                if (client.hitResult instanceof BlockHitResult blockHit
                        && blockHit.getType() == HitResult.Type.BLOCK) {
                    ClientPlayNetworking.send(new BreakBlockPayload(blockHit.getBlockPos()));
                }
            }
        });
    }
}
