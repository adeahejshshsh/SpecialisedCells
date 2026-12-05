package com.adeahejshshsh.specialisedcells.items;

import appeng.api.stacks.AEItemKey;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.UpgradeInventories;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

@ParametersAreNonnullByDefault
public class ItemEnchantedBookCell extends ItemSpecialisedCell {
    public ItemEnchantedBookCell(Properties properties, double idleDrain, int bytesPerType, int totalItemTypes,
            int totalKilobytes, ItemLike coreItem, ItemLike housingItem) {
        super(properties, idleDrain, bytesPerType, totalItemTypes, totalKilobytes, coreItem, housingItem);
    }

    @Override
    public boolean isAllowed(AEItemKey what) {
        return what.getItem() == Items.ENCHANTED_BOOK;
    }

    @Override
    public int getAmountPerByte() {
        return 2;
    }

    /**
     * 附魔保存在 {@link DataComponents#STORED_ENCHANTMENTS} 数据组件中（原 {@code StoredEnchantments} NBT 列表）。
     */
    @Override
    @Nullable
    public Object getPrimaryKey(AEItemKey what) {
        ItemEnchantments stored = what.get(DataComponents.STORED_ENCHANTMENTS);
        if (stored == null || stored.isEmpty()) {
            return null;
        }
        Set<Identifier> enchantments = new TreeSet<>();
        for (Holder<Enchantment> enchantment : stored.keySet()) {
            enchantment.unwrapKey().ifPresent(key -> enchantments.add(key.identifier()));
        }
        if (enchantments.isEmpty()) {
            return null;
        } else if (enchantments.size() == 1) {
            return enchantments.iterator().next();
        }
        return new CompositeEnchantments(enchantments);
    }

    @Override
    public boolean isFoil(@NotNull ItemStack stack) {
        return true;
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        return Optional.empty();//no point when it's all books
    }

    @Override
    public IUpgradeInventory getUpgrades(ItemStack stack) {
        return UpgradeInventories.forItem(stack, 2);
    }

    private record CompositeEnchantments(Set<Identifier> enchantmentIds) {
    }
}
