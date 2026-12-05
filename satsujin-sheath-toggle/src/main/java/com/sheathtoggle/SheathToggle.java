package com.sheathtoggle;

import com.mojang.logging.LogUtils;
import com.sheathtoggle.network.NetworkHandler;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(SheathToggle.MOD_ID)
public class SheathToggle {
    public static final String MOD_ID = "sheathtoggle";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SheathToggle() {
        // O construtor roda em paralelo com o de centenas de mods: nao faz nada pesado aqui.
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        modBus.addListener(this::commonSetup);
        LOGGER.info("[sheathtoggle] construido");
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(NetworkHandler::register);
        LOGGER.info("[sheathtoggle] canal de rede registrado");
    }
}
