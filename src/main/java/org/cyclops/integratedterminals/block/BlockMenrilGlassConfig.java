package org.cyclops.integratedterminals.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import org.cyclops.cyclopscore.config.extendedconfig.BlockConfig;
import org.cyclops.integratedterminals.IntegratedTerminals;

/**
 * Config for the Crystalized Menril block.
 * @author rubensworks
 *
 */
public class BlockMenrilGlassConfig extends BlockConfig {

    public BlockMenrilGlassConfig() {
        super(
                IntegratedTerminals._instance,
                "menril_glass",
                eConfig -> new TransparentBlock(Block.Properties.of()
                        .instrument(NoteBlockInstrument.HAT)
                        .strength(0.3F)
                        .sound(SoundType.GLASS)
                        .lightLevel((state) -> 3)
                        .noOcclusion()
                        .isValidSpawn(Blocks::never)
                        .isRedstoneConductor((blockState, world, pos) -> false)
                        .isSuffocating((blockState, world, pos) -> false)
                        .isViewBlocking((blockState, world, pos) -> false)),
                getDefaultItemConstructor(IntegratedTerminals._instance)
        );
    }

}
