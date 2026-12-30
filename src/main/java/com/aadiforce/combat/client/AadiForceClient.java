
package com.aadiforce.combat.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

public class AadiForceClient implements ClientModInitializer {

    private static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("aadiforcecombat", "main")
        );

    private static KeyMapping energySphereKey;

    private boolean wasCharging = false;
    private int chargeTicks = 0;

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

            if (client.player == null || client.level == null) {
                wasCharging = false;
                chargeTicks = 0;
                return;
            }

            boolean holding = energySphereKey.isDown();

            if (holding) {
                wasCharging = true;
                chargeTicks++;

                Vec3 look = client.player.getLookAngle();
                Vec3 right = look.cross(new Vec3(0, 1, 0)).normalize();

                Vec3 center = client.player.position()
                    .add(0, 1.25, 0)
                    .add(look.scale(0.7))
                    .add(right.scale(0.25));

                for (int i = 0; i < 3; i++) {
                    double x = center.x + (Math.random() - 0.5) * 0.25;
                    double y = center.y + (Math.random() - 0.5) * 0.25;
                    double z = center.z + (Math.random() - 0.5) * 0.25;

                    client.level.addParticle(
                        ParticleTypes.END_ROD,
                        x, y, z,
                        0, 0.025, 0
                    );

                    client.level.addParticle(
                        ParticleTypes.SOUL_FIRE_FLAME,
                        x, y, z,
                        0, 0.01, 0
                    );
                }

            } else if (wasCharging) {

                Vec3 look = client.player.getLookAngle();

                Vec3 center = client.player.position()
                    .add(0, 1.25, 0)
                    .add(look.scale(0.7));

                int burst = Math.min(12 + chargeTicks, 45);

                for (int i = 0; i < burst; i++) {
                    double dx = (Math.random() - 0.5) * 0.6;
                    double dy = (Math.random() - 0.5) * 0.6;
                    double dz = (Math.random() - 0.5) * 0.6;

                    client.level.addParticle(
                        ParticleTypes.END_ROD,
                        center.x, center.y, center.z,
                        dx, dy, dz
                    );
                }

                client.player.sendSystemMessage(
                    Component.literal("AadiForce: Energy released!")
                );

                wasCharging = false;
                chargeTicks = 0;
            }
        });
    }
}
