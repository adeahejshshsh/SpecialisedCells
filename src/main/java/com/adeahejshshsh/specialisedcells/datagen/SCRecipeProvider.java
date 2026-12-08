package com.adeahejshshsh.specialisedcells.datagen;

import appeng.api.ids.AEItemIds;
import com.adeahejshshsh.specialisedcells.SCItems;
import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.concurrent.CompletableFuture;

@ParametersAreNonnullByDefault
public class SCRecipeProvider extends RecipeProvider {
    public SCRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> registries) {
        super(pOutput, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput pWriter) {
        Item AE2_CELL_HOUSING = BuiltInRegistries.ITEM.getOptional(AEItemIds.ITEM_CELL_HOUSING).orElseThrow();
        String hasHousingName = getHasName(AE2_CELL_HOUSING);
        Criterion<InventoryChangeTrigger.TriggerInstance> hasHousing = has(AE2_CELL_HOUSING);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, SCItems.ARMORY_CELL_HOUSING.get())
                .define('H', AE2_CELL_HOUSING)
                .define('T', Items.GOLDEN_HELMET)
                .define('L', Items.GOLDEN_PICKAXE)
                .define('R', Items.GOLDEN_SWORD)
                .define('B', Items.GOLDEN_BOOTS)
                .pattern(" T ")
                .pattern("LHR")
                .pattern(" B ")
                .unlockedBy(hasHousingName, hasHousing)
                .save(pWriter, id("armory_cell_housing"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, SCItems.ENCHANTED_BOOK_CELL_HOUSING.get())
                .define('H', AE2_CELL_HOUSING)
                .define('B', Items.BOOK)
                .pattern(" B ")
                .pattern("BHB")
                .pattern(" B ")
                .unlockedBy(hasHousingName, hasHousing)
                .save(pWriter, id("enchanted_book_cell_housing"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS, SCItems.ORE_CELL_HOUSING.get())
                .requires(AE2_CELL_HOUSING)
                .requires(Tags.Items.RAW_MATERIALS)
                .unlockedBy(hasHousingName, hasHousing)
                .save(pWriter, id("ore_cell_housing"));

        cellRecipe(pWriter, SCItems.ARMORY_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_1K, SCItems.ARMORY_CELL_1K.get(), "armory_cell_1k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ARMORY_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_4K, SCItems.ARMORY_CELL_4K.get(), "armory_cell_4k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ARMORY_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_16K, SCItems.ARMORY_CELL_16K.get(), "armory_cell_16k", hasHousingName, hasHousing);

        cellRecipe(pWriter, SCItems.ENCHANTED_BOOK_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_1K, SCItems.ENCHANTED_BOOK_CELL_1K.get(), "enchanted_book_cell_1k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ENCHANTED_BOOK_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_4K, SCItems.ENCHANTED_BOOK_CELL_4K.get(), "enchanted_book_cell_4k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ENCHANTED_BOOK_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_16K, SCItems.ENCHANTED_BOOK_CELL_16K.get(), "enchanted_book_cell_16k", hasHousingName, hasHousing);

        cellRecipe(pWriter, SCItems.ORE_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_1K, SCItems.ORE_CELL_1K.get(), "ore_cell_1k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ORE_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_4K, SCItems.ORE_CELL_4K.get(), "ore_cell_4k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ORE_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_16K, SCItems.ORE_CELL_16K.get(), "ore_cell_16k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ORE_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_64K, SCItems.ORE_CELL_64K.get(), "ore_cell_64k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ARMORY_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_64K, SCItems.ARMORY_CELL_64K.get(), "armory_cell_64k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ARMORY_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_256K, SCItems.ARMORY_CELL_256K.get(), "armory_cell_256k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ENCHANTED_BOOK_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_64K, SCItems.ENCHANTED_BOOK_CELL_64K.get(), "enchanted_book_cell_64k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ENCHANTED_BOOK_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_256K, SCItems.ENCHANTED_BOOK_CELL_256K.get(), "enchanted_book_cell_256k", hasHousingName, hasHousing);
        cellRecipe(pWriter, SCItems.ORE_CELL_HOUSING.get(), AEItemIds.CELL_COMPONENT_256K, SCItems.ORE_CELL_256K.get(), "ore_cell_256k", hasHousingName, hasHousing);
    }

    private void cellRecipe(RecipeOutput writer, Item housing, ResourceLocation componentId, Item result, String name,
            String hasName, Criterion<InventoryChangeTrigger.TriggerInstance> hasCriterion) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS, result)
                .requires(housing)
                .requires(BuiltInRegistries.ITEM.getOptional(componentId).orElseThrow())
                .unlockedBy(hasName, hasCriterion)
                .save(writer, id(name));
    }

    static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(SpecialisedCells.MODID, name);
    }
}
