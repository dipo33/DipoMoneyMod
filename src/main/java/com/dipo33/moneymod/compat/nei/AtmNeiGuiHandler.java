package com.dipo33.moneymod.compat.nei;

import codechicken.nei.api.INEIGuiHandler;
import com.dipo33.moneymod.client.gui.AtmScreen;
import net.minecraft.client.gui.inventory.GuiContainer;

public class AtmNeiGuiHandler implements INEIGuiHandler {

    @Override
    public boolean hideItemPanelSlot(GuiContainer gui, int x, int y, int width, int height) {
        return gui instanceof AtmScreen && ((AtmScreen) gui).getKeypadPanelArea().intersects(x, y, width, height);
    }
}
