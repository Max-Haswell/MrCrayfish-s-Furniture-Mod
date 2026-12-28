package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.gui.containers.ContainerBin;
import com.mrcrayfish.furniture.network.PacketHandler;
import com.mrcrayfish.furniture.network.message.MessageEmptyBin;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class GuiBin extends GuiContainer {
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/bin.png");
   private GuiButton button_empty;
   private int tileX;
   private int tileY;
   private int tileZ;

   public GuiBin(IInventory playerInventory, IInventory binInventory, int tileX, int tileY, int tileZ) {
      super(new ContainerBin(playerInventory, binInventory));
      this.tileX = tileX;
      this.tileY = tileY;
      this.tileZ = tileZ;
      super.xSize = 176;
      super.ySize = 197;
   }

   protected void drawGuiContainerForegroundLayer(int par1, int par2) {
      super.fontRendererObj.drawString(StatCollector.translateToLocal("container.inventory"), 8, super.ySize - 96 + 2, 4210752);
   }

   protected void drawGuiContainerBackgroundLayer(float f, int i, int j) {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      super.mc.getTextureManager().bindTexture(gui);
      int l = (super.width - super.xSize) / 2;
      int i1 = (super.height - super.ySize) / 2;
      this.drawTexturedModalRect(l, i1, 0, 0, super.xSize, super.ySize);
   }

   public void initGui() {
      super.initGui();
      Keyboard.enableRepeatEvents(false);
      super.buttonList.clear();
      int posX = super.width / 2;
      int posY = super.height / 2;
      this.button_empty = new GuiButton(0, posX + 40, posY - 50, 40, 20, StatCollector.translateToLocal("gui.cfm.bin.empty"));
      this.button_empty.enabled = true;
      super.buttonList.add(this.button_empty);
   }

   protected void actionPerformed(GuiButton guibutton) {
      if(guibutton.enabled) {
         if(guibutton.id == 0) {
            this.emptyBin();
         }

      }
   }

   protected void mouseClicked(int i, int j, int k) {
      super.mouseClicked(i, j, k);
   }

   protected void emptyBin() {
      PacketHandler.INSTANCE.sendToServer(new MessageEmptyBin(this.tileX, this.tileY, this.tileZ));
   }
}
