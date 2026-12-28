package com.mrcrayfish.furniture.network.message;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.mrcrayfish.furniture.tileentity.MailboxSavedData;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;

public class MessageMailboxRecipients implements IMessage, IMessageHandler<MessageMailboxRecipients, IMessage>
{
	private List<MailboxSavedData.Recipient> recipients = new ArrayList<MailboxSavedData.Recipient>();
	private static List<MailboxSavedData.Recipient> latestRecipients = new ArrayList<MailboxSavedData.Recipient>();
	private static long version;

	public MessageMailboxRecipients() {}

	public MessageMailboxRecipients(List<MailboxSavedData.Recipient> recipients)
	{
		if (recipients != null)
			this.recipients.addAll(recipients.subList(0, Math.min(recipients.size(), 256)));
	}

	@Override
	public void fromBytes(ByteBuf buf)
	{
		this.recipients.clear();
		int count = buf.readInt();
		if (count < 0 || count > 256)
			throw new IllegalArgumentException("Invalid mailbox recipient count: " + count);
		for (int i = 0; i < count; i++)
		{
			try
			{
				UUID id = UUID.fromString(ByteBufUtils.readUTF8String(buf));
				String name = ByteBufUtils.readUTF8String(buf);
				this.recipients.add(new MailboxSavedData.Recipient(id, name));
			}
			catch (IllegalArgumentException invalidEntry)
			{
				throw new IllegalArgumentException("Invalid mailbox recipient", invalidEntry);
			}
		}
	}

	@Override
	public void toBytes(ByteBuf buf)
	{
		buf.writeInt(this.recipients.size());
		for (MailboxSavedData.Recipient recipient : this.recipients)
		{
			ByteBufUtils.writeUTF8String(buf, recipient.id.toString());
			ByteBufUtils.writeUTF8String(buf, recipient.name);
		}
	}

	public static synchronized void clearLatest()
	{
		latestRecipients = new ArrayList<MailboxSavedData.Recipient>();
		version++;
	}

	public static synchronized List<MailboxSavedData.Recipient> getLatestRecipients()
	{
		return new ArrayList<MailboxSavedData.Recipient>(latestRecipients);
	}

	public static synchronized long getVersion()
	{
		return version;
	}

	@Override
	public IMessage onMessage(MessageMailboxRecipients message, MessageContext ctx)
	{
		if (ctx != null && ctx.side.isClient())
		{
			synchronized (MessageMailboxRecipients.class)
			{
				latestRecipients = new ArrayList<MailboxSavedData.Recipient>(message.recipients);
				version++;
			}
		}
		return null;
	}
}
