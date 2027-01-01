package com.dipo33.moneymod.client.gui.widget;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;

/**
 * A line of text that scrolls round if it doesn't fit its width.
 */
public class ScrollingText {

    private static final String GAP = "        ";
    private static final int START_DELAY_MILLIS = 1500;
    private static final int MILLIS_PER_PIXEL = 20;

    private final String text;
    private final long createdAt = Minecraft.getSystemTime();
    /**
     * Pixels after which the text repeats, 0 if it doesn't scroll.
     */
    private final int loopWidth;

    public ScrollingText(String text, FontRenderer font, int width) {
        final boolean fits = font.getStringWidth(text) <= width;
        this.text = fits ? text : text + GAP + text;
        this.loopWidth = fits ? 0 : font.getStringWidth(text + GAP);
    }

    public String getText() {
        return text;
    }

    public int getOffset() {
        if (loopWidth == 0)
            return 0;

        final long scrollingFor = Math.max(Minecraft.getSystemTime() - createdAt - START_DELAY_MILLIS, 0);
        return (int) (scrollingFor / MILLIS_PER_PIXEL % loopWidth);
    }
}
