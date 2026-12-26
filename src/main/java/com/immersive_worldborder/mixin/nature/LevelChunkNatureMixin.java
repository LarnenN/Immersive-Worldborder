package com.immersive_worldborder.mixin.nature;

import com.immersive_worldborder.nature.Nature;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** The last step of making a chunk is done beyond the border as well: it is not done again when the border moves. */
@Mixin(LevelChunk.class)
public abstract class LevelChunkNatureMixin {

    @Inject(method = "postProcessGeneration", at = @At("HEAD"))
    private void worldborder$finishing(CallbackInfo ci) {
        Nature.finishingChunks++;
    }

    @Inject(method = "postProcessGeneration", at = @At("RETURN"))
    private void worldborder$finished(CallbackInfo ci) {
        Nature.finishingChunks--;
    }
}
