package com.immersive_worldborder.mixin.nature;

import com.immersive_worldborder.Border;
import com.immersive_worldborder.nature.Nature;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Water and lava beyond the border, in chunks that the border runs through and in chunks that are just being made: they wait. */
@Mixin(FluidState.class)
public abstract class FluidStateNatureMixin {

    @Shadow
    public abstract Fluid getType();

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void worldborder$hold(Level level, BlockPos pos, CallbackInfo ci) {
        if (level instanceof ServerLevel && Border.isBeyond(level, pos) && Nature.movesFluids()) {
            level.scheduleTick(pos.immutable(), getType(), Nature.WAIT_TICKS);
            ci.cancel();
        }
    }
}
