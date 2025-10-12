package me.nerniy.varsword;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;


@Mod(PowerfulVariousSword.MOD_ID)
public class PowerfulVariousSword {
    public static final String MOD_ID = "pvs";
    private static final Logger LOGGER = LogUtils.getLogger();
    IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

    public PowerfulVariousSword()
    {
        LOGGER.info("MOD INITIALIZE");

        modEventBus.addListener(this::CommonSetup);

        ItemRegistrar.ItemsRegister(modEventBus);

        BlockRegistrar.BlocksRegister(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);

        CreativeTabCreator.CreativeTabRegister(modEventBus);

        LOGGER.info("MOD INITIALIZE COMPLETE");
    }

    private void CommonSetup(final FMLCommonSetupEvent commonSetupEvent)
    {
        // When use this?.
    }
}
