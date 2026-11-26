package de.leximon.fluidlogged;

import de.leximon.fluidlogged.network.forge.ClientboundFluidUpdatePacket;
import de.leximon.fluidlogged.network.forge.ClientboundSectionFluidsUpdatePacket;
import github.jodevnull.waterflow.WaterFlow;
import net.minecraft.core.IdMapper;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Optional;

public class FluidloggedForge
{
    public static final String PROTOCOL_VERSION = "1";

    public static final SimpleChannel PACKET_CHANNEL = NetworkRegistry.newSimpleChannel(
        WaterFlow.res("fluidlogged_channel"),
        () -> PROTOCOL_VERSION,
        PROTOCOL_VERSION::equals,
        PROTOCOL_VERSION::equals
    );

    public static IdMapper<FluidState> fluidStateIdMapper;

    public static void register(IEventBus modEventBus) {
        registerPackets();
        modEventBus.addListener(FluidloggedForge::loadComplete);
    }

    public static void loadComplete(FMLLoadCompleteEvent event) {
        IdMapper<FluidState> idMapper = new IdMapper<>();

        for (Fluid fluid : ForgeRegistries.FLUIDS) {
            for(FluidState fluidstate : fluid.getStateDefinition().getPossibleStates()) {
                idMapper.add(fluidstate);
            }
        }

        fluidStateIdMapper = idMapper;
    }

    public static void registerPackets() {
        PACKET_CHANNEL.registerMessage(
                0, ClientboundFluidUpdatePacket.class,
                ClientboundFluidUpdatePacket::write, ClientboundFluidUpdatePacket::read,
                ClientboundFluidUpdatePacket::apply,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );

        PACKET_CHANNEL.registerMessage(
                1, ClientboundSectionFluidsUpdatePacket.class,
                ClientboundSectionFluidsUpdatePacket::write, ClientboundSectionFluidsUpdatePacket::read,
                ClientboundSectionFluidsUpdatePacket::apply,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
    }
}
