package io.github.kaosreven.paxels.events;

import net.fabricmc.loader.api.FabricLoader;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;
import static net.modificationstation.stationapi.api.util.Identifier.of;
import static io.github.kaosreven.paxels.events.ItemListener.MOD_ID;


public class TextureListener {
    @EventListener
    public static void registerTextures(TextureRegisterEvent event) {
        setItemTextures();
    }
    public static void setItemTextures() {
        ItemListener.WoodPaxel.setTexture(of(MOD_ID, "item/WoodPaxel"));
        ItemListener.StonePaxel.setTexture(of(MOD_ID, "item/StonePaxel"));
        ItemListener.IronPaxel.setTexture(of(MOD_ID, "item/IronPaxel"));
        ItemListener.GoldPaxel.setTexture(of(MOD_ID, "item/GoldPaxel"));
        ItemListener.DiamondPaxel.setTexture(of(MOD_ID, "item/DiamondPaxel"));
        if (FabricLoader.getInstance().isModLoaded("aether")) {
            ItemListener.SkyrootPaxel.setTexture(of(MOD_ID, "item/ModCompat/Aether/SkyrootPaxel"));
            ItemListener.HolystonePaxel.setTexture(of(MOD_ID, "item/ModCompat/Aether/HolystonePaxel"));
            ItemListener.ZanitePaxel.setTexture(of(MOD_ID, "item/ModCompat/Aether/ZanitePaxel"));
            ItemListener.GravititePaxel.setTexture(of(MOD_ID, "item/ModCompat/Aether/GravititePaxel"));
            ItemListener.ValkyriePaxel.setTexture(of(MOD_ID, "item/ModCompat/Aether/ValkyriePaxel"));
        }
    }
}