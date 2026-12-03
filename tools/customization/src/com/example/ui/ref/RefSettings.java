package com.example.ui.ref;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.RippleDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.example.ui.settings.AppPrefs;
import com.example.ui.settings.CustomizationDialog;

/** Settings tab in the reference language. */
final class RefSettings {

    private static final String PREF = "pandal_prefs";

    private final Activity activity;
    private final Palette p;
    private final RefShell.Host host;

    RefSettings(Activity activity, Palette p, RefShell.Host host) {
        this.activity = activity;
        this.p = p;
        this.host = host;
    }

    View build() {
        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setClipToPadding(false);
        LinearLayout page = Ref.column(activity);
        page.setPadding(Ref.dp(activity, 20), Ref.dp(activity, 10),
                Ref.dp(activity, 20), Ref.dp(activity, 10));
        scroll.addView(page, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView title = Ref.text(activity, "Settings", 26f, p.text, true);
        title.setLetterSpacing(-0.02f);
        page.addView(title);
        page.addView(Ref.text(activity, "Make the guide yours", 12f, p.muted, false),
                Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 4, 0, 0));

        page.addView(profileCard(), Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 18, 0, 0));

        page.addView(Ref.label(activity, "Preferences", 9f, p.muted),
                Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 1, 24, 0, 8));

        LinearLayout prefs = Ref.column(activity);
        Ref.card(prefs, p, 18);
        prefs.setPadding(Ref.dp(activity, 6), Ref.dp(activity, 4),
                Ref.dp(activity, 6), Ref.dp(activity, 4));
        prefs.addView(row("rf_settings", p.primary, "Customize App", "18",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        CustomizationDialog.show(activity);
                    }
                }));
        prefs.addView(divider());
        prefs.addView(row("rf_moon", p.violet, "Theme", AppPrefs.darkMode() ? "Dark" : "Light",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        SharedPreferences prefs = activity.getSharedPreferences(PREF, Context.MODE_PRIVATE);
                        prefs.edit().putBoolean("dark_mode", !AppPrefs.darkMode()).apply();
                        activity.recreate();
                    }
                }));
        prefs.addView(divider());
        prefs.addView(row("rf_download", p.blue, "Check for Updates", "",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        checkUpdates();
                    }
                }));
        prefs.addView(divider());
        prefs.addView(row("rf_storage", p.teal, "Storage & Cache", "",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        clearCache();
                        show("Storage & Cache", "Temporary update files and cached data have been cleared.");
                    }
                }));
        page.addView(prefs, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));

        page.addView(Ref.label(activity, "About", 9f, p.muted),
                Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 1, 24, 0, 8));

        LinearLayout about = Ref.column(activity);
        Ref.card(about, p, 18);
        about.setPadding(Ref.dp(activity, 6), Ref.dp(activity, 4),
                Ref.dp(activity, 6), Ref.dp(activity, 4));
        about.addView(row("rf_info", p.teal, "About App", "",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        show("About App", "Sharod Vromon is a field guide to the Durga Puja pandals "
                                + "of Kolkata, with curated trails, metro and local-train notes, "
                                + "and must-visit picks for the season.");
                    }
                }));
        about.addView(divider());
        about.addView(row("rf_compass", p.blue, "Open Full Guide", "",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try {
                            Intent intent = new Intent();
                            intent.setClassName(activity, "com.example.MainActivity");
                            activity.startActivity(intent);
                        } catch (Throwable ignored) {
                            show("Full Guide", "The map and trail view could not be opened.");
                        }
                    }
                }));
        about.addView(divider());
        about.addView(versionRow());
        page.addView(about, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));

        TextView footer = Ref.text(activity, "Sharod Vromon · Kolkata", 10f, p.faint, false);
        footer.setGravity(Gravity.CENTER);
        page.addView(footer, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 24, 0, 8));

        Ref.stagger(page, 20, 35);
        return scroll;
    }

    private View profileCard() {
        LinearLayout card = Ref.row(activity);
        Ref.card(card, p, 20);
        card.setPadding(Ref.dp(activity, 12), Ref.dp(activity, 12),
                Ref.dp(activity, 12), Ref.dp(activity, 12));

        FrameLayout avatar = new FrameLayout(activity);
        avatar.setBackground(Ref.round(p.primarySoft, activity, 16));
        ImageView photo = new ImageView(activity);
        int photoId = Ref.iconId(activity, "developer_profile");
        if (photoId != 0) photo.setImageResource(photoId);
        photo.setScaleType(ImageView.ScaleType.CENTER_CROP);
        FrameLayout.LayoutParams photoParams = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT);
        avatar.addView(photo, photoParams);
        Ref.outline(avatar, 16);
        card.addView(avatar, new LinearLayout.LayoutParams(
                Ref.dp(activity, 52), Ref.dp(activity, 52)));

        LinearLayout names = Ref.column(activity);
        names.addView(Ref.label(activity, "Developer Credits", 8f, p.primary));
        names.addView(Ref.text(activity, "Videsh Karmakar", 15f, p.text, true),
                Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 4, 0, 0));
        names.addView(Ref.text(activity, "Developer · UI/UX Designer", 10.5f, p.muted, false),
                Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 2, 0, 0));
        LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        nameParams.leftMargin = Ref.dp(activity, 13);
        card.addView(names, nameParams);

        card.addView(Ref.icon(activity, "rf_arrow_right", 15f, p.faint),
                new LinearLayout.LayoutParams(Ref.dp(activity, 15), Ref.dp(activity, 15)));

        card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                RefCredits.show(activity);
            }
        });
        Ref.press(card);
        return card;
    }

    private View row(String icon, int accent, String title, String trailing,
                     View.OnClickListener onClick) {
        LinearLayout row = Ref.row(activity);
        row.setPadding(Ref.dp(activity, 12), Ref.dp(activity, 11),
                Ref.dp(activity, 12), Ref.dp(activity, 11));

        LinearLayout tile = Ref.iconTile(activity, p, icon, accent, 17f, 11f);
        row.addView(tile, new LinearLayout.LayoutParams(
                Ref.dp(activity, 36), Ref.dp(activity, 36)));

        TextView name = Ref.medium(activity, title, 13.5f, p.text);
        LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        nameParams.leftMargin = Ref.dp(activity, 12);
        row.addView(name, nameParams);

        if (trailing != null && trailing.length() > 0) {
            row.addView(Ref.text(activity, trailing, 11.5f, p.muted, false),
                    Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 6, 0));
        }
        row.addView(Ref.icon(activity, "rf_arrow_right", 13f, p.faint),
                new LinearLayout.LayoutParams(Ref.dp(activity, 13), Ref.dp(activity, 13)));

        row.setBackground(new RippleDrawable(ColorStateList.valueOf(p.ripple), null, null));
        row.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
        if (onClick != null) {
            row.setOnClickListener(onClick);
            Ref.press(row);
        }
        return row;
    }

    private View versionRow() {
        LinearLayout row = Ref.row(activity);
        row.setPadding(Ref.dp(activity, 12), Ref.dp(activity, 11),
                Ref.dp(activity, 12), Ref.dp(activity, 11));
        LinearLayout tile = Ref.iconTile(activity, p, "rf_star", p.faint, 17f, 11f);
        row.addView(tile, new LinearLayout.LayoutParams(
                Ref.dp(activity, 36), Ref.dp(activity, 36)));
        TextView name = Ref.medium(activity, "Version", 13.5f, p.text);
        LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        nameParams.leftMargin = Ref.dp(activity, 12);
        row.addView(name, nameParams);
        row.addView(Ref.text(activity, versionName(), 11.5f, p.muted, false));
        return row;
    }

    private View divider() {
        View view = new View(activity);
        view.setBackgroundColor(p.divider);
        view.setLayoutParams(Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                Ref.dp(activity, 1), 60, 0, 0, 0));
        return view;
    }

    private String versionName() {
        try {
            PackageInfo info = activity.getPackageManager()
                    .getPackageInfo(activity.getPackageName(), 0);
            return info.versionName == null ? "" : info.versionName;
        } catch (Throwable ignored) {
            return "";
        }
    }

    private void checkUpdates() {
        try {
            Class<?> gate = Class.forName("com.example.update.UpdateGate");
            java.lang.reflect.Method check = gate.getMethod("checkNow", Activity.class);
            check.invoke(null, activity);
        } catch (Throwable ignored) {
            show("Check for Updates", "Update check is unavailable right now.");
        }
    }

    private void clearCache() {
        try {
            java.io.File cache = activity.getCacheDir();
            java.io.File[] files = cache == null ? null : cache.listFiles();
            if (files != null) {
                for (java.io.File file : files) {
                    if (file.getName().endsWith(".apk") || file.getName().startsWith("update")) {
                        delete(file);
                    }
                }
            }
            if (cache != null) delete(new java.io.File(cache, "updates"));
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

    private void show(String title, String message) {
        try {
            new AlertDialog.Builder(activity)
                    .setTitle(title)
                    .setMessage(message)
                    .setPositiveButton("OK", null)
                    .show();
        } catch (Throwable ignored) {}
    }
}
