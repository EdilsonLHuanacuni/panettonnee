package com.cozy.panetonedelight.registry;

import com.cozy.panetonedelight.PanettoneDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PanettoneDelight.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> PANETTONE_TAB = CREATIVE_MODE_TABS.register("panettone_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.panetonedelight"))
                    .icon(() -> new ItemStack(ModItems.GLAZED_PANETTONE.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CANDIED_FRUIT.get());
                        output.accept(ModItems.CHOCOLATE_CHIPS.get());
                        output.accept(ModItems.SWEET_GLAZE.get());
                        output.accept(ModItems.BASE_DOUGH_BOWL.get());
                        output.accept(ModItems.PANETTONE_DOUGH_BOWL.get());
                        output.accept(ModItems.CHOCOTONE_DOUGH_BOWL.get());
                        output.accept(ModItems.RAW_PANETTONE.get());
                        output.accept(ModItems.RAW_CHOCOTONE.get());
                        output.accept(ModItems.PANETTONE.get());
                        output.accept(ModItems.CHOCOTONE.get());
                        output.accept(ModItems.GLAZED_PANETTONE.get());
                        output.accept(ModItems.PANETTONE_SLICE.get());
                        output.accept(ModItems.CHOCOTONE_SLICE.get());
                        output.accept(ModItems.GLAZED_PANETTONE_SLICE.get());
                        output.accept(ModItems.HOT_CHOCOLATE_MUG.get());
                    })
                    .build());
}
