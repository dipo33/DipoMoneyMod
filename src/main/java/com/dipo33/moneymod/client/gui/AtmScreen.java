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
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import javax.annotation.Nullable;
import java.awt.Rectangle;

public class AtmScreen extends GuiContainer {

    private static final ResourceLocation TEXTURE = new ResourceLocation(MoneyMod.MOD_ID, "textures/gui/container/atm.png");

    /**
     * Width of the panel without the keypad, which is what gets centred.
     */
    private static final int MAIN_PANEL_WIDTH = 176;

    /*
     * The keypad's panel, relative to the screen's left and top edge.
     */
    private static final int KEYPAD_PANEL_X = 177;
    private static final int KEYPAD_PANEL_Y = 10;
    private static final int KEYPAD_PANEL_WIDTH = 66;
    private static final int KEYPAD_PANEL_HEIGHT = 135;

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

    private final InventoryPlayer playerInventory;
    private final AtmContainer container;
    private final AtmKeypad keypad = new AtmKeypad();
    /**
     * Null until the server has said what to show.
     */
    @Nullable
    private AtmState state;
    @Nullable
    private ScrollingText message;
    private boolean needsRefresh;

    public AtmScreen(InventoryPlayer playerInventory, AtmContainer container) {
        super(container);
        this.playerInventory = playerInventory;
        this.container = container;
        this.xSize = 243;
        this.ySize = 222;
    }

    public static void receive(int windowId, AtmDisplay display) {
        final GuiScreen screen = Minecraft.getMinecraft().currentScreen;
        if (screen instanceof AtmScreen && ((AtmScreen) screen).container.windowId == windowId)
            ((AtmScreen) screen).show(display);
    }

    public Rectangle getKeypadPanelArea() {
        return new Rectangle(this.guiLeft + KEYPAD_PANEL_X, this.guiTop + KEYPAD_PANEL_Y,
            KEYPAD_PANEL_WIDTH, KEYPAD_PANEL_HEIGHT);
    }

    private void show(AtmDisplay display) {
        final String[] arguments = display.arguments.clone();
        if (display.message.showsAmount())
            arguments[0] = localizeAmount(arguments[0]);

        final String text = translate(display.message.getTranslationName(), (Object[]) arguments);
        this.state = display.state;
        this.message = new ScrollingText(text, this.fontRendererObj, MESSAGE_WIDTH);
        this.keypad.clear();
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        drawLabels();
        if (state != null)
            this.fontRendererObj.drawString(getTypedText(), getTypedX(), TYPED_Y, DISPLAY_COLOR);
        if (message != null)
            drawMessage(message);
    }

    private void drawLabels() {
        this.fontRendererObj.drawString(getTitle(), LABEL_X, TITLE_Y, LABEL_COLOR);
        this.fontRendererObj.drawString(I18n.format(this.playerInventory.getInventoryName()), LABEL_X, INVENTORY_LABEL_Y, LABEL_COLOR);
        this.fontRendererObj.drawString(translate("atm_in"), LABEL_X, INPUT_LABEL_Y, LABEL_COLOR);
        this.fontRendererObj.drawString(translate("atm_out"), LABEL_X, OUTPUT_LABEL_Y, LABEL_COLOR);
    }

    private String getTitle() {
        final AtmTileEntity atm = this.container.getTileEntity();
        return atm.hasCustomInventoryName() ? atm.getInventoryName() : I18n.format(atm.getInventoryName());
    }

    /**
     * Draws the message cut off at the edges of the ATM's display.
     */
    private void drawMessage(ScrollingText message) {
        final int scale = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight).getScaleFactor();
        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        GL11.glScissor((this.guiLeft + MESSAGE_X) * scale, this.mc.displayHeight - (this.guiTop + MESSAGE_CLIP_BOTTOM) * scale,
            MESSAGE_WIDTH * scale, MESSAGE_CLIP_HEIGHT * scale);
        this.fontRendererObj.drawString(message.getText(), MESSAGE_X - message.getOffset(), MESSAGE_Y, DISPLAY_COLOR);
        GL11.glDisable(GL11.GL_SCISSOR_TEST);
    }

    private String localizeAmount(String amount) {
        return amount.replace(".", translate("atm_decimal_separator"));
    }

    private String translate(String name, Object... args) {
        return I18n.format(ContainerHelper.getTranslationKey(name), args);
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
        return PIN_CENTER_X - this.fontRendererObj.getStringWidth(AtmKeypad.getFullPinMask()) / 2;
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(TEXTURE);
        this.drawTexturedModalRect(this.guiLeft, this.guiTop, 0, 0, this.xSize, this.ySize);
    }

    @Override
    public void initGui() {
        super.initGui();
        this.guiLeft = (this.width - MAIN_PANEL_WIDTH) / 2;

        addKeypad();

        this.needsRefresh = true;
    }

    @Override
    public void updateScreen() {
        super.updateScreen();

        // Forge only sets the window id once the screen is open, so this can't be sent from initGui
        if (needsRefresh) {
            needsRefresh = false;
            send(AtmActionMessage.refresh(this.container.windowId));
        }
    }

    private void addKeypad() {
        final int left = this.width / 2 + KEYPAD_LEFT;
        final int zeroRow = this.height / 2 + KEYPAD_ZERO_ROW;
        for (int digit = 1; digit <= 9; digit++) {
            addDigitButton(digit, left + (digit - 1) % 3 * KEY_SPACING, zeroRow - ((digit - 1) / 3 + 1) * KEY_SPACING);
        }
        addDigitButton(0, left, zeroRow);
        addAtmButton(left + KEY_SPACING, zeroRow, translate("atm_decimal_separator"), AtmButton.Style.PLAIN, this::pressDot);
        addAtmButton(left + 2 * KEY_SPACING, zeroRow, "C", AtmButton.Style.CLEAR, keypad::clear);
        addAtmButton(left, zeroRow + KEY_SPACING, "⬆", AtmButton.Style.CONFIRM, this::confirm);
        addAtmButton(this.width / 2 + BACK_BUTTON_LEFT, zeroRow + KEY_SPACING, "⬇", AtmButton.Style.BACK, this::back);
    }

    private void addDigitButton(int digit, int x, int y) {
        addAtmButton(x, y, Integer.toString(digit), AtmButton.Style.PLAIN, () -> pressDigit(digit));
    }

    @SuppressWarnings("unchecked")
    private void addAtmButton(int x, int y, String text, AtmButton.Style style, Runnable onPress) {
        this.buttonList.add(new AtmButton(this.buttonList.size(), x, y, text, style, onPress));
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        ((AtmButton) button).press();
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
            this.mc.thePlayer.closeScreen();
        } else if (keypad.getAmountInCents() > 0) {
            send(AtmActionMessage.withdraw(this.container.windowId, keypad.getAmountInCents()));
            keypad.clear();
        }
    }

    private void send(AtmActionMessage action) {
        ModPacketHandler.sendToServer(action);
    }
}
