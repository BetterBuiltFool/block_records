package com.github.betterbuiltfool.testmod.recipes;

import com.github.betterbuiltfool.testmod.blockdata.BlockColor;
import com.github.betterbuiltfool.testmod.registry.BlockRegistry;
import com.github.betterbuiltfool.testmod.registry.RecipeRegistry;
import com.google.gson.JsonObject;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class ConcretePowderDyeRecipe implements CraftingRecipe {
    
    public static String recipeID = "concrete_dyeing";
    
    public ResourceLocation id;
    
    public ConcretePowderDyeRecipe(ResourceLocation id) {
        this.id = id;
    }
    
    @Override
    public boolean matches(CraftingContainer container,
                           Level level
    ) {
        return getInputs(container).isPresent();
    }
    
    @Override
    public @NotNull ItemStack assemble(CraftingContainer container,
                                       RegistryAccess registryAccess
    ) {
        var itemsContainer = getInputs(container);
        if (itemsContainer.isEmpty()) return ItemStack.EMPTY;
        
        Inputs items = itemsContainer.get();
        
        ItemStack main = items.main();
        var modifier = items.modifier();
        if (!(modifier.getItem() instanceof DyeItem dye)) return ItemStack.EMPTY;
        
        ItemStack result = main.copy();
        result.getOrCreateTag().putString(BlockColor.DATA_VALUE_COLOR, dye.getDyeColor().getName());
        return result;
    }
    
    @Override
    public boolean canCraftInDimensions(int i,
                                        int j
    ) {
        return i*j >= 2;
    }
    
    @Override
    public @NotNull NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> ingredients = NonNullList.create();
        ingredients.add(Ingredient.of(BlockRegistry.DYEABLE_CONCRETE_POWDER_ITEM.get()));
        ingredients.add(Ingredient.of(
                Items.WHITE_DYE,
                Items.ORANGE_DYE,
                Items.MAGENTA_DYE,
                Items.LIGHT_BLUE_DYE,
                Items.YELLOW_DYE,
                Items.LIME_DYE,
                Items.PINK_DYE,
                Items.GRAY_DYE,
                Items.LIGHT_GRAY_DYE,
                Items.CYAN_DYE,
                Items.PURPLE_DYE,
                Items.BLUE_DYE,
                Items.BROWN_DYE,
                Items.GREEN_DYE,
                Items.RED_DYE,
                Items.BLACK_DYE
        ));
        return ingredients;
    }
    
    @Override
    public @NotNull ItemStack getResultItem(RegistryAccess registryAccess) {
        return ItemStack.EMPTY;
    }
    
    @Override
    public @NotNull ResourceLocation getId() {
        return this.id;
    }
    
    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.CONCRETE_DYE_SERIALIZER.get();
    }
    
    @Override
    public @NotNull RecipeType<?> getType() {
        return RecipeType.CRAFTING;
    }
    
    @Override
    public @NotNull CraftingBookCategory category() {
        return CraftingBookCategory.BUILDING;
    }
    
    private Optional<Inputs> getInputs(CraftingContainer container) {
        ItemStack main = ItemStack.EMPTY;
        ItemStack modifier = ItemStack.EMPTY;
        
        for (var item : container.getItems()) {
            if (item.is(BlockRegistry.DYEABLE_CONCRETE_POWDER_ITEM.get())) {
                if (!main.isEmpty()) return Optional.empty();
                main = item;
            } else if (item.getItem() instanceof DyeItem) {
                if (!modifier.isEmpty()) return Optional.empty();
                modifier = item;
            }
        }
        if (main.isEmpty() || modifier.isEmpty()) return Optional.empty();
        
        return Optional.of(new Inputs(main, modifier));
    }
    
    private record Inputs(ItemStack main, ItemStack modifier) {}
    
    public static final class Serializer implements RecipeSerializer<ConcretePowderDyeRecipe> {
        
        @Override
        public @NotNull ConcretePowderDyeRecipe fromJson(ResourceLocation resourceLocation,
                                                         JsonObject jsonObject
        ) {
            
            return new ConcretePowderDyeRecipe(resourceLocation);
        }
        
        @Override
        public @NotNull ConcretePowderDyeRecipe fromNetwork(ResourceLocation resourceLocation,
                                                            FriendlyByteBuf friendlyByteBuf
        ) {
            return new ConcretePowderDyeRecipe(resourceLocation);
        }
        
        @Override
        public void toNetwork(FriendlyByteBuf friendlyByteBuf,
                              ConcretePowderDyeRecipe recipe
        ) {
        
        }
    }
}
