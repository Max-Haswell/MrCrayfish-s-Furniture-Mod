package com.mrcrayfish.furniture.gui.containers;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerMailBox extends Container {
   private IInventory lowerChestInventory;
   private int numRows;

   public ContainerMailBox(IInventory par1IInventory, IInventory par2IInventory) {
      this.lowerChestInventory = par2IInventory;
      this.numRows = par2IInventory.getSizeInventory() / 9;
      par2IInventory.openInventory();
      int var3 = (this.numRows - 4) * 18;
      int count = 0;

      for(int i = 0; i < 2; ++i) {
         for(int j = 0; j < 3; ++j) {
            this.addSlotToContainer(new Slot(par2IInventory, count, 62 + j * 18, 18 + i * 18));
            ++count;
         }
      }

      for(int i = 0; i < 3; ++i) {
         for(int j = 0; j < 9; ++j) {
            this.addSlotToContainer(new Slot(par1IInventory, j + i * 9 + 9, 8 + j * 18, 102 + i * 18));
         }
      }

      for(int i = 0; i < 9; ++i) {
         this.addSlotToContainer(new Slot(par1IInventory, i, 8 + i * 18, 160));
      }

   }

   public boolean canInteractWith(EntityPlayer par1EntityPlayer) {
      return this.lowerChestInventory.isUseableByPlayer(par1EntityPlayer);
   }

   public ItemStack transferStackInSlot(EntityPlayer par1EntityPlayer, int par2) {
      ItemStack var3 = null;
      Slot var4 = (Slot)super.inventorySlots.get(par2);
      if(var4 != null && var4.getHasStack()) {
         ItemStack var5 = var4.getStack();
         var3 = var5.copy();
         if(par2 < 6) {
            if(!this.mergeItemStack(var5, 6, super.inventorySlots.size(), true)) {
               return null;
            }
         } else if(!this.mergeItemStack(var5, 0, 6, false)) {
            return null;
         }

         if(var5.stackSize == 0) {
            var4.putStack((ItemStack)null);
         } else {
            var4.onSlotChanged();
         }
      }

      return var3;
   }

   public void onContainerClosed(EntityPlayer par1EntityPlayer) {
      super.onContainerClosed(par1EntityPlayer);
      this.lowerChestInventory.closeInventory();
   }

   public IInventory func_85151_d() {
      return this.lowerChestInventory;
   }
}
