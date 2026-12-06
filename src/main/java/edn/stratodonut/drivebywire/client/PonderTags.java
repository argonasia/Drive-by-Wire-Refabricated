package edn.stratodonut.drivebywire.client;

import com.simibubi.create.foundation.ponder.PonderRegistry;
import com.simibubi.create.foundation.ponder.PonderTag;
import edn.stratodonut.drivebywire.DriveByWireMod;
import edn.stratodonut.drivebywire.LoadedMods;
import edn.stratodonut.drivebywire.WireBlocks;
import edn.stratodonut.drivebywire.WireItems;
import net.minecraft.world.level.block.Blocks;

public class PonderTags {
    public static final PonderTag SIGNAL_SOURCES = new PonderTag(DriveByWireMod.getResource("signal_sources"))
            .item(WireItems.WIRE.get(), true, false)
            .defaultLang("Multi-channel Sources", "Components which emit signals on multiple channels")
            .addToIndex();

    public static void register() {
        PonderRegistry.TAGS.forTag(SIGNAL_SOURCES)
                .add(WireItems.WIRE)
                .add(Blocks.LECTERN)
                .add(WireBlocks.CONTROLLER_HUB);

        LoadedMods.TWEAKED_CONTROLLERS.runIfInstalled(() -> () -> {
            PonderRegistry.TAGS.forTag(SIGNAL_SOURCES).add(WireBlocks.TWEAKED_HUB);
        });
    }
}
