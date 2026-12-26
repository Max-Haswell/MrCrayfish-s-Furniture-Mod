package com.mrcrayfish.furniture.tileentity;

import com.mrcrayfish.furniture.api.RecipeData;
import com.mrcrayfish.furniture.api.Recipes;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;

public class TileEntityOven extends TileEntity implements ISidedInventory {
   private static final int[] field_102010_d = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8};
   private static final int[] field_102011_e = new int[]{9, 10, 11, 12, 13, 14, 15, 16, 17};
   private ItemStack[] ovenItemStacks = new ItemStack[18];
   public int ovenCookTime = 0;
   public int currentItemCookTime = 0;
   public int ovenCookingTime = 0;
   private String field_94130_e;
   private Random rand = new Random();

   public int getSizeInventory() {
      return this.ovenItemStacks.length;
   }

   public ItemStack getStackInSlot(int par1) {
      return this.ovenItemStacks[par1];
   }

   public ItemStack decrStackSize(int par1, int par2) {
      if(this.ovenItemStacks[par1] != null) {
         if(this.ovenItemStacks[par1].stackSize <= par2) {
            ItemStack itemstack = this.ovenItemStacks[par1];
            this.ovenItemStacks[par1] = null;
            return itemstack;
         } else {
            ItemStack itemstack = this.ovenItemStacks[par1].splitStack(par2);
            if(this.ovenItemStacks[par1].stackSize == 0) {
               this.ovenItemStacks[par1] = null;
            }

            return itemstack;
         }
      } else {
         return null;
      }
   }

   public ItemStack getStackInSlotOnClosing(int par1) {
      if(this.ovenItemStacks[par1] != null) {
         ItemStack itemstack = this.ovenItemStacks[par1];
         this.ovenItemStacks[par1] = null;
         return itemstack;
      } else {
         return null;
      }
   }

   public void setInventorySlotContents(int par1, ItemStack par2ItemStack) {
      this.ovenItemStacks[par1] = par2ItemStack;
      if(par2ItemStack != null && par2ItemStack.stackSize > this.getInventoryStackLimit()) {
         par2ItemStack.stackSize = this.getInventoryStackLimit();
      }

   }

   public void readFromNBT(NBTTagCompound par1NBTTagCompound) {
      super.readFromNBT(par1NBTTagCompound);
      NBTTagList nbttaglist = par1NBTTagCompound.getTagList("Items", 10);
      this.ovenItemStacks = new ItemStack[this.getSizeInventory()];

      for(int i = 0; i < nbttaglist.tagCount(); ++i) {
         NBTTagCompound nbttagcompound1 = nbttaglist.getCompoundTagAt(i);
         byte b0 = nbttagcompound1.getByte("Slot");
         if(b0 >= 0 && b0 < this.ovenItemStacks.length) {
            this.ovenItemStacks[b0] = ItemStack.loadItemStackFromNBT(nbttagcompound1);
         }
      }

      this.ovenCookTime = par1NBTTagCompound.getShort("BurnTime");
      this.ovenCookingTime = par1NBTTagCompound.getShort("CookTime");
      this.currentItemCookTime = getItemBurnTime(this.ovenItemStacks[1]);
      if(par1NBTTagCompound.hasKey("CustomName")) {
         this.field_94130_e = par1NBTTagCompound.getString("CustomName");
      }

   }

   public void writeToNBT(NBTTagCompound par1NBTTagCompound) {
      super.writeToNBT(par1NBTTagCompound);
      par1NBTTagCompound.setShort("BurnTime", (short)this.ovenCookTime);
      par1NBTTagCompound.setShort("CookTime", (short)this.ovenCookingTime);
      NBTTagList nbttaglist = new NBTTagList();

      for(int i = 0; i < this.ovenItemStacks.length; ++i) {
         if(this.ovenItemStacks[i] != null) {
            NBTTagCompound nbttagcompound1 = new NBTTagCompound();
            nbttagcompound1.setByte("Slot", (byte)i);
            this.ovenItemStacks[i].writeToNBT(nbttagcompound1);
            nbttaglist.appendTag(nbttagcompound1);
         }
      }

      par1NBTTagCompound.setTag("Items", nbttaglist);
   }

   public int getInventoryStackLimit() {
      return 64;
   }

   @SideOnly(Side.CLIENT)
   public int getCookProgressScaled(int par1) {
      return this.ovenCookingTime * par1 / 600;
   }

   @SideOnly(Side.CLIENT)
   public int getBurnTimeRemainingScaled(int par1) {
      if(this.currentItemCookTime == 0) {
         this.currentItemCookTime = 600;
      }

      return this.ovenCookTime * par1 / this.currentItemCookTime;
   }

   public boolean isBurning() {
      return this.ovenCookTime > 0;
   }

   public void updateEntity() {
      boolean flag = this.ovenCookTime > 0;
      boolean flag1 = false;
      if(this.ovenCookTime > 0) {
         --this.ovenCookTime;
      }

      if(!super.worldObj.isRemote) {
         int itemNum = this.canSmelt();
         if(itemNum != -1) {
            ++this.ovenCookingTime;
            if(this.ovenCookingTime == 600) {
               this.ovenCookingTime = 0;
               this.cookItems();
               flag1 = true;
            }
         } else {
            this.ovenCookingTime = 0;
         }

         if(flag != this.ovenCookTime > 0) {
            flag1 = true;
         }
      }

      if(flag1) {
         this.markDirty();
      }

   }

   private int canSmelt() {
      for(int itemNum = 0; itemNum < 9; ++itemNum) {
         ItemStack input = this.ovenItemStacks[itemNum];
         if(input == null) {
            continue;
         }

         RecipeData data = Recipes.getOvenRecipeFromInput(input);
         if(data == null || data.getOutput() == null || data.getOutput().stackSize <= 0) {
            continue;
         }

         ItemStack output = data.getOutput();
         ItemStack existing = this.ovenItemStacks[itemNum + 9];
         if(existing == null) {
            if(output.stackSize <= this.getInventoryStackLimit() && output.stackSize <= output.getMaxStackSize()) {
               return itemNum;
            }
            continue;
         }

         int maxStackSize = Math.min(this.getInventoryStackLimit(), Math.min(existing.getMaxStackSize(), output.getMaxStackSize()));
         if(existing.isItemEqual(output) && ItemStack.areItemStackTagsEqual(existing, output) && existing.stackSize + output.stackSize <= maxStackSize) {
            return itemNum;
         }
      }
      return -1;
   }

   public void cookItems() {
      int itemNum = this.canSmelt();
      if(itemNum != -1) {
         RecipeData data = Recipes.getOvenRecipeFromInput(this.ovenItemStacks[itemNum]);
         if(data == null) {
            return;
         }

         if(this.ovenItemStacks[itemNum + 9] == null) {
            this.ovenItemStacks[itemNum + 9] = data.getOutput().copy();
         } else if(this.ovenItemStacks[itemNum + 9].getItem() == data.getOutput().getItem() && this.ovenItemStacks[itemNum + 9].getItemDamage() == data.getOutput().getItemDamage()) {
            this.ovenItemStacks[itemNum + 9].stackSize += data.getOutput().copy().stackSize;
         }

         if(this.ovenItemStacks[itemNum].getItem().hasContainerItem()) {
            ItemStack input = this.ovenItemStacks[itemNum];
            ItemStack container = new ItemStack(input.getItem().getContainerItem());
            if(input.stackSize == 1) {
               this.ovenItemStacks[itemNum] = container;
            } else {
               --input.stackSize;
               if(!super.worldObj.isRemote) {
                  net.minecraft.entity.item.EntityItem entity = new net.minecraft.entity.item.EntityItem(super.worldObj, (double)super.xCoord + 0.5D, (double)super.yCoord + 0.6D, (double)super.zCoord + 0.5D, container);
                  super.worldObj.spawnEntityInWorld(entity);
               }
            }
         } else {
            --this.ovenItemStacks[itemNum].stackSize;
            if(this.ovenItemStacks[itemNum].stackSize <= 0) {
               this.ovenItemStacks[itemNum] = null;
            }
         }
      }

   }

   public static int getItemBurnTime(ItemStack par0ItemStack) {
      return 0;
   }

   public static boolean isItemFuel(ItemStack par0ItemStack) {
      return getItemBurnTime(par0ItemStack) > 0;
   }

   public boolean isUseableByPlayer(EntityPlayer par1EntityPlayer) {
      return super.worldObj.getTileEntity(super.xCoord, super.yCoord, super.zCoord) != this?false:par1EntityPlayer.getDistanceSq((double)super.xCoord + 0.5D, (double)super.yCoord + 0.5D, (double)super.zCoord + 0.5D) <= 64.0D;
   }

   public boolean isStackValidForSlot(int par1, ItemStack par2ItemStack) {
      return this.isItemValidForSlot(par1, par2ItemStack);
   }

   public int[] getAccessibleSlotsFromSide(int par1) {
      return par1 == 0?field_102011_e:field_102010_d;
   }

   public boolean canInsertItem(int par1, ItemStack par2ItemStack, int par3) {
      return this.isStackValidForSlot(par1, par2ItemStack);
   }

   public boolean canExtractItem(int par1, ItemStack par2ItemStack, int par3) {
      return par1 > 8;
   }

   public boolean isItemValidForSlot(int i, ItemStack itemstack) {
      return i >= 0 && i < 9;
   }

   public String getInventoryName() {
      return "Oven";
   }

   public boolean hasCustomInventoryName() {
      return false;
   }

   public void openInventory() {
   }

   public void closeInventory() {
   }
}
