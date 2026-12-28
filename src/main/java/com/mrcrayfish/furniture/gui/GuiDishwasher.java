package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.gui.containers.ContainerDishwasher;
import com.mrcrayfish.furniture.network.PacketHandler;
import com.mrcrayfish.furniture.network.message.MessageDishwasher;
import com.mrcrayfish.furniture.tileentity.TileEntityDishwasher;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class GuiDishwasher extends GuiContainer {
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/dishwasher.png");
   private TileEntityDishwasher tileEntityDishwasher;
   private GuiButton button_start;

   public GuiDishwasher(InventoryPlayer inventoryPlayer, TileEntityDishwasher dishwasher) {
      super(new ContainerDishwasher(inventoryPlayer, dishwasher));
      this.tileEntityDishwasher = dishwasher;
      super.xSize = 176;
      super.ySize = 228;
   }

   public void initGui() {
      super.initGui();
      Keyboard.enableRepeatEvents(false);
      super.buttonList.clear();
      int posX = super.width / 2;
      int posY = super.height / 2;
      this.button_start = new GuiButton(0, posX - 35, posY - 109, 32, 20, StatCollector.translateToLocal("gui.cfm.machine.start"));
      super.buttonList.add(this.button_start);
   }

   protected void actionPerformed(GuiButton guibutton) {
      if(guibutton.enabled) {
         if(guibutton.id == 0) {
            if(!this.tileEntityDishwasher.isWashing()) {
               PacketHandler.INSTANCE.sendToServer(new MessageDishwasher(0, this.tileEntityDishwasher.xCoord, this.tileEntityDishwasher.yCoord, this.tileEntityDishwasher.zCoord));
            } else {
               PacketHandler.INSTANCE.sendToServer(new MessageDishwasher(1, this.tileEntityDishwasher.xCoord, this.tileEntityDishwasher.yCoord, this.tileEntityDishwasher.zCoord));
            }
         }

      }
   }

   protected void drawGuiContainerForegroundLayer(int par1, int par2) {
      super.fontRendererObj.drawString(StatCollector.translateToLocal("container.inventory"), 8, 135, 4210752);
   }

   protected void drawGuiContainerBackgroundLayer(float f, int i, int j) {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      super.mc.getTextureManager().bindTexture(gui);
      int l = (super.width - super.xSize) / 2;
      int i1 = (super.height - super.ySize) / 2;
      this.drawTexturedModalRect(l, i1, 0, 0, super.xSize, super.ySize);
      if(this.tileEntityDishwasher.isWashing()) {
         int superMode = this.tileEntityDishwasher.superMode?20:50;
         int percent = this.tileEntityDishwasher.progress % superMode * 55 / superMode;
         this.drawTexturedModalRect(l + 39, i1 + 94 - percent, 176, 55 - percent, 9, percent);
      }

      int percent = this.tileEntityDishwasher.timeRemaining * 55 / 5000;
      int superMode = this.tileEntityDishwasher.superMode?14:0;
      this.drawTexturedModalRect(l + 129, i1 + 94 - percent, 185 + superMode, 0, 7, percent);
      this.drawTexturedModalRect(l + 129, i1 + 39, 192, 0, 7, 55);
      if(this.tileEntityDishwasher.isWashing()) {
         this.button_start.displayString = StatCollector.translateToLocal("gui.cfm.machine.stop");
         this.drawColour(l + 37, i1 + 9, 11, 11, '셃');
      } else {
         this.button_start.displayString = StatCollector.translateToLocal("gui.cfm.machine.start");
         this.drawColour(l + 37, i1 + 9, 11, 11, 16711680);
      }

   }

   public void drawColour(int x, int y, int width, int height, int par4) {
      Tessellator tessellator = Tessellator.instance;
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      tessellator.startDrawingQuads();
      tessellator.setColorOpaque_I(par4);
      tessellator.addVertex((double)x, (double)y, 0.0D);
      tessellator.addVertex((double)x, (double)(y + height), 0.0D);
      tessellator.addVertex((double)(x + width), (double)(y + height), 0.0D);
      tessellator.addVertex((double)(x + width), (double)y, 0.0D);
      tessellator.draw();
      GL11.glEnable(3553);
   }
}
