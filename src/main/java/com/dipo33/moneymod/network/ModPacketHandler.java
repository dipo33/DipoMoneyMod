package com.dipo33.moneymod.network;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.fml.network.simple.SimpleChannel;
import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.network.message.client.AtmBalanceMessage;
import com.dipo33.moneymod.network.message.client.AtmCardBlockedMessage;
import com.dipo33.moneymod.network.message.client.AtmCardSignedMessage;
import com.dipo33.moneymod.network.message.client.AtmErrorMessage;
import com.dipo33.moneymod.network.message.client.AtmWrongPasswordMessage;
import com.dipo33.moneymod.network.message.server.AtmDepositMessage;
import com.dipo33.moneymod.network.message.server.AtmInitSessionMessage;
import com.dipo33.moneymod.network.message.server.AtmLoginMessage;
import com.dipo33.moneymod.network.message.server.AtmSignCardMessage;
import com.dipo33.moneymod.network.message.server.AtmWithdrawMessage;

public class ModPacketHandler {

    private static int id = 0;
    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(MoneyMod.MODID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    public static void registerMessages() {
        INSTANCE.registerMessage(id++, AtmInitSessionMessage.class, AtmInitSessionMessage::encode, AtmInitSessionMessage::decode, AtmInitSessionMessage::handle);
        INSTANCE.registerMessage(id++, AtmCardSignedMessage.class, AtmCardSignedMessage::encode, AtmCardSignedMessage::decode, AtmCardSignedMessage::handle);
        INSTANCE.registerMessage(id++, AtmSignCardMessage.class, AtmSignCardMessage::encode, AtmSignCardMessage::decode, AtmSignCardMessage::handle);
        INSTANCE.registerMessage(id++, AtmLoginMessage.class, AtmLoginMessage::encode, AtmLoginMessage::decode, AtmLoginMessage::handle);
        INSTANCE.registerMessage(id++, AtmBalanceMessage.class, AtmBalanceMessage::encode, AtmBalanceMessage::decode, AtmBalanceMessage::handle);
        INSTANCE.registerMessage(id++, AtmWrongPasswordMessage.class, AtmWrongPasswordMessage::encode, AtmWrongPasswordMessage::decode, AtmWrongPasswordMessage::handle);
        INSTANCE.registerMessage(id++, AtmErrorMessage.class, AtmErrorMessage::encode, AtmErrorMessage::decode, AtmErrorMessage::handle);
        INSTANCE.registerMessage(id++, AtmDepositMessage.class, AtmDepositMessage::encode, AtmDepositMessage::decode, AtmDepositMessage::handle);
        INSTANCE.registerMessage(id++, AtmWithdrawMessage.class, AtmWithdrawMessage::encode, AtmWithdrawMessage::decode, AtmWithdrawMessage::handle);
        INSTANCE.registerMessage(id++, AtmCardBlockedMessage.class, AtmCardBlockedMessage::encode, AtmCardBlockedMessage::decode, AtmCardBlockedMessage::handle);
    }
}
