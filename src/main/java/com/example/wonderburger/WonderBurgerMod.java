package com.example.wonderburger;

import com.example.wonderburger.item.WonderBurgerItem;
import net.fabricmc.api.ModInitializer;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

public class WonderBurgerMod implements ModInitializer {
    public static final String MOD_ID = "wonderburger";

    public static final FoodComponent WONDER_BURGER_FOOD = new FoodComponent.Builder()
            .hunger(10)
            .saturationModifier(1.2f)
            .alwaysEdible()
            .build();

    public static final Item WONDER_BURGER = Registry.register(
            Registry.ITEM,
            new Identifier(MOD_ID, "wonder_burger"),
            new WonderBurgerItem(new Item.Settings()
                    .group(ItemGroup.FOOD)
                    .food(WONDER_BURGER_FOOD)
                    .maxCount(16))
    );

    @Override
    public void onInitialize() {
        System.out.println("Wonder Burger Mod initialized for Fabric 1.16.5!");
    }
}
