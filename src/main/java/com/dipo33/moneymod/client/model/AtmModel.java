package com.dipo33.moneymod.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class AtmModel extends ModelBase {

    private final ModelRenderer bottom;
    private final ModelRenderer top;
    private final ModelRenderer back;
    private final ModelRenderer leftSide;
    private final ModelRenderer rightSide;
    private final ModelRenderer wall;
    private final ModelRenderer display;
    private final ModelRenderer topCorner;
    private final ModelRenderer bottomCorner;

    public AtmModel() {
        textureWidth = 128;
        textureHeight = 32;

        bottom = createPart(0, 0, -8F, 23F, -8F, 16, 1, 16);
        top = createPart(0, 64, -8F, 8F, -8F, 16, 1, 16);
        back = createPart(94, 17, -8F, 9F, 7F, 16, 14, 1);
        leftSide = createPart(30, 3, -8F, 9F, -8F, 1, 14, 15);
        rightSide = createPart(62, 3, 7F, 9F, -8F, 1, 14, 15);
        wall = createPart(0, 5, 2F, 9F, -6F, 5, 14, 13);
        display = createPart(49, 1, -7F, 13F, -2F, 9, 6, 3);
        topCorner = createPart(114, 4, -7F, 9F, -6F, 9, 6, 1);
        topCorner.rotateAngleX = (float) Math.toRadians(45);
        bottomCorner = createPart(2, 3, -7F, 17F, -2F, 9, 7, 1);
        bottomCorner.rotateAngleX = (float) Math.toRadians(-22.5);
    }

    public void renderModel(float scale) {
        bottom.render(scale);
        top.render(scale);
        back.render(scale);
        leftSide.render(scale);
        rightSide.render(scale);
        wall.render(scale);
        display.render(scale);
        topCorner.render(scale);
        bottomCorner.render(scale);
    }

    private ModelRenderer createPart(int textureX, int textureY, float x, float y, float z, int width, int height, int depth) {
        final ModelRenderer part = new ModelRenderer(this, textureX, textureY);
        part.addBox(0F, 0F, 0F, width, height, depth);
        part.setRotationPoint(x, y, z);
        return part;
    }
}
