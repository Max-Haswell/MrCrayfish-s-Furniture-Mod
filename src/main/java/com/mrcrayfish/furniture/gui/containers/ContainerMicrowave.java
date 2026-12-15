package com.mrcrayfish.furniture.gui.containers;

import com.mrcrayfish.furniture.gui.slots.SlotMicrowave;
import com.mrcrayfish.furniture.tileentity.TileEntityMicrowave;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerMicrowave extends Container {
   private IInventory playerInventory;
   private TileEntityMicrowave microwaveInventory;

   public ContainerMicrowave(IInventory playerInventory, TileEntityMicrowave microwaveInventory) {
      this.playerInventory = playerInventory;
      this.microwaveInventory = microwaveInventory;
      microwaveInventory.openInventory();
      this.addSlotToContainer(new SlotMicrowave(microwaveInventory, 0, 65, 43));

      for(int i = 0; i < 3; ++i) {
         for(int j = 0; j < 9; ++j) {
            this.addSlotToContainer(new Slot(playerInventory, j + i * 9 + 9, j * 18 + 8, i * 18 + 92));
         }
      }

      for(int i = 0; i < 9; ++i) {
         this.addSlotToContainer(new Slot(playerInventory, i, i * 18 + 8, 150));
      }

   }

   public TileEntityMicrowave getMicrowaveInventory() {
      return this.microwaveInventory;
   }

   public boolean canInteractWith(EntityPlayer player) {
      return this.microwaveInventory != null && this.microwaveInventory.isUseableByPlayer(player);
   }

   public ItemStack transferStackInSlot(EntityPlayer player, int slotNumber) {
      if(slotNumber < 0 || slotNumber >= this.inventorySlots.size() || !this.canInteractWith(player)) {
         return null;
      }

      Slot slot = (Slot) this.inventorySlots.get(slotNumber);
      if(slot == null || !slot.getHasStack()) {
         return null;
      }

      ItemStack stack = slot.getStack();
      ItemStack originalStack = stack.copy();
      boolean moved;
      if(slotNumber == 0) {
         moved = this.mergeItemStack(stack, 1, this.inventorySlots.size(), false);
      } else {
         moved = this.mergeItemStack(stack, 0, 1, false);
         if(!moved) {
            if(slotNumber < 28) {
               moved = this.mergeItemStack(stack, 28, this.inventorySlots.size(), true);
            } else {
               moved = this.mergeItemStack(stack, 1, 28, false);
            }
         }
      }

      if(!moved || stack.stackSize == originalStack.stackSize) {
         return null;
      }

      if(stack.stackSize == 0) {
         slot.putStack(null);
      } else {
         slot.onSlotChanged();
      }

      slot.onPickupFromSlot(player, stack);
      return originalStack;
   }
}
