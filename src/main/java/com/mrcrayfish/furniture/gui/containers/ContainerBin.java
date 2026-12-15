package com.mrcrayfish.furniture.gui.containers;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerBin extends Container
{
	private IInventory binInventory;

	public ContainerBin(IInventory playerInventory, IInventory binInventory)
	{
		this.binInventory = binInventory;
		this.binInventory.openInventory();
		int count = 0;

		for (int i = 0; i < 4; ++i)
		{
			for (int j = 0; j < 3; ++j)
			{
				this.addSlotToContainer(new Slot(binInventory, count, j * 18 + 62, i * 18 + 18));
				++count;
			}
		}

		for (int i = 0; i < 3; ++i)
		{
			for (int j = 0; j < 9; ++j)
			{
				this.addSlotToContainer(new Slot(playerInventory, j + i * 9 + 9, j * 18 + 8, i * 18 + 115));
			}
		}

		for (int i = 0; i < 9; ++i)
		{
			this.addSlotToContainer(new Slot(playerInventory, i, i * 18 + 8, 173));
		}
	}

	public IInventory getBinInventory()
	{
		return this.binInventory;
	}

	@Override
	public ItemStack transferStackInSlot(EntityPlayer player, int slotIndex)
	{
		ItemStack result = null;
		Slot slot = (Slot) this.inventorySlots.get(slotIndex);
		if (slot != null && slot.getHasStack())
		{
			ItemStack stack = slot.getStack();
			result = stack.copy();
			if (slotIndex < 12)
			{
				if (!this.mergeItemStack(stack, 12, this.inventorySlots.size(), true))
					return null;
			}
			else if (!this.mergeItemStack(stack, 0, 12, false))
				return null;

			if (stack.stackSize == 0)
				slot.putStack(null);
			else
				slot.onSlotChanged();
		}
		return result;
	}

	@Override
	public boolean canInteractWith(EntityPlayer player)
	{
		return this.binInventory.isUseableByPlayer(player);
	}

	@Override
	public void onContainerClosed(EntityPlayer player)
	{
		super.onContainerClosed(player);
		this.binInventory.closeInventory();
	}
}
