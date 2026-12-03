package com.example.ui.settings;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

public final class CustomizationDialog {
    private static final String PREF = "pandal_prefs";

    private CustomizationDialog() {}

    public static void show(Context ctx) {
        if (ctx == null) return;
        try {
            AppPrefs.init(ctx);
            Dialog d = new Dialog(ctx);
            d.requestWindowFeature(Window.FEATURE_NO_TITLE);
            FrameLayout root = new FrameLayout(ctx);
            GradientDrawable bg = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                    new int[]{Color.parseColor("#FFFFFF"), Color.parseColor("#FFFFFF")});
            bg.setCornerRadius(dp(ctx, 28));
            root.setBackground(bg);
            root.setPadding(dp(ctx, 16), dp(ctx, 16), dp(ctx, 16), dp(ctx, 16));

            ScrollView sv = new ScrollView(ctx);
            sv.setVerticalScrollBarEnabled(false);
            LinearLayout col = new LinearLayout(ctx);
            col.setOrientation(LinearLayout.VERTICAL);
            sv.addView(col, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            root.addView(sv, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

            TextView title = boldText(ctx, "Customize App", 22, "#20243D");
            title.setGravity(Gravity.CENTER);
            col.addView(title, lp(-1, -2, 0, 0, 0, dp(ctx, 4)));
            TextView sub = boldText(ctx, "Tweak every element to your style", 13, "#8A90A6");
            sub.setGravity(Gravity.CENTER);
            col.addView(sub, lp(-1, -2, 0, 0, 0, dp(ctx, 10)));

            SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);

            LinearLayout presets = new LinearLayout(ctx);
            presets.setOrientation(LinearLayout.HORIZONTAL);
            presets.addView(presetButton(ctx, sp, "Dark", "dark_mode", true, "amoled_black", false), linearWeight(ctx));
            presets.addView(presetButton(ctx, sp, "Light", "dark_mode", false, "amoled_black", false), linearWeight(ctx));
            presets.addView(presetButton(ctx, sp, "AMOLED", "dark_mode", true, "amoled_black", true), linearWeight(ctx));
            col.addView(presets, lp(-1, -2, 0, dp(ctx, 6), 0, dp(ctx, 10)));

            addSection(col, ctx, "THEME & COLORS");
            addSwitch(col, ctx, sp, "Dark Mode", "Use dark theme across the app", "dark_mode", false);
            addSwitch(col, ctx, sp, "AMOLED Black", "Pure black backgrounds for OLED", "amoled_black", false);
            addSwitch(col, ctx, sp, "Dynamic Accent", "Use vibrant accent highlights", "dynamic_accent", true);
            addSlider(col, ctx, sp, "Accent Intensity", "accent_intensity", 70, 0, 100);

            addSection(col, ctx, "TYPOGRAPHY");
            addSlider(col, ctx, sp, "Font Scale", "font_scale", 100, 80, 140);
            addSwitch(col, ctx, sp, "Extra Bold Text", "Force maximum font weight", "extra_bold", true);
            addSwitch(col, ctx, sp, "Compact Text", "Tighter line spacing and padding", "compact_text", false);

            addSection(col, ctx, "LAYOUT & SHAPE");
            addSlider(col, ctx, sp, "Corner Roundness", "corner_radius", 100, 0, 150);
            addSlider(col, ctx, sp, "Card Spacing", "card_spacing", 100, 50, 150);
            addSwitch(col, ctx, sp, "Compact Mode", "Reduce paddings for more content", "compact_mode", false);

            addSection(col, ctx, "MOTION & ANIMATION");
            addSlider(col, ctx, sp, "Animation Speed", "anim_speed", 100, 25, 200);
            addSwitch(col, ctx, sp, "Crazy Animations", "Extra bouncy springs and transitions", "crazy_anim", true);
            addSwitch(col, ctx, sp, "Reduce Motion", "Minimize animations for comfort", "reduce_motion", false);
            addSwitch(col, ctx, sp, "Haptic Feedback", "Vibrate on interactions", "haptics", true);

            addSection(col, ctx, "CONTENT & DISPLAY");
            addSwitch(col, ctx, sp, "Show Images", "Display pandal images and banners", "show_images", true);
            addSwitch(col, ctx, sp, "Show Distances", "Display distance info on cards", "show_distances", true);
            addSwitch(col, ctx, sp, "Show Badges", "Display status and category badges", "show_badges", true);
            addSwitch(col, ctx, sp, "Compact Cards", "Smaller pandal cards in lists", "compact_cards", false);

            TextView reset = boldText(ctx, "Reset All", 13, "#8A90A6");
            reset.setGravity(Gravity.CENTER);
            GradientDrawable resetBg = new GradientDrawable();
            resetBg.setColor(Color.parseColor("#F0F1F8"));
            resetBg.setCornerRadius(dp(ctx, 14));
            reset.setBackground(resetBg);
            reset.setPadding(0, dp(ctx, 10), 0, dp(ctx, 10));
            col.addView(reset, lp(-1, -2, 0, dp(ctx, 12), 0, dp(ctx, 4)));
            reset.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    sp.edit().clear().apply();
                    pulse(v);
                }
            });

            TextView close = boldText(ctx, "Done", 15, "#FFFFFF");
            close.setGravity(Gravity.CENTER);
            GradientDrawable btnBg = new GradientDrawable();
            btnBg.setColor(Color.parseColor("#5B5FEF"));
            btnBg.setCornerRadius(dp(ctx, 16));
            close.setBackground(btnBg);
            close.setPadding(0, dp(ctx, 12), 0, dp(ctx, 12));
            LinearLayout.LayoutParams blp = lp(-1, -2, 0, dp(ctx, 18), 0, dp(ctx, 4));
            col.addView(close, blp);
            close.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { d.dismiss(); }
            });

            d.setOnDismissListener(new android.content.DialogInterface.OnDismissListener() {
                @Override
                public void onDismiss(android.content.DialogInterface dialog) {
                    if (ctx instanceof android.app.Activity) {
                        android.app.Activity host = (android.app.Activity) ctx;
                        if (!host.isFinishing()) host.recreate();
                    }
                }
            });
            FrameLayout sheet = new FrameLayout(ctx);
            sheet.setPadding(dp(ctx, 14), dp(ctx, 24), dp(ctx, 14), dp(ctx, 24));
            sheet.addView(root, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            d.setContentView(sheet, new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            Window w = d.getWindow();
            if (w != null) {
                w.setBackgroundDrawableResource(android.R.color.transparent);
                w.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
            }
            d.show();

            // Crazy entrance animations
            if (!AppPrefs.reduceMotion()) {
                root.setAlpha(0f);
                root.setScaleX(0.985f);
                root.setScaleY(0.985f);
                root.animate().alpha(1f).scaleX(1f).scaleY(1f)
                        .setDuration(AppPrefs.scaledDuration(220)).start();
                stagger(col, ctx);
            }
        } catch (Throwable ignored) {}
    }

    private static void stagger(LinearLayout col, Context ctx) {
        for (int i = 0; i < col.getChildCount(); i++) {
            View child = col.getChildAt(i);
            child.setAlpha(0f);
            child.setTranslationY(dp(ctx, 10));
            child.animate().alpha(1f).translationY(0f).setStartDelay(18L * i)
                    .setDuration(AppPrefs.scaledDuration(200)).start();
        }
    }

    private static void addSection(LinearLayout col, Context ctx, String label) {
        TextView t = boldText(ctx, label, 11, "#A9AEC2");
        t.setLetterSpacing(0.15f);
        col.addView(t, lp(-1, -2, dp(ctx, 4), dp(ctx, 14), 0, dp(ctx, 6)));
    }

    private static void addSwitch(LinearLayout col, Context ctx, SharedPreferences sp, String title, String desc, String key, boolean def) {
        LinearLayout row = new LinearLayout(ctx);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        GradientDrawable rbg = new GradientDrawable();
        rbg.setColor(Color.parseColor("#F7F7FE"));
        rbg.setCornerRadius(dp(ctx, 16));
        row.setBackground(rbg);
        row.setPadding(dp(ctx, 14), dp(ctx, 12), dp(ctx, 14), dp(ctx, 12));

        LinearLayout texts = new LinearLayout(ctx);
        texts.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        TextView tt = boldText(ctx, title, 14, "#20243D");
        TextView td = boldText(ctx, desc, 11, "#8A90A6");
        texts.addView(tt);
        texts.addView(td);
        row.addView(texts, tlp);

        Switch sw = new Switch(ctx);
        sw.setChecked(sp.getBoolean(key, def));
        try {
            int[][] states = new int[][]{{android.R.attr.state_checked}, new int[]{}};
            sw.setThumbTintList(new android.content.res.ColorStateList(states,
                    new int[]{0xFF5B5FEF, 0xFFFFFFFF}));
            sw.setTrackTintList(new android.content.res.ColorStateList(states,
                    new int[]{0xFFB9BCF9, 0xFFDDDFEA}));
        } catch (Throwable ignored) {}
        sw.setOnCheckedChangeListener((b, checked) -> {
            sp.edit().putBoolean(key, checked).apply();
            pulse(b);
        });
        row.addView(sw, new LinearLayout.LayoutParams(-2, -2));
        col.addView(row, lp(-1, -2, 0, 0, 0, dp(ctx, 8)));

        row.setOnClickListener(v -> { sw.toggle(); pulse(row); });
    }

    private static void addSlider(LinearLayout col, Context ctx, SharedPreferences sp, String title, String key, int def, int min, int max) {
        LinearLayout box = new LinearLayout(ctx);
        box.setOrientation(LinearLayout.VERTICAL);
        GradientDrawable rbg = new GradientDrawable();
        rbg.setColor(Color.parseColor("#F7F7FE"));
        rbg.setCornerRadius(dp(ctx, 16));
        box.setBackground(rbg);
        box.setPadding(dp(ctx, 14), dp(ctx, 12), dp(ctx, 14), dp(ctx, 10));

        LinearLayout top = new LinearLayout(ctx);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);
        TextView tt = boldText(ctx, title, 14, "#20243D");
        LinearLayout.LayoutParams ttp = new LinearLayout.LayoutParams(0, -2, 1f);
        top.addView(tt, ttp);
        int val = sp.getInt(key, def);
        TextView vv = boldText(ctx, val + "%", 13, "#5B5FEF");
        top.addView(vv);
        box.addView(top);

        SeekBar sb = new SeekBar(ctx);
        try {
            sb.setProgressTintList(android.content.res.ColorStateList.valueOf(0xFF5B5FEF));
            sb.setThumbTintList(android.content.res.ColorStateList.valueOf(0xFF5B5FEF));
            sb.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFFE6E7F2));
        } catch (Throwable ignored) {}
        sb.setMax(max - min);
        sb.setProgress(val - min);
        sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int v = progress + min;
                vv.setText(v + "%");
                if (fromUser) sp.edit().putInt(key, v).apply();
            }
            public void onStartTrackingTouch(SeekBar seekBar) { pulse(box); }
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });
        box.addView(sb, lp(-1, -2, 0, dp(ctx, 4), 0, 0));
        col.addView(box, lp(-1, -2, 0, 0, 0, dp(ctx, 8)));
    }


    private static LinearLayout.LayoutParams linearWeight(Context ctx) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, -2, 1f);
        p.setMargins(dp(ctx, 3), 0, dp(ctx, 3), 0);
        return p;
    }

    private static TextView presetButton(final Context ctx, final SharedPreferences sp,
                                         final String label, final String k1, final boolean v1,
                                         final String k2, final boolean v2) {
        TextView b = boldText(ctx, label, 12, "#20243D");
        b.setGravity(Gravity.CENTER);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.parseColor("#F0F1F8"));
        bg.setCornerRadius(dp(ctx, 14));
        b.setBackground(bg);
        b.setPadding(0, dp(ctx, 9), 0, dp(ctx, 9));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -2, 1f);
        lp.setMargins(dp(ctx, 3), 0, dp(ctx, 3), 0);
        b.setLayoutParams(lp);
        b.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                sp.edit().putBoolean(k1, v1).putBoolean(k2, v2).apply();
                pulse(v);
            }
        });
        return b;
    }

    private static void pulse(View v) {
        v.animate().scaleX(0.97f).scaleY(0.97f).setDuration(80).withEndAction(() ->
            v.animate().scaleX(1f).scaleY(1f).setDuration(220).setInterpolator(new OvershootInterpolator(2f)).start()
        ).start();
    }

    private static TextView boldText(Context ctx, String text, int sp, String color) {
        TextView t = new TextView(ctx);
        t.setText(text);
        t.setTextSize(sp);
        t.setTextColor(Color.parseColor(color));
        t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private static int dp(Context ctx, int v) {
        return Math.round(ctx.getResources().getDisplayMetrics().density * v);
    }

    private static LinearLayout.LayoutParams lp(int w, int h, int l, int t, int r, int b) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(w, h);
        p.setMargins(l, t, r, b);
        return p;
    }
}
