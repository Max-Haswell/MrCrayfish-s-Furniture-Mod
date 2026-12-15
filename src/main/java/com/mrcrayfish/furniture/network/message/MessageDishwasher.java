package com.mrcrayfish.furniture.network.message;

import com.mrcrayfish.furniture.gui.containers.ContainerDishwasher;
import com.mrcrayfish.furniture.tileentity.TileEntityDishwasher;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;

public class MessageDishwasher implements IMessage, IMessageHandler<MessageDishwasher, IMessage>
{
	private int type, x, y, z;
	public MessageDishwasher() {}
	public MessageDishwasher(int type, int x, int y, int z) { this.type = type; this.x = x; this.y = y; this.z = z; }
	@Override public void fromBytes(ByteBuf buf) { this.type = buf.readInt(); this.x = buf.readInt(); this.y = buf.readInt(); this.z = buf.readInt(); }
	@Override public void toBytes(ByteBuf buf) { buf.writeInt(this.type); buf.writeInt(this.x); buf.writeInt(this.y); buf.writeInt(this.z); }
	@Override public IMessage onMessage(MessageDishwasher message, MessageContext ctx)
	{
		if (message == null || ctx == null || ctx.getServerHandler() == null || (message.type != 0 && message.type != 1)) return null;
		EntityPlayerMP player = ctx.getServerHandler().playerEntity;
		if (player == null || !(player.openContainer instanceof ContainerDishwasher)) return null;
		TileEntity tile = PacketValidation.getNearbyTile(player, message.x, message.y, message.z);
		if (tile instanceof TileEntityDishwasher && ((ContainerDishwasher) player.openContainer).getDishwasherInventory() == tile)
		{
			if (message.type == 0) ((TileEntityDishwasher) tile).startWashing();
			else ((TileEntityDishwasher) tile).stopWashing();
			player.worldObj.markBlockForUpdate(message.x, message.y, message.z);
		}
		return null;
	}
}
