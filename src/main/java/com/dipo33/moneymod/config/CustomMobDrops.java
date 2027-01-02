package com.dipo33.moneymod.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Reads the drops of the mobs listed in the config, written as {@code <mob id>=<min>-<max>}.
 */
final class CustomMobDrops {

    private static final Logger LOGGER = LogManager.getLogger();
    private static final Pattern ENTRY = Pattern.compile("\\s*([^=]+?)\\s*=\\s*(\\d{1,9})\\s*-\\s*(\\d{1,9})\\s*");

    static void read(Iterable<? extends String> entries, Map<String, DropRange> drops, int maxValue) {
        drops.clear();
        for (String entry : entries) {
            final Matcher matcher = ENTRY.matcher(entry);
            if (!matcher.matches()) {
                LOGGER.warn("Skipping mob drop \"{}\", it is not written as <mob id>=<min>-<max>", entry);
                continue;
            }

            final String mob = matcher.group(1);
            final int min = Math.min(Integer.parseInt(matcher.group(2)), maxValue);
            final int max = Math.min(Integer.parseInt(matcher.group(3)), maxValue);
            if (min > max)
                LOGGER.warn("{}: minimum drop ({}) is higher than maximum drop ({}), every drop will be {} cents", mob, min, max, min);
            drops.put(mob, new DropRange(min, max));
        }
    }
}
