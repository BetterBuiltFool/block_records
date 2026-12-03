package com.github.betterbuiltfool.testmod.client;

import com.github.betterbuiltfool.BlockRecords;
import com.github.betterbuiltfool.testmod.blockdata.BlockColor;
import com.github.betterbuiltfool.testmod.registry.BlockRegistry;
import com.github.betterbuiltfool.testmod.registry.DataRegistry;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class TestmodClient {
    public static void init() {
        ColorHandlerRegistry.registerBlockColors(
                TestmodClient::blockTintGetter,
                BlockRegistry.DYEABLE_CONCRETE_POWDER.get()
        );
        ColorHandlerRegistry.registerBlockColors(
                TestmodClient::blockTintGetter,
                BlockRegistry.DYED_CONCRETE.get()
        );
    }
    
    public static int blockTintGetter(BlockState state, BlockAndTintGetter blockAndTintGetter, BlockPos pos, int tintIndex) {
        if (tintIndex != 0 || blockAndTintGetter == null || pos == null) return -1;
        
        int tintColor = 0xFFFFFFFF;
        if (!(blockAndTintGetter instanceof Level level)) return tintColor;
        
        BlockColor blockColor = BlockRecords.get(level, pos, DataRegistry.BLOCK_COLOR);
        if (blockColor != null) {
            float[] rgb = blockColor.color().getTextureDiffuseColors();
            tintColor = 0xFF000000 |
                        (Math.round(rgb[0] * 255) << 16) |
                        (Math.round(rgb[1] * 255) << 8)  |
                        Math.round(rgb[2] * 255);
        }
        
        return tintColor;
    }
}
