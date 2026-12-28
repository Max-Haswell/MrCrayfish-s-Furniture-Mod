package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.api.RecipeData;
import com.mrcrayfish.furniture.api.Recipes;
import com.mrcrayfish.furniture.gui.RecipePage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.awt.Desktop;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class GuiRecipeBook extends GuiScreen {
   private static final ResourceLocation page_1 = new ResourceLocation("cfm:textures/gui/recipebook_1.png");
   private static final ResourceLocation page_2 = new ResourceLocation("cfm:textures/gui/recipebook_2.png");
   private int bookWidth = 146;
   private int bookHeight = 180;
   private int xSize;
   private GuiRecipeBook.NextPageButton buttonNextPage;
   private GuiRecipeBook.NextPageButton buttonPreviousPage;
   private GuiButton link;
   private GuiButton contents;
   private GuiButton oven;
   private GuiButton freezer;
   private GuiButton minebay;
   private GuiButton printer;
   private GuiButton choppingboard;
   private GuiButton toaster;
   private GuiButton blender;
   private GuiButton microwave;
   private GuiButton dishwasher;
   private GuiButton washingmachine;
   private HashMap<Integer, RecipePage> pages;
   private int pageCount;
   private int pageNum;
   private int progress;
   private long previousTime;
   private ItemStack knife;

   public GuiRecipeBook() {
      this.xSize = this.bookWidth * 2;
      this.pages = new HashMap();
      this.pageCount = 1;
      this.progress = 0;
      this.knife = new ItemStack(MrCrayfishFurnitureMod.itemKnife);
      this.compilePages();
   }

   public void compilePages() {
      ArrayList<RecipeData> oven = Recipes.getRecipes("oven");

      for(int i = 0; i < oven.size(); ++i) {
         if(i % 8 == 0) {
            ++this.pageCount;
         }

         if(this.pages.containsKey(Integer.valueOf(this.pageCount))) {
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)oven.get(i));
         } else {
            this.pages.put(Integer.valueOf(this.pageCount), new RecipePage("oven"));
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)oven.get(i));
         }
      }

      ArrayList<RecipeData> freezer = Recipes.getRecipes("freezer");

      for(int i = 0; i < freezer.size(); ++i) {
         if(i % 8 == 0) {
            ++this.pageCount;
         }

         if(this.pages.containsKey(Integer.valueOf(this.pageCount))) {
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)freezer.get(i));
         } else {
            this.pages.put(Integer.valueOf(this.pageCount), new RecipePage("freezer"));
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)freezer.get(i));
         }
      }

      ArrayList<RecipeData> minebay = Recipes.getRecipes("minebay");

      for(int i = 0; i < minebay.size(); ++i) {
         if(i % 8 == 0) {
            ++this.pageCount;
         }

         if(this.pages.containsKey(Integer.valueOf(this.pageCount))) {
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)minebay.get(i));
         } else {
            this.pages.put(Integer.valueOf(this.pageCount), new RecipePage("minebay"));
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)minebay.get(i));
         }
      }

      ArrayList<RecipeData> printer = Recipes.getRecipes("printer");

      for(int i = 0; i < printer.size(); ++i) {
         if(i % 40 == 0) {
            ++this.pageCount;
         }

         if(this.pages.containsKey(Integer.valueOf(this.pageCount))) {
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)printer.get(i));
         } else {
            this.pages.put(Integer.valueOf(this.pageCount), new RecipePage("printer"));
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)printer.get(i));
         }
      }

      ArrayList<RecipeData> choppingboard = Recipes.getRecipes("choppingboard");

      for(int i = 0; i < choppingboard.size(); ++i) {
         if(i % 8 == 0) {
            ++this.pageCount;
         }

         if(this.pages.containsKey(Integer.valueOf(this.pageCount))) {
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)choppingboard.get(i));
         } else {
            this.pages.put(Integer.valueOf(this.pageCount), new RecipePage("choppingboard"));
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)choppingboard.get(i));
         }
      }

      ArrayList<RecipeData> toaster = Recipes.getRecipes("toaster");

      for(int i = 0; i < toaster.size(); ++i) {
         if(i % 8 == 0) {
            ++this.pageCount;
         }

         if(this.pages.containsKey(Integer.valueOf(this.pageCount))) {
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)toaster.get(i));
         } else {
            this.pages.put(Integer.valueOf(this.pageCount), new RecipePage("toaster"));
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)toaster.get(i));
         }
      }

      ArrayList<RecipeData> blender = Recipes.getRecipes("blender");

      for(int i = 0; i < blender.size(); ++i) {
         if(i % 4 == 0) {
            ++this.pageCount;
         }

         if(this.pages.containsKey(Integer.valueOf(this.pageCount))) {
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)blender.get(i));
         } else {
            this.pages.put(Integer.valueOf(this.pageCount), new RecipePage("blender"));
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)blender.get(i));
         }
      }

      ArrayList<RecipeData> microwave = Recipes.getRecipes("microwave");

      for(int i = 0; i < microwave.size(); ++i) {
         if(i % 8 == 0) {
            ++this.pageCount;
         }

         if(this.pages.containsKey(Integer.valueOf(this.pageCount))) {
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)microwave.get(i));
         } else {
            this.pages.put(Integer.valueOf(this.pageCount), new RecipePage("microwave"));
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)microwave.get(i));
         }
      }

      ArrayList<RecipeData> dishwasher = Recipes.getRecipes("dishwasher");

      for(int i = 0; i < dishwasher.size(); ++i) {
         if(i % 40 == 0) {
            ++this.pageCount;
         }

         if(this.pages.containsKey(Integer.valueOf(this.pageCount))) {
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)dishwasher.get(i));
         } else {
            this.pages.put(Integer.valueOf(this.pageCount), new RecipePage("dishwasher"));
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)dishwasher.get(i));
         }
      }

      ArrayList<RecipeData> washingmachine = Recipes.getRecipes("washingmachine");

      for(int i = 0; i < washingmachine.size(); ++i) {
         if(i % 40 == 0) {
            ++this.pageCount;
         }

         if(this.pages.containsKey(Integer.valueOf(this.pageCount))) {
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)washingmachine.get(i));
         } else {
            this.pages.put(Integer.valueOf(this.pageCount), new RecipePage("washingmachine"));
            ((RecipePage)this.pages.get(Integer.valueOf(this.pageCount))).addRecipe((RecipeData)washingmachine.get(i));
         }
      }

   }

   public void initGui() {
      super.buttonList.clear();
      Keyboard.enableRepeatEvents(true);
      int i = (super.width - 18) / 2;
      this.buttonNextPage = new GuiRecipeBook.NextPageButton(1, i + 110, 160, true);
      this.buttonPreviousPage = new GuiRecipeBook.NextPageButton(2, i - 110, 160, false);
      this.link = new GuiButton(3, i + 50, 135, 60, 20, StatCollector.translateToLocal("gui.cfm.recipe.click_here"));
      this.oven = new GuiButton(4, i, 0, 20, 20, StatCollector.translateToLocal("gui.cfm.recipe.go"));
      this.freezer = new GuiButton(5, i, 0, 20, 20, StatCollector.translateToLocal("gui.cfm.recipe.go"));
      this.minebay = new GuiButton(6, i, 0, 20, 20, StatCollector.translateToLocal("gui.cfm.recipe.go"));
      this.printer = new GuiButton(7, i, 0, 20, 20, StatCollector.translateToLocal("gui.cfm.recipe.go"));
      this.choppingboard = new GuiButton(8, i, 0, 20, 20, StatCollector.translateToLocal("gui.cfm.recipe.go"));
      this.toaster = new GuiButton(9, i, 0, 20, 20, StatCollector.translateToLocal("gui.cfm.recipe.go"));
      this.blender = new GuiButton(10, i, 0, 20, 20, StatCollector.translateToLocal("gui.cfm.recipe.go"));
      this.microwave = new GuiButton(11, i, 0, 20, 20, StatCollector.translateToLocal("gui.cfm.recipe.go"));
      this.dishwasher = new GuiButton(12, i, 0, 20, 20, StatCollector.translateToLocal("gui.cfm.recipe.go"));
      this.washingmachine = new GuiButton(13, i, 0, 20, 20, StatCollector.translateToLocal("gui.cfm.recipe.go"));
      this.contents = new GuiButton(14, i - 60, 152, 50, 20, StatCollector.translateToLocal("gui.cfm.recipe.contents"));
      super.buttonList.add(this.buttonNextPage);
      super.buttonList.add(this.buttonPreviousPage);
      super.buttonList.add(this.link);
      super.buttonList.add(this.oven);
      super.buttonList.add(this.freezer);
      super.buttonList.add(this.minebay);
      super.buttonList.add(this.printer);
      super.buttonList.add(this.choppingboard);
      super.buttonList.add(this.toaster);
      super.buttonList.add(this.blender);
      super.buttonList.add(this.microwave);
      super.buttonList.add(this.dishwasher);
      super.buttonList.add(this.washingmachine);
      super.buttonList.add(this.contents);
      this.updateButtons();
   }

   public void updateButtons() {
      if(this.pageNum == 0) {
         this.buttonPreviousPage.visible = false;
         this.link.visible = true;
         this.contents.visible = false;
         this.disableContentsButtons();
      } else if(this.pageNum == 1) {
         this.buttonPreviousPage.visible = true;
         if(this.pageNum == this.pages.size() + 1) {
            this.buttonNextPage.visible = false;
         } else {
            this.buttonNextPage.visible = true;
         }

         this.link.visible = false;
         this.contents.visible = false;
         this.enableContentsButtons();
      } else {
         this.buttonPreviousPage.visible = true;
         if(this.pageNum == this.pages.size() + 1) {
            this.buttonNextPage.visible = false;
         } else {
            this.buttonNextPage.visible = true;
         }

         this.link.visible = false;
         this.contents.visible = true;
         this.disableContentsButtons();
      }

   }

   public void disableContentsButtons() {
      this.oven.visible = false;
      this.freezer.visible = false;
      this.minebay.visible = false;
      this.printer.visible = false;
      this.choppingboard.visible = false;
      this.toaster.visible = false;
      this.blender.visible = false;
      this.microwave.visible = false;
      this.dishwasher.visible = false;
      this.washingmachine.visible = false;
   }

   public void enableContentsButtons() {
      this.oven.visible = true;
      this.freezer.visible = true;
      this.minebay.visible = true;
      this.printer.visible = true;
      this.choppingboard.visible = true;
      this.toaster.visible = true;
      this.blender.visible = true;
      this.microwave.visible = true;
      this.dishwasher.visible = true;
      this.washingmachine.visible = true;
   }

   protected void actionPerformed(GuiButton button) {
      switch(button.id) {
      case 1:
         ++this.pageNum;
         if(this.pageNum + 1 > this.pages.size() + 1) {
            this.pageNum = this.pages.size() + 1;
         }
         break;
      case 2:
         --this.pageNum;
         if(this.pageNum < 0) {
            this.pageNum = 0;
         }
         break;
      case 3:
         this.openTutorial();
         break;
      case 4:
         this.gotoPage("oven");
         break;
      case 5:
         this.gotoPage("freezer");
         break;
      case 6:
         this.gotoPage("minebay");
         break;
      case 7:
         this.gotoPage("printer");
         break;
      case 8:
         this.gotoPage("choppingboard");
         break;
      case 9:
         this.gotoPage("toaster");
         break;
      case 10:
         this.gotoPage("blender");
         break;
      case 11:
         this.gotoPage("microwave");
         break;
      case 12:
         this.gotoPage("dishwasher");
         break;
      case 13:
         this.gotoPage("washingmachine");
         break;
      case 14:
         this.pageNum = 1;
      }

      this.updateButtons();
   }

   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
      this.pages = null;
   }

   public void drawScreen(int par1, int par2, float par3) {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      int k = (super.width - this.bookWidth) / 2;
      super.mc.getTextureManager().bindTexture(page_1);
      this.drawTexturedModalRect(k - this.bookWidth / 2, 5, 0, 0, this.bookWidth, this.bookHeight);
      super.mc.getTextureManager().bindTexture(page_2);
      this.drawTexturedModalRect(k + this.bookWidth / 2, 5, 0, 0, this.bookWidth, this.bookHeight);
      if(this.pageNum == 0) {
         super.mc.getTextureManager().bindTexture(page_1);
         this.drawTexturedModalRect(super.width / 2 - this.bookWidth / 2 - 46, 50, 146, 0, 93, 25);
         this.drawTexturedModalRect(super.width / 2 - this.bookWidth / 2 - 33, 75, 146, 25, 66, 22);
      }

      super.drawScreen(par1, par2, par3);
      this.updatePage(par1, par2);
      long currentTime = System.currentTimeMillis();
      if(currentTime > this.previousTime) {
         this.previousTime = currentTime + 10L;
         ++this.progress;
         if(this.progress >= 160) {
            this.progress = 0;
         }
      }

   }

   public void updatePage(int mouseX, int mouseY) {
      int k = super.width / 2;
      if(this.pageNum == 0) {
         this.drawMainPage();
      } else if(this.pageNum == 1) {
         this.drawContents();
      } else if(this.pages.containsKey(Integer.valueOf(this.pageNum))) {
         ((RecipePage)this.pages.get(Integer.valueOf(this.pageNum))).drawPage(super.mc, this, k - 130, 40, mouseX, mouseY);
      }

   }

   public void gotoPage(String type) {
      for(int i = 2; i < 2 + this.pages.size(); ++i) {
         if(this.pages.get(Integer.valueOf(i)) != null && ((RecipePage)this.pages.get(Integer.valueOf(i))).type.equalsIgnoreCase(type)) {
            this.pageNum = i;
            break;
         }
      }

   }

   public void drawMainPage() {
      int center = super.width / 2;
      super.fontRendererObj.drawString(StatCollector.translateToLocal("gui.cfm.recipe.by_author"), center - 108, 105, 1986677);
      super.fontRendererObj.drawString(EnumChatFormatting.UNDERLINE + StatCollector.translateToLocal("gui.cfm.recipe.about"), center + 55, 25, 1986677);
      super.fontRendererObj.drawString(StatCollector.translateToLocal("gui.cfm.recipe.about.line1"), center + 18, 40, -16731470);
      super.fontRendererObj.drawString(StatCollector.translateToLocal("gui.cfm.recipe.about.line2"), center + 18, 50, -16731470);
      super.fontRendererObj.drawString(StatCollector.translateToLocal("gui.cfm.recipe.about.line3"), center + 18, 60, -16731470);
      super.fontRendererObj.drawString(StatCollector.translateToLocal("gui.cfm.recipe.about.line4"), center + 18, 70, -16731470);
      super.fontRendererObj.drawString(StatCollector.translateToLocal("gui.cfm.recipe.about.line5"), center + 18, 80, -16731470);
      super.fontRendererObj.drawString(StatCollector.translateToLocal("gui.cfm.recipe.about.line6"), center + 18, 110, 0);
      super.fontRendererObj.drawString(StatCollector.translateToLocal("gui.cfm.recipe.about.line7"), center + 18, 120, 0);
   }

   public void drawContents() {
      int center_1 = super.width / 2 - this.bookWidth / 2;
      super.fontRendererObj.drawString(EnumChatFormatting.UNDERLINE + StatCollector.translateToLocal("gui.cfm.recipe.contents"), center_1 - 22, 25, 1986677);
      this.drawContentsLink(this.oven, StatCollector.translateToLocal("gui.cfm.recipe.oven"), "oven", center_1 - 55, 45);
      this.drawContentsLink(this.freezer, StatCollector.translateToLocal("gui.cfm.recipe.freezer"), "freezer", center_1 - 55, 69);
      this.drawContentsLink(this.minebay, StatCollector.translateToLocal("gui.cfm.recipe.minebay"), "minebay", center_1 - 55, 93);
      this.drawContentsLink(this.printer, StatCollector.translateToLocal("gui.cfm.recipe.printer"), "printer", center_1 - 55, 117);
      this.drawContentsLink(this.choppingboard, StatCollector.translateToLocal("gui.cfm.recipe.chopping_board"), "choppingboard", center_1 - 55, 141);
      int center_2 = super.width / 2 + this.bookWidth / 2;
      super.fontRendererObj.drawString(EnumChatFormatting.UNDERLINE + StatCollector.translateToLocal("gui.cfm.recipe.contents"), center_2 - 22, 25, 1986677);
      this.drawContentsLink(this.toaster, StatCollector.translateToLocal("gui.cfm.recipe.toaster"), "toaster", center_2 - 55, 45);
      this.drawContentsLink(this.blender, StatCollector.translateToLocal("gui.cfm.recipe.blender"), "blender", center_2 - 55, 69);
      this.drawContentsLink(this.microwave, StatCollector.translateToLocal("gui.cfm.recipe.microwave"), "microwave", center_2 - 55, 93);
      this.drawContentsLink(this.dishwasher, StatCollector.translateToLocal("gui.cfm.recipe.dishwasher"), "dishwasher", center_2 - 55, 117);
      this.drawContentsLink(this.washingmachine, StatCollector.translateToLocal("gui.cfm.recipe.washing_machine"), "washingmachine", center_2 - 55, 141);
   }

   public void drawContentsLink(GuiButton button, String name, String type, int x, int y) {
      super.fontRendererObj.drawString(name, x, y, -16731470);
      button.xPosition = x + 90;
      button.yPosition = y - 5;
   }

   public void drawOvenRecipes() {
   }

   public void drawPlainArrow(int x, int y) {
      GL11.glPushMatrix();
      GL11.glEnable(3042);
      super.mc.getTextureManager().bindTexture(page_1);
      this.drawTexturedModalRect(x, y, 36, 180, 22, 15);
      GL11.glDisable(3042);
      GL11.glPopMatrix();
   }

   public void drawProgressArrow(int x, int y) {
      GL11.glPushMatrix();
      GL11.glEnable(3042);
      super.mc.getTextureManager().bindTexture(page_1);
      this.drawTexturedModalRect(x, y, 36, 180, 22, 15);
      int percent = this.progress * 22 / 160;
      this.drawTexturedModalRect(x, y, 58, 180, percent + 1, 16);
      GL11.glDisable(3042);
      GL11.glPopMatrix();
   }

   public void drawTag(int x, int y) {
      GL11.glPushMatrix();
      GL11.glEnable(3042);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glDisable(2884);
      super.mc.getTextureManager().bindTexture(page_1);
      this.drawTexturedModalRect(x, y, 0, 200, 45, 18);
      GL11.glDisable(3042);
      GL11.glPopMatrix();
   }

   public void drawKnife(int x, int y) {
      GL11.glPushMatrix();
      GL11.glEnable(3042);
      int percent = this.progress * 16 / 160;
      if(percent >= 12) {
         percent = 12;
      }

      this.getItemRenderer().renderItemAndEffectIntoGUI(this.getFontRenderer(), super.mc.getTextureManager(), this.knife, x, y + percent);
      GL11.glDisable(3042);
      GL11.glPopMatrix();
   }

   public RenderItem getItemRenderer() {
      return GuiScreen.itemRender;
   }

   public FontRenderer getFontRenderer() {
      return super.fontRendererObj;
   }

   public void openTutorial() {
      Desktop desktop = Desktop.isDesktopSupported()?Desktop.getDesktop():null;
      if(desktop != null) {
         try {
            desktop.browse((new URL("http://mrcrayfishs-furniture-mod.wikia.com/wiki/RecipeAPI")).toURI());
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }

   }

   protected boolean func_146978_c(int p_146978_1_, int p_146978_2_, int p_146978_3_, int p_146978_4_, int p_146978_5_, int p_146978_6_) {
      return p_146978_5_ >= p_146978_1_ - 1 && p_146978_5_ < p_146978_1_ + p_146978_3_ + 1 && p_146978_6_ >= p_146978_2_ - 1 && p_146978_6_ < p_146978_2_ + p_146978_4_ + 1;
   }

   protected void renderToolTip(ItemStack itemStack, int mouseX, int mouseY) {
      List list = itemStack.getTooltip(super.mc.thePlayer, super.mc.gameSettings.advancedItemTooltips);

      for(int k = 0; k < list.size(); ++k) {
         if(k == 0) {
            list.set(k, itemStack.getRarity().rarityColor + (String)list.get(k));
         } else {
            list.set(k, EnumChatFormatting.GRAY + (String)list.get(k));
         }
      }

      FontRenderer font = itemStack.getItem().getFontRenderer(itemStack);
      this.drawHoveringText(list, mouseX, mouseY, font == null?super.fontRendererObj:font);
   }

   @SideOnly(Side.CLIENT)
   static class NextPageButton extends GuiButton {
      private final boolean rightButton;
      private static final String __OBFID = "CL_00000745";

      public NextPageButton(int id, int posX, int posY, boolean rightButton) {
         super(id, posX, posY, 18, 10, "");
         this.rightButton = rightButton;
      }

      public void drawButton(Minecraft mc, int mouseX, int mouseY) {
         if(super.visible) {
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            mc.getTextureManager().bindTexture(GuiRecipeBook.page_1);
            int u = 0;
            int v = 180;
            boolean flag = mouseX >= super.xPosition && mouseY >= super.yPosition && mouseX < super.xPosition + super.width && mouseY < super.yPosition + super.height;
            if(flag) {
               u += super.width;
            }

            if(!this.rightButton) {
               v += super.height;
            }

            this.drawTexturedModalRect(super.xPosition, super.yPosition, u, v, super.width, super.height);
         }

      }
   }
}
