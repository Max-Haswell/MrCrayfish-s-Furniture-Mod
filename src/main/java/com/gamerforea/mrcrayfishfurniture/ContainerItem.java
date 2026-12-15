package com.gamerforea.mrcrayfishfurniture;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public abstract class ContainerItem extends Container
{
	private final InventoryPlayer playerInventory;
	private final int currentItem;
	private final ItemStack currentItemStack;

	public ContainerItem(InventoryPlayer playerInventory)
	{
		this.playerInventory = playerInventory;
		this.currentItem = playerInventory.currentItem;
		this.currentItemStack = playerInventory.getStackInSlot(this.currentItem);
	}

	protected abstract boolean isValidItem(ItemStack stack);

	protected boolean isCurrentItemSlot(int containerSlot)
	{
		if (containerSlot < 0 || containerSlot >= this.inventorySlots.size())
			return false;

		Slot slot = (Slot) this.inventorySlots.get(containerSlot);
		return slot.inventory == this.playerInventory && slot.slotNumber == this.currentItem;
	}

	protected boolean isCurrentItemHotbarSwap(int buttonType, int button)
	{
		return buttonType == 2 && button == this.currentItem;
	}

	@Override
	public boolean canInteractWith(EntityPlayer player)
	{
		if (player == null || player.inventory != this.playerInventory || this.currentItem < 0 || this.currentItem >= 9)
			return false;
		return this.currentItemStack != null && this.playerInventory.currentItem == this.currentItem && this.playerInventory.getStackInSlot(this.currentItem) == this.currentItemStack && this.isValidItem(this.currentItemStack);
	}

	@Override
	public ItemStack slotClick(int slot, int button, int buttonType, EntityPlayer player)
	{
		if (!this.canInteractWith(player) || this.isCurrentItemSlot(slot) || this.isCurrentItemHotbarSwap(buttonType, button))
			return null;
		return super.slotClick(slot, button, buttonType, player);
	}

	@Override
	public ItemStack transferStackInSlot(EntityPlayer player, int slot)
	{
		return !this.canInteractWith(player) || this.isCurrentItemSlot(slot) ? null : super.transferStackInSlot(player, slot);
	}
}
