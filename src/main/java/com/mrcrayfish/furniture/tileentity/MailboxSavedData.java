package com.mrcrayfish.furniture.tileentity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;

/** Persistent address book and offline-delivery queue for player-owned mailboxes. */
public class MailboxSavedData extends WorldSavedData
{
	private static final String DATA_NAME = "cfm_mailbox_directory";
	private final Map<String, String> addresses = new HashMap<String, String>();
	private final Map<String, List<ItemStack>> pending = new HashMap<String, List<ItemStack>>();

	public MailboxSavedData()
	{
		super(DATA_NAME);
	}

	public MailboxSavedData(String name)
	{
		super(name);
	}

	public static MailboxSavedData get(World world)
	{
		World storageWorld = net.minecraftforge.common.DimensionManager.getWorld(0);
		if (storageWorld == null)
			storageWorld = world;
		MailboxSavedData data = (MailboxSavedData) storageWorld.perWorldStorage.loadData(MailboxSavedData.class, DATA_NAME);
		if (data == null)
		{
			data = new MailboxSavedData();
			storageWorld.perWorldStorage.setData(DATA_NAME, data);
		}
		return data;
	}

	public void register(UUID owner, String name)
	{
		if (owner == null || name == null || name.trim().length() == 0)
			return;
		String id = owner.toString();
		if (!name.equals(this.addresses.put(id, name)))
			this.markDirty();
	}

	public List<Recipient> getRecipients(UUID exclude)
	{
		List<Recipient> result = new ArrayList<Recipient>();
		for (Map.Entry<String, String> entry : this.addresses.entrySet())
		{
			if (exclude != null && exclude.toString().equals(entry.getKey()))
				continue;
			try
			{
				result.add(new Recipient(UUID.fromString(entry.getKey()), entry.getValue()));
			}
			catch (IllegalArgumentException ignored)
			{
				// Ignore corrupt legacy address entries.
			}
		}
		Collections.sort(result, new Comparator<Recipient>()
		{
			@Override
			public int compare(Recipient a, Recipient b)
			{
				return a.name.compareToIgnoreCase(b.name);
			}
		});
		return result;
	}

	public boolean enqueue(UUID recipient, ItemStack mail)
	{
		if (recipient == null || mail == null || !this.addresses.containsKey(recipient.toString()))
			return false;
		String id = recipient.toString();
		List<ItemStack> items = this.pending.get(id);
		if (items != null && items.size() >= 128)
			return false;
		if (items == null)
		{
			items = new ArrayList<ItemStack>();
			this.pending.put(id, items);
		}
		items.add(mail.copy());
		this.markDirty();
		return true;
	}

	public List<ItemStack> getPending(UUID recipient, int limit)
	{
		List<ItemStack> result = new ArrayList<ItemStack>();
		if (recipient == null || limit <= 0)
			return result;
		List<ItemStack> items = this.pending.get(recipient.toString());
		if (items != null)
			for (int i = 0; i < items.size() && result.size() < limit; i++)
				result.add(items.get(i).copy());
		return result;
	}

	public void acknowledgeDelivered(UUID recipient, int count)
	{
		if (recipient == null || count <= 0)
			return;
		String id = recipient.toString();
		List<ItemStack> items = this.pending.get(id);
		if (items == null)
			return;
		for (int i = 0; i < count && !items.isEmpty(); i++)
			items.remove(0);
		if (items.isEmpty())
			this.pending.remove(id);
		this.markDirty();
	}

	@Override
	public void readFromNBT(NBTTagCompound nbt)
	{
		this.addresses.clear();
		this.pending.clear();
		NBTTagList addressList = nbt.getTagList("Addresses", 10);
		for (int i = 0; i < addressList.tagCount(); i++)
		{
			NBTTagCompound entry = addressList.getCompoundTagAt(i);
			String id = entry.getString("UUID");
			String name = entry.getString("Name");
			try
			{
				UUID.fromString(id);
				if (!name.isEmpty())
					this.addresses.put(id, name);
			}
			catch (IllegalArgumentException ignored)
			{
				// Skip malformed UUIDs without preventing the rest of the directory from loading.
			}
		}
		NBTTagList pendingList = nbt.getTagList("Pending", 10);
		for (int i = 0; i < pendingList.tagCount(); i++)
		{
			NBTTagCompound entry = pendingList.getCompoundTagAt(i);
			String id = entry.getString("UUID");
			try
			{
				UUID.fromString(id);
				NBTTagList stacks = entry.getTagList("Items", 10);
				List<ItemStack> items = new ArrayList<ItemStack>();
				for (int j = 0; j < stacks.tagCount(); j++)
				{
					ItemStack stack = ItemStack.loadItemStackFromNBT(stacks.getCompoundTagAt(j));
					if (stack != null)
						items.add(stack);
				}
				if (!items.isEmpty())
					this.pending.put(id, items);
			}
			catch (IllegalArgumentException ignored)
			{
				// Ignore malformed queue entries.
			}
		}
	}

	@Override
	public void writeToNBT(NBTTagCompound nbt)
	{
		NBTTagList addressList = new NBTTagList();
		for (Map.Entry<String, String> entry : this.addresses.entrySet())
		{
			NBTTagCompound tag = new NBTTagCompound();
			tag.setString("UUID", entry.getKey());
			tag.setString("Name", entry.getValue());
			addressList.appendTag(tag);
		}
		nbt.setTag("Addresses", addressList);

		NBTTagList pendingList = new NBTTagList();
		for (Map.Entry<String, List<ItemStack>> entry : this.pending.entrySet())
		{
			NBTTagCompound tag = new NBTTagCompound();
			tag.setString("UUID", entry.getKey());
			NBTTagList stacks = new NBTTagList();
			for (ItemStack stack : entry.getValue())
				if (stack != null)
					stacks.appendTag(stack.writeToNBT(new NBTTagCompound()));
			tag.setTag("Items", stacks);
			pendingList.appendTag(tag);
		}
		nbt.setTag("Pending", pendingList);
	}

	public static final class Recipient
	{
		public final UUID id;
		public final String name;

		public Recipient(UUID id, String name)
		{
			this.id = id;
			this.name = name;
		}
	}
}
