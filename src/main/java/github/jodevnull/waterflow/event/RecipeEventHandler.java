package github.jodevnull.waterflow.event;

import github.jodevnull.waterflow.ModRecipeTypes;
import github.jodevnull.waterflow.core.api.IWaterSystem;
import github.jodevnull.waterflow.core.fluid.FluidUtils;
import github.jodevnull.waterflow.core.utils.WaterEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public final class RecipeEventHandler
{
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onWaterInteraction(PlayerInteractEvent.RightClickBlock event)
    {
        final var world = event.getLevel();
        final var player = event.getEntity();
        final var hand = event.getHand();
        final var pos = event.getPos().relative(event.getHitVec().getDirection());

        if (FluidUtils.isNaturalWater(world, pos)) {
            return;
        }

        if (player.getItemInHand(hand).isEmpty()) {
            return;
        }

        if (world.isClientSide()) {
            event.setCancellationResult(InteractionResult.sidedSuccess(true));
        }

        else event.setCancellationResult(
            handleWaterInteraction((ServerLevel) world, player, hand, pos)
        );

        WaterEffects.bottleFill(world, pos);
        event.cancel();
    }

    public static InteractionResult handleWaterInteraction(ServerLevel level, Player player, InteractionHand hand, BlockPos pos) {
        final var input = player.getItemInHand(hand);
        final var container = new SimpleContainer(input);

        if (player.getItemInHand(hand) != input)
            return InteractionResult.PASS;

        final var recipeOpt =
            level.getRecipeManager().getRecipeFor(ModRecipeTypes.WATER_INTERACTION.get(), container, level);

        if (recipeOpt.isEmpty())
            return InteractionResult.PASS;

        final var recipe = recipeOpt.get();
        final int minWaterRequired = recipe.getAmount();
        final int waterLevel = IWaterSystem.getWaterLevel(level, pos).orElse(-1);

        if (waterLevel < minWaterRequired)
            return InteractionResult.PASS;

        IWaterSystem.setWaterLevel(level, pos, waterLevel - minWaterRequired);

        player.getItemInHand(hand).shrink(1);
        player.getInventory().add(recipe.getOutput());

        return InteractionResult.sidedSuccess(false);
    }
}