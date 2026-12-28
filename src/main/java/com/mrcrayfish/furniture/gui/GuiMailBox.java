package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.gui.containers.ContainerMailBox;
import com.mrcrayfish.furniture.tileentity.TileEntityMailBox;
import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.opengl.GL11;

public class GuiMailBox extends GuiContainer {
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/mailbox.png");
   private final TileEntityMailBox mailbox;
   private GuiButton sendButton;

   public GuiMailBox(InventoryPlayer inventoryplayer, TileEntityMailBox tileEntityMailBox) {
      super(new ContainerMailBox(inventoryplayer, tileEntityMailBox));
      this.mailbox = tileEntityMailBox;
   }

   @Override
   public void initGui() {
      super.initGui();
      this.sendButton = new GuiButton(0, this.guiLeft + (this.xSize - 100) / 2, this.guiTop + 55, 100, 16, StatCollector.translateToLocal("gui.cfm.mailbox.send"));
      this.sendButton.enabled = this.hasFilledParcel();
      this.buttonList.add(this.sendButton);
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      if (this.sendButton != null)
         this.sendButton.enabled = this.hasFilledParcel();
   }

   private boolean hasFilledParcel() {
      for (ItemStack stack : this.mc.thePlayer.inventory.mainInventory)
      {
         if (stack == null || (stack.getItem() != MrCrayfishFurnitureMod.itemEnvelopeSigned && stack.getItem() != MrCrayfishFurnitureMod.itemPackageSigned) || !stack.hasTagCompound())
            continue;
         String key = stack.getItem() == MrCrayfishFurnitureMod.itemEnvelopeSigned ? "Envelope" : "Package";
         if (stack.getTagCompound().hasKey(key, 10) && stack.getTagCompound().getCompoundTag(key).getTagList("Items", 10).tagCount() > 0)
            return true;
      }
      return false;
   }

   @Override
   protected void actionPerformed(GuiButton button) {
      if (button.id == 0 && button.enabled && this.hasFilledParcel())
         this.mc.displayGuiScreen(new GuiMailboxRecipients(this.mailbox.xCoord, this.mailbox.yCoord, this.mailbox.zCoord));
   }

   protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
      String mailboxName = StatCollector.translateToLocal("tile.mailbox.name");
      String inventoryName = StatCollector.translateToLocal("container.inventory");
      super.fontRendererObj.drawString(mailboxName, super.xSize / 2 - super.fontRendererObj.getStringWidth(mailboxName) / 2, 5, 9999999);
      super.fontRendererObj.drawString(inventoryName, 8, super.ySize - 96 + 2, 4210752);
   }

   protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      super.mc.getTextureManager().bindTexture(gui);
      int left = (super.width - super.xSize) / 2;
      int top = (super.height - super.ySize) / 2;
      this.drawTexturedModalRect(left, top, 0, 0, super.xSize, super.ySize);
   }
}
