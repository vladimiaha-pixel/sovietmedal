package com.sovietmedals.item;

import com.sovietmedals.SovietMedalsMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.Function;

public class ModItems {
    public static final Item ORDER_RED_BANNER = register("order_red_banner",
            props -> new SovietMedalItem("order_red_banner", ArmorMaterials.IRON, props));
    public static final Item ORDER_GLORY_1 = register("order_glory_1",
            props -> new SovietMedalItem("order_glory_1", ArmorMaterials.GOLD, props));
    public static final Item ORDER_GLORY_2 = register("order_glory_2",
            props -> new SovietMedalItem("order_glory_2", ArmorMaterials.IRON, props));
    public static final Item ORDER_GLORY_3 = register("order_glory_3",
            props -> new SovietMedalItem("order_glory_3", ArmorMaterials.IRON, props));
    public static final Item MEDAL_COURAGE = register("medal_courage",
            props -> new SovietMedalItem("medal_courage", ArmorMaterials.IRON, props));
    public static final Item ORDER_RED_STAR = register("order_red_star",
            props -> new SovietMedalItem("order_red_star", ArmorMaterials.DIAMOND, props));

    public static final CreativeModeTab SOVIET_MEDALS_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath(SovietMedalsMod.MOD_ID, "medals_tab"),
            FabricItemGroup.builder()
                    .title(Component.translatable("itemGroup.sovietmedals.medals_tab"))
                    .icon(() -> new ItemStack(ORDER_RED_STAR))
                    .displayItems((context, entries) -> {
                        entries.accept(ORDER_RED_BANNER);
                        entries.accept(ORDER_GLORY_1);
                        entries.accept(ORDER_GLORY_2);
                        entries.accept(ORDER_GLORY_3);
                        entries.accept(MEDAL_COURAGE);
                        entries.accept(ORDER_RED_STAR);
                    })
                    .build()
    );

    private static Item register(String name, Function<Item.Properties, Item> factory) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SovietMedalsMod.MOD_ID, name);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(new Item.Properties().setId(key)));
    }

    public static void registerModItems() {
        SovietMedalsMod.LOGGER.info("Registering Soviet Medals 3D 1K...");
    }
}
