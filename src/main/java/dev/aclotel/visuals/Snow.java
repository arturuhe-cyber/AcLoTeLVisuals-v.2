package dev.aclotel.visuals;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Лёгкий снегопад поверх экрана (2D), плавно появляется/исчезает вместе с модулем. */
public final class Snow {
    private static final class Flake { float x, y, speed, size, drift; }
    private static final List<Flake> FLAKES = new ArrayList<>();
    private static final Random RNG = new Random();

    private Snow() {}

    public static void tick(Minecraft mc) {
        if (mc.getWindow() == null) return;
        int w = mc.getWindow().getGuiScaledWidth();
        int h = mc.getWindow().getGuiScaledHeight();
        int target = (int) (90 * Modules.SNOW.anim);
        while (FLAKES.size() < target) {
            Flake f = new Flake();
            f.x = RNG.nextFloat() * w; f.y = -RNG.nextFloat() * h;
            f.speed = 0.4f + RNG.nextFloat() * 0.9f; f.size = 1 + RNG.nextInt(2);
            f.drift = (RNG.nextFloat() - 0.5f) * 0.4f;
            FLAKES.add(f);
        }
        while (FLAKES.size() > target) FLAKES.remove(FLAKES.size() - 1);
        for (Flake f : FLAKES) {
            f.y += f.speed; f.x += f.drift;
            if (f.y > h) { f.y = -4; f.x = RNG.nextFloat() * w; }
        }
    }

    public static void render(GuiGraphics g) {
        if (Modules.SNOW.anim < 0.02f) return;
        for (Flake f : FLAKES) {
            int a = (int) (200 * Modules.SNOW.anim);
            g.fill((int) f.x, (int) f.y, (int) (f.x + f.size), (int) (f.y + f.size), (a << 24) | 0xFFFFFF);
        }
    }
}
