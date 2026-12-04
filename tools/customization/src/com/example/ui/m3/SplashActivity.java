package com.example.ui.m3;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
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
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.Random;

/**
 * Minimalist entry screen with smooth spring motion and a crazy ambient
 * animation: a drifting particle field, pulsing rings, a floating logo,
 * staggered text reveal and a breathing call to action.
 */
public final class SplashActivity extends Activity {

    private static final int BG = 0xFF0B0C10;
    private static final int INK = 0xFFF3F4F8;
    private static final int MUTED = 0xFF9AA0AE;
    private static final int HAIRLINE = 0xFF2A2F3A;
    private static final int SURFACE = 0xFF171A21;
    private static final int RIPPLE = 0x33FFFFFF;
    private static final int GOLD = 0xFFB8862B;

    private static final Interpolator SMOOTH = new AccelerateDecelerateInterpolator();
    private static final Interpolator OVERSHOOT = new OvershootInterpolator(2.2f);

    private final ObjectAnimator[] ambient = new ObjectAnimator[10];
    private int ambientCount = 0;
    private ParticleField particles;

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

        particles = new ParticleField(this);
        root.addView(particles, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        final FrameLayout content = new FrameLayout(this);
        final CenterBlock center = centerBlock();
        final Footer footer = footer();
        content.addView(center.view, centered());
        content.addView(footer.view, bottom());
        root.addView(content, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        setContentView(root);

        root.post(new Runnable() {
            @Override
            public void run() {
                startCrazyAnimation(center, footer);
            }
        });
    }

    @Override
    protected void onDestroy() {
        cancelAmbient();
        if (particles != null) particles.stop();
        super.onDestroy();
    }

    /* ------------------------------------------------------------- animation */

    private void startCrazyAnimation(CenterBlock center, Footer footer) {
        ImageView logo = center.logo;
        TextView name = center.name;
        TextView tagline = center.tagline;
        View rule = center.rule;
        View ringA = center.ringA;
        View ringB = center.ringB;
        LinearLayout button = footer.button;
        TextView credit = footer.credit;

        // Logo: springy pop + untwist.
        logo.setAlpha(0f);
        logo.setScaleX(0.55f);
        logo.setScaleY(0.55f);
        logo.setRotation(-12f);
        logo.animate().alpha(1f).scaleX(1f).scaleY(1f).rotation(0f)
                .setStartDelay(120).setDuration(760).setInterpolator(OVERSHOOT).start();

        // Two pulsing rings around the logo.
        ringA.setAlpha(0f);
        ringB.setAlpha(0f);
        pulseRing(ringA, 0);
        pulseRing(ringB, 720);

        // Floating logo, forever.
        ambient(floatAnimator(logo, dp(12), 2600, 900));

        // Staggered text reveal.
        reveal(name, 0, 520);
        reveal(tagline, 150, 520);

        // Gold rule grows.
        rule.setScaleX(0f);
        rule.setAlpha(0f);
        rule.animate().scaleX(1f).alpha(1f).setStartDelay(520).setDuration(520)
                .setInterpolator(OVERSHOOT).start();

        // Button: rises in, then breathes.
        button.setAlpha(0f);
        button.setTranslationY(dp(28));
        button.animate().alpha(1f).translationY(0f).setStartDelay(760).setDuration(620)
                .setInterpolator(OVERSHOOT).start();
        button.setPivotX(button.getWidth() / 2f);
        button.setPivotY(button.getHeight() / 2f);
        ObjectAnimator pulseX = ObjectAnimator.ofFloat(button, View.SCALE_X, 1f, 1.03f);
        ObjectAnimator pulseY = ObjectAnimator.ofFloat(button, View.SCALE_Y, 1f, 1.03f);
        pulseX.setDuration(1600);
        pulseY.setDuration(1600);
        pulseX.setRepeatCount(ValueAnimator.INFINITE);
        pulseY.setRepeatCount(ValueAnimator.INFINITE);
        pulseX.setRepeatMode(ValueAnimator.REVERSE);
        pulseY.setRepeatMode(ValueAnimator.REVERSE);
        pulseX.setInterpolator(SMOOTH);
        pulseY.setInterpolator(SMOOTH);
        pulseX.setStartDelay(1500);
        pulseY.setStartDelay(1500);
        ambient(pulseX);
        ambient(pulseY);

        reveal(credit, 980, 520);

        // Ambient particle field.
        particles.start();
    }

    private void pulseRing(final View ring, long delay) {
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(ring, View.SCALE_X, 0.85f, 1.35f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(ring, View.SCALE_Y, 0.85f, 1.35f);
        ObjectAnimator alpha = ObjectAnimator.ofFloat(ring, View.ALPHA, 0.65f, 0f);
        long duration = 1900;
        scaleX.setDuration(duration);
        scaleY.setDuration(duration);
        alpha.setDuration(duration);
        scaleX.setRepeatCount(ValueAnimator.INFINITE);
        scaleY.setRepeatCount(ValueAnimator.INFINITE);
        alpha.setRepeatCount(ValueAnimator.INFINITE);
        scaleX.setInterpolator(SMOOTH);
        scaleY.setInterpolator(SMOOTH);
        alpha.setInterpolator(SMOOTH);
        scaleX.setStartDelay(delay);
        scaleY.setStartDelay(delay);
        alpha.setStartDelay(delay);
        ambient(scaleX);
        ambient(scaleY);
        ambient(alpha);
    }

    private ObjectAnimator floatAnimator(View view, float distance, long duration,
                                         long delay) {
        ObjectAnimator animator = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y,
                0f, -distance);
        animator.setDuration(duration);
        animator.setStartDelay(delay);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setRepeatMode(ValueAnimator.REVERSE);
        animator.setInterpolator(SMOOTH);
        return animator;
    }

    private void reveal(View view, long delay, long duration) {
        view.setAlpha(0f);
        view.setTranslationY(dp(18));
        view.animate().alpha(1f).translationY(0f).setStartDelay(delay)
                .setDuration(duration).setInterpolator(OVERSHOOT).start();
    }

    private void ambient(ObjectAnimator animator) {
        if (ambientCount < ambient.length) ambient[ambientCount++] = animator;
        animator.start();
    }

    private void cancelAmbient() {
        for (int i = 0; i < ambientCount; i++) {
            if (ambient[i] != null) ambient[i].cancel();
        }
        ambientCount = 0;
    }

    /* ------------------------------------------------------------------ views */

    private CenterBlock centerBlock() {
        LinearLayout block = new LinearLayout(this);
        block.setOrientation(LinearLayout.VERTICAL);
        block.setGravity(Gravity.CENTER_HORIZONTAL);

        FrameLayout logoWrap = new FrameLayout(this);
        int wrap = dp(152);
        logoWrap.setLayoutParams(new LinearLayout.LayoutParams(wrap, wrap));

        View ringA = ring();
        View ringB = ring();
        logoWrap.addView(ringA, centerParams(dp(124)));
        logoWrap.addView(ringB, centerParams(dp(124)));

        ImageView logo = new ImageView(this);
        int id = getResources().getIdentifier("app_logo", "drawable", getPackageName());
        if (id != 0) logo.setImageResource(id);
        logo.setContentDescription(getString(getApplicationInfo().labelRes));
        logoWrap.addView(logo, centerParams(dp(104)));

        block.addView(logoWrap);

        TextView name = text(String.valueOf(getApplicationInfo().loadLabel(
                getPackageManager())), 30f, INK, Typeface.BOLD);
        name.setLetterSpacing(0.01f);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        np.topMargin = dp(20);
        block.addView(name, np);

        TextView tagline = text("DURGA PUJA GUIDE", 11f, MUTED, Typeface.NORMAL);
        tagline.setLetterSpacing(0.28f);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        tp.topMargin = dp(8);
        block.addView(tagline, tp);

        View rule = new View(this);
        rule.setBackgroundColor(GOLD);
        LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(dp(26), dp(1));
        rp.topMargin = dp(22);
        block.addView(rule, rp);

        CenterBlock result = new CenterBlock();
        result.view = block;
        result.logo = logo;
        result.name = name;
        result.tagline = tagline;
        result.rule = rule;
        result.ringA = ringA;
        result.ringB = ringB;
        return result;
    }

    private View ring() {
        View view = new View(this);
        GradientDrawable ring = new GradientDrawable();
        ring.setShape(GradientDrawable.OVAL);
        ring.setColor(Color.TRANSPARENT);
        ring.setStroke(dp(2), 0x99B8862B);
        view.setBackground(ring);
        view.setPivotX(dp(62));
        view.setPivotY(dp(62));
        return view;
    }

    private FrameLayout.LayoutParams centerParams(int size) {
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(size, size);
        params.gravity = Gravity.CENTER;
        return params;
    }

    private Footer footer() {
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
                v.animate().scaleX(0.96f).scaleY(0.96f).setDuration(90).start();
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

        Footer result = new Footer();
        result.view = column;
        result.button = button;
        result.credit = credit;
        return result;
    }

    private void openGuide() {
        try {
            Intent intent = new Intent();
            intent.setClassName(this, "com.example.ui.m3.MaterialActivity");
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

    private static final class CenterBlock {
        View view;
        ImageView logo;
        TextView name;
        TextView tagline;
        View rule;
        View ringA;
        View ringB;
    }

    private static final class Footer {
        View view;
        LinearLayout button;
        TextView credit;
    }

    /** Soft drifting sparkles/particles behind everything. */
    private static final class ParticleField extends View {

        private static final int[] COLORS = {
                0xFFB8862B, 0xFFF3F4F8, 0xFFD4A24A, 0xFF7C828F, 0xFFE8B54A
        };

        private final int count = 22;
        private final float[] x = new float[count];
        private final float[] y = new float[count];
        private final float[] speed = new float[count];
        private final float[] size = new float[count];
        private final float[] phase = new float[count];
        private final int[] color = new int[count];
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Random random = new Random(2026);
        private ValueAnimator animator;
        private long lastNanos = 0L;
        private float clock = 0f;
        private boolean started = false;

        ParticleField(android.content.Context context) {
            super(context);
            paint.setStyle(Paint.Style.FILL);
            float density = context.getResources().getDisplayMetrics().density;
            for (int i = 0; i < count; i++) {
                x[i] = random.nextFloat();
                y[i] = random.nextFloat();
                speed[i] = (0.015f + random.nextFloat() * 0.045f);
                size[i] = (1.4f + random.nextFloat() * 2.6f) * density;
                phase[i] = random.nextFloat() * 6.283f;
                color[i] = COLORS[random.nextInt(COLORS.length)];
            }
        }

        void start() {
            if (started) return;
            started = true;
            lastNanos = 0L;
            animator = ValueAnimator.ofFloat(0f, 1f);
            animator.setDuration(16);
            animator.setRepeatCount(ValueAnimator.INFINITE);
            animator.setInterpolator(new LinearInterpolator());
            animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator a) {
                    step();
                    invalidate();
                }
            });
            animator.start();
        }

        void stop() {
            if (animator != null) {
                animator.cancel();
                animator = null;
            }
            started = false;
        }

        @Override
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            start();
        }

        @Override
        protected void onDetachedFromWindow() {
            stop();
            super.onDetachedFromWindow();
        }

        private void step() {
            long now = System.nanoTime();
            float dt = lastNanos == 0L ? 0.016f
                    : Math.min(0.05f, (now - lastNanos) / 1_000_000_000f);
            lastNanos = now;
            clock += dt;
            for (int i = 0; i < count; i++) {
                y[i] -= speed[i] * dt;                 // drift upward
                x[i] += (float) Math.sin(clock + phase[i]) * 0.0006f; // gentle sway
                if (y[i] < -0.05f) {
                    y[i] = 1.05f;
                    x[i] = random.nextFloat();
                }
                if (x[i] < -0.1f) x[i] = 1.1f;
                if (x[i] > 1.1f) x[i] = -0.1f;
            }
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            int w = getWidth();
            int h = getHeight();
            if (w == 0 || h == 0) return;
            for (int i = 0; i < count; i++) {
                // Twinkle in and out.
                float twinkle = 0.35f + 0.55f * (0.5f + 0.5f
                        * (float) Math.sin(clock * 1.4f + phase[i] * 3f));
                paint.setColor(color[i]);
                paint.setAlpha((int) (twinkle * 255));
                canvas.drawCircle(x[i] * w, y[i] * h, size[i], paint);
            }
        }
    }
}
