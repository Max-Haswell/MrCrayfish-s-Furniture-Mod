package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.gui.containers.ContainerPresent;
import com.mrcrayfish.furniture.gui.inventory.InventoryPresent;
import com.mrcrayfish.furniture.items.ItemPresent;
import com.mrcrayfish.furniture.network.PacketHandler;
import com.mrcrayfish.furniture.network.message.MessagePresentContents;
import com.mrcrayfish.furniture.util.NBTHelper;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class GuiPresent extends GuiContainer {
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/redpresent.png");
   private static final ResourceLocation gui2 = new ResourceLocation("cfm:textures/gui/greenpresent.png");
   private GuiButton button_wrap;
   private EntityPlayer player;
   private InventoryPresent inventory;
   private ItemStack present;

   public GuiPresent(InventoryPlayer inventoryplayer, IInventory inventoryMail, EntityPlayer player, ItemStack present) {
      super(new ContainerPresent(inventoryplayer, inventoryMail));
      this.player = player;
      this.inventory = (InventoryPresent)inventoryMail;
      this.present = present;
   }

   protected void drawGuiContainerForegroundLayer(int par1, int par2) {
      if(this.player.inventory.getCurrentItem() == null | (this.player.inventory.getCurrentItem() != null && !(this.player.inventory.getCurrentItem().getItem() instanceof ItemPresent))) {
         super.mc.thePlayer.closeScreen();
      }

      super.fontRendererObj.drawString(net.minecraft.util.StatCollector.translateToLocal("container.inventory"), 8, super.ySize - 96 + 2, 4210752);
   }

   protected void drawGuiContainerBackgroundLayer(float f, int i, int j) {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      if(this.present.getItem() == MrCrayfishFurnitureMod.itemPresentRed) {
         super.mc.getTextureManager().bindTexture(gui);
      } else {
         super.mc.getTextureManager().bindTexture(gui2);
      }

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
      this.button_wrap = new GuiButton(0, posX, posY, 64, 20, net.minecraft.util.StatCollector.translateToLocal("gui.cfm.present.wrap"));
      this.button_wrap.enabled = true;
      super.buttonList.add(this.button_wrap);
   }

   public void onGuiClosed() {
      super.onGuiClosed();
      this.inventory.saveInventory();
   }

   protected void actionPerformed(GuiButton guibutton) {
      if(guibutton.enabled) {
         if(guibutton.id == 0 && this.player.getCurrentEquippedItem() != null) {
            NBTTagList var2 = NBTHelper.getCompoundTag(this.present, "Present").getTagList("Items", 10);
            if(var2.tagCount() > 0) {
               this.present.setTagInfo("Author", new NBTTagString(this.player.getCommandSenderName()));
               super.mc.displayGuiScreen((GuiScreen)null);
               PacketHandler.INSTANCE.sendToServer(new MessagePresentContents(this.present));
            } else {
               this.player.addChatMessage(new net.minecraft.util.ChatComponentTranslation("message.cfm.present.empty"));
            }
         }

      }
   }

   protected void mouseClicked(int i, int j, int k) {
      super.mouseClicked(i, j, k);
   }
}
