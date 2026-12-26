package com.immersive_worldborder.mixin.nature;

import com.immersive_nature.fluids.FFSearch;
import com.immersive_worldborder.Border;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** The border is a wall for flowing water and lava: they don't run out through it, and they find no slope behind it. */
@Mixin(value = FFSearch.class, remap = false)
public abstract class FFSearchMixin {

    @Redirect(method = "state", require = 0, at = @At(value = "INVOKE", remap = true,
            target = "Lnet/minecraft/world/level/Level;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"))
    private BlockState worldborder$wall(Level level, BlockPos pos) {
        return Border.isBeyond(level, pos) ? Blocks.BARRIER.defaultBlockState() : level.getBlockState(pos);
    }
}
