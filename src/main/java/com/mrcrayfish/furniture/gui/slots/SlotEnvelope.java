package com.mrcrayfish.furniture.gui.slots;

import com.mrcrayfish.furniture.gui.inventory.InventoryEnvelope;
import com.mrcrayfish.furniture.items.IMail;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class SlotEnvelope extends Slot
{
	private final InventoryEnvelope inventory;

	public SlotEnvelope(IInventory inventory, int slotIndex, int x, int y)
	{
		super(inventory, slotIndex, x, y);
		this.inventory = (InventoryEnvelope) inventory;
	}

	@Override
	public boolean isItemValid(ItemStack stack)
	{
		return stack != null && !this.inventory.isSigned() && !(stack.getItem() instanceof IMail);
	}
}
