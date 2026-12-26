package com.immersive_worldborder.mixin.nature;

import com.immersive_worldborder.nature.Nature;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Whatever nature does (also inside, right at the border): it changes no block beyond the border. */
@Mixin(Level.class)
public abstract class LevelNatureMixin {

    @Inject(method = "setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z", at = @At("HEAD"), cancellable = true)
    private void worldborder$keepBlock(BlockPos pos, BlockState state, int flags, int recursionLeft, CallbackInfoReturnable<Boolean> cir) {
        if (Nature.reachesBeyond((Level) (Object) this, pos)) cir.setReturnValue(false);
    }

    /** (it would drop its items each time and still be there) */
    @Inject(method = "destroyBlock(Lnet/minecraft/core/BlockPos;ZLnet/minecraft/world/entity/Entity;I)Z", at = @At("HEAD"), cancellable = true)
    private void worldborder$keepWhole(BlockPos pos, boolean drop, @Nullable Entity entity, int recursionLeft, CallbackInfoReturnable<Boolean> cir) {
        if (Nature.reachesBeyond((Level) (Object) this, pos)) cir.setReturnValue(false);
    }
}
