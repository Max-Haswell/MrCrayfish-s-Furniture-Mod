package com.mrcrayfish.furniture.tileentity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;

public class TileEntityCabinetKitchen extends TileEntity implements IInventory {
   private ItemStack[] cabinetContents = new ItemStack[15];

   public int getSizeInventory() {
      return 15;
   }

   public ItemStack getStackInSlot(int par1) {
      return this.cabinetContents[par1];
   }

   public ItemStack decrStackSize(int par1, int par2) {
      if(this.cabinetContents[par1] != null) {
         if(this.cabinetContents[par1].stackSize <= par2) {
            ItemStack var3 = this.cabinetContents[par1];
            this.cabinetContents[par1] = null;
            this.markDirty();
            return var3;
         } else {
            ItemStack var3 = this.cabinetContents[par1].splitStack(par2);
            if(this.cabinetContents[par1].stackSize == 0) {
               this.cabinetContents[par1] = null;
            }

            this.markDirty();
            return var3;
         }
      } else {
         return null;
      }
   }

   public ItemStack getStackInSlotOnClosing(int par1) {
      if(this.cabinetContents[par1] != null) {
         ItemStack var2 = this.cabinetContents[par1];
         this.cabinetContents[par1] = null;
         return var2;
      } else {
         return null;
      }
   }

   public void setInventorySlotContents(int par1, ItemStack par2ItemStack) {
      this.cabinetContents[par1] = par2ItemStack;
      if(par2ItemStack != null && par2ItemStack.stackSize > this.getInventoryStackLimit()) {
         par2ItemStack.stackSize = this.getInventoryStackLimit();
      }

      this.markDirty();
   }

   public String getInventoryName() {
      return "Kitchen Cabinet";
   }

   public void readFromNBT(NBTTagCompound par1NBTTagCompound) {
      super.readFromNBT(par1NBTTagCompound);
      NBTTagList var2 = par1NBTTagCompound.getTagList("cabinetItems", 10);
      this.cabinetContents = new ItemStack[this.getSizeInventory()];

      for(int var3 = 0; var3 < var2.tagCount(); ++var3) {
         NBTTagCompound var4 = var2.getCompoundTagAt(var3);
         int var5 = var4.getByte("cabinetSlot") & 255;
         if(var5 >= 0 && var5 < this.cabinetContents.length) {
            this.cabinetContents[var5] = ItemStack.loadItemStackFromNBT(var4);
         }
      }

   }

   public void writeToNBT(NBTTagCompound par1NBTTagCompound) {
      super.writeToNBT(par1NBTTagCompound);
      NBTTagList var2 = new NBTTagList();

      for(int var3 = 0; var3 < this.cabinetContents.length; ++var3) {
         if(this.cabinetContents[var3] != null) {
            NBTTagCompound var4 = new NBTTagCompound();
            var4.setByte("cabinetSlot", (byte)var3);
            this.cabinetContents[var3].writeToNBT(var4);
            var2.appendTag(var4);
         }
      }

      par1NBTTagCompound.setTag("cabinetItems", var2);
   }

   public int getInventoryStackLimit() {
      return 64;
   }

   public boolean isUseableByPlayer(EntityPlayer par1EntityPlayer) {
      return super.worldObj.getTileEntity(super.xCoord, super.yCoord, super.zCoord) != this?false:par1EntityPlayer.getDistanceSq((double)super.xCoord + 0.5D, (double)super.yCoord + 0.5D, (double)super.zCoord + 0.5D) <= 64.0D;
   }

   public void updateContainingBlockInfo() {
      super.updateContainingBlockInfo();
   }

   public void updateEntity() {
      super.updateEntity();
   }

   public void openInventory() {
      if(!super.worldObj.isRemote) {
         super.worldObj.playSoundEffect((double)super.xCoord, (double)super.yCoord, (double)super.zCoord, "cfm:cabinetopen", 0.75F, 0.9F);
      }

   }

   public void closeInventory() {
      if(!super.worldObj.isRemote) {
         super.worldObj.playSoundEffect((double)super.xCoord, (double)super.yCoord, (double)super.zCoord, "cfm:cabinetclose", 0.75F, 0.8F);
      }

   }

   public void invalidate() {
      this.updateContainingBlockInfo();
      super.invalidate();
   }

   public boolean isItemValidForSlot(int par1, ItemStack par2ItemStack) {
      return true;
   }

   public boolean hasCustomInventoryName() {
      return false;
   }
}
