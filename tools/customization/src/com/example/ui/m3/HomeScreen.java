package com.example.ui.m3;

import android.app.Activity;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Home: orientation, one primary action, featured pandal and quick filters. */
final class HomeScreen {

    private final Activity activity;
    private final Tokens t;
    private final Shell.Host host;

    HomeScreen(Activity activity, Tokens t, Shell.Host host) {
        this.activity = activity;
        this.t = t;
        this.host = host;
    }

    View build() {
        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setClipToPadding(false);
        LinearLayout page = M3.column(activity);
        page.setPadding(M3.dp(activity, Tokens.SPACE_XL), M3.dp(activity, 12),
                M3.dp(activity, Tokens.SPACE_XL), M3.dp(activity, 24));
        scroll.addView(page, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        page.addView(topBar());
        page.addView(headlineBlock(), M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 22, 0, 0));
        page.addView(primaryActions(), M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));
        page.addView(featured(), M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));
        page.addView(stats(), M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_LG, 0, 0));
        page.addView(quickFilters(), M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));
        page.addView(trails(), M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));

        if (!com.example.ui.settings.AppPrefs.reduceMotion()) M3.stagger(page, 20, 45);
        return scroll;
    }

    private View topBar() {
        LinearLayout row = M3.row(activity);
        FrameLayout avatar = new FrameLayout(activity);
        avatar.setBackground(M3.round(t.surfaceContainerHigh, activity, Tokens.SHAPE_MD));
        ImageView logo = new ImageView(activity);
        int logoId = M3.iconId(activity, "ic_launcher_artwork");
        if (logoId != 0) logo.setImageResource(logoId);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                M3.dp(activity, 28), M3.dp(activity, 28));
        lp.gravity = Gravity.CENTER;
        avatar.addView(logo, lp);
        row.addView(avatar, new LinearLayout.LayoutParams(
                M3.dp(activity, 44), M3.dp(activity, 44)));

        LinearLayout names = M3.column(activity);
        names.addView(M3.type(activity, "SHAROD VROMON", Tokens.LABEL_SMALL,
                t.onSurfaceVariant, android.graphics.Typeface.BOLD, 0.13f));
        names.addView(M3.type(activity, "Durga Puja Guide", Tokens.TITLE_SMALL,
                t.onSurface, android.graphics.Typeface.BOLD, -0.01f),
                M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 2, 0, 0));
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        np.leftMargin = M3.dp(activity, 12);
        row.addView(names, np);

        row.addView(iconButton("rf_search", "Search", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                host.openSearch();
            }
        }));
        row.addView(iconButton("rf_settings", "Settings", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                host.go(Shell.SETTINGS);
            }
        }), M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 4, 0, 0, 0));
        return row;
    }

    private View iconButton(String icon, String description, View.OnClickListener onClick) {
        FrameLayout button = new FrameLayout(activity);
        button.setBackground(M3.round(t.surfaceContainerHigh, activity, Tokens.SHAPE_PILL));
        button.setContentDescription(description);
        ImageView iv = M3.icon(activity, icon, 20f, t.onSurfaceVariant);
        FrameLayout.LayoutParams ip = new FrameLayout.LayoutParams(
                M3.dp(activity, 20), M3.dp(activity, 20));
        ip.gravity = Gravity.CENTER;
        button.addView(iv, ip);
        button.setOnClickListener(onClick);
        M3.press(button);
        return button;
    }

    private View headlineBlock() {
        LinearLayout col = M3.column(activity);
        TextView overline = M3.overline(activity, "Kolkata · Season 2026", t);
        col.addView(overline);
        TextView title = M3.display(activity, "Where to\nnext?", t);
        title.setLineSpacing(M3.dp(activity, -2), 1f);
        col.addView(title, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 6, 0, 0));
        col.addView(M3.body(activity,
                "Curated pandals, metro notes and must-visit picks for the season.", t),
                M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 8, 0, 0));
        return col;
    }

    private View primaryActions() {
        LinearLayout row = M3.row(activity);
        View primary = M3.button(activity, t, "Explore pandals", "rf_compass",
                M3.FILLED, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        host.go(Shell.EXPLORE);
                    }
                });
        row.addView(primary, new LinearLayout.LayoutParams(0,
                M3.dp(activity, 48), 1f));
        View secondary = M3.button(activity, t, "Routes", "rf_train",
                M3.TONAL, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        host.openTrail("ROUTES");
                    }
                });
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(0,
                M3.dp(activity, 48), 1f);
        sp.leftMargin = M3.dp(activity, Tokens.SPACE_MD);
        row.addView(secondary, sp);
        return row;
    }

    private View featured() {
        final Data.Pandal featured = Data.featured();
        LinearLayout card = M3.column(activity);
        card.setBackground(M3.round(t.primaryContainer, activity, Tokens.SHAPE_LG));
        card.setPadding(M3.dp(activity, Tokens.SPACE_XL), M3.dp(activity, Tokens.SPACE_XL),
                M3.dp(activity, Tokens.SPACE_XL), M3.dp(activity, Tokens.SPACE_XL));

        LinearLayout head = M3.row(activity);
        head.addView(M3.type(activity, "FEATURED PANDAL", Tokens.LABEL_SMALL,
                t.onPrimaryContainer, android.graphics.Typeface.BOLD, 0.14f));
        head.addView(M3.icon(activity, "rf_star", 18f, t.onPrimaryContainer),
                new LinearLayout.LayoutParams(M3.dp(activity, 18), M3.dp(activity, 18)));
        card.addView(head);

        String name = featured == null ? "Sharod Vromon" : featured.name;
        TextView title = M3.type(activity, name, Tokens.TITLE_LARGE,
                t.onPrimaryContainer, android.graphics.Typeface.BOLD, -0.015f);
        title.setMaxLines(2);
        card.addView(title, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 10, 0, 0));
        card.addView(M3.type(activity,
                featured == null ? "Kolkata" : featured.meta(), Tokens.BODY_MEDIUM,
                t.blend(t.primaryContainer, t.onPrimaryContainer, 0.14f),
                android.graphics.Typeface.NORMAL, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 4, 0, 0));
        if (featured != null && featured.toilet.length() > 0) {
            LinearLayout toilet = M3.row(activity);
            toilet.addView(M3.icon(activity, "m3_toilet", 14f, t.onPrimaryContainer),
                    new LinearLayout.LayoutParams(M3.dp(activity, 14), M3.dp(activity, 14)));
            TextView toiletLabel = M3.type(activity, "Toilets nearby", Tokens.BODY_SMALL,
                    t.blend(t.primaryContainer, t.onPrimaryContainer, 0.18f),
                    android.graphics.Typeface.NORMAL, 0f);
            LinearLayout.LayoutParams tl = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            tl.leftMargin = M3.dp(activity, 5);
            toilet.addView(toiletLabel, tl);
            toilet.setContentDescription("Nearby toilet available");
            card.addView(toilet, M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 8, 0, 0));
        }

        View action = M3.button(activity, t, "View details", null, M3.TONAL,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (featured != null) host.openPandal(featured);
                        else host.openTrail(null);
                    }
                });
        LinearLayout.LayoutParams ap = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, M3.dp(activity, 44));
        ap.topMargin = M3.dp(activity, Tokens.SPACE_XL);
        card.addView(action, ap);
        return card;
    }

    private View stats() {
        LinearLayout row = M3.row(activity);
        addStat(row, "PANDALS", String.valueOf(Data.all().size() + Data.theme().size()),
                "rf_pin", t.primary, false);
        addStat(row, "ZONES", String.valueOf(Data.zones()), "rf_layers", t.secondary, true);
        addStat(row, "MUST VISIT", String.valueOf(Data.mustVisit()), "rf_star",
                t.tertiary, true);
        return row;
    }

    private void addStat(LinearLayout row, String label, String value,
                         String icon, int accent, boolean margin) {
        LinearLayout tile = M3.column(activity);
        tile.setBackground(M3.round(t.surfaceContainerLow, activity, Tokens.SHAPE_MD));
        tile.setPadding(M3.dp(activity, 14), M3.dp(activity, 14),
                M3.dp(activity, 14), M3.dp(activity, 14));
        tile.addView(M3.icon(activity, icon, 18f, accent),
                new LinearLayout.LayoutParams(M3.dp(activity, 18), M3.dp(activity, 18)));
        TextView number = M3.type(activity, value, Tokens.TITLE_LARGE, t.onSurface,
                android.graphics.Typeface.BOLD, -0.02f);
        tile.addView(number, M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 8, 0, 0));
        tile.addView(M3.type(activity, label, Tokens.LABEL_SMALL, t.onSurfaceVariant,
                android.graphics.Typeface.BOLD, 0.12f),
                M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 2, 0, 0));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        if (margin) p.leftMargin = M3.dp(activity, Tokens.SPACE_SM);
        row.addView(tile, p);
    }

    private View quickFilters() {
        LinearLayout col = M3.column(activity);
        col.addView(M3.sectionTitle(activity, t, "Quick filters", null, null));
        LinearLayout chips = M3.row(activity);
        String[][] filters = {
                {"Must visit", "MUST_VISIT"},
                {"Near metro", "METRO_ROUTES"},
                {"Heritage", "BONEDI_BARI"},
                {"Theme", "KOLKATA_THEME_2026"}
        };
        for (int i = 0; i < filters.length; i++) {
            final String trail = filters[i][1];
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            if (i > 0) p.leftMargin = M3.dp(activity, Tokens.SPACE_SM);
            chips.addView(M3.chip(activity, t, filters[i][0], i == 0,
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            host.openTrail(trail);
                        }
                    }), p);
        }
        col.addView(chips, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_MD, 0, 0));
        return col;
    }

    private View trails() {
        LinearLayout col = M3.column(activity);
        col.addView(M3.sectionTitle(activity, t, "Popular trails", "See all",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        host.go(Shell.EXPLORE);
                    }
                }));
        LinearLayout card = M3.column(activity);
        card.setBackground(M3.round(t.surfaceContainerLow, activity, Tokens.SHAPE_MD));
        card.setPadding(M3.dp(activity, 6), M3.dp(activity, 4),
                M3.dp(activity, 6), M3.dp(activity, 4));
        String[][] rows = {
                {"North Kolkata", "Heritage lanes and classic pandals", "NORTH_KOLKATA", "rf_city"},
                {"South Kolkata", "Theme installs and big crowds", "SOUTH_KOLKATA", "rf_temple"},
                {"Metro & trains", "Plan a route by transit", "ROUTES", "rf_train"}
        };
        for (int i = 0; i < rows.length; i++) {
            card.addView(trailRow(rows[i][0], rows[i][1], rows[i][2], rows[i][3]));
            if (i < rows.length - 1) card.addView(M3.divider(activity, t, 62));
        }
        col.addView(card, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_MD, 0, 0));
        return col;
    }

    private View trailRow(String title, String subtitle, final String trail, String icon) {
        LinearLayout row = M3.row(activity);
        row.setPadding(M3.dp(activity, 10), M3.dp(activity, 12),
                M3.dp(activity, 10), M3.dp(activity, 12));
        LinearLayout tile = M3.iconTile(activity, t, icon, t.primary, 18f, 12f);
        row.addView(tile, new LinearLayout.LayoutParams(
                M3.dp(activity, 42), M3.dp(activity, 42)));
        LinearLayout texts = M3.column(activity);
        texts.addView(M3.type(activity, title, Tokens.TITLE_SMALL, t.onSurface,
                android.graphics.Typeface.BOLD, 0f));
        texts.addView(M3.type(activity, subtitle, Tokens.BODY_SMALL, t.onSurfaceVariant,
                android.graphics.Typeface.NORMAL, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 2, 0, 0));
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        tp.leftMargin = M3.dp(activity, 14);
        row.addView(texts, tp);
        row.addView(M3.icon(activity, "rf_arrow_right", 16f, t.outline),
                new LinearLayout.LayoutParams(M3.dp(activity, 16), M3.dp(activity, 16)));
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                host.openTrail(trail);
            }
        });
        M3.press(row);
        return row;
    }
}
