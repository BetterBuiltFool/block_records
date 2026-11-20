package com.github.betterbuiltfool.testmod;

import dev.architectury.platform.forge.EventBuses;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Testmod.MOD_ID)
public class TestmodForge {
    
    public TestmodForge() {
        
        EventBuses.registerModEventBus(Testmod.MOD_ID, FMLJavaModLoadingContext.get().getModEventBus());
        
        Testmod.init();
    }
}
