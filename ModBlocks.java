package com.cozy.panetonedelight.registry;

import com.cozy.panetonedelight.PanettoneDelight;
import com.cozy.panetonedelight.block.PanettoneBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(PanettoneDelight.MOD_ID);

    public static final DeferredBlock<Block> PANETTONE_BLOCK = BLOCKS.register("panettone_block",
            () -> new PanettoneBlock(BlockBehaviour.Properties.of()
                    .strength(0.5F)
                    .sound(SoundType.WOOL)
                    .noOcclusion(), ModItems.PANETTONE_SLICE));

    public static final DeferredBlock<Block> CHOCOTONE_BLOCK = BLOCKS.register("chocotone_block",
            () -> new PanettoneBlock(BlockBehaviour.Properties.of()
                    .strength(0.5F)
                    .sound(SoundType.WOOL)
                    .noOcclusion(), ModItems.CHOCOTONE_SLICE));

    public static final DeferredBlock<Block> GLAZED_PANETTONE_BLOCK = BLOCKS.register("glazed_panettone_block",
            () -> new PanettoneBlock(BlockBehaviour.Properties.of()
                    .strength(0.5F)
                    .sound(SoundType.WOOL)
                    .noOcclusion(), ModItems.GLAZED_PANETTONE_SLICE));
}
