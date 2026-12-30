
package com.aadiforce.combat.client;

import com.aadiforce.combat.config.AadiForceConfig;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.particles.ParticleOptions;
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

    // Select particles according to the settings menu.
    private ParticleOptions getSphereParticle(int index) {

        String color = AadiForceConfig.sphereColor;

        if ("RAINBOW".equals(color)) {
            ParticleOptions[] rainbow = {
                ParticleTypes.SOUL_FIRE_FLAME,
                ParticleTypes.DAMAGE_INDICATOR,
                ParticleTypes.ELECTRIC_SPARK,
                ParticleTypes.WITCH,
                ParticleTypes.FIREWORK,
                ParticleTypes.HAPPY_VILLAGER,
                ParticleTypes.END_ROD
            };

            return rainbow[Math.floorMod(index, rainbow.length)];
        }

        switch (color) {
            case "RED":
                return ParticleTypes.DAMAGE_INDICATOR;
            case "CYAN":
                return ParticleTypes.ELECTRIC_SPARK;
            case "PURPLE":
                return ParticleTypes.WITCH;
            case "YELLOW":
                return ParticleTypes.FIREWORK;
            case "GREEN":
                return ParticleTypes.HAPPY_VILLAGER;
            case "WHITE":
                return ParticleTypes.END_ROD;
            case "BLUE":
            default:
                return ParticleTypes.SOUL_FIRE_FLAME;
        }
    }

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
    EnergySphereRenderer.reset();
    return;
            }

            boolean holding = energySphereKey.isDown();

            if (holding) {
    wasCharging = true;
                FireSphereWorldRenderer.setVisible(true);
    chargeTicks++;

    EnergySphereRenderer.tick(true, chargeTicks);
                FireSphereWorldRenderer.setVisible(true);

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
                        getSphereParticle(chargeTicks + i),
                        x, y, z,
                        0, 0.025, 0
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
                        getSphereParticle(i),
                        center.x, center.y, center.z,
                        dx, dy, dz
                    );
                }

                client.player.sendSystemMessage(
                    Component.literal("AadiForce: Energy released!")
                );

                wasCharging = false;
                FireSphereWorldRenderer.setVisible(false);
chargeTicks = 0;
EnergySphereRenderer.reset();
                FireSphereWorldRenderer.setVisible(false);
            }
        });
    }
}
