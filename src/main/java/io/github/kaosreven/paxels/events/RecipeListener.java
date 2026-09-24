package io.github.kaosreven.paxels.events;

import io.github.kaosreven.aetherex.item.AetherExItems;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.event.recipe.RecipeRegisterEvent;
import net.modificationstation.stationapi.api.recipe.CraftingRegistry;
import com.matthewperiut.aether.item.AetherItems;
import net.modificationstation.stationapi.api.registry.ItemRegistry;
import net.modificationstation.stationapi.api.tag.TagKey;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.Objects;

import static io.github.kaosreven.paxels.Paxels.*;
import static net.kozibrodka.wolves.events.RecipeListener.addAnvilRecipe;

public class RecipeListener {
    @EventListener
    public void registerRecipes(RecipeRegisterEvent event) {
        RecipeRegisterEvent.Vanilla type = RecipeRegisterEvent.Vanilla.fromType(event.recipeId);
        if (Objects.requireNonNull(type) == RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.WoodPaxel, 1), "ABC", " Y ", " Y ", 'A', Item.WOODEN_AXE, 'B', Item.WOODEN_PICKAXE, 'C', Item.WOODEN_SHOVEL, 'Y', TagKey.of(ItemRegistry.KEY, Identifier.of("c:sticks/wooden")));
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.StonePaxel, 1), "ABC", " Y ", " Y ", 'A', Item.STONE_AXE, 'B', Item.STONE_PICKAXE, 'C', Item.STONE_SHOVEL, 'Y', TagKey.of(ItemRegistry.KEY, Identifier.of("c:sticks/wooden")));
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.IronPaxel, 1), "ABC", " Y ", " Y ", 'A', Item.IRON_AXE, 'B', Item.IRON_PICKAXE, 'C', Item.IRON_SHOVEL, 'Y', TagKey.of(ItemRegistry.KEY, Identifier.of("c:sticks/wooden")));
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.GoldPaxel, 1), "ABC", " Y ", " Y ", 'A', Item.GOLDEN_AXE, 'B', Item.GOLDEN_PICKAXE, 'C', Item.GOLDEN_SHOVEL, 'Y', TagKey.of(ItemRegistry.KEY, Identifier.of("c:sticks/wooden")));
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.DiamondPaxel, 1), "ABC", " Y ", " Y ", 'A', Item.DIAMOND_AXE, 'B', Item.DIAMOND_PICKAXE, 'C', Item.DIAMOND_SHOVEL, 'Y', TagKey.of(ItemRegistry.KEY, Identifier.of("c:sticks/wooden")));
            if (isAetherPresent) {
                CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.SkyrootPaxel, 1), "ABC", " Y ", " Y ", 'A', AetherItems.AxeSkyroot, 'B', AetherItems.PickSkyroot, 'C', AetherItems.ShovelSkyroot, 'Y', AetherItems.Stick);
                CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.HolystonePaxel, 1), "ABC", " Y ", " Y ", 'A', AetherItems.AxeHolystone, 'B', AetherItems.PickHolystone, 'C', AetherItems.ShovelHolystone, 'Y', AetherItems.Stick);
                CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.ZanitePaxel, 1), "ABC", " Y ", " Y ", 'A', AetherItems.AxeZanite, 'B', AetherItems.PickZanite, 'C', AetherItems.ShovelZanite, 'Y', AetherItems.Stick);
                CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.GravititePaxel, 1), "ABC", " Y ", " Y ", 'A', AetherItems.AxeGravitite, 'B', AetherItems.PickGravitite, 'C', AetherItems.ShovelGravitite, 'Y', AetherItems.Stick);
                CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.ValkyriePaxel, 1), "ABC", " Y ", " Y ", 'A', AetherItems.AxeValkyrie, 'B', AetherItems.PickValkyrie, 'C', AetherItems.ShovelValkyrie, 'Y', AetherItems.Stick);
            }
            if (isBTWPresent) {
                addAnvilRecipe(new ItemStack(ItemListener.RefinedPaxel, 1), new Object[]{
                        "ABC", " Y ", " Y ", 'A', net.kozibrodka.wolves.events.ItemListener.refinedAxe, 'B', net.kozibrodka.wolves.events.ItemListener.refinedPickAxe, 'C', net.kozibrodka.wolves.events.ItemListener.refinedShovel, 'Y', net.kozibrodka.wolves.events.ItemListener.haft
                });
            }
            if (isAetherExPresent) {
                CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.PhoenixPaxel, 1), "ABC", " Y ", " Y ", 'A', AetherExItems.PhoenixAxe, 'B', AetherExItems.PhoenixPick, 'C', AetherExItems.PhoenixShovel, 'Y', TagKey.of(ItemRegistry.KEY, Identifier.of("c:obsidians")));
            }
        }
    }
}
