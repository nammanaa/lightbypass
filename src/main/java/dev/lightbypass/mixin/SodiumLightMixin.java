package dev.lightbypass.mixin;

import dev.lightbypass.LightState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Sodium has its own light cache. The low 4 bits of the packed word hold block light. */
@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.model.light.data.LightDataAccess", remap = false)
public abstract class SodiumLightMixin {
    @Inject(method = "compute(III)I", at = @At("RETURN"), cancellable = true, remap = false)
    private void lightbypass$raiseLight(int x, int y, int z, CallbackInfoReturnable<Integer> cir) {
        int level = LightState.levelAt(y);
        int word = cir.getReturnValueI();
        if (level > (word & 0xF)) cir.setReturnValue((word & ~0xF) | level);
    }
}
