package com.github.betterbuiltfool.testmod.registry;

import com.github.betterbuiltfool.records.types.BlockDataType;
import com.github.betterbuiltfool.registry.BlockRecordsRegistry;
import com.github.betterbuiltfool.testmod.Testmod;
import com.github.betterbuiltfool.testmod.blockdata.BlockColor;
import net.minecraft.resources.ResourceLocation;

public class DataRegistry {
    
    public static BlockDataType<BlockColor> BLOCK_COLOR;
    
    public static void register() {
        BLOCK_COLOR = BlockRecordsRegistry.register(
                new ResourceLocation(Testmod.MOD_ID, "color_data"),
                BlockDataType.create(
                    BlockColor.class,
                    BlockColor::deserialize
            )
        );
    }
}
