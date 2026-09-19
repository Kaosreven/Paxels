package io.github.kaosreven.paxels.items;

import net.minecraft.block.Block;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.hit.HitResultType;
import net.modificationstation.stationapi.api.item.CustomReachProvider;
import net.modificationstation.stationapi.api.util.Identifier;

public class ItemValkyriePaxel extends ItemGenericPaxel implements CustomReachProvider {
    public ItemValkyriePaxel(Identifier identifier, ToolMaterial material) {
        super(identifier, material);
    }

    @Override
    public double getReach(ItemStack itemInstance, PlayerEntity player, HitResultType type, double currentReach) {
        return 10.f;
    }
}
