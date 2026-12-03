package com.example.ui.ref;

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
final class Ref {

    private Ref() {}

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
    static void card(View view, Palette p, float radiusDp) {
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

    static void pressable(View view, Palette p, float radiusDp) {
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

    static LinearLayout iconTile(Context context, Palette p, String name, int accent, float sizeDp, float radiusDp) {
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

    static void sectionHeader(LinearLayout parent, Context context, Palette p,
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
}
