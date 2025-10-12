package me.nerniy.varsword;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.event.RenderHighlightEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class BlockRegistrar {
    public static final DeferredRegister<Block> BLOCK_REGISTRAR = DeferredRegister.create(ForgeRegistries.BLOCKS, PowerfulVariousSword.MOD_ID);

    public static void BlocksRegister(IEventBus eventBus)
    {
        BLOCK_REGISTRAR.register(eventBus);
    }
}
