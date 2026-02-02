package com.yymod.delayedtnt.mixins;

import com.yymod.delayedtnt.content.blocks.DelayedTntBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TntBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TntBlock.class)
public class TntBlockMixin {
    @Inject(method = "explode(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/LivingEntity;)V",
            at = @At("HEAD"), cancellable = true)
    private static void delayedTnt$explode(Level level, BlockPos pos, LivingEntity igniter, CallbackInfo ci) {
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof DelayedTntBlock delayedTnt)) {
            return;
        }
        if (!level.isClientSide) {
            delayedTnt.onCaughtFire(state, level, pos, null, igniter);
            level.gameEvent(igniter, GameEvent.PRIME_FUSE, pos);
        }
        ci.cancel();
    }
}
