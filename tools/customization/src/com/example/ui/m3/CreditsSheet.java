package com.example.ui.m3;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.example.ui.settings.AppPrefs;

/** Full Developer Credits sheet, styled for the reference light theme. */
final class CreditsSheet {

    private CreditsSheet() {}

    static void show(final Activity activity) {
        try {
            final Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            final Tokens t = Tokens.of(activity);
            final Tokens p = t;

            FrameLayout root = new FrameLayout(activity);
            root.setBackgroundColor(0x66000000);
            root.setPadding(M3.dp(activity, 14), M3.dp(activity, 22),
                    M3.dp(activity, 14), M3.dp(activity, 22));

            LinearLayout card = M3.column(activity);
            card.setBackground(M3.round(t.surface, activity, 26));
            card.setElevation(M3.dp(activity, 12));
            root.addView(card, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

            ScrollView scroll = new ScrollView(activity);
            scroll.setVerticalScrollBarEnabled(false);
            scroll.setClipToPadding(false);
            LinearLayout body = M3.column(activity);
            body.setPadding(M3.dp(activity, 18), M3.dp(activity, 18),
                    M3.dp(activity, 18), M3.dp(activity, 18));
            scroll.addView(body, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            card.addView(scroll, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

            TextView heading = M3.label(activity, "Developer Credits", 16f, t.primary);
            heading.setGravity(Gravity.CENTER);
            heading.setLetterSpacing(0.12f);
            body.addView(heading);

            FrameLayout banner = new FrameLayout(activity);
            ImageView photo = new ImageView(activity);
            int photoId = M3.iconId(activity, "developer_profile");
            if (photoId != 0) photo.setImageResource(photoId);
            photo.setScaleType(ImageView.ScaleType.CENTER_CROP);
            banner.addView(photo, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            banner.setBackground(M3.round(t.surfaceContainerLow, activity, 18));
            M3.outline(banner, 18);
            body.addView(banner, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                    M3.dp(activity, 168), 0, 14, 0, 0));

            body.addView(center(activity, "Designed, Engineered & Developed By", 11f, t.onSurfaceVariant, false),
                    M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, 16, 0, 0));
            body.addView(center(activity, "Videsh Karmakar", 24f, t.onSurface, true),
                    M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, 4, 0, 0));
            body.addView(center(activity,
                    "Independent Software Developer · Founder · UI/UX Designer",
                    11f, t.primary, false),
                    M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, 4, 0, 0));

            paragraph(activity, body,
                    "This application is an independent development project, proudly conceptualized, "
                            + "designed, engineered, and maintained by Videsh Karmakar — driven by a "
                            + "passion for technology, software innovation, creative engineering, and "
                            + "delivering meaningful digital experiences.");
            paragraph(activity, body,
                    "Behind every feature, every interface element, and every interaction lies a "
                            + "commitment to quality, functionality, simplicity, and thoughtful design. "
                            + "The objective is not simply to create another application, but to build a "
                            + "practical and reliable digital product that delivers genuine value to its users.");

            section(activity, body, "About the Developer", p);
            paragraph(activity, body,
                    "Videsh Karmakar is an independent developer passionate about transforming creative "
                            + "ideas into functional software experiences. With an interest in modern "
                            + "application development, intuitive UI/UX design, software architecture, and "
                            + "performance optimization, the focus is on building applications that combine "
                            + "visual elegance with technical efficiency.");
            paragraph(activity, body,
                    "The development philosophy revolves around three fundamental principles:");
            bullet(activity, body, "Simplicity",
                    "Creating clean, intuitive, and easy-to-understand user experiences.", p);
            bullet(activity, body, "Performance",
                    "Prioritizing efficient resource utilization, responsiveness, and smooth operation "
                            + "across different hardware configurations.", p);
            bullet(activity, body, "Innovation",
                    "Continuously exploring new technologies, creative approaches, and practical "
                            + "solutions to improve everyday digital experiences.", p);

            section(activity, body, "Development Philosophy", p);
            paragraph(activity, body,
                    "Every aspect of this application is approached with careful consideration of "
                            + "usability, accessibility, stability, and overall performance.");
            paragraph(activity, body,
                    "Special attention is given to interface consistency, thoughtful navigation, optimized "
                            + "resource consumption, and compatibility with a wide range of Android devices, "
                            + "including entry-level and low-end hardware.");
            paragraph(activity, body,
                    "The goal is to maintain a balance between modern aesthetics and practical engineering "
                            + "without compromising the application's core functionality.");

            section(activity, body, "Design & Engineering", p);
            bullet(activity, body, "Concept & Product Vision",
                    "The initial concept, product direction, feature planning, and overall development vision.", p);
            bullet(activity, body, "UI/UX Design",
                    "Interface structure, visual consistency, typography, component styling, navigation, "
                            + "and user interaction design.", p);
            bullet(activity, body, "Software Development",
                    "Application architecture, feature implementation, functionality, integration, and "
                            + "development workflows.", p);
            bullet(activity, body, "Performance Optimization",
                    "Resource efficiency, application responsiveness, stability improvements, and device "
                            + "compatibility.", p);
            bullet(activity, body, "Maintenance & Improvements",
                    "Continuous development, feature enhancements, bug fixes, refinements, and future updates.", p);

            section(activity, body, "A Message from the Developer", p);
            paragraph(activity, body,
                    "Every great application begins with a simple idea. Turning that idea into a complete, "
                            + "functional, and meaningful product requires creativity, determination, patience, "
                            + "experimentation, and countless hours of development.");
            paragraph(activity, body,
                    "This project represents more than lines of code or a collection of features. It "
                            + "represents a continuous journey of learning, independent creation, "
                            + "problem-solving, and technological exploration.");
            paragraph(activity, body,
                    "My vision is to continuously improve this application, introduce meaningful features, "
                            + "refine the overall experience, and make the software more useful, reliable, and "
                            + "accessible with every update.");
            paragraph(activity, body,
                    "I strongly believe that great software should not only look good but should also work "
                            + "efficiently, feel intuitive, and provide a genuinely valuable experience.");
            paragraph(activity, body,
                    "Thank you for choosing this application and becoming a part of its journey. Every "
                            + "download, suggestion, review, and piece of feedback contributes motivation "
                            + "toward making this project even better.");
            paragraph(activity, body, "Your trust and support are sincerely appreciated.");

            section(activity, body, "Final Acknowledgement", p);
            paragraph(activity, body,
                    "Independently envisioned. Thoughtfully designed. Carefully engineered. Passionately developed.");
            paragraph(activity, body, "Thank you for being here.");

            section(activity, body, "Developer Information", p);
            info(activity, body, "Developer Name", "Videsh Karmakar", p);
            info(activity, body, "Professional Identity", "Independent Software Developer", p);
            info(activity, body, "Roles", "Founder · Developer · UI/UX Designer", p);
            info(activity, body, "Responsibilities",
                    "Concept · Product Design · Engineering · Development · Maintenance", p);
            info(activity, body, "Developer Profile",
                    "https://cdn.phototourl.com/member/2026-11-17-5a49e987-e682-44a4-be07-82fb958b4929.png", p);

            body.addView(center(activity, "© 2026 Videsh Karmakar. All Rights Reserved.",
                    11f, t.onSurface, true),
                    M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, 18, 0, 0));
            body.addView(center(activity,
                    "Built with passion. Driven by innovation. Improved with dedication.",
                    11f, t.onSurfaceVariant, false),
                    M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, 4, 0, 0));

            TextView done = M3.text(activity, "Done", 14f, Color.WHITE, true);
            done.setGravity(Gravity.CENTER);
            done.setBackground(M3.round(t.primary, activity, 16));
            done.setPadding(0, M3.dp(activity, 14), 0, M3.dp(activity, 14));
            done.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                }
            });
            M3.press(done);
            body.addView(done, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 20, 0, 4));

            dialog.setContentView(root, new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawableResource(android.R.color.transparent);
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                window.setDimAmount(0.45f);
            }
            dialog.show();

            if (!AppPrefs.reduceMotion()) {
                card.setScaleX(0.98f);
                card.setScaleY(0.98f);
                card.setAlpha(0f);
                card.animate().alpha(1f).scaleX(1f).scaleY(1f)
                        .setDuration(AppPrefs.scaledDuration(230)).start();
            }
        } catch (Throwable ignored) {}
    }

    private static void section(Activity activity, LinearLayout body, String title, Tokens t) {
        TextView view = M3.label(activity, title, 9.5f, t.primary);
        view.setLetterSpacing(0.13f);
        body.addView(view, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 20, 0, 6));
    }

    private static void paragraph(Activity activity, LinearLayout body, String value) {
        Tokens t = Tokens.of(activity);
        TextView view = M3.text(activity, value, 12.5f, t.onSurface, false);
        view.setLineSpacing(M3.dp(activity, 3), 1f);
        body.addView(view, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 8, 0, 0));
    }

    private static void bullet(Activity activity, LinearLayout body, String label, String value, Tokens t) {
        TextView view = new TextView(activity);
        view.setText(label + " — " + value);
        view.setTextSize(12f * AppPrefs.fontScale());
        view.setTextColor(t.onSurface);
        view.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        view.setLineSpacing(M3.dp(activity, 2), 1f);
        body.addView(view, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 7, 0, 0));
    }

    private static void info(Activity activity, LinearLayout body, String label, String value, Tokens t) {
        TextView view = new TextView(activity);
        view.setText(label + ": " + value);
        view.setTextSize(12f * AppPrefs.fontScale());
        view.setTextColor(t.onSurfaceVariant);
        view.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        view.setLineSpacing(M3.dp(activity, 2), 1f);
        body.addView(view, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 6, 0, 0));
    }

    private static TextView center(Activity activity, String value, float sp, int color, boolean bold) {
        TextView view = M3.text(activity, value, sp, color, bold);
        view.setGravity(Gravity.CENTER);
        return view;
    }
}
