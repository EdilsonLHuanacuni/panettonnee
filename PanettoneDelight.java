package com.cozy.panetonedelight;

import com.cozy.panetonedelight.registry.ModBlocks;
import com.cozy.panetonedelight.registry.ModCreativeTabs;
import com.cozy.panetonedelight.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(PanettoneDelight.MOD_ID)
public class PanettoneDelight {
    public static final String MOD_ID = "panetonedelight";

    public PanettoneDelight(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
    }
}
