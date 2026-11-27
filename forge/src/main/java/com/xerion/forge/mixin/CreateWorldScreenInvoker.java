package com.xerion.forge.mixin;

import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.world.level.WorldDataConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(CreateWorldScreen.class)
public interface CreateWorldScreenInvoker {
    @Invoker("onCreate")
    void xerion$createWorld();

    @Invoker("openExperimentsScreen")
    void xerion$openExperiments(WorldDataConfiguration configuration);

    @Invoker("openDataPackSelectionScreen")
    void xerion$openDataPacks(WorldDataConfiguration configuration);
}
