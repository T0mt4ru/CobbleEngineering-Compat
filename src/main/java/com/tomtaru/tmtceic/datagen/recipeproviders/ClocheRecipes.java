package com.tomtaru.tmtceic.datagen.recipeproviders;

import blusunrize.immersiveengineering.api.crafting.ClocheRecipe;
import blusunrize.immersiveengineering.api.crafting.ClocheRenderFunction;
import blusunrize.immersiveengineering.api.crafting.StackWithChance;
import blusunrize.immersiveengineering.api.crafting.TagOutput;
import blusunrize.immersiveengineering.client.utils.ClocheRenderFunctions;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import net.neoforged.neoforge.fluids.crafting.FluidIngredient;

import java.util.List;

import static com.tomtaru.tmtceic.datagen.recipeproviders.Dexes.*;

public class ClocheRecipes {

    private static final FluidIngredient fluidWater = FluidIngredient.tag(TagKey.create(Registries.FLUID, ModDex.C.id("water")));
    private static final FluidIngredient fluidLava = FluidIngredient.tag(TagKey.create(Registries.FLUID, ModDex.C.id("lava")));
    private static final FluidIngredient fluidStellar =FluidIngredient.tag(TagKey.create(Registries.FLUID, ModDex.TC.id("aprigels/stellar_aprigel")));

    private static StackWithChance stack(ResourceLocation id, int count, float chance) {
        return new StackWithChance(new TagOutput(getItem(id), count), chance);
    }

    private static StackWithChance stack(DropDex drop) {
        return stack(drop.id(), drop.count(), drop.chance());
    }

    private static ClocheRenderFunction getClocheRenderFunction(ClocheRenderType renderType, ResourceLocation blockId) {
        return switch (renderType) {
            case CROP -> new ClocheRenderFunctions.RenderFunctionCrop(getBlock(blockId));
            case GENERIC -> new ClocheRenderFunctions.RenderFunctionGeneric(getBlock(blockId));
        };
    }

    private static void generateClocheRecipe(
            RecipeOutput clocheOutput, Ingredient seedItem, List<StackWithChance> outputs,
            Ingredient soilItem, FluidIngredient fluidIngredient, int time,
            ClocheRenderFunction clocheRenderFunction, String recipeName) {

        ClocheRecipe recipe = new ClocheRecipe(
                outputs,
                seedItem,
                soilItem,
                time,
                fluidIngredient,
                clocheRenderFunction
        );

        clocheOutput.accept(ModDex.TC.id("cloche/" + recipeName), recipe, null);
    }

    // The recipe on the given soil, plus the rich soil variant at half the time. Always water.
    private static void generateWithRichSoil(
            RecipeOutput baseOutput, RecipeOutput richOutput, Ingredient seedItem, List<StackWithChance> outputs,
            SoilDex soil, int time, ClocheRenderFunction clocheRenderFunction, String recipeName) {

        generateClocheRecipe(baseOutput, seedItem, outputs, soil.getIngredient(), fluidWater, time,
                clocheRenderFunction, recipeName + "_on_" + soil.soilLabel());

        generateClocheRecipe(richOutput, seedItem, outputs, SoilDex.RICH.getIngredient(), fluidWater, time / 2,
                clocheRenderFunction, recipeName + "_on_" + SoilDex.RICH.soilLabel());
    }

    public static void build(RecipeOutput output) {

        RecipeOutput farmersdelightOutput = output.withConditions(new ModLoadedCondition(ModDex.FD.modid()));
        RecipeOutput dynamictreescobblemonOutput = output.withConditions(new ModLoadedCondition(ModDex.DTC.modid()));
        RecipeOutput dynamictreesAndFarmersdelightOutput = output
                .withConditions(new ModLoadedCondition(ModDex.DTC.modid()))
                .withConditions(new ModLoadedCondition(ModDex.FD.modid()));

        for (MintDex mint : MintDex.MINTDEX) {
            generateWithRichSoil(output, farmersdelightOutput,
                    getIngredient(mint.seedItem()),
                    List.of(stack(mint.leafItem(), 3, chanceGuaranteed),
                            stack(mint.seedItem(), 1, chanceLow)),
                    SoilDex.DIRT,
                    timeStandard,
                    getClocheRenderFunction(ClocheRenderType.CROP, mint.cropBlock()),
                    mint.recipeName()
            );
        }

        for (BerryDex berry : BerryDex.BERRYDEX) {
            generateWithRichSoil(output, farmersdelightOutput,
                    getIngredient(berry.berryItem()),
                    List.of(stack(berry.berryItem(), 3, chanceGuaranteed),
                            stack(berry.berryItem(), 1, chanceLow)),
                    SoilDex.DIRT,
                    timeStandard,
                    getClocheRenderFunction(ClocheRenderType.CROP, berry.berryBlock()),
                    berry.recipeName()
            );
        }

        for (TumbleDex tumble : TumbleDex.TUMBLEDEX) {
            generateClocheRecipe(output,
                    getIngredient(tumble.seedItem()),
                    List.of(stack(tumble.smallBudItem(), 1, chanceGuaranteed),
                            stack(tumble.mediumBudItem(), 1, chanceHigh),
                            stack(tumble.largeBudItem(), 1, chanceMedium),
                            stack(tumble.clusterItem(), 1, chanceLow)),
                    SoilDex.MAGMA.getIngredient(),
                    fluidLava,
                    timeDoubled,
                    getClocheRenderFunction(ClocheRenderType.GENERIC, tumble.clusterBlock()),
                    tumble.recipeName() + "_on_" + SoilDex.MAGMA.soilLabel()
            );
        }

        for (GemDex gem : GemDex.GEMDEX) {
            generateClocheRecipe(output,
                    getIngredient(gem.gemItem()),
                    List.of(stack(gem.clusterItem(), 1, chanceGuaranteed),
                            stack(gem.gemItem(), 1, chanceLow)),
                    SoilDex.BUDDING.getIngredient(),
                    fluidWater,
                    timeDoubled,
                    getClocheRenderFunction(ClocheRenderType.GENERIC, gem.clusterBlock()),
                    gem.recipeName() + "_on_" + SoilDex.BUDDING.soilLabel()
        );
        }

        for (GemDex gem : GemDex.GEMDEX) {
            generateClocheRecipe(output,
                    getIngredient(gem.gemItem()),
                    List.of(stack(gem.gemItem(), 1, chanceGuaranteed)),
                    getIngredient(gem.gemBlock()),
                    fluidStellar,
                    timeStandard,
                    getClocheRenderFunction(ClocheRenderType.GENERIC, gem.clusterBlock()),
                    gem.recipeName() + "_on_" + gem.gemBlock().getPath()
            );
        }

        for (ApricornDex apricorn : ApricornDex.APRICORNDEX) {
            ClocheRenderFunction render = getClocheRenderFunction(ClocheRenderType.GENERIC, apricorn.saplingBlock());

            generateWithRichSoil(output, farmersdelightOutput,
                    getIngredient(apricorn.sproutItem()),
                    List.of(stack(apricorn.fruitItem(), 1, chanceGuaranteed),
                            stack(apricorn.sproutItem(), 1, chanceRare)),
                    SoilDex.DIRT,
                    timeDoubled,
                    render,
                    apricorn.recipeName()
            );

            // Dynamic Trees variant, the seed and secondary are a tag instead of an item.
            generateWithRichSoil(dynamictreescobblemonOutput, dynamictreesAndFarmersdelightOutput,
                    Ingredient.of(apricorn.dtSproutTag()),
                    List.of(stack(apricorn.fruitItem(), 1, chanceGuaranteed),
                            new StackWithChance(new TagOutput(apricorn.dtSproutTag(), 1), chanceRare)),
                    SoilDex.DIRT,
                    timeDoubled,
                    render,
                    apricorn.dtRecipeName()
            );
        }

        for (MiscDex crop : MiscDex.MISCDEX) {
            Ingredient seed = getIngredient(crop.seedItem());
            List<StackWithChance> outputs = crop.drops().stream().map(ClocheRecipes::stack).toList();
            ClocheRenderFunction render = getClocheRenderFunction(crop.renderType(), crop.renderBlock());

            if (crop.supportsRichSoil()) {
                generateWithRichSoil(output, farmersdelightOutput, seed, outputs,
                        crop.soil(), crop.time(), render, crop.recipeName());
            } else {
                generateClocheRecipe(output, seed, outputs, crop.soil().getIngredient(), fluidWater,
                        crop.time(), render, crop.recipeName() + "_on_" + crop.soil().soilLabel());
            }
        }
    }
}
