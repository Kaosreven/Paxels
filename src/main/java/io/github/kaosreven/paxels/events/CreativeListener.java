package io.github.kaosreven.paxels.events;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.item.ItemStack;
import paulevs.bhcreative.api.CreativeTab;
import paulevs.bhcreative.api.SimpleTab;
import paulevs.bhcreative.registry.TabRegistryEvent;

import static io.github.kaosreven.paxels.Paxels.*;
import static io.github.kaosreven.paxels.events.ItemListener.MOD_ID;

public class CreativeListener {
    public static CreativeTab Paxels;

    @EventListener
    public void onTabInit(TabRegistryEvent event){
        Paxels = new SimpleTab(MOD_ID.id("paxels"), ItemListener.IronPaxel);
        event.register(Paxels);
        Paxels.addItem(new ItemStack(ItemListener.WoodPaxel, 1));
        Paxels.addItem(new ItemStack(ItemListener.StonePaxel, 1));
        Paxels.addItem(new ItemStack(ItemListener.IronPaxel, 1));
        Paxels.addItem(new ItemStack(ItemListener.GoldPaxel, 1));
        Paxels.addItem(new ItemStack(ItemListener.DiamondPaxel, 1));
        if (isAetherPresent) {
            Paxels.addItem(new ItemStack(ItemListener.SkyrootPaxel, 1));
            Paxels.addItem(new ItemStack(ItemListener.HolystonePaxel, 1));
            Paxels.addItem(new ItemStack(ItemListener.ZanitePaxel, 1));
            Paxels.addItem(new ItemStack(ItemListener.GravititePaxel, 1));
            Paxels.addItem(new ItemStack(ItemListener.ValkyriePaxel, 1));
        }
        if (isBTWPresent) {
            Paxels.addItem(new ItemStack(ItemListener.RefinedPaxel, 1));
        }
        if (isAetherExPresent) {
            Paxels.addItem(new ItemStack(ItemListener.PhoenixPaxel, 1));
        }
    }
}