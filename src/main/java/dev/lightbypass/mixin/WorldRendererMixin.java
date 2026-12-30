package dev.lightbypass.mixin;

import dev.lightbypass.LightState;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Vanilla terrain, fluids, block entities and particles. */
@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
    @Inject(
        method = "getLightmapCoordinates(Lnet/minecraft/client/render/WorldRenderer$BrightnessGetter;Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;)I",
        at = @At("RETURN"),
        cancellable = true
    )
    private static void lightbypass$raiseLight(WorldRenderer.BrightnessGetter getter, BlockRenderView world, BlockState state, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        int level = LightState.levelAt(pos.getY());
        if (level == 0) return;

        int light = cir.getReturnValueI();
        int block = Math.max(LightmapTextureManager.getBlockLightCoordinates(light), level);
        int sky = LightmapTextureManager.getSkyLightCoordinates(light);
        cir.setReturnValue(LightmapTextureManager.pack(block, sky));
    }
}
