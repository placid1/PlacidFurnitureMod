package net.placid.furnituremod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.placid.furnituremod.FurnitureMod;
import net.placid.furnituremod.block.ModBlocks;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FurnitureMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> FURNITURE_TAB = CREATIVE_MODE_TABS.register("furniture_stuff_tab",
            () -> CreativeModeTab.builder().icon( () -> new ItemStack(Items.BROWN_MUSHROOM_BLOCK))
                    .title(Component.translatable("creativetab.furnituremod.furniture_stuff"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.BENCH.get());

                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }


}
