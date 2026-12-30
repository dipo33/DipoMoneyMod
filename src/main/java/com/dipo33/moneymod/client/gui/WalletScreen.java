package com.dipo33.moneymod.client.gui;

import com.dipo33.moneymod.container.WalletContainer;
import com.dipo33.moneymod.init.ModItems;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class WalletScreen extends GuiContainer {

    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
    private final InventoryPlayer playerInventory;

    public WalletScreen(InventoryPlayer playerInventory, EnumHand hand) {
        super(new WalletContainer(playerInventory, hand));
        this.playerInventory = playerInventory;
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        ItemStack wallet = playerInventory.player.getHeldItemMainhand();
        if (!playerInventory.player.getHeldItemOffhand().isEmpty())
            if (playerInventory.player.getHeldItemOffhand().getItem() == ModItems.WALLET)
                wallet = playerInventory.player.getHeldItemOffhand();

        this.fontRenderer.drawString(wallet.getDisplayName(), 8, 5, 4210752);
        this.fontRenderer.drawString(I18n.format(this.playerInventory.getName()), 8, this.ySize - 93, 4210752);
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

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        super.drawScreen(mouseX, mouseY, partialTicks);
        this.renderHoveredToolTip(mouseX, mouseY);
    }
}
