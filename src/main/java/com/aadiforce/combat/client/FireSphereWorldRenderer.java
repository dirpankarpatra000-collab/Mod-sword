
package com.aadiforce.combat.client;

import net.minecraft.resources.Identifier;

public class FireSphereWorldRenderer {

    public static final Identifier FIRE_SPHERE_TEXTURE =
        Identifier.fromNamespaceAndPath(
            "aadiforcecombat",
            "textures/effect/fire_sphere.png"
        );

    private static boolean visible = false;

    public static void setVisible(boolean value) {
        visible = value;
    }

    public static boolean isVisible() {
        return visible;
    }

    public static float getScale() {
        return visible
            ? EnergySphereRenderer.getFinalScale()
            : 0.0f;
    }

    private FireSphereWorldRenderer() {
    }
}
