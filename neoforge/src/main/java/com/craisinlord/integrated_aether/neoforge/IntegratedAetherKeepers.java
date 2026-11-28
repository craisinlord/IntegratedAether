package com.craisinlord.integrated_aether.neoforge;

import com.craisinlord.integrated_aether.IntegratedAether;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

public final class IntegratedAetherKeepers {
    private IntegratedAetherKeepers() {
    }

    public static void register() {
        NeoForge.EVENT_BUS.addListener(IntegratedAetherKeepers::onDamage);
        NeoForge.EVENT_BUS.addListener(IntegratedAetherKeepers::onTarget);
    }

    private static void onDamage(LivingIncomingDamageEvent event) {
        if (IntegratedAether.isKeeper(event.getEntity()) && IntegratedAether.isKeeper(event.getSource().getEntity())) {
            event.setCanceled(true);
        }
    }

    private static void onTarget(LivingChangeTargetEvent event) {
        if (IntegratedAether.isKeeper(event.getEntity()) && IntegratedAether.isKeeper(event.getNewAboutToBeSetTarget())) {
            event.setCanceled(true);
        }
    }
}
