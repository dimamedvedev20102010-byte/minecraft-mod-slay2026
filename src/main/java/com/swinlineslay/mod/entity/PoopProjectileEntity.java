package com.swinlineslay.mod.entity;

import com.swinlineslay.mod.item.ModItems;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class PoopProjectileEntity extends ThrowableItemProjectile {

    public PoopProjectileEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public PoopProjectileEntity(Level level, LivingEntity shooter) {
        super(ModEntities.FUNNY_POOP.get(), shooter, level);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.FUNNY_POOP.get();
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 3) {
            ParticleOptions particle = new ItemParticleOption(ParticleTypes.ITEM, this.getItem());
            for (int i = 0; i < 12; ++i) {
                this.level().addParticle(particle, this.getX(), this.getY(), this.getZ(),
                        (this.random.nextDouble() - 0.5D) * 0.25D,
                        this.random.nextDouble() * 0.2D,
                        (this.random.nextDouble() - 0.5D) * 0.25D);
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        Entity target = result.getEntity();
        target.hurt(this.damageSources().thrown(this, this.getOwner()), 1.0F);
        if (target instanceof LivingEntity living) {
            // Смешной эффект тошноты на 3 секунды
            living.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 60, 0));
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.SLIME_SQUISH, SoundSource.PLAYERS,
                    1.0F, 0.6F + this.random.nextFloat() * 0.5F);
            this.level().broadcastEntityEvent(this, (byte) 3);
            this.discard();
        }
    }
}
