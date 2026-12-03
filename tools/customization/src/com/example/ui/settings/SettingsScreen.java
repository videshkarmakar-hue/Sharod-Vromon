package com.example.ui.settings;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * Settings screen rebuilt to match the grouped-card reference:
 * header card with avatar/name/email/chevron/search, "My Day" rows with
 * icons + counts, and expandable "Work"/"Personal" sections.
 */
public final class SettingsScreen {

    // Dark reference palette
    private static final int D_BG_TOP = 0xFF2A2340;
    private static final int D_BG_BOTTOM = 0xFF141B33;
    private static final int D_CARD = 0xFF1C2238;
    private static final int D_CARD_2 = 0xFF232A42;
    private static final int D_TEXT = 0xFFE9EDF7;
    private static final int D_MUTED = 0xFF8D96AD;
    private static final int D_DIVIDER = 0xFF2B3350;

    // Light reference palette
    private static final int L_BG_TOP = 0xFFEDE7F6;
    private static final int L_BG_BOTTOM = 0xFFF6F7FB;
    private static final int L_CARD = 0xFFFFFFFF;
    private static final int L_CARD_2 = 0xFFF7F8FC;
    private static final int L_TEXT = 0xFF1E2433;
    private static final int L_MUTED = 0xFF8A90A0;
    private static final int L_DIVIDER = 0xFFEDEFF5;

    private SettingsScreen() {}

    public static void show(Context context) {
        if (!(context instanceof Activity)) return;
        Activity activity = (Activity) context;
        try {
            boolean dark = (activity.getResources().getConfiguration().uiMode
                    & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                    == android.content.res.Configuration.UI_MODE_NIGHT_YES;
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

            FrameLayout root = new FrameLayout(activity);
            GradientDrawable bg = new GradientDrawable(
                    GradientDrawable.Orientation.TOP_BOTTOM,
                    new int[]{dark ? D_BG_TOP : L_BG_TOP, dark ? D_BG_BOTTOM : L_BG_BOTTOM});
            root.setBackground(bg);
            root.setPadding(dp(activity, 16), dp(activity, 22), dp(activity, 16), dp(activity, 16));

            ScrollView scroll = new ScrollView(activity);
            scroll.setVerticalScrollBarEnabled(false);
            scroll.setClipToPadding(false);
            LinearLayout shell = new LinearLayout(activity);
            shell.setOrientation(LinearLayout.VERTICAL);
            scroll.addView(shell, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            root.addView(scroll, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

            // Floating reference card
            LinearLayout card = new LinearLayout(activity);
            card.setOrientation(LinearLayout.VERTICAL);
            GradientDrawable cardBg = new GradientDrawable();
            cardBg.setColor(dark ? D_CARD : L_CARD);
            cardBg.setCornerRadius(dp(activity, 30));
            card.setBackground(cardBg);
            card.setPadding(dp(activity, 14), dp(activity, 14), dp(activity, 14), dp(activity, 14));

            // Header
            card.addView(header(activity, dark), wrapMatch());

            // Work section (expandable, detailed slots)
            final LinearLayout workBody = new LinearLayout(activity);
            workBody.setOrientation(LinearLayout.VERTICAL);
            workBody.setVisibility(View.GONE);

            workBody.addView(subLabel(activity, dark, "APPLICATION"), subLabelParams(activity));
            workBody.addView(row(activity, dark, android.R.drawable.ic_menu_agenda, "Application Info", "", 0xFFE97070,
                    new View.OnClickListener() {
                        public void onClick(View v) {
                            try {
                                Intent i = new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                                i.setData(android.net.Uri.parse("package:" + activity.getPackageName()));
                                activity.startActivity(i);
                            } catch (Throwable ignored) {}
                        }
                    }), rowParams(activity, true));
            workBody.addView(row(activity, dark, android.R.drawable.stat_sys_download, "Check for Updates", "NEW", 0xFF7FB2F5,
                    new View.OnClickListener() {
                        public void onClick(View v) {
                            try {
                                Class<?> gate = Class.forName("com.example.update.UpdateGate");
                                java.lang.reflect.Method check = gate.getMethod("check", Activity.class);
                                check.invoke(null, activity);
                            } catch (Throwable ignored) {}
                        }
                    }), rowParams(activity, true));
            workBody.addView(row(activity, dark, android.R.drawable.ic_menu_save, "Storage & Cache", "", 0xFF8BC9A8,
                    new View.OnClickListener() {
                        public void onClick(View v) {
                            clearCache(activity);
                            showInfo(activity, "Storage & Cache", "Temporary update files and cache have been cleared.");
                        }
                    }), rowParams(activity, false));

            workBody.addView(subLabel(activity, dark, "PERSONALIZATION"), subLabelParams(activity));
            workBody.addView(row(activity, dark, android.R.drawable.ic_menu_manage, "Customize App", "18", 0xFFB79CF0,
                    new View.OnClickListener() {
                        public void onClick(View v) { CustomizationDialog.show(activity); }
                    }), rowParams(activity, true));
            workBody.addView(row(activity, dark, android.R.drawable.ic_menu_gallery, "Theme & Colors", "", 0xFFF0A6B4,
                    new View.OnClickListener() {
                        public void onClick(View v) { CustomizationDialog.show(activity); }
                    }), rowParams(activity, true));
            workBody.addView(row(activity, dark, android.R.drawable.ic_menu_edit, "Typography & Fonts", "", 0xFFE9B25C,
                    new View.OnClickListener() {
                        public void onClick(View v) { CustomizationDialog.show(activity); }
                    }), rowParams(activity, true));
            workBody.addView(row(activity, dark, android.R.drawable.ic_media_play, "Motion & Animation", "", 0xFF7FB2F5,
                    new View.OnClickListener() {
                        public void onClick(View v) { CustomizationDialog.show(activity); }
                    }), rowParams(activity, true));
            workBody.addView(row(activity, dark, android.R.drawable.ic_menu_view, "Layout & Cards", "", 0xFF7FD3B0,
                    new View.OnClickListener() {
                        public void onClick(View v) { CustomizationDialog.show(activity); }
                    }), rowParams(activity, true));
            workBody.addView(row(activity, dark, android.R.drawable.ic_menu_slideshow, "Content Display", "", 0xFFF5C96B,
                    new View.OnClickListener() {
                        public void onClick(View v) { CustomizationDialog.show(activity); }
                    }), rowParams(activity, false));

            workBody.addView(subLabel(activity, dark, "INFORMATION"), subLabelParams(activity));
            workBody.addView(row(activity, dark, android.R.drawable.ic_menu_info_details, "About App", "", 0xFF7FD3B0,
                    new View.OnClickListener() {
                        public void onClick(View v) {
                            showInfo(activity, "About App", "Sharod Vromon — a guide to the Durga Puja pandals of Kolkata. Discover, plan and explore with a bold, slate-themed interface.");
                        }
                    }), rowParams(activity, false));
            card.addView(expandable(activity, dark, "Work", workBody, true), expandParams(activity));

            // Personal section (expandable)
            final LinearLayout personalBody = new LinearLayout(activity);
            personalBody.setOrientation(LinearLayout.VERTICAL);
            personalBody.setVisibility(View.GONE);
            personalBody.addView(row(activity, dark, android.R.drawable.ic_menu_edit, "Developer Credits", "", 0xFFE9B25C,
                    new View.OnClickListener() {
                        public void onClick(View v) {
                            showInfo(activity, "Developer Credits", "Crafted by VIDESH KARMAKAR.\n\nSharod Vromon — pandal guide, Kolkata.");
                        }
                    }), rowParams(activity, false));

            card.addView(expandable(activity, dark, "Personal", personalBody, false), expandParams(activity));

            // Done button
            TextView done = text(activity, "Done", 15, dark ? 0xFF141B33 : 0xFFFFFFFF, Typeface.BOLD);
            done.setGravity(Gravity.CENTER);
            GradientDrawable doneBg = new GradientDrawable();
            doneBg.setColor(dark ? 0xFF7E96A6 : 0xFF1C2D3E);
            doneBg.setCornerRadius(dp(activity, 18));
            done.setBackground(doneBg);
            done.setPadding(0, dp(activity, 13), 0, dp(activity, 13));
            LinearLayout.LayoutParams doneLp = wrapMatch();
            doneLp.topMargin = dp(activity, 16);
            card.addView(done, doneLp);
            final Dialog d = dialog;
            done.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { d.dismiss(); }
            });

            shell.addView(card, wrapMatch());

            dialog.setContentView(root, new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            Window w = dialog.getWindow();
            if (w != null) {
                w.setBackgroundDrawableResource(android.R.color.transparent);
                w.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                w.setDimAmount(0.55f);
            }
            dialog.show();

            // Entrance animation
            card.setAlpha(0f);
            card.setTranslationY(dp(activity, 28));
            card.setScaleX(0.94f);
            card.setScaleY(0.94f);
            card.animate().alpha(1f).translationY(0f).scaleX(1f).scaleY(1f)
                    .setDuration(420).setInterpolator(new OvershootInterpolator(1.1f)).start();
            stagger(shell, activity);
        } catch (Throwable ignored) {
            // Never take the app down from settings.
        }
    }

    private static View header(final Context ctx, boolean dark) {
        LinearLayout header = new LinearLayout(ctx);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        rounded(header, dark ? D_CARD_2 : L_CARD_2, 18, ctx);
        header.setPadding(dp(ctx, 12), dp(ctx, 10), dp(ctx, 12), dp(ctx, 10));

        // Avatar
        TextView avatar = text(ctx, "J", 16, 0xFFFFFFFF, Typeface.BOLD);
        avatar.setGravity(Gravity.CENTER);
        GradientDrawable avatarBg = new GradientDrawable();
        avatarBg.setShape(GradientDrawable.OVAL);
        avatarBg.setColor(0xFF8B9DC3);
        avatar.setBackground(avatarBg);
        LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(dp(ctx, 42), dp(ctx, 42));
        header.addView(avatar, alp);

        LinearLayout nameCol = new LinearLayout(ctx);
        nameCol.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        nlp.leftMargin = dp(ctx, 10);
        TextView name = text(ctx, "Sharod Vromon", 15, dark ? D_TEXT : L_TEXT, Typeface.BOLD);
        TextView mail = text(ctx, "sharodvromon@gmail.com", 11, dark ? D_MUTED : L_MUTED, Typeface.NORMAL);
        nameCol.addView(name);
        nameCol.addView(mail);
        header.addView(nameCol, nlp);

        ImageView chevron = new ImageView(ctx);
        chevron.setImageResource(android.R.drawable.arrow_down_float);
        header.addView(chevron, new LinearLayout.LayoutParams(dp(ctx, 16), dp(ctx, 16)));

        ImageView search = new ImageView(ctx);
        search.setImageResource(android.R.drawable.ic_menu_search);
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(dp(ctx, 22), dp(ctx, 22));
        slp.leftMargin = dp(ctx, 10);
        header.addView(search, slp);

        return header;
    }


    private static View subLabel(Context ctx, boolean dark, String label) {
        TextView t = text(ctx, label, 10, dark ? D_MUTED : L_MUTED, Typeface.BOLD);
        t.setLetterSpacing(0.16f);
        return t;
    }

    private static View sectionLabel(Context ctx, boolean dark, String label, boolean trailing) {
        TextView t = text(ctx, label, 12, dark ? D_MUTED : L_MUTED, Typeface.BOLD);
        return t;
    }

    private static View expandable(final Context ctx, final boolean dark, final String title,
                                   final LinearLayout body, boolean expandedByDefault) {
        LinearLayout box = new LinearLayout(ctx);
        box.setOrientation(LinearLayout.VERTICAL);
        rounded(box, dark ? D_CARD_2 : L_CARD_2, 22, ctx);

        LinearLayout head = new LinearLayout(ctx);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(dp(ctx, 16), dp(ctx, 13), dp(ctx, 16), dp(ctx, 13));

        TextView label = text(ctx, title, 14, dark ? D_TEXT : L_TEXT, Typeface.BOLD);
        LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        head.addView(label, llp);

        final ImageView chev = new ImageView(ctx);
        chev.setImageResource(expandedByDefault ? android.R.drawable.arrow_up_float : android.R.drawable.arrow_down_float);
        head.addView(chev, new LinearLayout.LayoutParams(dp(ctx, 14), dp(ctx, 14)));

        box.addView(head, wrapMatch());
        box.addView(body, wrapMatch());
        body.setVisibility(expandedByDefault ? View.VISIBLE : View.GONE);

        final boolean[] open = {expandedByDefault};
        head.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                open[0] = !open[0];
                if (open[0]) {
                    body.setVisibility(View.VISIBLE);
                    body.setAlpha(0f);
                    body.setTranslationY(-dp(ctx, 8));
                    body.animate().alpha(1f).translationY(0f).setDuration(280)
                            .setInterpolator(new OvershootInterpolator(1.2f)).start();
                    chev.setImageResource(android.R.drawable.arrow_up_float);
                } else {
                    body.animate().alpha(0f).translationY(-dp(ctx, 8)).setDuration(180)
                            .withEndAction(new Runnable() {
                                public void run() { body.setVisibility(View.GONE); }
                            }).start();
                    chev.setImageResource(android.R.drawable.arrow_down_float);
                }
                v.animate().scaleX(0.98f).scaleY(0.98f).setDuration(80)
                        .withEndAction(new Runnable() {
                            public void run() {
                                v.animate().scaleX(1f).scaleY(1f).setDuration(200)
                                        .setInterpolator(new OvershootInterpolator(2f)).start();
                            }
                        }).start();
            }
        });

        return box;
    }

    private static View row(Context ctx, boolean dark, int iconRes, String title, String count,
                            int iconTint, View.OnClickListener onClick) {
        LinearLayout row = new LinearLayout(ctx);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(ctx, 16), dp(ctx, 12), dp(ctx, 16), dp(ctx, 12));
        row.setBackground(ripple(dark ? 0x33FFFFFF : 0x14000000));

        ImageView icon = new ImageView(ctx);
        icon.setImageResource(iconRes);
        icon.setColorFilter(iconTint);
        row.addView(icon, new LinearLayout.LayoutParams(dp(ctx, 20), dp(ctx, 20)));

        TextView label = text(ctx, title, 14, dark ? D_TEXT : L_TEXT, Typeface.BOLD);
        LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        llp.leftMargin = dp(ctx, 14);
        row.addView(label, llp);

        if (count != null && count.length() > 0) {
            TextView c = text(ctx, count, 13, dark ? D_MUTED : L_MUTED, Typeface.BOLD);
            c.setId(android.R.id.text2);
            row.addView(c);
        }

        if (onClick != null) {
            row.setOnClickListener(onClick);
        }
        crazyRow(row, icon, row.findViewById(android.R.id.text2), ctx);
        return row;
    }


    private static void crazyRow(final View row, final View icon, final View count, final Context ctx) {
        if (AppPrefs.reduceMotion()) return;
        float speed = AppPrefs.animScale();
        if (!AppPrefs.crazyAnim()) speed = Math.min(speed, 1f);
        final long dur = Math.max(80L, Math.round(420L / speed));

        icon.setPivotX(icon.getWidth() / 2f);
        icon.setPivotY(icon.getHeight() / 2f);
        icon.animate().rotation(AppPrefs.crazyAnim() ? 360f : 0f).setDuration(dur)
                .setInterpolator(new DecelerateInterpolator(1.6f)).start();

        if (count != null) {
            count.setScaleX(0f);
            count.setScaleY(0f);
            count.animate().scaleX(1f).scaleY(1f).setStartDelay(80L)
                    .setDuration(dur).setInterpolator(new OvershootInterpolator(2.2f)).start();
        }

        row.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == MotionEvent.ACTION_DOWN) {
                    v.animate().scaleX(0.96f).scaleY(0.96f).setDuration(70).start();
                } else if (event.getAction() == MotionEvent.ACTION_UP
                        || event.getAction() == MotionEvent.ACTION_CANCEL) {
                    v.animate().scaleX(1f).scaleY(1f).setDuration(220)
                            .setInterpolator(new OvershootInterpolator(2f)).start();
                }
                return false;
            }
        });
    }

    private static void stagger(LinearLayout shell, Context ctx) {
        if (AppPrefs.reduceMotion()) return;
        final int count = shell.getChildCount();
        for (int i = 0; i < count; i++) {
            View child = shell.getChildAt(i);
            child.setAlpha(0f);
            child.setTranslationY(dp(ctx, 24));
            child.animate().alpha(1f).translationY(0f).setStartDelay(50L * i)
                    .setDuration(360).setInterpolator(new DecelerateInterpolator(1.3f)).start();
        }
    }

    private static LinearLayout.LayoutParams rowParams(Context ctx, boolean divider) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        return p;
    }


    private static LinearLayout.LayoutParams subLabelParams(Context ctx) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        p.leftMargin = dp(ctx, 18);
        p.topMargin = dp(ctx, 10);
        p.bottomMargin = dp(ctx, 4);
        return p;
    }

    private static LinearLayout.LayoutParams labelParams(Context ctx) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        p.leftMargin = dp(ctx, 8);
        p.topMargin = dp(ctx, 14);
        p.bottomMargin = dp(ctx, 8);
        return p;
    }

    private static LinearLayout.LayoutParams expandParams(Context ctx) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        p.topMargin = dp(ctx, 12);
        return p;
    }

    private static LinearLayout.LayoutParams wrapMatch() {
        return new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private static void rounded(View view, int color, int radiusDp, Context ctx) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(dp(ctx, radiusDp));
        view.setBackground(bg);
    }

    private static RippleDrawable ripple(int color) {
        return new RippleDrawable(ColorStateList.valueOf(color), null, null);
    }

    private static TextView text(Context ctx, String value, int sizeSp, int color, int style) {
        TextView t = new TextView(ctx);
        t.setText(value);
        t.setTextSize(sizeSp);
        t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif", style));
        return t;
    }



    private static void clearCache(Context ctx) {
        try {
            deleteDir(new java.io.File(ctx.getCacheDir(), "updates"));
            java.io.File[] files = ctx.getCacheDir().listFiles();
            if (files != null) {
                for (java.io.File f : files) {
                    if (f.isFile() && f.getName().endsWith(".apk")) f.delete();
                }
            }
        } catch (Throwable ignored) {}
    }

    private static void deleteDir(java.io.File dir) {
        if (dir == null || !dir.exists()) return;
        java.io.File[] children = dir.listFiles();
        if (children != null) {
            for (java.io.File child : children) {
                if (child.isDirectory()) deleteDir(child);
                else child.delete();
            }
        }
        dir.delete();
    }

    private static void showInfo(Activity activity, String title, String body) {
        try {
            new android.app.AlertDialog.Builder(activity)
                    .setTitle(title)
                    .setMessage(body)
                    .setPositiveButton("OK", null)
                    .show();
        } catch (Throwable ignored) {}
    }

    private static int dp(Context ctx, int value) {
        return Math.round(ctx.getResources().getDisplayMetrics().density * value);
    }
}
