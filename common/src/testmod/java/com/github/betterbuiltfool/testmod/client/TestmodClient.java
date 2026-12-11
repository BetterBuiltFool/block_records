package com.github.betterbuiltfool.testmod.client;

import com.github.betterbuiltfool.BlockRecords;
import com.github.betterbuiltfool.testmod.blockdata.BlockColor;
import com.github.betterbuiltfool.testmod.registry.BlockRegistry;
import com.github.betterbuiltfool.testmod.registry.DataRegistry;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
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
        ColorHandlerRegistry.registerItemColors(
                TestmodClient::itemTintGetter,
                BlockRegistry.DYEABLE_CONCRETE_POWDER_ITEM.get()
        );
        ColorHandlerRegistry.registerItemColors(
                TestmodClient::itemTintGetter,
                BlockRegistry.DYED_CONCRETE_ITEM.get()
        );
    }
    
    public static int blockTintGetter(BlockState state, BlockAndTintGetter blockAndTintGetter, BlockPos pos, int tintIndex) {
        if (tintIndex != 0 || blockAndTintGetter == null || pos == null) return -1;
        
        Level level;

        int tintColor = 0xFFFFFFFF;
        if (!(blockAndTintGetter instanceof Level)) {
            level = Minecraft.getInstance().level;
        } else {
            level = (Level) blockAndTintGetter;
        }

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
    
    private static int itemTintGetter(
            ItemStack stack,
            int tintIndex
    ) {
        if (tintIndex != 0) return -1;
        int tintColor = 0xFFFFFFFF;
        
        CompoundTag tag = stack.getTag();
        if (tag != null && tag.contains(BlockColor.DATA_VALUE_COLOR, Tag.TAG_STRING)) {
            
            String colorName = tag.getString(BlockColor.DATA_VALUE_COLOR);
            DyeColor color = DyeColor.byName(colorName, DyeColor.WHITE);
            float[] rgb = color.getTextureDiffuseColors();
            tintColor = 0xFF000000 |
                        (Math.round(rgb[0] * 255) << 16) |
                        (Math.round(rgb[1] * 255) << 8) |
                        Math.round(rgb[2] * 255);
        }
        return tintColor;
    }
}
