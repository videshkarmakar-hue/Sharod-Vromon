package com.example.ui.m3;

import android.content.Context;

import com.example.ui.settings.AppPrefs;

/**
 * Material 3 semantic roles mapped into the native View layer.
 *
 * The values are an intentional brand-preserving fallback: the app keeps its
 * indigo identity while every surface, container and foreground uses a named
 * role rather than a one-off colour. Dark mode is a complete scheme, not an
 * inversion of the light one.
 */
public final class Tokens {

    public final boolean dark;
    public final int primary, onPrimary, primaryContainer, onPrimaryContainer;
    public final int secondary, onSecondary, secondaryContainer, onSecondaryContainer;
    public final int tertiary, onTertiary, tertiaryContainer, onTertiaryContainer;
    public final int error, onError, errorContainer, onErrorContainer;
    public final int background, onBackground;
    public final int surface, surfaceDim, surfaceBright;
    public final int surfaceContainerLowest, surfaceContainerLow, surfaceContainer,
            surfaceContainerHigh, surfaceContainerHighest;
    public final int onSurface, onSurfaceVariant;
    public final int outline, outlineVariant;
    public final int inverseSurface, inverseOnSurface, inversePrimary;
    public final int scrim, shadow;
    public final int success, onSuccess, successContainer;
    public final int visited, onVisited, visitedContainer;

    /** Semantic aliases used by the shared view kit. */
    public final int card, cardSoft, primarySoft, text, muted, faint, divider,
            navInactive, ripple;

    private Tokens(boolean dark) {
        this.dark = dark;
        if (dark) {
            primary = 0xFFB4B8FF;
            onPrimary = 0xFF23265F;
            primaryContainer = 0xFF34375F;
            onPrimaryContainer = 0xFFE0E2FF;
            secondary = 0xFF9AC7BC;
            onSecondary = 0xFF17352F;
            secondaryContainer = 0xFF2E4C45;
            onSecondaryContainer = 0xFFD6EDE4;
            tertiary = 0xFFD0B0DF;
            onTertiary = 0xFF3D2448;
            tertiaryContainer = 0xFF513A5B;
            onTertiaryContainer = 0xFFF0DCF8;
            error = 0xFFFFB4AB;
            onError = 0xFF690005;
            errorContainer = 0xFF93000A;
            onErrorContainer = 0xFFFFDAD6;
            background = 0xFF11131B;
            onBackground = 0xFFE4E6EF;
            surface = 0xFF14161F;
            surfaceDim = 0xFF11131B;
            surfaceBright = 0xFF1D202B;
            surfaceContainerLowest = 0xFF0E1017;
            surfaceContainerLow = 0xFF191C26;
            surfaceContainer = 0xFF1E212C;
            surfaceContainerHigh = 0xFF292C38;
            surfaceContainerHighest = 0xFF343743;
            onSurface = 0xFFE4E6EF;
            onSurfaceVariant = 0xFFB4BACB;
            outline = 0xFF7D8398;
            outlineVariant = 0xFF3A3F50;
            inverseSurface = 0xFFE4E6EF;
            inverseOnSurface = 0xFF292C38;
            inversePrimary = 0xFF4E53C8;
            scrim = 0x99000000;
            shadow = 0x80000000;
            success = 0xFF9AC7BC;
            onSuccess = 0xFF17352F;
            successContainer = 0xFF2E4C45;
            visited = 0xFFA8C9B4;
            onVisited = 0xFF1A3628;
            visitedContainer = 0xFF294235;
        } else {
            primary = 0xFF4B54C7;
            onPrimary = 0xFFFFFFFF;
            primaryContainer = 0xFFE7E9FF;
            onPrimaryContainer = 0xFF1B1E54;
            secondary = 0xFF3C6E63;
            onSecondary = 0xFFFFFFFF;
            secondaryContainer = 0xFFDCEDE6;
            onSecondaryContainer = 0xFF17352F;
            tertiary = 0xFF8A5A9C;
            onTertiary = 0xFFFFFFFF;
            tertiaryContainer = 0xFFF3E5F6;
            onTertiaryContainer = 0xFF3D2448;
            error = 0xFFB3261E;
            onError = 0xFFFFFFFF;
            errorContainer = 0xFFFCE8E6;
            onErrorContainer = 0xFF690005;
            background = 0xFFF9FAFF;
            onBackground = 0xFF1B1F2E;
            surface = 0xFFFFFFFF;
            surfaceDim = 0xFFDDE0EA;
            surfaceBright = 0xFFFFFFFF;
            surfaceContainerLowest = 0xFFFFFFFF;
            surfaceContainerLow = 0xFFF5F7FC;
            surfaceContainer = 0xFFF0F2F9;
            surfaceContainerHigh = 0xFFEAEDF5;
            surfaceContainerHighest = 0xFFE3E6F0;
            onSurface = 0xFF1B1F2E;
            onSurfaceVariant = 0xFF535B70;
            outline = 0xFFC4C8D8;
            outlineVariant = 0xFFE4E7F0;
            inverseSurface = 0xFF2B3040;
            inverseOnSurface = 0xFFF2F4FA;
            inversePrimary = 0xFFB4B8FF;
            scrim = 0x66000000;
            shadow = 0x1F1B1F2E;
            success = 0xFF3C6E63;
            onSuccess = 0xFFFFFFFF;
            successContainer = 0xFFDCEDE6;
            visited = 0xFF3F6E52;
            onVisited = 0xFFFFFFFF;
            visitedContainer = 0xFFDCEDE1;
        }

        card = surface;
        cardSoft = surfaceContainerLow;
        primarySoft = primaryContainer;
        text = onSurface;
        muted = onSurfaceVariant;
        faint = outline;
        divider = outlineVariant;
        navInactive = onSurfaceVariant;
        ripple = dark ? 0x33FFFFFF : 0x221B1F2E;
    }

    public static Tokens of(Context context) {
        return new Tokens(AppPrefs.darkMode());
    }

    /* --------- Shape scale (used by component roles, not random radii) --------- */
    public static final float SHAPE_XS = 12f;
    public static final float SHAPE_SM = 16f;
    public static final float SHAPE_MD = 24f;
    public static final float SHAPE_LG = 32f;
    public static final float SHAPE_XL = 40f;
    public static final float SHAPE_PILL = 999f;

    /* --------- Type scale in sp --------- */
    public static final float DISPLAY = 38f;
    public static final float HEADLINE = 30f;
    public static final float TITLE_LARGE = 24f;
    public static final float TITLE_MEDIUM = 18f;
    public static final float TITLE_SMALL = 15f;
    public static final float BODY_LARGE = 16f;
    public static final float BODY_MEDIUM = 14f;
    public static final float BODY_SMALL = 12.5f;
    public static final float LABEL_LARGE = 14f;
    public static final float LABEL_MEDIUM = 12f;
    public static final float LABEL_SMALL = 11f;

    /* --------- Spacing rhythm in dp --------- */
    public static final float SPACE_XS = 4f;
    public static final float SPACE_SM = 8f;
    public static final float SPACE_MD = 12f;
    public static final float SPACE_LG = 16f;
    public static final float SPACE_XL = 24f;
    public static final float SPACE_XXL = 32f;

    /** Blend a role colour into a surface for state layers and tonal containers. */
    public int blend(int surfaceColor, int roleColor, float amount) {
        float a = dark ? Math.min(0.45f, amount * 1.6f) : amount;
        int sr = (surfaceColor >> 16) & 0xFF;
        int sg = (surfaceColor >> 8) & 0xFF;
        int sb = surfaceColor & 0xFF;
        int rr = (roleColor >> 16) & 0xFF;
        int rg = (roleColor >> 8) & 0xFF;
        int rb = roleColor & 0xFF;
        int r = Math.round(sr + (rr - sr) * a);
        int g = Math.round(sg + (rg - sg) * a);
        int b = Math.round(sb + (rb - sb) * a);
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    /** Tonal surface for an icon tile or state layer. */
    public int tint(int role, float strength) {
        return blend(surfaceContainer, role, strength);
    }
}
