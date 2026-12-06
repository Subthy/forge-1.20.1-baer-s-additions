package net.subthy.baersadditions.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.subthy.baersadditions.BaersAdditions;
import net.subthy.baersadditions.block.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, BaersAdditions.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        //Add simple blocks here
        blockWithItem(ModBlocks.Platinum_Block);
        blockWithItem(ModBlocks.Platinum_Ore);
        blockWithItem(ModBlocks.Deepslate_Platinum_Ore);
        blockWithItem(ModBlocks.Raw_Platinum_Block);
        // Flower
        simpleBlock(ModBlocks.Lavender.get(),
                models().cross(blockTexture(ModBlocks.Lavender.get()).getPath(), blockTexture(ModBlocks.Lavender.get())).renderType("cutout"));
    }

    private void blockItem(DeferredBlock<Block> deferredBlock, String appendix) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("baersadditions:block/" + deferredBlock.getId().getPath() + appendix));
    }

    private void blockItem(DeferredBlock<Block> deferredBlock) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("baersadditions:block/" + deferredBlock.getId().getPath()));
    }

    private void blockWithItem(DeferredBlock<Block> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
