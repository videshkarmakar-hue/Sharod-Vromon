package com.example.ui.ref;

import android.content.Context;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.example.ui.settings.AppPrefs;

import java.util.List;

/** Home tab: greeting, featured card, guide stats and the puja day strip. */
final class RefHome {

    private final Context context;
    private final Palette p;
    private final RefShell.Host host;

    RefHome(Context context, Palette p, RefShell.Host host) {
        this.context = context;
        this.p = p;
        this.host = host;
    }

    View build() {
        ScrollView scroll = new ScrollView(context);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setClipToPadding(false);

        LinearLayout page = Ref.column(context);
        page.setPadding(Ref.dp(context, 20), Ref.dp(context, 10),
                Ref.dp(context, 20), Ref.dp(context, 10));
        scroll.addView(page, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        page.addView(header(), Ref.lp(context, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));
        page.addView(hero(), Ref.lp(context, LinearLayout.LayoutParams.MATCH_PARENT,
                Ref.dp(context, 174), 0, 16, 0, 0));

        LinearLayout statsSection = Ref.column(context);
        Ref.sectionHeader(statsSection, context, p, "Today's Guide", "Details",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        host.openTrail(null);
                    }
                });
        statsSection.addView(stats(), Ref.lp(context, LinearLayout.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT, 0, 11, 0, 0));
        page.addView(statsSection, Ref.lp(context, LinearLayout.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT, 0, 25, 0, 0));

        LinearLayout daysSection = Ref.column(context);
        Ref.sectionHeader(daysSection, context, p, "Puja Days", "Details",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        host.openTrail(null);
                    }
                });
        daysSection.addView(dayStrip(), Ref.lp(context, LinearLayout.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT, 0, 11, 0, 0));
        page.addView(daysSection, Ref.lp(context, LinearLayout.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT, 0, 25, 0, 0));

        Ref.stagger(page, 30, 40);
        return scroll;
    }

    private View header() {
        LinearLayout row = Ref.row(context);
        LinearLayout titles = Ref.column(context);
        titles.addView(Ref.text(context, "Hello, Explorer", 12f, p.muted, false));
        TextView title = Ref.text(context, "Find A Pandal", 26f, p.text, true);
        title.setLetterSpacing(-0.02f);
        titles.addView(title, Ref.lp(context, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 5, 0, 0));
        row.addView(titles, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        FrameLayout searchTarget = new FrameLayout(context);
        ImageView search = Ref.icon(context, "rf_search", 22f, p.text);
        FrameLayout.LayoutParams iconParams = new FrameLayout.LayoutParams(
                Ref.dp(context, 22), Ref.dp(context, 22));
        iconParams.gravity = Gravity.CENTER;
        searchTarget.addView(search, iconParams);
        searchTarget.setClickable(true);
        searchTarget.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                host.openSearch();
            }
        });
        Ref.press(searchTarget);
        row.addView(searchTarget, new LinearLayout.LayoutParams(
                Ref.dp(context, 44), Ref.dp(context, 44)));
        return row;
    }

    private View hero() {
        final RefData.Pandal featured = RefData.featured();

        FrameLayout card = new FrameLayout(context);
        card.setBackground(Ref.round(p.primary, context, 20));
        Ref.outline(card, 20);
        card.setClickable(true);
        if (featured != null) {
            card.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    host.openPandal(featured);
                }
            });
            Ref.press(card);
        }

        if (AppPrefs.showImages()) {
            FrameLayout tile = new FrameLayout(context);
            tile.setBackground(Ref.round(Color.WHITE, context, 17));
            ImageView art = new ImageView(context);
            int artId = Ref.iconId(context, "ic_launcher_artwork");
            if (artId != 0) art.setImageResource(artId);
            art.setScaleType(ImageView.ScaleType.FIT_CENTER);
            FrameLayout.LayoutParams artParams = new FrameLayout.LayoutParams(
                    Ref.dp(context, 86), Ref.dp(context, 86));
            artParams.gravity = Gravity.CENTER;
            tile.addView(art, artParams);
            FrameLayout.LayoutParams tileParams = new FrameLayout.LayoutParams(
                    Ref.dp(context, 104), Ref.dp(context, 104));
            tileParams.gravity = Gravity.LEFT | Gravity.CENTER_VERTICAL;
            tileParams.leftMargin = Ref.dp(context, 16);
            card.addView(tile, tileParams);
        }

        LinearLayout copy = Ref.column(context);
        copy.setGravity(Gravity.CENTER_VERTICAL);

        TextView eyebrow = Ref.label(context, "Featured Pandal", 8.5f, 0xCCFFFFFF);
        copy.addView(eyebrow);

        String name = featured == null ? "Sharod Vromon" : featured.name;
        TextView title = Ref.text(context, name, 19f, Color.WHITE, true);
        title.setMaxLines(2);
        title.setEllipsize(android.text.TextUtils.TruncateAt.END);
        copy.addView(title, Ref.lp(context, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 6, 0, 0));

        LinearLayout meta = Ref.row(context);
        meta.addView(Ref.icon(context, "rf_pin", 11f, 0xCCFFFFFF),
                new LinearLayout.LayoutParams(Ref.dp(context, 12), Ref.dp(context, 12)));
        TextView where = Ref.text(context,
                featured == null ? "Kolkata" : featured.meta(), 10f, 0xD9FFFFFF, false);
        LinearLayout.LayoutParams whereParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        whereParams.leftMargin = Ref.dp(context, 5);
        meta.addView(where, whereParams);
        copy.addView(meta, Ref.lp(context, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 5, 0, 0));

        TextView action = Ref.text(context, "View Details", 10f, p.primary, true);
        action.setGravity(Gravity.CENTER);
        action.setBackground(Ref.round(Color.WHITE, context, 99));
        action.setPadding(Ref.dp(context, 13), Ref.dp(context, 6),
                Ref.dp(context, 13), Ref.dp(context, 6));
        copy.addView(action, Ref.lp(context, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 11, 0, 0));

        FrameLayout.LayoutParams copyParams = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT);
        copyParams.gravity = Gravity.LEFT | Gravity.CENTER_VERTICAL;
        copyParams.leftMargin = Ref.dp(context, AppPrefs.showImages() ? 132 : 18);
        copyParams.rightMargin = Ref.dp(context, 16);
        card.addView(copy, copyParams);
        return card;
    }

    private View stats() {
        LinearLayout row = Ref.row(context);
        row.setWeightSum(3f);

        int pandals = RefData.all().size() + RefData.theme().size();
        addStat(row, "rf_pin", "Pandals", String.valueOf(pandals), p.primary, false);
        addStat(row, "rf_layers", "Zones", String.valueOf(RefData.zones()), p.blue, true);
        addStat(row, "rf_star", "Must Visit", String.valueOf(RefData.mustVisit()), p.amber, true);
        return row;
    }

    private void addStat(LinearLayout row, String icon, String label, String value,
                         int accent, boolean leftMargin) {
        LinearLayout card = Ref.column(context);
        Ref.card(card, p, 16);
        card.setPadding(Ref.dp(context, 12), Ref.dp(context, 11),
                Ref.dp(context, 12), Ref.dp(context, 11));

        LinearLayout top = Ref.row(context);
        top.addView(Ref.icon(context, icon, 14f, accent),
                new LinearLayout.LayoutParams(Ref.dp(context, 14), Ref.dp(context, 14)));
        TextView name = Ref.label(context, label, 8f, p.muted);
        LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        nameParams.leftMargin = Ref.dp(context, 5);
        top.addView(name, nameParams);
        card.addView(top);

        TextView amount = Ref.text(context, value, 17f, p.text, true);
        card.addView(amount, Ref.lp(context, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 7, 0, 0));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0,
                Ref.dp(context, 76), 1f);
        if (leftMargin) params.leftMargin = Ref.dp(context, 9);
        row.addView(card, params);
    }

    private View dayStrip() {
        LinearLayout row = Ref.row(context);
        String[] tithi = {"SAPTAMI", "ASHTAMI", "NAVAMI", "DASHAMI"};
        String[] dates = {"17", "18", "19", "20"};

        for (int i = 0; i < 4; i++) {
            boolean peak = i == 1;
            LinearLayout tile = Ref.column(context);
            tile.setGravity(Gravity.CENTER);
            if (peak) {
                tile.setBackground(Ref.round(p.primary, context, 16));
                Ref.outline(tile, 16);
            } else {
                Ref.card(tile, p, 16);
            }
            tile.setPadding(0, Ref.dp(context, 12), 0, Ref.dp(context, 12));

            TextView name = Ref.label(context, tithi[i], 8f,
                    peak ? 0xCCFFFFFF : p.muted);
            name.setLetterSpacing(0.06f);
            tile.addView(name);
            TextView number = Ref.text(context, dates[i], 18f,
                    peak ? Color.WHITE : p.text, true);
            tile.addView(number, Ref.lp(context, LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 6, 0, 0));

            final int index = i;
            tile.setClickable(true);
            tile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    host.openTrail(null);
                }
            });
            Ref.press(tile);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0,
                    Ref.dp(context, 74), 1f);
            if (index > 0) params.leftMargin = Ref.dp(context, 8);
            row.addView(tile, params);
        }
        return row;
    }

    private LinearLayout.LayoutParams weight() {
        return new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
    }
}
