package github.jodevnull.waterflow.datagen;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllTags;
import github.jodevnull.waterflow.ModBlocks;
import github.jodevnull.waterflow.ModTags;
import github.jodevnull.waterflow.WaterFlow;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.concurrent.CompletableFuture;

@ParametersAreNonnullByDefault
public class ModBlockTagProvider extends BlockTagsProvider
{
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, WaterFlow.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        for (final var block : ModBlocks.CHANNELS.list()) {
            this.tag(ModTags.Blocks.WATER_CHANNELS).add(block.get());
        }

        this.tag(ModTags.Blocks.EARTHY_CHANNELS)
            .add(ModBlocks.DIRT_CHANNEL.get())
            .add(ModBlocks.SAND_CHANNEL.get());

        this.tag(ModTags.Blocks.NEEDS_WATER_SOURCE)
            .add(Blocks.KELP)
            .add(Blocks.KELP_PLANT)
            .add(Blocks.TALL_SEAGRASS)
            .add(Blocks.SEAGRASS)
            .add(Blocks.BUBBLE_COLUMN)
            .addOptionalTag(BlockTags.UNDERWATER_BONEMEALS);

        this.tag(ModTags.Blocks.WATERLOGGABLES)
            .addOptionalTag(BlockTags.STAIRS)
            .addOptionalTag(BlockTags.SLABS)
            .addOptionalTag(BlockTags.FENCES)
            .addOptionalTag(BlockTags.FENCE_GATES)
            .addOptionalTag(BlockTags.DOORS)
            .addOptionalTag(BlockTags.TRAPDOORS)
            .addOptionalTag(BlockTags.PRESSURE_PLATES)
            .addOptionalTag(BlockTags.BUTTONS)
            .addOptionalTag(BlockTags.WALLS)
            .addOptionalTag(BlockTags.WOOL_CARPETS)
            .addOptionalTag(BlockTags.BEDS)
            .addOptionalTag(BlockTags.CANDLES)
            .addOptionalTag(BlockTags.BANNERS)
            .addOptionalTag(BlockTags.LEAVES)
            .addOptionalTag(BlockTags.SAPLINGS)
            .addOptionalTag(BlockTags.FLOWERS)
            .addOptionalTag(BlockTags.CROPS)
            .addOptionalTag(BlockTags.ANVIL)
            .addOptionalTag(BlockTags.SIGNS)
            .addOptionalTag(BlockTags.WALL_HANGING_SIGNS)
            .addOptionalTag(BlockTags.RAILS)
            .addOptionalTag(Tags.Blocks.GLASS_PANES)
            .addOptionalTag(Tags.Blocks.CHESTS);

        this.tag(ModTags.Blocks.WATERLOGGABLES)
            .add(Blocks.IRON_BARS)
            .add(Blocks.CHAIN)
            .add(Blocks.SNOW)
            .add(Blocks.MOSS_CARPET)
            .add(Blocks.POINTED_DRIPSTONE)
            .add(Blocks.AMETHYST_CLUSTER)
            .add(Blocks.SMALL_AMETHYST_BUD)
            .add(Blocks.MEDIUM_AMETHYST_BUD)
            .add(Blocks.LARGE_AMETHYST_BUD)
            .add(Blocks.BUDDING_AMETHYST)
            .add(Blocks.SEA_PICKLE)
            .add(Blocks.GLOW_LICHEN)
            .add(Blocks.GRASS)
            .add(Blocks.TALL_GRASS)
            .add(Blocks.FERN)
            .add(Blocks.LARGE_FERN)
            .add(Blocks.DEAD_BUSH)
            .add(Blocks.BROWN_MUSHROOM)
            .add(Blocks.RED_MUSHROOM)
            .add(Blocks.CRIMSON_FUNGUS)
            .add(Blocks.WARPED_FUNGUS)
            .add(Blocks.BAMBOO)
            .add(Blocks.SUGAR_CANE)
            .add(Blocks.CRIMSON_ROOTS)
            .add(Blocks.WARPED_ROOTS)
            .add(Blocks.WEEPING_VINES)
            .add(Blocks.TWISTING_VINES)
            .add(Blocks.VINE)
            .add(Blocks.BIG_DRIPLEAF)
            .add(Blocks.SMALL_DRIPLEAF)
            .add(Blocks.GLOW_LICHEN)
            .add(Blocks.HANGING_ROOTS)
            .add(Blocks.TURTLE_EGG)
            .add(Blocks.SNIFFER_EGG)
            .add(Blocks.FROGSPAWN)
            .add(Blocks.SWEET_BERRY_BUSH)

            .add(Blocks.TUBE_CORAL)
            .add(Blocks.BRAIN_CORAL)
            .add(Blocks.BUBBLE_CORAL)
            .add(Blocks.FIRE_CORAL)
            .add(Blocks.HORN_CORAL)

            .add(Blocks.TUBE_CORAL_FAN)
            .add(Blocks.BRAIN_CORAL_FAN)
            .add(Blocks.BUBBLE_CORAL_FAN)
            .add(Blocks.FIRE_CORAL_FAN)
            .add(Blocks.HORN_CORAL_FAN)

            .add(Blocks.DEAD_TUBE_CORAL)
            .add(Blocks.DEAD_BRAIN_CORAL)
            .add(Blocks.DEAD_BUBBLE_CORAL)
            .add(Blocks.DEAD_FIRE_CORAL)
            .add(Blocks.DEAD_HORN_CORAL)

            .add(Blocks.DEAD_TUBE_CORAL_FAN)
            .add(Blocks.DEAD_BRAIN_CORAL_FAN)
            .add(Blocks.DEAD_BUBBLE_CORAL_FAN)
            .add(Blocks.DEAD_FIRE_CORAL_FAN)
            .add(Blocks.DEAD_HORN_CORAL_FAN)

            .add(Blocks.COBWEB)
            .add(Blocks.SCULK_VEIN)
            .add(Blocks.SCULK_SHRIEKER)
            .add(Blocks.SCULK_SENSOR)
            .add(Blocks.CALIBRATED_SCULK_SENSOR)

            .add(Blocks.TORCH)
            .add(Blocks.SOUL_TORCH)
            .add(Blocks.REDSTONE_TORCH)
            .add(Blocks.LANTERN)
            .add(Blocks.SOUL_LANTERN)
            .add(Blocks.END_ROD)

            .add(Blocks.STONECUTTER)
            .add(Blocks.GRINDSTONE)
            .add(Blocks.CAMPFIRE)
            .add(Blocks.BREWING_STAND)
            .add(Blocks.CAULDRON)
            .add(Blocks.BELL)
            .add(Blocks.BEACON)
            .add(Blocks.CONDUIT)
            .add(Blocks.LADDER)
            .add(Blocks.SCAFFOLDING)
            .add(Blocks.LIGHTNING_ROD)
            .add(Blocks.FLOWER_POT)
            .add(Blocks.DECORATED_POT)

            .add(Blocks.WITHER_SKELETON_SKULL)
            .add(Blocks.WITHER_SKELETON_WALL_SKULL)
            .add(Blocks.PLAYER_HEAD)
            .add(Blocks.PLAYER_WALL_HEAD)
            .add(Blocks.CREEPER_HEAD)
            .add(Blocks.CREEPER_WALL_HEAD)
            .add(Blocks.ZOMBIE_HEAD)
            .add(Blocks.ZOMBIE_WALL_HEAD)
            .add(Blocks.PIGLIN_HEAD)
            .add(Blocks.PIGLIN_WALL_HEAD)
            .add(Blocks.DRAGON_HEAD)
            .add(Blocks.DRAGON_WALL_HEAD)
            .add(Blocks.DRAGON_EGG)

            .add(Blocks.LEVER)
            .add(Blocks.PISTON_HEAD);

        this.tag(ModTags.Blocks.WATERLOGGABLES)
            .addOptionalTag(ModTags.Blocks.CREATE_WATERLOGGABLES);

        this.tag(ModTags.Blocks.CREATE_WATERLOGGABLES)
            .addOptionalTag(AllTags.AllBlockTags.TOOLBOXES.tag);

        this.tag(ModTags.Blocks.CREATE_WATERLOGGABLES)
            .add(AllBlocks.SHAFT.get())
            .add(AllBlocks.COGWHEEL.get())
            .add(AllBlocks.SCHEMATIC_TABLE.get())
            .add(AllBlocks.CREATIVE_MOTOR.get())
            .add(AllBlocks.NOZZLE.get())
            .add(AllBlocks.TURNTABLE.get())
            .add(AllBlocks.BELT.get())
            .add(AllBlocks.HAND_CRANK.get())
            .add(AllBlocks.WOODEN_BRACKET.get())
            .add(AllBlocks.METAL_BRACKET.get())
            .add(AllBlocks.FLUID_PIPE.get())
            .add(AllBlocks.MECHANICAL_PUMP.get())
            .add(AllBlocks.SMART_FLUID_PIPE.get())
            .add(AllBlocks.FLUID_VALVE.get())
            .add(AllBlocks.COPPER_VALVE_HANDLE.get())
            .add(AllBlocks.PISTON_EXTENSION_POLE.get())
            .add(AllBlocks.GANTRY_SHAFT.get())
            .add(AllBlocks.MECHANICAL_DRILL.get())
            .add(AllBlocks.MECHANICAL_SAW.get())
            .add(AllBlocks.DEPLOYER.get())
            .add(AllBlocks.MECHANICAL_HARVESTER.get())
            .add(AllBlocks.MECHANICAL_PLOUGH.get())
            .add(AllBlocks.SAIL_FRAME.get())
            .add(AllBlocks.SAIL.get())
            .add(AllBlocks.TRACK.get())
            .add(AllBlocks.ITEM_HATCH.get())
            .add(AllBlocks.CLIPBOARD.get())
            .add(AllBlocks.PECULIAR_BELL.get())
            .add(AllBlocks.HAUNTED_BELL.get())
            .add(AllBlocks.ORANGE_NIXIE_TUBE.get());
    }
}
