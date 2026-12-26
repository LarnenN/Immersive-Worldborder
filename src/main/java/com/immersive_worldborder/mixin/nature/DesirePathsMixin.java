package com.immersive_worldborder.mixin.nature;

import com.immersive_nature.desirepaths.DesirePaths;
import com.immersive_worldborder.Border;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Mobs beyond the border wear down no paths. */
@Mixin(value = DesirePaths.class, remap = false)
public abstract class DesirePathsMixin {

    @Inject(method = "wearDown", require = 0, at = @At("HEAD"), cancellable = true)
    private static void worldborder$noPaths(LivingEntity entity, CallbackInfo ci) {
        if (Border.isBeyond(entity.level(), entity.blockPosition())) ci.cancel();
    }
}
