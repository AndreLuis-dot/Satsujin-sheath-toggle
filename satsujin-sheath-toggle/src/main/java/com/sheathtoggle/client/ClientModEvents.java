package com.sheathtoggle.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.sheathtoggle.SheathToggle;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = SheathToggle.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    // Criada so no evento de registro (nao no carregamento da classe), para nao mexer em
    // classes do cliente durante a construcao paralela dos mods.
    private static KeyMapping toggleKey;

    public static KeyMapping getToggleKey() {
        return toggleKey;
    }

    @SubscribeEvent
    public static void onRegisterKeys(RegisterKeyMappingsEvent event) {
        toggleKey = new KeyMapping(
                "key.sheathtoggle.toggle",
                KeyConflictContext.IN_GAME,
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_V,
                "key.categories.sheathtoggle"
        );
        event.register(toggleKey);
    }
}
