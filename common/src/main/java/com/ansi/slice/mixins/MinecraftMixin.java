package com.ansi.slice.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import com.ansi.slice.handlers.RadialMenuHandler;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

@Mixin(Minecraft.class)
public class MinecraftMixin {

    @WrapOperation(
        method = "handleKeybinds",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;consumeClick()Z")
    )

    private boolean slice$swapHoveredSlotWithOffhand(KeyMapping mapping, Operation<Boolean> original) {
        Minecraft self = (Minecraft) (Object) this;
        if (!RadialMenuHandler.isMenuOpen || mapping != self.options.keySwapOffhand) {
            return original.call(mapping);
        }

        while (original.call(mapping)) RadialMenuHandler.handleOffhandSwap();
        return false;
    }
}
