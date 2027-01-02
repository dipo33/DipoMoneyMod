package com.dipo33.moneymod.atm;

import com.dipo33.moneymod.item.CreditCardData;
import com.dipo33.moneymod.migration.LegacyCreditCard;
import com.dipo33.moneymod.tileentity.AtmTileEntity;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.regex.Pattern;

/**
 * One player's use of an ATM. Lives on the server, which is the only side that decides what may happen.
 * Actions that don't fit the current state are ignored.
 */
public class AtmSession {

    public static final int PIN_LENGTH = 4;

    private static final int MAX_ATTEMPTS = 3;
    private static final Pattern PIN_PATTERN = Pattern.compile("\\d{" + PIN_LENGTH + "}");
    private static final Logger LOGGER = LogManager.getLogger();

    private final EntityPlayerMP player;
    private final ItemStack card;
    /**
     * Player inventory index of the card.
     */
    private final int cardSlot;
    private final AtmTileEntity atm;
    private String chosenPin;
    private AtmDisplay display;
    private int shownBalance;

    public AtmSession(EntityPlayerMP player, ItemStack card, AtmTileEntity atm) {
        this.player = player;
        this.card = card;
        this.cardSlot = player.inventory.currentItem;
        this.atm = atm;

        LegacyCreditCard.upgrade(card, player.worldObj);
        final CreditCardData info = getCardInfo();
        if (info.hasOwner() && getAccounts().hasAccount(info.getOwner()) && getAccounts().getCardPIN(info.getCardNumber()) != null) {
            final String ownerName = getAccounts().getPlayerName(info.getOwner());
            info.setOwnerName(ownerName);
            if (info.getFailedAttempts() == 0)
                show(AtmState.ENTER_PIN, AtmMessage.LOGIN, ownerName);
            else
                show(AtmState.ENTER_PIN, AtmMessage.LOGIN_ATTEMPTS_LEFT, ownerName, Integer.toString(MAX_ATTEMPTS - info.getFailedAttempts()));
        } else {
            show(AtmState.CHOOSE_PIN, AtmMessage.CHOOSE_PIN);
        }
    }

    public AtmDisplay getDisplay() {
        return display;
    }

    public EntityPlayerMP getPlayer() {
        return player;
    }

    /**
     * Updates the display if the balance changed since it was shown, such as by another card at another ATM.
     *
     * @return whether the display changed
     */
    public boolean refreshBalance() {
        // The card may have left the hand just before the ATM closes, it has no data then
        if (display.state != AtmState.MENU || card.stackSize == 0 || getBalance() == shownBalance)
            return false;

        showBalance(AtmMessage.BALANCE);
        return true;
    }

    public void submitPin(String pin) {
        if (!PIN_PATTERN.matcher(pin).matches())
            return;

        switch (display.state) {
            case CHOOSE_PIN:
                chosenPin = pin;
                show(AtmState.REPEAT_PIN, AtmMessage.REPEAT_PIN);
                break;
            case REPEAT_PIN:
                signCard(pin);
                break;
            case ENTER_PIN:
                logIn(pin);
                break;
        }
    }

    public void deposit() {
        if (display.state != AtmState.MENU)
            return;

        final int value = atm.getDepositValue();
        if (value > Integer.MAX_VALUE - getBalance()) {
            showBalance(AtmMessage.BALANCE_FULL);
            return;
        }

        getAccounts().deposit(getCardInfo().getOwner(), atm.deposit());
        showBalance(AtmMessage.BALANCE);
    }

    public void withdraw(int amount) {
        if (display.state != AtmState.MENU || amount <= 0)
            return;

        if (amount > getBalance()) {
            showBalance(AtmMessage.NOT_ENOUGH_MONEY);
            return;
        }

        // What doesn't fit in the output stays in the account
        final int leftover = atm.withdraw(amount);
        getAccounts().withdraw(getCardInfo().getOwner(), amount - leftover);
        showBalance(AtmMessage.BALANCE);
    }

    private void signCard(String pin) {
        if (!pin.equals(chosenPin)) {
            show(AtmState.CHOOSE_PIN, AtmMessage.PIN_MISMATCH);
            return;
        }

        final CreditCardData info = getCardInfo();
        info.init(player.getUniqueID(), player.worldObj);
        info.setOwnerName(getAccounts().getPlayerName(info.getOwner()));
        getAccounts().setCardPIN(info.getCardNumber(), pin);
        showBalance(AtmMessage.BALANCE);
    }

    private void logIn(String pin) {
        final CreditCardData info = getCardInfo();
        if (pin.equals(getAccounts().getCardPIN(info.getCardNumber()))) {
            info.setFailedAttempts(0);
            showBalance(AtmMessage.BALANCE);
            return;
        }

        info.setFailedAttempts(info.getFailedAttempts() + 1);
        final int attemptsLeft = MAX_ATTEMPTS - info.getFailedAttempts();
        if (attemptsLeft > 0) {
            show(AtmState.ENTER_PIN, AtmMessage.WRONG_PIN, Integer.toString(attemptsLeft));
            return;
        }

        LOGGER.info("{} lost card {} to an ATM after too many wrong PINs", player.getGameProfile().getName(), info.getCardNumber());
        card.stackSize = 0;
        player.inventory.setInventorySlotContents(cardSlot, null);
        show(AtmState.BLOCKED, AtmMessage.CARD_BLOCKED, Integer.toString(MAX_ATTEMPTS));
    }

    private void show(AtmState state, AtmMessage message, String... arguments) {
        display = new AtmDisplay(state, message, arguments);
    }

    private void showBalance(AtmMessage message) {
        shownBalance = getBalance();
        show(AtmState.MENU, message, String.format("%d.%02d", shownBalance / 100, shownBalance % 100));
    }

    private int getBalance() {
        return getAccounts().getBalance(getCardInfo().getOwner());
    }

    private CreditCardData getCardInfo() {
        return CreditCardData.get(card);
    }

    private AccountWorldSavedData getAccounts() {
        return AccountWorldSavedData.get(player.worldObj);
    }
}
