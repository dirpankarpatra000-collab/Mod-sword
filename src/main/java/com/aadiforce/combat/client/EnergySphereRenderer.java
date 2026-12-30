
package com.aadiforce.combat.client;

public class EnergySphereRenderer {

    // Starting sphere size
    private static final float START_SIZE = 0.2f;

    // Final sphere size
    private static final float MAX_SIZE = 1.0f;

    // Calculate charging animation
    public static float getChargeScale(float progress) {

        progress = Math.max(0.0f, Math.min(1.0f, progress));

        return START_SIZE +
                (MAX_SIZE - START_SIZE) * progress;
    }

    // Add a gentle energy pulse
    public static float getPulse(float age) {

        return 1.0f +
                (float) Math.sin(age * 0.15f) * 0.05f;
    }

    // Combine growth and pulse
    public static float getFinalScale(
            float progress,
            float age
    ) {

        return getChargeScale(progress) *
                getPulse(age);
    }
}
