package com.adeahejshshsh.specialisedcells.items;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.UpgradeInventories;
import appeng.util.ConfigInventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.function.Predicate;

/**
 * 各大类的通用磁盘：只收本大类的物品，但**没有类型上限**。
 * 代价是 1 个物品占 1 字节（普通元件 4 个/字节），每个新类型再占 1 字节。
 */
@ParametersAreNonnullByDefault
public class ItemUniversalCell extends ItemSpecialisedCell {
    private final Predicate<AEItemKey> allowed;

    public ItemUniversalCell(Properties properties, double idleDrain, int totalKilobytes,
            Predicate<AEItemKey> allowed, ItemLike coreItem, ItemLike housingItem) {
        super(properties, idleDrain, 1, Integer.MAX_VALUE, totalKilobytes, coreItem, housingItem);
        this.allowed = allowed;
    }

    @Override
    public boolean isAllowed(AEItemKey what) {
        return this.allowed.test(what);
    }

    @Override
    public int getAmountPerByte() {
        return 1;
    }

    @Override
    public Object getPrimaryKey(AEItemKey what) {
        return what.getPrimaryKey();
    }

    @Override
    public IUpgradeInventory getUpgrades(ItemStack stack) {
        return UpgradeInventories.forItem(stack, 3);
    }

    @Override
    public ConfigInventory getConfigInventory(ItemStack is) {
        return createConfigInventory((slot, what) -> what instanceof AEItemKey key && this.allowed.test(key), is);
    }
}
