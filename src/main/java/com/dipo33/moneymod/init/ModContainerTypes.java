package com.dipo33.moneymod.init;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.container.AtmContainer;
import com.dipo33.moneymod.container.WalletContainer;
import net.minecraft.inventory.container.ContainerType;
import net.minecraft.util.Hand;
import net.minecraftforge.common.extensions.IForgeContainerType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModContainerTypes {

    public static final DeferredRegister<ContainerType<?>> CONTAINER_TYPES = DeferredRegister.create(ForgeRegistries.CONTAINERS, MoneyMod.MOD_ID);

    public static final RegistryObject<ContainerType<WalletContainer>> WALLET = CONTAINER_TYPES.register("wallet", () -> IForgeContainerType.create((windowId, inv, data) -> {
        Hand hand = data.readEnumValue(Hand.class);
        return new WalletContainer(windowId, inv, inv.player.getHeldItem(hand));
    }));

    public static final RegistryObject<ContainerType<AtmContainer>> ATM = CONTAINER_TYPES.register("atm", () -> IForgeContainerType.create(AtmContainer::new));
}
