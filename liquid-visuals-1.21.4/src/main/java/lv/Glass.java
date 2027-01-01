package lv;

import net.minecraft.client.gui.DrawContext;

public final class Glass {
    public static void round(DrawContext c, int x, int y, int w, int h, int r, int color) {
        for (int i = 0; i < h; i++) {
            int d = Math.min(i, h - 1 - i), in = 0;
            if (d < r) in = r - (int) Math.sqrt(r * r - (r - d - 0.5) * (r - d - 0.5));
            c.fill(x + in, y + i, x + w - in, y + i + 1, color);
        }
    }

    public static void panel(DrawContext c, int x, int y, int w, int h) {
        int r = Math.min(10, h / 2);
        round(c, x - 1, y - 1, w + 2, h + 2, r + 1, 0x50C4B5FD); // кромка
        round(c, x, y, w, h, r, 0x805B2BB5);                     // стекло
        c.fillGradient(x + r, y + 1, x + w - r, y + h / 2, 0x35FFFFFF, 0x00FFFFFF); // блик
        c.fill(x + r, y, x + w - r, y + 1, 0x90FFFFFF);
    }
}
