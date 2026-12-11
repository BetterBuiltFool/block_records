package com.github.betterbuiltfool.testmod.items;

import com.github.betterbuiltfool.BlockRecords;
import com.github.betterbuiltfool.testmod.blockdata.BlockColor;
import com.github.betterbuiltfool.testmod.registry.DataRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class DyeableConcretePowderItem extends BlockItem {
    public DyeableConcretePowderItem(Block block,
                                     Properties properties
    ) {
        super(block, properties);
    }
    
    @Override
    public void appendHoverText(ItemStack itemStack,
                                @Nullable Level level,
                                List<Component> list,
                                TooltipFlag tooltipFlag
    ) {
        super.appendHoverText(itemStack, level, list, tooltipFlag);
        
        CompoundTag tag = itemStack.getTag();
        String colorName = DyeColor.WHITE.getName();
        if (tag != null && tag.contains(BlockColor.DATA_VALUE_COLOR, CompoundTag.TAG_STRING)) colorName = tag.getString(BlockColor.DATA_VALUE_COLOR);
        
        Component colorComponent = Component.translatable("color.minecraft." + colorName);
        list.add(Component.translatable(
                "tooltip.testmod.color_data.value", colorComponent
        ));
    }
    
    @Override
    protected boolean placeBlock(BlockPlaceContext context,
                                 BlockState blockState
    ) {
        ItemStack stack = context.getItemInHand();
        
        CompoundTag tag = stack.getTag();
        String colorName = DyeColor.WHITE.getName();
        if (tag != null && tag.contains(BlockColor.DATA_VALUE_COLOR, CompoundTag.TAG_STRING)) {
            colorName = tag.getString(BlockColor.DATA_VALUE_COLOR);
        }
        DyeColor color = DyeColor.byName(colorName, DyeColor.WHITE);
        
        BlockPos pos = context.getClickedPos();
        Level level = context.getLevel();
        
        BlockRecords.set(level, pos, DataRegistry.BLOCK_COLOR, new BlockColor(color));
        
        return super.placeBlock(context, blockState);
    }
}
