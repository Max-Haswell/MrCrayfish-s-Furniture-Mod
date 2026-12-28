package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.gui.containers.ContainerFreezer;
import com.mrcrayfish.furniture.tileentity.TileEntityFreezer;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.opengl.GL11;

public class GuiFreezer extends GuiContainer {
   private TileEntityFreezer FreezerInventory;
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/freezer.png");

   public GuiFreezer(InventoryPlayer inventoryplayer, TileEntityFreezer tileentityfreezer) {
      super(new ContainerFreezer(inventoryplayer, tileentityfreezer));
      this.FreezerInventory = tileentityfreezer;
   }

   protected void drawGuiContainerForegroundLayer(int par1, int par2) {
      super.fontRendererObj.drawString(StatCollector.translateToLocal("gui.cfm.freezer.title"), 8, 6, 4210752);
      super.fontRendererObj.drawString(StatCollector.translateToLocal("container.inventory"), 8, super.ySize - 96 + 2, 4210752);
   }

   protected void drawGuiContainerBackgroundLayer(float f, int i, int j) {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      super.mc.getTextureManager().bindTexture(gui);
      int l = (super.width - super.xSize) / 2;
      int i1 = (super.height - super.ySize) / 2;
      this.drawTexturedModalRect(l, i1, 0, 0, super.xSize, super.ySize);
      if(this.FreezerInventory.isFreezing()) {
         int var7 = this.FreezerInventory.getFreezeTimeRemainingScaled(12);
         this.drawTexturedModalRect(l + 15, i1 + 40 - var7, 176, 12 - var7, 14, var7 + 2);
      }

      int var7 = this.FreezerInventory.getCoolProgressScaled(24);
      this.drawTexturedModalRect(l + 86, i1 + 27, 176, 14, var7 + 1, 16);
   }
}
