package com.mrcrayfish.furniture.blocks;

import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.api.Recipes;
import com.mrcrayfish.furniture.proxy.ClientProxy;
import com.mrcrayfish.furniture.proxy.CommonProxy;
import com.mrcrayfish.furniture.tileentity.TileEntityChoppingBoard;
import com.mrcrayfish.furniture.util.CollisionHelper;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockChoppingBoard extends BlockContainer {
   private Random random = new Random();

   public BlockChoppingBoard(Material material) {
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
      return CommonProxy.renderChoppingBoard;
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

   public void breakBlock(World par1World, int par2, int par3, int par4, Block par5, int par6) {
      TileEntityChoppingBoard var7 = (TileEntityChoppingBoard)par1World.getTileEntity(par2, par3, par4);
      if(var7 != null && !par1World.isRemote) {
         ItemStack var9 = var7.getFood();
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

   public boolean onBlockActivated(World par1World, int par2, int par3, int par4, EntityPlayer par5EntityPlayer, int par6, float par7, float par8, float par9) {
      ItemStack currentItem = par5EntityPlayer.getCurrentEquippedItem();
      TileEntity tileEntity = par1World.getTileEntity(par2, par3, par4);
      if(tileEntity instanceof TileEntityChoppingBoard) {
         TileEntityChoppingBoard tileEntityChoppingBoard = (TileEntityChoppingBoard)tileEntity;
         if(currentItem != null) {
            if(Recipes.getChoppingBoardRecipeFromInput(currentItem) != null && tileEntityChoppingBoard.getFood() == null) {
               ItemStack food = currentItem.copy();
               food.stackSize = 1;
               tileEntityChoppingBoard.setFood(food);
               par1World.markBlockForUpdate(par2, par3, par4);
               --currentItem.stackSize;
               return true;
            }

            if(currentItem.getItem() == MrCrayfishFurnitureMod.itemKnife && tileEntityChoppingBoard.getFood() != null) {
               tileEntityChoppingBoard.chopFood(currentItem, par5EntityPlayer);
               return true;
            }
         }

         if(tileEntityChoppingBoard.getFood() != null) {
            if(!par1World.isRemote) {
               EntityItem entityFood = new EntityItem(par1World, (double)par2 + 0.5D, (double)par3 + 0.4D, (double)par4 + 0.5D, tileEntityChoppingBoard.getFood());
               par1World.spawnEntityInWorld(entityFood);
            }

            tileEntityChoppingBoard.setFood((ItemStack)null);
         }
      }

      return true;
   }

   public void setBlockBoundsBasedOnState(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
      int metadata = par1IBlockAccess.getBlockMetadata(par2, par3, par4);
      float[] data = CollisionHelper.fixRotation(metadata, 0.1875F, 0.0F, 0.875F, 1.0F);
      this.setBlockBounds(data[0], 0.0F, data[1], data[2], 0.09375F, data[3]);
   }

   public void addCollisionBoxesToList(World par1World, int i, int j, int k, AxisAlignedBB par5AxisAlignedBB, List arrayList, Entity par7Entity) {
      int metadata = par1World.getBlockMetadata(i, j, k);
      float[] data = CollisionHelper.fixRotation(metadata, 0.25F, 0.0625F, 0.8125F, 0.9375F);
      this.setBlockBounds(data[0], 0.0F, data[1], data[2], 0.0625F, data[3]);
      super.addCollisionBoxesToList(par1World, i, j, k, par5AxisAlignedBB, arrayList, par7Entity);
   }

   public TileEntity createNewTileEntity(World var1, int var2) {
      return new TileEntityChoppingBoard();
   }

   public Item getItemDropped(int i, Random random, int j) {
      return MrCrayfishFurnitureMod.itemChoppingBoard;
   }

   public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z) {
      return new ItemStack(MrCrayfishFurnitureMod.itemChoppingBoard);
   }

   public void registerBlockIcons(IIconRegister par1IIconRegister) {
      super.blockIcon = Blocks.planks.getIcon(0, 0);
   }
}
