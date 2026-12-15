package com.mrcrayfish.furniture.gui.containers;

import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.api.RecipeAPI;
import com.mrcrayfish.furniture.api.RecipeData;
import com.mrcrayfish.furniture.gui.slots.SlotTool;
import com.mrcrayfish.furniture.tileentity.TileEntityDishwasher;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public class ContainerDishwasher extends Container {
   private IInventory playerInventory;
   private TileEntityDishwasher dishwasherInventory;

   public ContainerDishwasher(IInventory playerInventory, TileEntityDishwasher dishwasher) {
      this.playerInventory = playerInventory;
      this.dishwasherInventory = dishwasher;
      dishwasher.openInventory();
      this.addSlotToContainer(new SlotTool(dishwasher, 0, 56, 43, 0));
      this.addSlotToContainer(new SlotTool(dishwasher, 1, 80, 43, 1));
      this.addSlotToContainer(new SlotTool(dishwasher, 2, 104, 43, 2));
      this.addSlotToContainer(new SlotTool(dishwasher, 3, 56, 74, 3));
      this.addSlotToContainer(new SlotTool(dishwasher, 4, 80, 74, 4));
      this.addSlotToContainer(new SlotTool(dishwasher, 5, 104, 74, 5));
      this.addSlotToContainer(new Slot(dishwasher, 6, 125, 7));

      for(int i = 0; i < 3; ++i) {
         for(int j = 0; j < 9; ++j) {
            this.addSlotToContainer(new Slot(playerInventory, j + i * 9 + 9, j * 18 + 8, i * 18 + 146));
         }
      }

      for(int i = 0; i < 9; ++i) {
         this.addSlotToContainer(new Slot(playerInventory, i, i * 18 + 8, 204));
      }

   }

   public TileEntityDishwasher getDishwasherInventory() {
      return this.dishwasherInventory;
   }

   public boolean canInteractWith(EntityPlayer player) {
      return this.dishwasherInventory != null && this.dishwasherInventory.isUseableByPlayer(player);
   }

   public ItemStack transferStackInSlot(EntityPlayer par1EntityPlayer, int par2) {
      ItemStack var3 = null;
      Slot var4 = (Slot)super.inventorySlots.get(par2);
      if(var4 != null && var4.getHasStack()) {
         ItemStack var5 = var4.getStack();
         var3 = var5.copy();
         if(par2 <= 6) {
            if(!this.mergeItemStack(var5, 7, super.inventorySlots.size(), false)) {
               return null;
            }
         } else if(par2 > 6) {
            RecipeData data = RecipeAPI.getDishwasherRecipeFromInput(var5);
            if(data != null) {
               int slotNum = this.armourToSlot(var5);
               if(slotNum != -1 && !this.mergeItemStack(var5, slotNum, slotNum + 1, true)) {
                  return null;
               }
            } else if(var5.getItem() == MrCrayfishFurnitureMod.itemSoapyWater | var5.getItem() == MrCrayfishFurnitureMod.itemSuperSoapyWater) {
               if(!this.mergeItemStack(var5, 6, 7, false)) {
                  return null;
               }
            } else if(par2 > 6 && par2 < super.inventorySlots.size() - 9) {
               if(!this.mergeItemStack(var5, super.inventorySlots.size() - 9, super.inventorySlots.size(), false)) {
                  return null;
               }
            } else if(par2 >= super.inventorySlots.size() - 9 && par2 < super.inventorySlots.size() && !this.mergeItemStack(var5, 7, super.inventorySlots.size() - 9, false)) {
               return null;
            }
         }

         if(var5.stackSize == var3.stackSize) {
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

   public int armourToSlot(ItemStack itemstack) {
      Item item = itemstack.getItem();
      return item instanceof ItemPickaxe?0:(item instanceof ItemSpade?1:(item instanceof ItemSword?2:(item instanceof ItemAxe?3:(item instanceof ItemHoe?4:(item instanceof ItemBow?5:-1)))));
   }
}
