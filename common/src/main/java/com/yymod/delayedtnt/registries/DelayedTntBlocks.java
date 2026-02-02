package com.yymod.delayedtnt.registries;

import com.yymod.delayedtnt.YYDelayedTnt;
import com.yymod.delayedtnt.content.blocks.DelayedTntBlock;
import com.yymod.delayedtnt.platform.Registrar;
import com.yymod.delayedtnt.platform.RegistrySupplier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class DelayedTntBlocks {
    public static RegistrySupplier<Block> DELAYED_TNT;

    private DelayedTntBlocks() {
    }

    public static void register(Registrar registrar) {
        DELAYED_TNT = registrar.registerBlock(YYDelayedTnt.id("delayed_tnt"),
                () -> new DelayedTntBlock(BlockBehaviour.Properties.copy(Blocks.TNT)));
    }
}
