package com.github.betterbuiltfool.testmod;

import com.github.betterbuiltfool.testmod.registry.BlockRegistry;
import com.github.betterbuiltfool.testmod.registry.DataRegistry;
import com.github.betterbuiltfool.testmod.registry.RecipeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Adds a simple test block that only exists in the IDE.
 * Specifically, it's a copy of Vanilla concrete, but uses BlockData to assign a color to it, rather than having
 * multiple block types for each color.
 */
public final class Testmod {
    public static final String MOD_ID = "testmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    
    public static void init() {
        LOGGER.info("Loading Testmod");
        
        BlockRegistry.register();
        DataRegistry.register();
        RecipeRegistry.register();
    }
}