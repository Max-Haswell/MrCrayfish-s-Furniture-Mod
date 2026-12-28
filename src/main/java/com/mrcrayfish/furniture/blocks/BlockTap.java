package com.mrcrayfish.furniture.blocks;

import com.mrcrayfish.furniture.FurnitureAchievements;
import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.proxy.ClientProxy;
import com.mrcrayfish.furniture.proxy.CommonProxy;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockTap extends Block {
   public BlockTap(Material material) {
      super(material);
   }

   public boolean isOpaqueCube() {
      return false;
   }

   public boolean renderAsNormalBlock() {
      return false;
   }

   public int getRenderType() {
      CommonProxy var10000 = MrCrayfishFurnitureMod.proxy;
      return CommonProxy.renderTap;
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

   public void onBlockPlacedBy(World par1World, int par2, int par3, int par4, EntityLivingBase par5EntityLivingBase, ItemStack par6ItemStack) {
      ((EntityPlayer)par5EntityLivingBase).triggerAchievement(FurnitureAchievements.gardening);
   }

   public boolean onBlockActivated(World world, int i, int j, int k, EntityPlayer entityplayer, int par6, float par7, float par8, float par9) {
      if(!world.isRemote) {
         if(this.hasWaterSource(world, i, j, k)) {
            int l = world.getBlockMetadata(i, j, k);
            int targetX = i;
            int targetY = j;
            int targetZ = k;
            switch(l) {
            case 0:
               targetZ = k - 1;
               break;
            case 1:
               targetX = i + 1;
               break;
            case 2:
               targetZ = k + 1;
               break;
            case 3:
               targetX = i - 1;
               break;
            default:
               return true;
            }

            if(world.isAirBlock(targetX, targetY, targetZ) && world.setBlock(targetX, targetY, targetZ, Blocks.water)) {
               world.setBlockToAir(i, j - 2, k);
               entityplayer.triggerAchievement(FurnitureAchievements.tapped);
            } else {
               entityplayer.addChatComponentMessage(new ChatComponentTranslation("message.cfm.tap.output_blocked"));
            }
         } else {
            entityplayer.addChatComponentMessage(new ChatComponentTranslation("message.cfm.tap.no_water_source"));
         }
      }

      return true;
   }

   public boolean hasWaterSource(World world, int x, int y, int z) {
      return world.getBlock(x, y - 2, z) == Blocks.water && world.getBlockMetadata(x, y - 2, z) == 0;
   }

   public void addCollisionBoxesToList(World par1World, int i, int j, int k, AxisAlignedBB par5AxisAlignedBB, List arrayList, Entity par7Entity) {
      this.setBlockBounds(0.4375F, 0.0F, 0.4375F, 0.5625F, 0.8F, 0.5625F);
      super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      int l = par1World.getBlockMetadata(i, j, k);
      if(l == 3) {
         this.setBlockBounds(0.125F, 0.8F, 0.4375F, 0.5625F, 0.9F, 0.5625F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.125F, 0.7F, 0.4375F, 0.25F, 0.8F, 0.5625F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      }

      if(l == 1) {
         this.setBlockBounds(0.4375F, 0.8F, 0.4375F, 0.875F, 0.9F, 0.5625F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.75F, 0.7F, 0.4375F, 0.875F, 0.8F, 0.5625F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      }

      if(l == 2) {
         this.setBlockBounds(0.4375F, 0.8F, 0.4375F, 0.5625F, 0.9F, 0.875F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.4375F, 0.7F, 0.75F, 0.5625F, 0.8F, 0.875F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      }

      if(l == 0) {
         this.setBlockBounds(0.4375F, 0.8F, 0.125F, 0.5625F, 0.9F, 0.5625F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
         this.setBlockBounds(0.4375F, 0.7F, 0.125F, 0.5625F, 0.8F, 0.25F);
         super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      }

   }

   public void setBlockBoundsBasedOnState(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
      int l = par1IBlockAccess.getBlockMetadata(par2, par3, par4);
      if(l == 3) {
         this.setBlockBounds(0.125F, 0.0F, 0.4F, 0.5625F, 1.0F, 0.6F);
      }

      if(l == 1) {
         this.setBlockBounds(0.4375F, 0.0F, 0.4F, 0.875F, 1.0F, 0.6F);
      }

      if(l == 2) {
         this.setBlockBounds(0.4F, 0.0F, 0.4375F, 0.6F, 1.0F, 0.875F);
      }

      if(l == 0) {
         this.setBlockBounds(0.4F, 0.0F, 0.125F, 0.6F, 1.0F, 0.5625F);
      }

   }

   public Item getItemDropped(int i, Random random, int j) {
      return MrCrayfishFurnitureMod.itemTap;
   }

   public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z) {
      return new ItemStack(MrCrayfishFurnitureMod.itemTap);
   }

   public void registerBlockIcons(IIconRegister par1IIconRegister) {
      super.blockIcon = Blocks.stone.getBlockTextureFromSide(1);
   }
}
