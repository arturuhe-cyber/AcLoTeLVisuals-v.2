package dev.aclotel.visuals;

public final class Module {
    public final String name;
    public final String category;
    public boolean enabled;
    /** 0..1 плавная анимация включения (для переключателей и HUD). */
    public float anim;

    public Module(String name, String category, boolean enabled) {
        this.name = name;
        this.category = category;
        this.enabled = enabled;
        this.anim = enabled ? 1f : 0f;
    }

    public void toggle() { enabled = !enabled; }

    public void tick(float dt) {
        float target = enabled ? 1f : 0f;
        anim += (target - anim) * Math.min(1f, dt * 0.35f);
    }
}
