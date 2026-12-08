package com.adeahejshshsh.specialisedcells.items;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.UpgradeInventories;
import appeng.util.ConfigInventory;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import javax.annotation.ParametersAreNonnullByDefault;

/**
 * 通用磁盘（不限种类）：可存放任意物品，且没有类型上限。
 * 作为代价，1 个物品占 1 字节（普通元件是 4 个/字节），每个新类型再占 1 字节。
 */
@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class ItemUnlimitedCell extends ItemSpecialisedCell {

    public ItemUnlimitedCell(double idleDrain, int totalKilobytes, ItemLike coreItem, ItemLike housingItem) {
        super(idleDrain, 1, Integer.MAX_VALUE, totalKilobytes, coreItem, housingItem);
    }

    @Override
    public boolean isAllowed(AEItemKey what) {
        return true;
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
        return createConfigInventory(
                (slot, what) -> AEKeyType.items().filter().matches(what), is);
    }
}
