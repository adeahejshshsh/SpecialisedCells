package com.adeahejshshsh.specialisedcells.cells;

import appeng.api.config.IncludeExclude;
import appeng.api.storage.cells.ICellHandler;
import appeng.api.storage.cells.ISaveProvider;
import appeng.core.localization.GuiText;
import appeng.core.localization.Tooltips;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

/**
 * Basically a copy of {@link appeng.me.cells.BasicCellHandler} but with BasicCellInventory classes replaced.
 */
public class SpecialisedCellHandler implements ICellHandler {
    public static final SpecialisedCellHandler INSTANCE = new SpecialisedCellHandler();

    @Override
    public boolean isCell(ItemStack is) {
        return SpecialisedCellInventory.isCell(is);
    }

    @Override
    @Nullable
    public SpecialisedCellInventory getCellInventory(ItemStack is, @Nullable ISaveProvider container) {
        return SpecialisedCellInventory.createInventory(is, container);
    }

    public void addCellInformationToTooltip(ItemStack is, Consumer<Component> lines) {
        var handler = getCellInventory(is, null);
        if (handler == null) {
            return;
        }

        lines.accept(Tooltips.bytesUsed(handler.getUsedBytes(), handler.getTotalBytes()));
        lines.accept(Tooltips.typesUsed(handler.getStoredItemTypes(), handler.getTotalItemTypes()));

        if (handler.isPreformatted()) {
            var list = (handler.getPartitionListMode() == IncludeExclude.WHITELIST ? GuiText.Included
                    : GuiText.Excluded)
                    .text();

            lines.accept(GuiText.Partitioned.withSuffix(" - ").append(list));
        }
    }
}
