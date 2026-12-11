package com.github.betterbuiltfool.testmod.registry;

import com.github.betterbuiltfool.testmod.Testmod;
import com.github.betterbuiltfool.testmod.blockdata.BlockColor;
import com.github.betterbuiltfool.testmod.blocks.DyeableConcretePowder;
import com.github.betterbuiltfool.testmod.blocks.DyedConcrete;
import com.github.betterbuiltfool.testmod.items.DyeableConcretePowderItem;
import com.github.betterbuiltfool.testmod.items.DyedConcreteItem;
import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class BlockRegistry {
    
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Testmod.MOD_ID, Registries.BLOCK);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Testmod.MOD_ID, Registries.ITEM);
    
    public static RegistrySupplier<Block> DYED_CONCRETE;
    public static RegistrySupplier<Block> DYEABLE_CONCRETE_POWDER;
    
    public static RegistrySupplier<Item> DYED_CONCRETE_ITEM;
    public static RegistrySupplier<Item> DYEABLE_CONCRETE_POWDER_ITEM;
    
    
    public static void register() {
        DYED_CONCRETE = BLOCKS.register("concrete_dyed", () -> new DyedConcrete(BlockBehaviour.Properties.copy(
                Blocks.WHITE_CONCRETE
        )));
        
        DYEABLE_CONCRETE_POWDER = BLOCKS.register("concrete_powder_dyeable", () -> new DyeableConcretePowder(BlockBehaviour.Properties.copy(
                Blocks.WHITE_CONCRETE_POWDER
        )));
        
        DYED_CONCRETE_ITEM = ITEMS.register(
                "concrete_dyed",
                () -> new DyedConcreteItem(DYED_CONCRETE.get(), new Item.Properties())
        );
        DYEABLE_CONCRETE_POWDER_ITEM = ITEMS.register(
                "concrete_powder_dyeable",
                () -> new DyeableConcretePowderItem(DYEABLE_CONCRETE_POWDER.get(), new Item.Properties())
        );
        
        CreativeTabRegistry.appendStack(
                CreativeModeTabs.COLORED_BLOCKS,
                () -> {
                    ItemStack stack = new ItemStack(DYED_CONCRETE_ITEM.get());
                    stack.getOrCreateTag().putString(BlockColor.DATA_VALUE_COLOR, DyeColor.WHITE.getName());
                    return stack;
                }
        );
        
        CreativeTabRegistry.appendStack(
                CreativeModeTabs.COLORED_BLOCKS,
                () -> {
                    ItemStack stack = new ItemStack(DYEABLE_CONCRETE_POWDER_ITEM.get());
                    stack.getOrCreateTag().putString(BlockColor.DATA_VALUE_COLOR, DyeColor.WHITE.getName());
                    return stack;
                }
        );
        
        BLOCKS.register();
        ITEMS.register();
    }
}
