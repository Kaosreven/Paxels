package io.github.kaosreven.paxels.events;

import com.matthewperiut.aether.client.gui.GuiLore;

import static com.matthewperiut.aether.client.gui.GuiLore.lores;

public class LoreListener {
    public static void registerAetherLore() {
        lores.add(new GuiLore.Lore(ItemListener.WoodPaxel, "Wooden Paxel", "All in one", "multipurpose tool.", "Very Slow Speed", "Few Uses", "", "", 0));
        lores.add(new GuiLore.Lore(ItemListener.StonePaxel, "Stone Paxel", "All in one", "multipurpose tool.", "Slow Speed", "Average Uses", "", "", 0));
        lores.add(new GuiLore.Lore(ItemListener.IronPaxel, "Iron Paxel", "All in one", "multipurpose tool.", "Normal Speed", "Many Uses", "", "", 0));
        lores.add(new GuiLore.Lore(ItemListener.DiamondPaxel, "Diamond Paxel", "All in one", "multipurpose tool.", "Fast Speed", "Very Many Uses", "", "", 0));
        lores.add(new GuiLore.Lore(ItemListener.GoldPaxel, "Gold Paxel", "All in one", "multipurpose tool.", "Very Fast Speed", "Very Few Uses", "", "", 0));
        lores.add(new GuiLore.Lore(ItemListener.SkyrootPaxel, "Skyroot Paxel", "All in one", "multipurpose tool.", "Gives", "double drops.", "Very Slow Speed", "Few Uses", 2));
        lores.add(new GuiLore.Lore(ItemListener.HolystonePaxel, "Holystone Paxel", "All in one", "multipurpose tool.", "Randomly gives", "extra ambrosium.", "Slow Speed", "Average Uses", 2));
        lores.add(new GuiLore.Lore(ItemListener.ZanitePaxel, "Zanite Paxel", "All in one", "multipurpose tool.", "Power increases", "with damage.", "Normal Speed", "Many Uses", 2));
        lores.add(new GuiLore.Lore(ItemListener.GravititePaxel, "Gravitite Paxel", "All in one", "multipurpose tool.", "Right click will", "lift blocks.", "Fast Speed", "Very Many Uses", 2));
        lores.add(new GuiLore.Lore(ItemListener.ValkyriePaxel, "\247aValkyrie Paxel", "A powerful multitool.", "Forged by combining", "all the tools of", "the Valkyries.", "Has extended reach.", "", 2));
    }

    public static void registerAetherExLore() {
        lores.add(new GuiLore.Lore(ItemListener.PhoenixPaxel, "\247aPhoenix Paxel", "Smelts all stuff.", "Yay!", "", "", "", "", 2));
    }
}
