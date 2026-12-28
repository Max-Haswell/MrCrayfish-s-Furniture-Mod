package com.mrcrayfish.furniture.gui;

import com.mrcrayfish.furniture.MrCrayfishFurnitureMod;
import com.mrcrayfish.furniture.gui.GuiBedsideCabinet;
import com.mrcrayfish.furniture.gui.GuiBin;
import com.mrcrayfish.furniture.gui.GuiCabinet;
import com.mrcrayfish.furniture.gui.GuiComputer;
import com.mrcrayfish.furniture.gui.GuiDishwasher;
import com.mrcrayfish.furniture.gui.GuiEnvelope;
import com.mrcrayfish.furniture.gui.GuiFreezer;
import com.mrcrayfish.furniture.gui.GuiFridge;
import com.mrcrayfish.furniture.gui.GuiKitchenCabinet;
import com.mrcrayfish.furniture.gui.GuiMailBox;
import com.mrcrayfish.furniture.gui.GuiMicrowave;
import com.mrcrayfish.furniture.gui.GuiOven;
import com.mrcrayfish.furniture.gui.GuiPackage;
import com.mrcrayfish.furniture.gui.GuiPresent;
import com.mrcrayfish.furniture.gui.GuiPrinter;
import com.mrcrayfish.furniture.gui.GuiRecipeBook;
import com.mrcrayfish.furniture.gui.GuiWallCabinet;
import com.mrcrayfish.furniture.gui.GuiWashingMachine;
import com.mrcrayfish.furniture.gui.containers.ContainerBedsideCabinet;
import com.mrcrayfish.furniture.gui.containers.ContainerBin;
import com.mrcrayfish.furniture.gui.containers.ContainerCabinet;
import com.mrcrayfish.furniture.gui.containers.ContainerComputer;
import com.mrcrayfish.furniture.gui.containers.ContainerDishwasher;
import com.mrcrayfish.furniture.gui.containers.ContainerEnvelope;
import com.mrcrayfish.furniture.gui.containers.ContainerFreezer;
import com.mrcrayfish.furniture.gui.containers.ContainerFridge;
import com.mrcrayfish.furniture.gui.containers.ContainerMailBox;
import com.mrcrayfish.furniture.gui.containers.ContainerMicrowave;
import com.mrcrayfish.furniture.gui.containers.ContainerOven;
import com.mrcrayfish.furniture.gui.containers.ContainerPackage;
import com.mrcrayfish.furniture.gui.containers.ContainerPresent;
import com.mrcrayfish.furniture.gui.containers.ContainerPrinter;
import com.mrcrayfish.furniture.gui.containers.ContainerWallCabinet;
import com.mrcrayfish.furniture.gui.inventory.InventoryEnvelope;
import com.mrcrayfish.furniture.gui.inventory.InventoryPackage;
import com.mrcrayfish.furniture.gui.containers.ContainerWashingMachine;
import com.mrcrayfish.furniture.items.ItemEnvelope;
import com.mrcrayfish.furniture.items.ItemEnvelopeSigned;
import com.mrcrayfish.furniture.items.ItemPackage;
import com.mrcrayfish.furniture.items.ItemPackageSigned;
import com.mrcrayfish.furniture.items.ItemPresent;
import com.mrcrayfish.furniture.tileentity.TileEntityBedsideCabinet;
import com.mrcrayfish.furniture.tileentity.TileEntityBin;
import com.mrcrayfish.furniture.tileentity.TileEntityCabinet;
import com.mrcrayfish.furniture.tileentity.TileEntityCabinetKitchen;
import com.mrcrayfish.furniture.tileentity.TileEntityComputer;
import com.mrcrayfish.furniture.tileentity.TileEntityDishwasher;
import com.mrcrayfish.furniture.tileentity.TileEntityFreezer;
import com.mrcrayfish.furniture.tileentity.TileEntityFridge;
import com.mrcrayfish.furniture.tileentity.TileEntityMailBox;
import com.mrcrayfish.furniture.tileentity.TileEntityMicrowave;
import com.mrcrayfish.furniture.tileentity.TileEntityOven;
import com.mrcrayfish.furniture.tileentity.TileEntityPrinter;
import com.mrcrayfish.furniture.tileentity.TileEntityWallCabinet;
import com.mrcrayfish.furniture.tileentity.TileEntityWashingMachine;
import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class GuiHandler implements IGuiHandler {
   public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
      if (id == 5) {
         ItemStack mail = findMailStack(player, MrCrayfishFurnitureMod.itemEnvelope);
         return mail == null ? null : new ContainerEnvelope(player.inventory, new InventoryEnvelope(player, mail));
      }
      if (id == 6) {
         ItemStack mail = findMailStack(player, MrCrayfishFurnitureMod.itemEnvelopeSigned);
         return mail == null ? null : new ContainerEnvelope(player.inventory, new InventoryEnvelope(player, mail));
      }
      if (id == 7) {
         ItemStack mail = findMailStack(player, MrCrayfishFurnitureMod.itemPackage);
         return mail == null ? null : new ContainerPackage(player.inventory, new InventoryPackage(player, mail));
      }
      if (id == 8) {
         ItemStack mail = findMailStack(player, MrCrayfishFurnitureMod.itemPackageSigned);
         return mail == null ? null : new ContainerPackage(player.inventory, new InventoryPackage(player, mail));
      }
      if (id == 9)
         return new ContainerPresent(player.inventory, ItemPresent.getInv(player));

      TileEntity tile_entity = world.getTileEntity(x, y, z);
      return tile_entity instanceof TileEntityFridge?new ContainerFridge(player.inventory, (TileEntityFridge)tile_entity):(tile_entity instanceof TileEntityFreezer?new ContainerFreezer(player.inventory, (TileEntityFreezer)tile_entity):(tile_entity instanceof TileEntityCabinet?new ContainerCabinet(player.inventory, (TileEntityCabinet)tile_entity):(tile_entity instanceof TileEntityBedsideCabinet?new ContainerBedsideCabinet(player.inventory, (TileEntityBedsideCabinet)tile_entity):(tile_entity instanceof TileEntityOven?new ContainerOven(player.inventory, (TileEntityOven)tile_entity):(tile_entity instanceof TileEntityMailBox?new ContainerMailBox(player.inventory, (TileEntityMailBox)tile_entity):(tile_entity instanceof TileEntityComputer?new ContainerComputer(player.inventory, (TileEntityComputer)tile_entity):(tile_entity instanceof TileEntityPrinter?new ContainerPrinter(player.inventory, (TileEntityPrinter)tile_entity):(tile_entity instanceof TileEntityBin?new ContainerBin(player.inventory, (TileEntityBin)tile_entity):(tile_entity instanceof TileEntityWallCabinet?new ContainerWallCabinet(player.inventory, (TileEntityWallCabinet)tile_entity):(tile_entity instanceof TileEntityMicrowave?new ContainerMicrowave(player.inventory, (TileEntityMicrowave)tile_entity):(tile_entity instanceof TileEntityWashingMachine?new ContainerWashingMachine(player.inventory, (TileEntityWashingMachine)tile_entity):(tile_entity instanceof TileEntityDishwasher?new ContainerDishwasher(player.inventory, (TileEntityDishwasher)tile_entity):(tile_entity instanceof TileEntityCabinetKitchen?new ContainerCabinet(player.inventory, (TileEntityCabinetKitchen)tile_entity):(id == 5?new ContainerEnvelope(player.inventory, ItemEnvelope.getInv(player)):(id == 6?new ContainerEnvelope(player.inventory, ItemEnvelopeSigned.getInv(player)):(id == 7?new ContainerPackage(player.inventory, ItemPackage.getInv(player)):(id == 8?new ContainerPackage(player.inventory, ItemPackageSigned.getInv(player)):(id == 9?new ContainerPresent(player.inventory, ItemPresent.getInv(player)):null))))))))))))))))));
   }

   public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
      if (id == 5) {
         ItemStack mail = findMailStack(player, MrCrayfishFurnitureMod.itemEnvelope);
         return mail == null ? null : new GuiEnvelope(player.inventory, new InventoryEnvelope(player, mail), player, mail);
      }
      if (id == 6) {
         ItemStack mail = findMailStack(player, MrCrayfishFurnitureMod.itemEnvelopeSigned);
         return mail == null ? null : new GuiEnvelope(player.inventory, new InventoryEnvelope(player, mail), player, mail);
      }
      if (id == 7) {
         ItemStack mail = findMailStack(player, MrCrayfishFurnitureMod.itemPackage);
         return mail == null ? null : new GuiPackage(player.inventory, new InventoryPackage(player, mail), player, mail);
      }
      if (id == 8) {
         ItemStack mail = findMailStack(player, MrCrayfishFurnitureMod.itemPackageSigned);
         return mail == null ? null : new GuiPackage(player.inventory, new InventoryPackage(player, mail), player, mail);
      }
      if (id == 9)
         return new GuiPresent(player.inventory, ItemPresent.getInv(player), player, player.getCurrentEquippedItem());
      if (id == 10)
         return new GuiRecipeBook();

      TileEntity tile_entity = world.getTileEntity(x, y, z);
      if(tile_entity instanceof TileEntityFridge) {
         return new GuiFridge(player.inventory, (TileEntityFridge)tile_entity);
      } else if(tile_entity instanceof TileEntityFreezer) {
         return new GuiFreezer(player.inventory, (TileEntityFreezer)tile_entity);
      } else if(tile_entity instanceof TileEntityCabinet) {
         return new GuiCabinet(player.inventory, (TileEntityCabinet)tile_entity);
      } else if(tile_entity instanceof TileEntityBedsideCabinet) {
         return new GuiBedsideCabinet(player.inventory, (TileEntityBedsideCabinet)tile_entity);
      } else if(tile_entity instanceof TileEntityOven) {
         return new GuiOven(player.inventory, (TileEntityOven)tile_entity);
      } else if(tile_entity instanceof TileEntityMailBox && id == 0) {
         return new GuiMailBox(player.inventory, (TileEntityMailBox)tile_entity);
      } else if(tile_entity instanceof TileEntityComputer) {
         return new GuiComputer(player.inventory, (TileEntityComputer)tile_entity);
      } else if(tile_entity instanceof TileEntityPrinter) {
         return new GuiPrinter(player.inventory, (TileEntityPrinter)tile_entity);
      } else if(tile_entity instanceof TileEntityBin) {
         return new GuiBin(player.inventory, (TileEntityBin)tile_entity, x, y, z);
      } else if(tile_entity instanceof TileEntityWallCabinet) {
         return new GuiWallCabinet(player.inventory, (TileEntityWallCabinet)tile_entity);
      } else if(tile_entity instanceof TileEntityMicrowave) {
         return new GuiMicrowave(player.inventory, (TileEntityMicrowave)tile_entity);
      } else if(tile_entity instanceof TileEntityWashingMachine) {
         return new GuiWashingMachine(player.inventory, (TileEntityWashingMachine)tile_entity);
      } else if(tile_entity instanceof TileEntityDishwasher) {
         return new GuiDishwasher(player.inventory, (TileEntityDishwasher)tile_entity);
      } else if(tile_entity instanceof TileEntityCabinetKitchen) {
         return new GuiKitchenCabinet(player.inventory, (TileEntityCabinetKitchen)tile_entity);
      } else {
         ItemStack mail = null;
         if(player.getCurrentEquippedItem() != null) {
            mail = player.getCurrentEquippedItem();
         }

         return id == 5?new GuiEnvelope(player.inventory, ItemEnvelope.getInv(player), player, mail):(id == 6?new GuiEnvelope(player.inventory, ItemEnvelopeSigned.getInv(player), player, mail):(id == 7?new GuiPackage(player.inventory, ItemPackage.getInv(player), player, mail):(id == 8?new GuiPackage(player.inventory, ItemPackageSigned.getInv(player), player, mail):(id == 9?new GuiPresent(player.inventory, ItemPresent.getInv(player), player, mail):(id == 10?new GuiRecipeBook():null)))));
      }
   }

   private static ItemStack findMailStack(EntityPlayer player, net.minecraft.item.Item item)
   {
      if (player == null || item == null)
         return null;
      ItemStack held = player.getCurrentEquippedItem();
      if (held != null && held.getItem() == item)
         return held;
      for (ItemStack stack : player.inventory.mainInventory)
         if (stack != null && stack.getItem() == item)
            return stack;
      return null;
   }
}
