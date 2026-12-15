package com.mrcrayfish.furniture.network.message;

import com.mrcrayfish.furniture.api.Recipes;
import com.mrcrayfish.furniture.gui.containers.ContainerComputer;
import com.mrcrayfish.furniture.tileentity.TileEntityComputer;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;

public class MessageMineBayBrowse implements IMessage, IMessageHandler<MessageMineBayBrowse, IMessage>
{
	private int itemNum, x, y, z;
	public MessageMineBayBrowse() {}
	public MessageMineBayBrowse(int itemNum, int x, int y, int z) { this.itemNum = itemNum; this.x = x; this.y = y; this.z = z; }
	@Override public void fromBytes(ByteBuf buf) { this.itemNum = buf.readInt(); this.x = buf.readInt(); this.y = buf.readInt(); this.z = buf.readInt(); }
	@Override public void toBytes(ByteBuf buf) { buf.writeInt(this.itemNum); buf.writeInt(this.x); buf.writeInt(this.y); buf.writeInt(this.z); }
	@Override public IMessage onMessage(MessageMineBayBrowse message, MessageContext ctx)
	{
		if (message == null || ctx == null || ctx.getServerHandler() == null) return null;
		EntityPlayerMP player = ctx.getServerHandler().playerEntity;
		if (player == null || !(player.openContainer instanceof ContainerComputer)) return null;
		ContainerComputer container = (ContainerComputer) player.openContainer;
		TileEntity tile = PacketValidation.getNearbyTile(player, message.x, message.y, message.z);
		com.mrcrayfish.furniture.api.RecipeData[] recipes = Recipes.getMineBayItems();
		if (tile instanceof TileEntityComputer && container.computerInventory == tile && recipes != null && message.itemNum >= 0 && message.itemNum < recipes.length)
		{
			((TileEntityComputer) tile).setBrowsingInfo(message.itemNum);
			player.worldObj.markBlockForUpdate(message.x, message.y, message.z);
		}
		return null;
	}
}
