package lv;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.Util;

public class Menu extends Screen {
    private static final int W = 180, ROW = 24;
    private final long opened = Util.getMeasuringTimeMs();
    private final float[] knob = new float[Main.NAMES.length];

    public Menu() {
        super(Text.literal("Liquid Visuals"));
        for (int i = 0; i < knob.length; i++) knob[i] = Main.ON[i] ? 1 : 0;
    }

    private int left() { return (width - W) / 2; }
    private int top() { return (height - 40 - ROW * Main.NAMES.length) / 2; }

    @Override
    public void render(DrawContext c, int mx, int my, float delta) {
        super.render(c, mx, my, delta); // размытие фона
        float t = Math.min(1f, (Util.getMeasuringTimeMs() - opened) / 220f);
        int slide = (int) ((1 - t) * (1 - t) * 30);
        int x = left(), y = top() + slide;
        Glass.panel(c, x, y, W, 40 + ROW * Main.NAMES.length);
        c.drawCenteredTextWithShadow(textRenderer, title, width / 2, y + 12, 0xFFFFFFFF);
        for (int i = 0; i < Main.NAMES.length; i++) {
            int ry = y + 32 + i * ROW;
            knob[i] += ((Main.ON[i] ? 1 : 0) - knob[i]) * Math.min(1f, delta * 0.6f);
            c.drawTextWithShadow(textRenderer, Main.NAMES[i], x + 16, ry + 4, 0xFFFFFFFF);
            Glass.round(c, x + W - 48, ry, 32, 16, 8, Main.ON[i] ? 0xE08B5CF6 : 0x60FFFFFF);
            Glass.round(c, x + W - 46 + (int) (knob[i] * 16), ry + 2, 12, 12, 6, 0xFFFFFFFF);
        }
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        int x = left(), y = top() + 32;
        int i = (int) Math.floor((my - y) / ROW);
        if (button == 0 && mx >= x && mx < x + W && i >= 0 && i < Main.NAMES.length) {
            Main.ON[i] = !Main.ON[i];
            return true;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean shouldPause() { return false; }
}
