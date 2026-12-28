package com.mrcrayfish.furniture.handler;

import com.mrcrayfish.furniture.api.RecipeRegistry;
import com.mrcrayfish.furniture.api.Recipes;
import cpw.mods.fml.client.event.ConfigChangedEvent.OnConfigChangedEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import net.minecraftforge.common.config.Configuration;

public class ConfigurationHandler {
   public static Configuration config;
   public static final String CATEGORY_RECIPE_SETTINGS = "recipe-settings";
   public static final String CATEGORY_API = "recipe-api";
   public static final String CATEGORY_SETTINGS = "settings";
   public static String[] items = new String[0];
   public static boolean canDisplay = false;
   public static boolean api_debug = false;
   public static boolean printer_1 = true;
   public static boolean printer_2 = true;
   public static boolean oven_1 = true;
   public static boolean oven_2 = true;
   public static boolean oven_3 = true;
   public static boolean oven_4 = true;
   public static boolean oven_5 = true;
   public static boolean oven_6 = true;
   public static boolean oven_7 = true;
   public static boolean frez_1 = true;
   public static boolean frez_2 = true;
   public static boolean frez_3 = true;
   public static boolean frez_4 = true;
   public static boolean frez_5 = true;
   public static boolean frez_6 = true;
   public static boolean mine_1 = true;
   public static boolean mine_2 = true;
   public static boolean mine_3 = true;
   public static boolean mine_4 = true;
   public static boolean mine_5 = true;
   public static boolean mine_6 = true;
   public static boolean mine_7 = true;
   public static boolean mine_8 = true;
   public static boolean mine_9 = true;
   public static boolean mine_10 = true;
   public static boolean blen_1 = true;
   public static boolean blen_2 = true;
   public static boolean blen_3 = true;
   public static boolean blen_4 = true;
   public static boolean chop_1 = true;
   public static boolean dish_1 = true;
   public static boolean dish_2 = true;
   public static boolean dish_3 = true;
   public static boolean dish_4 = true;
   public static boolean dish_5 = true;
   public static boolean dish_6 = true;
   public static boolean dish_7 = true;
   public static boolean dish_8 = true;
   public static boolean dish_9 = true;
   public static boolean dish_10 = true;
   public static boolean dish_11 = true;
   public static boolean dish_12 = true;
   public static boolean dish_13 = true;
   public static boolean dish_14 = true;
   public static boolean dish_15 = true;
   public static boolean dish_16 = true;
   public static boolean dish_17 = true;
   public static boolean dish_18 = true;
   public static boolean dish_19 = true;
   public static boolean dish_20 = true;
   public static boolean dish_21 = true;
   public static boolean dish_22 = true;
   public static boolean dish_23 = true;
   public static boolean dish_24 = true;
   public static boolean dish_25 = true;
   public static boolean dish_26 = true;
   public static boolean micr_1 = true;
   public static boolean micr_2 = true;
   public static boolean toast_1 = true;
   public static boolean wash_1 = true;
   public static boolean wash_2 = true;
   public static boolean wash_3 = true;
   public static boolean wash_4 = true;
   public static boolean wash_5 = true;
   public static boolean wash_6 = true;
   public static boolean wash_7 = true;
   public static boolean wash_8 = true;
   public static boolean wash_9 = true;
   public static boolean wash_10 = true;
   public static boolean wash_11 = true;
   public static boolean wash_12 = true;
   public static boolean wash_13 = true;
   public static boolean wash_14 = true;
   public static boolean wash_15 = true;
   public static boolean wash_16 = true;
   public static boolean wash_17 = true;
   public static boolean wash_18 = true;
   public static boolean wash_19 = true;
   public static boolean wash_20 = true;

   public static void init(File file) {
      if(config == null) {
         File legacyFile = new File(file.getParentFile(), "cfm.cfg");
         if(!file.exists() && legacyFile.isFile()) {
            try {
               Files.copy(legacyFile.toPath(), file.toPath(), StandardCopyOption.COPY_ATTRIBUTES);
            } catch(IOException exception) {
               // Keep using the old file if migration cannot create the new config.
               file = legacyFile;
            }
         }
         config = new Configuration(file);
         loadConfig(false);
      }

   }

   public static void loadConfig(boolean shouldChange) {
      api_debug = config.getBoolean("recipe-api-debug", "settings", api_debug, "If true, prints out information about RecipeAPI. Recommended \'true\' for people trying to add custom recipe.");
      canDisplay = config.getBoolean("display", "settings", canDisplay, "Enabled or disable the welcome message");
      items = config.getStringList("custom-recipes", "recipe-api", items, "Insert custom recipes here");
      config.addCustomCategoryComment("recipe-settings", "Enabled or disable the default recipes");
      config.addCustomCategoryComment("recipe-api", "RecipeAPI Configuration. How to use: http://mrcrayfishs-furniture-mod.wikia.com/wiki/Configuration");
      updateEnabledRecipes();
      if(config.hasChanged() && shouldChange) {
         Recipes.clearLocalRecipes();
         Recipes.clearCommRecipes();
         RecipeRegistry.registerDefaultRecipes();
         RecipeRegistry.registerConfigRecipes();
         Recipes.addCommRecipesToLocal();
         Recipes.updateDataList();
      }

      config.save();
   }

   private static void updateEnabledRecipes() {
      printer_1 = config.getBoolean("printer-1", "recipe-settings", printer_1, "Enchanted Book");
      printer_2 = config.getBoolean("printer-2", "recipe-settings", printer_2, "Written Book");
      oven_1 = config.getBoolean("oven-1", "recipe-settings", oven_1, "Beef -> Cooked Beef");
      oven_2 = config.getBoolean("oven-2", "recipe-settings", oven_2, "Porkchop -> Cooked Porkchop");
      oven_3 = config.getBoolean("oven-3", "recipe-settings", oven_3, "Potato -> Cooked Potato");
      oven_4 = config.getBoolean("oven-4", "recipe-settings", oven_4, "Chicken -> Cooked Chicken");
      oven_5 = config.getBoolean("oven-5", "recipe-settings", oven_5, "Raw Fish -> Cooked Fish");
      oven_6 = config.getBoolean("oven-6", "recipe-settings", oven_6, "Raw Salmon -> Cooked Salmon");
      oven_7 = config.getBoolean("oven-7", "recipe-settings", oven_7, "Flesh -> Cooked Flesh");
      frez_1 = config.getBoolean("freezer-1", "recipe-settings", frez_1, "Water Bucket -> Ice");
      frez_2 = config.getBoolean("freezer-2", "recipe-settings", frez_2, "Ice -> Packet Ice");
      frez_3 = config.getBoolean("freezer-3", "recipe-settings", frez_3, "Lava Bucket -> Obsidian");
      frez_4 = config.getBoolean("freezer-4", "recipe-settings", frez_4, "Slime Ball -> Snow Ball");
      frez_5 = config.getBoolean("freezer-5", "recipe-settings", frez_5, "Poinsonous Potato -> Potato");
      frez_6 = config.getBoolean("freezer-6", "recipe-settings", frez_6, "Rotten Flesh -> Flesh");
      mine_1 = config.getBoolean("minebay-1", "recipe-settings", mine_1, "16 Hardened Clay for 1 Emerald");
      mine_2 = config.getBoolean("minebay-2", "recipe-settings", mine_2, "1 Skeleton Skull for 8 Emeralds");
      mine_3 = config.getBoolean("minebay-3", "recipe-settings", mine_3, "1 Saddle for 4 Emeralds");
      mine_4 = config.getBoolean("minebay-4", "recipe-settings", mine_4, "1 Horse Spawn Egg for 8 Emeralds");
      mine_5 = config.getBoolean("minebay-5", "recipe-settings", mine_5, "1 Diamond Horse Armour for 8 Diamonds");
      mine_6 = config.getBoolean("minebay-6", "recipe-settings", mine_6, "1 Experience Bottle for 1 Iron Ingot");
      mine_7 = config.getBoolean("minebay-7", "recipe-settings", mine_7, "4 Christmas Firework for 1 Iron Ingot");
      mine_8 = config.getBoolean("minebay-8", "recipe-settings", mine_8, "1 Silk Touch Book for 8 Emeralds");
      mine_9 = config.getBoolean("minebay-9", "recipe-settings", mine_9, "2 Night Vision Potion for 1 Emerald");
      mine_10 = config.getBoolean("minebay-10", "recipe-settings", mine_10, "1 Recipe Book for 1 Emerald");
      blen_1 = config.getBoolean("blender-1", "recipe-settings", blen_1, "Fruit Crush");
      blen_2 = config.getBoolean("blender-2", "recipe-settings", blen_2, "Veggie Juice");
      blen_3 = config.getBoolean("blender-3", "recipe-settings", blen_3, "Fishy Blend");
      blen_4 = config.getBoolean("blender-4", "recipe-settings", blen_4, "Energy Drink");
      chop_1 = config.getBoolean("chopping-board-1", "recipe-settings", chop_1, "Bread -> 6 Bread Slices");
      dish_1 = config.getBoolean("dishwasher-1", "recipe-settings", dish_1, "Bow");
      dish_2 = config.getBoolean("dishwasher-2", "recipe-settings", dish_2, "Wooden Pickaxe");
      dish_3 = config.getBoolean("dishwasher-3", "recipe-settings", dish_3, "Wooden Axe");
      dish_4 = config.getBoolean("dishwasher-4", "recipe-settings", dish_4, "Wooden Shovel");
      dish_5 = config.getBoolean("dishwasher-5", "recipe-settings", dish_5, "Wooden Hoe");
      dish_6 = config.getBoolean("dishwasher-6", "recipe-settings", dish_6, "Wooden Sword");
      dish_7 = config.getBoolean("dishwasher-7", "recipe-settings", dish_7, "Stone Pickaxe");
      dish_8 = config.getBoolean("dishwasher-8", "recipe-settings", dish_8, "Stone Axe");
      dish_9 = config.getBoolean("dishwasher-9", "recipe-settings", dish_9, "Stone Shovel");
      dish_10 = config.getBoolean("dishwasher-10", "recipe-settings", dish_10, "Stone Hoe");
      dish_11 = config.getBoolean("dishwasher-11", "recipe-settings", dish_11, "Stone Sword");
      dish_12 = config.getBoolean("dishwasher-12", "recipe-settings", dish_12, "Iron Pickaxe");
      dish_13 = config.getBoolean("dishwasher-13", "recipe-settings", dish_13, "Iron Axe");
      dish_14 = config.getBoolean("dishwasher-14", "recipe-settings", dish_14, "Iron Shovel");
      dish_15 = config.getBoolean("dishwasher-15", "recipe-settings", dish_15, "Iron Hoe");
      dish_16 = config.getBoolean("dishwasher-16", "recipe-settings", dish_16, "Iron Sword");
      dish_17 = config.getBoolean("dishwasher-17", "recipe-settings", dish_17, "Golden Pickaxe");
      dish_18 = config.getBoolean("dishwasher-18", "recipe-settings", dish_18, "Golden Axe");
      dish_19 = config.getBoolean("dishwasher-19", "recipe-settings", dish_19, "Golden Shovel");
      dish_20 = config.getBoolean("dishwasher-20", "recipe-settings", dish_20, "Golden Hoe");
      dish_21 = config.getBoolean("dishwasher-21", "recipe-settings", dish_21, "Golden Sword");
      dish_22 = config.getBoolean("dishwasher-22", "recipe-settings", dish_22, "Diamond Pickaxe");
      dish_23 = config.getBoolean("dishwasher-23", "recipe-settings", dish_23, "Diamond Axe");
      dish_24 = config.getBoolean("dishwasher-24", "recipe-settings", dish_24, "Diamond Shovel");
      dish_25 = config.getBoolean("dishwasher-25", "recipe-settings", dish_25, "Diamond Hoe");
      dish_26 = config.getBoolean("dishwasher-26", "recipe-settings", dish_26, "Diamond Sword");
      micr_1 = config.getBoolean("microwave-1", "recipe-settings", micr_1, "Beef -> Cooked Beef");
      micr_2 = config.getBoolean("microwave-2", "recipe-settings", micr_2, "Potato -> Baked Potato");
      boolean legacyToastEnabled = config.hasKey("recipe-settings", "toast-2") ? config.getBoolean("toast-2", "recipe-settings", toast_1, "Legacy toaster recipe setting") : toast_1;
      toast_1 = config.getBoolean("toast-1", "recipe-settings", legacyToastEnabled, "Bread Slice -> Toast");
      wash_1 = config.getBoolean("washing-machine-1", "recipe-settings", wash_1, "Leather Helmet");
      wash_2 = config.getBoolean("washing-machine-2", "recipe-settings", wash_2, "Leather Chestplate");
      wash_3 = config.getBoolean("washing-machine-3", "recipe-settings", wash_3, "Leather Leggings");
      wash_4 = config.getBoolean("washing-machine-4", "recipe-settings", wash_4, "Leather Boots");
      wash_5 = config.getBoolean("washing-machine-5", "recipe-settings", wash_5, "Chainmail Helmet");
      wash_6 = config.getBoolean("washing-machine-6", "recipe-settings", wash_6, "Chainmail Chestplate");
      wash_7 = config.getBoolean("washing-machine-7", "recipe-settings", wash_7, "Chainmail Leggings");
      wash_8 = config.getBoolean("washing-machine-8", "recipe-settings", wash_8, "Chainmail Boots");
      wash_9 = config.getBoolean("washing-machine-9", "recipe-settings", wash_9, "Iron Helmet");
      wash_10 = config.getBoolean("washing-machine-10", "recipe-settings", wash_10, "Iron Chestplate");
      wash_11 = config.getBoolean("washing-machine-11", "recipe-settings", wash_11, "Iron Leggings");
      wash_12 = config.getBoolean("washing-machine-12", "recipe-settings", wash_12, "Iron Boots");
      wash_13 = config.getBoolean("washing-machine-13", "recipe-settings", wash_13, "Golden Helmet");
      wash_14 = config.getBoolean("washing-machine-14", "recipe-settings", wash_14, "Golden Chestplate");
      wash_15 = config.getBoolean("washing-machine-15", "recipe-settings", wash_15, "Golden Leggings");
      wash_16 = config.getBoolean("washing-machine-16", "recipe-settings", wash_16, "Golden Boots");
      wash_17 = config.getBoolean("washing-machine-17", "recipe-settings", wash_17, "Diamond Helmet");
      wash_18 = config.getBoolean("washing-machine-18", "recipe-settings", wash_18, "Diamond Chestplate");
      wash_19 = config.getBoolean("washing-machine-19", "recipe-settings", wash_19, "Diamond Leggings");
      wash_20 = config.getBoolean("washing-machine-20", "recipe-settings", wash_20, "Diamond Boots");
   }

   @SubscribeEvent
   public void onConfigChanged(OnConfigChangedEvent eventArgs) {
      if(eventArgs.modID.equals("cfm")) {
         loadConfig(true);
      }

   }
}
