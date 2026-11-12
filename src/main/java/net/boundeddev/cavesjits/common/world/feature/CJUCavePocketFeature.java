package net.boundeddev.cavesjits.common.world.feature;

import com.mojang.serialization.Codec;
import net.boundeddev.cavesjits.common.world.feature.configurations.CJUCavePocketConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class CJUCavePocketFeature extends Feature<CJUCavePocketConfiguration> {

    private static final int[][] BLOCKS = {
            {0, 0, 1, 0}, {0, 0, 2, 0}, {1, 0, 0, 0}, {1, 0, 1, 0}, {1, 0, 2, 0}, {1, 0, 3, 0}, {1, 0, 4, 0},
            {2, 0, 0, 0}, {2, 0, 1, 0}, {2, 0, 2, 0}, {2, 0, 3, 0}, {3, 0, 0, 0}, {3, 0, 1, 0}, {3, 0, 2, 0},
            {3, 0, 3, 0}, {3, 0, 4, 0}, {4, 0, 1, 0}, {4, 0, 2, 0}, {4, 0, 3, 0}, {0, 1, 1, 0}, {1, 1, 1, 0},
            {1, 1, 2, 0}, {1, 1, 3, 0}, {2, 1, 1, 0}, {2, 1, 3, 0}, {2, 1, 4, 0}, {3, 1, 0, 0}, {3, 1, 1, 0},
            {3, 1, 2, 0}, {3, 1, 3, 0}, {3, 1, 4, 0}, {4, 1, 1, 0}, {1, 2, 1, 0}, {1, 2, 2, 0}, {1, 2, 3, 0},
            {2, 2, 1, 0}, {2, 2, 3, 0}, {3, 2, 1, 0}, {3, 2, 2, 0}, {1, 3, 1, 0}, {2, 3, 3, 1}, {1, 4, 1, 1},
            {0, 0, 0, 2}, {0, 0, 3, 2}, {0, 0, 4, 2}, {2, 0, 4, 2}, {4, 0, 0, 2}, {4, 0, 4, 2}, {0, 1, 0, 2},
            {0, 1, 2, 2}, {0, 1, 3, 2}, {0, 1, 4, 2}, {1, 1, 0, 2}, {1, 1, 4, 2}, {2, 1, 0, 2}, {2, 1, 2, 3},
            {4, 1, 0, 2}, {4, 1, 2, 2}, {4, 1, 3, 2}, {4, 1, 4, 2}, {0, 2, 0, 2}, {0, 2, 1, 2}, {0, 2, 2, 2},
            {0, 2, 3, 2}, {0, 2, 4, 2}, {1, 2, 0, 2}, {1, 2, 4, 2}, {2, 2, 0, 2}, {2, 2, 2, 3}, {2, 2, 4, 2},
            {3, 2, 0, 2}, {3, 2, 3, 2}, {3, 2, 4, 2}, {4, 2, 0, 2}, {4, 2, 1, 2}, {4, 2, 2, 2}, {4, 2, 3, 2},
            {4, 2, 4, 2}, {0, 3, 0, 2}, {0, 3, 1, 2}, {0, 3, 2, 2}, {0, 3, 3, 2}, {0, 3, 4, 2}, {1, 3, 0, 2},
            {1, 3, 2, 2}, {1, 3, 3, 2}, {1, 3, 4, 2}, {2, 3, 0, 2}, {2, 3, 1, 2}, {2, 3, 2, 2}, {2, 3, 4, 2},
            {3, 3, 0, 2}, {3, 3, 1, 2}, {3, 3, 2, 2}, {3, 3, 3, 2}, {3, 3, 4, 2}, {4, 3, 0, 2}, {4, 3, 1, 2},
            {4, 3, 2, 2}, {4, 3, 3, 2}, {4, 3, 4, 2}, {0, 4, 0, 2}, {0, 4, 1, 2}, {0, 4, 2, 2}, {0, 4, 3, 2},
            {0, 4, 4, 2}, {1, 4, 0, 2}, {1, 4, 2, 2}, {1, 4, 3, 2}, {1, 4, 4, 2}, {2, 4, 0, 2}, {2, 4, 1, 2},
            {2, 4, 2, 2}, {2, 4, 3, 2}, {2, 4, 4, 2}, {3, 4, 0, 2}, {3, 4, 1, 2}, {3, 4, 2, 2}, {3, 4, 3, 2},
            {3, 4, 4, 2}, {4, 4, 0, 2}, {4, 4, 1, 2}, {4, 4, 2, 2}, {4, 4, 3, 2}, {4, 4, 4, 2}
    };

    public CJUCavePocketFeature(Codec<CJUCavePocketConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<CJUCavePocketConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        CJUCavePocketConfiguration config = context.config();

        if (origin.getY() > 40) return false;

        for (int[] b : BLOCKS) {
            int x = b[0];
            int y = b[1];
            int z = b[2];
            int stateId = b[3];

            int currentX = x;
            int currentY = y;
            int currentZ = z;

            // Only apply weathering and random offsets if it is NOT the top layer (y < 4)
            if (y < 4) {
                if (stateId == 0 && random.nextFloat() < 0.15f) {
                    continue; // Skip weathering on outer edges
                }

                if (stateId != 2 && random.nextFloat() < 0.08f) {
                    currentX += random.nextInt(3) - 1;
                    currentZ += random.nextInt(3) - 1;
                }
            }

            BlockPos targetPos = origin.offset(currentX, currentY, currentZ);

            BlockState stateToPlace = switch (stateId) {
                case 0 -> config.liningBlock;
                case 1 -> config.coreBlock;
                case 2 -> Blocks.AIR.defaultBlockState();
                case 3 -> config.liquidBlock;
                default -> Blocks.AIR.defaultBlockState();
            };

            level.setBlock(targetPos, stateToPlace, 2);
        }
        return true;
    }
}