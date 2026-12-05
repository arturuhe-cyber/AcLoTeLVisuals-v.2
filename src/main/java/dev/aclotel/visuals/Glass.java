package dev.aclotel.visuals;

import net.minecraft.client.gui.GuiGraphics;

/** Рисование "жидкого стекла": полупрозрачная заливка, светлая кромка и блик сверху. */
public final class Glass {
    private Glass() {}

    public static int alpha(int argb, float a) {
        int al = Math.max(0, Math.min(255, (int) (((argb >>> 24) & 0xFF) * a)));
        return (al << 24) | (argb & 0xFFFFFF);
    }

    public static void panel(GuiGraphics g, int x, int y, int w, int h, float a) {
        // тело
        g.fill(x + 1, y, x + w - 1, y + h, alpha(0x66141826, a));
        g.fill(x, y + 1, x + w, y + h - 1, alpha(0x66141826, a));
        // верхний блик
        g.fillGradient(x + 1, y + 1, x + w - 1, y + h / 2, alpha(0x30FFFFFF, a), alpha(0x00FFFFFF, a));
        // кромка
        int edge = alpha(0x55FFFFFF, a);
        g.fill(x + 1, y, x + w - 1, y + 1, edge);
        g.fill(x + 1, y + h - 1, x + w - 1, y + h, alpha(0x22FFFFFF, a));
        g.fill(x, y + 1, x + 1, y + h - 1, alpha(0x33FFFFFF, a));
        g.fill(x + w - 1, y + 1, x + w, y + h - 1, alpha(0x33FFFFFF, a));
    }

    public static boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }
}
