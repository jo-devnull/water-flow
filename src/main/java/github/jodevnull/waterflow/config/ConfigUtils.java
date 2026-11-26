package github.jodevnull.waterflow.config;

import github.jodevnull.waterflow.WaterFlow;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITag;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public class ConfigUtils
{
    public static ITag<Block> getBlockTag(String tagName) {
        final var tags = ForgeRegistries.BLOCKS.tags();

        if (tags == null) {
            WaterFlow.logger.error("Tags not loaded yet!");
            return null;
        }

        final TagKey<Block> tagKey = tags.createTagKey(ResourceLocation.parse(tagName.substring(1)));
        return tags.getTag(tagKey);
    }

    public static Set<Block> readList(List<? extends String> list, Predicate<Block> filter, boolean logInfo) {
        final Set<Block> result = new HashSet<>();

        for (final String str : list) {
            if (str.startsWith("#")) {
                result.addAll(readBlockTag(str, filter, logInfo));
            } else {
                final var key = ResourceLocation.parse(str);
                final Block block = ForgeRegistries.BLOCKS.getValue(key);

                if (block == null) {
                    WaterFlow.logger.error("Invalid block: {}", str);
                }

                else if (!filter.test(block)) {
                    result.add(block);
                }
            }
        }

        return result;
    }

    public static Set<Block> readBlockTag(String tagName, Predicate<Block> filter, boolean logInfo) {
        final Set<Block> result = new HashSet<>();
        final var tag = getBlockTag(tagName);

        if (tag == null) {
            return result;
        }

        for (final Block block : tag) {
            if (!filter.test(block)) {
                result.add(block);
            }
        }

        if (logInfo) WaterFlow.logger.info("Loaded {} blocks from tag {}", result.size(), tagName);

        return result;
    }

    public static boolean isResourceLocation(Object o) {
        if (o instanceof String str) {
            return ResourceLocation.isValidResourceLocation(str);
        }

        return false;
    }

    public static boolean isTagOrLocation(Object o) {
        if (o instanceof String str) {
            return isResourceLocation(str.startsWith("#") ? str.substring(1) : str);
        }

        return false;
    }

    public static final class BlockList
    {
        private final ForgeConfigSpec.ConfigValue<List<? extends String>> configValue;
        private final Set<Block> blockSet = new HashSet<>();

        public BlockList(String name, List<? extends String> defaults) {
            this.configValue = Config.Builder.defineList(name, defaults, ConfigUtils::isTagOrLocation);
        }

        public void clear() {
            blockSet.clear();
        }

        public boolean contains(Block block) {
            return blockSet.contains(block);
        }

        public void read(Predicate<Block> inverseFilter) {
            this.clear();
            this.blockSet.addAll(readList(configValue.get(), inverseFilter, true));
        }
    }
}
