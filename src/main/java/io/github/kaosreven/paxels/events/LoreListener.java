package io.github.kaosreven.paxels.events;

import com.matthewperiut.aether.client.gui.GuiLore;

import static com.matthewperiut.aether.client.gui.GuiLore.lores;

public class LoreListener {
    public static void registerAetherLore() {
        lores.add(new GuiLore.Lore(ItemListener.Wood_Paxel, "Wooden Paxel", "All in one", "multipurpose tool.", "Very Slow Speed", "Few Uses", "", "", 0));
        lores.add(new GuiLore.Lore(ItemListener.Stone_Paxel, "Stone Paxel", "All in one", "multipurpose tool.", "Slow Speed", "Average Uses", "", "", 0));
        lores.add(new GuiLore.Lore(ItemListener.Iron_Paxel, "Iron Paxel", "All in one", "multipurpose tool.", "Normal Speed", "Many Uses", "", "", 0));
        lores.add(new GuiLore.Lore(ItemListener.Diamond_Paxel, "Diamond Paxel", "All in one", "multipurpose tool.", "Fast Speed", "Very Many Uses", "", "", 0));
        lores.add(new GuiLore.Lore(ItemListener.Gold_Paxel, "Gold Paxel", "All in one", "multipurpose tool.", "Very Fast Speed", "Very Few Uses", "", "", 0));
        lores.add(new GuiLore.Lore(ItemListener.Skyroot_Paxel, "Skyroot Paxel", "All in one", "multipurpose tool.", "Gives", "double drops.", "Very Slow Speed", "Few Uses", 2));
        lores.add(new GuiLore.Lore(ItemListener.Holystone_Paxel, "Holystone Paxel", "All in one", "multipurpose tool.", "Randomly gives", "extra ambrosium.", "Slow Speed", "Average Uses", 2));
        lores.add(new GuiLore.Lore(ItemListener.Zanite_Paxel, "Zanite Paxel", "All in one", "multipurpose tool.", "Power increases", "with damage.", "Normal Speed", "Many Uses", 2));
        lores.add(new GuiLore.Lore(ItemListener.Gravitite_Paxel, "Gravitite Paxel", "All in one", "multipurpose tool.", "Right click will", "lift blocks.", "Fast Speed", "Very Many Uses", 2));
    }
}
