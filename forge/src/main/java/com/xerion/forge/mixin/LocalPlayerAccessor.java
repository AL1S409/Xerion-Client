package com.xerion.forge.mixin;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LocalPlayer.class)
public interface LocalPlayerAccessor {
    // Remapped to SRG for production by xerion.forge.refmap.json.
    @Accessor("positionReminder")
    int xerion$positionReminder();

    @Accessor("positionReminder")
    void xerion$setPositionReminder(int value);
}
