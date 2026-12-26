package com.immersive_worldborder.mixin;

import com.immersive_worldborder.Border;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** The same for the blocks beyond the border in the chunks that the border runs through. (Before other mods: priority.) */
@Mixin(value = BlockBehaviour.BlockStateBase.class, priority = 900)
public abstract class BlockStateMixin {

    @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
    private void worldborder$standStill(ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci) {
        if (Border.isBeyond(level, pos)) ci.cancel();
    }
}
