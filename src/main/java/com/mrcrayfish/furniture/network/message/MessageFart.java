package com.mrcrayfish.furniture.network.message;

import com.mrcrayfish.furniture.FurnitureAchievements;
import com.mrcrayfish.furniture.entity.EntitySittableBlock;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;

import java.util.Random;

public class MessageFart implements IMessage, IMessageHandler<MessageFart, IMessage>
{
	private final Random random = new Random();
	private double x, y, z;

	public MessageFart() {}
	public MessageFart(double x, double y, double z) { this.x = x; this.y = y; this.z = z; }
	@Override public void fromBytes(ByteBuf buf) { this.x = buf.readDouble(); this.y = buf.readDouble(); this.z = buf.readDouble(); }
	@Override public void toBytes(ByteBuf buf) { buf.writeDouble(this.x); buf.writeDouble(this.y); buf.writeDouble(this.z); }

	@Override
	public IMessage onMessage(MessageFart message, MessageContext ctx)
	{
		if (message == null || ctx == null || ctx.getServerHandler() == null)
			return null;
		EntityPlayerMP player = ctx.getServerHandler().playerEntity;
		if (player != null && player.ridingEntity instanceof EntitySittableBlock)
		{
			player.worldObj.playSoundEffect(player.posX, player.posY, player.posZ, "cfm:fart" + (this.random.nextInt(3) + 1), 0.75F, 1.0F);
			player.triggerAchievement(FurnitureAchievements.whatDidYouEat);
		}
		return null;
	}
}
