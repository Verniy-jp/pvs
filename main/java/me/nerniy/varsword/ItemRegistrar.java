package me.nerniy.varsword;

import me.nerniy.varsword.extenditems.DamascusSword;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ItemRegistrar {
    public static final DeferredRegister<Item> ITEMS_REGISTRAR = DeferredRegister.create(ForgeRegistries.ITEMS, PowerfulVariousSword.MOD_ID);

    //RegisterItems
    public static final RegistryObject<Item> DAMASCUS_SWORD = ITEMS_REGISTRAR.register("damascus_sword", ()-> new DamascusSword());
    //RegisterItems

    public static void ItemsRegister(IEventBus eventBus)
    {
        ITEMS_REGISTRAR.register(eventBus);
    }
}
