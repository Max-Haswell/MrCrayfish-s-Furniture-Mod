package com.mrcrayfish.furniture;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.network.FMLNetworkEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;

public final class ClientUpdateEvents
{
	@SubscribeEvent
	public void onConnected(FMLNetworkEvent.ClientConnectedToServerEvent event)
	{
		UpdateChecker.checkClientOnce();
	}

	@SubscribeEvent
	public void onClientTick(TickEvent.ClientTickEvent event)
	{
		if (event.phase != TickEvent.Phase.END || Minecraft.getMinecraft().thePlayer == null) return;
		UpdateInfo update = UpdateChecker.pollClientUpdate();
		if (update != null)
			Minecraft.getMinecraft().thePlayer.addChatMessage(new ChatComponentText(EnumChatFormatting.YELLOW +
				"Доступно обновление MrCrayfish Furniture Mod: " + update.getVersion() + " — " + update.getUrl()));
	}
}
