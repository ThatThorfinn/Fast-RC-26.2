package com.rightclickmod.mixin.client;

import com.rightclickmod.config.RightClickConfig;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class FastRightClickMixin {
    @Shadow private int rightClickDelay;

    @Inject(method = "tick", at = @At("HEAD"))
    private void rightClickMod$onTick(CallbackInfo ci) {
        RightClickConfig cfg = RightClickConfig.INSTANCE;
        if (!cfg.enableFastRightClick) return;
        Minecraft mc = (Minecraft) (Object) this;
        if (mc.player == null || mc.gameMode == null) return;
        if (!cfg.workInScreens && mc.gui.screen() != null) return;
        if (!mc.options.keyUse.isDown()) return;
        int delay = Math.max(1, cfg.clickDelayTicks);
        int cap = Math.max(0, delay - 1);
        if (this.rightClickDelay > cap) this.rightClickDelay = cap;
    }
}
