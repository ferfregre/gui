package dev.loya.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class LoyaClient implements ClientModInitializer {
    public static final String MOD_ID = "loya";
    private static KeyBinding openClickGui;

    @Override
    public void onInitializeClient() {
        openClickGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.loya.clickgui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.loya"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openClickGui.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new ClickGuiScreen());
                }
            }
        });

        HudOverlay.register();
    }
}
