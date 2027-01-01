package com.dipo33.moneymod.client.gui;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.container.ContainerHelper;
import com.dipo33.moneymod.container.WalletContainer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;

public class WalletScreen extends GuiContainer {

    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
    private static final ResourceLocation BUTTON_TEXTURE =
        new ResourceLocation(MoneyMod.MOD_ID, "textures/gui/container/auto_pickup.png");
    private static final int TEXT_COLOR = 0x404040;
    private static final int BUTTON_SIZE = 12;
    private static final int WALLET_HEIGHT = 17 + WalletContainer.ROWS * WalletContainer.SLOT_SIZE;
    // Where the player's inventory is in the texture, and how tall it is
    private static final int PLAYER_PART_V = 126;
    private static final int PLAYER_PART_HEIGHT = 96;

    private final InventoryPlayer playerInventory;
    private final String title;
    private AutoPickupButton autoPickupButton;

    public WalletScreen(InventoryPlayer playerInventory, EnumHand hand) {
        super(new WalletContainer(playerInventory, hand));
        this.playerInventory = playerInventory;
        this.title = playerInventory.player.getHeldItem(hand).getDisplayName().getFormattedText();
        this.ySize = 114 + WalletContainer.ROWS * WalletContainer.SLOT_SIZE;
    }

    @Override
    protected void initGui() {
        super.initGui();
        this.autoPickupButton = this.addButton(new AutoPickupButton(this.guiLeft + this.xSize - 19, this.guiTop + 4));
    }

    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        super.render(mouseX, mouseY, partialTicks);
        this.renderHoveredToolTip(mouseX, mouseY);
        if (this.autoPickupButton.isMouseOver()) {
            String key = ((WalletContainer) this.inventorySlots).isAutoPickupEnabled(this.playerInventory)
                ? "wallet_auto_pickup_on" : "wallet_auto_pickup_off";
            this.drawHoveringText(I18n.format(ContainerHelper.getTranslationKey(key)), mouseX, mouseY);
        }
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        this.fontRenderer.drawString(this.title, 8, 6, TEXT_COLOR);
        this.fontRenderer.drawString(this.playerInventory.getDisplayName().getFormattedText(), 8, this.ySize - 94, TEXT_COLOR);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(TEXTURE);
        int left = (this.width - this.xSize) / 2;
        int top = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(left, top, 0, 0, this.xSize, WALLET_HEIGHT);
        this.drawTexturedModalRect(left, top + WALLET_HEIGHT, 0, PLAYER_PART_V, this.xSize, PLAYER_PART_HEIGHT);
    }

    private class AutoPickupButton extends GuiButton {

        private AutoPickupButton(int x, int y) {
            super(WalletContainer.AUTO_PICKUP_BUTTON, x, y, BUTTON_SIZE, BUTTON_SIZE, "");
        }

        @Override
        public void onClick(double mouseX, double mouseY) {
            WalletContainer container = (WalletContainer) WalletScreen.this.inventorySlots;
            if (container.enchantItem(WalletScreen.this.mc.player, WalletContainer.AUTO_PICKUP_BUTTON)) {
                WalletScreen.this.mc.playerController.sendEnchantPacket(container.windowId, WalletContainer.AUTO_PICKUP_BUTTON);
            }
        }

        @Override
        public void render(int mouseX, int mouseY, float partialTicks) {
            this.hovered = mouseX >= this.x && mouseY >= this.y && mouseX < this.x + this.width && mouseY < this.y + this.height;
            boolean enabled = ((WalletContainer) WalletScreen.this.inventorySlots).isAutoPickupEnabled(WalletScreen.this.playerInventory);
            GlStateManager.color4f(1.0F, 1.0F, 1.0F, 1.0F);
            Minecraft.getInstance().getTextureManager().bindTexture(BUTTON_TEXTURE);
            this.drawTexturedModalRect(this.x, this.y, enabled ? 0 : BUTTON_SIZE, this.hovered ? BUTTON_SIZE : 0, this.width, this.height);
        }
    }
}
