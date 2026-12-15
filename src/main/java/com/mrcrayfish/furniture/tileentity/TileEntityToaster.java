package com.mrcrayfish.furniture.tileentity;

import com.mrcrayfish.furniture.api.RecipeAPI;
import com.mrcrayfish.furniture.api.RecipeData;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;

public class TileEntityToaster extends TileEntity {
   public ItemStack[] slots = new ItemStack[2];
   private int toastingTime = 0;
   private boolean toasting = false;

   public boolean hasEmptySlot() {
      for(int i = 0; i < this.slots.length; ++i) {
         if(this.slots[i] == null) {
            return true;
         }
      }
      return false;
   }

   public void addSlice(ItemStack item) {
      if(item == null) {
         return;
      }
      for(int i = 0; i < this.slots.length; ++i) {
         if(this.slots[i] == null) {
            this.slots[i] = item.copy();
            return;
         }
      }

   }

   public void removeSlice() {
      for(int i = 0; i < this.slots.length; ++i) {
         if(this.slots[i] != null) {
            if(!super.worldObj.isRemote) {
               EntityItem entityItem = new EntityItem(super.worldObj, (double)super.xCoord + 0.5D, (double)super.yCoord + 0.6D, (double)super.zCoord + 0.5D, this.slots[i]);
               super.worldObj.spawnEntityInWorld(entityItem);
            }

            this.slots[i] = null;
            return;
         }
      }

   }

   public void startToasting() {
      this.toasting = true;
   }

   public boolean isToasting() {
      return this.toasting;
   }

   public ItemStack getSlice(int slot) {
      return this.slots[slot];
   }

   public void updateEntity() {
      if(this.toasting) {
         if(this.toastingTime == 200) {
            for(int i = 0; i < this.slots.length; ++i) {
               if(this.slots[i] != null) {
                  RecipeData data = RecipeAPI.getToasterRecipeFromInput(this.slots[i]);
                  if(data != null && data.getOutput() != null && data.getOutput().stackSize > 0) {
                     if(!super.worldObj.isRemote) {
                        EntityItem entityItem = new EntityItem(super.worldObj, (double)super.xCoord + 0.5D, (double)super.yCoord + 0.6D, (double)super.zCoord + 0.5D, data.getOutput().copy());
                        super.worldObj.spawnEntityInWorld(entityItem);
                     }
                     this.slots[i] = null;
                  }
               }
            }

            if(!super.worldObj.isRemote) {
               super.worldObj.playSoundEffect((double)super.xCoord, (double)super.yCoord, (double)super.zCoord, "cfm:toaster_down", 0.75F, 1.0F);
            }

            this.toastingTime = 0;
            this.toasting = false;
         } else {
            ++this.toastingTime;
         }
         if(!super.worldObj.isRemote) {
            this.markDirty();
         }
      }

   }

   public void readFromNBT(NBTTagCompound par1NBTTagCompound) {
      super.readFromNBT(par1NBTTagCompound);
      NBTTagList nbttaglist = par1NBTTagCompound.getTagList("Items", 10);
      this.slots = new ItemStack[2];

      for(int i = 0; i < nbttaglist.tagCount(); ++i) {
         NBTTagCompound nbttagcompound1 = nbttaglist.getCompoundTagAt(i);
         byte b0 = nbttagcompound1.getByte("Slot");
         if(b0 >= 0 && b0 < this.slots.length) {
            this.slots[b0] = ItemStack.loadItemStackFromNBT(nbttagcompound1);
         }
      }

      this.toastingTime = par1NBTTagCompound.getInteger("ToastTime");
      this.toasting = par1NBTTagCompound.getBoolean("Toasting");
   }

   public void writeToNBT(NBTTagCompound par1NBTTagCompound) {
      super.writeToNBT(par1NBTTagCompound);
      NBTTagList nbttaglist = new NBTTagList();

      for(int i = 0; i < this.slots.length; ++i) {
         if(this.slots[i] != null) {
            NBTTagCompound nbttagcompound1 = new NBTTagCompound();
            nbttagcompound1.setByte("Slot", (byte)i);
            this.slots[i].writeToNBT(nbttagcompound1);
            nbttaglist.appendTag(nbttagcompound1);
         }
      }

      par1NBTTagCompound.setTag("Items", nbttaglist);
      par1NBTTagCompound.setInteger("ToastTime", this.toastingTime);
      par1NBTTagCompound.setBoolean("Toasting", this.toasting);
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
