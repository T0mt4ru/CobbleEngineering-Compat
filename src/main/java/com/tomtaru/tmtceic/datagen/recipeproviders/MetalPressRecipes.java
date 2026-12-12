package com.tomtaru.tmtceic.datagen.recipeproviders;

import blusunrize.immersiveengineering.api.crafting.IngredientWithSize;
import blusunrize.immersiveengineering.api.crafting.MetalPressRecipe;
import blusunrize.immersiveengineering.api.crafting.TagOutput;
import com.tomtaru.tmtceic.registry.ModItems;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;

import static com.tomtaru.tmtceic.datagen.recipeproviders.Dexes.*;

public class MetalPressRecipes {

    public static final int energyStandard = 3200;

    public static final Item moldPokeball   = ModItems.MOLD_POKEBALL_FRAME.get();
    public static final Item moldDisc       = ModItems.MOLD_UNETCHED_DISC.get();

    public static void build(RecipeOutput output) {

        for (ApricornDex apricorn : ApricornDex.APRICORNDEX) {
            generateMetalPressRecipe(
                    output,
                    new TagOutput(getItem(apricorn.basicBallItem())),
                    new IngredientWithSize(getIngredient(apricorn.fruitItem()), 1),
                    moldPokeball,
                    energyStandard,
                    apricorn.basicBall() + "_ball_in_metalpress"
            );
        }

        generateMetalPressRecipe(
                output,
                new TagOutput(ModItems.ALUMINUM_POKEBALL_FRAME, 1),
                new IngredientWithSize(Ingredient.of(getIngotTag("aluminum")), 1),
                moldPokeball,
                energyStandard,
                "aluminum_pokeball_frame"
        );

        generateMetalPressRecipe(
                output,
                new TagOutput(ModItems.NETHERITE_POKEBALL_FRAME, 1),
                new IngredientWithSize(Ingredient.of(getIngotTag("netherite")), 1),
                moldPokeball,
                energyStandard,
                "netherite_pokeball_frame"
        );

        generateMetalPressRecipe(output,
                new TagOutput(ModItems.UNETCHED_DISC, 2),
                new IngredientWithSize(Ingredient.of(getIngotTag("silver")), 1),
                moldDisc,
                energyStandard,
                "unetched_disc");

    }

    private static void generateMetalPressRecipe(RecipeOutput pressRecipe, TagOutput outputItem, IngredientWithSize inputItem, Item moldItem, int energy, String recipeName) {
        MetalPressRecipe recipe = new MetalPressRecipe(
                outputItem,
                inputItem,
                moldItem,
                energy
        );

        pressRecipe.accept(ModDex.TC.id("metalpress/" + recipeName), recipe, null);
    }
}