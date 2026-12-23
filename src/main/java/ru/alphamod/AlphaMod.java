package ru.alphamod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import ru.alphamod.item.ModItems;

public class AlphaMod implements ModInitializer {
    public static final String MOD_ID = "alphamod";

    public static Identifier id(String path) {
        return new Identifier(MOD_ID, path);
    }

    public static ItemGroup ALPHAMOD_GROUP;

    @Override
    public void onInitialize() {
        ModItems.register();

        ALPHAMOD_GROUP = Registry.register(
                Registries.ITEM_GROUP,
                id("main"),
                FabricItemGroup.builder()
                        .displayName(Text.translatable("itemGroup.alphamod.main"))
                        .icon(() -> new ItemStack(ModItems.CAMERA))
                        .entries((context, entries) -> {
                            entries.add(ModItems.CAMERA);
                            entries.add(ModItems.FILM);
                            entries.add(ModItems.PHOTO);
                            entries.add(ModItems.BINOCULARS);
                        })
                        .build()
        );
    }
}
