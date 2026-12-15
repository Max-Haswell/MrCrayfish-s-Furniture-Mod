package com.mrcrayfish.furniture.tileentity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;

public class TileEntityWallCabinet extends TileEntity implements IInventory {
   private ItemStack[] wallCabinetContents = new ItemStack[36];

   public int getSizeInventory() {
      return 9;
   }

   public ItemStack getStackInSlot(int i) {
      return this.wallCabinetContents[i];
   }

   public ItemStack decrStackSize(int par1, int par2) {
      if(this.wallCabinetContents[par1] != null) {
         if(this.wallCabinetContents[par1].stackSize <= par2) {
            ItemStack var3 = this.wallCabinetContents[par1];
            this.wallCabinetContents[par1] = null;
            this.markDirty();
            return var3;
         } else {
            ItemStack var3 = this.wallCabinetContents[par1].splitStack(par2);
            if(this.wallCabinetContents[par1].stackSize == 0) {
               this.wallCabinetContents[par1] = null;
            }

            this.markDirty();
            return var3;
         }
      } else {
         return null;
      }
   }

   public ItemStack getStackInSlotOnClosing(int par1) {
      if(this.wallCabinetContents[par1] != null) {
         ItemStack var2 = this.wallCabinetContents[par1];
         this.wallCabinetContents[par1] = null;
         return var2;
      } else {
         return null;
      }
   }

   public void setInventorySlotContents(int i, ItemStack itemstack) {
      this.wallCabinetContents[i] = itemstack;
      if(itemstack != null && itemstack.stackSize > this.getInventoryStackLimit()) {
         itemstack.stackSize = this.getInventoryStackLimit();
      }

      this.markDirty();
   }

   public void readFromNBT(NBTTagCompound par1NBTTagCompound) {
      super.readFromNBT(par1NBTTagCompound);
      NBTTagList var2 = par1NBTTagCompound.getTagList("Items", 10);
      this.wallCabinetContents = new ItemStack[this.getSizeInventory()];

      for(int var3 = 0; var3 < var2.tagCount(); ++var3) {
         NBTTagCompound var4 = var2.getCompoundTagAt(var3);
         int var5 = var4.getByte("Slot") & 255;
         if(var5 >= 0 && var5 < this.wallCabinetContents.length) {
            this.wallCabinetContents[var5] = ItemStack.loadItemStackFromNBT(var4);
         }
      }

   }

   public void writeToNBT(NBTTagCompound par1NBTTagCompound) {
      super.writeToNBT(par1NBTTagCompound);
      NBTTagList var2 = new NBTTagList();

      for(int var3 = 0; var3 < this.wallCabinetContents.length; ++var3) {
         if(this.wallCabinetContents[var3] != null) {
            NBTTagCompound var4 = new NBTTagCompound();
            var4.setByte("Slot", (byte)var3);
            this.wallCabinetContents[var3].writeToNBT(var4);
            var2.appendTag(var4);
         }
      }

      par1NBTTagCompound.setTag("Items", var2);
   }

   public int getInventoryStackLimit() {
      return 64;
   }

   public boolean isUseableByPlayer(EntityPlayer entityplayer) {
      return super.worldObj.getTileEntity(super.xCoord, super.yCoord, super.zCoord) != this?false:entityplayer.getDistanceSq((double)super.xCoord + 0.5D, (double)super.yCoord + 0.5D, (double)super.zCoord + 0.5D) <= 64.0D;
   }

   public void openInventory() {
      if(!super.worldObj.isRemote) {
         super.worldObj.playSoundEffect((double)super.xCoord, (double)super.yCoord, (double)super.zCoord, "cfm:cabinetopen", 0.75F, 1.0F);
      }

   }

   public void closeInventory() {
      if(!super.worldObj.isRemote) {
         super.worldObj.playSoundEffect((double)super.xCoord, (double)super.yCoord, (double)super.zCoord, "cfm:cabinetclose", 1.0F, 1.0F);
      }

   }

   public boolean isItemValidForSlot(int i, ItemStack itemstack) {
      return true;
   }

   public String getInventoryName() {
      return "Wall Cabinet";
   }

   public boolean hasCustomInventoryName() {
      return false;
   }

   public boolean canUpdate() {
      return false;
   }
}
