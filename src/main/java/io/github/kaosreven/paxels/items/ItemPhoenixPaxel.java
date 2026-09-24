package io.github.kaosreven.paxels.items;

import net.minecraft.block.Block;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.modificationstation.stationapi.api.util.Identifier;

import static io.github.kaosreven.aetherex.util.PhoenixDrop.dropSmelted;

public class ItemPhoenixPaxel extends ItemGenericPaxel {
    public ItemPhoenixPaxel(Identifier identifier, ToolMaterial material) {
        super(identifier, material);
    }

    @Override
    public boolean isSuitableFor(Block block) {
        return true;
    }

    @Override
    public boolean postMine(ItemStack stack, int blockId, int x, int y, int z, LivingEntity miner) {
        return dropSmelted(stack, blockId, x, y, z, miner);
    }
}
