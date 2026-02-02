package com.yymod.delayedtnt.content.entity;

import com.yymod.delayedtnt.YYDelayedTnt;
import com.yymod.delayedtnt.registries.DelayedTntEntityTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public class DelayedTntEntity extends PrimedTnt {
    public DelayedTntEntity(EntityType<DelayedTntEntity> type, Level level) {
        super(type, level);
    }

    public DelayedTntEntity(Level level, double x, double y, double z, @Nullable LivingEntity owner) {
        this(DelayedTntEntityTypes.DELAYED_TNT.get(), level);
        this.setPos(x, y, z);
        double angle = level.random.nextDouble() * Math.PI * 2.0D;
        this.setDeltaMovement(-Math.sin(angle) * 0.02D, 0.2D, -Math.cos(angle) * 0.02D);
        this.setFuse(YYDelayedTnt.FUSE_TICKS);
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide && this.getFuse() <= 1) {
            this.discard();
            this.level().explode(this, this.getX(), this.getY(0.0625D), this.getZ(),
                    YYDelayedTnt.EXPLOSION_POWER, Level.ExplosionInteraction.TNT);
            return;
        }
        super.tick();
    }
}
