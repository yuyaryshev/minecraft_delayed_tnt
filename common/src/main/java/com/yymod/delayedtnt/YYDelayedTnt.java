package com.yymod.delayedtnt;

import com.yymod.delayedtnt.platform.Registrar;
import com.yymod.delayedtnt.registries.DelayedTntBlocks;
import com.yymod.delayedtnt.registries.DelayedTntEntityTypes;
import com.yymod.delayedtnt.registries.DelayedTntItems;
import net.minecraft.resources.ResourceLocation;

public final class YYDelayedTnt {
    public static final String MOD_ID = "delayed_tnt";
    public static final float EXPLOSION_POWER = 8.0F;
    public static final int FUSE_TICKS = 80 * 6;

    private YYDelayedTnt() {
    }

    public static void initRegistries(Registrar registrar) {
        DelayedTntBlocks.register(registrar);
        DelayedTntEntityTypes.register(registrar);
        DelayedTntItems.register(registrar);
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
