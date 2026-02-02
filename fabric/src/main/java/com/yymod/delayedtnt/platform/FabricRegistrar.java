package com.yymod.delayedtnt.platform;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class FabricRegistrar implements Registrar {
    @Override
    public <T extends Block> RegistrySupplier<T> registerBlock(ResourceLocation id, Supplier<T> supplier) {
        T block = supplier.get();
        Registry.register(BuiltInRegistries.BLOCK, id, block);
        return new FabricRegistrySupplier<>(block);
    }

    @Override
    public <T extends Item> RegistrySupplier<T> registerItem(ResourceLocation id, Supplier<T> supplier) {
        T item = supplier.get();
        Registry.register(BuiltInRegistries.ITEM, id, item);
        return new FabricRegistrySupplier<>(item);
    }

    @Override
    public <T extends EntityType<?>> RegistrySupplier<T> registerEntityType(ResourceLocation id, Supplier<T> supplier) {
        T type = supplier.get();
        Registry.register(BuiltInRegistries.ENTITY_TYPE, id, type);
        return new FabricRegistrySupplier<>(type);
    }
}
