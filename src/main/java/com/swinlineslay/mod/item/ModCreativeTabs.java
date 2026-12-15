package com.swinlineslay.mod.item;

import com.swinlineslay.mod.SwinlineMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SwinlineMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> SWINLINE_TAB = CREATIVE_MODE_TABS.register("swinlineslay_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.SWINLINE_STATUETTE.get()))
                    .title(Component.translatable("creativetab.swinlineslay_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.SWINLINE_STATUETTE.get());
                        output.accept(ModItems.FUNNY_POOP.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
