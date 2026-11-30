package no.bangerfabrikken.helsemnpoliti.network;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/** Server-to-client request to play the prison siren in the jukebox/records category. */
public record AlarmSoundPayload(ResourceLocation soundId) implements CustomPacketPayload {
    public static final Type<AlarmSoundPayload> TYPE = new Type<>(
        ResourceLocation.fromNamespaceAndPath("helsemnpoliti", "alarm_sound"));

    public static final StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, AlarmSoundPayload> STREAM_CODEC =
        StreamCodec.composite(ResourceLocation.STREAM_CODEC, AlarmSoundPayload::soundId, AlarmSoundPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
