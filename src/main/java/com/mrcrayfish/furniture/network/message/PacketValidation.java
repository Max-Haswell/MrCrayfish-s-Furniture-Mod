package com.mrcrayfish.furniture.network.message;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public final class PacketValidation
{
	private PacketValidation()
	{
	}

	public static TileEntity getNearbyTile(EntityPlayerMP player, int x, int y, int z)
	{
		if (player == null || player.worldObj == null || y < 0 || y >= 256)
			return null;

		World world = player.worldObj;
		if (!world.blockExists(x, y, z))
			return null;
		if (player.getDistanceSq(x + 0.5D, y + 0.5D, z + 0.5D) > 64.0D)
			return null;
		return world.getTileEntity(x, y, z);
	}
}
