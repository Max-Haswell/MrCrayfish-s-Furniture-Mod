package com.mrcrayfish.furniture.blocks;

import com.mrcrayfish.furniture.FurnitureAchievements;
import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.blocks.BlockSittable;
import com.mrcrayfish.furniture.proxy.ClientProxy;
import com.mrcrayfish.furniture.proxy.CommonProxy;
import com.mrcrayfish.furniture.util.CollisionHelper;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.StatCollector;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockToilet extends BlockSittable {
   public BlockToilet(Material material) {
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
      return CommonProxy.renderToilet;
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
      ((EntityPlayer)par5EntityLivingBase).triggerAchievement(FurnitureAchievements.bathroom);
   }

   public boolean onBlockActivated(World par1World, int par2, int par3, int par4, EntityPlayer par5EntityPlayer, int par6, float par7, float par8, float par9) {
      if(!par5EntityPlayer.isSneaking()) {
         if(this.sitOnBlockWithRotationOffset(par1World, par2, par3, par4, par5EntityPlayer, 0.55D, par1World.getBlockMetadata(par2, par3, par4), 0.15D) && par1World.isRemote) {
            par5EntityPlayer.addChatComponentMessage(new ChatComponentText(StatCollector.translateToLocal("message.cfm.toilet.farts")));
         }
      } else {
         for(EntityItem item : par1World.getEntitiesWithinAABB(EntityItem.class, AxisAlignedBB.getBoundingBox((double)par2, (double)par3, (double)par4, (double)par2 + 1.0D, (double)par3 + 1.0D, (double)par4 + 1.0D).expand(1.0D, 1.0D, 1.0D))) {
            item.setDead();
         }

         par1World.playSoundEffect((double)par2, (double)par3, (double)par4, "cfm:flush", 0.75F, 1.0F);
      }

      return true;
   }

   public void addCollisionBoxesToList(World par1World, int i, int j, int k, AxisAlignedBB par5AxisAlignedBB, List arrayList, Entity par7Entity) {
      int l = par1World.getBlockMetadata(i, j, k);
      float[] data = CollisionHelper.fixRotation(l, 0.65F, 0.0F, 1.0F, 1.0F);
      this.setBlockBounds(data[0], 0.5F, data[1], data[2], 1.1F, data[3]);
      super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
      this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
      super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
   }

   public void setBlockBoundsBasedOnState(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
      int l = par1IBlockAccess.getBlockMetadata(par2, par3, par4);
      float[] data = CollisionHelper.fixRotation(l, 0.1F, 0.15F, 1.0F, 0.85F);
      this.setBlockBounds(data[0], 0.0F, data[1], data[2], 1.0F, data[3]);
   }

   public Item getItemDropped(int i, Random random, int j) {
      return MrCrayfishFurnitureMod.itemToilet;
   }

   public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z) {
      return new ItemStack(MrCrayfishFurnitureMod.itemToilet);
   }

   public void registerBlockIcons(IIconRegister par1IIconRegister) {
      super.blockIcon = Blocks.quartz_block.getBlockTextureFromSide(1);
   }
}
