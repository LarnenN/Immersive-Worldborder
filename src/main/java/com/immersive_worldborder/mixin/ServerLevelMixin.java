package com.immersive_worldborder.mixin;

import com.immersive_worldborder.Border;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** No random ticks in a chunk beyond the border (thunder stays): the game does not even pick blocks there. */
@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {

    @ModifyVariable(method = "tickChunk", at = @At("HEAD"), argsOnly = true)
    private int worldborder$noRandomTicks(int randomTickSpeed, LevelChunk chunk) {
        return Border.isBeyond((ServerLevel) (Object) this, chunk.getPos()) ? 0 : randomTickSpeed;
    }
}
