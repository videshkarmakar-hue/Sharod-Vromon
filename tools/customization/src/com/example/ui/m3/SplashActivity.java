package com.example.ui.m3;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Minimalist entry screen: brand mark, name, one line and a single Get Started
 * action. Nothing else. The guide opens only after the button is pressed.
 */
public final class SplashActivity extends Activity {

    private static final int BG = 0xFF0B0C10;
    private static final int INK = 0xFFF3F4F8;
    private static final int MUTED = 0xFF9AA0AE;
    private static final int HAIRLINE = 0xFF2A2F3A;
    private static final int SURFACE = 0xFF171A21;
    private static final int RIPPLE = 0x33FFFFFF;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        applyWindow();

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(BG);
        root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @Override
            public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                v.setPadding(0, insets.getSystemWindowInsetTop(), 0,
                        insets.getSystemWindowInsetBottom());
                return insets;
            }
        });

        root.addView(centerBlock(), centered());
        root.addView(footer(), bottom());
        setContentView(root);
    }

    private View centerBlock() {
        LinearLayout block = new LinearLayout(this);
        block.setOrientation(LinearLayout.VERTICAL);
        block.setGravity(Gravity.CENTER_HORIZONTAL);

        ImageView logo = new ImageView(this);
        int id = getResources().getIdentifier("app_logo", "drawable", getPackageName());
        if (id != 0) logo.setImageResource(id);
        logo.setContentDescription(getString(getApplicationInfo().labelRes));
        block.addView(logo, new LinearLayout.LayoutParams(dp(104), dp(104)));

        TextView name = text(String.valueOf(getApplicationInfo().loadLabel(
                getPackageManager())), 30f, INK, Typeface.BOLD);
        name.setLetterSpacing(0.01f);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        np.topMargin = dp(26);
        block.addView(name, np);

        TextView tagline = text("DURGA PUJA GUIDE", 11f, MUTED, Typeface.NORMAL);
        tagline.setLetterSpacing(0.28f);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        tp.topMargin = dp(8);
        block.addView(tagline, tp);

        View rule = new View(this);
        rule.setBackgroundColor(0xFFB8862B);
        LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(dp(26), dp(1));
        rp.topMargin = dp(22);
        block.addView(rule, rp);

        return block;
    }

    private View footer() {
        LinearLayout column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        column.setPadding(dp(32), 0, dp(32), dp(30));

        LinearLayout button = new LinearLayout(this);
        button.setOrientation(LinearLayout.HORIZONTAL);
        button.setGravity(Gravity.CENTER);
        button.setMinimumHeight(dp(56));
        button.setClickable(true);
        button.setContentDescription("Get Started");
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(SURFACE);
        bg.setCornerRadius(dp(28));
        bg.setStroke(dp(1), HAIRLINE);
        button.setBackground(new RippleDrawable(ColorStateList.valueOf(RIPPLE), bg, null));

        TextView label = text("Get Started", 16f, INK, Typeface.BOLD);
        label.setLetterSpacing(0.01f);
        button.addView(label);

        ImageView arrow = new ImageView(this);
        int arrowId = getResources().getIdentifier("rf_arrow_right", "drawable", getPackageName());
        if (arrowId != 0) {
            arrow.setImageResource(arrowId);
            arrow.setColorFilter(INK);
        }
        LinearLayout.LayoutParams ap = new LinearLayout.LayoutParams(dp(18), dp(18));
        ap.leftMargin = dp(10);
        button.addView(arrow, ap);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGuide();
            }
        });
        column.addView(button, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(56)));

        TextView credit = text("Crafted by Videsh Karmakar", 12f, 0xFF7C828F,
                Typeface.NORMAL);
        credit.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cp.topMargin = dp(18);
        column.addView(credit, cp);

        return column;
    }

    private void openGuide() {
        try {
            Intent intent = new Intent();
            intent.setClassName(this, "com.example.MainActivity");
            startActivity(intent);
        } catch (Throwable ignored) {
        }
        finish();
    }

    private TextView text(String value, float size, int color, int style) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(TypedValue.COMPLEX_UNIT_SP, size);
        view.setTextColor(color);
        view.setTypeface(Typeface.create("sans-serif", style));
        view.setIncludeFontPadding(false);
        return view;
    }

    private FrameLayout.LayoutParams centered() {
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.gravity = Gravity.CENTER;
        return params;
    }

    private FrameLayout.LayoutParams bottom() {
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.gravity = Gravity.BOTTOM;
        return params;
    }

    private int dp(float value) {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, value,
                getResources().getDisplayMetrics()));
    }

    private void applyWindow() {
        Window window = getWindow();
        window.setBackgroundDrawable(new ColorDrawable(BG));
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                window.setStatusBarColor(Color.TRANSPARENT);
                window.setNavigationBarColor(Color.TRANSPARENT);
                WindowInsetsController controller = window.getInsetsController();
                if (controller != null) {
                    int light = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                            | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
                    controller.setSystemBarsAppearance(0, light);
                }
            } catch (Throwable ignored) {
            }
        } else {
            try {
                window.setStatusBarColor(BG);
                window.setNavigationBarColor(BG);
                window.getDecorView().setSystemUiVisibility(0);
            } catch (Throwable ignored) {
            }
        }
    }
}
