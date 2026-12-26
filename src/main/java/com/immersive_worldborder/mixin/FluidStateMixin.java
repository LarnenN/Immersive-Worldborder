package com.immersive_worldborder.mixin;

import com.immersive_worldborder.Border;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** And for water and lava (lava sets fire to what is around it). */
@Mixin(value = FluidState.class, priority = 900)
public abstract class FluidStateMixin {

    @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
    private void worldborder$standStill(Level level, BlockPos pos, RandomSource random, CallbackInfo ci) {
        if (Border.isBeyond(level, pos)) ci.cancel();
    }
}
