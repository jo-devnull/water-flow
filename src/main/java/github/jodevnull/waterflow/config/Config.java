package github.jodevnull.waterflow.config;

import com.google.common.collect.ImmutableList;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;
import java.util.Objects;

public final class Config
{
    static final ForgeConfigSpec.Builder Builder = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec Spec;

    // [general]
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> mEnabledDimensions;

    // [water]
    private static final ForgeConfigSpec.BooleanValue mWaterEvaporation;
    private static final ForgeConfigSpec.IntValue mWaterEvaporationTime;
    private static final ConfigUtils.BlockList mWaterBreakable;

    // [lava]
    private static final ForgeConfigSpec.BooleanValue mLavaCooldown;
    private static final ForgeConfigSpec.ConfigValue<String> mLavaCooldownBlock;

    // [rain]
    private static final ForgeConfigSpec.BooleanValue mRainWater;
    private static final ForgeConfigSpec.IntValue mRainWaterInterval;
    private static final ForgeConfigSpec.IntValue mRainWaterIntensity;
    private static final ForgeConfigSpec.IntValue mHeavyRainWaterInterval;
    private static final ForgeConfigSpec.IntValue mHeavyRainWaterIntensity;

    // [fluidlogged]
    private static final ForgeConfigSpec.BooleanValue mWaterlogging;
    private static final ConfigUtils.BlockList mWaterloggableBlocks;
    private static final ConfigUtils.BlockList mWaterloggablesBlackList;
    private static final ConfigUtils.BlockList mAlwaysFlowThrough;

    static {
        mEnabledDimensions = Builder
            .worldRestart()
            .comment("The mod will be enabled for these dimensions")
            .defineList("enabled_dimensions", Defaults.enabledDimensions, ConfigUtils::isResourceLocation);

        mWaterEvaporation = Builder
            .comment("If true, small pockets of water will slowly evaporate over time.")
            .comment("This does not affect full blocks of water.")
            .define("water_evaporation", true);

        mWaterEvaporationTime = Builder
            .comment("The amount of random ticks it takes for water to evaporate. Set it to")
            .comment("a low value to make water evaporate faster.")
            .defineInRange("water_evaporation_time", 8, 1, 15);

        Builder.comment("Defines which blocks water should break when in contact");
        mWaterBreakable = new ConfigUtils.BlockList("water_breakable", Defaults.waterBreakable);

        mLavaCooldown = Builder
            .comment("If true, lava placed by the player will eventually cooldown into a block.")
            .define("lava_cools_down", true);

        mLavaCooldownBlock = Builder
            .comment(" The block that lava will turn into after cooling down.")
            .define("lava_cools_into", "minecraft:basalt");

        mRainWater = Builder
            .comment("If true, water will spawn during rain.")
            .define("rain_water", true);

        mRainWaterInterval = Builder
            .comment("The interval (in ticks) for spawning water during normal rain.")
            .defineInRange("rain_water_interval", 20, 0, 100);

        mRainWaterIntensity = Builder
            .comment("The amount of water to spawn during normal rain.")
            .defineInRange("rain_water_interval", 1, 1, 8);

        mHeavyRainWaterInterval = Builder
            .comment(" The interval (in ticks) to spawn water during heavy rain.")
            .defineInRange("rain_flooding_interval", 15, 0, 100);

        mHeavyRainWaterIntensity = Builder
            .comment("The amount of water to spawn during heavy rain.")
            .defineInRange("rain_water_interval", 1, 1, 8);

        mWaterlogging = Builder.comment("Enable or disable custom waterlogging")
            .define("waterlogging_enabled", true);

        Builder.comment("Which blocks water should be able to flow through it");
        mWaterloggableBlocks = new ConfigUtils.BlockList("waterloggable_blocks", Defaults.waterloggables);

        Builder.comment("Which blocks water SHOULD NOT be able to flow through it");
        mWaterloggablesBlackList = new ConfigUtils.BlockList("waterloggable_blacklist", Defaults.empty);

        Builder.comment("Defines which blocks water will flow through it regardless of the state of the block.");
        mAlwaysFlowThrough = new ConfigUtils.BlockList("always_flow_through", Defaults.alwaysFlowThrough);

        Spec = Builder.build();
    }

    public static boolean enabledInDimension(ResourceKey<Level> dimension) {
        return mEnabledDimensions.get().contains(dimension.location().toString());
    }

    public static boolean waterEvaporationEnabled() {
        return mWaterEvaporation.get();
    }

    public static int getEvaporationTime() {
        return mWaterEvaporationTime.get();
    }

    public static boolean lavaCooldownEnabled() {
        return mLavaCooldown.get();
    }

    private static Block mLavaCoolsIntoBlock = Blocks.BASALT;

    public static BlockState blockThatLavaCoolsInto() {
        return mLavaCoolsIntoBlock.defaultBlockState();
    }

    public static boolean rainWaterEnabled() {
        return mRainWater.get();
    }

    public static int rainWaterInterval() {
        return mRainWaterInterval.get();
    }

    public static int rainWaterIntensity() {
        return mRainWaterIntensity.get();
    }

    public static int rainFloodingInterval() {
        return mHeavyRainWaterInterval.get();
    }

    public static int rainFloodingIntensity() {
        return mHeavyRainWaterIntensity.get();
    }

    public static boolean isEnabled(Level level) {
        return enabledInDimension(level.dimension());
    }

    public static boolean alwaysFlowsThrough(BlockState state) {
        return mAlwaysFlowThrough.contains(state.getBlock());
    }

    public static boolean isWaterBreakable(BlockState state) {
        return mWaterBreakable.contains(state.getBlock());
    }

    public static boolean isWaterloggable(BlockState state) {
        return mWaterloggableBlocks.contains(state.getBlock());
    }

    public static void reload() {
        final var key = ResourceLocation.parse(mLavaCooldownBlock.get());
        final var block = ForgeRegistries.BLOCKS.getValue(key);
        mLavaCoolsIntoBlock = Objects.requireNonNullElse(block, Blocks.BASALT);

        mWaterBreakable.read(b -> false);
        mWaterloggablesBlackList.read(b -> false);
        mAlwaysFlowThrough.read(mWaterloggablesBlackList::contains);
        mWaterloggableBlocks.read(mWaterloggablesBlackList::contains);
    }

    public static final class Defaults
    {
        public static final ImmutableList<String> empty = ImmutableList.of();

        public static final ImmutableList<String> enabledDimensions = ImmutableList.of(
            "minecraft:overworld",
            "minecraft:the_end"
        );

        public static final ImmutableList<String> alwaysFlowThrough = ImmutableList.of(
            "#minecraft:leaves",
            "minecraft:light",
            "minecraft:barrier",
            "minecraft:iron_trapdoor"
        );

        public static final ImmutableList<String> waterBreakable = ImmutableList.of(
            "minecraft:snow",
            "minecraft:snow_block"
        );

        public static final ImmutableList<String> waterloggables = ImmutableList.of("#waterflow:waterloggables");
    }
}
