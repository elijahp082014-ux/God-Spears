package net.elijahsonicboy.godspears.networking;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public record CycleAbilityPacket() implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<CycleAbilityPacket> TYPE =
            new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("god_spears", "cycle_ability"));

    public static final StreamCodec<FriendlyByteBuf, CycleAbilityPacket> CODEC =
            StreamCodec.unit(new CycleAbilityPacket());

    @Override
    public CustomPacketPayload.@NonNull Type<CycleAbilityPacket> type() {
        return TYPE;
    }
}