package edn.stratodonut.drivebywire;

import com.mojang.logging.LogUtils;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.TooltipHelper;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

public class DriveByWireMod implements ModInitializer {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final String MOD_ID = "drivebywire";
    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MOD_ID);

    static {
        REGISTRATE.setTooltipModifierFactory(item ->
                new ItemDescription.Modifier(item, TooltipHelper.Palette.STANDARD_CREATE));
    }

    @Override
    public void onInitialize() {
        WireCreativeTabs.register();
        WireBlocks.register();
        WireBlockEntities.register();
        WireItems.register();
        WirePackets.registerPackets();
        WireSounds.register();
        ServerEvents.register();

        REGISTRATE.register();
    }

    public static void warn(String format, Object arg) {
        LOGGER.warn(format, arg);
    }

    public static void warn(String format, Object... args) {
        LOGGER.warn(format, args);
    }

    public static ResourceLocation getResource(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
