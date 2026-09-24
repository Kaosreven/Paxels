package io.github.kaosreven.paxels.events;

import io.github.kaosreven.paxels.items.*;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.modificationstation.stationapi.api.event.registry.ItemRegistryEvent;
import net.modificationstation.stationapi.api.item.tool.ToolLevel;
import net.modificationstation.stationapi.api.item.tool.ToolMaterialFactory;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.util.Identifier;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;

import static io.github.kaosreven.aetherex.item.AetherExItems.PhoenixTools;
import static io.github.kaosreven.paxels.Paxels.*;

public class ItemListener {
    @Entrypoint.Namespace
    public static Namespace MOD_ID = Null.get();
    public static Item WoodPaxel;
    public static Item StonePaxel;
    public static Item IronPaxel;
    public static Item GoldPaxel;
    public static Item DiamondPaxel;
    public static Item SkyrootPaxel;
    public static Item HolystonePaxel;
    public static Item ZanitePaxel;
    public static Item GravititePaxel;
    public static Item ValkyriePaxel;
    public static Item PhoenixPaxel;
    public static Item RefinedPaxel;
    public static Item PumpkinPaxel;

    public static final ToolMaterial soulforgedSteelMaterial = ToolMaterialFactory.create("soulforged_steel", 3, 2250, 12F, 8).toolLevel(ToolLevel.getNumeric(3));

    @EventListener
    public void registerItems(ItemRegistryEvent event) {
        WoodPaxel = (new ItemGenericPaxel(Identifier.of(MOD_ID, "wood_paxel"), ToolMaterial.WOOD)).setTranslationKey(MOD_ID, "wood_paxel");
        StonePaxel = (new ItemGenericPaxel(Identifier.of(MOD_ID, "stone_paxel"), ToolMaterial.STONE)).setTranslationKey(MOD_ID, "stone_paxel");
        IronPaxel = (new ItemGenericPaxel(Identifier.of(MOD_ID, "iron_paxel"), ToolMaterial.IRON)).setTranslationKey(MOD_ID, "iron_paxel");
        GoldPaxel = (new ItemGenericPaxel(Identifier.of(MOD_ID, "gold_paxel"), ToolMaterial.GOLD)).setTranslationKey(MOD_ID, "gold_paxel");
        DiamondPaxel = (new ItemGenericPaxel(Identifier.of(MOD_ID, "diamond_paxel"), ToolMaterial.DIAMOND)).setTranslationKey(MOD_ID, "diamond_paxel");
        if (isAetherPresent) {
            SkyrootPaxel = (new ItemGenericPaxel(Identifier.of(MOD_ID, "skyroot_paxel"), ToolMaterial.WOOD)).setTranslationKey(MOD_ID, "skyroot_paxel");
            HolystonePaxel = (new ItemHolystonePaxel(Identifier.of(MOD_ID, "holystone_paxel"), ToolMaterial.STONE)).setTranslationKey(MOD_ID, "holystone_paxel");
            ZanitePaxel = (new ItemZanitePaxel(Identifier.of(MOD_ID, "zanite_paxel"), ToolMaterial.IRON)).setTranslationKey(MOD_ID, "zanite_paxel");
            GravititePaxel = (new ItemGravititePaxel(Identifier.of(MOD_ID, "gravitite_paxel"), ToolMaterial.DIAMOND)).setTranslationKey(MOD_ID, "gravitite_paxel");
            ValkyriePaxel = (new ItemValkyriePaxel(Identifier.of(MOD_ID, "valkyrie_paxel"), ToolMaterial.DIAMOND)).setTranslationKey(MOD_ID, "valkyrie_paxel");
        }
        if (isBTWPresent) {
            RefinedPaxel = (new ItemReinforcedPaxel(Identifier.of(MOD_ID, "refined_paxel"), soulforgedSteelMaterial)).setTranslationKey(MOD_ID, "refined_paxel");
        }
        if (isAetherExPresent) {
            PhoenixPaxel = (new ItemPhoenixPaxel(Identifier.of(MOD_ID, "phoenix_paxel"), PhoenixTools)).setTranslationKey(MOD_ID, "phoenix_paxel");
        }
    }
}
