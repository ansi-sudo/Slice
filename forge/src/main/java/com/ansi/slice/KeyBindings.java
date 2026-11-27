package com.ansi.slice;

import java.util.Objects;

import javax.annotation.Nonnull;


import com.ansi.slice.handlers.RadialMenuHandler;
import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Constants.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class KeyBindings {

    public static boolean canHandleKeyBind = false;

    @Nonnull
    public static final KeyMapping.Category CATEGORY_OBJECT = new KeyMapping.Category(
        Objects.requireNonNull(Identifier.fromNamespaceAndPath("slice", "radial_menu"))
    );

    @Nonnull
    public static final KeyMapping OPEN_RADIAL_MENU = new KeyMapping(
        "key.slice.open_radial_menu",
        KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYBOARD.getOrCreate(InputConstants.KEY_R),
        CATEGORY_OBJECT,
        0
    );

    @Nonnull
    public static final KeyMapping CLICK_TO_SELECT = new KeyMapping(
        "key.slice.click_to_select",
        KeyConflictContext.GUI,
        InputConstants.Type.MOUSE.getOrCreate(InputConstants.MOUSE_BUTTON_LEFT),
        CATEGORY_OBJECT,
        0
    );

    @Nonnull
    public static final KeyMapping SWAP_TO_OFFHAND = new KeyMapping(
        "key.slice.swap_to_offhand",
        KeyConflictContext.GUI,
        InputConstants.Type.KEYBOARD.getOrCreate(InputConstants.KEY_F),
        CATEGORY_OBJECT,
        0
    );

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        if(!canHandleKeyBind) return;

        if (OPEN_RADIAL_MENU.getKey().getType() == InputConstants.Type.KEYBOARD && event.getKey() == OPEN_RADIAL_MENU.getKey().getValue()) {

            if (event.getAction() == InputConstants.PRESS) {
                RadialMenuHandler.handleOpenMenuKeyBehaviour(true);
            }

            else if (event.getAction() == InputConstants.RELEASE) {
                RadialMenuHandler.handleOpenMenuKeyBehaviour(false);
            }
        }

        if (SWAP_TO_OFFHAND.getKey().getType() == InputConstants.Type.KEYBOARD && event.getKey() == SWAP_TO_OFFHAND.getKey().getValue() && event.getAction() == InputConstants.PRESS) {
            RadialMenuHandler.handleOffhandSwap();
        }
    }

    @SubscribeEvent
    public static boolean onMouseInput(InputEvent.MouseButton.Pre event) {
        if(!canHandleKeyBind) return false;

        if (OPEN_RADIAL_MENU.getKey().getType() == InputConstants.Type.MOUSE && event.getButton() == OPEN_RADIAL_MENU.getKey().getValue()) {

            if (event.getAction() == InputConstants.PRESS) {
                RadialMenuHandler.handleOpenMenuKeyBehaviour(true);
                return true;
            }

            else if (event.getAction() == InputConstants.RELEASE) {
                RadialMenuHandler.handleOpenMenuKeyBehaviour(false);
                return true;
            }
        }

        if (event.getButton() == CLICK_TO_SELECT.getKey().getValue() && RadialMenuHandler.isMenuOpen) {
            if (event.getAction() == InputConstants.PRESS) {
                if (GlobalConfig.CLICK_TO_SELECT) {RadialMenuHandler.handleClickToSelect();}

                return true;
            }

            else if (event.getAction() == InputConstants.RELEASE) {
                if (GlobalConfig.CLICK_TO_SELECT) {RadialMenuHandler.handleClickToSelect();}

                return true;
            }
        }

        return false;
    }

    @SubscribeEvent
    public static boolean onMouseInput(InputEvent.MouseScrollingEvent event) {
        if(!canHandleKeyBind) return false;

        if (GlobalConfig.DISABLE_HOTBAR_SCROLLING) {
            return true;
        }

        return false;
    }
}
