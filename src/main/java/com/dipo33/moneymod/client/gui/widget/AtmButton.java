package com.dipo33.moneymod.client.gui.widget;

import com.dipo33.moneymod.MoneyMod;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;

public class AtmButton extends Button {

    private static final ResourceLocation BUTTON_TEXTURES = new ResourceLocation(MoneyMod.MOD_ID,
        "textures/gui/container/atm.png");
    private static final int HEIGHT = 16;
    private static final int TEXTURE_Y = 225;
    /*
     * Order of the looks in the texture.
     */
    private static final int PRESSED = 0;
    private static final int IDLE = 1;
    private static final int HOVERED = 2;

    private final int textureX;
    private boolean isClicked = false;

    public AtmButton(int x, int y, String text, Style style, Button.IPressable onPress) {
        super(x, y, style.width, HEIGHT, text, onPress);
        this.textureX = style.textureX;
    }

    @Override
    public void renderButton(int p_renderButton_1_, int p_renderButton_2_, float p_renderButton_3_) {
        Minecraft minecraft = Minecraft.getInstance();
        FontRenderer fontrenderer = minecraft.fontRenderer;
        minecraft.getTextureManager().bindTexture(BUTTON_TEXTURES);
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        // idk
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);

        this.blit(this.x, this.y, this.textureX + this.width * getState(), TEXTURE_Y, this.width, this.height);
        this.renderBg(minecraft, p_renderButton_1_, p_renderButton_2_);
        int j = getFGColor();
        this.drawCenteredString(fontrenderer, this.getMessage(), this.x + this.width / 2, this.y + (this.height - 8) / 2, j | MathHelper.ceil(this.alpha * 255.0F) << 24);
    }

    @Override
    public void onClick(double p_onClick_1_, double p_onClick_3_) {
        super.onClick(p_onClick_1_, p_onClick_3_);
        this.isClicked = true;
    }

    @Override
    public void onRelease(double p_onRelease_1_, double p_onRelease_3_) {
        super.onRelease(p_onRelease_1_, p_onRelease_3_);
        this.isClicked = false;
    }

    private int getState() {
        if (isHovered())
            return isClicked ? PRESSED : HOVERED;
        isClicked = false;
        return IDLE;
    }

    public enum Style {
        PLAIN(0, 16),
        CLEAR(48, 16),
        CONFIRM(96, 23),
        BACK(165, 23);

        private final int textureX;
        private final int width;

        Style(int textureX, int width) {
            this.textureX = textureX;
            this.width = width;
        }
    }
}
