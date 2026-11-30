package no.bangerfabrikken.helsemnpoliti;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
        DeferredRegister.create(Registries.SOUND_EVENT, HelseMidtNorgePoliti.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> DANGER_SIREN =
        SOUND_EVENTS.register("danger_siren_alarm", () ->
            SoundEvent.createFixedRangeEvent(
                ResourceLocation.fromNamespaceAndPath(HelseMidtNorgePoliti.MOD_ID, "danger_siren_alarm"), 250.0F));

    private ModSounds() {}
}
