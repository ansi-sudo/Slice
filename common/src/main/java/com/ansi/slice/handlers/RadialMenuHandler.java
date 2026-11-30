package com.ansi.slice.handlers;

import com.ansi.slice.GlobalConfig;
import com.ansi.slice.platform.Services;
import com.ansi.slice.Constants;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;

public class RadialMenuHandler {
    public static boolean isMenuOpen = false;

    public static int hoveredSlot = 0;
    public static int selectedSlot = 0;

    public static boolean canHandleKeyBind = false;

    public static void openMenu() {
        isMenuOpen = true;
        Constants.MINECRAFT.mouseHandler.releaseMouse();

        Services.PLATFORM.renderMenu();
    }

    public static void closeMenu() {
        isMenuOpen = false;
        discardQueuedClicks();
        Constants.MINECRAFT.mouseHandler.grabMouse();

        Services.PLATFORM.derenderMenu();
    }

    public static void centerCursor() {
        Services.PLATFORM.centerCursor();
    }

    private static void discardQueuedClicks() {
        for (KeyMapping mapping : Constants.MINECRAFT.options.keyMappings) {
            while (mapping.consumeClick()) {}
        }
    }

    public static void handleOffhandSwap() {
        LocalPlayer player = Constants.MINECRAFT.player;
        MultiPlayerGameMode gameMode = Constants.MINECRAFT.gameMode;

        if (!isMenuOpen || player == null || gameMode == null || player.isSpectator()) return;
        if (hoveredSlot < 0 || hoveredSlot >= Inventory.getSelectionSize()) return;
        if (player.containerMenu != player.inventoryMenu) return;

        gameMode.handleContainerInput(
            player.inventoryMenu.containerId,
            InventoryMenu.USE_ROW_SLOT_START + hoveredSlot,
            Inventory.SLOT_OFFHAND,
            ContainerInput.SWAP,
            player
        );
    }

    public static void handleOpenMenuKeyBehaviour(boolean isPressed) {
        if(!canHandleKeyBind) return;

        if (GlobalConfig.TOGGLE_KEYBIND) {
            // Toggle
            if (isPressed && !isMenuOpen) {
                openMenu();
            }else if (isPressed && isMenuOpen) {

                if (!GlobalConfig.CLICK_TO_SELECT) handleSlotSelecting(hoveredSlot);

                closeMenu();
            }


        }else {
            //Hold
            if (isPressed && !isMenuOpen) {
                openMenu();
            }else if (!isPressed && isMenuOpen) {
                if (selectedSlot != hoveredSlot && !GlobalConfig.CLICK_TO_SELECT) { handleSlotSelecting(hoveredSlot); }

                closeMenu();
            }
        }
    }

    public static void handleClickToSelect() {
        handleSlotSelecting(hoveredSlot);
    }

    private static void handleSlotSelecting(int index) {
        selectSlot(index);

        if (GlobalConfig.CLOSE_ON_SELECT && isMenuOpen) { closeMenu(); }
        if (GlobalConfig.RECENTER_ON_SELECT && isMenuOpen) { centerCursor(); }
    }

    private static void selectSlot(int index) {
    	if (index == selectedSlot) return;
        if (index < 0 || index > Inventory.getSelectionSize()-1 || Constants.MINECRAFT.player == null) return;

        Services.PLATFORM.setSelectedSlot(index);
        selectedSlot = index;
    }

}
