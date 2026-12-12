package com.tomtaru.tmtceic.datagen.recipeproviders;

import blusunrize.immersiveengineering.api.crafting.BottlingMachineRecipe;
import blusunrize.immersiveengineering.api.crafting.IngredientWithSize;
import blusunrize.immersiveengineering.api.crafting.TagOutput;
import blusunrize.immersiveengineering.api.crafting.TagOutputList;
import blusunrize.immersiveengineering.common.fluids.IEFluid;
import com.tomtaru.tmtceic.registry.ModAprigels;
import com.tomtaru.tmtceic.registry.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.List;

import static com.tomtaru.tmtceic.datagen.recipeproviders.Dexes.*;

public class BottlingMachineRecipes {

    public static final IngredientWithSize containerBottle = new IngredientWithSize(Ingredient.of(Items.GLASS_BOTTLE), 1);
    public static final IngredientWithSize frameAluminum = new IngredientWithSize(Ingredient.of(ModItems.ALUMINUM_POKEBALL_FRAME.get()), 1);
    public static final IngredientWithSize frameNetherite = new IngredientWithSize(Ingredient.of(ModItems.NETHERITE_POKEBALL_FRAME.get()), 1);
    public static final IngredientWithSize unetchedDisc = new IngredientWithSize(Ingredient.of(ModItems.UNETCHED_DISC.get()), 1);

    public static final int fluidAmountQuarterBucket = 250;
    public static final int fluidAmountEighthBucket = 125;

    private static List<TagOutput> itemOutput(ResourceLocation itemId) {
        return List.of(new TagOutput(getItem(itemId)));
    }

    private static SizedFluidIngredient sizedFluid(ResourceLocation fluidId, int amount) {
        return SizedFluidIngredient.of(getFluid(fluidId), amount);
    }

    public static void build(RecipeOutput output) {

        for (PotionDex potion : PotionDex.POTIONDEX) {
            generateBottlingRecipe(output,
                    itemOutput(potion.potionItem()),
                    containerBottle,
                    sizedFluid(potion.potionFluid(), fluidAmountQuarterBucket),
                    potion.recipeName()
            );
        }

        for (ApricornDex apricorn : ApricornDex.APRICORNDEX) {
            generateBottlingRecipe(output,
                    itemOutput(apricorn.basicBallItem()),
                    frameAluminum,
                    sizedFluid(apricorn.aprigelFluid(), fluidAmountEighthBucket),
                    "balls/" + apricorn.basicBall() + "_ball_from_frame"
            );
        }

        for (AdvancedBallDex ball : AdvancedBallDex.ADVANCEDBALLDEX) {
            generateBottlingRecipe(output,
                    itemOutput(ball.ballItem()),
                    new IngredientWithSize(getIngredient(ball.frameItem()), 1),
                    sizedFluid(ball.aprigelFluid(), fluidAmountEighthBucket),
                    ball.recipeName()
            );
        }

        generateBottlingRecipe(output,
                itemOutput(ModDex.CM.id("master_ball")),
                frameNetherite,
                SizedFluidIngredient.of(ModAprigels.STELLAR_APRIGEL.source().get(), fluidAmountEighthBucket),
                "balls/master_ball_from_netherite_frame"
        );

        generateBottlingRecipe(output,
                itemOutput(ModDex.CM.id("blank_tm")),
                unetchedDisc,
                SizedFluidIngredient.of(TagKey.create(Registries.FLUID, ModDex.C.id("redstone_acid")), fluidAmountEighthBucket),
                "blank_tm_from_silver_plate"
        );
    }

    /**
     *
     * @param bottlingOutput    - recipeoutput
     * @param outputItems       - output of the bottler, as a list, even for single items.
     * @param containerItem     - Item to be used as a "container"
     * @param inputFluid        - What fluid do we use?
     * @param recipeName        - What do we call this recipe?
     */

    private static void generateBottlingRecipe(RecipeOutput bottlingOutput, List<TagOutput> outputItems, IngredientWithSize containerItem, SizedFluidIngredient inputFluid, String recipeName) {
        BottlingMachineRecipe recipe = new BottlingMachineRecipe(
                new TagOutputList(outputItems),
                containerItem,
                inputFluid
        );

        bottlingOutput.accept(ModDex.TC.id("bottling/" + recipeName + "_in_bottling_machine"), recipe, null);
    }
}