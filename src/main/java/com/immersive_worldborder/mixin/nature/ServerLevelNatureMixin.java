package com.immersive_worldborder.mixin.nature;

import com.immersive_worldborder.Border;
import com.immersive_worldborder.nature.Nature;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.LongPredicate;

/** The scheduled ticks of nature beyond the border wait: they come when the border has moved past them. */
@Mixin(ServerLevel.class)
public abstract class ServerLevelNatureMixin {

    /** Water and lava of a whole chunk stay in the queue of the chunk, as far away from players: that costs nothing. */
    @ModifyArg(method = "<init>", index = 0, at = @At(value = "INVOKE", ordinal = 1, // the first queue is that of the blocks
            target = "Lnet/minecraft/world/ticks/LevelTicks;<init>(Ljava/util/function/LongPredicate;Ljava/util/function/Supplier;)V"))
    private LongPredicate worldborder$holdFluids(LongPredicate ticks) {
        ServerLevel level = (ServerLevel) (Object) this;
        return chunk -> ticks.test(chunk) && !(Nature.movesFluids() && Border.isBeyond(level, new ChunkPos(chunk)));
    }

    /** Leaf piles, sand, snow... that would fall now. */
    @Inject(method = "tickBlock", at = @At("HEAD"), cancellable = true)
    private void worldborder$holdBlock(BlockPos pos, Block block, CallbackInfo ci) {
        ServerLevel level = (ServerLevel) (Object) this;
        if (Border.isBeyond(level, pos) && Nature.owns(block)) {
            level.scheduleTick(pos, block, Nature.WAIT_TICKS);
            ci.cancel();
        }
    }
}
