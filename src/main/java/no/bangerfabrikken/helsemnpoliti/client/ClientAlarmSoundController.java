package no.bangerfabrikken.helsemnpoliti.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.resources.ResourceLocation;

/** Plays alarm sounds locally through Minecraft's jukebox/records volume category. */
public final class ClientAlarmSoundController {
    private ClientAlarmSoundController() { }

    public static void play(ResourceLocation soundId) {
        Minecraft.getInstance().execute(() -> Minecraft.getInstance().getSoundManager().play(
            new SimpleSoundInstance(soundId, SoundSource.RECORDS, 1.0F, 1.0F,
                RandomSource.create(), false, 0,
                net.minecraft.client.resources.sounds.SoundInstance.Attenuation.NONE,
                0.0D, 0.0D, 0.0D, true)));
    }
}
