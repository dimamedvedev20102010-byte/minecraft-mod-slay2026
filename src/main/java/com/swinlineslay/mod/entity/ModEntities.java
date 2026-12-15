package com.swinlineslay.mod.entity;

import com.swinlineslay.mod.SwinlineMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, SwinlineMod.MOD_ID);

    public static final RegistryObject<EntityType<PoopProjectileEntity>> FUNNY_POOP =
            ENTITY_TYPES.register("funny_poop",
                    () -> EntityType.Builder.<PoopProjectileEntity>of(PoopProjectileEntity::new, MobCategory.MISC)
                            .sized(0.25F, 0.25F)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .build("funny_poop"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
