package com.example.ui.m3;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;

/** Settings: appearance, feedback, data and about, all in M3 expressive language. */
final class SettingsScreen {

    private static final String PREFS = "pandal_prefs";

    private final Activity activity;
    private final Tokens t;
    private final Shell.Host host;

    SettingsScreen(Activity activity, Tokens t, Shell.Host host) {
        this.activity = activity;
        this.t = t;
        this.host = host;
    }

    View build() {
        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setClipToPadding(false);
        LinearLayout page = M3.column(activity);
        page.setPadding(M3.dp(activity, Tokens.SPACE_XL), 6,
                M3.dp(activity, Tokens.SPACE_XL), M3.dp(activity, Tokens.SPACE_XL));
        scroll.addView(page, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        page.addView(M3.button(activity, t, "Back to pandals", "rf_back", M3.TEXT,
                        new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                host.go(Shell.EXPLORE);
                            }
                        }), M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, Tokens.SPACE_SM));

        page.addView(M3.type(activity, "SETTINGS", Tokens.LABEL_SMALL,
                t.primary, android.graphics.Typeface.BOLD, 0.14f));
        page.addView(M3.display(activity, "Make it yours.", t),
                M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 8, 0, 0));

        page.addView(creditCard(), M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));
        label(page, "Appearance");
        page.addView(appearance(), M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));
        label(page, "Interaction");
        page.addView(feedback(), M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));
        label(page, "Data & updates");
        page.addView(data(), M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));
        label(page, "About");
        page.addView(about(), M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));

        TextView footer = M3.type(activity,
                "Sharod Vromon · " + version(), Tokens.BODY_SMALL,
                t.onSurfaceVariant, android.graphics.Typeface.NORMAL, 0f);
        footer.setGravity(android.view.Gravity.CENTER);
        page.addView(footer, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));
        return scroll;
    }

    private View creditCard() {
        LinearLayout card = M3.row(activity);
        card.setBackground(M3.round(t.primaryContainer, activity, Tokens.SHAPE_LG));
        card.setPadding(M3.dp(activity, Tokens.SPACE_LG), M3.dp(activity, Tokens.SPACE_LG),
                M3.dp(activity, Tokens.SPACE_LG), M3.dp(activity, Tokens.SPACE_LG));

        android.widget.ImageView photo = new android.widget.ImageView(activity);
        int id = M3.iconId(activity, "developer_profile");
        if (id != 0) photo.setImageResource(id);
        photo.setScaleType(android.widget.ImageView.ScaleType.CENTER_CROP);
        photo.setBackground(M3.round(t.surface, activity, Tokens.SHAPE_MD));
        photo.setClipToOutline(true);
        card.addView(photo, new LinearLayout.LayoutParams(
                M3.dp(activity, 54), M3.dp(activity, 54)));

        LinearLayout texts = M3.column(activity);
        texts.addView(M3.type(activity, "DEVELOPER CREDITS", Tokens.LABEL_SMALL,
                t.onPrimaryContainer, android.graphics.Typeface.BOLD, 0.14f));
        texts.addView(M3.type(activity, "Videsh Karmakar", Tokens.TITLE_MEDIUM,
                t.onPrimaryContainer, android.graphics.Typeface.BOLD, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 4, 0, 0));
        texts.addView(M3.type(activity, "Developer · UI/UX Designer", Tokens.BODY_SMALL,
                t.blend(t.primaryContainer, t.onPrimaryContainer, 0.16f),
                android.graphics.Typeface.NORMAL, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 2, 0, 0));
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        tp.leftMargin = M3.dp(activity, Tokens.SPACE_LG);
        card.addView(texts, tp);

        card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CreditsSheet.show(activity);
            }
        });
        M3.press(card);
        return card;
    }

    private View appearance() {
        LinearLayout group = group();
        group.addView(M3.switchRow(activity, t, "rf_moon", t.primary, "Dark theme",
                "Use the dark colour scheme", t.dark, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        prefs().edit().putBoolean("dark_mode", !t.dark).apply();
                        activity.recreate();
                    }
                }));
        group.addView(M3.divider(activity, t, 62));

        int corner = prefs().getInt("corner_radius", 100);
        LinearLayout shapes = M3.column(activity);
        shapes.setPadding(M3.dp(activity, 16), M3.dp(activity, 12),
                M3.dp(activity, 16), M3.dp(activity, 12));
        shapes.addView(M3.type(activity, "Corner style", Tokens.TITLE_SMALL,
                t.onSurface, android.graphics.Typeface.BOLD, 0f));
        LinearLayout chips = M3.row(activity);
        String[] names = {"Compact", "Default", "Expressive"};
        final int[] values = {70, 100, 140};
        for (int i = 0; i < names.length; i++) {
            final int value = values[i];
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            if (i > 0) cp.leftMargin = M3.dp(activity, Tokens.SPACE_SM);
            chips.addView(M3.chip(activity, t, names[i], corner == value,
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            prefs().edit().putInt("corner_radius", value).apply();
                            activity.recreate();
                        }
                    }), cp);
        }
        shapes.addView(chips, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_MD, 0, 0));
        group.addView(shapes);
        group.addView(M3.divider(activity, t, 62));

        final int font = prefs().getInt("font_scale", 100);
        group.addView(M3.sliderRow(activity, t, "Text size", font, 80, 140,
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar s, int progress, boolean fromUser) {}

                    @Override
                    public void onStartTrackingTouch(SeekBar s) {}

                    @Override
                    public void onStopTrackingTouch(SeekBar s) {
                        prefs().edit().putInt("font_scale", s.getProgress() + 80).apply();
                        activity.recreate();
                    }
                }));
        group.addView(M3.divider(activity, t, 62));
        group.addView(M3.switchRow(activity, t, "rf_info", t.tertiary, "Reduce motion",
                "Use immediate transitions",
                com.example.ui.settings.AppPrefs.reduceMotion(),
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        prefs().edit().putBoolean("reduce_motion",
                                !com.example.ui.settings.AppPrefs.reduceMotion()).apply();
                        activity.recreate();
                    }
                }));
        return group;
    }

    private View feedback() {
        LinearLayout group = group();
        group.addView(M3.switchRow(activity, t, "rf_check", t.secondary, "Haptic feedback",
                "A small vibration on taps",
                com.example.ui.settings.AppPrefs.haptics(), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        prefs().edit().putBoolean("haptics",
                                !com.example.ui.settings.AppPrefs.haptics()).apply();
                    }
                }));
        group.addView(M3.divider(activity, t, 62));
        group.addView(M3.switchRow(activity, t, "rf_grid", t.primary, "Show images",
                "Artwork on featured cards",
                com.example.ui.settings.AppPrefs.showImages(), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        prefs().edit().putBoolean("show_images",
                                !com.example.ui.settings.AppPrefs.showImages()).apply();
                        activity.recreate();
                    }
                }));
        group.addView(M3.divider(activity, t, 62));
        group.addView(M3.switchRow(activity, t, "rf_star", t.tertiary, "Show badges",
                "Must-visit and visited markers",
                com.example.ui.settings.AppPrefs.showBadges(), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        prefs().edit().putBoolean("show_badges",
                                !com.example.ui.settings.AppPrefs.showBadges()).apply();
                        activity.recreate();
                    }
                }));
        return group;
    }

    private View data() {
        LinearLayout group = group();
        group.addView(actionRow("rf_download", t.primary, "Check for updates",
                "Manual check", new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try {
                            Class<?> gate = Class.forName("com.example.update.UpdateGate");
                            gate.getMethod("checkNow", Activity.class).invoke(null, activity);
                        } catch (Throwable ignored) {
                            message("Check for updates", "Update check is unavailable right now.");
                        }
                    }
                }));
        group.addView(M3.divider(activity, t, 62));
        group.addView(actionRow("rf_storage", t.secondary, "Clear cache",
                "Remove temporary update files", new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        clearCache();
                        message("Cache cleared", "Temporary update files were removed.");
                    }
                }));
        return group;
    }

    private View about() {
        LinearLayout group = group();
        group.addView(actionRow("rf_info", t.secondary, "About the app", null,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        message("About Sharod Vromon",
                                "An independent field guide to the Durga Puja pandals of Kolkata, "
                                        + "with curated trails, metro and local-train notes, and "
                                        + "must-visit picks for the season.");
                    }
                }));
        group.addView(M3.divider(activity, t, 62));
        group.addView(actionRow("rf_pencil", t.tertiary, "Developer credits", "Biography",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        CreditsSheet.show(activity);
                    }
                }));
        group.addView(M3.divider(activity, t, 62));
        group.addView(actionRow("rf_external", t.primary, "Open full guide",
                "Maps and all trails", new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try {
                            Intent intent = new Intent();
                            intent.setClassName(activity, "com.example.MainActivity");
                            intent.putExtra("full_guide", true);
                            activity.startActivity(intent);
                        } catch (Throwable ignored) {
                            message("Full guide", "The map view could not be opened.");
                        }
                    }
                }));
        return group;
    }

    private void label(LinearLayout page, String title) {
        page.addView(M3.type(activity, title.toUpperCase(), Tokens.LABEL_SMALL,
                t.primary, android.graphics.Typeface.BOLD, 0.14f));
    }

    private LinearLayout group() {
        LinearLayout card = M3.column(activity);
        card.setBackground(M3.round(t.surfaceContainerLow, activity, Tokens.SHAPE_MD));
        card.setPadding(M3.dp(activity, 6), M3.dp(activity, 4),
                M3.dp(activity, 6), M3.dp(activity, 4));
        return card;
    }

    private View actionRow(String icon, int accent, String label, String value,
                           View.OnClickListener onClick) {
        LinearLayout row = M3.row(activity);
        row.setPadding(M3.dp(activity, 16), M3.dp(activity, 12),
                M3.dp(activity, 16), M3.dp(activity, 12));
        LinearLayout tile = M3.iconTile(activity, t, icon, accent, 18f, 12f);
        row.addView(tile, new LinearLayout.LayoutParams(
                M3.dp(activity, 40), M3.dp(activity, 40)));
        TextView name = M3.type(activity, label, Tokens.TITLE_SMALL,
                t.onSurface, android.graphics.Typeface.BOLD, 0f);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        np.leftMargin = M3.dp(activity, 14);
        row.addView(name, np);
        if (value != null && value.length() > 0) {
            row.addView(M3.type(activity, value, Tokens.BODY_SMALL,
                    t.onSurfaceVariant, android.graphics.Typeface.NORMAL, 0f));
        }
        row.addView(M3.icon(activity, "rf_arrow_right", 16f, t.outline),
                new LinearLayout.LayoutParams(M3.dp(activity, 16), M3.dp(activity, 16)));
        if (onClick != null) {
            row.setOnClickListener(onClick);
            M3.press(row);
        }
        return row;
    }

    private SharedPreferences prefs() {
        return activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    private String version() {
        try {
            PackageInfo info = activity.getPackageManager()
                    .getPackageInfo(activity.getPackageName(), 0);
            return info.versionName == null ? "" : info.versionName;
        } catch (Throwable ignored) {
            return "";
        }
    }

    private void clearCache() {
        try {
            java.io.File cache = activity.getCacheDir();
            delete(new java.io.File(cache, "updates"));
            java.io.File[] files = cache.listFiles();
            if (files != null) {
                for (java.io.File file : files) {
                    String name = file.getName();
                    if (name.endsWith(".apk") || name.startsWith("update")) delete(file);
                }
            }
        } catch (Throwable ignored) {}
    }

    private void delete(java.io.File file) {
        if (file == null || !file.exists()) return;
        if (file.isDirectory()) {
            java.io.File[] children = file.listFiles();
            if (children != null) for (java.io.File child : children) delete(child);
        }
        file.delete();
    }

    private void message(String title, String body) {
        try {
            new AlertDialog.Builder(activity).setTitle(title).setMessage(body)
                    .setPositiveButton("OK", null).show();
        } catch (Throwable ignored) {}
    }
}
