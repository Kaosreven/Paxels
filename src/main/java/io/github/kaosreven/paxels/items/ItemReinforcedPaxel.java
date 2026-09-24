package io.github.kaosreven.paxels.items;

import net.minecraft.block.Block;
import net.minecraft.item.ToolMaterial;
import net.modificationstation.stationapi.api.util.Identifier;

public class ItemReinforcedPaxel extends ItemGenericPaxel {
    public ItemReinforcedPaxel(Identifier identifier, ToolMaterial material) {
        super(identifier, material);
    }

    @Override
    public boolean isSuitableFor(Block block) {
        return true;
    }
}
