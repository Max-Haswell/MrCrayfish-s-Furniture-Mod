package com.mrcrayfish.furniture.network.message;

import java.util.UUID;

import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.gui.containers.ContainerMailBox;
import com.mrcrayfish.furniture.items.IMail;
import com.mrcrayfish.furniture.network.message.PacketValidation;
import com.mrcrayfish.furniture.tileentity.MailboxSavedData;
import com.mrcrayfish.furniture.tileentity.TileEntityMailBox;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentTranslation;

public class MessageMailboxSend implements IMessage, IMessageHandler<MessageMailboxSend, IMessage>
{
	private String recipientId = "";
	private int x, y, z;
	private String letterText = "";

	public MessageMailboxSend() {}

	public MessageMailboxSend(UUID recipient, int x, int y, int z)
	{
		this(recipient, x, y, z, "");
	}

	public MessageMailboxSend(UUID recipient, int x, int y, int z, String letterText)
	{
		this.recipientId = recipient == null ? "" : recipient.toString();
		this.x = x;
		this.y = y;
		this.z = z;
		this.letterText = letterText == null ? "" : letterText;
	}

	@Override
	public void fromBytes(ByteBuf buf)
	{
		this.recipientId = cpw.mods.fml.common.network.ByteBufUtils.readUTF8String(buf);
		this.x = buf.readInt();
		this.y = buf.readInt();
		this.z = buf.readInt();
		this.letterText = cpw.mods.fml.common.network.ByteBufUtils.readUTF8String(buf);
	}

	@Override
	public void toBytes(ByteBuf buf)
	{
		cpw.mods.fml.common.network.ByteBufUtils.writeUTF8String(buf, this.recipientId);
		buf.writeInt(this.x);
		buf.writeInt(this.y);
		buf.writeInt(this.z);
		cpw.mods.fml.common.network.ByteBufUtils.writeUTF8String(buf, this.letterText == null ? "" : this.letterText);
	}

	@Override
	public IMessage onMessage(MessageMailboxSend message, MessageContext ctx)
	{
		if (message == null || ctx == null || ctx.getServerHandler() == null)
			return null;
		EntityPlayerMP player = ctx.getServerHandler().playerEntity;
		if (player == null || !(player.openContainer instanceof ContainerMailBox))
			return null;
		TileEntity tile = PacketValidation.getNearbyTile(player, message.x, message.y, message.z);
		ContainerMailBox container = (ContainerMailBox) player.openContainer;
		if (!(tile instanceof TileEntityMailBox) || container.func_85151_d() != tile)
			return null;

		UUID recipient;
		try
		{
			recipient = UUID.fromString(message.recipientId);
		}
		catch (IllegalArgumentException invalidRecipient)
		{
			return null;
		}
		if (recipient.equals(player.getUniqueID()))
			return null;

		MailboxSavedData data = MailboxSavedData.get(player.worldObj);
		String letter = message.letterText == null ? "" : message.letterText.trim();
		if (!letter.isEmpty())
		{
			if (letter.length() > 256)
				letter = letter.substring(0, 256);
			ItemStack writtenLetter = createWrittenLetter(player, letter);
			if (!data.enqueue(recipient, writtenLetter))
			{
				player.addChatMessage(new ChatComponentTranslation("message.cfm.mailbox.delivery_failed"));
				return null;
			}
			player.addChatMessage(new ChatComponentTranslation("message.cfm.mailbox.letter_sent"));
			return null;
		}

		int parcelSlot = findFilledParcel(player);
		if (parcelSlot < 0)
		{
			player.addChatMessage(new ChatComponentTranslation("message.cfm.mailbox.hold_mail"));
			return null;
		}
		ItemStack parcel = player.inventory.getStackInSlot(parcelSlot);
		if (!data.enqueue(recipient, parcel))
		{
			player.addChatMessage(new ChatComponentTranslation("message.cfm.mailbox.delivery_failed"));
			return null;
		}

		--parcel.stackSize;
		if (parcel.stackSize <= 0)
			player.inventory.setInventorySlotContents(parcelSlot, null);
		player.inventory.markDirty();
		player.inventoryContainer.detectAndSendChanges();
		player.addChatMessage(new ChatComponentTranslation("message.cfm.mailbox.delivery_sent"));
		return null;
	}

	private static ItemStack createWrittenLetter(EntityPlayerMP player, String text)
	{
		ItemStack letter = new ItemStack(MrCrayfishFurnitureMod.itemEnvelopeSigned);
		NBTTagCompound root = new NBTTagCompound();
		NBTTagCompound envelope = new NBTTagCompound();
		envelope.setTag("Items", new NBTTagList());
		envelope.setString("Message", text);
		root.setTag("Envelope", envelope);
		root.setString("Author", player.getCommandSenderName());
		letter.setTagCompound(root);
		letter.setStackDisplayName("Mail");
		return letter;
	}

	private static int findFilledParcel(EntityPlayerMP player)
	{
		for (int slot = 0; slot < player.inventory.mainInventory.length; slot++)
			if (isFilledSignedMail(player.inventory.getStackInSlot(slot)))
				return slot;
		return -1;
	}

	private static boolean isFilledSignedMail(ItemStack stack)
	{
		if (stack == null || !(stack.getItem() instanceof IMail))
			return false;
		String tag = stack.getItem() == MrCrayfishFurnitureMod.itemEnvelopeSigned ? "Envelope" : stack.getItem() == MrCrayfishFurnitureMod.itemPackageSigned ? "Package" : null;
		if (tag == null || !stack.hasTagCompound() || !stack.getTagCompound().hasKey(tag, 10))
			return false;
		NBTTagList contents = stack.getTagCompound().getCompoundTag(tag).getTagList("Items", 10);
		return contents.tagCount() > 0;
	}
}
