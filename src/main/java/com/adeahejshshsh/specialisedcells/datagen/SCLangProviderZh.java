package com.adeahejshshsh.specialisedcells.datagen;

import com.adeahejshshsh.specialisedcells.SCItems;
import com.adeahejshshsh.specialisedcells.SCLang;
import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

/**
 * 简体中文语言文件（zh_cn）。
 */
public class SCLangProviderZh extends LanguageProvider {
    public SCLangProviderZh(PackOutput output) {
        super(output, SpecialisedCells.MODID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        add("item." + SpecialisedCells.MODID + ".armory_cell_housing", "军械元件外壳");
        add("item." + SpecialisedCells.MODID + ".armory_cell_1k", "1k ME 军械元件");
        add("item." + SpecialisedCells.MODID + ".armory_cell_4k", "4k ME 军械元件");
        add("item." + SpecialisedCells.MODID + ".armory_cell_16k", "16k ME 军械元件");
        add("item." + SpecialisedCells.MODID + ".armory_cell_64k", "64k ME 军械元件");
        add("item." + SpecialisedCells.MODID + ".armory_cell_256k", "256k ME 军械元件");

        add("item." + SpecialisedCells.MODID + ".ore_cell_housing", "矿物元件外壳");
        add("item." + SpecialisedCells.MODID + ".ore_cell_1k", "1k ME 矿物元件");
        add("item." + SpecialisedCells.MODID + ".ore_cell_4k", "4k ME 矿物元件");
        add("item." + SpecialisedCells.MODID + ".ore_cell_16k", "16k ME 矿物元件");
        add("item." + SpecialisedCells.MODID + ".ore_cell_64k", "64k ME 矿物元件");
        add("item." + SpecialisedCells.MODID + ".ore_cell_256k", "256k ME 矿物元件");

        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_housing", "附魔书元件外壳");
        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_1k", "1k ME 附魔书元件");
        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_4k", "4k ME 附魔书元件");
        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_16k", "16k ME 附魔书元件");
        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_64k", "64k ME 附魔书元件");
        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_256k", "256k ME 附魔书元件");


        for (var tier : new String[] { "1m", "4m", "16m", "64m", "256m" }) {
            var mega_tier = tier.substring(0, tier.length() - 1).toUpperCase() + "M";
            add("item." + SpecialisedCells.MODID + ".armory_cell_" + tier, mega_tier + " ME 军械元件");
            add("item." + SpecialisedCells.MODID + ".ore_cell_" + tier, mega_tier + " ME 矿物元件");
            add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_" + tier, mega_tier + " ME 附魔书元件");
        }

        for (var tier : new String[] { "1k", "4k", "16k", "64k", "256k", "1m", "4m", "16m", "64m", "256m" }) {
            var label = tier.substring(0, tier.length() - 1).toUpperCase() + tier.substring(tier.length() - 1);
            add("item." + SpecialisedCells.MODID + ".armory_universal_disk_" + tier, label + " ME 军械通用磁盘");
            add("item." + SpecialisedCells.MODID + ".ore_universal_disk_" + tier, label + " ME 矿物通用磁盘");
            add("item." + SpecialisedCells.MODID + ".enchanted_book_universal_disk_" + tier, label + " ME 附魔书通用磁盘");
        }

        add("itemGroup.specialised_cells", "专用存储元件");
        add("item.specialised_cells.tag_wrapper", "标签：%s");

        add(SCLang.OnlyEmptyCellsCanBeDisassembled, "只有空的存储元件才能被拆解。");
        add(SCLang.InvalidTag, "无效或缺失的标签");
    }

    private void add(SCLang key, String value) {
        add(key.getKey(), value);
    }
}
