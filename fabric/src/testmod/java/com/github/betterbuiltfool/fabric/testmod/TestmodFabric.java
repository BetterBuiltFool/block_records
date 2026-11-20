package com.github.betterbuiltfool.fabric.testmod;

import com.github.betterbuiltfool.testmod.Testmod;
import net.fabricmc.api.ModInitializer;

public class TestmodFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Testmod.init();
    }
}
