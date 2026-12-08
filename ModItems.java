package com.cozy.panetonedelight.registry;

import com.cozy.panetonedelight.PanettoneDelight;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PanettoneDelight.MOD_ID);

    // Ingredientes base y toppings
    public static final DeferredItem<Item> CANDIED_FRUIT = ITEMS.register("candied_fruit",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(3).saturationModifier(0.3F).fast().build())));

    public static final DeferredItem<Item> CHOCOLATE_CHIPS = ITEMS.register("chocolate_chips",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.3F).fast().build())));

    public static final DeferredItem<Item> SWEET_GLAZE = ITEMS.register("sweet_glaze",
            () -> new Item(new Item.Properties().craftRemainder(Items.GLASS_BOTTLE)));

    // Masas en bowl
    public static final DeferredItem<Item> BASE_DOUGH_BOWL = ITEMS.register("base_dough_bowl",
            () -> new Item(new Item.Properties().stacksTo(16).craftRemainder(Items.BOWL)));

    public static final DeferredItem<Item> PANETTONE_DOUGH_BOWL = ITEMS.register("panettone_dough_bowl",
            () -> new Item(new Item.Properties().stacksTo(16).craftRemainder(Items.BOWL)));

    public static final DeferredItem<Item> CHOCOTONE_DOUGH_BOWL = ITEMS.register("chocotone_dough_bowl",
            () -> new Item(new Item.Properties().stacksTo(16).craftRemainder(Items.BOWL)));

    // Crudos en molde
    public static final DeferredItem<Item> RAW_PANETTONE = ITEMS.register("raw_panettone",
            () -> new Item(new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> RAW_CHOCOTONE = ITEMS.register("raw_chocotone",
            () -> new Item(new Item.Properties().stacksTo(16)));

    // Bloques / Panetones Enteros
    public static final DeferredItem<Item> PANETTONE = ITEMS.register("panettone",
            () -> new BlockItem(ModBlocks.PANETTONE_BLOCK.get(), new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> CHOCOTONE = ITEMS.register("chocotone",
            () -> new BlockItem(ModBlocks.CHOCOTONE_BLOCK.get(), new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> GLAZED_PANETTONE = ITEMS.register("glazed_panettone",
            () -> new BlockItem(ModBlocks.GLAZED_PANETTONE_BLOCK.get(), new Item.Properties().stacksTo(16)));

    // Rebanadas con efectos cozy distintos
    public static final DeferredItem<Item> PANETTONE_SLICE = ITEMS.register("panettone_slice",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(6).saturationModifier(0.7F)
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 160, 0), 1.0F)
                    .build())));

    public static final DeferredItem<Item> CHOCOTONE_SLICE = ITEMS.register("chocotone_slice",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(6).saturationModifier(0.75F)
                    .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 240, 0), 1.0F)
                    .build())));

    public static final DeferredItem<Item> GLAZED_PANETTONE_SLICE = ITEMS.register("glazed_panettone_slice",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(7).saturationModifier(0.8F)
                    .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 400, 0), 1.0F)
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 120, 0), 1.0F)
                    .build())));

    // Bebida cozy
    public static final DeferredItem<Item> HOT_CHOCOLATE_MUG = ITEMS.register("hot_chocolate_mug",
            () -> new Item(new Item.Properties().stacksTo(16).food(new FoodProperties.Builder()
                    .nutrition(5).saturationModifier(0.6F).alwaysEdible()
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 100, 0), 1.0F)
                    .build())));
}
