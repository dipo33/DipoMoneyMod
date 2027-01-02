package com.dipo33.moneymod.client.gui;

import com.dipo33.moneymod.MoneyMod;
import com.dipo33.moneymod.atm.AtmDisplay;
import com.dipo33.moneymod.atm.AtmState;
import com.dipo33.moneymod.client.gui.widget.AtmButton;
import com.dipo33.moneymod.client.gui.widget.AtmKeypad;
import com.dipo33.moneymod.client.gui.widget.ScrollingText;
import com.dipo33.moneymod.container.AtmContainer;
import com.dipo33.moneymod.container.ContainerHelper;
import com.dipo33.moneymod.network.ModPacketHandler;
import com.dipo33.moneymod.network.message.server.AtmActionMessage;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.inventory.ContainerScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import org.lwjgl.opengl.GL11;

import javax.annotation.Nullable;
import java.util.Objects;

public class AtmScreen extends ContainerScreen<AtmContainer> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(MoneyMod.MOD_ID, "textures/gui/container/atm.png");

    /**
     * Width of the panel without the keypad, which is what gets centred.
     */
    private static final int MAIN_PANEL_WIDTH = 176;

    private static final int LABEL_COLOR = 0x404040;
    private static final int DISPLAY_COLOR = 0xFFFFFF;

    /*
     * Positions relative to the screen's left and top edge.
     */
    private static final int LABEL_X = 8;
    private static final int TITLE_Y = 5;
    private static final int INVENTORY_LABEL_Y = 129;
    private static final int INPUT_LABEL_Y = 31;
    private static final int OUTPUT_LABEL_Y = 81;
    private static final int MESSAGE_X = 10;
    private static final int MESSAGE_Y = 17;
    private static final int MESSAGE_WIDTH = 156;
    private static final int MESSAGE_CLIP_BOTTOM = 28;
    private static final int MESSAGE_CLIP_HEIGHT = 14;
    private static final int AMOUNT_X = 185;
    private static final int PIN_CENTER_X = 209;
    private static final int TYPED_Y = 27;

    /*
     * Button positions relative to the middle of the window.
     */
    private static final int KEYPAD_LEFT = 95;
    private static final int KEYPAD_ZERO_ROW = -7;
    private static final int KEY_SPACING = 18;
    private static final int BACK_BUTTON_LEFT = 124;

    private final AtmKeypad keypad = new AtmKeypad();
    /**
     * Null until the server has said what to show.
     */
    @Nullable
    private AtmState state;
    @Nullable
    private ScrollingText message;

    public AtmScreen(AtmContainer container, PlayerInventory playerInventory, ITextComponent title) {
        super(container, playerInventory, title);
        this.xSize = 243;
        this.ySize = 222;
    }

    public static void receive(int windowId, AtmDisplay display) {
        final Screen screen = Minecraft.getInstance().currentScreen;
        if (screen instanceof AtmScreen && ((AtmScreen) screen).container.windowId == windowId)
            ((AtmScreen) screen).show(display);
    }

    private void show(AtmDisplay display) {
        final String[] arguments = display.arguments.clone();
        if (display.message.showsAmount())
            arguments[0] = localizeAmount(arguments[0]);

        final String text = translate(display.message.getTranslationName(), (Object[]) arguments);
        this.state = display.state;
        this.message = new ScrollingText(text, this.font, MESSAGE_WIDTH);
        this.keypad.clear();
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(matrixStack);
        super.render(matrixStack, mouseX, mouseY, partialTicks);
        this.renderHoveredTooltip(matrixStack, mouseX, mouseY);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(MatrixStack matrixStack, int mouseX, int mouseY) {
        drawLabels(matrixStack);
        if (state != null)
            this.font.drawString(matrixStack, getTypedText(), getTypedX(), TYPED_Y, DISPLAY_COLOR);
        if (message != null)
            drawMessage(matrixStack, message);
    }

    private void drawLabels(MatrixStack matrixStack) {
        this.font.drawString(matrixStack, this.title.getString(), LABEL_X, TITLE_Y, LABEL_COLOR);
        this.font.drawString(matrixStack, this.playerInventory.getDisplayName().getString(), LABEL_X, INVENTORY_LABEL_Y, LABEL_COLOR);
        this.font.drawString(matrixStack, translate("atm_in"), LABEL_X, INPUT_LABEL_Y, LABEL_COLOR);
        this.font.drawString(matrixStack, translate("atm_out"), LABEL_X, OUTPUT_LABEL_Y, LABEL_COLOR);
    }

    /**
     * Draws the message cut off at the edges of the ATM's display.
     */
    private void drawMessage(MatrixStack matrixStack, ScrollingText message) {
        final double scale = this.getMinecraft().getMainWindow().getGuiScaleFactor();
        final double windowHeight = this.getMinecraft().getMainWindow().getFramebufferHeight();
        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        GL11.glScissor((int) ((this.guiLeft + MESSAGE_X) * scale), (int) (windowHeight - (this.guiTop + MESSAGE_CLIP_BOTTOM) * scale),
            (int) (MESSAGE_WIDTH * scale), (int) (MESSAGE_CLIP_HEIGHT * scale));
        this.font.drawString(matrixStack, message.getText(), MESSAGE_X - message.getOffset(), MESSAGE_Y, DISPLAY_COLOR);
        GL11.glDisable(GL11.GL_SCISSOR_TEST);
    }

    private String localizeAmount(String amount) {
        return amount.replace(".", translate("atm_decimal_separator"));
    }

    private String translate(String name, Object... args) {
        return new TranslationTextComponent(ContainerHelper.getTranslationKey(name), args).getString();
    }

    private String getTypedText() {
        if (state == AtmState.MENU)
            return localizeAmount(keypad.getAmountText());
        return keypad.getMaskedPin();
    }

    private int getTypedX() {
        if (state == AtmState.MENU)
            return AMOUNT_X;
        // Centred once the PIN is complete, its width depends on the font
        return PIN_CENTER_X - this.font.getStringWidth(AtmKeypad.getFullPinMask()) / 2;
    }

    @Override
    @SuppressWarnings("deprecation")
    protected void drawGuiContainerBackgroundLayer(MatrixStack matrixStack, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.getMinecraft().getTextureManager().bindTexture(TEXTURE);
        this.blit(matrixStack, this.guiLeft, this.guiTop, 0, 0, this.xSize, this.ySize);
    }

    @Override
    protected void init() {
        super.init();
        this.guiLeft = (this.width - MAIN_PANEL_WIDTH) / 2;

        addKeypad();

        // Also reached when the window is resized, so this only asks for what to show
        send(AtmActionMessage.refresh(this.container.windowId));
    }

    private void addKeypad() {
        final int left = this.width / 2 + KEYPAD_LEFT;
        final int zeroRow = this.height / 2 + KEYPAD_ZERO_ROW;
        for (int digit = 1; digit <= 9; digit++) {
            addDigitButton(digit, left + (digit - 1) % 3 * KEY_SPACING, zeroRow - ((digit - 1) / 3 + 1) * KEY_SPACING);
        }
        addDigitButton(0, left, zeroRow);
        this.addButton(new AtmButton(left + KEY_SPACING, zeroRow, translate("atm_decimal_separator"), AtmButton.Style.PLAIN,
            button -> pressDot()));
        this.addButton(new AtmButton(left + 2 * KEY_SPACING, zeroRow, "C", AtmButton.Style.CLEAR, button -> keypad.clear()));
        this.addButton(new AtmButton(left, zeroRow + KEY_SPACING, "⬆", AtmButton.Style.CONFIRM, button -> confirm()));
        this.addButton(new AtmButton(this.width / 2 + BACK_BUTTON_LEFT, zeroRow + KEY_SPACING, "⬇", AtmButton.Style.BACK, button -> back()));
    }

    private void addDigitButton(int digit, int x, int y) {
        this.addButton(new AtmButton(x, y, Integer.toString(digit), AtmButton.Style.PLAIN, button -> pressDigit(digit)));
    }

    private void pressDigit(int digit) {
        if (state == null)
            return;

        if (state.isPinEntry())
            keypad.pressPinDigit(digit);
        else if (state == AtmState.MENU)
            keypad.pressAmountDigit(digit);
    }

    private void pressDot() {
        if (state == AtmState.MENU)
            keypad.pressDot();
    }

    /**
     * The green button: submits the PIN, or deposits from the menu.
     */
    private void confirm() {
        if (state == null)
            return;

        if (state == AtmState.MENU) {
            send(AtmActionMessage.deposit(this.container.windowId));
        } else if (state.isPinEntry() && keypad.isPinComplete()) {
            send(AtmActionMessage.submitPin(this.container.windowId, keypad.getPin()));
            keypad.clear();
        }
    }

    /**
     * The down button: withdraws from the menu, otherwise leaves the ATM.
     */
    private void back() {
        if (state != AtmState.MENU) {
            Objects.requireNonNull(this.getMinecraft().player).closeScreen();
        } else if (keypad.getAmountInCents() > 0) {
            send(AtmActionMessage.withdraw(this.container.windowId, keypad.getAmountInCents()));
            keypad.clear();
        }
    }

    private void send(AtmActionMessage action) {
        ModPacketHandler.INSTANCE.sendToServer(action);
    }
}
