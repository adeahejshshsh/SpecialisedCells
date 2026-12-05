package com.adeahejshshsh.specialisedcells;

import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public enum SCLang {
    OnlyEmptyCellsCanBeDisassembled,
    InvalidTag;

    public Component component() {
        return Component.translatable(getKey());
    }

    @NotNull
    public String getKey() {
        return SpecialisedCells.MODID + "." + name();
    }
}
