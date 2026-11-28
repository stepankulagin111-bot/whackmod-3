package com.whackmod;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemHammer extends Item {
    public ItemHammer() {
        setRegistryName(WhackMod.MODID, "hammer");
        setUnlocalizedName(WhackMod.MODID + ".hammer");
        setCreativeTab(CreativeTabs.TOOLS);
        setMaxStackSize(1);
    }
}
