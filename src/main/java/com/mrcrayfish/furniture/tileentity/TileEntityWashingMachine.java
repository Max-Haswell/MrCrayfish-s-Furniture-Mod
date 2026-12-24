package com.mrcrayfish.furniture.tileentity;

import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.api.RecipeAPI;
import com.mrcrayfish.furniture.api.RecipeData;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;

public class TileEntityWashingMachine extends TileEntity implements ISidedInventory {
   private ItemStack[] inventory = new ItemStack[5];
   private boolean washing = false;
   public boolean superMode = false;
   public int progress = 0;
   public int timeRemaining = 0;
   private Random rand = new Random();
   private int timer = 0;

   public void startWashing() {
      if(this.canWash()) {
         if(this.timeRemaining == 0) {
            if(this.inventory[4].getItem() == MrCrayfishFurnitureMod.itemSuperSoapyWater) {
               this.superMode = true;
            } else {
               this.superMode = false;
            }

            this.inventory[4] = new ItemStack(this.inventory[4].getItem().getContainerItem());
            this.timeRemaining = 5000;
         }

         this.washing = true;
      }

   }

   public void stopWashing() {
      this.progress = 0;
      this.washing = false;
   }

   public boolean canWash() {
      if(this.inventory[4] == null && this.timeRemaining == 0) {
         return false;
      } else if(this.inventory[4] != null && this.timeRemaining == 0 && this.inventory[4].getItem() != MrCrayfishFurnitureMod.itemSoapyWater && this.inventory[4].getItem() != MrCrayfishFurnitureMod.itemSuperSoapyWater) {
         return false;
      } else {
         boolean flag = false;

         for(int i = 0; i < 4; ++i) {
            if(this.inventory[i] != null) {
               RecipeData data = RecipeAPI.getWashingMachineRecipeFromInput(this.inventory[i]);
               if(data == null) {
                  return false;
               }

               flag = true;
            }
         }

         return flag;
      }
   }

   public boolean isWashing() {
      return this.washing;
   }

   public void updateEntity() {
      if(this.washing) {
         if(this.canRepair()) {
            for(int i = 0; i < 4; ++i) {
               if(this.inventory[i] != null && this.inventory[i].getMaxDamage() - this.inventory[i].getItemDamage() != this.inventory[i].getMaxDamage()) {
                  this.inventory[i].setItemDamage(this.inventory[i].getItemDamage() - 1);
               }
            }
         }

         --this.timeRemaining;
         if(this.timeRemaining <= 0) {
            if(this.inventory[4] != null && (this.inventory[4].getItem() == MrCrayfishFurnitureMod.itemSoapyWater || this.inventory[4].getItem() == MrCrayfishFurnitureMod.itemSuperSoapyWater)) {
               this.superMode = this.inventory[4].getItem() == MrCrayfishFurnitureMod.itemSuperSoapyWater;
               this.inventory[4] = new ItemStack(this.inventory[4].getItem().getContainerItem());
               this.timeRemaining = 5000;
            } else {
               this.timeRemaining = 0;
               this.progress = 0;
               this.washing = false;
            }
         }

         ++this.progress;
         if(this.progress >= 10000) {
            this.progress = 0;
         }

         if(this.timer == 20) {
            this.timer = 0;
         }

         if(this.timer == 0 && !super.worldObj.isRemote) {
            super.worldObj.playSoundEffect((double)super.xCoord, (double)super.yCoord, (double)super.zCoord, "cfm:washing_machine", 0.75F, 1.0F);
         }

         ++this.timer;
         if(!super.worldObj.isRemote) {
            this.markDirty();
         }
      }

   }

   public boolean canRepair() {
      return this.progress % (this.superMode?20:50) == 0;
   }

   public int getSizeInventory() {
      return this.inventory.length;
   }

   public ItemStack getStackInSlot(int slot) {
      return this.inventory[slot];
   }

   public ItemStack decrStackSize(int slot, int number) {
      if(this.inventory[slot] != null) {
         if(this.inventory[slot].stackSize <= number) {
            ItemStack itemstack = this.inventory[slot];
            this.inventory[slot] = null;
            return itemstack;
         } else {
            ItemStack itemstack = this.inventory[slot].splitStack(number);
            if(this.inventory[slot].stackSize == 0) {
               this.inventory[slot] = null;
            }

            return itemstack;
         }
      } else {
         return null;
      }
   }

   public ItemStack getStackInSlotOnClosing(int slot) {
      if(slot < 0 || slot >= this.inventory.length || this.inventory[slot] == null) {
         return null;
      }

      ItemStack stack = this.inventory[slot];
      this.inventory[slot] = null;
      this.markDirty();
      return stack;
   }

   public void setInventorySlotContents(int slot, ItemStack par2ItemStack) {
      this.inventory[slot] = par2ItemStack;
      if(par2ItemStack != null && par2ItemStack.stackSize > this.getInventoryStackLimit()) {
         par2ItemStack.stackSize = this.getInventoryStackLimit();
      }

   }

   public String getInventoryName() {
      return "Washing Machine";
   }

   public boolean hasCustomInventoryName() {
      return false;
   }

   public int getInventoryStackLimit() {
      return 64;
   }

   public boolean isUseableByPlayer(EntityPlayer player) {
      return super.worldObj.getTileEntity(super.xCoord, super.yCoord, super.zCoord) != this?false:player.getDistanceSq((double)super.xCoord + 0.5D, (double)super.yCoord + 0.5D, (double)super.zCoord + 0.5D) <= 64.0D;
   }

   public void readFromNBT(NBTTagCompound tagCompound) {
      super.readFromNBT(tagCompound);
      if(tagCompound.hasKey("Items")) {
         NBTTagList tagList = tagCompound.getTagList("Items", 10);
         this.inventory = new ItemStack[this.getSizeInventory()];

         for(int i = 0; i < tagList.tagCount(); ++i) {
            NBTTagCompound nbt = tagList.getCompoundTagAt(i);
            byte slot = nbt.getByte("Slot");
            if(slot >= 0 && slot < this.inventory.length) {
               this.inventory[slot] = ItemStack.loadItemStackFromNBT(nbt);
            }
         }
      }

      this.washing = tagCompound.getBoolean("Washing");
      this.superMode = tagCompound.getBoolean("SuperMode");
      this.progress = tagCompound.getInteger("Progress");
      this.timeRemaining = tagCompound.getInteger("Remaining");
   }

   public void writeToNBT(NBTTagCompound tagCompound) {
      super.writeToNBT(tagCompound);
      NBTTagList tagList = new NBTTagList();

      for(int slot = 0; slot < this.inventory.length; ++slot) {
         if(this.inventory[slot] != null) {
            NBTTagCompound nbt = new NBTTagCompound();
            nbt.setByte("Slot", (byte)slot);
            this.inventory[slot].writeToNBT(nbt);
            tagList.appendTag(nbt);
         }
      }

      tagCompound.setTag("Items", tagList);
      tagCompound.setBoolean("Washing", this.washing);
      tagCompound.setBoolean("SuperMode", this.superMode);
      tagCompound.setInteger("Progress", this.progress);
      tagCompound.setInteger("Remaining", this.timeRemaining);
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

   public void openInventory() {
   }

   public void closeInventory() {
   }

   public boolean isItemValidForSlot(int p_94041_1_, ItemStack p_94041_2_) {
      return false;
   }

   public int[] getAccessibleSlotsFromSide(int p_94128_1_) {
      return new int[0];
   }

   public boolean canInsertItem(int p_102007_1_, ItemStack p_102007_2_, int p_102007_3_) {
      return false;
   }

   public boolean canExtractItem(int p_102008_1_, ItemStack p_102008_2_, int p_102008_3_) {
      return false;
   }
}
