package com.craisinlord.integrated_aether;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class IntegratedAether {
    public static final String MODID = "integrated_aether";
    public static final String KEEPER_TAG = MODID + ".keeper_of_";
    public static final Logger LOGGER = LogManager.getLogger();

    public static boolean isKeeper(Entity entity) {
        return entity != null && entity.getTags().stream().anyMatch(tag -> tag.startsWith(KEEPER_TAG));
    }

    private IntegratedAether() {
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
