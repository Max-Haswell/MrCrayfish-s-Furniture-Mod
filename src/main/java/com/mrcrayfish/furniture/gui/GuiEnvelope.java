package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.gui.containers.ContainerEnvelope;
import com.mrcrayfish.furniture.gui.inventory.InventoryEnvelope;
import com.mrcrayfish.furniture.network.PacketHandler;
import com.mrcrayfish.furniture.network.message.MessageEnvelope;
import com.mrcrayfish.furniture.util.NBTHelper;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class GuiEnvelope extends GuiContainer {
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/envelope.png");
   private GuiButton buttonOk;
   private EntityPlayer player;
   private InventoryEnvelope inventory;
   private ItemStack mail;

   public GuiEnvelope(InventoryPlayer inventoryplayer, IInventory inventoryMail, EntityPlayer player, ItemStack mail) {
      super(new ContainerEnvelope(inventoryplayer, inventoryMail));
      this.player = player;
      this.inventory = (InventoryEnvelope)inventoryMail;
      this.mail = mail;
   }

   protected void drawGuiContainerForegroundLayer(int par1, int par2) {
      String title = net.minecraft.util.StatCollector.translateToLocal("gui.cfm.envelope.title");
      super.fontRendererObj.drawString(title, super.xSize / 2 - super.fontRendererObj.getStringWidth(title) / 2, 5, 9999999);
      super.fontRendererObj.drawString(net.minecraft.util.StatCollector.translateToLocal("container.inventory"), 8, super.ySize - 96 + 2, 4210752);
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
      int posX = super.width / 2 + 8;
      int posY = super.height / 2 - 50;
      if(this.player.getCurrentEquippedItem() != null) {
         ItemStack mail = this.player.getCurrentEquippedItem();
         if(mail.getItem() == MrCrayfishFurnitureMod.itemEnvelope) {
            this.buttonOk = new GuiButton(0, posX, posY, 64, 20, net.minecraft.util.StatCollector.translateToLocal("gui.cfm.mail.sign"));
            this.buttonOk.enabled = true;
            super.buttonList.add(this.buttonOk);
         }
      }

   }

   public void onGuiClosed() {
      super.onGuiClosed();
      this.inventory.saveInventory();
   }

   protected void actionPerformed(GuiButton guibutton) {
      if(guibutton.enabled) {
         if(guibutton.id == 0 && this.player.getCurrentEquippedItem() != null) {
            NBTTagList list = NBTHelper.getCompoundTag(this.mail, "Envelope").getTagList("Items", 10);
            if(list.tagCount() > 0) {
               PacketHandler.INSTANCE.sendToServer(new MessageEnvelope(this.mail));
               super.mc.displayGuiScreen((GuiScreen)null);
            } else {
               this.player.addChatMessage(new net.minecraft.util.ChatComponentTranslation("message.cfm.mail.empty_envelope"));
            }
         }

      }
   }

   protected void mouseClicked(int i, int j, int k) {
      super.mouseClicked(i, j, k);
   }
}
