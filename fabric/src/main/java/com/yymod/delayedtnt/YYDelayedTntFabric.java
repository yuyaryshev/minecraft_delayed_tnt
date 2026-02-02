package com.yymod.delayedtnt;

import com.yymod.delayedtnt.platform.FabricRegistrar;
import net.fabricmc.api.ModInitializer;

public class YYDelayedTntFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        YYDelayedTnt.initRegistries(new FabricRegistrar());
    }
}
