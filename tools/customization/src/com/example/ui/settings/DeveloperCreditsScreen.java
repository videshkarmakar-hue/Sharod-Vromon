package com.example.ui.settings;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Full Developer Credits screen shown from the top Settings slot. */
public final class DeveloperCreditsScreen {

    private static final int BG_TOP = 0xFF2A2340;
    private static final int BG_BOTTOM = 0xFF141B33;
    private static final int CARD = 0xFF1C2238;
    private static final int TEXT = 0xFFE9EDF7;
    private static final int MUTED = 0xFFA8B5C2;
    private static final int ACCENT = 0xFFF0C05A;

    private DeveloperCreditsScreen() {}

    public static void show(Context context) {
        if (!(context instanceof Activity)) return;
        Activity activity = (Activity) context;
        try {
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

            FrameLayout root = new FrameLayout(activity);
            GradientDrawable bg = new GradientDrawable(
                    GradientDrawable.Orientation.TOP_BOTTOM, new int[]{BG_TOP, BG_BOTTOM});
            root.setBackground(bg);
            root.setPadding(dp(activity, 14), dp(activity, 18), dp(activity, 14), dp(activity, 18));

            ScrollView scroll = new ScrollView(activity);
            scroll.setVerticalScrollBarEnabled(false);
            LinearLayout card = new LinearLayout(activity);
            card.setOrientation(LinearLayout.VERTICAL);
            GradientDrawable cardBg = new GradientDrawable();
            cardBg.setColor(CARD);
            cardBg.setCornerRadius(dp(activity, 28));
            card.setBackground(cardBg);
            card.setPadding(dp(activity, 18), dp(activity, 18), dp(activity, 18), dp(activity, 18));
            scroll.addView(card, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            root.addView(scroll, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

            TextView title = heading(activity, "DEVELOPER CREDITS", 20, ACCENT);
            title.setGravity(Gravity.CENTER);
            card.addView(title, wrap());

            ImageView banner = new ImageView(activity);
            int photo = activity.getResources().getIdentifier(
                    "developer_profile", "drawable", activity.getPackageName());
            if (photo != 0) {
                banner.setImageResource(photo);
                banner.setScaleType(ImageView.ScaleType.CENTER_CROP);
                LinearLayout.LayoutParams bp = wrap();
                bp.height = dp(activity, 180);
                bp.topMargin = dp(activity, 12);
                banner.setClipToOutline(true);
                card.addView(banner, bp);
            }

            card.addView(center(activity, "Designed, Engineered & Developed By", 13, MUTED, Typeface.BOLD), top(activity, 16));
            card.addView(center(activity, "Videsh Karmakar", 24, TEXT, Typeface.BOLD), top(activity, 4));
            card.addView(center(activity,
                    "Independent Software Developer · Founder · UI/UX Designer",
                    12, ACCENT, Typeface.BOLD), top(activity, 2));

            body(activity, card,
                    "This application is an independent development project, proudly conceptualized, designed, engineered, and maintained by Videsh Karmakar — driven by a passion for technology, software innovation, creative engineering, and delivering meaningful digital experiences.");
            body(activity, card,
                    "Behind every feature, every interface element, and every interaction lies a commitment to quality, functionality, simplicity, and thoughtful design. The objective is not simply to create another application, but to build a practical and reliable digital product that delivers genuine value to its users.");

            section(activity, card, "ABOUT THE DEVELOPER");
            body(activity, card,
                    "Videsh Karmakar is an independent developer passionate about transforming creative ideas into functional software experiences. With an interest in modern application development, intuitive UI/UX design, software architecture, and performance optimization, the focus is on building applications that combine visual elegance with technical efficiency.");
            body(activity, card,
                    "The development philosophy revolves around three fundamental principles:");
            bullet(activity, card, "Simplicity", "Creating clean, intuitive, and easy-to-understand user experiences.");
            bullet(activity, card, "Performance", "Prioritizing efficient resource utilization, responsiveness, and smooth operation across different hardware configurations.");
            bullet(activity, card, "Innovation", "Continuously exploring new technologies, creative approaches, and practical solutions to improve everyday digital experiences.");

            section(activity, card, "DEVELOPMENT PHILOSOPHY");
            body(activity, card,
                    "Every aspect of this application is approached with careful consideration of usability, accessibility, stability, and overall performance.");
            body(activity, card,
                    "Special attention is given to interface consistency, thoughtful navigation, optimized resource consumption, and compatibility with a wide range of Android devices, including entry-level and low-end hardware.");
            body(activity, card,
                    "The goal is to maintain a balance between modern aesthetics and practical engineering without compromising the application's core functionality.");

            section(activity, card, "DESIGN & ENGINEERING");
            bullet(activity, card, "Concept & Product Vision",
                    "The initial concept, product direction, feature planning, and overall development vision.");
            bullet(activity, card, "UI/UX Design",
                    "Interface structure, visual consistency, typography, component styling, navigation, and user interaction design.");
            bullet(activity, card, "Software Development",
                    "Application architecture, feature implementation, functionality, integration, and development workflows.");
            bullet(activity, card, "Performance Optimization",
                    "Resource efficiency, application responsiveness, stability improvements, and device compatibility.");
            bullet(activity, card, "Maintenance & Improvements",
                    "Continuous development, feature enhancements, bug fixes, refinements, and future updates.");

            section(activity, card, "A MESSAGE FROM THE DEVELOPER");
            body(activity, card,
                    "Every great application begins with a simple idea. Turning that idea into a complete, functional, and meaningful product requires creativity, determination, patience, experimentation, and countless hours of development.");
            body(activity, card,
                    "This project represents more than lines of code or a collection of features. It represents a continuous journey of learning, independent creation, problem-solving, and technological exploration.");
            body(activity, card,
                    "My vision is to continuously improve this application, introduce meaningful features, refine the overall experience, and make the software more useful, reliable, and accessible with every update.");
            body(activity, card,
                    "I strongly believe that great software should not only look good but should also work efficiently, feel intuitive, and provide a genuinely valuable experience.");
            body(activity, card,
                    "Thank you for choosing this application and becoming a part of its journey. Every download, suggestion, review, and piece of feedback contributes motivation toward making this project even better.");
            body(activity, card, "Your trust and support are sincerely appreciated.");

            section(activity, card, "FINAL ACKNOWLEDGEMENT");
            body(activity, card,
                    "Independently envisioned. Thoughtfully designed. Carefully engineered. Passionately developed.");
            body(activity, card, "Thank you for being here.");

            section(activity, card, "DEVELOPER INFORMATION");
            bullet(activity, card, "Developer Name", "Videsh Karmakar");
            bullet(activity, card, "Professional Identity", "Independent Software Developer");
            bullet(activity, card, "Roles", "Founder · Developer · UI/UX Designer");
            bullet(activity, card, "Responsibilities",
                    "Concept · Product Design · Engineering · Development · Maintenance");
            bullet(activity, card, "Developer Profile",
                    "https://cdn.phototourl.com/member/2026-11-17-5a49e987-e682-44a4-be07-82fb958b4929.png");
            body(activity, card, "© 2026 Videsh Karmakar. All Rights Reserved.");
            body(activity, card, "Built with passion. Driven by innovation. Improved with dedication.");

            TextView done = heading(activity, "Done", 14, 0xFF141B33);
            done.setGravity(Gravity.CENTER);
            GradientDrawable db = new GradientDrawable();
            db.setColor(ACCENT);
            db.setCornerRadius(dp(activity, 16));
            done.setBackground(db);
            done.setPadding(0, dp(activity, 12), 0, dp(activity, 12));
            final Dialog d = dialog;
            done.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { d.dismiss(); }
            });
            card.addView(done, top(activity, 16));

            dialog.setContentView(root, new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            Window w = dialog.getWindow();
            if (w != null) {
                w.setBackgroundDrawableResource(android.R.color.transparent);
                w.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                w.setDimAmount(0.6f);
            }
            dialog.show();

            card.setAlpha(0f);
            card.setTranslationY(dp(activity, 24));
            card.animate().alpha(1f).translationY(0f).setDuration(420)
                    .setInterpolator(new OvershootInterpolator(1.1f)).start();
            for (int i = 0; i < card.getChildCount(); i++) {
                View child = card.getChildAt(i);
                child.setAlpha(0f);
                child.setTranslationY(dp(activity, 14));
                child.animate().alpha(1f).translationY(0f).setStartDelay(30L * i)
                        .setDuration(280).setInterpolator(new DecelerateInterpolator(1.3f)).start();
            }
        } catch (Throwable ignored) {}
    }

    private static void section(Activity ctx, LinearLayout parent, String text) {
        TextView t = heading(ctx, text, 13, ACCENT);
        t.setLetterSpacing(0.14f);
        parent.addView(t, top(ctx, 18));
    }

    private static void body(Activity ctx, LinearLayout parent, String text) {
        TextView t = new TextView(ctx);
        t.setText(text);
        t.setTextSize(13);
        t.setTextColor(TEXT);
        t.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        t.setLineSpacing(dp(ctx, 3), 1f);
        parent.addView(t, top(ctx, 8));
    }

    private static void bullet(Activity ctx, LinearLayout parent, String label, String value) {
        TextView t = new TextView(ctx);
        t.setText(label + " — " + value);
        t.setTextSize(12);
        t.setTextColor(MUTED);
        t.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        t.setLineSpacing(dp(ctx, 2), 1f);
        parent.addView(t, top(ctx, 6));
    }

    private static TextView heading(Activity ctx, String value, int size, int color) {
        TextView t = new TextView(ctx);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        return t;
    }

    private static TextView center(Activity ctx, String value, int size, int color, int style) {
        TextView t = new TextView(ctx);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif", style));
        t.setGravity(Gravity.CENTER);
        return t;
    }

    private static LinearLayout.LayoutParams top(Activity ctx, int dp) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        p.topMargin = dp(ctx, dp);
        return p;
    }

    private static LinearLayout.LayoutParams wrap() {
        return new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private static int dp(Activity ctx, int value) {
        return Math.round(ctx.getResources().getDisplayMetrics().density * value);
    }
}
