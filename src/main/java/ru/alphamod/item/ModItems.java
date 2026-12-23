package ru.alphamod.item;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import ru.alphamod.AlphaMod;

public final class ModItems {
    private ModItems() {}

    public static final Item CAMERA = new Item(new Item.Settings().maxCount(1));
    public static final Item FILM = new Item(new Item.Settings());
    public static final Item PHOTO = new Item(new Item.Settings().maxCount(1));
    public static final Item BINOCULARS = new BinocularsItem(new Item.Settings().maxCount(1));

    public static void register() {
        Registry.register(Registries.ITEM, AlphaMod.id("camera"), CAMERA);
        Registry.register(Registries.ITEM, AlphaMod.id("film"), FILM);
        Registry.register(Registries.ITEM, AlphaMod.id("photo"), PHOTO);
        Registry.register(Registries.ITEM, AlphaMod.id("binoculars"), BINOCULARS);
    }
}
