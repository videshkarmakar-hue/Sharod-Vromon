package com.example.ui.m3;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.List;

/** Trips: the user's visited pandals, with an honest empty state. */
final class TripsScreen {

    private final Activity activity;
    private final Tokens t;
    private final Shell.Host host;

    TripsScreen(Activity activity, Tokens t, Shell.Host host) {
        this.activity = activity;
        this.t = t;
        this.host = host;
    }

    View build() {
        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setClipToPadding(false);
        LinearLayout page = M3.column(activity);
        page.setPadding(M3.dp(activity, Tokens.SPACE_XL), 6,
                M3.dp(activity, Tokens.SPACE_XL), M3.dp(activity, 24));
        scroll.addView(page, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        page.addView(content());
        return scroll;
    }

    void refresh() {
        // The shell recreates this tab when it is next selected; nothing to hold here.
    }

    private View content() {
        final List<Data.Pandal> visited = Visits.all(activity);
        LinearLayout page = M3.column(activity);

        page.addView(M3.type(activity, "YOUR JOURNEY", Tokens.LABEL_SMALL,
                t.primary, android.graphics.Typeface.BOLD, 0.14f));
        TextView title = M3.type(activity, "Every pandal\nyou've seen.", Tokens.DISPLAY,
                t.onSurface, android.graphics.Typeface.BOLD, -0.025f);
        title.setLineSpacing(M3.dp(activity, -2), 1f);
        page.addView(title, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 8, 0, 0));

        LinearLayout hero = M3.column(activity);
        hero.setBackground(M3.round(t.secondaryContainer, activity, Tokens.SHAPE_LG));
        hero.setPadding(M3.dp(activity, Tokens.SPACE_XL), M3.dp(activity, Tokens.SPACE_XL),
                M3.dp(activity, Tokens.SPACE_XL), M3.dp(activity, Tokens.SPACE_XL));
        TextView count = M3.type(activity, String.valueOf(visited.size()), 44f,
                t.onSecondaryContainer, android.graphics.Typeface.BOLD, -0.03f);
        hero.addView(count);
        hero.addView(M3.type(activity, visited.size() == 1 ? "pandal visited" : "pandals visited",
                Tokens.TITLE_SMALL, t.onSecondaryContainer,
                android.graphics.Typeface.NORMAL, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 2, 0, 0));
        page.addView(hero, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));

        if (visited.isEmpty()) {
            LinearLayout empty = M3.column(activity);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(M3.dp(activity, 16), M3.dp(activity, 34),
                    M3.dp(activity, 16), M3.dp(activity, 34));
            empty.addView(M3.icon(activity, "rf_pin", 32f, t.outline),
                    new LinearLayout.LayoutParams(M3.dp(activity, 32), M3.dp(activity, 32)));
            empty.addView(M3.type(activity, "No visits yet", Tokens.TITLE_MEDIUM,
                    t.onSurface, android.graphics.Typeface.BOLD, 0f),
                    M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_MD, 0, 0));
            empty.addView(M3.type(activity,
                    "Open any pandal and tap \"Mark as visited\" to build your trail.",
                    Tokens.BODY_MEDIUM, t.onSurfaceVariant,
                    android.graphics.Typeface.NORMAL, 0f),
                    M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, 6, 0, 0));
            empty.addView(M3.button(activity, t, "Browse pandals", "rf_compass",
                    M3.FILLED, new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            host.go(Shell.EXPLORE);
                        }
                    }), M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                    M3.dp(activity, 48), 0, Tokens.SPACE_XL, 0, 0));
            page.addView(empty);
            return page;
        }

        page.addView(M3.sectionTitle(activity, t, "Visited pandals", null, null),
                M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0,
                        Tokens.SPACE_SM));
        LinearLayout card = M3.column(activity);
        card.setBackground(M3.round(t.surfaceContainerLow, activity, Tokens.SHAPE_MD));
        card.setPadding(M3.dp(activity, 4), M3.dp(activity, 2),
                M3.dp(activity, 4), M3.dp(activity, 2));
        int limit = Math.min(visited.size(), 80);
        for (int i = 0; i < limit; i++) {
            final Data.Pandal pandal = visited.get(i);
            LinearLayout row = M3.row(activity);
            row.setPadding(M3.dp(activity, 10), M3.dp(activity, 12),
                    M3.dp(activity, 10), M3.dp(activity, 12));
            LinearLayout tile = M3.iconTile(activity, t, "rf_check", t.visited, 17f, 12f);
            row.addView(tile, new LinearLayout.LayoutParams(
                    M3.dp(activity, 42), M3.dp(activity, 42)));
            LinearLayout texts = M3.column(activity);
            texts.addView(M3.type(activity, pandal.name, Tokens.TITLE_SMALL,
                    t.onSurface, android.graphics.Typeface.BOLD, 0f));
            texts.addView(M3.type(activity, pandal.meta(), Tokens.BODY_SMALL,
                    t.onSurfaceVariant, android.graphics.Typeface.NORMAL, 0f),
                    M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, 2, 0, 0));
            LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            tp.leftMargin = M3.dp(activity, 14);
            row.addView(texts, tp);
            if (pandal.toilet.length() > 0) {
                android.widget.ImageView toilet = M3.icon(activity, "m3_toilet", 15f, t.secondary);
                toilet.setContentDescription("Nearby toilet");
                LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(
                        M3.dp(activity, 15), M3.dp(activity, 15));
                ip.leftMargin = M3.dp(activity, Tokens.SPACE_SM);
                row.addView(toilet, ip);
            }
            row.addView(M3.icon(activity, "rf_arrow_right", 16f, t.outline),
                    new LinearLayout.LayoutParams(M3.dp(activity, 16), M3.dp(activity, 16)));
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    host.openPandal(pandal);
                }
            });
            M3.press(row);
            card.addView(row);
            if (i < limit - 1) card.addView(M3.divider(activity, t, 64));
        }
        page.addView(card);

        View clear = M3.button(activity, t, "Clear visited", "rf_close",
                M3.TEXT, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        new AlertDialog.Builder(activity)
                                .setTitle("Clear visited pandals?")
                                .setMessage("This removes your visited marks. It cannot be undone.")
                                .setNegativeButton("Cancel", null)
                                .setPositiveButton("Clear", new android.content.DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(android.content.DialogInterface d, int which) {
                                        Visits.clear(activity);
                                        host.refreshTrips();
                                    }
                                })
                                .show();
                    }
                });
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, M3.dp(activity, 48));
        cp.topMargin = M3.dp(activity, Tokens.SPACE_XL);
        page.addView(clear, cp);
        return page;
    }
}
