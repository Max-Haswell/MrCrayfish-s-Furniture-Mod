package com.mrcrayfish.furniture.tileentity;

import com.mrcrayfish.furniture.api.RecipeAPI;
import com.mrcrayfish.furniture.api.RecipeData;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;

public class TileEntityChoppingBoard extends TileEntity {
   private ItemStack food = null;

   public void setFood(ItemStack food) {
      this.food = food;
      this.markChanged();
   }

   private void markChanged() {
      this.markDirty();
      if(super.worldObj != null && !super.worldObj.isRemote) {
         super.worldObj.markBlockForUpdate(super.xCoord, super.yCoord, super.zCoord);
      }
   }

   public ItemStack getFood() {
      return this.food;
   }

   public void chopFood(ItemStack knife, EntityPlayer player) {
      if(this.food != null) {
         RecipeData data = RecipeAPI.getChoppingBoardRecipeFromInput(this.food);
         if(data != null && data.getOutput() != null && data.getOutput().stackSize > 0) {
            if(!super.worldObj.isRemote) {
               EntityItem entityItem = new EntityItem(super.worldObj, (double)super.xCoord + 0.5D, (double)super.yCoord + 0.2D, (double)super.zCoord + 0.5D, data.getOutput().copy());
               super.worldObj.spawnEntityInWorld(entityItem);
               super.worldObj.playSoundEffect((double)super.xCoord, (double)super.yCoord, (double)super.zCoord, "cfm:knife_chop", 0.75F, 1.0F);
            }

            this.setFood((ItemStack)null);
            knife.damageItem(1, player);
         }
      }

   }

   public void readFromNBT(NBTTagCompound par1NBTTagCompound) {
      super.readFromNBT(par1NBTTagCompound);
      this.food = null;
      if(par1NBTTagCompound.hasKey("Items")) {
         NBTTagList tagList = par1NBTTagCompound.getTagList("Items", 10);

         for(int i = 0; i < tagList.tagCount(); ++i) {
            NBTTagCompound nbttagcompound1 = tagList.getCompoundTagAt(i);
            ItemStack stack = ItemStack.loadItemStackFromNBT(nbttagcompound1);
            this.food = stack;
         }
      }

   }

   public void writeToNBT(NBTTagCompound par1NBTTagCompound) {
      super.writeToNBT(par1NBTTagCompound);
      NBTTagList tagList = new NBTTagList();
      ItemStack itemStack = this.food;
      if(itemStack != null) {
         NBTTagCompound nbttagcompound1 = new NBTTagCompound();
         itemStack.writeToNBT(nbttagcompound1);
         tagList.appendTag(nbttagcompound1);
      }

      par1NBTTagCompound.setTag("Items", tagList);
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
