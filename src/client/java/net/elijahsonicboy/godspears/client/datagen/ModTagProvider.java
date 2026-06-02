package net.elijahsonicboy.godspears.client.datagen;

import net.elijahsonicboy.godspears.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModTagProvider extends FabricTagsProvider.ItemTagsProvider {

    public ModTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        TagKey<Item> spears = TagKey.create(Registries.ITEM,
                Identifier.withDefaultNamespace("spears"));

        builder(spears)
                .add(ModItems.PYRO_SPEAR_KEY)
                .add(ModItems.OCEAN_SPEAR_KEY)
                .add(ModItems.ENDER_SPEAR_KEY)
                .add(ModItems.SPARK_SPEAR_KEY)
                .add(ModItems.GOD_SPEAR_KEY);
    }
}