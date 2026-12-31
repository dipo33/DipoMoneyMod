package com.dipo33.moneymod.network;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.network.message.client.AtmDisplayMessage;
import com.dipo33.moneymod.network.message.server.AtmActionMessage;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.network.NetworkDirection;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.fml.network.simple.SimpleChannel;

import java.util.Optional;

public class ModPacketHandler {

    private static int id = 0;
    private static final String PROTOCOL_VERSION = "2";
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
        new ResourceLocation(MoneyMod.MOD_ID, "main"),
        () -> PROTOCOL_VERSION,
        PROTOCOL_VERSION::equals,
        PROTOCOL_VERSION::equals
    );

    public static void registerMessages() {
        INSTANCE.registerMessage(id++, AtmActionMessage.class, AtmActionMessage::encode, AtmActionMessage::decode,
            AtmActionMessage::handle, Optional.of(NetworkDirection.PLAY_TO_SERVER));
        INSTANCE.registerMessage(id++, AtmDisplayMessage.class, AtmDisplayMessage::encode, AtmDisplayMessage::decode,
            AtmDisplayMessage::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
    }
}
