package com.dipo33.moneymod.client.font;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.resource.ISelectiveResourceReloadListener;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * Replaces the game's small euro sign with one matching the rest of the default font, as in newer Minecraft versions.
 * The sign comes from a page of the Unicode font, so only its cell of that page is repainted.
 */
public final class EuroGlyph {

    private static final char EURO = '€';
    private static final ResourceLocation PAGE = new ResourceLocation(String.format("textures/font/unicode_page_%02x.png", EURO >> 8));
    private static final String[] PIXELS = {
        "..###.",
        ".#...#",
        "####..",
        ".#....",
        "####..",
        ".#...#",
        "..###.",
    };

    private static final int PAGE_SIZE = 256;
    private static final int CELL_SIZE = 16;
    // The Unicode font is drawn at half the size, so one pixel of the default font takes two
    private static final int PIXEL_SIZE = 2;
    private static final int FIRST_COLUMN = 0;
    private static final int LAST_COLUMN = PIXELS[0].length() * PIXEL_SIZE - 1;
    private static final int WHITE = 0xFFFFFFFF;

    public static void install() {
        final Minecraft minecraft = Minecraft.getMinecraft();
        minecraft.getTextureManager().loadTexture(PAGE, new PatchedPage());

        final byte[] glyphWidths = ObfuscationReflectionHelper.getPrivateValue(FontRenderer.class, minecraft.fontRenderer, "field_78287_e");
        // The font renderer reads the widths again on every resource reload, and this runs after it
        final ISelectiveResourceReloadListener widenGlyph = (resources, types) -> glyphWidths[EURO] = (byte) (FIRST_COLUMN << 4 | LAST_COLUMN);
        ((IReloadableResourceManager) minecraft.getResourceManager()).registerReloadListener(widenGlyph);
    }

    private static void paint(BufferedImage page) {
        // Resource packs may have a bigger page
        final int scale = page.getWidth() / PAGE_SIZE;
        final int left = EURO % CELL_SIZE * CELL_SIZE * scale;
        final int top = (EURO & 0xFF) / CELL_SIZE * CELL_SIZE * scale;

        for (int y = 0; y < CELL_SIZE * scale; y++) {
            for (int x = 0; x < CELL_SIZE * scale; x++) {
                final int column = x / (PIXEL_SIZE * scale);
                final int row = y / (PIXEL_SIZE * scale);
                final boolean filled = row < PIXELS.length && column < PIXELS[row].length() && PIXELS[row].charAt(column) == '#';
                page.setRGB(left + x, top + y, filled ? WHITE : 0);
            }
        }
    }

    private static class PatchedPage extends AbstractTexture {

        @Override
        public void loadTexture(IResourceManager resourceManager) throws IOException {
            deleteGlTexture();
            try (IResource resource = resourceManager.getResource(PAGE)) {
                final BufferedImage original = TextureUtil.readBufferedImage(resource.getInputStream());
                final BufferedImage page = new BufferedImage(original.getWidth(), original.getHeight(), BufferedImage.TYPE_INT_ARGB);
                page.getGraphics().drawImage(original, 0, 0, null);
                paint(page);
                TextureUtil.uploadTextureImage(getGlTextureId(), page);
            }
        }
    }
}
