package com.yymod.delayedtnt.platform;

import com.yymod.delayedtnt.YYDelayedTnt;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ForgeRegistrar implements Registrar {
    private final DeferredRegister<Block> blocks;
    private final DeferredRegister<Item> items;
    private final DeferredRegister<EntityType<?>> entities;

    public ForgeRegistrar(IEventBus bus) {
        blocks = DeferredRegister.create(ForgeRegistries.BLOCKS, YYDelayedTnt.MOD_ID);
        items = DeferredRegister.create(ForgeRegistries.ITEMS, YYDelayedTnt.MOD_ID);
        entities = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, YYDelayedTnt.MOD_ID);

        blocks.register(bus);
        items.register(bus);
        entities.register(bus);
    }

    @Override
    public <T extends Block> RegistrySupplier<T> registerBlock(ResourceLocation id, Supplier<T> supplier) {
        RegistryObject<T> object = blocks.register(getPathCompat(id), supplier);
        return new ForgeRegistrySupplier<>(object);
    }

    @Override
    public <T extends Item> RegistrySupplier<T> registerItem(ResourceLocation id, Supplier<T> supplier) {
        RegistryObject<T> object = items.register(getPathCompat(id), supplier);
        return new ForgeRegistrySupplier<>(object);
    }

    @Override
    public <T extends EntityType<?>> RegistrySupplier<T> registerEntityType(ResourceLocation id, Supplier<T> supplier) {
        RegistryObject<T> object = entities.register(getPathCompat(id), supplier);
        return new ForgeRegistrySupplier<>(object);
    }

    private static String getPathCompat(ResourceLocation id) {
        try {
            return (String) ResourceLocation.class.getMethod("getPath").invoke(id);
        } catch (ReflectiveOperationException ignored) {
            try {
                return (String) ResourceLocation.class.getMethod("m_135815_").invoke(id);
            } catch (ReflectiveOperationException reflectionException) {
                throw new IllegalStateException("Unable to resolve ResourceLocation path", reflectionException);
            }
        }
    }
}
