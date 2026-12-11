package com.github.betterbuiltfool.testmod.blockdata;

import com.github.betterbuiltfool.records.ClientSyncable;
import com.github.betterbuiltfool.records.PersistentData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.item.DyeColor;

public record BlockColor (DyeColor color) implements PersistentData, ClientSyncable {
    
    public static final String DATA_VALUE_COLOR = "data_value:color";
    
    @Override
    public void toNbt(CompoundTag dataTag) {
        dataTag.putString(DATA_VALUE_COLOR, color.getName());
    }
    
    public static BlockColor deserialize(CompoundTag tag) {
        String colorName = tag.getString(DATA_VALUE_COLOR);
        return new BlockColor(DyeColor.byName(colorName, DyeColor.WHITE));
    }
}
