package com.dipo33.moneymod.client.gui;

import com.dipo33.moneymod.container.WalletContainer;
import com.dipo33.moneymod.inventory.WalletInventory;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class WalletScreen extends GuiContainer {

    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
    private final InventoryPlayer playerInventory;
    private final WalletInventory walletInventory;

    public WalletScreen(InventoryPlayer playerInventory, WalletInventory walletInventory) {
        super(new WalletContainer(playerInventory, walletInventory));
        this.playerInventory = playerInventory;
        this.walletInventory = walletInventory;
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        this.fontRendererObj.drawString(this.walletInventory.hasCustomInventoryName() ? this.walletInventory.getInventoryName() : I18n.format(this.walletInventory.getInventoryName()), 8, 5, 4210752);
        this.fontRendererObj.drawString(I18n.format(this.playerInventory.getInventoryName()), 8, this.ySize - 93, 4210752);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(TEXTURE);
        int left = (this.width - this.xSize) / 2;
        int top = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(left, top - 1, 0, 0, this.xSize, 71);
        this.drawTexturedModalRect(left, top + 70, 0, 126, this.xSize, 96);
    }
}
