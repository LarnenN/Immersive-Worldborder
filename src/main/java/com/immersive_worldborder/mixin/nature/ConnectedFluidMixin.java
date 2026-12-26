package com.immersive_worldborder.mixin.nature;

import com.immersive_nature.fluids.ConnectedFluid;
import com.immersive_worldborder.Border;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Water that is pushed aside (rain on a lake, a bucket, a block put into it) finds no room beyond the border: it would be lost there. */
@Mixin(value = ConnectedFluid.class, remap = false)
public abstract class ConnectedFluidMixin {

    @Redirect(method = "search", require = 0, at = @At(value = "INVOKE", remap = true,
            target = "Lnet/minecraft/world/level/LevelAccessor;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"))
    private BlockState worldborder$wall(LevelAccessor level, BlockPos pos) {
        return level instanceof ServerLevel server && Border.isBeyond(server, pos) ? Blocks.BARRIER.defaultBlockState() : level.getBlockState(pos);
    }
}
