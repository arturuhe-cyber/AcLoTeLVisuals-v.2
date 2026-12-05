package dev.aclotel.visuals;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class Hud {
    public static final Identifier LOGO =
            Identifier.fromNamespaceAndPath(VisualsClient.MOD_ID, "textures/gui/logo.png");

    /** РАЗМЕР ФАЙЛА logo.png В ПИКСЕЛЯХ. Если замените картинку - поставьте здесь её ширину и высоту. */
    public static final int LOGO_W = 128, LOGO_H = 128;

    private Hud() {}

    /** Рисует логотип заданной высоты, сохраняя пропорции. Возвращает ширину. */
    public static int drawLogo(GuiGraphics g, int x, int y, int height) {
        int w = Math.max(1, Math.round(height * (LOGO_W / (float) LOGO_H)));
        g.blit(RenderPipelines.GUI_TEXTURED, LOGO, x, y, 0, 0, w, height, LOGO_W, LOGO_H, LOGO_W, LOGO_H);
        return w;
    }

    public static void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.options.hideGui) return;
        Font font = mc.font;
        Snow.render(g);

        if (Modules.WATERMARK.anim > 0.02f) {
            float a = Modules.WATERMARK.anim;
            String name = "AcLoTeL Visuals";
            int logoW = Math.round(22 * (LOGO_W / (float) LOGO_H));
            int w = logoW + 12 + font.width(name) + 10;
            Glass.panel(g, 6, 6, w, 26, a);
            drawLogo(g, 9, 8, 22);
            int tx = 9 + logoW + 4;
            g.drawString(font, name, tx, 11, Glass.alpha(Modules.accent, a), true);
            String sub = mc.getFps() + " fps";
            g.drawString(font, sub, tx, 21, Glass.alpha(0xFFCCD2E0, a), false);
        }

        if (Modules.COORDS.anim > 0.02f) {
            float a = Modules.COORDS.anim;
            String s = String.format("XYZ  %.1f  %.1f  %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
            int w = font.width(s) + 12;
            int y = mc.getWindow().getGuiScaledHeight() - 22;
            Glass.panel(g, 6, y, w, 16, a);
            g.drawString(font, s, 12, y + 4, Glass.alpha(0xFFFFFFFF, a), false);
        }

        if (Modules.ARRAY_LIST.anim > 0.02f) renderArrayList(g, mc, font);
    }

    private static void renderArrayList(GuiGraphics g, Minecraft mc, Font font) {
        List<Module> on = new ArrayList<>();
        for (Module m : Modules.ALL) if (m.anim > 0.02f && m != Modules.ARRAY_LIST) on.add(m);
        on.sort(Comparator.comparingInt((Module m) -> -font.width(m.name)));
        int sw = mc.getWindow().getGuiScaledWidth();
        int y = 6;
        for (Module m : on) {
            float a = m.anim * Modules.ARRAY_LIST.anim;
            int w = font.width(m.name) + 10;
            int x = sw - 6 - w + (int) ((1 - a) * 20);
            Glass.panel(g, x, y, w, 13, a);
            g.fill(x + w - 2, y + 2, x + w, y + 11, Glass.alpha(Modules.accent, a));
            g.drawString(font, m.name, x + 4, y + 3, Glass.alpha(0xFFFFFFFF, a), false);
            y += 15;
        }
    }
}
