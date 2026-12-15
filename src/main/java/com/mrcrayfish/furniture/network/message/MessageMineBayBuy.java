package com.mrcrayfish.furniture.network.message;

import com.gamerforea.mrcrayfishfurniture.ModUtils;
import com.mrcrayfish.furniture.FurnitureAchievements;
import com.mrcrayfish.furniture.api.RecipeData;
import com.mrcrayfish.furniture.api.Recipes;
import com.mrcrayfish.furniture.gui.containers.ContainerComputer;
import com.mrcrayfish.furniture.tileentity.TileEntityComputer;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class MessageMineBayBuy implements IMessage, IMessageHandler<MessageMineBayBuy, IMessage>
{
	private int itemNum;
	private int x;
	private int y;
	private int z;
	private boolean shouldClear;

	public MessageMineBayBuy()
	{
	}

	public MessageMineBayBuy(int itemNum, int x, int y, int z, boolean shouldClear)
	{
		this.itemNum = itemNum;
		this.x = x;
		this.y = y;
		this.z = z;
		this.shouldClear = shouldClear;
	}

	@Override
	public void fromBytes(ByteBuf buf)
	{
		this.itemNum = buf.readInt();
		this.x = buf.readInt();
		this.y = buf.readInt();
		this.z = buf.readInt();
		this.shouldClear = buf.readBoolean();
	}

	@Override
	public void toBytes(ByteBuf buf)
	{
		buf.writeInt(this.itemNum);
		buf.writeInt(this.x);
		buf.writeInt(this.y);
		buf.writeInt(this.z);
		buf.writeBoolean(this.shouldClear);
	}

	@Override
	public IMessage onMessage(final MessageMineBayBuy message, final MessageContext ctx)
	{
		ModUtils.runOnServerThread(ctx, new Runnable()
		{
			@Override
			public void run()
			{
				MessageMineBayBuy.this.handleMessage(message, ctx);
			}
		});
		return null;
	}

	private IMessage handleMessage(MessageMineBayBuy message, MessageContext ctx)
	{
		EntityPlayerMP player = ctx.getServerHandler().playerEntity;
		if (player == null || !(player.openContainer instanceof ContainerComputer))
			return null;

		Container openContainer = player.openContainer;
		ContainerComputer computerContainer = (ContainerComputer) openContainer;
		if (!(computerContainer.computerInventory instanceof TileEntityComputer))
			return null;

		TileEntityComputer computer = (TileEntityComputer) computerContainer.computerInventory;
		if (computer.xCoord != this.x || computer.yCoord != this.y || computer.zCoord != this.z || player.worldObj.getTileEntity(this.x, this.y, this.z) != computer || !computer.isUseableByPlayer(player))
			return null;

		RecipeData[] recipes = Recipes.getMineBayItems();
		if (recipes == null || this.itemNum < 0 || this.itemNum >= recipes.length)
			return null;

		RecipeData recipe = recipes[this.itemNum];
		if (recipe == null || recipe.getPrice() <= 0)
			return null;

		ItemStack payment = computer.getStackInSlot(0);
		ItemStack currency = recipe.getCurrency();
		ItemStack product = recipe.getInput();
		if (payment == null || currency == null || product == null || payment.stackSize < recipe.getPrice() || currency.stackSize <= 0 || product.stackSize <= 0 || !payment.isItemEqual(currency))
			return null;

		World world = player.worldObj;
		ItemStack productDrop = product.copy();
		EntityItem entity = new EntityItem(world, player.posX, player.posY + 1.0D, player.posZ, productDrop);
		if (world.spawnEntityInWorld(entity))
		{
			computer.takeEmeraldFromSlot(recipe.getPrice());
			player.triggerAchievement(FurnitureAchievements.buyItem);
		}

		return null;
	}
}
