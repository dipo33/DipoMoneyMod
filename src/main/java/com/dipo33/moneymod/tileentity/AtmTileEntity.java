package com.dipo33.moneymod.tileentity;

import com.dipo33.moneymod.capability.ICreditCardInfo;
import com.dipo33.moneymod.capability.provider.CreditCardProvider;
import com.dipo33.moneymod.migration.LegacyCreditCard;
import com.dipo33.moneymod.network.message.client.AtmMovingTextMessage;
import com.dipo33.moneymod.util.MoneyUtils;
import com.dipo33.moneymod.world.AccountWorldSavedData;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketSetSlot;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.RangedWrapper;

import javax.annotation.Nullable;
import java.util.Objects;

public class AtmTileEntity extends TileEntity implements ICapabilityProvider {

    public static final int INV_SIZE = 36;

    private final ItemStackHandler inventory = new ItemStackHandler(INV_SIZE) {
        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return MoneyUtils.hasMonetaryValue(stack);
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            // ItemStackHandler doesn't check isItemValid on its own
            return isItemValid(slot, stack) ? super.insertItem(slot, stack, simulate) : stack;
        }

        @Override
        protected void onContentsChanged(int slot) {
            markDirty();
        }
    };
    private final IItemHandler inputInventory = new RangedWrapper(inventory, 0, 18) {
        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return ItemStack.EMPTY;
        }
    };
    private final IItemHandler outputInventory = new RangedWrapper(inventory, 18, 36) {
        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            return stack;
        }
    };
    public boolean openable = true;
    public int attempts = 3;
    private String customName;
    private EntityPlayer user;
    private EnumHand hand;

    public void withdrawMoney(ItemStack stack, EntityPlayer player, int x, int y, int z) {
        IItemHandler inventory = Objects.requireNonNull(this.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null));
        for (int i = 18; i < 36; i++) {
            if (stack.isEmpty())
                return;
            stack = inventory.insertItem(i, stack, false);
            ((EntityPlayerMP) player).connection.sendPacket(new SPacketSetSlot(player.openContainer.windowId, i, inventory.getStackInSlot(i)));
        }

        if (!stack.isEmpty()) {
            EntityItem item = new EntityItem(player.world, x, y, z, stack);
            player.world.spawnEntity(item);
        }
        markDirty();
    }

    public int depositMoney(EntityPlayer player) {
        int balance = 0;
        IItemHandler inventory = Objects.requireNonNull(this.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null));

        for (int i = 0; i < 18; i++) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (!MoneyUtils.hasMonetaryValue(stack))
                continue;

            balance += MoneyUtils.getValueInCents(stack);
            inventory.extractItem(i, 64, false);
            ((EntityPlayerMP) player).connection.sendPacket(new SPacketSetSlot(player.openContainer.windowId, i, ItemStack.EMPTY));
        }
        markDirty();

        return balance;
    }

    @Override
    public NBTTagCompound getUpdateTag() {
        NBTTagCompound nbt = super.getUpdateTag();
        if (hasCustomName()) {
            nbt.setString("CustomName", this.customName);
        }
        return nbt;
    }

    @Override
    public void handleUpdateTag(NBTTagCompound tag) {
        if (tag.hasKey("CustomName"))
            this.customName = tag.getString("CustomName");
        super.handleUpdateTag(tag);
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        this.inventory.deserializeNBT(compound.getCompoundTag("Inventory"));
        if (compound.hasKey("CustomName")) {
            this.customName = compound.getString("CustomName");
        }
        super.readFromNBT(compound);
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        compound.setTag("Inventory", this.inventory.serializeNBT());
        if (this.hasCustomName()) {
            compound.setString("CustomName", this.customName);
        }
        return super.writeToNBT(compound);
    }

    @Override
    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
    }

    @Override
    @Nullable
    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing facing) {
        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY)
            return null;

        IItemHandler handler = inventory;
        if (facing != null)
            handler = facing == EnumFacing.DOWN ? outputInventory : inputInventory;
        return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(handler);
    }

    public void setUser(EntityPlayer user, EnumHand hand) {
        this.user = user;
        this.hand = hand;
    }

    public EnumHand getHand() {
        return hand;
    }

    public IMessage init() {
        ItemStack creditCard = user.getHeldItem(this.hand);
        LegacyCreditCard.upgrade(creditCard, user.world);

        ICreditCardInfo card = CreditCardProvider.get(creditCard);
        if (!card.hasOwner())
            return new AtmMovingTextMessage("msg.atm.not_signed", (short) 0);

        AccountWorldSavedData data = AccountWorldSavedData.get(user.world);
        if (data.getCardPIN(card.getCardNumber()) == null)
            return new AtmMovingTextMessage("msg.atm.create_pin", (short) 1);
        return new AtmMovingTextMessage("msg.atm.login", (short) 2, data.getPlayerName(card.getOwner()));
    }

    public String getCustomName() {
        return customName;
    }

    public void setCustomName(String customName) {
        this.customName = customName;
    }

    public boolean hasCustomName() {
        return customName != null && !customName.isEmpty();
    }
}
