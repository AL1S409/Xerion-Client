package com.xerion.forge.mixin;

import net.minecraft.client.gui.screens.CreateBuffetWorldScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.function.Consumer;

@Mixin(CreateBuffetWorldScreen.class)
public interface CreateBuffetWorldScreenAccessor {
    @Accessor("parent")
    Screen xerion$getParent();

    @Accessor("applySettings")
    Consumer<Holder<Biome>> xerion$getApplySettings();

    @Accessor("biomes")
    Registry<Biome> xerion$getBiomes();

    @Accessor("biome")
    Holder<Biome> xerion$getBiome();
}
