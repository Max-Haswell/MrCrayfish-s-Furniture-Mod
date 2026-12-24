package com.mrcrayfish.furniture.tileentity;

import com.mrcrayfish.furniture.api.RecipeAPI;
import com.mrcrayfish.furniture.api.RecipeData;
import com.mrcrayfish.furniture.util.ParticleSpawner;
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

public class TileEntityMicrowave extends TileEntity implements ISidedInventory {
   private ItemStack item = null;
   private boolean cooking = false;
   public int progress = 0;
   private Random rand = new Random();
   private int timer = 0;

   public ItemStack getItem() {
      return this.item;
   }

   public void startCooking() {
      if(this.item != null) {
         RecipeData data = RecipeAPI.getMicrowaveRecipeFromIngredients(this.item);
         if(data != null && data.getOutput() != null && data.getOutput().stackSize > 0) {
            this.cooking = true;
         }
      }

   }

   public void stopCooking() {
      this.cooking = false;
      this.progress = 0;
   }

   public boolean isCooking() {
      return this.cooking;
   }

   public void updateEntity() {
      if(this.cooking) {
         if(super.worldObj.isRemote) {
            double posX = (double)super.xCoord + 0.35D + this.rand.nextDouble() / 3.0D;
            double posZ = (double)super.zCoord + 0.35D + this.rand.nextDouble() / 3.0D;
            ParticleSpawner.spawnParticle("smoke", posX, (double)super.yCoord + 0.065D, posZ);
         }

         ++this.progress;
         if(this.progress >= 40) {
            if(this.item != null) {
               RecipeData data = RecipeAPI.getMicrowaveRecipeFromIngredients(this.item);
               if(data != null && data.getOutput() != null && data.getOutput().stackSize > 0) {
                  this.item = data.getOutput().copy();
               }
            }

            if(!super.worldObj.isRemote) {
               super.worldObj.playSoundEffect((double)super.xCoord, (double)super.yCoord, (double)super.zCoord, "cfm:microwave_finish", 0.75F, 1.0F);
            }

            this.timer = 0;
            this.progress = 0;
            this.cooking = false;
         } else {
            if(this.timer == 20) {
               this.timer = 0;
            }

            if(this.timer == 0 && !super.worldObj.isRemote) {
               super.worldObj.playSoundEffect((double)super.xCoord, (double)super.yCoord, (double)super.zCoord, "cfm:microwave_running", 0.75F, 1.0F);
            }

            ++this.timer;
         }
         if(!super.worldObj.isRemote) {
            this.markDirty();
         }
      }

   }

   public void readFromNBT(NBTTagCompound par1NBTTagCompound) {
      super.readFromNBT(par1NBTTagCompound);
      this.item = null;
      if(par1NBTTagCompound.hasKey("Item")) {
         NBTTagList tagList = par1NBTTagCompound.getTagList("Item", 10);
         if(tagList.tagCount() > 0) {
            this.item = ItemStack.loadItemStackFromNBT(tagList.getCompoundTagAt(0));
         }
      }

      this.cooking = par1NBTTagCompound.getBoolean("Coooking");
      this.progress = par1NBTTagCompound.getInteger("Progress");
   }

   public void writeToNBT(NBTTagCompound par1NBTTagCompound) {
      super.writeToNBT(par1NBTTagCompound);
      NBTTagList tagList = new NBTTagList();
      NBTTagCompound nbt = new NBTTagCompound();
      if(this.item != null) {
         this.item.writeToNBT(nbt);
         tagList.appendTag(nbt);
      }

      par1NBTTagCompound.setTag("Item", tagList);
      par1NBTTagCompound.setBoolean("Coooking", this.cooking);
      par1NBTTagCompound.setInteger("Progress", this.progress);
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

   public int getSizeInventory() {
      return 1;
   }

   public ItemStack getStackInSlot(int slot) {
      return this.item;
   }

   public ItemStack decrStackSize(int slot, int number) {
      if(this.item != null) {
         if(this.item.stackSize <= number) {
            ItemStack itemstack = this.item;
            this.item = null;
            return itemstack;
         } else {
            ItemStack itemstack = this.item.splitStack(number);
            if(this.item.stackSize == 0) {
               this.item = null;
            }

            return itemstack;
         }
      } else {
         return null;
      }
   }

   public ItemStack getStackInSlotOnClosing(int slot) {
      if(slot != 0 || this.item == null) {
         return null;
      }

      ItemStack stack = this.item;
      this.item = null;
      this.markDirty();
      return stack;
   }

   public void setInventorySlotContents(int par1, ItemStack par2ItemStack) {
      this.item = par2ItemStack;
      if(par2ItemStack != null && par2ItemStack.stackSize > this.getInventoryStackLimit()) {
         par2ItemStack.stackSize = this.getInventoryStackLimit();
      }

   }

   public String getInventoryName() {
      return "Microwave";
   }

   public boolean hasCustomInventoryName() {
      return false;
   }

   public int getInventoryStackLimit() {
      return 1;
   }

   public boolean isUseableByPlayer(EntityPlayer player) {
      return super.worldObj.getTileEntity(super.xCoord, super.yCoord, super.zCoord) != this?false:player.getDistanceSq((double)super.xCoord + 0.5D, (double)super.yCoord + 0.5D, (double)super.zCoord + 0.5D) <= 64.0D;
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
