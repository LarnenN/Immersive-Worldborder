package com.immersive_worldborder.mixin.nature;

import com.immersive_nature.events.ModEvents;
import com.immersive_worldborder.Border;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Fire beyond the border burns as in the game: no charred wood, no ash, no more fire from leaf piles and glowing logs. */
@Mixin(value = ModEvents.class, remap = false)
public abstract class ModEventsMixin {

    @Inject(method = {"charInsteadOfFire", "leftByFire"}, require = 0, at = @At("HEAD"), cancellable = true)
    private static void worldborder$burnsAway(ServerLevel level, BlockPos pos, BlockState burnt, CallbackInfoReturnable<BlockState> cir) {
        if (Border.isBeyond(level, pos)) cir.setReturnValue(null);
    }

    @Inject(method = "afterBurn", require = 0, at = @At("HEAD"), cancellable = true)
    private static void worldborder$nothingMore(ServerLevel level, BlockPos pos, BlockState oldState, BlockState newState, CallbackInfo ci) {
        if (Border.isBeyond(level, pos)) ci.cancel();
    }

    /** Leaf piles and glowing logs right at the border throw no fire over it. */
    @Inject(method = "tryPlaceFire", require = 0, at = @At("HEAD"), cancellable = true)
    private static void worldborder$notOver(ServerLevel level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (Border.isBeyond(level, pos)) cir.setReturnValue(false);
    }
}
