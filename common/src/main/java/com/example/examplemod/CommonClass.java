package com.example.examplemod;

import com.example.examplemod.registry.BlockRegistry;
import com.example.examplemod.registry.CreativeTabRegistry;
import com.example.examplemod.registry.ItemRegistry;

public class CommonClass {
    public static void init() {
        ItemRegistry.init();
        BlockRegistry.init();
        CreativeTabRegistry.init();
    }
}