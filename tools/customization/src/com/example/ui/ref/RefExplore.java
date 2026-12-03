package com.example.ui.ref;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.ui.settings.AppPrefs;

import java.util.ArrayList;
import java.util.List;

/** Explore tab: category grid, pandal lists, search and detail. */
final class RefExplore {

    private static final String[][] CATEGORIES = {
            {"North Kolkata", "NORTH_KOLKATA", "rf_pin"},
            {"South Kolkata", "SOUTH_KOLKATA", "rf_layers"},
            {"Bonedi Bari", "BONEDI_BARI", "rf_temple"},
            {"Theme Pandals", "KOLKATA_THEME_2026", "rf_palette"},
            {"Kalyani Puja", "KALYANI", "rf_city"},
            {"Metro & Trains", "ROUTES", "rf_train"},
    };

    private final Activity activity;
    private final Palette p;
    private final RefShell.Host host;
    private final FrameLayout body;
    private final TextView title;
    private int depth = 0;
    private String lastTitle;
    private List<RefData.Pandal> lastList;
    private String lastTrail;

    RefExplore(Activity activity, Palette p, RefShell.Host host) {
        this.activity = activity;
        this.p = p;
        this.host = host;
        this.body = new FrameLayout(activity);
        this.title = Ref.text(activity, "Explore", 17f, p.text, true);
        title.setGravity(Gravity.CENTER);
    }

    View build() {
        LinearLayout root = Ref.column(activity);
        root.setPadding(Ref.dp(activity, 20), 0, Ref.dp(activity, 20), 0);

        LinearLayout header = Ref.row(activity);
        header.setPadding(0, Ref.dp(activity, 6), 0, Ref.dp(activity, 6));

        FrameLayout back = new FrameLayout(activity);
        ImageView backIcon = Ref.icon(activity, "rf_back", 20f, p.text);
        FrameLayout.LayoutParams iconParams = new FrameLayout.LayoutParams(
                Ref.dp(activity, 20), Ref.dp(activity, 20));
        iconParams.gravity = Gravity.CENTER;
        back.addView(backIcon, iconParams);
        back.setClickable(true);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (depth == 0) host.openHome();
                else onBack();
            }
        });
        Ref.press(back);
        header.addView(back, new LinearLayout.LayoutParams(
                Ref.dp(activity, 40), Ref.dp(activity, 44)));

        header.addView(title, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        View spacer = new View(activity);
        header.addView(spacer, new LinearLayout.LayoutParams(
                Ref.dp(activity, 40), Ref.dp(activity, 44)));

        root.addView(header, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));

        LinearLayout.LayoutParams bodyParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f);
        root.addView(body, bodyParams);
        showGrid();
        return root;
    }

    boolean onBack() {
        if (depth == 0) return false;
        if (depth == 2) {
            if (lastList != null) showList(lastTitle, lastList, lastTrail);
            else showGrid();
            return true;
        }
        showGrid();
        return true;
    }

    void showSearch() {
        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout page = Ref.column(activity);
        page.setPadding(0, Ref.dp(activity, 4), 0, Ref.dp(activity, 10));
        scroll.addView(page, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout fieldBox = Ref.row(activity);
        fieldBox.setBackground(Ref.round(p.card, activity, 16));
        Ref.outline(fieldBox, 16);
        fieldBox.setPadding(Ref.dp(activity, 14), 0, Ref.dp(activity, 10), 0);

        fieldBox.addView(Ref.icon(activity, "rf_search", 18f, p.muted),
                new LinearLayout.LayoutParams(Ref.dp(activity, 18), Ref.dp(activity, 18)));

        final EditText field = new EditText(activity);
        field.setHint("Search pandals or zones");
        field.setHintTextColor(p.faint);
        field.setTextColor(p.text);
        field.setTextSize(14f * AppPrefs.fontScale());
        field.setBackgroundColor(Color.TRANSPARENT);
        field.setSingleLine(true);
        field.setInputType(InputType.TYPE_CLASS_TEXT);
        field.setPadding(Ref.dp(activity, 10), 0, 0, 0);
        field.setMinHeight(Ref.dp(activity, 50));
        LinearLayout.LayoutParams fieldParams = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        fieldBox.addView(field, fieldParams);

        ImageView clear = Ref.icon(activity, "rf_close", 15f, p.faint);
        clear.setPadding(Ref.dp(activity, 8), Ref.dp(activity, 8),
                Ref.dp(activity, 8), Ref.dp(activity, 8));
        clear.setClickable(true);
        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                field.setText("");
            }
        });
        fieldBox.addView(clear, new LinearLayout.LayoutParams(
                Ref.dp(activity, 31), Ref.dp(activity, 31)));

        page.addView(fieldBox, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));

        final LinearLayout results = Ref.column(activity);
        page.addView(results, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 16, 0, 0));

        final Runnable refresh = new Runnable() {
            @Override
            public void run() {
                results.removeAllViews();
                renderResults(results, RefData.search(field.getText().toString()));
            }
        };
        field.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                refresh.run();
            }
        });

        setBody(scroll, "Search", 1);
        refresh.run();

        field.requestFocus();
        field.postDelayed(new Runnable() {
            @Override
            public void run() {
                try {
                    InputMethodManager imm = (InputMethodManager) activity
                            .getSystemService(Activity.INPUT_METHOD_SERVICE);
                    if (imm != null) imm.showSoftInput(field, InputMethodManager.SHOW_IMPLICIT);
                } catch (Throwable ignored) {}
            }
        }, 180);
    }

    void showTrail(String trail) {
        String title = trailTitle(trail);
        List<RefData.Pandal> list;
        if (trail == null) {
            list = new ArrayList<RefData.Pandal>();
            list.addAll(RefData.all());
            list.addAll(RefData.theme());
        } else {
            list = RefData.forTrail(trail);
        }
        showList(title, list, trail);
    }

    void showDetailRoot(RefData.Pandal pandal) {
        lastList = null;
        lastTitle = null;
        lastTrail = null;
        showDetail(pandal);
    }

    void showDetail(RefData.Pandal pandal) {
        if (pandal == null) return;
        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout page = Ref.column(activity);
        page.setPadding(0, Ref.dp(activity, 2), 0, Ref.dp(activity, 12));
        scroll.addView(page, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView zone = Ref.label(activity, pandal.meta(), 10f, p.primary);
        page.addView(zone);

        TextView name = Ref.text(activity, pandal.name, 24f, p.text, true);
        name.setLetterSpacing(-0.015f);
        page.addView(name, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 6, 0, 0));

        LinearLayout meta = Ref.row(activity);
        if (pandal.mustVisit && AppPrefs.showBadges()) {
            meta.addView(Ref.icon(activity, "rf_star", 12f, p.amber),
                    new LinearLayout.LayoutParams(Ref.dp(activity, 12), Ref.dp(activity, 12)));
            TextView must = Ref.medium(activity, "Must visit", 10.5f, p.muted);
            LinearLayout.LayoutParams mparams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            mparams.leftMargin = Ref.dp(activity, 5);
            meta.addView(must, mparams);
            View dot = new View(activity);
            dot.setBackgroundColor(p.faint);
            LinearLayout.LayoutParams dparams = new LinearLayout.LayoutParams(
                    Ref.dp(activity, 3), Ref.dp(activity, 3));
            dparams.leftMargin = Ref.dp(activity, 9);
            dparams.rightMargin = Ref.dp(activity, 9);
            meta.addView(dot, dparams);
        }
        meta.addView(Ref.medium(activity, trailTitle(pandal.trail), 10.5f, p.muted));
        page.addView(meta, Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 6, 0, 0));

        if (pandal.highlight.length() > 0) {
            LinearLayout card = Ref.column(activity);
            Ref.card(card, p, 18);
            card.setPadding(Ref.dp(activity, 16), Ref.dp(activity, 14),
                    Ref.dp(activity, 16), Ref.dp(activity, 15));
            card.addView(Ref.label(activity, "About", 9f, p.muted));
            TextView text = Ref.text(activity, pandal.highlight, 13f, p.text, false);
            text.setLineSpacing(Ref.dp(activity, 3), 1f);
            card.addView(text, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 8, 0, 0));
            page.addView(card, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 18, 0, 0));
        }

        boolean hasMetro = pandal.metro.length() > 0;
        boolean hasToilet = pandal.toilet.length() > 0;
        boolean hasFood = pandal.food.length() > 0;
        if (hasMetro || hasToilet || hasFood) {
            LinearLayout card = Ref.column(activity);
            Ref.card(card, p, 18);
            card.setPadding(Ref.dp(activity, 16), Ref.dp(activity, 6),
                    Ref.dp(activity, 16), Ref.dp(activity, 6));
            card.addView(Ref.label(activity, "Getting there", 9f, p.muted),
                    Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, 10, 0, 2));
            if (hasMetro) info(card, "rf_train", "Nearest metro", pandal.metro);
            if (hasToilet) info(card, "rf_pin", "Public toilets", pandal.toilet);
            if (hasFood) info(card, "rf_heart", "Food nearby", pandal.food);
            page.addView(card, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 12, 0, 0));
        }

        TextView open = Ref.text(activity, "Open in Maps", 13f, Color.WHITE, true);
        open.setGravity(Gravity.CENTER);
        open.setBackground(Ref.round(p.primary, activity, 16));
        open.setPadding(0, Ref.dp(activity, 15), 0, Ref.dp(activity, 15));
        open.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openMaps(pandal.mapQuery);
            }
        });
        Ref.press(open);
        page.addView(open, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 18, 0, 0));

        Ref.stagger(page, 20, 30);
        setBody(scroll, "Pandal Details", 2);
    }

    private void info(LinearLayout card, String icon, String label, String value) {
        LinearLayout row = Ref.row(activity);
        row.setPadding(0, Ref.dp(activity, 9), 0, Ref.dp(activity, 9));
        row.addView(Ref.icon(activity, icon, 16f, p.primary),
                new LinearLayout.LayoutParams(Ref.dp(activity, 16), Ref.dp(activity, 16)));
        LinearLayout texts = Ref.column(activity);
        texts.addView(Ref.label(activity, label, 8.5f, p.muted));
        TextView body = Ref.text(activity, value, 12.5f, p.text, false);
        body.setLineSpacing(Ref.dp(activity, 2), 1f);
        texts.addView(body, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 3, 0, 0));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        params.leftMargin = Ref.dp(activity, 12);
        row.addView(texts, params);
        card.addView(row);
    }

    private void showGrid() {
        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout page = Ref.column(activity);
        page.setPadding(0, Ref.dp(activity, 4), 0, Ref.dp(activity, 10));
        scroll.addView(page, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        for (int i = 0; i < CATEGORIES.length; i += 2) {
            LinearLayout row = Ref.row(activity);
            row.addView(category(CATEGORIES[i]), gridParams(i > 0));
            row.addView(category(CATEGORIES[i + 1]), gridParams(true));
            page.addView(row, Ref.lp(activity,
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, i == 0 ? 0 : 12, 0, 0));
        }

        Ref.stagger(page, 20, 35);
        setBody(scroll, "Explore", 0);
    }

    private View category(String[] data) {
        final String name = data[0];
        final String trail = data[1];
        final String icon = data[2];

        LinearLayout card = Ref.column(activity);
        card.setGravity(Gravity.CENTER);
        Ref.card(card, p, 18);
        card.setPadding(Ref.dp(activity, 10), Ref.dp(activity, 12),
                Ref.dp(activity, 10), Ref.dp(activity, 12));

        int accent = accentFor(trail);
        LinearLayout tile = Ref.iconTile(activity, p, icon, accent, 25f, 13f);
        card.addView(tile, new LinearLayout.LayoutParams(Ref.dp(activity, 48), Ref.dp(activity, 48)));

        TextView label = Ref.text(activity, name, 12.5f, p.text, true);
        label.setGravity(Gravity.CENTER);
        card.addView(label, Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 9, 0, 0));

        String count;
        if ("ROUTES".equals(trail)) {
            count = "Metro · Local";
        } else {
            count = RefData.forTrail(trail).size() + " places";
        }
        TextView subtitle = Ref.text(activity, count, 10f, p.muted, false);
        subtitle.setGravity(Gravity.CENTER);
        card.addView(subtitle, Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 3, 0, 0));

        card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ("ROUTES".equals(trail)) showRoutes();
                else showTrail(trail);
            }
        });
        Ref.press(card);
        return card;
    }

    private LinearLayout.LayoutParams gridParams(boolean leftMargin) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, Ref.dp(activity, 128), 1f);
        if (leftMargin) params.leftMargin = Ref.dp(activity, 12);
        return params;
    }

    private void showList(String listTitle, final List<RefData.Pandal> list, String trail) {
        lastTitle = listTitle;
        lastList = list;
        lastTrail = trail;

        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout page = Ref.column(activity);
        page.setPadding(0, Ref.dp(activity, 2), 0, Ref.dp(activity, 10));
        scroll.addView(page, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView count = Ref.medium(activity, list.size() + " pandals", 11f, p.muted);
        page.addView(count, Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1, 0, 0, 10));

        if (list.isEmpty()) {
            TextView empty = Ref.text(activity, "No pandals found here yet.", 13f, p.muted, false);
            empty.setGravity(Gravity.CENTER);
            page.addView(empty, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 40, 0, 0));
        } else {
            LinearLayout card = Ref.column(activity);
            Ref.card(card, p, 18);
            card.setPadding(Ref.dp(activity, 6), Ref.dp(activity, 4),
                    Ref.dp(activity, 6), Ref.dp(activity, 4));
            for (int i = 0; i < list.size(); i++) {
                card.addView(pandalRow(list.get(i)));
                if (i < list.size() - 1) {
                    View divider = new View(activity);
                    divider.setBackgroundColor(p.divider);
                    card.addView(divider, Ref.lp(activity,
                            LinearLayout.LayoutParams.MATCH_PARENT, Ref.dp(activity, 1), 62, 0, 0, 0));
                }
            }
            page.addView(card, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));
        }

        setBody(scroll, listTitle, 1);
        Ref.enter(scroll, 10);
    }

    private View pandalRow(final RefData.Pandal pandal) {
        LinearLayout row = Ref.row(activity);
        row.setPadding(Ref.dp(activity, 10), Ref.dp(activity, 10),
                Ref.dp(activity, 10), Ref.dp(activity, 10));

        int accent = pandal.mustVisit ? p.amber : p.primary;
        LinearLayout tile = Ref.iconTile(activity, p, pandal.mustVisit ? "rf_star" : "rf_pin",
                accent, 16f, 12f);
        row.addView(tile, new LinearLayout.LayoutParams(Ref.dp(activity, 40), Ref.dp(activity, 40)));

        LinearLayout texts = Ref.column(activity);
        TextView name = Ref.text(activity, pandal.name, 13.5f, p.text, true);
        name.setMaxLines(1);
        name.setEllipsize(android.text.TextUtils.TruncateAt.END);
        texts.addView(name);
        TextView zone = Ref.text(activity, pandal.meta(), 10.5f, p.muted, false);
        texts.addView(zone, Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 3, 0, 0));
        LinearLayout.LayoutParams textParams = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        textParams.leftMargin = Ref.dp(activity, 12);
        row.addView(texts, textParams);

        row.addView(Ref.icon(activity, "rf_arrow_right", 14f, p.faint),
                new LinearLayout.LayoutParams(Ref.dp(activity, 14), Ref.dp(activity, 14)));

        row.setBackground(new RippleDrawable(ColorStateList.valueOf(p.ripple), null, null));
        row.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDetail(pandal);
            }
        });
        Ref.press(row);
        return row;
    }

    private void showRoutes() {
        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout page = Ref.column(activity);
        page.setPadding(0, Ref.dp(activity, 2), 0, Ref.dp(activity, 10));
        scroll.addView(page, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        List<RefData.Route> metro = RefData.metro();
        if (!metro.isEmpty()) {
            page.addView(Ref.label(activity, "Metro", 9f, p.muted),
                    Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 1, 0, 0, 8));
            LinearLayout card = routeCard(metro, "rf_train", p.primary);
            page.addView(card, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));
        }

        List<RefData.Route> trains = RefData.trains();
        if (!trains.isEmpty()) {
            page.addView(Ref.label(activity, "Local trains", 9f, p.muted),
                    Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 1, 18, 0, 8));
            LinearLayout card = routeCard(trains, "rf_train", p.blue);
            page.addView(card, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));
        }

        if (metro.isEmpty() && trains.isEmpty()) {
            TextView empty = Ref.text(activity, "Route information is unavailable.", 13f, p.muted, false);
            empty.setGravity(Gravity.CENTER);
            page.addView(empty, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 40, 0, 0));
        }

        setBody(scroll, "Metro & Trains", 1);
        Ref.enter(scroll, 10);
    }

    private LinearLayout routeCard(List<RefData.Route> routes, String icon, int accent) {
        LinearLayout card = Ref.column(activity);
        Ref.card(card, p, 18);
        card.setPadding(Ref.dp(activity, 6), Ref.dp(activity, 4),
                Ref.dp(activity, 6), Ref.dp(activity, 4));
        for (int i = 0; i < routes.size(); i++) {
            RefData.Route route = routes.get(i);
            LinearLayout row = Ref.row(activity);
            row.setPadding(Ref.dp(activity, 10), Ref.dp(activity, 10),
                    Ref.dp(activity, 10), Ref.dp(activity, 10));
            row.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            LinearLayout tile = Ref.iconTile(activity, p, icon, accent, 16f, 12f);
            row.addView(tile, new LinearLayout.LayoutParams(Ref.dp(activity, 40), Ref.dp(activity, 40)));

            LinearLayout texts = Ref.column(activity);
            texts.addView(Ref.text(activity, route.title, 13f, p.text, true));
            if (route.subtitle.length() > 0) {
                texts.addView(Ref.text(activity, route.subtitle, 10.5f, p.muted, false),
                        Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 3, 0, 0));
            }
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            params.leftMargin = Ref.dp(activity, 12);
            row.addView(texts, params);

            if (route.count.length() > 0) {
                row.addView(Ref.text(activity, route.count, 10f, p.faint, false));
            }
            card.addView(row);

            if (i < routes.size() - 1) {
                View divider = new View(activity);
                divider.setBackgroundColor(p.divider);
                card.addView(divider, Ref.lp(activity,
                        LinearLayout.LayoutParams.MATCH_PARENT, Ref.dp(activity, 1), 62, 0, 0, 0));
            }
        }
        return card;
    }

    private void setBody(View view, String heading, int newDepth) {
        try {
            InputMethodManager imm = (InputMethodManager) activity
                    .getSystemService(Activity.INPUT_METHOD_SERVICE);
            View focus = activity.getCurrentFocus();
            if (imm != null && focus != null) {
                imm.hideSoftInputFromWindow(focus.getWindowToken(), 0);
            }
        } catch (Throwable ignored) {}
        body.removeAllViews();
        body.addView(view, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        title.setText(heading);
        depth = newDepth;
        if (!AppPrefs.reduceMotion()) {
            view.setAlpha(0f);
            view.setTranslationY(Ref.dp(activity, 6));
            view.animate().alpha(1f).translationY(0f)
                    .setDuration(AppPrefs.scaledDuration(180)).start();
        }
    }

    private void renderResults(LinearLayout results, List<RefData.Pandal> list) {
        if (list.isEmpty()) {
            TextView empty = Ref.text(activity, "No matches. Try another name or zone.",
                    13f, p.muted, false);
            empty.setGravity(Gravity.CENTER);
            results.addView(empty, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, 30, 0, 0));
            return;
        }
        int limit = Math.min(list.size(), 40);
        LinearLayout card = Ref.column(activity);
        Ref.card(card, p, 18);
        card.setPadding(Ref.dp(activity, 6), Ref.dp(activity, 4),
                Ref.dp(activity, 6), Ref.dp(activity, 4));
        for (int i = 0; i < limit; i++) {
            card.addView(pandalRow(list.get(i)));
            if (i < limit - 1) {
                View divider = new View(activity);
                divider.setBackgroundColor(p.divider);
                card.addView(divider, Ref.lp(activity,
                        LinearLayout.LayoutParams.MATCH_PARENT, Ref.dp(activity, 1), 62, 0, 0, 0));
            }
        }
        results.addView(card, Ref.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));
        if (list.size() > limit) {
            results.addView(Ref.text(activity,
                    "Showing " + limit + " of " + list.size() + " results", 10.5f, p.faint, false),
                    Ref.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 4, 10, 0, 0));
        }
    }

    private void openMaps(String query) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("geo:0,0?q=" + Uri.encode(query)));
            activity.startActivity(intent);
        } catch (Throwable ignored) {
            try {
                activity.startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode(query))));
            } catch (Throwable error) {
                Toast.makeText(activity, "No maps app available", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private int accentFor(String trail) {
        if ("NORTH_KOLKATA".equals(trail)) return p.primary;
        if ("SOUTH_KOLKATA".equals(trail)) return p.blue;
        if ("BONEDI_BARI".equals(trail)) return p.teal;
        if ("KOLKATA_THEME_2026".equals(trail)) return p.violet;
        if ("KALYANI".equals(trail)) return p.amber;
        return p.rose;
    }

    private String trailTitle(String trail) {
        if (trail == null) return "All Pandals";
        if ("NORTH_KOLKATA".equals(trail)) return "North Kolkata";
        if ("SOUTH_KOLKATA".equals(trail)) return "South Kolkata";
        if ("BONEDI_BARI".equals(trail)) return "Bonedi Bari";
        if ("KALYANI".equals(trail)) return "Kalyani Puja";
        if ("KOLKATA_THEME_2026".equals(trail)) return "Theme Pandals";
        if ("METRO_ROUTES".equals(trail)) return "Near Metro";
        if ("LOCAL_TRAINS".equals(trail)) return "Local Trains";
        return "Pandals";
    }
}
