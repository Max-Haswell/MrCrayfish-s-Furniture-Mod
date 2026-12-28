package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.gui.containers.ContainerMicrowave;
import com.mrcrayfish.furniture.network.PacketHandler;
import com.mrcrayfish.furniture.network.message.MessageMicrowave;
import com.mrcrayfish.furniture.tileentity.TileEntityMicrowave;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class GuiMicrowave extends GuiContainer {
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/microwave.png");
   private TileEntityMicrowave tileEntityMicrowave;
   private GuiButton button_start;

   public GuiMicrowave(InventoryPlayer inventoryPlayer, TileEntityMicrowave tileEntityMicrowave) {
      super(new ContainerMicrowave(inventoryPlayer, tileEntityMicrowave));
      this.tileEntityMicrowave = tileEntityMicrowave;
      super.xSize = 176;
      super.ySize = 174;
   }

   public void initGui() {
      super.initGui();
      Keyboard.enableRepeatEvents(false);
      super.buttonList.clear();
      int posX = super.width / 2;
      int posY = super.height / 2;
      this.button_start = new GuiButton(0, posX + 30, posY - 48, 32, 20, StatCollector.translateToLocal("gui.cfm.machine.start"));
      super.buttonList.add(this.button_start);
   }

   protected void actionPerformed(GuiButton guibutton) {
      if(guibutton.enabled) {
         if(guibutton.id == 0) {
            if(!this.tileEntityMicrowave.isCooking()) {
               PacketHandler.INSTANCE.sendToServer(new MessageMicrowave(0, this.tileEntityMicrowave.xCoord, this.tileEntityMicrowave.yCoord, this.tileEntityMicrowave.zCoord));
            } else {
               PacketHandler.INSTANCE.sendToServer(new MessageMicrowave(1, this.tileEntityMicrowave.xCoord, this.tileEntityMicrowave.yCoord, this.tileEntityMicrowave.zCoord));
            }
         }

      }
   }

   protected void drawGuiContainerForegroundLayer(int par1, int par2) {
      super.fontRendererObj.drawString(StatCollector.translateToLocal("container.inventory"), 8, 80, 4210752);
   }

   protected void drawGuiContainerBackgroundLayer(float f, int i, int j) {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      super.mc.getTextureManager().bindTexture(gui);
      int l = (super.width - super.xSize) / 2;
      int i1 = (super.height - super.ySize) / 2;
      this.drawTexturedModalRect(l, i1, 0, 0, super.xSize, super.ySize);
      int percent = this.tileEntityMicrowave.progress * 27 / 40;
      this.drawTexturedModalRect(l + 120, i1 + 26, 176, 0, percent, 5);
      if(this.tileEntityMicrowave.isCooking()) {
         this.button_start.displayString = StatCollector.translateToLocal("gui.cfm.machine.stop");
      } else {
         this.button_start.displayString = StatCollector.translateToLocal("gui.cfm.machine.start");
      }

   }
}
