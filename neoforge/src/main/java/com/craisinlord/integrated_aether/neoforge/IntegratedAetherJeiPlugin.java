package com.craisinlord.integrated_aether.neoforge;

import com.craisinlord.integrated_aether.IntegratedAether;
import com.craisinlord.integrated_aether.item.IntegratedAetherItems;
import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

@JeiPlugin
public final class IntegratedAetherJeiPlugin implements IModPlugin {
    private static final ResourceLocation UID = IntegratedAether.id("jei");
    private static final List<ResourceLocation> INFO_ITEMS = List.of(
            IntegratedAetherItems.HOUR_OF_TIDES_ID,
            IntegratedAetherItems.HOUR_OF_WINDS_ID,
            IntegratedAetherItems.HOUR_OF_SUNS_ID,
            IntegratedAetherItems.MERIDIAN_KEY_ID
    );

    @Override
    public ResourceLocation getPluginUid() {
        return UID;
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        for (ResourceLocation id : INFO_ITEMS) {
            ItemStack stack = new ItemStack(BuiltInRegistries.ITEM.get(id));
            registration.addIngredientInfo(stack, VanillaTypes.ITEM_STACK, Component.translatable("jei." + id.getNamespace() + ".info." + id.getPath()));
        }
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime runtime) {
        ItemStack seal = new ItemStack(BuiltInRegistries.ITEM.get(IntegratedAetherItems.KEEPERS_SEAL_ID));
        runtime.getIngredientManager().removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, List.of(seal));
    }
}
