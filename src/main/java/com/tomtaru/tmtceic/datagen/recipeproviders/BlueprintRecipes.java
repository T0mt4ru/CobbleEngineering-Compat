package com.tomtaru.tmtceic.datagen.recipeproviders;

import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.api.crafting.IngredientWithSize;
import blusunrize.immersiveengineering.api.crafting.TagOutput;
import blusunrize.immersiveengineering.common.register.IEItems;
import com.tomtaru.tmtceic.registry.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;

import static com.tomtaru.tmtceic.datagen.recipeproviders.Dexes.*;

public class BlueprintRecipes {

    private static IngredientWithSize ingredient(ResourceLocation id, int count) {
        return new IngredientWithSize(getIngredient(id), count);
    }

    private static IngredientWithSize ingredient(TagKey<Item> tag, int count) {
        return new IngredientWithSize(Ingredient.of(tag), count);
    }

    public static void build(RecipeOutput output) {

        generateBlueprintRecipe(output,
                new TagOutput(ModItems.MOLD_POKEBALL_FRAME, 1),
                List.of(
                        ingredient(TagKey.create(Registries.ITEM, ModDex.C.id("plates/steel")), 3),
                        new IngredientWithSize(Ingredient.of(IEItems.Tools.WIRECUTTER.get()), 1)
                ),
                "molds",
                "mold_pokeball"
        );

        generateBlueprintRecipe(output,
                new TagOutput(ModItems.MOLD_UNETCHED_DISC, 1),
                List.of(
                        ingredient(TagKey.create(Registries.ITEM, ModDex.C.id("plates/steel")), 3),
                        new IngredientWithSize(Ingredient.of(IEItems.Tools.WIRECUTTER.get()), 1)
                ),
                "molds",
                "mold_unetched_disc"
        );

        for (ApricornDex apricorn : ApricornDex.APRICORNDEX) {
            generateBlueprintRecipe(output,
                    new TagOutput(getItem(apricorn.ancientBallItem()), 4),
                    List.of(
                            ingredient(apricorn.fruitItem(), 2),
                            ingredient(TumbleDex.NORMAL.seedItem(), 2),
                            ingredient(ItemTags.BUTTONS, 1)
                    ),
                    "ancient_pokeballs",
                    apricorn.ancientBall() + "_ball"
            );
        }

        for (AncientSkyDex ball : AncientSkyDex.ANCIENTSKYDEX) {
            generateBlueprintRecipe(output,
                    new TagOutput(getItem(ball.ballItem()), 4),
                    List.of(
                            ingredient(ApricornDex.WHITE.fruitItem(), 1),
                            ingredient(ApricornDex.BLUE.fruitItem(), 1),
                            ingredient(TumbleDex.SKY.seedItem(), 2),
                            ingredient(ball.ingotTag(), 1)
                    ),
                    "ancient_light_balls",
                    ball.recipeName()
            );
        }

        for (AncientBlackDex ball : AncientBlackDex.ANCIENTBLACKDEX) {
            generateBlueprintRecipe(output,
                    new TagOutput(getItem(ball.ballItem()), 4),
                    List.of(
                            ingredient(ApricornDex.BLACK.fruitItem(), 2),
                            ingredient(TumbleDex.SKY.seedItem(), 2),
                            ingredient(ball.ingotTag(), 1)
                    ),
                    "ancient_heavy_balls",
                    ball.recipeName()
            );
        }
    }

    private static void generateBlueprintRecipe(RecipeOutput blueprintOutput, TagOutput outputItem,
                                                List<IngredientWithSize> inputItems, String category, String recipeName) {

        BlueprintCraftingRecipe recipe = new BlueprintCraftingRecipe(
                category,
                outputItem,
                inputItems
        );

        blueprintOutput.accept(ModDex.TC.id("blueprint/" + recipeName), recipe, null);
    }
}
