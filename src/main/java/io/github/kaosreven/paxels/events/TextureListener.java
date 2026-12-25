package io.github.kaosreven.paxels.events;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;

import static io.github.kaosreven.paxels.Paxels.*;

public class TextureListener {
    @EventListener
    public static void registerTextures(TextureRegisterEvent event) {
        setItemTextures();
    }

    public static void setItemTextures() {
        ItemListener.WoodPaxel.setTexture(NAMESPACE.id("item/WoodPaxel"));
        ItemListener.StonePaxel.setTexture(NAMESPACE.id("item/StonePaxel"));
        ItemListener.IronPaxel.setTexture(NAMESPACE.id("item/IronPaxel"));
        ItemListener.GoldPaxel.setTexture(NAMESPACE.id("item/GoldPaxel"));
        ItemListener.DiamondPaxel.setTexture(NAMESPACE.id("item/DiamondPaxel"));
        if (isAetherPresent) {
            ItemListener.SkyrootPaxel.setTexture(NAMESPACE.id("item/ModCompat/Aether/SkyrootPaxel"));
            ItemListener.HolystonePaxel.setTexture(NAMESPACE.id("item/ModCompat/Aether/HolystonePaxel"));
            ItemListener.ZanitePaxel.setTexture(NAMESPACE.id("item/ModCompat/Aether/ZanitePaxel"));
            ItemListener.GravititePaxel.setTexture(NAMESPACE.id("item/ModCompat/Aether/GravititePaxel"));
            ItemListener.ValkyriePaxel.setTexture(NAMESPACE.id("item/ModCompat/Aether/ValkyriePaxel"));
        }
        if (isBTWPresent) {
            ItemListener.RefinedPaxel.setTexture(NAMESPACE.id("item/ModCompat/ReinforcedPaxel"));
        }
        if (isAetherExPresent) {
            ItemListener.PhoenixPaxel.setTexture(NAMESPACE.id("item/ModCompat/AetherEx/PhoenixPaxel"));
        }
    }
}