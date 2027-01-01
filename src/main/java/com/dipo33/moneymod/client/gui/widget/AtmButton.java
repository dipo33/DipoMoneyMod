package com.dipo33.moneymod.client.gui.widget;

import com.dipo33.moneymod.MoneyMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public class AtmButton extends GuiButton {

    private static final ResourceLocation TEXTURE = new ResourceLocation(MoneyMod.MOD_ID, "textures/gui/container/atm.png");
    private static final int HEIGHT = 16;
    private static final int TEXTURE_Y = 225;
    private static final int TEXT_HEIGHT = 8;
    private static final int TEXT_COLOR = 0xFFFFFF;
    /*
     * Order of the looks in the texture.
     */
    private static final int PRESSED = 0;
    private static final int IDLE = 1;
    private static final int HOVERED = 2;

    private final int textureX;
    private final Runnable onPress;
    private boolean isPressed = false;

    public AtmButton(int id, int x, int y, String text, Style style, Runnable onPress) {
        super(id, x, y, style.width, HEIGHT, text);
        this.textureX = style.textureX;
        this.onPress = onPress;
    }

    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        if (!this.visible)
            return;

        this.hovered = mouseX >= this.x && mouseY >= this.y && mouseX < this.x + this.width && mouseY < this.y + this.height;
        // Releasing the mouse outside the screen's window doesn't always reach onRelease
        if (!this.hovered)
            isPressed = false;

        final Minecraft minecraft = Minecraft.getInstance();
        drawBackground(minecraft);
        drawLabel(minecraft);
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        this.isPressed = true;
        onPress.run();
    }

    @Override
    public void onRelease(double mouseX, double mouseY) {
        this.isPressed = false;
    }

    private void drawBackground(Minecraft minecraft) {
        minecraft.getTextureManager().bindTexture(TEXTURE);
        GlStateManager.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.enableBlend();
        GlStateManager.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA,
            GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        this.drawTexturedModalRect(this.x, this.y, this.textureX + this.width * getLook(), TEXTURE_Y, this.width, this.height);
    }

    private void drawLabel(Minecraft minecraft) {
        this.drawCenteredString(minecraft.fontRenderer, this.displayString,
            this.x + this.width / 2, this.y + (this.height - TEXT_HEIGHT) / 2, TEXT_COLOR);
    }

    private int getLook() {
        if (isPressed)
            return PRESSED;
        return this.hovered ? HOVERED : IDLE;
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
