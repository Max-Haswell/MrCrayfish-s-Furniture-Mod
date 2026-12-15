package com.mrcrayfish.furniture.network.message;

import com.mrcrayfish.furniture.network.PacketHandler;
import com.mrcrayfish.furniture.tileentity.TileEntityTV;
import cpw.mods.fml.common.network.NetworkRegistry.TargetPoint;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;

public class MessageTVServer implements IMessage, IMessageHandler<MessageTVServer, IMessage>
{
	private int channel, x, y, z;
	public MessageTVServer() {}
	public MessageTVServer(int channel, int x, int y, int z) { this.channel = channel; this.x = x; this.y = y; this.z = z; }
	@Override public void fromBytes(ByteBuf buf) { this.channel = buf.readInt(); this.x = buf.readInt(); this.y = buf.readInt(); this.z = buf.readInt(); }
	@Override public void toBytes(ByteBuf buf) { buf.writeInt(this.channel); buf.writeInt(this.x); buf.writeInt(this.y); buf.writeInt(this.z); }
	@Override public IMessage onMessage(MessageTVServer message, MessageContext ctx)
	{
		if (message == null || ctx == null || ctx.getServerHandler() == null || message.channel < 0 || message.channel > 3) return null;
		EntityPlayerMP player = ctx.getServerHandler().playerEntity;
		TileEntity tile = PacketValidation.getNearbyTile(player, message.x, message.y, message.z);
		if (!(tile instanceof TileEntityTV)) return null;
		((TileEntityTV) tile).setChannel(message.channel);
		player.worldObj.markBlockForUpdate(message.x, message.y, message.z);
		PacketHandler.INSTANCE.sendToAllAround(new MessageTVClient(message.channel, message.x, message.y, message.z), new TargetPoint(player.dimension, message.x + 0.5D, message.y + 0.5D, message.z + 0.5D, 50.0D));
		return null;
	}
}
