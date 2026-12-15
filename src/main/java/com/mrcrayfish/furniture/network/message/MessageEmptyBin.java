package com.mrcrayfish.furniture.network.message;

import com.mrcrayfish.furniture.gui.containers.ContainerBin;
import com.mrcrayfish.furniture.tileentity.TileEntityBin;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;

public class MessageEmptyBin implements IMessage, IMessageHandler<MessageEmptyBin, IMessage>
{
	private int x, y, z;

	public MessageEmptyBin() {}
	public MessageEmptyBin(int x, int y, int z) { this.x = x; this.y = y; this.z = z; }

	@Override public void fromBytes(ByteBuf buf) { this.x = buf.readInt(); this.y = buf.readInt(); this.z = buf.readInt(); }
	@Override public void toBytes(ByteBuf buf) { buf.writeInt(this.x); buf.writeInt(this.y); buf.writeInt(this.z); }

	@Override
	public IMessage onMessage(MessageEmptyBin message, MessageContext ctx)
	{
		if (message == null || ctx == null || ctx.getServerHandler() == null)
			return null;
		EntityPlayerMP player = ctx.getServerHandler().playerEntity;
		if (player == null || !(player.openContainer instanceof ContainerBin))
			return null;
		TileEntity tile = PacketValidation.getNearbyTile(player, message.x, message.y, message.z);
		if (tile instanceof TileEntityBin && ((ContainerBin) player.openContainer).getBinInventory() == tile)
		{
			((TileEntityBin) tile).empty();
			player.worldObj.markBlockForUpdate(message.x, message.y, message.z);
		}
		return null;
	}
}
