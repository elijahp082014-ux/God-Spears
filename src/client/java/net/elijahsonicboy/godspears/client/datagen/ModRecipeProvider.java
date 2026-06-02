package net.elijahsonicboy.godspears.client.datagen;

import net.elijahsonicboy.godspears.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {

    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                HolderGetter<Item> items = registries.lookupOrThrow(Registries.ITEM);

                // Pyro Spearhead
                ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, ModItems.PYRO_SPEARHEAD)
                        .pattern("MBM")
                        .pattern("BNB")
                        .pattern("MBM")
                        .define('M', Items.MAGMA_BLOCK)
                        .define('B', Items.BLAZE_POWDER)
                        .define('N', Items.NETHER_STAR)
                        .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
                        .save(output);

                // Ocean Spearhead
                ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, ModItems.OCEAN_SPEARHEAD)
                        .pattern("PNP")
                        .pattern("NHN")
                        .pattern("PNP")
                        .define('P', Items.PRISMARINE)
                        .define('N', Items.NAUTILUS_SHELL)
                        .define('H', Items.HEART_OF_THE_SEA)
                        .unlockedBy("has_heart_of_the_sea", has(Items.HEART_OF_THE_SEA))
                        .save(output);

                // Ender Spearhead
                ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, ModItems.ENDER_SPEARHEAD)
                        .pattern("EEE")
                        .pattern("EDE")
                        .pattern("EEE")
                        .define('E', Items.ENDER_PEARL)
                        .define('D', Items.DRAGON_EGG)
                        .unlockedBy("has_dragon_egg", has(Items.DRAGON_EGG))
                        .save(output);

                // Spark Spearhead
                ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, ModItems.SPARK_SPEARHEAD)
                        .pattern("CLC")
                        .pattern("LAL")
                        .pattern("CLC")
                        .define('C', Items.COPPER_BLOCK)
                        .define('L', Items.LIGHTNING_ROD)
                        .define('A', Items.AMETHYST_SHARD)
                        .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD))
                        .save(output);

                // Pyro Spear
                ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ModItems.PYRO_SPEAR)
                        .pattern("  H")
                        .pattern(" S ")
                        .pattern("S  ")
                        .define('H', ModItems.PYRO_SPEARHEAD)
                        .define('S', Items.STICK)
                        .unlockedBy("has_pyro_spearhead", has(ModItems.PYRO_SPEARHEAD))
                        .save(output);

                // Ocean Spear
                ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ModItems.OCEAN_SPEAR)
                        .pattern("  H")
                        .pattern(" S ")
                        .pattern("S  ")
                        .define('H', ModItems.OCEAN_SPEARHEAD)
                        .define('S', Items.STICK)
                        .unlockedBy("has_ocean_spearhead", has(ModItems.OCEAN_SPEARHEAD))
                        .save(output);

                // Ender Spear
                ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ModItems.ENDER_SPEAR)
                        .pattern("  H")
                        .pattern(" S ")
                        .pattern("S  ")
                        .define('H', ModItems.ENDER_SPEARHEAD)
                        .define('S', Items.STICK)
                        .unlockedBy("has_ender_spearhead", has(ModItems.ENDER_SPEARHEAD))
                        .save(output);

                // Spark Spear
                ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ModItems.SPARK_SPEAR)
                        .pattern("  H")
                        .pattern(" S ")
                        .pattern("S  ")
                        .define('H', ModItems.SPARK_SPEARHEAD)
                        .define('S', Items.STICK)
                        .unlockedBy("has_spark_spearhead", has(ModItems.SPARK_SPEARHEAD))
                        .save(output);

                // God Spear
                ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ModItems.GOD_SPEAR)
                        .pattern(" P ")
                        .pattern("ETG")
                        .pattern(" O ")
                        .define('P', ModItems.PYRO_SPEAR)
                        .define('O', ModItems.OCEAN_SPEAR)
                        .define('E', ModItems.ENDER_SPEAR)
                        .define('G', ModItems.SPARK_SPEAR)
                        .define('T', Items.TOTEM_OF_UNDYING)
                        .unlockedBy("has_totem", has(Items.TOTEM_OF_UNDYING))
                        .save(output);
            }
        };
    }

    @Override
    public @NonNull String getName() {
        return "God Spears Recipes";
    }
}