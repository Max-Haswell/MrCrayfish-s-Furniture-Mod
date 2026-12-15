package com.mrcrayfish.furniture.tileentity;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;

public class TileEntityCup extends TileEntity {
   private ItemStack item = null;
   public int red;
   public int green;
   public int blue;

   public void setItem(ItemStack item) {
      this.item = item == null ? null : item.copy();
      this.markChanged();
   }

   private void markChanged() {
      this.markDirty();
      if(super.worldObj != null && !super.worldObj.isRemote) {
         super.worldObj.markBlockForUpdate(super.xCoord, super.yCoord, super.zCoord);
      }
   }

   public void setColour(int[] rgb) {
      if(rgb == null || rgb.length < 3) {
         return;
      }
      this.red = rgb[0];
      this.green = rgb[1];
      this.blue = rgb[2];
      this.markChanged();
   }

   public ItemStack getDrink() {
      return this.item;
   }

   public void readFromNBT(NBTTagCompound tagCompound) {
      super.readFromNBT(tagCompound);
      this.item = null;
      if(tagCompound.hasKey("Item")) {
         NBTTagList tagList = tagCompound.getTagList("Item", 10);
         if(tagList.tagCount() > 0) {
            this.item = ItemStack.loadItemStackFromNBT(tagList.getCompoundTagAt(0));
         }
      }

      this.red = tagCompound.getInteger("Red");
      this.green = tagCompound.getInteger("Green");
      this.blue = tagCompound.getInteger("Blue");
   }

   public void writeToNBT(NBTTagCompound tagCompound) {
      super.writeToNBT(tagCompound);
      NBTTagList tagList = new NBTTagList();
      NBTTagCompound nbt = new NBTTagCompound();
      if(this.item != null) {
         this.item.writeToNBT(nbt);
         tagList.appendTag(nbt);
      }

      tagCompound.setTag("Item", tagList);
      tagCompound.setInteger("Red", this.red);
      tagCompound.setInteger("Green", this.green);
      tagCompound.setInteger("Blue", this.blue);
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
}
