package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.gui.containers.ContainerMailBox;
import com.mrcrayfish.furniture.tileentity.TileEntityMailBox;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.opengl.GL11;

public class GuiMailBox extends GuiContainer {
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/mailbox.png");

   public GuiMailBox(InventoryPlayer inventoryplayer, TileEntityMailBox tileEntityMailBox) {
      super(new ContainerMailBox(inventoryplayer, tileEntityMailBox));
   }

   protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
      String mailbox = StatCollector.translateToLocal("tile.mailbox.name");
      String inventory = StatCollector.translateToLocal("container.inventory");
      super.fontRendererObj.drawString(mailbox, super.xSize / 2 - super.fontRendererObj.getStringWidth(mailbox) / 2, 5, 9999999);
      super.fontRendererObj.drawString(inventory, 8, super.ySize - 96 + 2, 4210752);
   }

   protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      super.mc.getTextureManager().bindTexture(gui);
      int left = (super.width - super.xSize) / 2;
      int top = (super.height - super.ySize) / 2;
      this.drawTexturedModalRect(left, top, 0, 0, super.xSize, super.ySize);
   }
}
