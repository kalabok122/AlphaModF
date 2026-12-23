package ru.alphamod.item;

import net.minecraft.item.SpyglassItem;
import net.minecraft.item.Item;

/**
 * First iteration: uses Minecraft's native spyglass behavior.
 * Smooth mouse-wheel zoom will be added with a client-side input mixin.
 */
public class BinocularsItem extends SpyglassItem {
    public BinocularsItem(Item.Settings settings) {
        super(settings);
    }
}
