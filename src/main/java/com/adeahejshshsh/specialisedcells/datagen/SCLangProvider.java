package com.adeahejshshsh.specialisedcells.datagen;

import com.adeahejshshsh.specialisedcells.SCItems;
import com.adeahejshshsh.specialisedcells.SCLang;
import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class SCLangProvider extends LanguageProvider {
    public SCLangProvider(PackOutput output) {
        super(output, SpecialisedCells.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addItem(SCItems.ARMORY_CELL_HOUSING, "Armory Cell Housing");
        addItem(SCItems.ARMORY_CELL_1K, "1k ME Armory Cell");
        addItem(SCItems.ARMORY_CELL_4K, "4k ME Armory Cell");
        addItem(SCItems.ARMORY_CELL_16K, "16k ME Armory Cell");
        addItem(SCItems.ARMORY_CELL_64K, "64k ME Armory Cell");
        addItem(SCItems.ARMORY_CELL_256K, "256k ME Armory Cell");

        addItem(SCItems.ORE_CELL_HOUSING, "Ore Cell Housing");
        addItem(SCItems.ORE_CELL_1K, "1k ME Ore Cell");
        addItem(SCItems.ORE_CELL_4K, "4k ME Ore Cell");
        addItem(SCItems.ORE_CELL_16K, "16k ME Ore Cell");
        addItem(SCItems.ORE_CELL_64K, "64k ME Ore Cell");
        addItem(SCItems.ORE_CELL_256K, "256k ME Ore Cell");

        addItem(SCItems.ENCHANTED_BOOK_CELL_HOUSING, "Enchanted Book Cell Housing");
        addItem(SCItems.ENCHANTED_BOOK_CELL_1K, "1k ME Enchanted Book Cell");
        addItem(SCItems.ENCHANTED_BOOK_CELL_4K, "4k ME Enchanted Book Cell");
        addItem(SCItems.ENCHANTED_BOOK_CELL_16K, "16k ME Enchanted Book Cell");
        addItem(SCItems.ENCHANTED_BOOK_CELL_64K, "64k ME Enchanted Book Cell");
        addItem(SCItems.ENCHANTED_BOOK_CELL_256K, "256k ME Enchanted Book Cell");


        for (var tier : new String[] { "1m", "4m", "16m", "64m", "256m" }) {
            var mega_tier = tier.substring(0, tier.length() - 1).toUpperCase() + "M";
            add("item." + SpecialisedCells.MODID + ".armory_cell_" + tier, mega_tier + " ME Armory Cell");
            add("item." + SpecialisedCells.MODID + ".ore_cell_" + tier, mega_tier + " ME Ore Cell");
            add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_" + tier, mega_tier + " ME Enchanted Book Cell");
        }

        for (var tier : new String[] { "1k", "4k", "16k", "64k", "256k", "1m", "4m", "16m", "64m", "256m" }) {
            var label = tier.substring(0, tier.length() - 1).toUpperCase() + tier.substring(tier.length() - 1);
            add("item." + SpecialisedCells.MODID + ".armory_universal_disk_" + tier, label + " ME Armory Disk");
            add("item." + SpecialisedCells.MODID + ".ore_universal_disk_" + tier, label + " ME Ore Disk");
            add("item." + SpecialisedCells.MODID + ".enchanted_book_universal_disk_" + tier, label + " ME Enchanted Book Disk");
        }

        add("itemGroup.specialised_cells", "Specialised Cells");
        add("item.specialised_cells.tag_wrapper", "Tag: %s");

        add(SCLang.OnlyEmptyCellsCanBeDisassembled, "Only empty storage cells can be disassembled.");
        add(SCLang.InvalidTag, "Invalid or missing Tag");
    }

    private void add(SCLang key, String value) {
        add(key.getKey(), value);
    }
}
