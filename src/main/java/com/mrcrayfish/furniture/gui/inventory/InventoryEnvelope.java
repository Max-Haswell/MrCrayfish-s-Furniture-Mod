package com.mrcrayfish.furniture.gui.inventory;

import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.items.IMail;
import com.mrcrayfish.furniture.util.NBTHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

import java.util.UUID;

public class InventoryEnvelope extends InventoryBasic
{
	protected EntityPlayer playerEntity;

	// TODO gamerforEA code replace, old code:
	// protected static ItemStack envelope;
	protected ItemStack envelope;
	// TODO gamerforEA code end

	protected boolean reading = false;
	protected String uniqueID = "";

	public InventoryEnvelope(EntityPlayer player, ItemStack envelope)
	{
		super("Envelope", false, getInventorySize());
		this.playerEntity = player;
		this.envelope = envelope;


		if (!this.hasInventory())
		{
			this.uniqueID = UUID.randomUUID().toString();
			this.createInventory();
		}

		this.loadInventory();
	}

	@Override
	public void markDirty()
	{
		super.markDirty();
		if (!this.reading)
			this.saveInventory();

	}

	public boolean isSigned()
	{
		return this.envelope != null && this.envelope.getItem() == MrCrayfishFurnitureMod.itemEnvelopeSigned;
	}

	@Override
	public void openInventory()
	{
		this.loadInventory();
	}

	@Override
	public void closeInventory()
	{
		this.saveInventory();
	}

	protected static int getInventorySize()
	{
		return 2;
	}

	protected boolean hasInventory()
	{
		return NBTHelper.hasTag(this.envelope, "Envelope");
	}

	protected void createInventory()
	{
		this.writeToNBT();
	}

	protected void setNBT()
	{
		for (ItemStack itemStack : this.playerEntity.inventory.mainInventory)
		{
			if (itemStack != null && itemStack.getItem() instanceof IMail)
			{
				NBTTagCompound nbt = itemStack.getTagCompound();
				if (nbt != null && nbt.getCompoundTag("Envelope").getString("UniqueID").equals(this.uniqueID))
				{
					itemStack.setTagCompound(this.envelope.getTagCompound());
					break;
				}
			}
		}

	}

	public void loadInventory()
	{
		this.readFromNBT();
	}

	public void saveInventory()
	{
		this.writeToNBT();
		this.setNBT();
	}

	public String getSender()
	{
		return NBTHelper.getString(this.envelope, "Author");
	}

	protected void readFromNBT()
	{
		this.reading = true;
		NBTTagCompound nbt = NBTHelper.getCompoundTag(this.envelope, "Envelope");
		if ("".equals(this.uniqueID))
		{
			this.uniqueID = nbt.getString("UniqueID");
			if ("".equals(this.uniqueID))
				this.uniqueID = UUID.randomUUID().toString();
		}

		NBTTagList itemList = NBTHelper.getCompoundTag(this.envelope, "Envelope").getTagList("Items", 10);

		boolean migratedHiddenItems = false;
		for (int i = 0; i < itemList.tagCount(); ++i)
		{
			NBTTagCompound slotEntry = itemList.getCompoundTagAt(i);
			int j = slotEntry.getByte("Slot") & 255;
			ItemStack stack = ItemStack.loadItemStackFromNBT(slotEntry);
			if (stack == null)
				continue;
			if (j < this.getSizeInventory())
				this.setInventorySlotContents(j, stack);
			else if (j < 6 && this.playerEntity != null && this.playerEntity.worldObj != null && !this.playerEntity.worldObj.isRemote)
			{
				if (!this.playerEntity.inventory.addItemStackToInventory(stack))
					this.playerEntity.worldObj.spawnEntityInWorld(new net.minecraft.entity.item.EntityItem(this.playerEntity.worldObj, this.playerEntity.posX, this.playerEntity.posY, this.playerEntity.posZ, stack));
				migratedHiddenItems = true;
			}
		}

		this.reading = false;
		if (migratedHiddenItems)
			this.writeToNBT();
	}

	protected void writeToNBT()
	{
		NBTTagList itemList = new NBTTagList();

		for (int i = 0; i < this.getSizeInventory(); ++i)
		{
			if (this.getStackInSlot(i) != null)
			{
				NBTTagCompound slotEntry = new NBTTagCompound();
				slotEntry.setByte("Slot", (byte) i);
				this.getStackInSlot(i).writeToNBT(slotEntry);
				itemList.appendTag(slotEntry);
			}
		}

		NBTTagCompound inventory = new NBTTagCompound();
		inventory.setTag("Items", itemList);
		inventory.setString("UniqueID", this.uniqueID);
		NBTHelper.setCompoundTag(this.envelope, "Envelope", inventory);
	}

	// TODO gamerforEA code start
	public void writeToNBT(NBTTagCompound nbt)
	{
		NBTTagList itemList = new NBTTagList();

		for (int i = 0; i < this.getSizeInventory(); ++i)
		{
			ItemStack stackInSlot = this.getStackInSlot(i);
			if (stackInSlot != null)
			{
				NBTTagCompound slotEntry = new NBTTagCompound();
				slotEntry.setByte("Slot", (byte) i);
				stackInSlot.writeToNBT(slotEntry);
				itemList.appendTag(slotEntry);
			}
		}

		NBTTagCompound inventoryNbt = new NBTTagCompound();
		inventoryNbt.setTag("Items", itemList);
		inventoryNbt.setString("UniqueID", this.uniqueID);
		nbt.setTag("Envelope", inventoryNbt);
	}
	// TODO gamerforEA code end
}
