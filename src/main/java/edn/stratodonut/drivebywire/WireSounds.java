package edn.stratodonut.drivebywire;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class WireSounds {
    public static final SoundEvent PLUG_IN = registerSoundEvents("plug_in");
    public static final SoundEvent PLUG_OUT = registerSoundEvents("plug_out");

    private static SoundEvent registerSoundEvents(String name) {
        ResourceLocation id = new ResourceLocation(DriveByWireMod.MOD_ID, name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void register() {
        // Static initialization triggers registration
    }
}
