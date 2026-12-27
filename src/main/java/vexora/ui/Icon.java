package vexora.ui;

import net.minecraft.util.Identifier;
import vexora.core.Category;

public enum Icon {
    LOGO, VISUAL, UTILS, HUD, COSMETIC;

    public final Identifier texture = Identifier.of("vexora", "textures/icon/" + name().toLowerCase(java.util.Locale.ROOT) + ".png");

    public static Icon of(Category c) {
        return switch (c) {
            case VISUAL -> VISUAL;
            case UTILS -> UTILS;
            case HUD -> HUD;
            case COSMETIC -> COSMETIC;
        };
    }
}
