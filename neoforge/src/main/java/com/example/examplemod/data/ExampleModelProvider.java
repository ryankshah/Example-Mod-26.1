package com.example.examplemod.data;

import com.example.examplemod.Constants;
import com.example.examplemod.registry.BlockRegistry;
import com.example.examplemod.registry.ItemRegistry;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.data.PackOutput;

public class ExampleModelProvider extends ModelProvider {

    public ExampleModelProvider(PackOutput output) {
        super(output, Constants.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        // Generates blockstates/new_dirt.json and models/block/new_dirt.json
        blockModels.createTrivialCube(BlockRegistry.NEW_DIRT.get());
        // Generates items/new_dirt.json pointing at the block model
        blockModels.registerSimpleItemModel(
                BlockRegistry.NEW_DIRT.get(),
                ModelLocationUtils.getModelLocation(BlockRegistry.NEW_DIRT.get()));

        // Generates models/item/iron_stick.json and items/iron_stick.json
        blockModels.registerSimpleFlatItemModel(ItemRegistry.IRON_STICK.get());
    }
}