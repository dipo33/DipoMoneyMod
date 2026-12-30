package com.dipo33.moneymod.client.gui;

import com.dipo33.moneymod.container.WalletContainer;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class WalletScreen extends GuiContainer {

    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
    private final InventoryPlayer playerInventory;
    private final String title;

    public WalletScreen(InventoryPlayer playerInventory, EnumHand hand) {
        super(new WalletContainer(playerInventory, hand));
        this.playerInventory = playerInventory;
        this.title = playerInventory.player.getHeldItem(hand).getDisplayName();
        this.ySize = 114 + WalletContainer.ROWS * 18;
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        this.fontRenderer.drawString(this.title, 8, 6, 0x404040);
        this.fontRenderer.drawString(this.playerInventory.getDisplayName().getUnformattedText(), 8, this.ySize - 94, 0x404040);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(TEXTURE);
        int left = (this.width - this.xSize) / 2;
        int top = (this.height - this.ySize) / 2;
        int walletHeight = 17 + WalletContainer.ROWS * 18;
        this.drawTexturedModalRect(left, top, 0, 0, this.xSize, walletHeight);
        this.drawTexturedModalRect(left, top + walletHeight, 0, 126, this.xSize, 96);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        super.drawScreen(mouseX, mouseY, partialTicks);
        this.renderHoveredToolTip(mouseX, mouseY);
    }
}
