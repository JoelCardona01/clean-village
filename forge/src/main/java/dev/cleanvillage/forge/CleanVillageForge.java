package dev.cleanvillage.forge;

import dev.cleanvillage.CleanVillage;
import dev.cleanvillage.registry.ModContent;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.registries.RegisterEvent;

/** Forge entry point (Forge 52 / Minecraft 1.21.1): registration through RegisterEvent on the mod bus. */
@Mod(CleanVillage.MOD_ID)
public final class CleanVillageForge {
    public CleanVillageForge() {
        CleanVillage.init(FMLPaths.CONFIGDIR.get());
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        modBus.addListener((RegisterEvent e) -> {
            if (e.getRegistryKey().equals(Registries.SOUND_EVENT)) {
                e.register(Registries.SOUND_EVENT, h -> ModContent.registerSounds(h::register));
            } else if (e.getRegistryKey().equals(Registries.BLOCK)) {
                e.register(Registries.BLOCK, h -> ModContent.registerBlocks(h::register));
            } else if (e.getRegistryKey().equals(Registries.ITEM)) {
                e.register(Registries.ITEM, h -> ModContent.registerItems(h::register));
            }
        });
        modBus.addListener((BuildCreativeModeTabContentsEvent e) -> {
            if (e.getTabKey().equals(ModContent.TOOLS_TAB)) {
                for (Item item : ModContent.TAB_ITEMS) e.accept(item);
            }
        });
    }
}
