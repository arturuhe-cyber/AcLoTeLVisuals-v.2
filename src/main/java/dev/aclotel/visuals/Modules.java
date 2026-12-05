package dev.aclotel.visuals;

import java.util.List;

public final class Modules {
    public static final Module WATERMARK = new Module("Watermark", "HUD", true);
    public static final Module FPS = new Module("FPS / Ping", "HUD", true);
    public static final Module COORDS = new Module("Coordinates", "HUD", true);
    public static final Module ARRAY_LIST = new Module("ArrayList", "HUD", true);
    public static final Module KEYSTROKES = new Module("Keystrokes", "HUD", false);
    public static final Module SNOW = new Module("Snow", "World", true);
    public static final Module FULLBRIGHT = new Module("Fullbright", "World", false);

    public static final List<Module> ALL = List.of(
            WATERMARK, FPS, COORDS, ARRAY_LIST, KEYSTROKES, SNOW, FULLBRIGHT);

    /** Основной акцентный цвет (ARGB), по умолчанию - мягкий розовый как у аксолотля. */
    public static int accent = 0xFFFF9EC4;

    private Modules() {}
}
