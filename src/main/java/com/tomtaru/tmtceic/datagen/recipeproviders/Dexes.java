package com.tomtaru.tmtceic.datagen.recipeproviders;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class Dexes {

    private Dexes() {
    }

    public enum ClocheRenderType {
        GENERIC,
        CROP
    }

    // Compile-time constants, so there are no class-init order problems.
    public static final int timeStandard = 1600;
    public static final int timeHalved = timeStandard / 2;
    public static final int timeDoubled = timeStandard * 2;

    public static final float chanceGuaranteed = 1.0f;
    public static final float chanceHigh = 0.75f;
    public static final float chanceMedium = 0.5f;
    public static final float chanceLow = 0.25f;
    public static final float chanceRare = 0.1f;

    // Fail-fast lookups. The registry .get(...) silently returns air for an unknown id.
    public static Item getItem(ResourceLocation id) {
        return BuiltInRegistries.ITEM.getOptional(id)
                .orElseThrow(() -> new IllegalStateException("Unknown item: " + id));
    }

    public static Block getBlock(ResourceLocation id) {
        return BuiltInRegistries.BLOCK.getOptional(id)
                .orElseThrow(() -> new IllegalStateException("Unknown block: " + id));
    }

    // BuiltInRegistries.FLUID is a defaulted registry, so .get(...) returns "empty" for an unknown id.
    public static Fluid getFluid(ResourceLocation id) {
        return BuiltInRegistries.FLUID.getOptional(id)
                .orElseThrow(() -> new IllegalStateException("Unknown fluid: " + id));
    }

    public static Ingredient getIngredient(ResourceLocation id) {
        return Ingredient.of(getItem(id));
    }

    public static TagKey<Item> getIngotTag(String ingot) {
        return TagKey.create(Registries.ITEM, ModDex.C.id("ingots/" + ingot));
    }

    private static final String NOVARIANT = null;
    private static final ResourceLocation NODUST = null;
    private static final String NODUSTLABEL = null;

    public record ModDex(String modid, String modName) {
        public static final ModDex C   = new ModDex("c", "Common");
        public static final ModDex CM  = new ModDex("cobblemon", "Cobblemon");
        public static final ModDex FD  = new ModDex("farmersdelight", "Farmer's Delight");
        public static final ModDex DTC = new ModDex("dtcobblemon", "Dynamic Trees: Cobblemon");
        public static final ModDex IE  = new ModDex("immersiveengineering", "Immersive Engineering");
        public static final ModDex MC  = new ModDex("minecraft", "Minecraft");
        public static final ModDex TC  = new ModDex("tmtceic", "Tomtaru's Cobblemon and Immersive Engineering Tweaks");

        public ResourceLocation id(String path) {
            return ResourceLocation.fromNamespaceAndPath(this.modid, path);
        }
    }

    public record SoilDex(String soilLabel, Supplier<Ingredient> ingredient) {
        public static final SoilDex DIRT  = new SoilDex("dirt", () -> Ingredient.of(Items.DIRT));
        public static final SoilDex RICH  = new SoilDex("rich_soil", () -> Ingredient.of(
                TagKey.create(Registries.ITEM, ModDex.TC.id("compat/rich_soil"))));
        public static final SoilDex STONE = new SoilDex("stone", () -> Ingredient.of(
                TagKey.create(Registries.ITEM, ModDex.C.id("stones"))));
        public static final SoilDex MAGMA = new SoilDex("magma", () -> Ingredient.of(Items.MAGMA_BLOCK));
        public static final SoilDex WATER = new SoilDex("water", () -> Ingredient.of(Items.WATER_BUCKET));
        public static final SoilDex BUDDING = new SoilDex("budding_block", ()-> Ingredient.of(
                TagKey.create(Registries.ITEM, ModDex.C.id("budding_blocks"))));

        public Ingredient getIngredient() {
            return this.ingredient.get();
        }
    }

    // The "Mintdex", all coloured mints in cobblemon by colour only, the rest is standard.
    public record MintDex(String colour) {
        public static final MintDex RED   = new MintDex("red");
        public static final MintDex BLUE  = new MintDex("blue");
        public static final MintDex CYAN  = new MintDex("cyan");
        public static final MintDex PINK  = new MintDex("pink");
        public static final MintDex GREEN = new MintDex("green");
        public static final MintDex WHITE = new MintDex("white");

        public static final List<MintDex> MINTDEX = List.of(RED, BLUE, CYAN, PINK, GREEN, WHITE);

        public ResourceLocation seedItem() {
            return ModDex.CM.id(this.colour + "_mint_seeds");
        }

        public ResourceLocation leafItem() {
            return ModDex.CM.id(this.colour + "_mint_leaf");
        }

        public ResourceLocation cropBlock() {
            return ModDex.CM.id(this.colour + "_mint");
        }

        public String recipeName() {
            return "mints/" + this.colour + "_mint";
        }
    }

    // The "Berrydex", item and block share the same path: "<berryName>_berry".
    public record BerryDex(String berryName) {
        public static final List<BerryDex> BERRYDEX = List.of(
                "cheri", "chesto", "pecha", "rawst", "aspear", "leppa", "oran", "persim", "lum", "sitrus",
                "figy", "wiki", "mago", "aguav", "iapapa", "razz", "bluk", "nanab", "wepear", "pinap",
                "pomeg", "kelpsy", "qualot", "hondew", "grepa", "tamato", "cornn", "magost", "rabuta", "nomel",
                "spelon", "pamtre", "watmel", "durin", "belue", "occa", "passho", "wacan", "rindo", "yache",
                "chople", "kebia", "shuca", "coba", "payapa", "tanga", "charti", "kasib", "haban", "colbur",
                "babiri", "chilan", "liechi", "ganlon", "salac", "petaya", "apicot", "lansat", "starf", "enigma",
                "micle", "custap", "jaboca", "rowap", "roseli", "kee", "maranga", "hopo", "touga", "eggant"
        ).stream().map(BerryDex::new).toList();

        public ResourceLocation berryItem() {
            return ModDex.CM.id(this.berryName + "_berry");
        }

        public ResourceLocation berryBlock() {
            return ModDex.CM.id(this.berryName + "_berry");
        }

        public String recipeName() {
            return "berries/" + this.berryName + "_berry";
        }
    }

    // The "Tumbledex", prefix is "" or "<type>_", the rest is standard.
    public record TumbleDex(String prefix) {
        public static final TumbleDex NORMAL = new TumbleDex("");
        public static final TumbleDex BLACK  = new TumbleDex("black_");
        public static final TumbleDex SKY    = new TumbleDex("sky_");

        public static final List<TumbleDex> TUMBLEDEX = List.of(NORMAL, BLACK, SKY);

        public ResourceLocation seedItem() {
            return ModDex.CM.id(this.prefix + "tumblestone");
        }

        public ResourceLocation smallBudItem() {
            return ModDex.CM.id("small_budding_" + this.prefix + "tumblestone");
        }

        public ResourceLocation mediumBudItem() {
            return ModDex.CM.id("medium_budding_" + this.prefix + "tumblestone");
        }

        public ResourceLocation largeBudItem() {
            return ModDex.CM.id("large_budding_" + this.prefix + "tumblestone");
        }

        public List<ResourceLocation> budItems() {
            return List.of(smallBudItem(), mediumBudItem(), largeBudItem());
        }

        public ResourceLocation clusterItem() {
            return ModDex.CM.id(this.prefix + "tumblestone_cluster");
        }

        public ResourceLocation clusterBlock() {
            return clusterItem();
        }

        public String recipeName() {
            return "tumblestones/" + this.prefix + "tumblestone";
        }
    }

    public record GemDex (String type) {
        public static final GemDex NORMAL   = new GemDex("normal");
        public static final GemDex FIRE     = new GemDex("fire");
        public static final GemDex WATER    = new GemDex("water");
        public static final GemDex GRASS    = new GemDex("grass");
        public static final GemDex ELECTRIC = new GemDex("electric");
        public static final GemDex ICE      = new GemDex("ice");
        public static final GemDex FIGHTING = new GemDex("fighting");
        public static final GemDex POISON   = new GemDex("poison");
        public static final GemDex GROUND   = new GemDex("ground");
        public static final GemDex FLYING   = new GemDex("flying");
        public static final GemDex PSYCHIC  = new GemDex("psychic");
        public static final GemDex BUG      = new GemDex("bug");
        public static final GemDex ROCK     = new GemDex("rock");
        public static final GemDex GHOST    = new GemDex("ghost");
        public static final GemDex DRAGON   = new GemDex("dragon");
        public static final GemDex DARK     = new GemDex("dark");
        public static final GemDex STEEL    = new GemDex("steel");
        public static final GemDex FAIRY    = new GemDex("fairy");

        public static final List<GemDex> GEMDEX = List.of(
                NORMAL, FIRE, WATER, GRASS, ELECTRIC, ICE, FIGHTING, POISON, GROUND, FLYING, PSYCHIC, BUG, ROCK,
                GHOST, DRAGON, DARK, STEEL, FAIRY
        );

        public ResourceLocation gemItem() {
            return ModDex.CM.id(this.type + "_gem");
        }
        public ResourceLocation gemBlock() {
            return ModDex.CM.id(this.type + "_gem_block");
        }

        public ResourceLocation clusterItem() {
            return ModDex.CM.id(this.type + "_gem_cluster");
        }

        public ResourceLocation clusterBlock() {
            return clusterItem();
        }

        public String recipeName() {
            return "gems/" + this.type + "_gem";
        }
    }

    // The "Apridex". The ball names live next to the colour, so the old APRIDEX array is gone and the
    // APRICORN_TO_BALL / APRICORN_TO_ANCIENTBALL maps below are filled from this list.
    public record ApricornDex(String colour, String basicBall, String ancientBall) {
        public static final ApricornDex RED    = new ApricornDex("red",    "poke",     "ancient_poke");
        public static final ApricornDex YELLOW = new ApricornDex("yellow", "citrine",  "ancient_citrine");
        public static final ApricornDex BLUE   = new ApricornDex("blue",   "azure",    "ancient_azure");
        public static final ApricornDex BLACK  = new ApricornDex("black",  "slate",    "ancient_slate");
        public static final ApricornDex PINK   = new ApricornDex("pink",   "roseate",  "ancient_roseate");
        public static final ApricornDex GREEN  = new ApricornDex("green",  "verdant",  "ancient_verdant");
        public static final ApricornDex WHITE  = new ApricornDex("white",  "premier",  "ancient_ivory");

        public static final List<ApricornDex> APRICORNDEX = List.of(RED, YELLOW, BLUE, BLACK, PINK, GREEN, WHITE);

        public ResourceLocation sproutItem() {
            return ModDex.CM.id(this.colour + "_apricorn_seed");
        }

        public ResourceLocation basicBallItem() {
            return ModDex.CM.id(this.basicBall + "_ball");
        }

        public ResourceLocation aprigelFluid() {
            return ModDex.TC.id(this.colour + "_aprigel");
        }

        public ResourceLocation dyeItem() {
            return ModDex.MC.id(this.colour + "_dye");
        }

        public ResourceLocation ancientBallItem() {
            return ModDex.CM.id(this.ancientBall + "_ball");
        }

        public ResourceLocation fruitItem() {
            return ModDex.CM.id(this.colour + "_apricorn");
        }

        public ResourceLocation saplingBlock() {
            return ModDex.CM.id(this.colour + "_apricorn_sapling");
        }

        public ResourceLocation dtSproutItem() {
            return ModDex.DTC.id(this.colour + "_apricorn_seed");
        }

        public TagKey<Item> dtSproutTag() {
            return TagKey.create(Registries.ITEM, ModDex.TC.id("compat/" + this.colour + "_dt_apricorn"));
        }

        public String recipeName() {
            return "apricorns/" + this.colour + "_apricorn";
        }

        public String dtRecipeName() {
            return "apricorns/" + this.colour + "_dt_apricorn";
        }
    }

    // The "Balldex", every pokeball in cobblemon by name without the "_ball" suffix.
    // Replaces Dexes.AllPokeBalls / ALLPOKEBALLDEX, which held Item references.
    public record BallDex(String ballName) {
        public static final List<BallDex> BALLDEX = List.of(
                // Basic Balls
                "poke", "citrine", "azure", "slate", "roseate", "verdant", "premier",
                // Ancient Balls
                "ancient_poke", "ancient_citrine", "ancient_azure", "ancient_slate", "ancient_roseate",
                "ancient_verdant", "ancient_ivory",
                // Advanced Balls
                "dive", "dream", "dusk", "fast", "friend", "great", "heal", "heavy", "level", "love", "lure",
                "luxury", "moon", "nest", "net", "park", "quick", "repeat", "safari", "sport", "ultra", "timer",
                "master",
                // Advanced Ancient Balls
                "ancient_feather", "ancient_jet", "ancient_wing", "ancient_heavy", "ancient_leaden",
                "ancient_gigaton", "ancient_great", "ancient_ultra"
        ).stream().map(BallDex::new).toList();

        public ResourceLocation id() {
            return ModDex.CM.id(this.ballName + "_ball");
        }
    }

    // The "Ancientskydex", the light ancient balls (sky tumblestone), by ball name and ingot.
    public record AncientSkyDex(String ballName, String ingot) {
        public static final AncientSkyDex FEATHER = new AncientSkyDex("ancient_feather", "copper");
        public static final AncientSkyDex WING    = new AncientSkyDex("ancient_wing", "iron");
        public static final AncientSkyDex JET     = new AncientSkyDex("ancient_jet", "gold");

        public static final List<AncientSkyDex> ANCIENTSKYDEX = List.of(FEATHER, WING, JET);

        public ResourceLocation ballItem() {
            return ModDex.CM.id(this.ballName + "_ball");
        }

        public TagKey<Item> ingotTag() {
            return getIngotTag(this.ingot);
        }

        public String recipeName() {
            return this.ballName + "_ball";
        }
    }

    // The "Ancientblackdex", the heavy ancient balls (black apricorn), by name and ingot.
    public record AncientBlackDex(String name, String ingot) {
        public static final AncientBlackDex HEAVY  = new AncientBlackDex("heavy", "copper");
        public static final AncientBlackDex LEADEN = new AncientBlackDex("leaden", "iron");
        public static final AncientBlackDex GIGATON = new AncientBlackDex("gigaton", "gold");

        public static final List<AncientBlackDex> ANCIENTBLACKDEX = List.of(HEAVY, LEADEN, GIGATON);

        public ResourceLocation ballItem() {
            return ModDex.CM.id("ancient_" + this.name + "_ball");
        }

        public TagKey<Item> ingotTag() {
            return getIngotTag(this.ingot);
        }

        public String recipeName() {
            return "ancient_" + this.name + "_ball";
        }
    }

    // The "Potiondex", every potion item in cobblemon. The matching bottling fluid has the same name in this mod.
    public record PotionDex(String potionName) {
        public static final List<PotionDex> POTIONDEX = List.of(
                "potion", "super_potion", "hyper_potion", "max_potion", "ether", "max_ether", "elixir",
                "max_elixir", "antidote", "awakening", "paralyze_heal", "burn_heal", "ice_heal", "full_heal",
                "full_restore", "throat_spray"
        ).stream().map(PotionDex::new).toList();

        public ResourceLocation potionItem() {
            return ModDex.CM.id(this.potionName);
        }

        public ResourceLocation potionFluid() {
            return ModDex.TC.id(this.potionName);
        }

        public String recipeName() {
            return "potions/" + this.potionName;
        }
    }

    // The "Advancedballdex", each advanced ball with the basic ball used as its frame and the aprigel colour.
    public record AdvancedBallDex(String ballName, String frame, String spray) {
        public static final AdvancedBallDex DIVE    = new AdvancedBallDex("dive", "azure", "white");
        public static final AdvancedBallDex DREAM   = new AdvancedBallDex("dream", "love", "blue");
        public static final AdvancedBallDex DUSK    = new AdvancedBallDex("dusk", "slate", "green");
        public static final AdvancedBallDex FAST    = new AdvancedBallDex("fast", "citrine", "red");
        public static final AdvancedBallDex FRIEND  = new AdvancedBallDex("friend", "nest", "red");
        public static final AdvancedBallDex GREAT   = new AdvancedBallDex("great", "azure", "red");
        public static final AdvancedBallDex HEAL    = new AdvancedBallDex("heal", "premier", "pink");
        public static final AdvancedBallDex HEAVY   = new AdvancedBallDex("heavy", "slate", "blue");
        public static final AdvancedBallDex LEVEL   = new AdvancedBallDex("level", "ultra", "pink");
        public static final AdvancedBallDex LOVE    = new AdvancedBallDex("love", "roseate", "white");
        public static final AdvancedBallDex LURE    = new AdvancedBallDex("lure", "park", "blue");
        public static final AdvancedBallDex LUXURY  = new AdvancedBallDex("luxury", "ultra", "red");
        public static final AdvancedBallDex MOON    = new AdvancedBallDex("moon", "heavy", "yellow");
        public static final AdvancedBallDex NEST    = new AdvancedBallDex("nest", "citrine", "green");
        public static final AdvancedBallDex NET     = new AdvancedBallDex("net", "azure", "black");
        public static final AdvancedBallDex PARK    = new AdvancedBallDex("park", "verdant", "white");
        public static final AdvancedBallDex QUICK   = new AdvancedBallDex("quick", "azure", "yellow");
        public static final AdvancedBallDex REPEAT  = new AdvancedBallDex("repeat", "sport", "black");
        public static final AdvancedBallDex SAFARI  = new AdvancedBallDex("safari", "verdant", "yellow");
        public static final AdvancedBallDex SPORT   = new AdvancedBallDex("sport", "poke", "white");
        public static final AdvancedBallDex ULTRA   = new AdvancedBallDex("ultra", "slate", "yellow");
        public static final AdvancedBallDex TIMER   = new AdvancedBallDex("timer", "premier", "black");

        public static final List<AdvancedBallDex> ADVANCEDBALLDEX = List.of(
                DIVE, DREAM, DUSK, FAST, FRIEND, GREAT, HEAL, HEAVY, LEVEL, LOVE, LURE, LUXURY, MOON, NEST,
                NET, PARK, QUICK, REPEAT, SAFARI, SPORT, ULTRA, TIMER
        );

        public ResourceLocation ballItem() {
            return ModDex.CM.id(this.ballName + "_ball");
        }

        public ResourceLocation frameItem() {
            return ModDex.CM.id(this.frame + "_ball");
        }

        public ResourceLocation aprigelFluid() {
            return ModDex.TC.id(this.spray + "_aprigel");
        }

        public String recipeName() {
            return "balls/" + this.ballName + "_ball_from_" + this.frame;
        }
    }

    public record EvolutionStoneDex(String stoneName, String oreVariant, ResourceLocation dustItem, String dustLabel) {
        public static final EvolutionStoneDex DAWN    = new EvolutionStoneDex("dawn", NOVARIANT, NODUST, NODUSTLABEL);
        public static final EvolutionStoneDex DUSK    = new EvolutionStoneDex("dusk", NOVARIANT, NODUST, NODUSTLABEL);
        public static final EvolutionStoneDex FIRE    = new EvolutionStoneDex("fire", "nether",
                ModDex.MC.id("blaze_powder"), "dust");
        public static final EvolutionStoneDex ICE     = new EvolutionStoneDex("ice", NOVARIANT, NODUST, NODUSTLABEL);
        public static final EvolutionStoneDex LEAF    = new EvolutionStoneDex("leaf", NOVARIANT, NODUST, NODUSTLABEL);
        public static final EvolutionStoneDex MOON    = new EvolutionStoneDex("moon", "dripstone",
                ModDex.TC.id("moon_stone_dust"), "dust");
        public static final EvolutionStoneDex SHINY   = new EvolutionStoneDex("shiny", NOVARIANT,
                ModDex.TC.id("shiny_stone_dust"), "dust");
        public static final EvolutionStoneDex SUN     = new EvolutionStoneDex("sun", "terracotta",
                ModDex.TC.id("sun_stone_dust"), "dust");
        public static final EvolutionStoneDex THUNDER = new EvolutionStoneDex("thunder", NOVARIANT, NODUST, NODUSTLABEL);
        public static final EvolutionStoneDex WATER   = new EvolutionStoneDex("water", NOVARIANT,
                ModDex.MC.id("ghast_tear"), "tear");

        public static final List<EvolutionStoneDex> EVOLUTIONSTONEDEX = List.of(
                DAWN, DUSK, FIRE, ICE, LEAF, MOON, SHINY, SUN, THUNDER, WATER
        );

        public ResourceLocation stoneItem() {
            return ModDex.CM.id(this.stoneName + "_stone");
        }

        public ResourceLocation stoneOre() {
            return ModDex.CM.id(this.stoneName + "_stone_ore");
        }

        public ResourceLocation deepslateOre() {
            return ModDex.CM.id("deepslate_" + this.stoneName + "_stone_ore");
        }

        public boolean hasVariantOre() {
            return this.oreVariant != null;
        }

        public ResourceLocation variantOre() {
            return ModDex.CM.id(this.oreVariant + "_" + this.stoneName + "_stone_ore");
        }

        public boolean hasDust() {
            return this.dustItem != null;
        }
    }

    public record DropDex(String itemName, int count, float chance) {
        public ResourceLocation id() {
            return ModDex.CM.id(this.itemName);
        }
    }

    // The "Miscdex", all non-groupable crops.
    public record MiscDex(
            String cropName,
            String seedName,
            String renderBlockName,
            ClocheRenderType renderType,
            List<DropDex> drops,
            int time,
            SoilDex soil,
            boolean supportsRichSoil
    ) {
        public static final MiscDex VIVICHOKE = new MiscDex("vivichoke", "vivichoke_seeds", "vivichoke_seeds",
                ClocheRenderType.CROP,
                List.of(new DropDex("vivichoke", 1, chanceGuaranteed),
                        new DropDex("vivichoke_seeds", 1, chanceLow)),
                timeDoubled, SoilDex.DIRT, true);

        public static final MiscDex PEP_UP_FLOWER = new MiscDex("pep_up_flower", "revival_herb", "revival_herb",
                ClocheRenderType.CROP,
                List.of(new DropDex("pep_up_flower", 1, chanceGuaranteed),
                        new DropDex("revival_herb", 1, chanceGuaranteed)),
                timeStandard, SoilDex.DIRT, true);

        public static final MiscDex HEARTY_GRAINS = new MiscDex("hearty_grains", "hearty_grains", "hearty_grains",
                ClocheRenderType.CROP,
                List.of(new DropDex("hearty_grains", 3, chanceGuaranteed),
                        new DropDex("hearty_grains", 1, chanceLow)),
                timeStandard, SoilDex.DIRT, true);

        public static final MiscDex GALARICA_NUTS = new MiscDex("galarica_nuts", "galarica_nuts", "galarica_nut_bush",
                ClocheRenderType.CROP,
                List.of(new DropDex("galarica_nuts", 1, chanceGuaranteed)),
                timeStandard, SoilDex.DIRT, true);

        public static final MiscDex BIG_ROOT = new MiscDex("big_root", "big_root", "big_root",
                ClocheRenderType.GENERIC,
                List.of(new DropDex("big_root", 1, chanceGuaranteed)),
                timeHalved, SoilDex.STONE, false);

        public static final MiscDex ENERGY_ROOT = new MiscDex("energy_root", "energy_root", "energy_root",
                ClocheRenderType.GENERIC,
                List.of(new DropDex("energy_root", 1, chanceGuaranteed)),
                timeHalved, SoilDex.STONE, false);

        public static final MiscDex MEDICINAL_LEEK = new MiscDex("medicinal_leek", "medicinal_leek", "medicinal_leek",
                ClocheRenderType.CROP,
                List.of(new DropDex("medicinal_leek", 4, chanceGuaranteed),
                        new DropDex("medicinal_leek", 1, chanceLow)),
                timeStandard, SoilDex.WATER, false);

        public static final MiscDex POMOHANA = new MiscDex("pomohana", "pomohana", "pomohana",
                ClocheRenderType.GENERIC,
                List.of(new DropDex("pomohana", 2, chanceGuaranteed)),
                timeStandard, SoilDex.DIRT, true);

        public static final MiscDex PAUVILLEA = new MiscDex("pauvillea", "pauvillea", "pauvillea",
                ClocheRenderType.GENERIC,
                List.of(new DropDex("pauvillea", 2, chanceGuaranteed)),
                timeStandard, SoilDex.DIRT, true);

        public static final MiscDex LOBAILA = new MiscDex("lobaila", "lobaila", "lobaila",
                ClocheRenderType.GENERIC,
                List.of(new DropDex("lobaila", 2, chanceGuaranteed)),
                timeStandard, SoilDex.DIRT, true);

        public static final MiscDex WISTENSU = new MiscDex("wistensu", "wistensu", "wistensu",
                ClocheRenderType.GENERIC,
                List.of(new DropDex("wistensu", 2, chanceGuaranteed)),
                timeStandard, SoilDex.DIRT, true);

        public static final MiscDex VOLTACONIA = new MiscDex("voltaconia", "voltaconia", "voltaconia",
                ClocheRenderType.GENERIC,
                List.of(new DropDex("voltaconia", 2, chanceGuaranteed)),
                timeStandard, SoilDex.DIRT, true);

        public static final MiscDex VERDROOT = new MiscDex("verdroot", "verdroot", "verdroot",
                ClocheRenderType.GENERIC,
                List.of(new DropDex("verdroot", 2, chanceGuaranteed)),
                timeStandard, SoilDex.DIRT, true);

        public static final MiscDex MISTLEAF = new MiscDex("mistleaf", "mistleaf", "mistleaf",
                ClocheRenderType.GENERIC,
                List.of(new DropDex("mistleaf", 2, chanceGuaranteed)),
                timeStandard, SoilDex.DIRT, true);

        public static final MiscDex LUCIBELL = new MiscDex("lucibell", "lucibell", "lucibell",
                ClocheRenderType.GENERIC,
                List.of(new DropDex("lucibell", 2, chanceGuaranteed)),
                timeStandard, SoilDex.DIRT, true);

        public static final List<MiscDex> MISCDEX = List.of(
                VIVICHOKE, PEP_UP_FLOWER, HEARTY_GRAINS, GALARICA_NUTS, BIG_ROOT, ENERGY_ROOT, MEDICINAL_LEEK,
                POMOHANA, PAUVILLEA, LOBAILA, WISTENSU, VOLTACONIA, VERDROOT, MISTLEAF, LUCIBELL
        );

        public ResourceLocation seedItem() {
            return ModDex.CM.id(this.seedName);
        }

        public ResourceLocation renderBlock() {
            return ModDex.CM.id(this.renderBlockName);
        }

        public String recipeName() {
            return "misc/" + this.cropName;
        }
    }

    public static final String[] BASICBALLDEX = {
            "poke", "citrine", "azure", "slate", "roseate", "verdant", "premier"
    };

    public static final String[] ANCIENTBALLDEX = {
            "ancient_poke", "ancient_citrine", "ancient_azure", "ancient_slate", "ancient_roseate",
            "ancient_verdant", "ancient_ivory"
    };

    public static final Map<String, String> APRICORN_TO_BALL = new HashMap<>();
    public static final Map<String, String> APRICORN_TO_ANCIENTBALL = new HashMap<>();

    static {
        for (ApricornDex apricorn : ApricornDex.APRICORNDEX) {
            APRICORN_TO_BALL.put(apricorn.colour(), apricorn.basicBall());
            APRICORN_TO_ANCIENTBALL.put(apricorn.colour(), apricorn.ancientBall());
        }
    }
}