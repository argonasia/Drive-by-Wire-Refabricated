package edn.stratodonut.drivebywire;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class WireCreativeTabs {
    public static final CreativeModeTab BASE_CREATIVE_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            new ResourceLocation(DriveByWireMod.MOD_ID, "base"),
            FabricItemGroup.builder()
                    .title(Component.translatable("itemGroup.drivebywire"))
                    .icon(() -> WireItems.WIRE.asStack())
                    .displayItems((displayParams, output) -> {
                        acceptSafe(output, WireItems.WIRE.asStack());
                        acceptSafe(output, WireItems.WIRE_CUTTER.asStack());
                        acceptSafe(output, WireBlocks.CONTROLLER_HUB.asStack());
                        acceptSafe(output, WireBlocks.BACKUP_BLOCK.asStack());

                        if (FabricLoader.getInstance().isModLoaded("create_tweaked_controllers")) {
                            acceptSafe(output, WireBlocks.TWEAKED_HUB.asStack());
                        }
                    })
                    .build()
    );

    private static void acceptSafe(CreativeModeTab.Output output, ItemStack stack) {
        if (!stack.isEmpty() && stack.getItem() != Items.AIR) {
            output.accept(stack);
        }
    }

    public static void register() {
        // Static initialization triggers registration
    }
}
