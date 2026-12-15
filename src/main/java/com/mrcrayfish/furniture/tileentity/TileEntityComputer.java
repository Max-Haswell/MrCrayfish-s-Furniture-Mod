package com.mrcrayfish.furniture.tileentity;

import com.mrcrayfish.furniture.api.RecipeData;
import com.mrcrayfish.furniture.api.Recipes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class TileEntityComputer extends TileEntity implements IInventory
{
	private ItemStack paySlot = null;
	public int stockNum = 0;
	private boolean isTrading = false;

	@Override
	public int getSizeInventory()
	{
		return 1;
	}

	@Override
	public ItemStack getStackInSlot(int slot)
	{
		return slot == 0 ? this.paySlot : null;
	}

	@Override
	public ItemStack decrStackSize(int slot, int amount)
	{
		if (slot != 0 || amount <= 0 || this.paySlot == null)
			return null;
		if (this.paySlot != null)
		{
			if (this.paySlot.stackSize <= amount)
			{
				ItemStack stack = this.paySlot;
				this.paySlot = null;
				this.markDirty();
				return stack;
			}
			ItemStack stack = this.paySlot.splitStack(amount);
			if (this.paySlot.stackSize == 0)
				this.paySlot = null;
			this.markDirty();
			return stack;
		}
		return null;
	}

	@Override
	public ItemStack getStackInSlotOnClosing(int slot)
	{
		if (slot != 0 || this.paySlot == null)
			return null;
		if (this.paySlot != null)
		{
			ItemStack stack = this.paySlot;
			this.paySlot = null;
			return stack;
		}
		return null;
	}

	@Override
	public void setInventorySlotContents(int slot, ItemStack stack)
	{
		if (slot != 0 || (stack != null && !this.isItemValidForSlot(slot, stack)))
			return;
		// TODO gamerforEA code start
		if (stack != null && stack.stackSize <= 0)
			stack = null;
		// TODO gamerforEA code end

		this.paySlot = stack;
		if (stack != null && stack.stackSize > this.getInventoryStackLimit())
			stack.stackSize = this.getInventoryStackLimit();
		this.markDirty();
	}

	public String getInvName()
	{
		return "Computer";
	}

	public void takeEmeraldFromSlot(int price)
	{
		if (price <= 0 || this.paySlot == null || this.paySlot.stackSize < price)
			return;
		if (this.paySlot != null)
		{
			this.paySlot.stackSize -= price;

			// TODO gamerforEA code start
			if (this.paySlot.stackSize <= 0)
				this.paySlot = null;
			// TODO gamerforEA code end
		}

		this.markDirty();
	}

	public void clearInventory()
	{
		this.paySlot = null;
		this.markDirty();
	}

	@Override
	public void readFromNBT(NBTTagCompound par1NBTTagCompound)
	{
		super.readFromNBT(par1NBTTagCompound);
		this.stockNum = par1NBTTagCompound.getInteger("StockNum");
		this.paySlot = par1NBTTagCompound.hasKey("Payment", 10) ? ItemStack.loadItemStackFromNBT(par1NBTTagCompound.getCompoundTag("Payment")) : null;
	}

	@Override
	public void writeToNBT(NBTTagCompound par1NBTTagCompound)
	{
		super.writeToNBT(par1NBTTagCompound);
		par1NBTTagCompound.setInteger("StockNum", this.stockNum);
		if (this.paySlot != null)
			par1NBTTagCompound.setTag("Payment", this.paySlot.writeToNBT(new NBTTagCompound()));
		else
			par1NBTTagCompound.removeTag("Payment");
	}

	public void setBrowsingInfo(int stockNum)
	{
		this.stockNum = stockNum;
	}

	public int getBrowsingInfo()
	{
		return this.stockNum;
	}

	public void setTrading(boolean isUsing)
	{
		this.isTrading = isUsing;
	}

	public boolean isTrading()
	{
		return this.isTrading;
	}

	@Override
	public int getInventoryStackLimit()
	{
		return 64;
	}

	@Override
	public boolean isUseableByPlayer(EntityPlayer player)
	{
		return player != null && this.worldObj != null && this.worldObj.getTileEntity(this.xCoord, this.yCoord, this.zCoord) == this && player.getDistanceSq((double) this.xCoord + 0.5D, (double) this.yCoord + 0.5D, (double) this.zCoord + 0.5D) <= 64.0D;
	}

	@Override
	public void updateContainingBlockInfo()
	{
		super.updateContainingBlockInfo();
	}

	@Override
	public void updateEntity()
	{
		super.updateEntity();
	}

	@Override
	public void openInventory()
	{
	}

	@Override
	public void closeInventory()
	{
		this.setTrading(false);
	}

	@Override
	public void invalidate()
	{
		this.updateContainingBlockInfo();
		super.invalidate();
	}

	@Override
	public boolean isItemValidForSlot(int slot, ItemStack stack)
	{
		if (slot != 0 || stack == null)
			return false;

		RecipeData[] recipes = Recipes.getMineBayItems();
		if (recipes == null)
			return false;
		for (RecipeData recipe : recipes)
		{
			if (recipe != null && recipe.getCurrency() != null && stack.isItemEqual(recipe.getCurrency()) && ItemStack.areItemStackTagsEqual(stack, recipe.getCurrency()))
				return true;
		}
		return false;
	}

	@Override
	public String getInventoryName()
	{
		return "Computer";
	}

	@Override
	public boolean hasCustomInventoryName()
	{
		return false;
	}
}
