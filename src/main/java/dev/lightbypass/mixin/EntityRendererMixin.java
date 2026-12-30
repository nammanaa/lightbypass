package dev.lightbypass.mixin;

import dev.lightbypass.LightState;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {
    @Inject(method = "getBlockLight", at = @At("RETURN"), cancellable = true)
    private void lightbypass$raiseEntityLight(Entity entity, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        int level = LightState.levelAt(pos.getY());
        if (level > cir.getReturnValueI()) cir.setReturnValue(level);
    }
}
