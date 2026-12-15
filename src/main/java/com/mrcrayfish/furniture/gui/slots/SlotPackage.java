package com.mrcrayfish.furniture.gui.slots;

import com.mrcrayfish.furniture.gui.inventory.InventoryPackage;
import com.mrcrayfish.furniture.items.IMail;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class SlotPackage extends Slot
{
	private final InventoryPackage inventory;

	public SlotPackage(IInventory inventory, int slotIndex, int x, int y)
	{
		super(inventory, slotIndex, x, y);
		this.inventory = (InventoryPackage) inventory;
	}

	@Override
	public boolean isItemValid(ItemStack stack)
	{
		return stack != null && !this.inventory.isSigned() && !(stack.getItem() instanceof IMail);
	}
}
