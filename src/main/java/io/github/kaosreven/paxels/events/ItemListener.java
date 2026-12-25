package io.github.kaosreven.paxels.events;

import io.github.kaosreven.paxels.items.*;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.modificationstation.stationapi.api.event.registry.ItemRegistryEvent;
import net.modificationstation.stationapi.api.item.tool.ToolLevel;
import net.modificationstation.stationapi.api.item.tool.ToolMaterialFactory;

import static io.github.kaosreven.aetherex.item.AetherExItems.PhoenixTools;
import static io.github.kaosreven.paxels.Paxels.*;

public class ItemListener {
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
        WoodPaxel = (new ItemGenericPaxel(NAMESPACE.id("wood_paxel"), ToolMaterial.WOOD));
        StonePaxel = (new ItemGenericPaxel(NAMESPACE.id("stone_paxel"), ToolMaterial.STONE));
        IronPaxel = (new ItemGenericPaxel(NAMESPACE.id("iron_paxel"), ToolMaterial.IRON));
        GoldPaxel = (new ItemGenericPaxel(NAMESPACE.id("gold_paxel"), ToolMaterial.GOLD));
        DiamondPaxel = (new ItemGenericPaxel(NAMESPACE.id("diamond_paxel"), ToolMaterial.DIAMOND));
        if (isAetherPresent) {
            SkyrootPaxel = (new ItemGenericPaxel(NAMESPACE.id("skyroot_paxel"), ToolMaterial.WOOD));
            HolystonePaxel = (new ItemHolystonePaxel(NAMESPACE.id("holystone_paxel"), ToolMaterial.STONE));
            ZanitePaxel = (new ItemZanitePaxel(NAMESPACE.id("zanite_paxel"), ToolMaterial.IRON));
            GravititePaxel = (new ItemGravititePaxel(NAMESPACE.id("gravitite_paxel"), ToolMaterial.DIAMOND));
            ValkyriePaxel = (new ItemValkyriePaxel(NAMESPACE.id("valkyrie_paxel"), ToolMaterial.DIAMOND));
        }
        if (isBTWPresent) {
            RefinedPaxel = (new ItemReinforcedPaxel(NAMESPACE.id("refined_paxel"), soulforgedSteelMaterial));
        }
        if (isAetherExPresent) {
            PhoenixPaxel = (new ItemPhoenixPaxel(NAMESPACE.id("phoenix_paxel"), PhoenixTools));
        }
    }
}
