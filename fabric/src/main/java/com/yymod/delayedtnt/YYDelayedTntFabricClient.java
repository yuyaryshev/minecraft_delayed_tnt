package com.yymod.delayedtnt;

import com.yymod.delayedtnt.registries.DelayedTntEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.TntRenderer;

public class YYDelayedTntFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(DelayedTntEntityTypes.DELAYED_TNT.get(), TntRenderer::new);
    }
}
