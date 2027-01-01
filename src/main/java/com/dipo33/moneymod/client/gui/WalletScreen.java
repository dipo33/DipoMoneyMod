package com.dipo33.moneymod.client.gui;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.container.ContainerHelper;
import com.dipo33.moneymod.container.WalletContainer;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.inventory.ContainerScreen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TranslationTextComponent;

import java.util.Objects;

public class WalletScreen extends ContainerScreen<WalletContainer> {

    private static final ResourceLocation TEXTURE = new ResourceLocation("minecraft", "textures/gui/container/generic_54.png");
    private static final ResourceLocation BUTTON_TEXTURE =
        new ResourceLocation(MoneyMod.MOD_ID, "textures/gui/container/auto_pickup.png");
    private static final int TEXT_COLOR = 0x404040;
    private static final int BUTTON_SIZE = 12;
    private static final int WALLET_HEIGHT = 17 + WalletContainer.ROWS * WalletContainer.SLOT_SIZE;
    // Where the player's inventory is in the texture, and how tall it is
    private static final int PLAYER_PART_V = 126;
    private static final int PLAYER_PART_HEIGHT = 96;

    private AutoPickupButton autoPickupButton;

    public WalletScreen(WalletContainer container, PlayerInventory playerInventory, ITextComponent title) {
        super(container, playerInventory, title);
        this.ySize = 114 + WalletContainer.ROWS * WalletContainer.SLOT_SIZE;
    }

    @Override
    protected void init() {
        super.init();
        this.autoPickupButton = this.addButton(new AutoPickupButton(this.guiLeft + this.xSize - 19, this.guiTop + 4));
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(matrixStack);
        super.render(matrixStack, mouseX, mouseY, partialTicks);
        this.renderHoveredTooltip(matrixStack, mouseX, mouseY);
        if (this.autoPickupButton.isHovered()) {
            String key = this.container.isAutoPickupEnabled(this.playerInventory)
                ? "wallet_auto_pickup_on" : "wallet_auto_pickup_off";
            this.renderTooltip(matrixStack, new TranslationTextComponent(ContainerHelper.getTranslationKey(key)), mouseX, mouseY);
        }
    }

    @Override
    protected void drawGuiContainerForegroundLayer(MatrixStack matrixStack, int mouseX, int mouseY) {
        this.font.drawString(matrixStack, this.title.getString(), 8.0F, 6.0F, TEXT_COLOR);
        this.font.drawString(matrixStack, this.playerInventory.getDisplayName().getString(), 8.0F, (float) (this.ySize - 94), TEXT_COLOR);
    }

    @Override
    @SuppressWarnings("deprecation")
    protected void drawGuiContainerBackgroundLayer(MatrixStack matrixStack, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        Minecraft.getInstance().getTextureManager().bindTexture(TEXTURE);
        int left = (this.width - this.xSize) / 2;
        int top = (this.height - this.ySize) / 2;
        this.blit(matrixStack, left, top, 0, 0, this.xSize, WALLET_HEIGHT);
        this.blit(matrixStack, left, top + WALLET_HEIGHT, 0, PLAYER_PART_V, this.xSize, PLAYER_PART_HEIGHT);
    }

    private void toggleAutoPickup() {
        Minecraft minecraft = Minecraft.getInstance();
        if (this.container.enchantItem(Objects.requireNonNull(minecraft.player), WalletContainer.AUTO_PICKUP_BUTTON)) {
            Objects.requireNonNull(minecraft.playerController).sendEnchantPacket(this.container.windowId, WalletContainer.AUTO_PICKUP_BUTTON);
        }
    }

    private class AutoPickupButton extends Button {

        private AutoPickupButton(int x, int y) {
            super(x, y, BUTTON_SIZE, BUTTON_SIZE, StringTextComponent.EMPTY, button -> WalletScreen.this.toggleAutoPickup());
        }

        @Override
        @SuppressWarnings("deprecation")
        public void renderWidget(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
            boolean enabled = WalletScreen.this.container.isAutoPickupEnabled(WalletScreen.this.playerInventory);
            RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
            Minecraft.getInstance().getTextureManager().bindTexture(BUTTON_TEXTURE);
            this.blit(matrixStack, this.x, this.y, enabled ? 0 : BUTTON_SIZE, this.isHovered() ? BUTTON_SIZE : 0, this.width, this.height);
        }
    }
}
