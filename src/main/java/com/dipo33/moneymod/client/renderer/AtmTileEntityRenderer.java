package com.dipo33.moneymod.client.renderer;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.client.model.AtmModel;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class AtmTileEntityRenderer extends TileEntitySpecialRenderer {

    private static final ResourceLocation TEXTURE = new ResourceLocation(MoneyMod.MOD_ID, "textures/model/atm.png");
    private static final float MODEL_SCALE = 1F / 16F;

    private final AtmModel model = new AtmModel();

    @Override
    public void renderTileEntityAt(TileEntity tile, double x, double y, double z, float partialTicks) {
        renderAtm(x, y, z, tile.getWorldObj().getBlockMetadata(tile.xCoord, tile.yCoord, tile.zCoord));
    }

    void renderAtm(double x, double y, double z, int metadata) {
        GL11.glPushMatrix();
        GL11.glTranslated(x + 0.5, y + 1.5, z + 0.5);
        GL11.glRotated(180, 0, 0, 1);
        GL11.glRotated(metadata * 90, 0, 1, 0);
        bindTexture(TEXTURE);
        model.renderModel(MODEL_SCALE);
        GL11.glPopMatrix();
    }
}
