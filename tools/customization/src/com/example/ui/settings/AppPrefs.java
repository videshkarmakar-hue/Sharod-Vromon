package com.example.ui.settings;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Central store for user customization. Initialised from MainActivity.onCreate.
 * Values are written by CustomizationDialog and read back by global theme,
 * shape and motion hooks so a change takes effect across the whole app.
 */
public final class AppPrefs {

    private static final String PREF = "pandal_prefs";
    private static Context appContext;

    private AppPrefs() {}

    public static void init(Context context) {
        if (appContext == null && context != null) {
            appContext = context.getApplicationContext();
        }
    }

    private static SharedPreferences prefs() {
        return appContext == null ? null : appContext.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    private static boolean bool(String key, boolean def) {
        SharedPreferences p = prefs();
        return p == null ? def : p.getBoolean(key, def);
    }

    private static int number(String key, int def) {
        SharedPreferences p = prefs();
        return p == null ? def : p.getInt(key, def);
    }

    public static boolean darkMode() { return bool("dark_mode", false); }
    public static boolean amoled() { return bool("amoled_black", false); }
    public static boolean dynamicAccent() { return bool("dynamic_accent", true); }
    public static boolean extraBold() { return bool("extra_bold", true); }
    public static boolean compactText() { return bool("compact_text", false); }
    public static boolean compactMode() { return bool("compact_mode", false); }
    public static boolean compactCards() { return bool("compact_cards", false); }
    public static boolean crazyAnim() { return bool("crazy_anim", true); }
    public static boolean reduceMotion() { return bool("reduce_motion", false); }
    public static boolean haptics() { return bool("haptics", true); }
    public static boolean showImages() { return bool("show_images", true); }
    public static boolean showDistances() { return bool("show_distances", true); }
    public static boolean showBadges() { return bool("show_badges", true); }

    public static float fontScale() {
        return clamp(number("font_scale", 100) / 100f, 0.8f, 1.4f);
    }

    public static float accentIntensity() {
        return clamp(number("accent_intensity", 70) / 100f, 0f, 1f);
    }

    public static float cornerScale() {
        return clamp(number("corner_radius", 100) / 100f, 0f, 1.5f);
    }

    public static float spacingScale() {
        return clamp(number("card_spacing", 100) / 100f, 0.5f, 1.5f);
    }

    public static float animScale() {
        if (reduceMotion()) return 0f;
        return clamp(number("anim_speed", 100) / 100f, 0.25f, 2f);
    }

    public static int scaledDuration(int base) {
        float s = animScale();
        if (s <= 0f) return 0;
        return Math.max(0, Math.round(base / s));
    }

    private static float clamp(float v, float min, float max) {
        return v < min ? min : (v > max ? max : v);
    }
}
