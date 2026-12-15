package com.swinlineslay.mod.item;

import com.swinlineslay.mod.SwinlineMod;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SwinlineMod.MOD_ID);

    public static final RegistryObject<Item> SWINLINE_STATUETTE = ITEMS.register("swinline_statuette",
            () -> new SwinlineStatuetteItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final RegistryObject<Item> FUNNY_POOP = ITEMS.register("funny_poop",
            () -> new Item(new Item.Properties().stacksTo(64)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
