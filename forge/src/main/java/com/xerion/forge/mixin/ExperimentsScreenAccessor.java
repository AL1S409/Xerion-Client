package com.xerion.forge.mixin;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.ExperimentsScreen;
import net.minecraft.server.packs.repository.PackRepository;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.function.Consumer;

@Mixin(ExperimentsScreen.class)
public interface ExperimentsScreenAccessor {
    @Accessor("parent")
    Screen xerion$getParent();

    @Accessor("packRepository")
    PackRepository xerion$getPackRepository();

    @Accessor("output")
    Consumer<PackRepository> xerion$getOutput();
}
