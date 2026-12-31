package com.dipo33.moneymod.util;

import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;

public class ConfigUtils {

    /**
     * Unlike {@link Configuration#renameProperty}, keeps the type of the property instead of turning it into a string.
     */
    public static void renameProperty(Configuration config, String categoryName, String oldName, String newName) {
        final ConfigCategory category = config.getCategory(categoryName);
        if (!category.containsKey(oldName))
            return;

        final Property property = category.remove(oldName);
        property.setName(newName);
        category.put(newName, property);
    }
}
