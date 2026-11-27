package com.ansi.slice.platform;

import org.lwjgl.sdl.SDLMouse;
import java.lang.reflect.Field;


import com.mojang.blaze3d.platform.Window;
import com.ansi.slice.Constants;
import com.ansi.slice.SliceClient;
import com.ansi.slice.platform.services.IPlatformHelper;

public class NeoForgePlatformHelper implements IPlatformHelper {

    private static Field windowHandleField = null;

    @Override
    public void setSelectedSlot(int index) {
        Constants.MINECRAFT.player.getInventory().selected = index;
    }

    @Override
    public void renderMenu() {
        if (!SliceClient.renderer.isRendering) {
            SliceClient.renderer.isRendering = true;
            SliceClient.renderer.hasRenderedOnce = false;
            SliceClient.renderer.onMenuOpen();
        }
    }

    @Override
    public void derenderMenu() {
        if (SliceClient.renderer.isRendering) {
            SliceClient.renderer.isRendering = false;
            SliceClient.renderer.hasRenderedOnce = false;
            SliceClient.renderer.onMenuClose();
            SliceClient.renderer.helper.clearCache();
        }
    }



    @Override
    public void centerCursor() {
        Window window = Constants.MINECRAFT.getWindow();

        double centerX = window.getScreenWidth() / 2.0;
        double centerY = window.getScreenHeight() / 2.0;

        try {
            if (windowHandleField == null) {
                windowHandleField = Window.class.getDeclaredField("handle");
                windowHandleField.setAccessible(true);
            }

            long windowHandle = windowHandleField.getLong(window);
            SDLMouse.SDL_WarpMouseInWindow(windowHandle, (float) centerX, (float) centerY);
        } catch (Exception e) {
            Constants.LOG.error("Failed to center cursor", e);
        }
    }
}
