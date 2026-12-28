package com.mrcrayfish.furniture.network.message;

import com.mrcrayfish.furniture.gui.containers.ContainerMailBox;
import com.mrcrayfish.furniture.network.PacketHandler;
import com.mrcrayfish.furniture.tileentity.MailboxSavedData;
import com.mrcrayfish.furniture.tileentity.TileEntityMailBox;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class MessageMailboxRequest implements IMessage, IMessageHandler<MessageMailboxRequest, IMessage>
{
	public void fromBytes(ByteBuf buf) {}
	public void toBytes(ByteBuf buf) {}

	@Override
	public IMessage onMessage(MessageMailboxRequest message, MessageContext ctx)
	{
		if (ctx == null || ctx.getServerHandler() == null)
			return null;
		EntityPlayerMP player = ctx.getServerHandler().playerEntity;
		if (player == null || !(player.openContainer instanceof ContainerMailBox))
			return null;
		ContainerMailBox container = (ContainerMailBox) player.openContainer;
		if (!(container.func_85151_d() instanceof TileEntityMailBox))
			return null;
		TileEntity mailboxTile = (TileEntity) container.func_85151_d();
		if (!((TileEntityMailBox) mailboxTile).isUseableByPlayer(player))
			return null;

		World directoryWorld = player.worldObj;
		MailboxSavedData directory = MailboxSavedData.get(directoryWorld);
		PacketHandler.INSTANCE.sendTo(new MessageMailboxRecipients(directory.getRecipients(player.getUniqueID())), player);
		return null;
	}
}
