package lv;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class Main implements ClientModInitializer {
    public static final String[] NAMES = {"FPS", "Пинг", "CPS", "Клавиши", "Броня"};
    public static final boolean[] ON = {true, true, true, true, true};

    @Override
    public void onInitializeClient() {
        KeyBinding key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Меню визуалов", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_K, "Liquid Visuals"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (key.wasPressed()) client.setScreen(new Menu());
        });
        HudRenderCallback.EVENT.register((context, tick) -> Hud.render(context));
    }
}
