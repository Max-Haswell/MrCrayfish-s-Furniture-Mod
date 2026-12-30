package com.mrcrayfish.furniture.blocks;

import com.mrcrayfish.furniture.FurnitureAchievements;
import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.proxy.ClientProxy;
import com.mrcrayfish.furniture.proxy.CommonProxy;
import com.mrcrayfish.furniture.tileentity.TileEntityMailBox;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockMailBox extends BlockContainer {
   private Random random = new Random();

   public BlockMailBox(Material material) {
      super(material);
      this.setHardness(0.5F);
   }

   public boolean isOpaqueCube() {
      return false;
   }

   public boolean renderAsNormalBlock() {
      return false;
   }

   public int getRenderType() {
      CommonProxy var10000 = MrCrayfishFurnitureMod.proxy;
      return CommonProxy.renderMailBox;
   }

   public boolean canRenderInPass(int pass) {
      ClientProxy.renderPass = pass;
      return true;
   }

   public int getRenderBlockPass() {
      return 1;
   }

   public boolean shouldSideBeRendered(IBlockAccess par1IBlockAccess, int par2, int par3, int par4, int par5) {
      return true;
   }

   public void addCollisionBoxesToList(World par1World, int i, int j, int k, AxisAlignedBB par5AxisAlignedBB, List arrayList, Entity par7Entity) {
      this.setBlockBounds(0.4375F, 0.0F, 0.4375F, 0.5625F, 0.8F, 0.5625F);
      super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      int l = par1World.getBlockMetadata(i, j, k);
      if(l == 3) {
         this.setBlockBounds(0.25F, 0.8625F, 0.25F, 0.75F, 1.1624F, 0.3125F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.25F, 0.8625F, 0.6875F, 0.75F, 1.1624F, 0.75F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.6875F, 0.8625F, 0.3125F, 0.75F, 1.1624F, 0.6875F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.25F, 0.8625F, 0.3125F, 0.3125F, 1.0F, 0.6875F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      }

      if(l == 1) {
         this.setBlockBounds(0.25F, 0.8625F, 0.25F, 0.75F, 1.1624F, 0.3125F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.25F, 0.8625F, 0.6875F, 0.75F, 1.1624F, 0.75F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.6875F, 0.8625F, 0.3125F, 0.75F, 1.0F, 0.6875F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.25F, 0.8625F, 0.3125F, 0.3125F, 1.1624F, 0.6875F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      }

      if(l == 2) {
         this.setBlockBounds(0.3125F, 0.8625F, 0.25F, 0.6875F, 1.1624F, 0.3125F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.3125F, 0.8625F, 0.6875F, 0.6875F, 1.0F, 0.75F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.6875F, 0.8625F, 0.25F, 0.75F, 1.1624F, 0.75F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.25F, 0.8625F, 0.25F, 0.3125F, 1.1624F, 0.75F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      }

      if(l == 0) {
         this.setBlockBounds(0.3125F, 0.8625F, 0.25F, 0.6875F, 1.0F, 0.3125F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.3125F, 0.8625F, 0.6875F, 0.6875F, 1.1624F, 0.75F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.6875F, 0.8625F, 0.25F, 0.75F, 1.1624F, 0.75F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.25F, 0.8625F, 0.25F, 0.3125F, 1.1624F, 0.75F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      }

      this.setBlockBounds(0.25F, 0.8F, 0.25F, 0.75F, 0.8625F, 0.75F);
      super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      this.setBlockBounds(0.1875F, 1.1F, 0.1875F, 0.8125F, 1.1625F, 0.8125F);
      super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      this.setBlockBounds(0.1875F, 0.0F, 0.1875F, 0.8125F, 1.1625F, 0.8125F);
   }

   public AxisAlignedBB getSelectedBoundingBoxFromPool(World par1World, int par2, int par3, int par4) {
      this.setBlockBounds(0.1875F, 0.0F, 0.1875F, 0.8125F, 1.1625F, 0.8125F);
      return super.getCollisionBoundingBoxFromPool(par1World, par2, par3, par4);
   }

   public void onBlockPlacedBy(World par1World, int par2, int par3, int par4, EntityLivingBase par5EntityLivingBase, ItemStack par6ItemStack) {
      if(par5EntityLivingBase instanceof EntityPlayer) {
         EntityPlayer player = (EntityPlayer)par5EntityLivingBase;
         player.triggerAchievement(FurnitureAchievements.mailBox);
         if(!par1World.isRemote) {
            player.addChatComponentMessage(new ChatComponentTranslation("message.cfm.mailbox.claim_hint"));
         }
      }

   }

   public Item getItemDropped(int i, Random random, int j) {
      return MrCrayfishFurnitureMod.itemMailBox;
   }

   public float getExplosionResistance(Entity entity) {
      return entity instanceof EntityCreeper?1000.0F:super.blockResistance / 5.0F;
   }

   public void breakBlock(World par1World, int par2, int par3, int par4, Block par5, int par6) {
      TileEntityMailBox var7 = (TileEntityMailBox)par1World.getTileEntity(par2, par3, par4);
      if(var7 != null && !var7.locked) {
         for(int var8 = 0; !par1World.isRemote && var8 < var7.getSizeInventory(); ++var8) {
            ItemStack var9 = var7.getStackInSlot(var8);
            if(var9 != null) {
               float var10 = this.random.nextFloat() * 0.8F + 0.1F;
               float var11 = this.random.nextFloat() * 0.8F + 0.1F;

               EntityItem var14;
               for(float var12 = this.random.nextFloat() * 0.8F + 0.1F; var9.stackSize > 0; par1World.spawnEntityInWorld(var14)) {
                  int var13 = this.random.nextInt(21) + 10;
                  if(var13 > var9.stackSize) {
                     var13 = var9.stackSize;
                  }

                  var9.stackSize -= var13;
                  var14 = new EntityItem(par1World, (double)((float)par2 + var10), (double)((float)par3 + var11), (double)((float)par4 + var12), new ItemStack(var9.getItem(), var13, var9.getItemDamage()));
                  float var15 = 0.05F;
                  var14.motionX = (double)((float)this.random.nextGaussian() * var15);
                  var14.motionY = (double)((float)this.random.nextGaussian() * var15 + 0.2F);
                  var14.motionZ = (double)((float)this.random.nextGaussian() * var15);
                  if(var9.hasTagCompound()) {
                     var14.getEntityItem().setTagCompound((NBTTagCompound)var9.getTagCompound().copy());
                  }
               }
            }
         }

         super.breakBlock(par1World, par2, par3, par4, par5, par6);
      }

   }

   public boolean removedByPlayer(World world, EntityPlayer player, int x, int y, int z, boolean willHarvest) {
      TileEntityMailBox tileEntityMailBox = (TileEntityMailBox)world.getTileEntity(x, y, z);
      if(tileEntityMailBox == null) {
         return false;
      } else {
         int meta = world.getBlockMetadata(x, y, z);
         if(tileEntityMailBox.locked) {
            world.setBlock(x, y, z, this, meta, 2);
            if(!world.isRemote) {
               player.addChatComponentMessage(new ChatComponentTranslation("message.cfm.mailbox.unlock_to_break").setChatStyle(new net.minecraft.util.ChatStyle().setColor(EnumChatFormatting.RED)));
               return false;
            }
         } else {
            world.setBlockToAir(x, y, z);
            this.breakBlock(world, x, y, z, this, meta);
         }

         return true;
      }
   }

   public TileEntity createNewTileEntity(World var1, int var2) {
      return new TileEntityMailBox();
   }

   public boolean onBlockActivated(World par1World, int par2, int par3, int par4, EntityPlayer par5EntityPlayer, int par6, float par7, float par8, float par9) {
      TileEntity tile_entity = par1World.getTileEntity(par2, par3, par4);
      if(!par1World.isRemote && tile_entity instanceof TileEntityMailBox) {
         TileEntityMailBox tileEntityMailBox = (TileEntityMailBox)tile_entity;
         if(tileEntityMailBox.ownerName.isEmpty()) {
            tileEntityMailBox.setOwner(par5EntityPlayer);
            par5EntityPlayer.addChatComponentMessage(new ChatComponentTranslation("message.cfm.mailbox.owner_set", par5EntityPlayer.getCommandSenderName()));
            par1World.markBlockForUpdate(par2, par3, par4);
            return true;
         }

         tileEntityMailBox.tryAndUpdateName(par5EntityPlayer);
         if (tileEntityMailBox.ownerUUID != null)
            com.mrcrayfish.furniture.tileentity.MailboxSavedData.get(par1World).register(tileEntityMailBox.ownerUUID, tileEntityMailBox.ownerName);
         tileEntityMailBox.receivePending(par5EntityPlayer);
         if(!par5EntityPlayer.isSneaking()) {
            if(tileEntityMailBox.canOpen(tileEntityMailBox, par5EntityPlayer) && tileEntityMailBox.locked) {
               par5EntityPlayer.openGui(MrCrayfishFurnitureMod.instance, 0, par1World, par2, par3, par4);
            } else if(!par1World.isRemote && tileEntityMailBox.locked) {
               par5EntityPlayer.addChatComponentMessage(new ChatComponentTranslation("message.cfm.mailbox.belongs", tileEntityMailBox.ownerName));
            } else if(!tileEntityMailBox.locked) {
               par5EntityPlayer.openGui(MrCrayfishFurnitureMod.instance, 0, par1World, par2, par3, par4);
            }
         } else if(tileEntityMailBox.canOpen(tileEntityMailBox, par5EntityPlayer)) {
            if(tileEntityMailBox.locked) {
               tileEntityMailBox.setLocked(false);
               par5EntityPlayer.addChatComponentMessage(new ChatComponentTranslation("message.cfm.mailbox.unlocked").setChatStyle(new net.minecraft.util.ChatStyle().setColor(EnumChatFormatting.GREEN)));
            } else if(!tileEntityMailBox.locked) {
               tileEntityMailBox.setLocked(true);
               par5EntityPlayer.addChatComponentMessage(new ChatComponentTranslation("message.cfm.mailbox.locked").setChatStyle(new net.minecraft.util.ChatStyle().setColor(EnumChatFormatting.GREEN)));
            }
         } else {
            par5EntityPlayer.addChatComponentMessage(new ChatComponentTranslation("message.cfm.mailbox.no_unlock_permission").setChatStyle(new net.minecraft.util.ChatStyle().setColor(EnumChatFormatting.RED)));
         }
      }

      return true;
   }

   public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z) {
      return new ItemStack(MrCrayfishFurnitureMod.itemMailBox);
   }

   public void registerBlockIcons(IIconRegister par1IIconRegister) {
      super.blockIcon = Blocks.log.getBlockTextureFromSide(2);
   }
}
