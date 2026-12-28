package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.gui.containers.ContainerWashingMachine;
import com.mrcrayfish.furniture.network.PacketHandler;
import com.mrcrayfish.furniture.network.message.MessageWashingMachine;
import com.mrcrayfish.furniture.tileentity.TileEntityWashingMachine;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class GuiWashingMachine extends GuiContainer {
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/washingmachine.png");
   private TileEntityWashingMachine tileEntityWashingMachine;
   private GuiButton button_start;

   public GuiWashingMachine(InventoryPlayer inventoryPlayer, TileEntityWashingMachine tileEntityWashingMachine) {
      super(new ContainerWashingMachine(inventoryPlayer, tileEntityWashingMachine));
      this.tileEntityWashingMachine = tileEntityWashingMachine;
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
            if(!this.tileEntityWashingMachine.isWashing()) {
               PacketHandler.INSTANCE.sendToServer(new MessageWashingMachine(0, this.tileEntityWashingMachine.xCoord, this.tileEntityWashingMachine.yCoord, this.tileEntityWashingMachine.zCoord));
            } else {
               PacketHandler.INSTANCE.sendToServer(new MessageWashingMachine(1, this.tileEntityWashingMachine.xCoord, this.tileEntityWashingMachine.yCoord, this.tileEntityWashingMachine.zCoord));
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
      if(this.tileEntityWashingMachine.isWashing()) {
         int superMode = this.tileEntityWashingMachine.superMode?20:50;
         int percent = this.tileEntityWashingMachine.progress % superMode * 73 / superMode;
         this.drawTexturedModalRect(l + 34, i1 + 104 - percent, 176, 73 - percent, 16, percent);
      }

      int percent = this.tileEntityWashingMachine.timeRemaining * 73 / 5000;
      int superMode = this.tileEntityWashingMachine.superMode?20:0;
      this.drawTexturedModalRect(l + 129, i1 + 103 - percent, 192 + superMode, 0, 10, percent);
      this.drawTexturedModalRect(l + 129, i1 + 30, 202, 0, 10, 73);
      if(this.tileEntityWashingMachine.isWashing()) {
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
