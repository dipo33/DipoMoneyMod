package com.dipo33.moneymod.client.gui.widget;

import com.dipo33.moneymod.MoneyMod;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.StringTextComponent;

public class AtmButton extends Button {

    private static final ResourceLocation TEXTURE = new ResourceLocation(MoneyMod.MOD_ID, "textures/gui/container/atm.png");
    private static final int HEIGHT = 16;
    private static final int TEXTURE_Y = 225;
    private static final int TEXT_HEIGHT = 8;
    /*
     * Order of the looks in the texture.
     */
    private static final int PRESSED = 0;
    private static final int IDLE = 1;
    private static final int HOVERED = 2;

    private final int textureX;
    private boolean isPressed = false;

    public AtmButton(int x, int y, String text, Style style, IPressable onPress) {
        super(x, y, style.width, HEIGHT, new StringTextComponent(text), onPress);
        this.textureX = style.textureX;
    }

    @Override
    public void renderWidget(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        // Releasing the mouse outside the button doesn't reach onRelease
        if (!isHovered())
            isPressed = false;

        drawBackground(matrixStack);
        drawLabel(matrixStack);
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        super.onClick(mouseX, mouseY);
        this.isPressed = true;
    }

    @Override
    public void onRelease(double mouseX, double mouseY) {
        super.onRelease(mouseX, mouseY);
        this.isPressed = false;
    }

    @SuppressWarnings("deprecation")
    private void drawBackground(MatrixStack matrixStack) {
        Minecraft.getInstance().getTextureManager().bindTexture(TEXTURE);
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        this.blit(matrixStack, this.x, this.y, this.textureX + this.width * getLook(), TEXTURE_Y, this.width, this.height);
    }

    private void drawLabel(MatrixStack matrixStack) {
        final int color = getFGColor() | MathHelper.ceil(this.alpha * 255.0F) << 24;
        drawCenteredString(matrixStack, Minecraft.getInstance().fontRenderer, this.getMessage(),
            this.x + this.width / 2, this.y + (this.height - TEXT_HEIGHT) / 2, color);
    }

    private int getLook() {
        if (isPressed)
            return PRESSED;
        return isHovered() ? HOVERED : IDLE;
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
