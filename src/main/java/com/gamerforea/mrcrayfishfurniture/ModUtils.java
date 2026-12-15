package com.gamerforea.mrcrayfishfurniture;

import com.mojang.authlib.GameProfile;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.util.IThreadListener;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.UUID;

public final class ModUtils
{
	public static final Logger LOGGER = LogManager.getLogger("MrCrayfishFurniture");
	public static final GameProfile profile = new GameProfile(UUID.fromString("abcda36e-a03d-4318-8d49-aa8971abab03"), "[MrCrayfishFurniture]");
	private static FakePlayer player = null;

	public static void runOnServerThread(MessageContext context, Runnable task)
	{
		IThreadListener thread = FMLCommonHandler.instance().getWorldThread(context.netHandler);
		if (thread.isCallingFromMinecraftThread())
			task.run();
		else
			thread.addScheduledTask(task);
	}

	public static FakePlayer getModFake(World world)
	{
		if (!(world instanceof WorldServer))
			return null;

		if (player == null || player.worldObj != world)
			player = FakePlayerFactory.get((WorldServer) world, profile);

		return player;
	}
}
