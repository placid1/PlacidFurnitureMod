package net.placid.furnituremod.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.placid.furnituremod.FurnitureMod;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FurnitureMod.MOD_ID);

    public static void register(IEventBus eventBus){
        ITEMS.register((eventBus));

    }


}
