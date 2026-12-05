package com.adeahejshshsh.specialisedcells.items;

import appeng.api.ids.AEComponents;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.storage.AEKeySlotFilter;
import appeng.api.storage.StorageCells;
import appeng.util.ConfigInventory;
import com.adeahejshshsh.specialisedcells.SCLang;
import com.adeahejshshsh.specialisedcells.cells.ISpecialisedCellType;
import com.adeahejshshsh.specialisedcells.cells.SpecialisedCellHandler;
import com.adeahejshshsh.specialisedcells.cells.TagConfigInventory;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

@ParametersAreNonnullByDefault
public abstract class ItemSpecialisedCell extends Item implements ISpecialisedCellType {
    protected final double idleDrain;
    protected final int bytesPerType;
    protected final int totalItemTypes;
    protected final int totalBytes;
    protected final ItemLike coreItem;
    protected final ItemLike housingItem;

    public ItemSpecialisedCell(Properties properties, double idleDrain, int bytesPerType, int totalItemTypes,
            int totalKilobytes, ItemLike coreItem, ItemLike housingItem) {
        super(properties.stacksTo(1));
        this.idleDrain = idleDrain;
        this.bytesPerType = bytesPerType;
        this.totalItemTypes = totalItemTypes;
        this.totalBytes = totalKilobytes * 1024;
        this.coreItem = coreItem;
        this.housingItem = housingItem;
    }

    @Override
    public double getIdleDrain() {
        return idleDrain;
    }

    @Override
    public int getBytesPerType() {
        return bytesPerType;
    }

    @Override
    public long getTotalItemTypes() {
        return totalItemTypes;
    }

    @Override
    public int getAmountPerByte() {
        return AEKeyType.items().getAmountPerByte() / 2;
    }

    @Override
    public long getTotalBytes() {
        return totalBytes;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay,
            Consumer<Component> lines, TooltipFlag advancedTooltips) {
        SpecialisedCellHandler.INSTANCE.addCellInformationToTooltip(stack, lines);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.isShiftKeyDown()) {
            if (level.isClientSide()) {
                return InteractionResult.SUCCESS;
            }

            final Inventory playerInventory = player.getInventory();
            var inv = StorageCells.getCellInventory(stack, null);
            if (inv != null && playerInventory.getItem(playerInventory.getSelectedSlot()) == stack) {
                var list = inv.getAvailableStacks();
                if (list.isEmpty()) {
                    // drop core
                    playerInventory.placeItemBackInInventory(new ItemStack(coreItem));

                    // drop upgrades
                    for (var upgrade : this.getUpgrades(stack)) {
                        playerInventory.placeItemBackInInventory(upgrade);
                    }

                    // 空单元被拆解成外壳（替换手中的元件）
                    player.setItemInHand(hand, new ItemStack(housingItem));
                    return InteractionResult.SUCCESS;
                } else {
                    player.sendOverlayMessage(SCLang.OnlyEmptyCellsCanBeDisassembled.component());
                    return InteractionResult.FAIL;
                }
            }
        }
        return InteractionResult.PASS;
    }

    public static ConfigInventory createConfigInventory(AEKeySlotFilter slotFilter, ItemStack is) {
        var holder = new ConfigHolder(is);
        holder.inv = ConfigInventory.configTypes(63).supportedType(AEKeyType.items()).slotFilter(slotFilter)
                .changeListener(holder::save).build();
        holder.load();
        return holder.inv;
    }

    public static ConfigInventory createTagConfigInventory(AEKeySlotFilter slotFilter, ItemStack is,
            Function<Item, TagKey<Item>> configStackSupplier) {
        var holder = new ConfigHolder(is);
        holder.inv = new TagConfigInventory(AEKeyType.items(),
                (slot, what) -> (what instanceof AEItemKey itemKey && itemKey.getItem() instanceof ItemTagWrapper)
                        || slotFilter.isAllowed(slot, what),
                63, holder::save, configStackSupplier);
        holder.load();
        return holder.inv;
    }

    /**
     * 配置库存保存在 {@link AEComponents#STORAGE_CELL_CONFIG_INV} 数据组件里（与 AE2 自身的 {@code CellConfig} 一致）。
     */
    public static class ConfigHolder {
        private final ItemStack stack;
        private ConfigInventory inv;

        public ConfigHolder(ItemStack stack) {
            this.stack = stack;
        }

        public void load() {
            inv.readFromList(stack.getOrDefault(AEComponents.STORAGE_CELL_CONFIG_INV, List.of()));
        }

        public void save() {
            stack.set(AEComponents.STORAGE_CELL_CONFIG_INV, inv.toList());
        }
    }
}
