package com.dipo33.moneymod.client.gui;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.container.ContainerHelper;
import com.dipo33.moneymod.container.WalletContainer;
import com.dipo33.moneymod.inventory.WalletInventory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import java.util.Collections;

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
    private final WalletInventory walletInventory;
    private AutoPickupButton autoPickupButton;

    public WalletScreen(InventoryPlayer playerInventory, WalletInventory walletInventory) {
        super(new WalletContainer(playerInventory, walletInventory));
        this.playerInventory = playerInventory;
        this.walletInventory = walletInventory;
        this.ySize = 114 + WalletContainer.ROWS * WalletContainer.SLOT_SIZE;
    }

    @Override
    public void initGui() {
        super.initGui();
        this.autoPickupButton = new AutoPickupButton(this.guiLeft + this.xSize - 19, this.guiTop + 4);
        this.buttonList.add(this.autoPickupButton);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        super.drawScreen(mouseX, mouseY, partialTicks);
        if (this.autoPickupButton.func_146115_a()) {
            String key = ((WalletContainer) this.inventorySlots).isAutoPickupEnabled(this.playerInventory)
                ? "wallet_auto_pickup_on" : "wallet_auto_pickup_off";
            this.func_146283_a(Collections.singletonList(I18n.format(ContainerHelper.getTranslationKey(key))), mouseX, mouseY);
        }
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        this.fontRendererObj.drawString(this.walletInventory.getInventoryName(), 8, 6, TEXT_COLOR);
        this.fontRendererObj.drawString(I18n.format(this.playerInventory.getInventoryName()), 8, this.ySize - 94, TEXT_COLOR);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(TEXTURE);
        int left = (this.width - this.xSize) / 2;
        int top = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(left, top, 0, 0, this.xSize, WALLET_HEIGHT);
        this.drawTexturedModalRect(left, top + WALLET_HEIGHT, 0, PLAYER_PART_V, this.xSize, PLAYER_PART_HEIGHT);
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (button == this.autoPickupButton
            && this.inventorySlots.enchantItem(this.mc.thePlayer, WalletContainer.AUTO_PICKUP_BUTTON)) {
            this.mc.playerController.sendEnchantPacket(this.inventorySlots.windowId, WalletContainer.AUTO_PICKUP_BUTTON);
        }
    }

    private class AutoPickupButton extends GuiButton {

        private AutoPickupButton(int x, int y) {
            super(WalletContainer.AUTO_PICKUP_BUTTON, x, y, BUTTON_SIZE, BUTTON_SIZE, "");
        }

        @Override
        public void drawButton(Minecraft mc, int mouseX, int mouseY) {
            this.field_146123_n = mouseX >= this.xPosition && mouseY >= this.yPosition && mouseX < this.xPosition + this.width && mouseY < this.yPosition + this.height;
            boolean enabled = ((WalletContainer) WalletScreen.this.inventorySlots).isAutoPickupEnabled(WalletScreen.this.playerInventory);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            mc.getTextureManager().bindTexture(BUTTON_TEXTURE);
            this.drawTexturedModalRect(this.xPosition, this.yPosition,
                enabled ? 0 : BUTTON_SIZE, this.field_146123_n ? BUTTON_SIZE : 0, this.width, this.height);
        }
    }
}
