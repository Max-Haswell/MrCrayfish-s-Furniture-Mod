package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.api.RecipeData;
import com.mrcrayfish.furniture.api.Recipes;
import com.mrcrayfish.furniture.gui.containers.ContainerComputer;
import com.mrcrayfish.furniture.network.PacketHandler;
import com.mrcrayfish.furniture.network.message.MessageMineBayBuy;
import com.mrcrayfish.furniture.network.message.MessageMineBayClosed;
import com.mrcrayfish.furniture.tileentity.TileEntityComputer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.List;

public class GuiComputer extends GuiContainer {
   private static final ResourceLocation gui = new ResourceLocation("cfm:textures/gui/computer.png");
   private GuiButton left;
   private GuiButton right;
   private GuiButton button_buy;
   private int itemNum;
   private ItemStack buySlot;
   private TileEntityComputer tileEntityComputer;
   private EntityPlayer player;
   private RecipeData[] itemdata;
   private int[] recipeIndices;

   public GuiComputer(InventoryPlayer inventoryplayer, TileEntityComputer tileEntityComputer) {
      super(new ContainerComputer(inventoryplayer, tileEntityComputer));
      this.tileEntityComputer = tileEntityComputer;
   }

   public void initGui() {
      super.initGui();
      Keyboard.enableRepeatEvents(false);
      super.buttonList.clear();
      int posX = super.width / 2 - 48;
      int posY = super.height / 2 - 48;
      this.left = new GuiButton(0, posX, posY - 21, 15, 20, "<");
      this.right = new GuiButton(1, posX + 82, posY - 21, 15, 20, ">");
      this.button_buy = new GuiButton(2, posX, posY + 3, 29, 20, "Buy");
      super.buttonList.add(this.left);
      super.buttonList.add(this.right);
      super.buttonList.add(this.button_buy);
      this.itemdata = this.getAvailableListings();
      int savedIndex = this.tileEntityComputer.getBrowsingInfo();
      this.itemNum = 0;
      for (int i = 0; i < this.recipeIndices.length; i++) {
         if (this.recipeIndices[i] == savedIndex) {
            this.itemNum = i;
            break;
         }
      }
      this.updateBrowseButtons();
   }

   private RecipeData[] getAvailableListings() {
      RecipeData[] recipes = Recipes.getMineBayItems();
      if(recipes == null || recipes.length == 0) {
         this.recipeIndices = new int[0];
         return new RecipeData[0];
      }

      List<RecipeData> available = new ArrayList<RecipeData>();
      List<Integer> indices = new ArrayList<Integer>();
      for(int i = 0; i < recipes.length; i++) {
         RecipeData recipe = recipes[i];
         if(recipe != null && recipe.getInput() != null && recipe.getInput().stackSize > 0 && recipe.getCurrency() != null && recipe.getCurrency().stackSize > 0 && recipe.getPrice() > 0) {
            available.add(recipe);
            indices.add(i);
         }
      }
      this.recipeIndices = new int[indices.size()];
      for (int i = 0; i < indices.size(); i++) this.recipeIndices[i] = indices.get(i);
      return available.toArray(new RecipeData[available.size()]);
   }

   private boolean hasListings() {
      return this.itemdata != null && this.itemdata.length > 0 && this.itemNum >= 0 && this.itemNum < this.itemdata.length;
   }

   private void updateBrowseButtons() {
      boolean hasListings = this.hasListings();
      this.left.enabled = hasListings && this.itemNum > 0;
      this.right.enabled = hasListings && this.itemNum < this.itemdata.length - 1;
      this.button_buy.enabled = hasListings;
   }

   protected void actionPerformed(GuiButton guibutton) {
      if(!this.hasListings() || !guibutton.enabled) {
         return;
      }

      if(guibutton.enabled) {
         if(guibutton.id == 0) {
            --this.itemNum;
            if(this.itemNum < 0) {
               this.itemNum = 0;
            }

            this.tileEntityComputer.setBrowsingInfo(this.recipeIndices[this.itemNum]);
         }

         if(guibutton.id == 1) {
            ++this.itemNum;
            if(this.itemNum > this.itemdata.length - 1) {
               this.itemNum = this.itemdata.length - 1;
            }

            this.tileEntityComputer.setBrowsingInfo(this.recipeIndices[this.itemNum]);
         }

         if(guibutton.id == 2) {
            this.buySlot = this.tileEntityComputer.getStackInSlot(0);
            if(this.buySlot != null) {
               ItemStack money = this.itemdata[this.itemNum].getCurrency();
               if(this.buySlot.isItemEqual(money) && ItemStack.areItemStackTagsEqual(this.buySlot, money)) {
                  int price = this.itemdata[this.itemNum].getPrice();
                  if(this.buySlot.stackSize == price) {
                     PacketHandler.INSTANCE.sendToServer(new MessageMineBayBuy(this.recipeIndices[this.itemNum], this.tileEntityComputer.xCoord, this.tileEntityComputer.yCoord, this.tileEntityComputer.zCoord, true));
                  } else if(this.buySlot.stackSize > price && this.buySlot.stackSize > 1) {
                     PacketHandler.INSTANCE.sendToServer(new MessageMineBayBuy(this.recipeIndices[this.itemNum], this.tileEntityComputer.xCoord, this.tileEntityComputer.yCoord, this.tileEntityComputer.zCoord, false));
                  }

                  if(this.buySlot.stackSize == 0 && price == 1) {
                     PacketHandler.INSTANCE.sendToServer(new MessageMineBayBuy(this.recipeIndices[this.itemNum], this.tileEntityComputer.xCoord, this.tileEntityComputer.yCoord, this.tileEntityComputer.zCoord, true));
                  }
               }
            }
         }

      }
      this.updateBrowseButtons();
   }

   public void onGuiClosed() {
      PacketHandler.INSTANCE.sendToServer(new MessageMineBayClosed(this.tileEntityComputer.xCoord, this.tileEntityComputer.yCoord, this.tileEntityComputer.zCoord));
      super.onGuiClosed();
   }

   protected void drawGuiContainerForegroundLayer(int par1, int par2) {
      super.fontRendererObj.drawString("Inventory", 8, super.ySize - 96 + 13, 4210752);
      if(!this.hasListings()) {
         super.fontRendererObj.drawString("No listings available", 54, 42, 4210752);
         return;
      }
      GL11.glPushMatrix();
      RenderHelper.enableGUIStandardItemLighting();
      GL11.glDisable(2896);
      GL11.glEnable('耺');
      GL11.glEnable(2903);
      GL11.glEnable(2896);
      GL11.glEnable(3042);
      GuiScreen.itemRender.zLevel = 100.0F;
      if(this.itemNum - 1 >= 0) {
         ItemStack pre = this.itemdata[this.itemNum - 1].getInput();
         GuiScreen.itemRender.renderItemAndEffectIntoGUI(super.fontRendererObj, super.mc.getTextureManager(), pre, 57, 16);
         GuiScreen.itemRender.renderItemOverlayIntoGUI(super.fontRendererObj, super.mc.getTextureManager(), pre, 57, 16);
      }

      ItemStack stock = this.itemdata[this.itemNum].getInput();
      GuiScreen.itemRender.renderItemAndEffectIntoGUI(super.fontRendererObj, super.mc.getTextureManager(), stock, 80, 16);
      GuiScreen.itemRender.renderItemOverlayIntoGUI(super.fontRendererObj, super.mc.getTextureManager(), stock, 80, 16);
      if(this.itemNum + 1 < this.itemdata.length) {
         ItemStack post = this.itemdata[this.itemNum + 1].getInput();
         GuiScreen.itemRender.renderItemAndEffectIntoGUI(super.fontRendererObj, super.mc.getTextureManager(), post, 103, 16);
         GuiScreen.itemRender.renderItemOverlayIntoGUI(super.fontRendererObj, super.mc.getTextureManager(), post, 103, 16);
      }

      ItemStack currency = this.itemdata[this.itemNum].getCurrency();
      GuiScreen.itemRender.renderItemAndEffectIntoGUI(super.fontRendererObj, super.mc.getTextureManager(), currency, 73, 40);
      GuiScreen.itemRender.renderItemOverlayIntoGUI(super.fontRendererObj, super.mc.getTextureManager(), currency, 73, 40);
      GuiScreen.itemRender.zLevel = 0.0F;
      GL11.glDisable(2896);
      int price = this.itemdata[this.itemNum].getPrice();
      super.fontRendererObj.drawString("x" + Integer.toString(price), 90, 44, 0);
      GL11.glPopMatrix();
      GL11.glEnable(2896);
      GL11.glEnable(2929);
      RenderHelper.enableStandardItemLighting();
   }

   public void drawScreen(int par1, int par2, float par3) {
      super.drawScreen(par1, par2, par3);
      if(!this.hasListings()) {
         return;
      }
      ItemStack stock = this.itemdata[this.itemNum].getInput();
      if(this.func_146978_c(80, 16, 16, 16, par1, par2)) {
         this.renderToolTip(stock, par1, par2);
      }

   }

   protected void drawGuiContainerBackgroundLayer(float f, int i, int j) {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      super.mc.getTextureManager().bindTexture(gui);
      int l = (super.width - super.xSize) / 2;
      int i1 = (super.height - super.ySize) / 2;
      this.drawTexturedModalRect(l, i1 - 10, 0, 0, super.xSize, super.ySize + 21);
   }
}
