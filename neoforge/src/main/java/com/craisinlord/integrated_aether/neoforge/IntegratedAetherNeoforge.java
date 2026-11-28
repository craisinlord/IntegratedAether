package com.craisinlord.integrated_aether.neoforge;

import com.craisinlord.integrated_aether.IntegratedAether;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(IntegratedAether.MODID)
public class IntegratedAetherNeoforge {
    public IntegratedAetherNeoforge(IEventBus modEventBus, ModContainer modContainer) {
        IntegratedAetherNeoforgeRegistries.register(modEventBus);
        IntegratedAetherKeepers.register();
    }
}
