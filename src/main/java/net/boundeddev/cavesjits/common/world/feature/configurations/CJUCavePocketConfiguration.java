package net.boundeddev.cavesjits.common.world.feature.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class CJUCavePocketConfiguration implements FeatureConfiguration {
    public static final Codec<CJUCavePocketConfiguration> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    BlockState.CODEC.fieldOf("core_block").forGetter(config -> config.coreBlock),
                    BlockState.CODEC.fieldOf("lining_block").forGetter(config -> config.liningBlock),
                    BlockState.CODEC.fieldOf("liquid_block").forGetter(config -> config.liquidBlock)
            ).apply(instance, CJUCavePocketConfiguration::new)
    );

    public final BlockState coreBlock;
    public final BlockState liningBlock;
    public final BlockState liquidBlock;

    public CJUCavePocketConfiguration(BlockState coreBlock, BlockState liningBlock, BlockState liquidBlock) {
        this.coreBlock = coreBlock;
        this.liningBlock = liningBlock;
        this.liquidBlock = liquidBlock;
    }
}