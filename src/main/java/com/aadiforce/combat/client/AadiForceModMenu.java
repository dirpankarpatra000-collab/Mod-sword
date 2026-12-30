package com.aadiforce.combat.client;

import com.aadiforce.combat.config.AadiForceConfig;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class AadiForceConfigScreen extends Screen {

    private final Screen parent;

    public AadiForceConfigScreen(Screen parent) {
        super(Component.literal("AadiForce Combat Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 60;

        addRenderableWidget(Button.builder(
            Component.literal("Colour: " + AadiForceConfig.sphereColor),
            button -> {
                String[] colours = {
                    "BLUE", "RED", "CYAN", "PURPLE",
                    "YELLOW", "GREEN", "WHITE", "RAINBOW"
                };

                AadiForceConfig.sphereColor =
                    next(AadiForceConfig.sphereColor, colours);

                button.setMessage(Component.literal(
                    "Colour: " + AadiForceConfig.sphereColor
                ));
            }
        ).bounds(x, y, 200, 20).build());

        addRenderableWidget(Button.builder(
            Component.literal("Size: " + AadiForceConfig.sphereSize),
            button -> {
                String[] sizes = {
                    "SMALL", "MEDIUM", "LARGE", "HUGE"
                };

                AadiForceConfig.sphereSize =
                    next(AadiForceConfig.sphereSize, sizes);

                button.setMessage(Component.literal(
                    "Size: " + AadiForceConfig.sphereSize
                ));
            }
        ).bounds(x, y + 25, 200, 20).build());

        addRenderableWidget(Button.builder(
            Component.literal("Effect: " + AadiForceConfig.energyEffect),
            button -> {
                String[] effects = {
                    "LIGHTNING", "FLAMES", "COSMIC"
                };

                AadiForceConfig.energyEffect =
                    next(AadiForceConfig.energyEffect, effects);

                button.setMessage(Component.literal(
                    "Effect: " + AadiForceConfig.energyEffect
                ));
            }
        ).bounds(x, y + 50, 200, 20).build());

        addRenderableWidget(Button.builder(
            Component.literal("Done"),
            button -> onClose()
        ).bounds(x, y + 80, 200, 20).build());
    }

    private String next(String current, String[] options) {
        for (int i = 0; i < options.length; i++) {
            if (options[i].equals(current)) {
                return options[(i + 1) % options.length];
            }
        }
        return options[0];
    }

    @Override
    public void onClose() {
        this.minecraft.setScreen(parent);
    }
}
