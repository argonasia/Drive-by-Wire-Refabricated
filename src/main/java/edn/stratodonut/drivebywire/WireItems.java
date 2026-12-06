package edn.stratodonut.drivebywire;

import com.tterrag.registrate.util.entry.ItemEntry;
import edn.stratodonut.drivebywire.items.WireItem;
import edn.stratodonut.drivebywire.items.WireCutterItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import static edn.stratodonut.drivebywire.DriveByWireMod.REGISTRATE;

public class WireItems {
    static {
        REGISTRATE.setCreativeTab(ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                new ResourceLocation(DriveByWireMod.MOD_ID, "base")));
    }

    public static final ItemEntry<WireItem> WIRE =
            REGISTRATE.item("wire", WireItem::new)
                    .register();

    public static final ItemEntry<WireCutterItem> WIRE_CUTTER =
            REGISTRATE.item("wire_cutter", WireCutterItem::new)
                    .properties(p -> p.stacksTo(1))
                    .register();

    public static void register() {}
}
