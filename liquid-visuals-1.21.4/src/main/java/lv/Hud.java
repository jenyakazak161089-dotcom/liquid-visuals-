package lv;

import java.util.ArrayDeque;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import org.lwjgl.glfw.GLFW;

public final class Hud {
    private static final ArrayDeque<Long> clicks = new ArrayDeque<>();
    private static boolean wasDown;

    public static void render(DrawContext c) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        long now = System.currentTimeMillis();
        boolean down = mc.currentScreen == null && GLFW.glfwGetMouseButton(
                mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        if (down && !wasDown) clicks.add(now);
        wasDown = down;
        while (!clicks.isEmpty() && now - clicks.peek() > 1000) clicks.poll();

        int y = 6;
        if (Main.ON[0]) y = pill(c, mc, "FPS " + mc.getCurrentFps(), y);
        if (Main.ON[1] && mc.getNetworkHandler() != null) {
            var e = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            if (e != null) y = pill(c, mc, "Пинг " + e.getLatency() + " мс", y);
        }
        if (Main.ON[2]) y = pill(c, mc, "CPS " + clicks.size(), y);

        if (Main.ON[3]) {
            var o = mc.options;
            key(c, mc, "W", o.forwardKey, 28, y, 20);
            key(c, mc, "A", o.leftKey, 6, y + 22, 20);
            key(c, mc, "S", o.backKey, 28, y + 22, 20);
            key(c, mc, "D", o.rightKey, 50, y + 22, 20);
            key(c, mc, "ЛКМ", o.attackKey, 6, y + 44, 31);
            key(c, mc, "ПКМ", o.useKey, 39, y + 44, 31);
        }

        if (Main.ON[4]) {
            int ax = c.getScaledWindowWidth() - 66, ay = c.getScaledWindowHeight() / 2 - 44;
            for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST,
                    EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
                ItemStack s = mc.player.getEquippedStack(slot);
                if (s.isEmpty()) continue;
                Glass.panel(c, ax, ay, 60, 20);
                c.drawItem(s, ax + 4, ay + 2);
                if (s.isDamageable()) c.drawTextWithShadow(mc.textRenderer,
                        String.valueOf(s.getMaxDamage() - s.getDamage()), ax + 26, ay + 6, 0xFFFFFFFF);
                ay += 24;
            }
        }
    }

    private static int pill(DrawContext c, MinecraftClient mc, String text, int y) {
        Glass.panel(c, 6, y, mc.textRenderer.getWidth(text) + 16, 16);
        c.drawTextWithShadow(mc.textRenderer, text, 14, y + 4, 0xFFFFFFFF);
        return y + 20;
    }

    private static void key(DrawContext c, MinecraftClient mc, String name, KeyBinding k, int x, int y, int w) {
        Glass.round(c, x, y, w, 20, 6, k.isPressed() ? 0xE0A78BFA : 0x805B2BB5);
        c.drawCenteredTextWithShadow(mc.textRenderer, name, x + w / 2, y + 6, 0xFFFFFFFF);
    }
}
