package edn.stratodonut.drivebywire;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

public enum LoadedMods {
    TWEAKED_CONTROLLERS("create_tweaked_controllers");

    private final String id;
    LoadedMods(String mod_id) { id = mod_id; }

    public ResourceLocation relative(String path) {
        return new ResourceLocation(id, path);
    }

    public boolean isLoaded() {
        return FabricLoader.getInstance().isModLoaded(id);
    }

    public void runIfInstalled(Supplier<Runnable> runnable) {
        if (isLoaded()) {
            runnable.get().run();
        }
    }
}
