package com.mrcrayfish.furniture.handler;

import com.mrcrayfish.furniture.FurnitureAchievements;
import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.tileentity.MailboxSavedData;
import com.mrcrayfish.furniture.tileentity.TileEntityMailBox;
import net.minecraft.tileentity.TileEntity;
import com.mrcrayfish.furniture.handler.ConfigurationHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;

public class PlayerEvents {
   @SubscribeEvent
   public void onPlayerLogin(PlayerLoggedInEvent e) {
      EntityPlayer player = e.player;
      if (!player.worldObj.isRemote)
      {
         MailboxSavedData directory = MailboxSavedData.get(player.worldObj);
         for (Object object : player.worldObj.loadedTileEntityList)
         {
            if (object instanceof TileEntityMailBox)
            {
               TileEntityMailBox mailbox = (TileEntityMailBox) object;
               if (mailbox.ownerUUID != null)
                  directory.register(mailbox.ownerUUID, mailbox.ownerName);
            }
         }
      }
      player.triggerAchievement(FurnitureAchievements.installMod);
      if(ConfigurationHandler.canDisplay && !player.worldObj.isRemote && !MrCrayfishFurnitureMod.hasDisplayedOnce) {
         player.addChatMessage(new ChatComponentText(EnumChatFormatting.AQUA + StatCollector.translateToLocal("message.cfm.welcome.download")));
         player.addChatMessage(new ChatComponentText(StatCollector.translateToLocal("message.cfm.welcome.wiki")));
         MrCrayfishFurnitureMod.hasDisplayedOnce = true;
      }

   }
}
