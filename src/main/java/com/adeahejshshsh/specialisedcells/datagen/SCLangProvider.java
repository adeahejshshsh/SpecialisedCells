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
        add("item." + SpecialisedCells.MODID + ".armory_cell_housing", "Armory Cell Housing");
        add("item." + SpecialisedCells.MODID + ".armory_cell_1k", "1k ME Armory Cell");
        add("item." + SpecialisedCells.MODID + ".armory_cell_4k", "4k ME Armory Cell");
        add("item." + SpecialisedCells.MODID + ".armory_cell_16k", "16k ME Armory Cell");
        add("item." + SpecialisedCells.MODID + ".armory_cell_64k", "64k ME Armory Cell");
        add("item." + SpecialisedCells.MODID + ".armory_cell_256k", "256k ME Armory Cell");

        add("item." + SpecialisedCells.MODID + ".ore_cell_housing", "Ore Cell Housing");
        add("item." + SpecialisedCells.MODID + ".ore_cell_1k", "1k ME Ore Cell");
        add("item." + SpecialisedCells.MODID + ".ore_cell_4k", "4k ME Ore Cell");
        add("item." + SpecialisedCells.MODID + ".ore_cell_16k", "16k ME Ore Cell");
        add("item." + SpecialisedCells.MODID + ".ore_cell_64k", "64k ME Ore Cell");
        add("item." + SpecialisedCells.MODID + ".ore_cell_256k", "256k ME Ore Cell");

        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_housing", "Enchanted Book Cell Housing");
        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_1k", "1k ME Enchanted Book Cell");
        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_4k", "4k ME Enchanted Book Cell");
        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_16k", "16k ME Enchanted Book Cell");
        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_64k", "64k ME Enchanted Book Cell");
        add("item." + SpecialisedCells.MODID + ".enchanted_book_cell_256k", "256k ME Enchanted Book Cell");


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
