package com.github.betterbuiltfool.testmod.registry;

import com.github.betterbuiltfool.testmod.Testmod;
import com.github.betterbuiltfool.testmod.blocks.DyeableConcretePowder;
import com.github.betterbuiltfool.testmod.blocks.DyedConcrete;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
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
                () -> new BlockItem(DYED_CONCRETE.get(), new Item.Properties().arch$tab(CreativeModeTabs.COLORED_BLOCKS))
        );
        DYEABLE_CONCRETE_POWDER_ITEM = ITEMS.register(
                "concrete_powder_dyeable",
                () -> new BlockItem(DYEABLE_CONCRETE_POWDER.get(), new Item.Properties().arch$tab(CreativeModeTabs.COLORED_BLOCKS))
        );
        
        BLOCKS.register();
        ITEMS.register();
    }
}
