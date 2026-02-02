package com.yymod.delayedtnt.platform;

import java.util.function.Supplier;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public interface Registrar {
    <T extends Block> RegistrySupplier<T> registerBlock(ResourceLocation id, Supplier<T> supplier);
    <T extends Item> RegistrySupplier<T> registerItem(ResourceLocation id, Supplier<T> supplier);
    <T extends EntityType<?>> RegistrySupplier<T> registerEntityType(ResourceLocation id, Supplier<T> supplier);
}
