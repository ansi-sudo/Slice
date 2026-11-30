package com.ansi.slice.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.ansi.slice.handlers.RadialMenuHandler;
import com.ansi.slice.Constants;
import com.ansi.slice.KeyBindings;

import net.minecraft.client.KeyMapping;

@Mixin(KeyMapping.class)
public class KeyMappingMixin {

    @Shadow private int clickCount;


    @Inject(method = "consumeClick", at = @At("HEAD"), cancellable = true)
    private void preventConsumeClick(CallbackInfoReturnable<Boolean> cir) {
        if (!RadialMenuHandler.isMenuOpen) return;

        KeyMapping self = (KeyMapping) (Object) this;
        if (self == KeyBindings.CLICK_TO_SELECT || self == Constants.MINECRAFT.options.keySwapOffhand) return;

        clickCount = 0;
        cir.setReturnValue(false);
    }

    @Inject(method = "isDown", at = @At("HEAD"), cancellable = true)
    private void preventIsDown(CallbackInfoReturnable<Boolean> cir) {
        if (!RadialMenuHandler.isMenuOpen) return;

        KeyMapping self = (KeyMapping) (Object) this;
        var options = Constants.MINECRAFT.options;

        boolean isBlocked = self == options.keyAttack
            || self == options.keyUse
            || self == options.keyInventory
            || self == options.keySwapOffhand
            || self == options.keyPickItem;

        if (isBlocked) cir.setReturnValue(false);
    }
}
