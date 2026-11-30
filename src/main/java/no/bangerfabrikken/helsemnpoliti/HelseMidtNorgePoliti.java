package no.bangerfabrikken.helsemnpoliti;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import no.bangerfabrikken.helsemnpoliti.network.AlarmSoundPayload;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(HelseMidtNorgePoliti.MOD_ID)
public final class HelseMidtNorgePoliti {
    public static final String MOD_ID = "helsemnpoliti";

    public HelseMidtNorgePoliti(IEventBus modEventBus) {
        ModSounds.SOUND_EVENTS.register(modEventBus);
        modEventBus.addListener(this::registerPayloads);
        NeoForge.EVENT_BUS.register(PoliceEvents.class);
    }

    private void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(AlarmSoundPayload.TYPE, AlarmSoundPayload.STREAM_CODEC,
            (payload, context) -> context.enqueueWork(() ->
                no.bangerfabrikken.helsemnpoliti.client.ClientAlarmSoundController.play(payload.soundId())));
    }
}
