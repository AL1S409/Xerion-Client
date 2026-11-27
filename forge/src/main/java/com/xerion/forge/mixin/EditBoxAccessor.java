package com.xerion.forge.mixin;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import javax.annotation.Nullable;

@Mixin(EditBox.class)
public interface EditBoxAccessor {
    @Accessor("displayPos")
    int xerion$getDisplayPos();

    @Accessor("cursorPos")
    int xerion$getCursorPos();

    @Accessor("highlightPos")
    int xerion$getHighlightPos();

    @Accessor("frame")
    int xerion$getFrame();

    @Accessor("maxLength")
    int xerion$getMaxLength();

    @Accessor("isEditable")
    boolean xerion$isEditable();

    @Accessor("textColor")
    int xerion$getTextColor();

    @Accessor("textColorUneditable")
    int xerion$getTextColorUneditable();

    @Nullable
    @Accessor("hint")
    Component xerion$getHint();
}
