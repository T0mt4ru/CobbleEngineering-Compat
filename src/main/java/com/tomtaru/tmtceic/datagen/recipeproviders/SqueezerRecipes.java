package com.tomtaru.tmtceic.datagen.recipeproviders;

import blusunrize.immersiveengineering.api.crafting.IngredientWithSize;
import blusunrize.immersiveengineering.api.crafting.SqueezerRecipe;
import blusunrize.immersiveengineering.api.crafting.TagOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.neoforged.neoforge.fluids.FluidStack;

import static com.tomtaru.tmtceic.datagen.recipeproviders.Dexes.*;

public class SqueezerRecipes {

    private static final int energyStandard = 3200;
    private static final int fluidAmountQuarterBucket = 250;
    private static final int fluidAmountEighthBucket = 125;
    private static final int fluidAmountPlantOil = 80;

    public static void build(RecipeOutput output) {

        for (ApricornDex apricorn : ApricornDex.APRICORNDEX) {
            generateSqueezerRecipe(output,
                    new IngredientWithSize(getIngredient(apricorn.fruitItem()), 1),
                    new FluidStack(getFluid(apricorn.aprigelFluid()), fluidAmountQuarterBucket),
                    new TagOutput(getItem(apricorn.dyeItem())),
                    energyStandard,
                    apricorn.colour() + "_aprigel"
            );
        }

        for (MintDex mint : MintDex.MINTDEX) {
            generateSqueezerRecipe(output,
                    new IngredientWithSize(getIngredient(mint.seedItem()), 1),
                    new FluidStack(getFluid(ModDex.IE.id("plantoil")), fluidAmountPlantOil),
                    TagOutput.EMPTY,
                    energyStandard,
                    "plantoil_from_" + mint.colour() + "_mint_seeds"
            );
        }
    }

    private static void generateSqueezerRecipe(RecipeOutput recipeOutput, IngredientWithSize inputItem, FluidStack outputFluid, TagOutput outputItem, int energy, String recipeName) {

        SqueezerRecipe recipe = new SqueezerRecipe(
                outputFluid,
                outputItem,
                inputItem,
                energy
        );

        recipeOutput.accept(ModDex.TC.id("squeezer/" + recipeName), recipe, null);
    }
}