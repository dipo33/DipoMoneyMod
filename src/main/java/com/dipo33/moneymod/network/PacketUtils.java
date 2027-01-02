package com.dipo33.moneymod.network;

import net.minecraft.network.PacketBuffer;

public final class PacketUtils {

    private PacketUtils() {
    }

    public static String[] readStrings(PacketBuffer buffer, int maxLength) {
        final String[] strings = new String[buffer.readByte()];
        for (int i = 0; i < strings.length; i++)
            strings[i] = buffer.readString(maxLength);

        return strings;
    }

    public static void writeStrings(PacketBuffer buffer, String[] strings, int maxLength) {
        buffer.writeByte(strings.length);
        for (String string : strings)
            buffer.writeString(string, maxLength);
    }
}
