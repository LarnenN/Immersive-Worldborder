package com.immersive_worldborder.mixin.nature;

import com.immersive_nature.fluids.FFFluidUtils;
import com.immersive_worldborder.Border;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** A bucket or a pump at the border takes no water from beyond it. */
@Mixin(value = FFFluidUtils.class, remap = false)
public abstract class FFFluidUtilsMixin {

    @Redirect(require = 0,
            method = "collectConnectedFluidAmountAndRemoveAction(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;IILnet/minecraft/world/level/material/FlowingFluid;I)Lit/unimi/dsi/fastutil/Pair;",
            at = @At(value = "INVOKE", remap = true,
                    target = "Lnet/minecraft/world/level/LevelAccessor;getFluidState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/material/FluidState;"))
    private static FluidState worldborder$nothingBeyond(LevelAccessor level, BlockPos pos) {
        return level instanceof ServerLevel server && Border.isBeyond(server, pos) ? Fluids.EMPTY.defaultFluidState() : level.getFluidState(pos);
    }
}
