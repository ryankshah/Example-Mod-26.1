package com.example.examplemod.registry;

import com.example.examplemod.Constants;
import com.example.examplemod.registration.RegistrationProvider;
import com.example.examplemod.registration.RegistryObject;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Supplier;

public class BlockRegistry {

    public static final RegistrationProvider<Block> BLOCKS =
            RegistrationProvider.get(Registries.BLOCK, Constants.MOD_ID);

    public static final RegistryObject<Block, Block> NEW_DIRT = registerBlock("new_dirt",
            () -> new Block(getBlockProperties("new_dirt", BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT))));

    public static BlockBehaviour.Properties getBlockProperties(String name, BlockBehaviour.Properties base) {
        return base.setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)));
    }

    private static <T extends Block> RegistryObject<Block, T> registerBlock(String name, Supplier<T> supplier) {
        var block = BLOCKS.register(name, supplier);
        ItemRegistry.ITEMS.register(name, () -> new BlockItem(block.get(), ItemRegistry.getItemProperties(name)));
        return block;
    }

    public static void init() {}
}