package me.nerniy.varsword;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.Tags;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CreativeTabCreator {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TAB_CREATOR = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PowerfulVariousSword.MOD_ID);

    public static final RegistryObject<CreativeModeTab> POWERFUL_VARIOUS_SWORDS = CREATIVE_TAB_CREATOR.register("pvs_tab", ()->CreativeModeTab.builder()
            .icon( () ->new ItemStack(Items.ACACIA_LOG) )
            .title(Component.translatable("itemGroup.pvs_tab"))
            .displayItems( (itemDisplayParameters, output) -> {
                output.accept(ItemRegistrar.DAMASCUS_SWORD.get());
            })
            .build());

    public static void CreativeTabRegister(IEventBus eventBus)
    {
        CREATIVE_TAB_CREATOR.register(eventBus);
    }
}
