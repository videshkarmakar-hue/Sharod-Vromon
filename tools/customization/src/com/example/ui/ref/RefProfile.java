package com.example.ui.ref;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Profile tab: identity, catalogue totals and the about rows. */
final class RefProfile {

    private final Activity activity;
    private final Palette p;
    private final RefShell.Host host;

    RefProfile(Activity activity, Palette p, RefShell.Host host) {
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

        TextView title = Ref.text(activity, "Profile", 26f, p.text, true);
        title.setLetterSpacing(-0.02f);
        page.addView(title);

        page.addView(identityCard(), Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 18, 0, 0));

        LinearLayout stats = Ref.row(activity);
        addStat(stats, "Pandals", String.valueOf(RefData.all().size() + RefData.theme().size()), false);
        addStat(stats, "Zones", String.valueOf(RefData.zones()), true);
        addStat(stats, "Must Visit", String.valueOf(RefData.mustVisit()), true);
        page.addView(stats, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 14, 0, 0));

        page.addView(Ref.label(activity, "About", 9f, p.muted),
                Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 1, 24, 0, 8));

        LinearLayout card = Ref.column(activity);
        Ref.card(card, p, 18);
        card.setPadding(Ref.dp(activity, 6), Ref.dp(activity, 4),
                Ref.dp(activity, 6), Ref.dp(activity, 4));
        card.addView(row("rf_pencil", p.amber, "Developer Credits", "View",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        RefCredits.show(activity);
                    }
                }));
        card.addView(divider());
        card.addView(row("rf_info", p.teal, "About App", "",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        show("About App", "Sharod Vromon is an independent guide to the Durga Puja "
                                + "pandals of Kolkata — built to help you plan a route, discover "
                                + "heritage houses and find the season's must-visit installations.");
                    }
                }));
        card.addView(divider());
        card.addView(row("rf_download", p.blue, "Check for Updates", versionName(),
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try {
                            Class<?> gate = Class.forName("com.example.update.UpdateGate");
                            gate.getMethod("checkNow", Activity.class).invoke(null, activity);
                        } catch (Throwable ignored) {
                            show("Check for Updates", "Update check is unavailable right now.");
                        }
                    }
                }));
        card.addView(divider());
        card.addView(row("rf_external", p.violet, "Open Full Guide", "",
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
        page.addView(card, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));

        TextView copy = Ref.text(activity, "© 2026 Videsh Karmakar. All rights reserved.",
                10f, p.faint, false);
        copy.setGravity(Gravity.CENTER);
        page.addView(copy, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 26, 0, 8));

        Ref.stagger(page, 20, 35);
        return scroll;
    }

    private View identityCard() {
        LinearLayout card = Ref.column(activity);
        card.setGravity(Gravity.CENTER);
        Ref.card(card, p, 20);
        card.setPadding(Ref.dp(activity, 18), Ref.dp(activity, 20),
                Ref.dp(activity, 18), Ref.dp(activity, 20));

        FrameLayout avatar = new FrameLayout(activity);
        avatar.setBackground(Ref.round(p.primarySoft, activity, 24));
        ImageView logo = new ImageView(activity);
        int logoId = Ref.iconId(activity, "ic_launcher_artwork");
        if (logoId != 0) logo.setImageResource(logoId);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams logoParams = new FrameLayout.LayoutParams(
                Ref.dp(activity, 66), Ref.dp(activity, 66));
        logoParams.gravity = Gravity.CENTER;
        avatar.addView(logo, logoParams);
        card.addView(avatar, new LinearLayout.LayoutParams(
                Ref.dp(activity, 88), Ref.dp(activity, 88)));

        TextView name = Ref.text(activity, "Sharod Vromon", 20f, p.text, true);
        name.setGravity(Gravity.CENTER);
        card.addView(name, Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 12, 0, 0));

        TextView sub = Ref.text(activity, "Kolkata Durga Puja Guide", 11.5f, p.muted, false);
        sub.setGravity(Gravity.CENTER);
        card.addView(sub, Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 4, 0, 0));

        TextView credit = Ref.medium(activity, "© Crafted by VIDESH KARMAKAR", 10.5f, p.primary);
        credit.setGravity(Gravity.CENTER);
        card.addView(credit, Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 12, 0, 0));

        card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                RefCredits.show(activity);
            }
        });
        Ref.press(card);
        return card;
    }

    private void addStat(LinearLayout row, String label, String value, boolean margin) {
        LinearLayout card = Ref.column(activity);
        card.setGravity(Gravity.CENTER);
        Ref.card(card, p, 16);
        card.setPadding(0, Ref.dp(activity, 12), 0, Ref.dp(activity, 12));
        card.addView(Ref.text(activity, value, 17f, p.text, true));
        card.addView(Ref.label(activity, label, 8f, p.muted),
                Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 5, 0, 0));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0,
                Ref.dp(activity, 70), 1f);
        if (margin) params.leftMargin = Ref.dp(activity, 9);
        row.addView(card, params);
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
            row.addView(Ref.text(activity, trailing, 10.5f, p.muted, false),
                    Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 6, 0));
        }
        row.addView(Ref.icon(activity, "rf_arrow_right", 13f, p.faint),
                new LinearLayout.LayoutParams(Ref.dp(activity, 13), Ref.dp(activity, 13)));

        row.setBackground(new RippleDrawable(ColorStateList.valueOf(p.ripple), null, null));
        row.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
        row.setOnClickListener(onClick);
        Ref.press(row);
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
