package github.jodevnull.waterflow.event;

import github.jodevnull.waterflow.ModRecipeTypes;
import github.jodevnull.waterflow.core.api.IWaterSystem;
import github.jodevnull.waterflow.core.fluid.FluidUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Optional;

@Mod.EventBusSubscriber
public final class RecipeEventHandler
{
    @SubscribeEvent
    public static void onWaterInteraction(PlayerInteractEvent.RightClickBlock event)
    {
        final var world = event.getLevel();
        final var player = event.getEntity();
        final var hand = event.getHand();

        if (world.isClientSide() || player.getItemInHand(hand).isEmpty()) {
            return;
        }

        BlockPos pos = event.getPos();

        if (!FluidUtils.isFiniteWater(world, pos)) {
            pos = pos.relative(event.getHitVec().getDirection());
        }

        if (FluidUtils.isFiniteWater(world, pos)) {
            final var result = handleWaterInteraction((ServerLevel) world, player, hand, pos);

            if (result.isPresent()) {
                event.setCancellationResult(result.get());
                event.cancel();
            }
        }
    }

    public static Optional<InteractionResult> handleWaterInteraction(ServerLevel level, Player player, InteractionHand hand, BlockPos pos) {
        final var input = player.getItemInHand(hand);
        final var container = new SimpleContainer(input);

        final var recipeOpt =
            level.getRecipeManager().getRecipeFor(ModRecipeTypes.WATER_INTERACTION.get(), container, level);

        if (recipeOpt.isEmpty())
            return Optional.empty();

        final var recipe = recipeOpt.get();
        final int minWaterRequired = recipe.getAmount();
        final int waterLevel = IWaterSystem.getWaterLevel(level, pos).orElse(-1);

        if (waterLevel < minWaterRequired)
            return Optional.of(InteractionResult.PASS);

        IWaterSystem.setWaterLevel(level, pos, waterLevel - minWaterRequired);

        final ItemStack output = recipe.getOutput();

        if (recipe.consumeInput()) {
            player.getItemInHand(hand).shrink(1);
        }

        if (!output.isEmpty()) {
            player.getInventory().add(recipe.getOutput());
        }

        return Optional.of(InteractionResult.SUCCESS);
    }
}