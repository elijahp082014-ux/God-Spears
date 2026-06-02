package net.elijahsonicboy.godspears.networking;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public record TidalWavePacket() implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<TidalWavePacket> TYPE =
            new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("god_spears", "tidal_wave_sky"));

    public static final StreamCodec<RegistryFriendlyByteBuf, TidalWavePacket> CODEC =
            StreamCodec.unit(new TidalWavePacket());

    @Override
    public CustomPacketPayload.@NonNull Type<TidalWavePacket> type() {
        return TYPE;
    }
}