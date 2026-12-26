package com.immersive_worldborder.mixin.nature;

import com.immersive_nature.data.block_growths.BlockGrowthHandler;
import com.immersive_nature.data.block_growths.TickSource;
import com.immersive_worldborder.Border;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Moss, frost, leaf piles, plants, soot...: nothing grows from a block beyond the border, and lightning changes nothing there. */
@Mixin(value = BlockGrowthHandler.class, remap = false)
public abstract class BlockGrowthHandlerMixin {

    @Inject(method = "onRandomTick", require = 0, at = @At("HEAD"), cancellable = true)
    private static void worldborder$noGrowth(ServerLevel level, BlockPos pos, BlockState state, CallbackInfo ci) {
        if (Border.isBeyond(level, pos)) ci.cancel();
    }

    /** Rain, snow, sun and lightning on the topmost block. */
    @Inject(method = "tickBlock", require = 0, at = @At("HEAD"), cancellable = true)
    private static void worldborder$noGrowth(TickSource source, BlockState state, ServerLevel level, BlockPos pos, CallbackInfo ci) {
        if (Border.isBeyond(level, pos)) ci.cancel();
    }
}
