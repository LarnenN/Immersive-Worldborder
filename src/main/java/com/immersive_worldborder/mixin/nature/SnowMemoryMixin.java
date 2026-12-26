package com.immersive_worldborder.mixin.nature;

import com.immersive_nature.snow.memory.ChunkSnow;
import com.immersive_nature.snow.memory.SnowMemory;
import com.immersive_worldborder.Border;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * The snow memory: chunks beyond the border are not brought to the snow of the world (they get it when the border has
 * moved past them), and their snow, which stands still, doesn't count for how much lies around the players.
 */
@Mixin(value = SnowMemory.class, remap = false)
public abstract class SnowMemoryMixin {

    @Inject(method = "onLiveChunk", require = 0, at = @At("HEAD"), cancellable = true)
    private static void worldborder$notLive(ServerLevel level, LevelChunk chunk, CallbackInfo ci) {
        if (Border.isBeyond(level, chunk.getPos())) ci.cancel();
    }

    @Inject(method = "sync", require = 0, at = @At("HEAD"), cancellable = true)
    private void worldborder$later(ServerLevel level, LevelChunk chunk, ChunkSnow data, CallbackInfo ci) {
        if (Border.isBeyond(level, chunk.getPos())) ci.cancel();
    }

    /** A column beyond the border in a chunk that the border runs through: as one that can't hold snow. */
    @Inject(method = "snowColumn", require = 0, at = @At("HEAD"), cancellable = true)
    private static void worldborder$noColumn(ServerLevel level, int x, int z, BlockPos.MutableBlockPos p, CallbackInfoReturnable<Integer> cir) {
        if (Border.isBeyond(level, p.set(x, 0, z))) cir.setReturnValue(-1);
    }
}
