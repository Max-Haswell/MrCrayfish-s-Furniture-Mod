package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.gui.containers.ContainerOven;
import com.mrcrayfish.furniture.tileentity.TileEntityOven;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.opengl.GL11;

public class GuiOven extends GuiContainer {
   private TileEntityOven OvenInventory;
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/oven.png");

   public GuiOven(InventoryPlayer inventoryplayer, TileEntityOven tileEntityFreezer) {
      super(new ContainerOven(inventoryplayer, tileEntityFreezer));
      this.OvenInventory = tileEntityFreezer;
   }

   protected void drawGuiContainerForegroundLayer(int par1, int par2) {
      super.fontRendererObj.drawString(StatCollector.translateToLocal("gui.cfm.oven.title"), 75, 6, 4210752);
      super.fontRendererObj.drawString(StatCollector.translateToLocal("container.inventory"), 8, super.ySize - 96 + 2, 4210752);
   }

   protected void drawGuiContainerBackgroundLayer(float f, int i, int j) {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      super.mc.getTextureManager().bindTexture(gui);
      int l = (super.width - super.xSize) / 2;
      int i1 = (super.height - super.ySize) / 2;
      this.drawTexturedModalRect(l, i1, 0, 0, super.xSize, super.ySize);
      int var7 = this.OvenInventory.getCookProgressScaled(24);
      this.drawTexturedModalRect(l + 75, i1 + 20, 176, 14, var7 + 1, 16);
      this.drawTexturedModalRect(l + 66, i1 + 40, 176, 0, 14, 14);
      this.drawTexturedModalRect(l + 81, i1 + 40, 176, 0, 14, 14);
      this.drawTexturedModalRect(l + 96, i1 + 40, 176, 0, 14, 14);
   }
}
