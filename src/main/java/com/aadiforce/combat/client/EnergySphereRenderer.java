
package com.aadiforce.combat.client;

public class EnergySphereRenderer {

    private static int chargeTicks = 0;
    private static int animationAge = 0;
    private static boolean charging = false;

    public static void tick(boolean isCharging, int ticks) {
        charging = isCharging;
        chargeTicks = Math.max(0, ticks);
        animationAge++;
    }

    public static boolean isCharging() {
        return charging;
    }

    public static float getChargeProgress() {
        return Math.min(chargeTicks / 40.0f, 1.0f);
    }

    public static float getChargeScale() {
        float progress = getChargeProgress();

        return 0.2f + (0.8f * progress);
    }

    public static float getPulse() {
        return 1.0f +
            (float) Math.sin(animationAge * 0.15f) * 0.05f;
    }

    public static float getFinalScale() {
        if (!charging) {
            return 0.0f;
        }

        return getChargeScale() * getPulse();
    }

    public static void reset() {
        charging = false;
        chargeTicks = 0;
        animationAge = 0;
    }
}
