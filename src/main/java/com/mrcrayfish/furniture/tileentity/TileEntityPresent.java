package com.mrcrayfish.furniture.tileentity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;

public class TileEntityPresent extends TileEntity implements IInventory {
   public ItemStack[] presentContents = new ItemStack[4];
   public String ownerName = "World";
   public boolean locked = true;

   public int getSizeInventory() {
      return 4;
   }

   public void setOwner(EntityPlayer player) {
   }

   public void setOwner(String username) {
      this.ownerName = username;
   }

   public ItemStack getStackInSlot(int par1) {
      return this.presentContents[par1];
   }

   public ItemStack decrStackSize(int par1, int par2) {
      if(this.presentContents[par1] != null) {
         if(this.presentContents[par1].stackSize <= par2) {
            ItemStack var3 = this.presentContents[par1];
            this.presentContents[par1] = null;
            this.markDirty();
            return var3;
         } else {
            ItemStack var3 = this.presentContents[par1].splitStack(par2);
            if(this.presentContents[par1].stackSize == 0) {
               this.presentContents[par1] = null;
            }

            this.markDirty();
            return var3;
         }
      } else {
         return null;
      }
   }

   public ItemStack getStackInSlotOnClosing(int par1) {
      if(this.presentContents[par1] != null) {
         ItemStack var2 = this.presentContents[par1];
         this.presentContents[par1] = null;
         return var2;
      } else {
         return null;
      }
   }

   public void setInventorySlotContents(int par1, ItemStack par2ItemStack) {
      this.presentContents[par1] = par2ItemStack;
      if(par2ItemStack != null && par2ItemStack.stackSize > this.getInventoryStackLimit()) {
         par2ItemStack.stackSize = this.getInventoryStackLimit();
      }

      this.markDirty();
   }

   public String getInventoryName() {
      return "Present";
   }

   public void readFromNBT(NBTTagCompound par1NBTTagCompound) {
      super.readFromNBT(par1NBTTagCompound);
      NBTTagList var2 = par1NBTTagCompound.getTagList("presentContents", 10);
      this.ownerName = par1NBTTagCompound.getString("OwnerName");
      this.presentContents = new ItemStack[this.getSizeInventory()];

      for(int var3 = 0; var3 < var2.tagCount(); ++var3) {
         NBTTagCompound var4 = var2.getCompoundTagAt(var3);
         int var5 = var4.getByte("presentItem") & 255;
         if(var5 >= 0 && var5 < this.presentContents.length) {
            this.presentContents[var5] = ItemStack.loadItemStackFromNBT(var4);
         }
      }

   }

   public void writeToNBT(NBTTagCompound par1NBTTagCompound) {
      super.writeToNBT(par1NBTTagCompound);
      NBTTagList var2 = new NBTTagList();
      par1NBTTagCompound.setString("OwnerName", this.ownerName);

      for(int var3 = 0; var3 < this.presentContents.length; ++var3) {
         if(this.presentContents[var3] != null) {
            NBTTagCompound var4 = new NBTTagCompound();
            var4.setByte("presentItem", (byte)var3);
            this.presentContents[var3].writeToNBT(var4);
            var2.appendTag(var4);
         }
      }

      par1NBTTagCompound.setTag("presentContents", var2);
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

   public void setContents(int slotNumber, ItemStack itemStack) {
      this.presentContents[slotNumber] = itemStack;
      this.markDirty();
   }

   public void updateEntity() {
      super.updateEntity();
   }

   public void openInventory() {
   }

   public void closeInventory() {
   }

   public void invalidate() {
      this.updateContainingBlockInfo();
      super.invalidate();
   }

   public String getOwner() {
      return this.ownerName == null?"null":this.ownerName;
   }

   public boolean isItemValidForSlot(int i, ItemStack itemstack) {
      return false;
   }

   public void onDataPacket(NetworkManager net, S35PacketUpdateTileEntity pkt) {
      NBTTagCompound tagCom = pkt.func_148857_g();
      this.readFromNBT(tagCom);
   }

   public Packet getDescriptionPacket() {
      NBTTagCompound tagCom = new NBTTagCompound();
      this.writeToNBT(tagCom);
      return new S35PacketUpdateTileEntity(super.xCoord, super.yCoord, super.zCoord, super.blockMetadata, tagCom);
   }

   public boolean hasCustomInventoryName() {
      return false;
   }
}
