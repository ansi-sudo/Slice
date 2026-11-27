package com.ansi.slice;

import java.util.Objects;

import org.jetbrains.annotations.NotNull;

import com.ansi.slice.handlers.RadialMenuHandler;
import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class KeyBindings {

    @NotNull
    public static final KeyMapping.Category CATEGORY_OBJECT = new KeyMapping.Category(
        Objects.requireNonNull(Identifier.fromNamespaceAndPath("slice", "radial_menu"))
    );

    public static boolean OPEN_RADIAL_MENU_Privious_State = false;
    public static boolean CLICK_TO_SELECT_Privious_State = false;
    public static boolean SWAP_TO_OFFHAND_Privious_State = false;

    @NotNull
    public static final KeyMapping OPEN_RADIAL_MENU = new KeyMapping(
        "key.slice.open_radial_menu",
        InputConstants.Type.KEYBOARD,
        InputConstants.KEY_R,
        CATEGORY_OBJECT,
        0
    );

    @NotNull
    public static final KeyMapping CLICK_TO_SELECT = new KeyMapping(
        "key.slice.click_to_select",
        InputConstants.Type.MOUSE,
        InputConstants.MOUSE_BUTTON_LEFT,
        CATEGORY_OBJECT,
        0
    );

    @NotNull
    public static final KeyMapping SWAP_TO_OFFHAND = new KeyMapping(
        "key.slice.swap_to_offhand",
        InputConstants.Type.KEYBOARD,
        InputConstants.KEY_F,
        CATEGORY_OBJECT,
        0
    );

    public static void handleOpenRadialMenu() {
	   	boolean isKeyDown = OPEN_RADIAL_MENU.isDown();

	    if (OPEN_RADIAL_MENU_Privious_State == isKeyDown) return;

	    if (isKeyDown) {
	        RadialMenuHandler.handleOpenMenuKeyBehaviour(true);
	    } else if (!isKeyDown) {
	        RadialMenuHandler.handleOpenMenuKeyBehaviour(false);
	    }
	    OPEN_RADIAL_MENU_Privious_State = isKeyDown;
    }

    public static void handleClickToSelect() {
   		if (!RadialMenuHandler.isMenuOpen) return;

    	boolean isKeyDown = CLICK_TO_SELECT.isDown();

	    if (CLICK_TO_SELECT_Privious_State == isKeyDown) return;
	    if (isKeyDown) RadialMenuHandler.handleClickToSelect();

	    CLICK_TO_SELECT_Privious_State = isKeyDown;
    }

    public static void handleSwapToOffhand() {
        if (!RadialMenuHandler.isMenuOpen) {
            SWAP_TO_OFFHAND_Privious_State = false;
            return;
        }

        boolean isKeyDown = InputConstants.isKeyDown(InputConstants.KEY_F
        );

        if (SWAP_TO_OFFHAND_Privious_State == isKeyDown) return;
        if (isKeyDown) RadialMenuHandler.handleOffhandSwap();

        SWAP_TO_OFFHAND_Privious_State = isKeyDown;
    }

}
