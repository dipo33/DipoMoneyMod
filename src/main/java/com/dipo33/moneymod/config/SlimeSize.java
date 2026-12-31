package com.dipo33.moneymod.config;

import java.util.Locale;

/**
 * The slime sizes with their own money drop.
 */
public enum SlimeSize {

    SMALL(1),
    MEDIUM(2),
    LARGE(4);

    private final int size;

    SlimeSize(int size) {
        this.size = size;
    }

    /**
     * Returns the largest one that isn't bigger than the slime, so unusual sizes are covered.
     */
    public static SlimeSize fromSize(int size) {
        if (size >= LARGE.size)
            return LARGE;
        if (size >= MEDIUM.size)
            return MEDIUM;
        return SMALL;
    }

    public String getName() {
        return name().toLowerCase(Locale.ROOT);
    }
}
