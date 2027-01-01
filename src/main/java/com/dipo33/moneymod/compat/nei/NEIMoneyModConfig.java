package com.dipo33.moneymod.compat.nei;

import codechicken.nei.api.API;
import codechicken.nei.api.IConfigureNEI;
import com.dipo33.moneymod.MoneyMod;

/**
 * NEI finds this class by its name, so it is only loaded when NEI is installed.
 */
public class NEIMoneyModConfig implements IConfigureNEI {

    @Override
    public void loadConfig() {
        API.registerNEIGuiHandler(new AtmNeiGuiHandler());
    }

    @Override
    public String getName() {
        return MoneyMod.MOD_NAME;
    }

    @Override
    public String getVersion() {
        return MoneyMod.VERSION;
    }
}
