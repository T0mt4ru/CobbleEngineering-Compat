package com.tomtaru.tmtceic.datagen;

import com.tomtaru.tmtceic.Tmtceic;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import static com.tomtaru.tmtceic.datagen.recipeproviders.Dexes.ApricornDex;
import static com.tomtaru.tmtceic.datagen.recipeproviders.Dexes.ModDex;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput output,
                               CompletableFuture<HolderLookup.Provider> lookupProvider,
                               CompletableFuture<TagsProvider.TagLookup<Block>> blockTags,
                               ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, Tmtceic.MODID, existingFileHelper);
    }

    // Keyed by apricorn colour, same as before.
    public static final Map<String, TagKey<Item>> DT_APRICORN_TAGS = new HashMap<>();

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        TagKey<Item> richSoilCompat = TagKey.create(Registries.ITEM, ModDex.TC.id("compat/rich_soil"));

        tag(richSoilCompat).addOptional(ModDex.FD.id("rich_soil"));

        for (ApricornDex apricorn : ApricornDex.APRICORNDEX) {
            TagKey<Item> tag = apricorn.dtSproutTag();

            DT_APRICORN_TAGS.put(apricorn.colour(), tag);

            tag(tag).addOptional(apricorn.dtSproutItem());
        }
    }
}