package com.dipo33.moneymod.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class AtmModel extends ModelBase {

    ModelRenderer bottom;
    ModelRenderer top;
    ModelRenderer back;
    ModelRenderer leftSide;
    ModelRenderer rightSide;
    ModelRenderer wall;
    ModelRenderer display;
    ModelRenderer topCorner;
    ModelRenderer bottomCorner;

    public AtmModel() {
        textureWidth = 128;
        textureHeight = 32;

        bottom = new ModelRenderer(this, 0, 0);
        bottom.addBox(0F, 0F, 0F, 16, 1, 16);
        bottom.setRotationPoint(-8F, 23F, -8F);
        bottom.setTextureSize(128, 32);
        bottom.mirror = true;
        setRotation(bottom, 0F, 0F, 0F);
        top = new ModelRenderer(this, 0, 64);
        top.addBox(0F, 0F, 0F, 16, 1, 16);
        top.setRotationPoint(-8F, 8F, -8F);
        top.setTextureSize(128, 32);
        top.mirror = true;
        setRotation(top, 0F, 0F, 0F);
        back = new ModelRenderer(this, 94, 17);
        back.addBox(0F, 0F, 0F, 16, 14, 1);
        back.setRotationPoint(-8F, 9F, 7F);
        back.setTextureSize(128, 32);
        back.mirror = true;
        setRotation(back, 0F, 0F, 0F);
        leftSide = new ModelRenderer(this, 30, 3);
        leftSide.addBox(0F, 0F, 0F, 1, 14, 15);
        leftSide.setRotationPoint(-8F, 9F, -8F);
        leftSide.setTextureSize(128, 32);
        leftSide.mirror = true;
        setRotation(leftSide, 0F, 0F, 0F);
        rightSide = new ModelRenderer(this, 62, 3);
        rightSide.addBox(0F, 0F, 0F, 1, 14, 15);
        rightSide.setRotationPoint(7F, 9F, -8F);
        rightSide.setTextureSize(128, 32);
        rightSide.mirror = true;
        setRotation(rightSide, 0F, 0F, 0F);
        wall = new ModelRenderer(this, 0, 5);
        wall.addBox(0F, 0F, 0F, 5, 14, 13);
        wall.setRotationPoint(2F, 9F, -6F);
        wall.setTextureSize(128, 32);
        wall.mirror = true;
        setRotation(wall, 0F, 0F, 0F);
        display = new ModelRenderer(this, 49, 1);
        display.addBox(0F, 0F, 0F, 9, 6, 3);
        display.setRotationPoint(-7F, 13F, -2F);
        display.setTextureSize(128, 32);
        display.mirror = true;
        setRotation(display, 0F, 0F, 0F);
        topCorner = new ModelRenderer(this, 114, 4);
        topCorner.addBox(0F, 0F, 0F, 9, 6, 1);
        topCorner.setRotationPoint(-7F, 9F, -6F);
        topCorner.setTextureSize(128, 32);
        topCorner.mirror = true;
        setRotation(topCorner, 0.7853982F, 0F, 0F);
        bottomCorner = new ModelRenderer(this, 2, 3);
        bottomCorner.addBox(0F, 0F, 0F, 9, 7, 1);
        bottomCorner.setRotationPoint(-7F, 17F, -2F);
        bottomCorner.setTextureSize(128, 32);
        bottomCorner.mirror = true;
        setRotation(bottomCorner, -0.3926991F, 0F, 0F);
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        bottom.render(f5);
        top.render(f5);
        back.render(f5);
        leftSide.render(f5);
        rightSide.render(f5);
        wall.render(f5);
        display.render(f5);
        topCorner.render(f5);
        bottomCorner.render(f5);
    }

    public void renderModel(float f) {
        bottom.render(f);
        top.render(f);
        back.render(f);
        leftSide.render(f);
        rightSide.render(f);
        wall.render(f);
        display.render(f);
        topCorner.render(f);
        bottomCorner.render(f);
    }

    private void setRotation(ModelRenderer model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }

    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
        super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
    }

}