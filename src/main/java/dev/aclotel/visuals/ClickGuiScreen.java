package dev.aclotel.visuals;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** ClickGUI в стиле liquid glass. Фон размывается ванильным blur, поверх - стеклянные панели. */
public final class ClickGuiScreen extends Screen {
    private static final int W = 360, H = 230, SIDEBAR = 96, ROW = 22;
    private final List<String> categories = new ArrayList<>();
    private int selected = 0;
    private float open = 0f;

    public ClickGuiScreen() {
        super(Component.literal("AcLoTeL Visuals"));
        Set<String> set = new LinkedHashSet<>();
        for (Module m : Modules.ALL) set.add(m.category);
        categories.addAll(set);
    }

    private int left() { return (width - W) / 2; }
    private int top() { return (height - H) / 2; }

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        super.render(g, mx, my, delta); // ванильное размытие фона
        open = Math.min(1f, open + delta * 0.18f);
        int x = left(), y = top() + (int) ((1 - open) * 12);

        Glass.panel(g, x, y, W, H, open);
        Glass.panel(g, x + 6, y + 6, SIDEBAR - 6, H - 12, open);

        // логотип + название
        int lw = Hud.drawLogo(g, x + 12, y + 12, 28);
        g.drawString(font, "AcLoTeL", x + 16 + lw, y + 15, Glass.alpha(Modules.accent, open), true);
        g.drawString(font, "Visuals", x + 16 + lw, y + 26, Glass.alpha(0xFFCCD2E0, open), false);

        // категории
        for (int i = 0; i < categories.size(); i++) {
            int cy = y + 54 + i * 20;
            boolean sel = i == selected;
            boolean hov = Glass.inside(mx, my, x + 12, cy, SIDEBAR - 18, 17);
            if (sel) g.fill(x + 12, cy, x + SIDEBAR - 6, cy + 17, Glass.alpha(Modules.accent & 0x55FFFFFF | 0x55000000, open));
            else if (hov) g.fill(x + 12, cy, x + SIDEBAR - 6, cy + 17, Glass.alpha(0x22FFFFFF, open));
            g.drawString(font, categories.get(i), x + 18, cy + 5, Glass.alpha(0xFFFFFFFF, open), false);
        }

        // модули выбранной категории
        int rx = x + SIDEBAR + 8, ry = y + 12, rw = W - SIDEBAR - 20;
        int i = 0;
        for (Module m : Modules.ALL) {
            if (!m.category.equals(categories.get(selected))) continue;
            int cy = ry + i * (ROW + 4);
            boolean hov = Glass.inside(mx, my, rx, cy, rw, ROW);
            Glass.panel(g, rx, cy, rw, ROW, open * (hov ? 1f : 0.8f));
            g.drawString(font, m.name, rx + 8, cy + 7, Glass.alpha(0xFFFFFFFF, open), false);
            // переключатель
            int tx = rx + rw - 34, ty = cy + 5;
            g.fill(tx, ty, tx + 26, ty + 12, Glass.alpha(0x55FFFFFF, open));
            int knob = tx + 1 + (int) (m.anim * 14);
            int col = m.enabled ? Modules.accent : 0xFF8890A0;
            g.fill(knob, ty + 1, knob + 10, ty + 11, Glass.alpha(col, open));
            i++;
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mx = event.x(), my = event.y();
        int x = left(), y = top();
        for (int i = 0; i < categories.size(); i++) {
            if (Glass.inside(mx, my, x + 12, y + 54 + i * 20, SIDEBAR - 18, 17)) { selected = i; return true; }
        }
        int rx = x + SIDEBAR + 8, ry = y + 12, rw = W - SIDEBAR - 20, i = 0;
        for (Module m : Modules.ALL) {
            if (!m.category.equals(categories.get(selected))) continue;
            if (Glass.inside(mx, my, rx, ry + i * (ROW + 4), rw, ROW)) { m.toggle(); return true; }
            i++;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
