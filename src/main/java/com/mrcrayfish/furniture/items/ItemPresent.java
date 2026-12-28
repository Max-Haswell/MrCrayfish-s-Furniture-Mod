package com.mrcrayfish.furniture.items;

import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.gui.inventory.InventoryPresent;
import com.mrcrayfish.furniture.tileentity.TileEntityPresent;
import com.mrcrayfish.furniture.util.NBTHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import java.util.List;

public class ItemPresent extends Item implements IMail
{
	@Override
	public void addInformation(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, List par3List, boolean par4)
	{
		if (par1ItemStack.hasTagCompound())
		{
			NBTTagCompound nbt = par1ItemStack.getTagCompound();
			if (nbt.hasKey("Author", 8))
				par3List.add(EnumChatFormatting.GRAY + "from " + nbt.getString("Author"));
			else
				par3List.add(EnumChatFormatting.GRAY + "Unsigned");
		}

	}

	@Override
	public boolean onItemUse(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side, float xOffset, float yOffset, float zOffset)
	{
		if (!world.getBlock(x, y, z).isSideSolid(world, x, y, z, ForgeDirection.UP))
			return false;

		if (stack == null || !stack.hasTagCompound() || !stack.getTagCompound().hasKey("Author", 8))
		{
			if (world.isRemote)
				player.addChatMessage(new net.minecraft.util.ChatComponentTranslation("message.cfm.present.sign_first"));
			return true;
		}

		NBTTagCompound contents = NBTHelper.getCompoundTag(stack, "Present");
		NBTTagList itemList = contents.getTagList("Items", 10);
		if (itemList.tagCount() == 0)
		{
			if (world.isRemote)
				player.addChatMessage(new net.minecraft.util.ChatComponentTranslation("message.cfm.present.empty_place"));
			return true;
		}

		int meta = this == MrCrayfishFurnitureMod.itemPresentGreen ? 1 : 0;
		if (!world.isAirBlock(x, y + 1, z) || !world.setBlock(x, y + 1, z, MrCrayfishFurnitureMod.present, meta, 2))
			return false;

		world.playSoundEffect(x + 0.5D, y + 0.5D, z + 0.5D, MrCrayfishFurnitureMod.present.stepSound.func_150496_b(), (MrCrayfishFurnitureMod.present.stepSound.getVolume() + 1.0F) / 2.0F, MrCrayfishFurnitureMod.present.stepSound.getPitch() * 0.8F);

		if (!world.isRemote)
		{
			TileEntity tile = world.getTileEntity(x, y + 1, z);
			if (tile instanceof TileEntityPresent)
			{
				TileEntityPresent tilePresent = (TileEntityPresent) tile;
				InventoryPresent presentInventory = new InventoryPresent(player, stack);
				for (int i = 0; i < presentInventory.getSizeInventory(); ++i)
					tilePresent.setContents(i, presentInventory.getStackInSlot(i));
				tilePresent.setOwner(stack.getTagCompound().getString("Author"));
			}
		}

		--stack.stackSize;
		return true;
	}

	@Override
	public ItemStack onItemRightClick(ItemStack par1ItemStack, World par2World, EntityPlayer par3EntityPlayer)
	{
		if (!par2World.isRemote)
		{
			NBTTagCompound nbt = par1ItemStack.getTagCompound();
			if (nbt == null || !nbt.hasKey("Author", 8))
				par3EntityPlayer.openGui(MrCrayfishFurnitureMod.instance, 9, par2World, 0, 0, 0);
			else if (nbt.getString("Author").isEmpty())
				par3EntityPlayer.addChatMessage(new net.minecraft.util.ChatComponentTranslation("message.cfm.present.signed_cannot_unwrap"));
		}

		return par1ItemStack;
	}

	public static IInventory getInv(EntityPlayer par1EntityPlayer)
	{
		ItemStack present = par1EntityPlayer.getCurrentEquippedItem();
		InventoryPresent invPresent = null;
		if (present != null && present.getItem() instanceof ItemPresent)
			invPresent = new InventoryPresent(par1EntityPlayer, present);

		return invPresent;
	}
}
