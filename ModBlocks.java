package com.example.protivogaz;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

// ВАЖНО: класс HermDoorBlock здесь НЕ объявляется — он лежит в своём файле HermDoorBlock.java
public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, ProtivogazMod.MODID);

    public static final RegistryObject<Block> HERMODOOR = BLOCKS.register("hermodoor",
            () -> new HermDoorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(5.0F, 30.0F)
                    .sound(SoundType.METAL)
                    .noOcclusion()));

    /** Псевдоним под старое имя из вашего кода. */
    public static final RegistryObject<Block> HERMODOR = HERMODOOR;
}
