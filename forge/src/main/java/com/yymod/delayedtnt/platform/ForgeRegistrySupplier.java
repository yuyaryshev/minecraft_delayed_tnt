package com.yymod.delayedtnt.platform;

import net.minecraftforge.registries.RegistryObject;

public record ForgeRegistrySupplier<T>(RegistryObject<T> object) implements RegistrySupplier<T> {
    @Override
    public T get() {
        return object.get();
    }
}
