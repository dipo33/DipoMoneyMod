package com.dipo33.moneymod.client.renderer;

import net.minecraft.item.ItemStack;
import net.minecraftforge.client.IItemRenderer;

public class AtmItemRenderer implements IItemRenderer {

    /** The metadata of the placed ATM whose rotation the item uses. */
    private static final int ITEM_METADATA = 1;

    private final AtmTileEntityRenderer atmRenderer;

    public AtmItemRenderer(AtmTileEntityRenderer atmRenderer) {
        this.atmRenderer = atmRenderer;
    }

    @Override
    public boolean handleRenderType(ItemStack item, ItemRenderType type) {
        return true;
    }

    @Override
    public boolean shouldUseRenderHelper(ItemRenderType type, ItemStack item, ItemRendererHelper helper) {
        return true;
    }

    @Override
    public void renderItem(ItemRenderType type, ItemStack item, Object... data) {
        atmRenderer.renderAtm(0, 0, 0, ITEM_METADATA);
    }
}
