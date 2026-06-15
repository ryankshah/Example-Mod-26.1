package com.example.examplemod;


import com.example.examplemod.data.ExampleModelProvider;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@Mod(Constants.MOD_ID)
public class ExampleMod {

    public ExampleMod(IEventBus eventBus) {
        CommonClass.init();
        eventBus.addListener(ExampleMod::gatherClientData);
    }

    public static void gatherClientData(GatherDataEvent.Client event) {
        event.createProvider(output -> new ExampleModelProvider(output));
    }
}