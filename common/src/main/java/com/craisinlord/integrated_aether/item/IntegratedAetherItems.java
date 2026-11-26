package com.craisinlord.integrated_aether.item;

import com.craisinlord.integrated_aether.IntegratedAether;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public final class IntegratedAetherItems {
    public static final ResourceLocation HOUR_OF_TIDES_ID = IntegratedAether.id("hour_of_tides");
    public static final ResourceLocation HOUR_OF_WINDS_ID = IntegratedAether.id("hour_of_winds");
    public static final ResourceLocation HOUR_OF_SUNS_ID = IntegratedAether.id("hour_of_suns");
    public static final ResourceLocation KEEPERS_SEAL_ID = IntegratedAether.id("keepers_seal");
    public static final ResourceLocation MERIDIAN_KEY_ID = IntegratedAether.id("meridian_key");

    private IntegratedAetherItems() {
    }

    public static Item createHour() {
        return new Item(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant());
    }

    public static Item createKeepersSeal() {
        return new Item(new Item.Properties().rarity(Rarity.RARE).fireResistant());
    }

    public static Item createMeridianKey() {
        return new Item(new Item.Properties().rarity(Rarity.EPIC).fireResistant());
    }
}
