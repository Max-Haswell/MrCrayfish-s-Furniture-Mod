package com.mrcrayfish.furniture.tileentity;

import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;

public class TileEntityMailBox extends TileEntity implements IInventory {
   public ItemStack[] mailBoxContents = new ItemStack[6];
   public UUID ownerUUID = null;
   public String ownerName = "";
   public boolean locked = true;

   public int getSizeInventory() {
      return 6;
   }

   public void setOwner(EntityPlayer player) {
      this.ownerUUID = player.getUniqueID();
      this.ownerName = player.getCommandSenderName();
      if (super.worldObj != null && !super.worldObj.isRemote)
         MailboxSavedData.get(super.worldObj).register(this.ownerUUID, this.ownerName);
      this.markChanged();
   }

   public void setLocked(boolean locked) {
      this.locked = locked;
      this.markChanged();
   }

   private void markChanged() {
      this.markDirty();
      if(super.worldObj != null && !super.worldObj.isRemote) {
         super.worldObj.markBlockForUpdate(super.xCoord, super.yCoord, super.zCoord);
      }
   }

   public void tryAndUpdateName(EntityPlayer player) {
      if(player != null && this.ownerUUID != null && this.ownerUUID.equals(player.getUniqueID()) && !this.ownerName.equalsIgnoreCase(player.getCommandSenderName())) {
         this.ownerName = player.getCommandSenderName();
         if (super.worldObj != null && !super.worldObj.isRemote)
            MailboxSavedData.get(super.worldObj).register(this.ownerUUID, this.ownerName);
         this.markChanged();
      }

   }

   public ItemStack getStackInSlot(int par1) {
      return this.mailBoxContents[par1];
   }

   public ItemStack decrStackSize(int par1, int par2) {
      if(this.mailBoxContents[par1] != null) {
         if(this.mailBoxContents[par1].stackSize <= par2) {
            ItemStack var3 = this.mailBoxContents[par1];
            this.mailBoxContents[par1] = null;
            this.markDirty();
            return var3;
         } else {
            ItemStack var3 = this.mailBoxContents[par1].splitStack(par2);
            if(this.mailBoxContents[par1].stackSize == 0) {
               this.mailBoxContents[par1] = null;
            }

            this.markDirty();
            return var3;
         }
      } else {
         return null;
      }
   }

   public int getMailCount() {
      int count = 0;

      for(int i = 0; i < this.getSizeInventory(); ++i) {
         if(this.mailBoxContents[i] != null) {
            ++count;
         }
      }

      return count;
   }

   public ItemStack getStackInSlotOnClosing(int par1) {
      if(this.mailBoxContents[par1] != null) {
         ItemStack var2 = this.mailBoxContents[par1];
         this.mailBoxContents[par1] = null;
         return var2;
      } else {
         return null;
      }
   }

   public void setInventorySlotContents(int par1, ItemStack par2ItemStack) {
      this.mailBoxContents[par1] = par2ItemStack;
      if(par2ItemStack != null && par2ItemStack.stackSize > this.getInventoryStackLimit()) {
         par2ItemStack.stackSize = this.getInventoryStackLimit();
      }

      this.markDirty();
   }

   public String getInventoryName() {
      return "Mail Box";
   }

   public void readFromNBT(NBTTagCompound par1NBTTagCompound) {
      super.readFromNBT(par1NBTTagCompound);
      NBTTagList var2 = par1NBTTagCompound.getTagList("mailBoxItems", 10);
      this.ownerUUID = null;
      this.ownerName = "";
      if(par1NBTTagCompound.hasKey("OwnerUUID", 8) && par1NBTTagCompound.hasKey("OwnerName", 8)) {
         try {
            this.ownerUUID = UUID.fromString(par1NBTTagCompound.getString("OwnerUUID"));
            this.ownerName = par1NBTTagCompound.getString("OwnerName");
         } catch(IllegalArgumentException invalidOwner) {
            this.ownerUUID = null;
            this.ownerName = "";
         }
      }

      this.locked = par1NBTTagCompound.getBoolean("Locked");
      this.mailBoxContents = new ItemStack[this.getSizeInventory()];

      for(int var3 = 0; var3 < var2.tagCount(); ++var3) {
         NBTTagCompound var4 = var2.getCompoundTagAt(var3);
         int var5 = var4.getByte("mailBoxSlot") & 255;
         if(var5 >= 0 && var5 < this.mailBoxContents.length) {
            this.mailBoxContents[var5] = ItemStack.loadItemStackFromNBT(var4);
         }
      }

   }

   public void writeToNBT(NBTTagCompound par1NBTTagCompound) {
      super.writeToNBT(par1NBTTagCompound);
      NBTTagList var2 = new NBTTagList();
      if(this.ownerUUID != null && this.ownerName != null) {
         par1NBTTagCompound.setString("OwnerUUID", this.ownerUUID.toString());
         par1NBTTagCompound.setString("OwnerName", this.ownerName);
      }

      par1NBTTagCompound.setBoolean("Locked", this.locked);

      for(int var3 = 0; var3 < this.mailBoxContents.length; ++var3) {
         if(this.mailBoxContents[var3] != null) {
            NBTTagCompound var4 = new NBTTagCompound();
            var4.setByte("mailBoxSlot", (byte)var3);
            this.mailBoxContents[var3].writeToNBT(var4);
            var2.appendTag(var4);
         }
      }

      par1NBTTagCompound.setTag("mailBoxItems", var2);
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

   public int getInventoryStackLimit() {
      return 64;
   }

   public boolean isUseableByPlayer(EntityPlayer par1EntityPlayer) {
      return super.worldObj.getTileEntity(super.xCoord, super.yCoord, super.zCoord) != this?false:par1EntityPlayer.getDistanceSq((double)super.xCoord + 0.5D, (double)super.yCoord + 0.5D, (double)super.zCoord + 0.5D) <= 64.0D;
   }

   public void updateContainingBlockInfo() {
      super.updateContainingBlockInfo();
   }

   public boolean canOpen(TileEntityMailBox mailBox, EntityPlayer player) {
      return mailBox != null && player != null && mailBox.ownerUUID != null && mailBox.ownerUUID.equals(player.getUniqueID());
   }

   public void receivePending(EntityPlayer player) {
      if (super.worldObj == null || super.worldObj.isRemote || player == null || this.ownerUUID == null || !this.ownerUUID.equals(player.getUniqueID()))
         return;
      MailboxSavedData data = MailboxSavedData.get(super.worldObj);
      int freeSlots = 0;
      for (ItemStack stack : this.mailBoxContents)
         if (stack == null)
            freeSlots++;
      java.util.List<ItemStack> queued = data.getPending(this.ownerUUID, freeSlots);
      int delivered = 0;
      for (ItemStack stack : queued)
      {
         for (int slot = 0; slot < this.mailBoxContents.length; slot++)
         {
            if (this.mailBoxContents[slot] == null)
            {
               this.mailBoxContents[slot] = stack;
               delivered++;
               break;
            }
         }
      }
      if (delivered > 0)
      {
         data.acknowledgeDelivered(this.ownerUUID, delivered);
         this.markChanged();
      }
   }

   public void addMail(ItemStack itemStack) {
      for(int i = 0; i < 6; ++i) {
         if(this.mailBoxContents[i] == null) {
            this.mailBoxContents[i] = itemStack;
            break;
         }
      }

      this.markDirty();
   }

   public boolean isMailBoxFull() {
      for(int i = 0; i < 6; ++i) {
         if(this.mailBoxContents[i] == null) {
            return false;
         }
      }

      return true;
   }

   public void setContents(int slotNumber, ItemStack itemStack) {
      this.mailBoxContents[slotNumber] = itemStack;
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

   public boolean hasCustomInventoryName() {
      return false;
   }
}
