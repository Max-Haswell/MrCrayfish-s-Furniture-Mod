package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.gui.containers.ContainerFridge;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.opengl.GL11;

public class GuiFridge extends GuiContainer {
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/fridge.png");

   public GuiFridge(IInventory par1IInventory, IInventory par2IInventory) {
      super(new ContainerFridge(par1IInventory, par2IInventory));
      super.xSize = 176;
      super.ySize = 167;
   }

   protected void drawGuiContainerForegroundLayer(int par1, int par2) {
      String fridgeName = StatCollector.translateToLocal("item.itemfridge.name");
      super.fontRendererObj.drawString(fridgeName, super.xSize / 2 - super.fontRendererObj.getStringWidth(fridgeName) / 2, 6, 4210752);
      super.fontRendererObj.drawString(StatCollector.translateToLocal("container.inventory"), 8, super.ySize - 94, 4210752);
   }

   protected void drawGuiContainerBackgroundLayer(float par1, int par2, int par3) {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      super.mc.getTextureManager().bindTexture(gui);
      int l = (super.width - super.xSize) / 2;
      int i1 = (super.height - super.ySize) / 2;
      this.drawTexturedModalRect(l, i1, 0, 0, super.xSize, super.ySize);
   }
}
