package com.github.betterbuiltfool.testmod.registry;

import com.github.betterbuiltfool.testmod.Testmod;
import com.github.betterbuiltfool.testmod.recipes.ConcretePowderDyeRecipe;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public class RecipeRegistry {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(
            Testmod.MOD_ID,
            Registries.RECIPE_SERIALIZER
    );
    
    public static final RegistrySupplier<RecipeSerializer<ConcretePowderDyeRecipe>> CONCRETE_DYE_SERIALIZER = SERIALIZERS.register(
            ConcretePowderDyeRecipe.recipeID, ConcretePowderDyeRecipe.Serializer::new
    );
    
    public static void register() {
        SERIALIZERS.register();
    }
}
