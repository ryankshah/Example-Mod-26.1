package com.example.examplemod;

import com.example.examplemod.registry.CreativeTabRegistry;
import com.example.examplemod.registry.ItemRegistry;

public class CommonClass {
    public static void init() {
        ItemRegistry.init();
        CreativeTabRegistry.init();
    }
}