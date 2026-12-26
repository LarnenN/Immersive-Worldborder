package com.immersive_worldborder.mixin.nature;

import com.immersive_nature.snow.SnowRules;
import com.immersive_worldborder.Border;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** No snow falls or melts in a chunk beyond the border. */
@Mixin(value = SnowRules.class, remap = false)
public abstract class SnowRulesMixin {

    @Inject(method = "weatherTick", require = 0, at = @At("HEAD"), cancellable = true)
    private static void worldborder$noSnow(ServerLevel level, LevelChunk chunk, CallbackInfo ci) {
        if (Border.isBeyond(level, chunk.getPos())) ci.cancel();
    }
}
