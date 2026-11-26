package com.craisinlord.integrated_aether.tab;

import com.craisinlord.integrated_aether.IntegratedAether;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class IntegratedAetherTabs {
    public static final ResourceLocation MAIN_TAB_ID = IntegratedAether.id("main");
    public static final String MAIN_TAB_TRANSLATION_KEY = "itemGroup.integrated_aether";

    private IntegratedAetherTabs() {
    }

    public static CreativeModeTab createMainTab(Item iconItem, Item... displayItems) {
        return CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                .title(Component.translatable(MAIN_TAB_TRANSLATION_KEY))
                .icon(() -> new ItemStack(iconItem))
                .displayItems((parameters, output) -> {
                    for (Item item : displayItems) {
                        output.accept(item);
                    }
                })
                .build();
    }
}
