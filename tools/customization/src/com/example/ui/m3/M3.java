package com.example.ui.m3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.ui.settings.AppPrefs;

/** Small, dependency-free view kit shared by every reference screen. */
final class M3 {

    private M3() {}

    static int dp(Context context, float value) {
        return Math.round(context.getResources().getDisplayMetrics().density * value);
    }

    /** Corner radii follow the user's roundness preference. */
    static float radius(Context context, float base) {
        return base * AppPrefs.cornerScale();
    }

    static int radiusPx(Context context, float base) {
        return dp(context, radius(context, base));
    }

    static TextView text(Context context, String value, float sp, int color, boolean bold) {
        TextView t = new TextView(context);
        t.setText(value);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp * AppPrefs.fontScale());
        t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        t.setIncludeFontPadding(false);
        return t;
    }

    static TextView medium(Context context, String value, float sp, int color) {
        TextView t = new TextView(context);
        t.setText(value);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp * AppPrefs.fontScale());
        t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        t.setIncludeFontPadding(false);
        return t;
    }

    static TextView label(Context context, String value, float sp, int color) {
        TextView t = medium(context, value.toUpperCase(), sp, color);
        t.setLetterSpacing(0.11f);
        return t;
    }

    static GradientDrawable round(int color, Context context, float radiusDp) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radiusPx(context, radiusDp));
        return d;
    }

    static GradientDrawable roundStroke(int fill, int stroke, Context context, float radiusDp) {
        GradientDrawable d = round(fill, context, radiusDp);
        d.setStroke(dp(context, 1), stroke);
        return d;
    }

    static GradientDrawable vertical(int top, int bottom) {
        return new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{top, bottom});
    }

    /** Card surface with a soft, quiet shadow. */
    static void card(View view, Tokens p, float radiusDp) {
        view.setBackground(round(p.card, view.getContext(), radiusDp));
        view.setElevation(dp(view.getContext(), p.dark ? 1.5f : 2.5f));
        outline(view, radiusDp);
    }

    static void outline(final View view, final float radiusDp) {
        final Context context = view.getContext();
        view.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View v, Outline outline) {
                outline.setRoundRect(0, 0, v.getWidth(), v.getHeight(), radiusPx(context, radiusDp));
            }
        });
        view.setClipToOutline(true);
    }

    static void pressable(View view, Tokens p, float radiusDp) {
        GradientDrawable content = round(p.dark ? p.cardSoft : p.card, view.getContext(), radiusDp);
        RippleDrawable ripple = new RippleDrawable(ColorStateList.valueOf(p.ripple), content, null);
        view.setBackground(ripple);
        view.setClickable(true);
        press(view);
    }

    /** Subtle press feedback: 0.985 scale, released with a short ease-out. */
    static void press(final View view) {
        view.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                int action = event.getAction();
                if (action == MotionEvent.ACTION_DOWN) {
                    if (AppPrefs.haptics()) {
                        v.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
                    }
                    if (!AppPrefs.reduceMotion()) {
                        v.animate().cancel();
                        v.animate().scaleX(0.985f).scaleY(0.985f)
                                .setDuration(90).start();
                    }
                } else if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
                    v.animate().cancel();
                    v.animate().scaleX(1f).scaleY(1f)
                            .setDuration(170).start();
                }
                return false;
            }
        });
    }

    static ImageView icon(Context context, String name, float sizeDp, int tint) {
        ImageView view = new ImageView(context);
        int id = context.getResources().getIdentifier(name, "drawable", context.getPackageName());
        if (id != 0) {
            view.setImageResource(id);
        }
        view.setColorFilter(tint);
        view.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return view;
    }

    static LinearLayout iconTile(Context context, Tokens p, String name, int accent, float sizeDp, float radiusDp) {
        LinearLayout tile = new LinearLayout(context);
        tile.setGravity(android.view.Gravity.CENTER);
        tile.setBackground(round(p.tint(accent, 0.14f), context, radiusDp));
        tile.addView(icon(context, name, sizeDp, accent),
                new LinearLayout.LayoutParams(dp(context, sizeDp), dp(context, sizeDp)));
        return tile;
    }

    static int iconId(Context context, String name) {
        return context.getResources().getIdentifier(name, "drawable", context.getPackageName());
    }

    static LinearLayout column(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        return layout;
    }

    static LinearLayout row(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.HORIZONTAL);
        layout.setGravity(android.view.Gravity.CENTER_VERTICAL);
        return layout;
    }

    static LinearLayout.LayoutParams lp(Context context, int width, int height,
                                       float left, float top, float right, float bottom) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(width, height);
        params.setMargins(dp(context, left), dp(context, top), dp(context, right), dp(context, bottom));
        return params;
    }

    static LinearLayout.LayoutParams match(Context context, int height) {
        return new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, height);
    }

    static FrameLayout.LayoutParams frame(int width, int height, float left, float top, float right, float bottom) {
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(width, height);
        params.setMargins(Math.round(left), Math.round(top), Math.round(right), Math.round(bottom));
        return params;
    }

    /** Fade + small rise, used once per screen. */
    static void enter(View view, int delayMs) {
        if (AppPrefs.reduceMotion()) {
            view.setAlpha(1f);
            return;
        }
        view.setAlpha(0f);
        view.setTranslationY(dp(view.getContext(), 8));
        view.animate().alpha(1f).translationY(0f)
                .setStartDelay(delayMs)
                .setDuration(AppPrefs.scaledDuration(210))
                .start();
    }

    static void stagger(LinearLayout parent, int startDelay, int step) {
        for (int i = 0; i < parent.getChildCount(); i++) {
            enter(parent.getChildAt(i), startDelay + i * step);
        }
    }

    static void sectionHeader(LinearLayout parent, Context context, Tokens p,
                              String title, String action, View.OnClickListener onAction) {
        LinearLayout header = row(context);
        TextView label = text(context, title, 15f, p.text, true);
        header.addView(label, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        if (action != null) {
            LinearLayout link = row(context);
            TextView details = medium(context, action, 11f, p.muted);
            link.addView(details);
            ImageView arrow = icon(context, "rf_arrow_right", 12f, p.muted);
            LinearLayout.LayoutParams arrowParams =
                    new LinearLayout.LayoutParams(dp(context, 13), dp(context, 13));
            arrowParams.leftMargin = dp(context, 4);
            link.addView(arrow, arrowParams);
            link.setPadding(dp(context, 6), dp(context, 5), dp(context, 4), dp(context, 5));
            if (onAction != null) {
                link.setOnClickListener(onAction);
                press(link);
            }
            header.addView(link);
        }
        parent.addView(header, lp(context, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));
    }

    /* ------------------------------------------------------------------ */
    /* Material 3 expressive component kit                                 */
    /* ------------------------------------------------------------------ */

    static final int FILLED = 0;
    static final int TONAL = 1;
    static final int OUTLINED = 2;
    static final int TEXT = 3;

    static TextView type(Context c, String value, float sp, int color,
                         int weight, float spacing) {
        TextView t = new TextView(c);
        t.setText(value);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp * AppPrefs.fontScale());
        t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif", weight));
        t.setLetterSpacing(spacing);
        t.setIncludeFontPadding(false);
        return t;
    }

    static TextView display(Context c, String value, Tokens t) {
        return type(c, value, Tokens.DISPLAY, t.onSurface, Typeface.BOLD, -0.02f);
    }

    static TextView headline(Context c, String value, Tokens t) {
        return type(c, value, Tokens.HEADLINE, t.onSurface, Typeface.BOLD, -0.015f);
    }

    static TextView title(Context c, String value, Tokens t, boolean strong) {
        return type(c, value, strong ? Tokens.TITLE_LARGE : Tokens.TITLE_MEDIUM,
                t.onSurface, strong ? Typeface.BOLD : Typeface.NORMAL, -0.01f);
    }

    static TextView body(Context c, String value, Tokens t) {
        return type(c, value, Tokens.BODY_MEDIUM, t.onSurfaceVariant, Typeface.NORMAL, 0f);
    }

    static TextView overline(Context c, String value, Tokens t) {
        return type(c, value.toUpperCase(), Tokens.LABEL_SMALL, t.primary,
                Typeface.BOLD, 0.14f);
    }

    static int pillPx(Context c) {
        return dp(c, 28f * Math.max(0.3f, AppPrefs.cornerScale()));
    }

    /** Shaped button with a clear emphasis level and a 48dp touch target. */
    static View button(Context c, Tokens t, String label, String iconName,
                       int variant, View.OnClickListener onClick) {
        LinearLayout b = row(c);
        b.setGravity(android.view.Gravity.CENTER);
        b.setMinimumHeight(dp(c, 48));
        b.setPadding(dp(c, 20), dp(c, 8), dp(c, 20), dp(c, 8));

        int fill = t.primary;
        int ink = t.onPrimary;
        if (variant == TONAL) {
            fill = t.secondaryContainer;
            ink = t.onSecondaryContainer;
        } else if (variant == OUTLINED) {
            fill = t.surface;
            ink = t.primary;
        } else if (variant == TEXT) {
            fill = android.graphics.Color.TRANSPARENT;
            ink = t.primary;
        }

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(fill);
        bg.setCornerRadius(pillPx(c));
        if (variant == OUTLINED) bg.setStroke(dp(c, 1), t.outline);
        if (variant == TEXT || variant == OUTLINED) {
            b.setBackground(new RippleDrawable(ColorStateList.valueOf(t.ripple), bg, null));
        } else {
            b.setBackground(bg);
        }
        b.setClickable(true);

        if (iconName != null && iconName.length() > 0) {
            b.addView(icon(c, iconName, 18f, ink),
                    new LinearLayout.LayoutParams(dp(c, 18), dp(c, 18)));
        }
        TextView text = type(c, label, Tokens.LABEL_LARGE, ink, Typeface.BOLD, 0.01f);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        if (iconName != null && iconName.length() > 0) tp.leftMargin = dp(c, 9);
        b.addView(text, tp);
        if (onClick != null) b.setOnClickListener(onClick);
        press(b);
        return b;
    }

    /** Contextual primary action with expressive shadow and pill silhouette. */
    static View fab(Context c, Tokens t, String iconName, View.OnClickListener onClick) {
        FrameLayout fab = new FrameLayout(c);
        GradientDrawable bg = round(t.primaryContainer, c, Tokens.SHAPE_XL);
        fab.setBackground(bg);
        fab.setElevation(dp(c, t.dark ? 3 : 6));
        ViewOutlineProvider provider = new ViewOutlineProvider() {
            @Override
            public void getOutline(View v, Outline o) {
                o.setOval(0, 0, v.getWidth(), v.getHeight());
            }
        };
        fab.setOutlineProvider(provider);
        fab.setClipToOutline(true);
        ImageView iv = icon(c, iconName, 24f, t.onPrimaryContainer);
        FrameLayout.LayoutParams ip = new FrameLayout.LayoutParams(dp(c, 24), dp(c, 24));
        ip.gravity = android.view.Gravity.CENTER;
        fab.addView(iv, ip);
        fab.setContentDescription(iconName);
        if (onClick != null) fab.setOnClickListener(onClick);
        press(fab);
        return fab;
    }

    /** Filter chip with an unmistakable selected state. */
    static View chip(Context c, Tokens t, String label, boolean selected,
                     View.OnClickListener onClick) {
        TextView chip = type(c, label, Tokens.LABEL_MEDIUM,
                selected ? t.onPrimary : t.onSurfaceVariant,
                selected ? Typeface.BOLD : Typeface.NORMAL, 0.01f);
        chip.setGravity(android.view.Gravity.CENTER);
        chip.setMinimumHeight(dp(c, 38));
        chip.setPadding(dp(c, 16), dp(c, 6), dp(c, 16), dp(c, 6));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(selected ? t.primary : t.surfaceContainerHigh);
        bg.setCornerRadius(pillPx(c));
        if (!selected) bg.setStroke(dp(c, 1), t.outlineVariant);
        chip.setBackground(new RippleDrawable(ColorStateList.valueOf(t.ripple), bg, null));
        chip.setClickable(true);
        if (onClick != null) chip.setOnClickListener(onClick);
        press(chip);
        return chip;
    }

    static View surface(Context c, Tokens t, float shape, int fill, float elevation) {
        View v = new View(c);
        GradientDrawable bg = round(fill, c, shape);
        v.setBackground(bg);
        if (elevation > 0) v.setElevation(dp(c, elevation));
        outline(v, shape);
        return v;
    }

    static View divider(Context c, Tokens t, float leftMargin) {
        View v = new View(c);
        v.setBackgroundColor(t.outlineVariant);
        v.setLayoutParams(lp(c, LinearLayout.LayoutParams.MATCH_PARENT,
                dp(c, 1), leftMargin, 0, 0, 0));
        return v;
    }

    static View spacer(Context c, float heightDp) {
        View v = new View(c);
        v.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(c, heightDp)));
        return v;
    }

    static View sectionTitle(Context c, Tokens t, String title, String action,
                             View.OnClickListener onAction) {
        LinearLayout row = row(c);
        TextView label = type(c, title, Tokens.TITLE_MEDIUM, t.onSurface, Typeface.BOLD, -0.01f);
        row.addView(label, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        if (action != null) {
            TextView link = type(c, action, Tokens.LABEL_MEDIUM, t.primary, Typeface.BOLD, 0.01f);
            link.setPadding(dp(c, 8), dp(c, 6), dp(c, 2), dp(c, 6));
            if (onAction != null) {
                link.setOnClickListener(onAction);
                press(link);
            }
            row.addView(link);
        }
        return row;
    }

    /** Accessible switch row used by the settings surface. */
    static View switchRow(Context c, Tokens t, String iconName, int accent,
                          String label, String description, boolean checked,
                          View.OnClickListener onClick) {
        LinearLayout row = row(c);
        row.setPadding(dp(c, 16), dp(c, 12), dp(c, 16), dp(c, 12));
        LinearLayout tile = iconTile(c, t, iconName, accent, 18f, 12f);
        row.addView(tile, new LinearLayout.LayoutParams(dp(c, 40), dp(c, 40)));
        LinearLayout texts = column(c);
        texts.addView(type(c, label, Tokens.TITLE_SMALL, t.onSurface, Typeface.BOLD, 0f));
        if (description != null && description.length() > 0) {
            texts.addView(type(c, description, Tokens.BODY_SMALL, t.onSurfaceVariant,
                    Typeface.NORMAL, 0f), lp(c, LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 2, 0, 0));
        }
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        tp.leftMargin = dp(c, 14);
        row.addView(texts, tp);

        android.widget.Switch sw = new android.widget.Switch(c);
        sw.setChecked(checked);
        sw.setClickable(false);
        sw.setFocusable(false);
        try {
            int[][] states = new int[][]{{android.R.attr.state_checked}, new int[]{}};
            sw.setThumbTintList(new ColorStateList(states, new int[]{t.primary, t.outline}));
            sw.setTrackTintList(new ColorStateList(states,
                    new int[]{t.blend(t.surface, t.primary, 0.35f), t.surfaceContainerHighest}));
        } catch (Throwable ignored) {}
        row.addView(sw, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        if (onClick != null) {
            row.setOnClickListener(onClick);
            press(row);
        }
        return row;
    }

    static View sliderRow(Context c, Tokens t, String label, int value, int min, int max,
                          android.widget.SeekBar.OnSeekBarChangeListener listener) {
        LinearLayout col = column(c);
        col.setPadding(dp(c, 16), dp(c, 10), dp(c, 16), dp(c, 10));
        col.addView(type(c, label, Tokens.TITLE_SMALL, t.onSurface, Typeface.BOLD, 0f));
        android.widget.SeekBar sb = new android.widget.SeekBar(c);
        sb.setMax(max - min);
        sb.setProgress(value - min);
        try {
            sb.setProgressTintList(ColorStateList.valueOf(t.primary));
            sb.setThumbTintList(ColorStateList.valueOf(t.primary));
            sb.setProgressBackgroundTintList(ColorStateList.valueOf(t.surfaceContainerHighest));
        } catch (Throwable ignored) {}
        sb.setOnSeekBarChangeListener(listener);
        col.addView(sb, lp(c, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 8, 0, 0));
        return col;
    }
}