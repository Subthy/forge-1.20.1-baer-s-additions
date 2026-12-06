package net.subthy.baersadditions.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.subthy.baersadditions.BaersAdditions;
import net.subthy.baersadditions.item.custom.*;
import net.subthy.baersadditions.sound.ModJukeboxSongs;

import java.util.List;
import java.util.stream.IntStream;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(BaersAdditions.MOD_ID);

    // Added items
    public static final DeferredItem<Item> Platinum_Ingot = ITEMS.register("platinum_ingot",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> Raw_Platinum = ITEMS.register("raw_platinum",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> Platinum_Nugget = ITEMS.register("platinum_nugget",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BaerCraft_Server_Tome = ITEMS.register("baercraft_servers_tome",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> Vial_Bottle = ITEMS.register("vial_bottle",
            () -> new Vial_Bottle(new Item.Properties()));

    public static final DeferredItem<Item> BaerCraft_Tome = ITEMS.register("baercraft_tome",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> Blood_Concentrate = ITEMS.register("blood_concentrate",
            () -> new BloodConcentrate(new Item.Properties().food(ModFoods.Blood_Concentrate)));

    public static final DeferredItem<Item> Death_Concentrate = ITEMS.register("death_concentrate",
            () -> new DeathConcentrate(new Item.Properties().food(ModFoods.Death_Concentrate)));

    public static final DeferredItem<Item> Fire_Concentrate = ITEMS.register("fire_concentrate",
            () -> new FireConcentrate(new Item.Properties().food(ModFoods.Fire_Concentrate)));

    public static final DeferredItem<Item> Overworld_Concentrate = ITEMS.register("overworld_concentrate",
            () -> new OverworldConcentrate(new Item.Properties().food(ModFoods.Overworld_Concentrate)));

    public static final DeferredItem<Item> Oxygen_Concentrate = ITEMS.register("oxygen_concentrate",
            () -> new OxygenConcentrate(new Item.Properties().food(ModFoods.Oxygen_Concentrate)));

    public static final DeferredItem<Item> Oxytocin_Concentrate = ITEMS.register("oxytocin_concentrate",
            () -> new OxytocinConcentrate(new  Item.Properties().food(ModFoods.Oxytocin_Concentrate)));

    public static final DeferredItem<Item> Nether_Concentrate = ITEMS.register("nether_concentrate",
            () -> new NetherConcentrate(new Item.Properties().food(ModFoods.Nether_Concentrate)));

    public static final DeferredItem<Item> Experience_Concentrate = ITEMS.register("experience_concentrate",
            () -> new ExperienceConcentrate(new Item.Properties().food((ModFoods.Experience_Concentrate))));

    public static final DeferredItem<Item> Dragon_Concentrate = ITEMS.register("dragon_concentrate",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> Rainbow_Road = ITEMS.register("rainbow_road",
            () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.Rainbow_Road)));

    public static final DeferredItem<Item> Copper_Coin = ITEMS.register("copper_coin",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> Iron_Coin = ITEMS.register("iron_coin",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> Gold_Coin = ITEMS.register("gold_coin",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> Netherite_Coin = ITEMS.register("netherite_coin",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> WorldEdit_Wand = ITEMS.register("worldedit_wand_item",
            () -> new Item(new Item.Properties().stacksTo(1)));

    public static final List<DeferredItem<Item>> WorldEdit_Brushes = IntStream.range(0, 9)
            .mapToObj(i -> ITEMS.register("worldedit_brush_" + i,
                    () -> new Item(new Item.Properties().stacksTo(1))))
            .toList();

    public static void register(IEventBus eventBus) {
        ITEMS.register((eventBus));
    }
}
