package com.yymod.delayedtnt.registries;

import com.yymod.delayedtnt.YYDelayedTnt;
import com.yymod.delayedtnt.content.entity.DelayedTntEntity;
import com.yymod.delayedtnt.platform.Registrar;
import com.yymod.delayedtnt.platform.RegistrySupplier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class DelayedTntEntityTypes {
    public static RegistrySupplier<EntityType<DelayedTntEntity>> DELAYED_TNT;

    private DelayedTntEntityTypes() {
    }

    public static void register(Registrar registrar) {
        DELAYED_TNT = registrar.registerEntityType(YYDelayedTnt.id("delayed_tnt"),
                () -> EntityType.Builder.<DelayedTntEntity>of(
                                (type, level) -> new DelayedTntEntity(type, level), MobCategory.MISC)
                        .sized(0.98F, 0.98F)
                        .clientTrackingRange(10)
                        .updateInterval(10)
                        .build("delayed_tnt"));
    }
}
