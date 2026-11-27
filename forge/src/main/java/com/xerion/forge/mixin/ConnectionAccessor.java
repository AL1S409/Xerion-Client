package com.xerion.forge.mixin;

import io.netty.channel.Channel;
import net.minecraft.network.Connection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Connection.class)
public interface ConnectionAccessor {
    // Remapped to SRG for production by xerion.forge.refmap.json.
    @Accessor("channel")
    Channel xerion$channel();
}
