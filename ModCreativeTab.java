package com.example.protivogaz;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ProtivogazMod.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + ProtivogazMod.MODID))
                    .icon(() -> new ItemStack(ModItems.MASKS.get("gp5").get()))
                    .displayItems((params, out) -> {
                        ModItems.MASKS.values().forEach(m -> out.accept(m.get()));
                        out.accept(ModItems.WRENCH.get());
                        out.accept(ModItems.PU2.get());
                        out.accept(ModItems.PU2_CARTRIDGE.get());
                        out.accept(ModItems.HERMODOOR.get());
                    })
                    .build());
}
