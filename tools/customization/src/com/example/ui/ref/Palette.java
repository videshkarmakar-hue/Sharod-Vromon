package com.example.ui.ref;

import android.content.Context;

import com.example.ui.settings.AppPrefs;

/**
 * Colour + metric tokens for the reference design language: a soft lavender
 * canvas, white cards with generous radii, indigo accent and quiet neutrals.
 * Values are resolved from the user's saved preferences when the shell starts.
 */
public final class Palette {

    public final boolean dark;
    public final int bgTop;
    public final int bgBottom;
    public final int card;
    public final int cardSoft;
    public final int primary;
    public final int primarySoft;
    public final int text;
    public final int muted;
    public final int faint;
    public final int divider;
    public final int navInactive;
    public final int ripple;

    public final int blue;
    public final int violet;
    public final int teal;
    public final int amber;
    public final int rose;

    private Palette(boolean dark) {
        this.dark = dark;
        if (dark) {
            // A calm night variant of the same system, not a separate style.
            bgTop = 0xFF191C2E;
            bgBottom = 0xFF111321;
            card = 0xFF21253A;
            cardSoft = 0xFF282D45;
            primary = 0xFF8F93FF;
            primarySoft = 0xFF2C3157;
            text = 0xFFEDEFFA;
            muted = 0xFF9CA3C0;
            faint = 0xFF737A99;
            divider = 0xFF2E3350;
            navInactive = 0xFF7C84A6;
            ripple = 0x33FFFFFF;
            blue = 0xFF8FB8FF;
            violet = 0xFFB5A6FF;
            teal = 0xFF7FD8C6;
            amber = 0xFFF3C27E;
            rose = 0xFFF6A6B4;
        } else {
            bgTop = 0xFFF8F8FF;
            bgBottom = 0xFFF0F0FA;
            card = 0xFFFFFFFF;
            cardSoft = 0xFFF7F7FE;
            primary = 0xFF5B5FEF;
            primarySoft = 0xFFECECFE;
            text = 0xFF20243D;
            muted = 0xFF8A90A6;
            faint = 0xFFAEB3C6;
            divider = 0xFFEEF0F7;
            navInactive = 0xFFA9AEC2;
            ripple = 0x155B5FEF;
            blue = 0xFF5B8DEF;
            violet = 0xFF8B7CF6;
            teal = 0xFF45B7A3;
            amber = 0xFFE8A24B;
            rose = 0xFFEE8A9C;
        }
    }

    public static Palette of(Context context) {
        return new Palette(AppPrefs.darkMode());
    }

    /** A slightly tinted surface for icon tiles. */
    public int tint(int accent, float strength) {
        float s = dark ? Math.min(0.42f, strength * 1.8f) : strength;
        int base = cardSoft;
        int br = mix(base, accent, s);
        return br;
    }

    private static int mix(int from, int to, float amount) {
        int fr = (from >> 16) & 0xFF;
        int fg = (from >> 8) & 0xFF;
        int fb = from & 0xFF;
        int tr = (to >> 16) & 0xFF;
        int tg = (to >> 8) & 0xFF;
        int tb = to & 0xFF;
        int r = Math.round(fr + (tr - fr) * amount);
        int g = Math.round(fg + (tg - fg) * amount);
        int b = Math.round(fb + (tb - fb) * amount);
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }
}
