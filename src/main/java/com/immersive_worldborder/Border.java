package com.immersive_worldborder;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.border.WorldBorder;

/** What lies beyond the world border. A block that the border runs through is still inside, as it is for the game. */
public final class Border {

    private Border() {
    }

    public static boolean isBeyond(Level level, BlockPos pos) {
        return !level.getWorldBorder().isWithinBounds(pos);
    }

    /**
     * The whole chunk is beyond the border. (WorldBorder.isWithinBounds(ChunkPos) leaves out the last row of blocks: a
     * chunk that is inside only with that row would be beyond.)
     */
    public static boolean isBeyond(Level level, ChunkPos chunk) {
        WorldBorder border = level.getWorldBorder();
        return chunk.getMaxBlockX() + 1 <= border.getMinX() || chunk.getMinBlockX() >= border.getMaxX()
                || chunk.getMaxBlockZ() + 1 <= border.getMinZ() || chunk.getMinBlockZ() >= border.getMaxZ();
    }
}
