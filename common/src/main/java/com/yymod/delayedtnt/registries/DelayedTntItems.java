package com.yymod.delayedtnt.registries;

import com.yymod.delayedtnt.YYDelayedTnt;
import com.yymod.delayedtnt.platform.Registrar;
import com.yymod.delayedtnt.platform.RegistrySupplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public final class DelayedTntItems {
    public static RegistrySupplier<Item> DELAYED_TNT;

    private DelayedTntItems() {
    }

    public static void register(Registrar registrar) {
        DELAYED_TNT = registrar.registerItem(YYDelayedTnt.id("delayed_tnt"),
                () -> new BlockItem(DelayedTntBlocks.DELAYED_TNT.get(), new Item.Properties()));
    }
}
