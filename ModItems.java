package com.example.protivogaz;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ProtivogazMod.MODID);

    /** 14 противогазов. id совпадает с именем текстуры иконки и текстуры на голове. */
    public static final String[] MASK_IDS = {
            "gp5", "gp4u", "gp7", "pmk1", "pmk2", "pbf_homyak", "pmg_nerekhta",
            "shms", "prv_u", "pmg2", "mm1", "ppm88", "pdf_d", "ip4m"
    };

    public static final Map<String, RegistryObject<Item>> MASKS = new LinkedHashMap<>();

    static {
        for (String id : MASK_IDS) {
            MASKS.put(id, ITEMS.register(id, () -> new GasMaskItem(id)));
        }
    }

    public static final RegistryObject<Item> WRENCH = ITEMS.register("wrench",
            () -> new Item(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> PU2 = ITEMS.register("pu2",
            () -> new PU2Item(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> PU2_CARTRIDGE = ITEMS.register("pu2_cartridge",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> HERMODOOR = ITEMS.register("hermodoor",
            () -> new BlockItem(ModBlocks.HERMODOOR.get(), new Item.Properties()));
}
