package com.mrcrayfish.furniture.items;

import com.mrcrayfish.furniture.FurnitureAchievements;
import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.gui.inventory.InventoryEnvelope;
import com.mrcrayfish.furniture.items.IMail;
import com.mrcrayfish.furniture.tileentity.TileEntityMailBox;
import com.mrcrayfish.furniture.util.NBTHelper;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.world.World;

public class ItemEnvelopeSigned extends Item implements IMail {
   public static boolean canUse;

   public ItemEnvelopeSigned() {
      super.maxStackSize = 1;
   }

   public boolean getShareTag() {
      return true;
   }

   public void addInformation(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, List par3List, boolean par4) {
      if(par1ItemStack.hasTagCompound()) {
         NBTTagCompound nbttagcompound = par1ItemStack.getTagCompound();
         if(nbttagcompound.hasKey("Author", 8)) {
            par3List.add(EnumChatFormatting.GRAY + "from " + nbttagcompound.getString("Author"));
         }
      }

   }

   public boolean onItemUse(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, World par3World, int par4, int par5, int par6, int par7, float par8, float par9, float par10) {
      TileEntity tile_entity = par3World.getTileEntity(par4, par5, par6);
      if(!par3World.isRemote) {
         NBTTagList var2 = NBTHelper.getCompoundTag(par1ItemStack, "Envelope").getTagList("Items", 10);
         if(var2.tagCount() > 0) {
            if(par2EntityPlayer.capabilities.isCreativeMode && par2EntityPlayer.isSneaking() && tile_entity instanceof TileEntityMailBox) {
               par2EntityPlayer.addChatMessage(new ChatComponentText("You cannot use this in creative."));
            } else if(tile_entity instanceof TileEntityMailBox) {
               TileEntityMailBox tileEntityMailBox = (TileEntityMailBox)tile_entity;
               if(!tileEntityMailBox.isMailBoxFull() && par2EntityPlayer.isSneaking() && !par3World.isRemote) {
                  ItemStack itemStack = par1ItemStack.copy();
                  tileEntityMailBox.addMail(itemStack);
                  par2EntityPlayer.addChatMessage(new ChatComponentText("Thank you! - " + EnumChatFormatting.YELLOW + tileEntityMailBox.ownerName));
                  par2EntityPlayer.triggerAchievement(FurnitureAchievements.sendMail);
                  --par1ItemStack.stackSize;
               } else if(tileEntityMailBox.isMailBoxFull() && par2EntityPlayer.isSneaking()) {
                  par2EntityPlayer.addChatMessage(new ChatComponentText(EnumChatFormatting.YELLOW + tileEntityMailBox.ownerName + "\'s" + EnumChatFormatting.WHITE + " mail box seems to be full. Try again later."));
               }
            }
         } else {
            par2EntityPlayer.addChatMessage(new ChatComponentText("You cannot insert a used envelope."));
         }
      }

      return true;
   }

   public ItemStack onItemRightClick(ItemStack par1ItemStack, World par2World, EntityPlayer par3EntityPlayer) {
      if(!par2World.isRemote && this == MrCrayfishFurnitureMod.itemEnvelopeSigned) {
         if (par1ItemStack.hasTagCompound() && par1ItemStack.getTagCompound().hasKey("Envelope", 10)) {
            String message = par1ItemStack.getTagCompound().getCompoundTag("Envelope").getString("Message");
            if (message != null && !message.trim().isEmpty())
               par3EntityPlayer.addChatMessage(new ChatComponentTranslation("message.cfm.envelope.read", par1ItemStack.getTagCompound().getString("Author"), message));
         }
         par3EntityPlayer.openGui(MrCrayfishFurnitureMod.instance, 6, par2World, 0, 0, 0);
      }

      return par1ItemStack;
   }

   public static IInventory getInv(EntityPlayer par1EntityPlayer) {
      ItemStack mail = par1EntityPlayer.getCurrentEquippedItem();
      InventoryEnvelope invMail = null;
      if(mail != null && mail.getItem() instanceof ItemEnvelopeSigned) {
         invMail = new InventoryEnvelope(par1EntityPlayer, mail);
      }

      return invMail;
   }

   public void registerIcons(IIconRegister par1IconRegister) {
      super.itemIcon = par1IconRegister.registerIcon("cfm:itemenvelope");
   }

   @SideOnly(Side.CLIENT)
   public boolean hasEffect(ItemStack par1ItemStack) {
      return true;
   }
}
