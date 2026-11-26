package com.craisinlord.integrated_aether.neoforge;

import com.craisinlord.integrated_aether.IntegratedAether;
import com.craisinlord.integrated_aether.item.IntegratedAetherItems;
import com.craisinlord.integrated_aether.tab.IntegratedAetherTabs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class IntegratedAetherNeoforgeRegistries {
    private static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, IntegratedAether.MODID);
    private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, IntegratedAether.MODID);

    private static final DeferredHolder<Item, Item> HOUR_OF_TIDES =
            ITEMS.register(IntegratedAetherItems.HOUR_OF_TIDES_ID.getPath(), IntegratedAetherItems::createHour);
    private static final DeferredHolder<Item, Item> HOUR_OF_WINDS =
            ITEMS.register(IntegratedAetherItems.HOUR_OF_WINDS_ID.getPath(), IntegratedAetherItems::createHour);
    private static final DeferredHolder<Item, Item> HOUR_OF_SUNS =
            ITEMS.register(IntegratedAetherItems.HOUR_OF_SUNS_ID.getPath(), IntegratedAetherItems::createHour);
    private static final DeferredHolder<Item, Item> KEEPERS_SEAL =
            ITEMS.register(IntegratedAetherItems.KEEPERS_SEAL_ID.getPath(), IntegratedAetherItems::createKeepersSeal);
    private static final DeferredHolder<Item, Item> MERIDIAN_KEY =
            ITEMS.register(IntegratedAetherItems.MERIDIAN_KEY_ID.getPath(), IntegratedAetherItems::createMeridianKey);
    private static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN_TAB =
            CREATIVE_MODE_TABS.register(
                    IntegratedAetherTabs.MAIN_TAB_ID.getPath(),
                    () -> IntegratedAetherTabs.createMainTab(
                            HOUR_OF_TIDES.get(),
                            HOUR_OF_TIDES.get(),
                            HOUR_OF_WINDS.get(),
                            HOUR_OF_SUNS.get(),
                            KEEPERS_SEAL.get(),
                            MERIDIAN_KEY.get()
                    )
            );

    private IntegratedAetherNeoforgeRegistries() {
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
