package com.mrcrayfish.furniture.blocks;

import com.mrcrayfish.furniture.FurnitureAchievements;
import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.proxy.ClientProxy;
import com.mrcrayfish.furniture.proxy.CommonProxy;
import com.mrcrayfish.furniture.tileentity.TileEntityComputer;
import java.util.Random;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockComputer extends BlockContainer {
   public BlockComputer(Material material) {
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
      return CommonProxy.renderComputer;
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

   public Item getItemDropped(int i, Random random, int j) {
      return MrCrayfishFurnitureMod.itemComputer;
   }

   public AxisAlignedBB getSelectedBoundingBoxFromPool(World par1World, int par2, int par3, int par4) {
      this.setBlockBounds(0.1F, 0.0F, 0.1F, 0.9F, 1.0F, 0.9F);
      return super.getCollisionBoundingBoxFromPool(par1World, par2, par3, par4);
   }

   public TileEntity createNewTileEntity(World var1, int var2) {
      return new TileEntityComputer();
   }

   public void onBlockPlacedBy(World par1World, int par2, int par3, int par4, EntityLivingBase par5EntityLivingBase, ItemStack par6ItemStack) {
      ((EntityPlayer)par5EntityLivingBase).triggerAchievement(FurnitureAchievements.modernTechnology);
   }

   public boolean onBlockActivated(World par1World, int par2, int par3, int par4, EntityPlayer par5EntityPlayer, int par6, float par7, float par8, float par9) {
      if(!par1World.isRemote) {
         TileEntity tile_entity = par1World.getTileEntity(par2, par3, par4);
         if(tile_entity instanceof TileEntityComputer && !par5EntityPlayer.isSneaking()) {
            TileEntityComputer tileEntityComputer = (TileEntityComputer)tile_entity;
            if(!tileEntityComputer.isTrading()) {
               tileEntityComputer.setTrading(true);
               par5EntityPlayer.openGui(MrCrayfishFurnitureMod.instance, 0, par1World, par2, par3, par4);
            } else {
               par5EntityPlayer.addChatComponentMessage(new ChatComponentTranslation("message.cfm.computer.in_use"));
            }
         }
      }

      return true;
   }

   public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z) {
      return new ItemStack(MrCrayfishFurnitureMod.itemComputer);
   }

   public void registerBlockIcons(IIconRegister par1IIconRegister) {
      super.blockIcon = Blocks.iron_block.getBlockTextureFromSide(1);
   }
}
