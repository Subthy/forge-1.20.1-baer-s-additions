package net.subthy.baersadditions.datagen;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.subthy.baersadditions.BaersAdditions;
import net.subthy.baersadditions.block.ModBlocks;
import net.subthy.baersadditions.item.ModItems;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, BaersAdditions.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.Platinum_Ingot);
        simpleItem(ModItems.Platinum_Nugget);
        simpleItem(ModItems.BaerCraft_Tome);
        simpleItem(ModItems.BaerCraft_Server_Tome);
        simpleItem(ModItems.Blood_Concentrate);
        simpleItem(ModItems.Death_Concentrate);
        simpleItem(ModItems.Experience_Concentrate);
        simpleItem(ModItems.Fire_Concentrate);
        simpleItem(ModItems.Overworld_Concentrate);
        simpleItem(ModItems.Oxygen_Concentrate);
        simpleItem(ModItems.Oxytocin_Concentrate);
        simpleItem(ModItems.Dragon_Concentrate);
        simpleItem(ModItems.Vial_Bottle);
        simpleItem(ModItems.Nether_Concentrate);
        simpleItem(ModItems.Raw_Platinum);
        simpleItem(ModItems.Rainbow_Road);
        simpleItem(ModItems.WorldEdit_Wand);
        ModItems.WorldEdit_Brushes.forEach(this::simpleItem);


    }

    private ItemModelBuilder complexBlock(Block block) {
        return withExistingParent(BuiltInRegistries.BLOCK.getKey(block).getPath(), ResourceLocation.fromNamespaceAndPath(BaersAdditions.MOD_ID,
                "block/" + BuiltInRegistries.BLOCK.getKey(block).getPath()));
    }

    private ItemModelBuilder simpleItem(DeferredItem<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(BaersAdditions.MOD_ID, "item/" + item.getId().getPath()));

    }

    private ItemModelBuilder simpleBlockItem(DeferredBlock<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(BaersAdditions.MOD_ID, "item/" + item.getId().getPath()));
    }
}
