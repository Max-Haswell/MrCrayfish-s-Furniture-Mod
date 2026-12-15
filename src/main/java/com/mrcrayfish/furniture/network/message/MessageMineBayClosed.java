package com.mrcrayfish.furniture.network.message;

import com.mrcrayfish.furniture.gui.containers.ContainerComputer;
import com.mrcrayfish.furniture.tileentity.TileEntityComputer;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;

public class MessageMineBayClosed implements IMessage, IMessageHandler<MessageMineBayClosed, IMessage>
{
	private int x, y, z;
	public MessageMineBayClosed() {}
	public MessageMineBayClosed(int x, int y, int z) { this.x = x; this.y = y; this.z = z; }
	@Override public void fromBytes(ByteBuf buf) { this.x = buf.readInt(); this.y = buf.readInt(); this.z = buf.readInt(); }
	@Override public void toBytes(ByteBuf buf) { buf.writeInt(this.x); buf.writeInt(this.y); buf.writeInt(this.z); }
	@Override public IMessage onMessage(MessageMineBayClosed message, MessageContext ctx)
	{
		if (message == null || ctx == null || ctx.getServerHandler() == null || !(ctx.getServerHandler().playerEntity.openContainer instanceof ContainerComputer)) return null;
		EntityPlayerMP player = ctx.getServerHandler().playerEntity;
		ContainerComputer container = (ContainerComputer) player.openContainer;
		TileEntity tile = PacketValidation.getNearbyTile(player, message.x, message.y, message.z);
		if (tile instanceof TileEntityComputer && container.computerInventory == tile)
		{
			TileEntityComputer computer = (TileEntityComputer) tile;
			ItemStack payment = computer.getStackInSlot(0);
			if (payment != null)
			{
				ItemStack dropped = payment.copy();
				net.minecraft.entity.item.EntityItem entity = new net.minecraft.entity.item.EntityItem(player.worldObj, player.posX, player.posY + 1.0D, player.posZ, dropped);
				if (player.worldObj.spawnEntityInWorld(entity))
					computer.clearInventory();
			}
			computer.setTrading(false);
			player.worldObj.markBlockForUpdate(message.x, message.y, message.z);
		}
		return null;
	}
}
