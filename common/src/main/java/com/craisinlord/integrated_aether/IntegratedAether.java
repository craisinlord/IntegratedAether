package com.craisinlord.integrated_aether;

import net.minecraft.resources.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class IntegratedAether {
    public static final String MODID = "integrated_aether";
    public static final Logger LOGGER = LogManager.getLogger();

    private IntegratedAether() {
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
