package com.swinlineslay.mod;

import com.swinlineslay.mod.entity.ModEntities;
import com.swinlineslay.mod.item.ModCreativeTabs;
import com.swinlineslay.mod.item.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(SwinlineMod.MOD_ID)
public class SwinlineMod {
    public static final String MOD_ID = "swinlineslay";

    public SwinlineMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.register(modEventBus);
        ModEntities.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }
}
