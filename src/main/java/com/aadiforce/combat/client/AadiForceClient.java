
package com.aadiforce.combat.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class AadiForceClient implements ClientModInitializer {

    private static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("aadiforcecombat", "main")
        );

    private static KeyMapping energySphereKey;

    @Override
    public void onInitializeClient() {

        energySphereKey = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.aadiforcecombat.energy_sphere",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_H,
                CATEGORY
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (energySphereKey.consumeClick()) {
                if (client.player != null) {
                    client.player.sendSystemMessage(
                        Component.literal("AadiForce: Energy Sphere activated!")
                    );
                }
            }
        });
    }
}
