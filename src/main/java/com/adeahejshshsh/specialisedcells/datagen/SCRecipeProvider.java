package com.adeahejshshsh.specialisedcells.datagen;

import appeng.api.ids.AEItemIds;
import com.adeahejshshsh.specialisedcells.SCItems;
import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

/**
 * 26.1 的配方生成：{@link RecipeProvider} 构造参数为 (registries, output)，子类实现无参的
 * {@code buildRecipes()}；对外注册的是 {@link RecipeProvider.Runner}。
 */
public class SCRecipeProvider extends RecipeProvider {

    public SCRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
        Item ae2CellHousing = BuiltInRegistries.ITEM.getValue(AEItemIds.ITEM_CELL_HOUSING);
        String hasHousingName = getHasName(ae2CellHousing);

        shaped(RecipeCategory.TOOLS, BuiltInRegistries.ITEM.getValue(id("armory_cell_housing")))
                .define('H', ae2CellHousing)
                .define('T', Items.GOLDEN_HELMET)
                .define('L', Items.GOLDEN_PICKAXE)
                .define('R', Items.GOLDEN_SWORD)
                .define('B', Items.GOLDEN_BOOTS)
                .pattern(" T ")
                .pattern("LHR")
                .pattern(" B ")
                .unlockedBy(hasHousingName, has(ae2CellHousing))
                .save(output);

        shaped(RecipeCategory.TOOLS, BuiltInRegistries.ITEM.getValue(id("enchanted_book_cell_housing")))
                .define('H', ae2CellHousing)
                .define('B', Items.BOOK)
                .pattern(" B ")
                .pattern("BHB")
                .pattern(" B ")
                .unlockedBy(hasHousingName, has(ae2CellHousing))
                .save(output);

        shapeless(RecipeCategory.TOOLS, BuiltInRegistries.ITEM.getValue(id("ore_cell_housing")))
                .requires(ae2CellHousing)
                .requires(Tags.Items.RAW_MATERIALS)
                .unlockedBy(hasHousingName, has(ae2CellHousing))
                .save(output);

        cellRecipe(BuiltInRegistries.ITEM.getValue(id("armory_cell_housing")), AEItemIds.CELL_COMPONENT_1K, BuiltInRegistries.ITEM.getValue(id("armory_cell_1k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("armory_cell_housing")), AEItemIds.CELL_COMPONENT_4K, BuiltInRegistries.ITEM.getValue(id("armory_cell_4k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("armory_cell_housing")), AEItemIds.CELL_COMPONENT_16K, BuiltInRegistries.ITEM.getValue(id("armory_cell_16k")), hasHousingName, ae2CellHousing);

        cellRecipe(BuiltInRegistries.ITEM.getValue(id("enchanted_book_cell_housing")), AEItemIds.CELL_COMPONENT_1K, BuiltInRegistries.ITEM.getValue(id("enchanted_book_cell_1k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("enchanted_book_cell_housing")), AEItemIds.CELL_COMPONENT_4K, BuiltInRegistries.ITEM.getValue(id("enchanted_book_cell_4k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("enchanted_book_cell_housing")), AEItemIds.CELL_COMPONENT_16K, BuiltInRegistries.ITEM.getValue(id("enchanted_book_cell_16k")), hasHousingName, ae2CellHousing);

        cellRecipe(BuiltInRegistries.ITEM.getValue(id("ore_cell_housing")), AEItemIds.CELL_COMPONENT_1K, BuiltInRegistries.ITEM.getValue(id("ore_cell_1k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("ore_cell_housing")), AEItemIds.CELL_COMPONENT_4K, BuiltInRegistries.ITEM.getValue(id("ore_cell_4k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("ore_cell_housing")), AEItemIds.CELL_COMPONENT_16K, BuiltInRegistries.ITEM.getValue(id("ore_cell_16k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("ore_cell_housing")), AEItemIds.CELL_COMPONENT_64K, BuiltInRegistries.ITEM.getValue(id("ore_cell_64k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("armory_cell_housing")), AEItemIds.CELL_COMPONENT_64K, BuiltInRegistries.ITEM.getValue(id("armory_cell_64k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("armory_cell_housing")), AEItemIds.CELL_COMPONENT_256K, BuiltInRegistries.ITEM.getValue(id("armory_cell_256k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("enchanted_book_cell_housing")), AEItemIds.CELL_COMPONENT_64K, BuiltInRegistries.ITEM.getValue(id("enchanted_book_cell_64k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("enchanted_book_cell_housing")), AEItemIds.CELL_COMPONENT_256K, BuiltInRegistries.ITEM.getValue(id("enchanted_book_cell_256k")), hasHousingName, ae2CellHousing);
        cellRecipe(BuiltInRegistries.ITEM.getValue(id("ore_cell_housing")), AEItemIds.CELL_COMPONENT_256K, BuiltInRegistries.ITEM.getValue(id("ore_cell_256k")), hasHousingName, ae2CellHousing);
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(SpecialisedCells.MODID, path);
    }

    private void cellRecipe(Item housing, net.minecraft.resources.Identifier componentId, Item result,
            String hasName, Item housingCriterionItem) {
        shapeless(RecipeCategory.TOOLS, result)
                .requires(housing)
                .requires(BuiltInRegistries.ITEM.getValue(componentId))
                .unlockedBy(hasName, has(housingCriterionItem))
                .save(output);
    }

    public static final class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new SCRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "Specialised Cells Recipes";
        }
    }
}
