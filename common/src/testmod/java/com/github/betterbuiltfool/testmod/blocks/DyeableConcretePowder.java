package com.github.betterbuiltfool.testmod.blocks;

import com.github.betterbuiltfool.BlockRecords;
import com.github.betterbuiltfool.testmod.blockdata.BlockColor;
import com.github.betterbuiltfool.testmod.registry.DataRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class DyeableConcretePowder extends Block {
    public DyeableConcretePowder(Properties properties) {
        super(properties);
    }
    
    @Override
    public void onRemove(BlockState blockState,
                         Level level,
                         BlockPos blockPos,
                         BlockState newState,
                         boolean isMoving
    ) {
        if (!level.isClientSide() && blockState != newState) {
            BlockRecords.clear(level, blockPos, DataRegistry.BLOCK_COLOR);
        }
        super.onRemove(blockState, level, blockPos, newState, isMoving);
    }
    
    @Override
    public @NotNull List<ItemStack> getDrops(BlockState blockState,
                                             LootParams.Builder builder
    ) {
        Level level = builder.getLevel();
        Vec3 origin = builder.getParameter(LootContextParams.ORIGIN);
        BlockPos pos = BlockPos.containing(origin);
        
        ItemStack stack = new ItemStack(this);
        
        if (!level.isClientSide()) {
            BlockColor colorData = BlockRecords.get(level, pos, DataRegistry.BLOCK_COLOR);
            DyeColor color = DyeColor.WHITE;
            if (colorData != null) {
                color = colorData.color();
            }
            stack.getOrCreateTag().putString(BlockColor.DATA_VALUE_COLOR, color.getName());
        }
        return List.of(stack);
    }
}
