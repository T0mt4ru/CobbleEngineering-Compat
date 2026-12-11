package com.tomtaru.tmtceic.datagen.recipeproviders;

import blusunrize.immersiveengineering.api.crafting.CrusherRecipe;
import blusunrize.immersiveengineering.api.crafting.StackWithChance;
import blusunrize.immersiveengineering.api.crafting.TagOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;

import static com.tomtaru.tmtceic.datagen.recipeproviders.Dexes.*;

public class CrusherRecipes {

    private static final int energyStone = 6000;
    private static final int energyDeepslate = (int) Math.floor(energyStone * 1.25);

    private static final List<StackWithChance> noSecondaries = List.of();

    private static List<StackWithChance> secondary(ResourceLocation id, float chance) {
        return List.of(new StackWithChance(new TagOutput(getItem(id), 1), chance));
    }

    public static void build(RecipeOutput output) {

        for (EvolutionStoneDex stone : EvolutionStoneDex.EVOLUTIONSTONEDEX) {

            TagOutput stoneItem = new TagOutput(getItem(stone.stoneItem()), 2);

            generateCrusherRecipe(output, getIngredient(stone.stoneOre()), stoneItem, energyStone,
                    secondary(stone.stoneItem(), chanceLow), stone.stoneOre().getPath());

            generateCrusherRecipe(output, getIngredient(stone.deepslateOre()), stoneItem, energyDeepslate,
                    secondary(stone.stoneItem(), chanceMedium), stone.deepslateOre().getPath());

            // Moon, sun and fire stones have an extra ore variant (dripstone, terracotta, nether).
            if (stone.hasVariantOre()) {
                generateCrusherRecipe(output, getIngredient(stone.variantOre()), stoneItem, energyStone,
                        secondary(stone.stoneItem(), chanceHigh), stone.variantOre().getPath());
            }

            // Crushing the stone itself, only for the stones that give something.
            if (stone.hasDust()) {
                generateCrusherRecipe(output, getIngredient(stone.stoneItem()),
                        new TagOutput(getItem(stone.dustItem()), 2), energyStone, noSecondaries,
                        stone.stoneName() + "_stone_to_" + stone.dustLabel());
            }
        }

        for (TumbleDex tumble : TumbleDex.TUMBLEDEX) {

            for (ResourceLocation bud : tumble.budItems()) {
                generateCrusherRecipe(output, getIngredient(bud), new TagOutput(getItem(tumble.seedItem()), 1),
                        energyStone, noSecondaries, bud.getPath());
            }

            generateCrusherRecipe(output, getIngredient(tumble.clusterItem()), new TagOutput(getItem(tumble.seedItem()), 4),
                    energyStone, noSecondaries, tumble.clusterItem().getPath());
        }
    }

    private static void generateCrusherRecipe(RecipeOutput recipeOutput, Ingredient input, TagOutput output, int energy, List<StackWithChance> secondaryOutputs, String recipeName) {
        CrusherRecipe recipe = new CrusherRecipe(
                output,
                input,
                energy,
                secondaryOutputs
        );

        recipeOutput.accept(ModDex.TC.id("crusher/" + recipeName), recipe, null);
    }
}
