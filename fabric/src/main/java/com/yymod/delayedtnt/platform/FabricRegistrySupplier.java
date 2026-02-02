package com.yymod.delayedtnt.platform;

public record FabricRegistrySupplier<T>(T value) implements RegistrySupplier<T> {
    @Override
    public T get() {
        return value;
    }
}
