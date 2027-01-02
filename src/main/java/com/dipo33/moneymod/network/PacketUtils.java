package com.dipo33.moneymod.network;

import cpw.mods.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;

public final class PacketUtils {

    private PacketUtils() {
    }

    public static String[] readStrings(ByteBuf buffer) {
        final String[] strings = new String[buffer.readByte()];
        for (int i = 0; i < strings.length; i++)
            strings[i] = ByteBufUtils.readUTF8String(buffer);

        return strings;
    }

    public static void writeStrings(ByteBuf buffer, String[] strings) {
        buffer.writeByte(strings.length);
        for (String string : strings)
            ByteBufUtils.writeUTF8String(buffer, string);
    }
}
