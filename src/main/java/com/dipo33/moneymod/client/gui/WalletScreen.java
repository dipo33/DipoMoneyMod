package com.dipo33.moneymod.client.gui;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.container.WalletContainer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import java.io.IOException;

public class WalletScreen extends GuiContainer {

    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
    private static final ResourceLocation BUTTON_TEXTURE =
        new ResourceLocation(MoneyMod.MOD_ID, "textures/gui/container/auto_pickup.png");

    private final InventoryPlayer playerInventory;
    private final String title;
    private AutoPickupButton autoPickupButton;

    public WalletScreen(InventoryPlayer playerInventory, EnumHand hand) {
        super(new WalletContainer(playerInventory, hand));
        this.playerInventory = playerInventory;
        this.title = playerInventory.player.getHeldItem(hand).getDisplayName();
        this.ySize = 114 + WalletContainer.ROWS * 18;
    }

    @Override
    public void initGui() {
        super.initGui();
        this.autoPickupButton = new AutoPickupButton(this.guiLeft + this.xSize - 19, this.guiTop + 4);
        this.buttonList.add(this.autoPickupButton);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button == this.autoPickupButton
            && this.inventorySlots.enchantItem(this.mc.player, WalletContainer.AUTO_PICKUP_BUTTON)) {
            this.mc.playerController.sendEnchantPacket(this.inventorySlots.windowId, WalletContainer.AUTO_PICKUP_BUTTON);
        }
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
        if (this.autoPickupButton.isMouseOver()) {
            String key = ((WalletContainer) this.inventorySlots).isAutoPickupEnabled(this.playerInventory)
                ? "container.wallet.auto_pickup_on" : "container.wallet.auto_pickup_off";
            this.drawHoveringText(I18n.format(key), mouseX, mouseY);
        }
    }

    private class AutoPickupButton extends GuiButton {

        private AutoPickupButton(int x, int y) {
            super(WalletContainer.AUTO_PICKUP_BUTTON, x, y, 12, 12, "");
        }

        @Override
        public void drawButton(Minecraft mc, int mouseX, int mouseY, float partialTicks) {
            this.hovered = mouseX >= this.x && mouseY >= this.y && mouseX < this.x + this.width && mouseY < this.y + this.height;
            boolean enabled = ((WalletContainer) WalletScreen.this.inventorySlots).isAutoPickupEnabled(WalletScreen.this.playerInventory);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            mc.getTextureManager().bindTexture(BUTTON_TEXTURE);
            this.drawTexturedModalRect(this.x, this.y, enabled ? 0 : 12, this.hovered ? 12 : 0, this.width, this.height);
        }
    }
}
