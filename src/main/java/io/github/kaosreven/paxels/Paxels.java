package io.github.kaosreven.paxels;

import io.github.kaosreven.paxels.events.LoreListener;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.modificationstation.stationapi.api.util.Namespace;

public class Paxels implements ModInitializer {
    @SuppressWarnings("UnstableApiUsage")
    public static final Namespace NAMESPACE = Namespace.resolve();

    public static boolean isAetherPresent = FabricLoader.getInstance().isModLoaded("aether");
    public static boolean isBTWPresent = FabricLoader.getInstance().isModLoaded("wolves");
    public static boolean isAetherExPresent = FabricLoader.getInstance().isModLoaded("aetherex");

    @Override
    public void onInitialize() {
        if (isAetherPresent && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            LoreListener.registerAetherLore();
        }
        if (isAetherExPresent && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            LoreListener.registerAetherExLore();
        }
    }
}
