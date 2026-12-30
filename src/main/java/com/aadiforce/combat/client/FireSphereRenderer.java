
package com.aadiforce.combat.client;

public class FireSphereRenderer {

    private FireSphereRenderer() {
    }

    public static float getSphereScale() {
        return EnergySphereRenderer.getFinalScale();
    }

    public static float getRingRotation() {
        return EnergySphereRenderer.getChargeProgress() * 360.0f;
    }

    public static boolean isVisible() {
        return EnergySphereRenderer.isCharging();
    }
}
