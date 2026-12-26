package com.immersive_worldborder;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

/** Immersive Worldborder: the start of the mod, everything is registered from here. */
@Mod(ImmersiveWorldborder.MOD_ID)
public class ImmersiveWorldborder {

    public static final String MOD_ID = "immersive_worldborder";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ImmersiveWorldborder() {
        LOGGER.info("Immersive Worldborder is loaded");
    }
}
