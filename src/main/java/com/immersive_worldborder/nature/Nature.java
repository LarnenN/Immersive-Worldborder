package com.immersive_worldborder.nature;

import com.immersive_nature.configs.CommonConfigs;
import com.immersive_nature.util.NatureSaves;
import com.immersive_worldborder.Border;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

/**
 * Immersive Nature at the world border: beyond it nature stands still. Nothing grows, flows, snows, chars or gets
 * trampled there, and nothing that nature does inside reaches over the border. Mobs, redstone and commands change
 * blocks there as always; furnaces, campfires and other block entities stand still there in the game itself. What waits
 * (flowing water, falling snow) goes on when the border has moved past it.
 * <p>
 * Used only by the mixins in mixin.nature, which are applied only when Immersive Nature is installed.
 */
public final class Nature {
    public static final String MOD_ID = "immersive_nature";

    /** How many ticks a flow or a fall beyond the border waits before it looks again where the border is. */
    public static final int WAIT_TICKS = 100;

    /**
     * More than 0 while the game finishes a new chunk (fences connect, water starts to flow): it does so beyond the border
     * too. Counted, because finishing one chunk can load and finish another.
     */
    public static int finishingChunks;

    private Nature() {
    }

    /** Nature wants to change a block beyond the border. */
    public static boolean reachesBeyond(Level level, BlockPos pos) {
        return level instanceof ServerLevel && ((NatureSaves.World) level).immersiveNature$nature() > 0 && finishingChunks == 0
                && Border.isBeyond(level, pos);
    }

    /** Water and lava are finite and flow by the rules of Immersive Nature. */
    public static boolean movesFluids() {
        return CommonConfigs.FiniteFluids.enableMod;
    }

    /** Its scheduled ticks are nature: a block of Immersive Nature, or snow, which falls there. */
    public static boolean owns(Block block) {
        return block == Blocks.SNOW || BuiltInRegistries.BLOCK.getKey(block).getNamespace().equals(MOD_ID);
    }
}
