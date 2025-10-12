package me.nerniy.varsword.extenditems;

import me.nerniy.varsword.ItemRegistrar;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class DamascusSword extends SwordItem {
    public DamascusSword()
    {
        super(Tiers.NETHERITE,12,1f,new Properties().rarity(Rarity.EPIC));
    }
}
