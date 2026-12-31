package com.dipo33.moneymod.util;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;

public class ConfigUtils {

    /**
     * Moves the property as it is, keeping its value and type. Does nothing if it is not there.
     */
    public static void moveProperty(Configuration config, String oldCategory, String oldName, String newCategory, String newName) {
        if (!config.hasCategory(oldCategory) || !config.getCategory(oldCategory).containsKey(oldName))
            return;

        final Property property = config.getCategory(oldCategory).remove(oldName);
        property.setName(newName);
        config.getCategory(newCategory).put(newName, property);
    }
}
