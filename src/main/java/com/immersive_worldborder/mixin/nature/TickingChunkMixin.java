package com.immersive_worldborder.mixin.nature;

import com.immersive_nature.util.TickingChunk;
import com.immersive_worldborder.Border;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Water evens out over long distances, up to the border as up to the edge of the loaded chunks. */
@Mixin(value = TickingChunk.class, remap = false)
public abstract class TickingChunkMixin {

    @Inject(method = "loadedAround", require = 0, at = @At("HEAD"), cancellable = true)
    private static void worldborder$edge(Level level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (Border.isBeyond(level, pos)) cir.setReturnValue(false);
    }
}
