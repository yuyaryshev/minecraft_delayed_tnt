package com.yymod.delayedtnt;

import com.yymod.delayedtnt.platform.ForgeRegistrar;
import com.yymod.delayedtnt.registries.DelayedTntEntityTypes;
import net.minecraft.client.renderer.entity.TntRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(YYDelayedTnt.MOD_ID)
public class YYDelayedTntForge {
    public YYDelayedTntForge() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ForgeRegistrar registrar = new ForgeRegistrar(modBus);
        YYDelayedTnt.initRegistries(registrar);
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> registerClient(modBus));
    }

    private void registerClient(IEventBus modBus) {
        modBus.addListener(this::onRegisterRenderers);
    }

    private void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(DelayedTntEntityTypes.DELAYED_TNT.get(), TntRenderer::new);
    }
}
