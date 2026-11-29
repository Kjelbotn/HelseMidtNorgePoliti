package no.bangerfabrikken.helsemnpoliti;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.javafmlmod.FMLJavaModLoadingContext;
import net.neoforged.neoforge.common.NeoForge;

@Mod(HelseMidtNorgePoliti.MOD_ID)
public final class HelseMidtNorgePoliti {
    public static final String MOD_ID = "helsemnpoliti";

    public HelseMidtNorgePoliti() {
        ModSounds.SOUND_EVENTS.register(FMLJavaModLoadingContext.get().getModEventBus());
        NeoForge.EVENT_BUS.register(PoliceEvents.class);
    }
}
