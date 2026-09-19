package io.github.kaosreven.paxels;

import io.github.kaosreven.paxels.events.LoreListener;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class Paxels implements ModInitializer {
    @Override
    public void onInitialize() {
        if (FabricLoader.getInstance().isModLoaded("aether") && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            LoreListener.registerAetherLore();
        }
    }
}
