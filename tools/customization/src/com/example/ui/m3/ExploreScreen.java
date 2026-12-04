package com.example.ui.m3;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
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
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.ui.settings.AppPrefs;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/** Explore: scan by trail, search, open detail and mark visited. */
final class ExploreScreen {

    private static final String[][] FILTERS = {
            {"All", null, "rf_grid"},
            {"North", "NORTH_KOLKATA", "rf_city"},
            {"South", "SOUTH_KOLKATA", "rf_temple"},
            {"Bonedi Bari", "BONEDI_BARI", "rf_layers"},
            {"Metro", "METRO_ROUTES", "rf_train"},
            {"Train", "TRAIN_ROUTES", "rf_train"},
            {"Visited", "VISITED", "rf_check"},
            {"Toilets", "TOILETS", "m3_toilet"}
    };

    private final Activity activity;
    private final Tokens t;
    private final Shell.Host host;
    private final FrameLayout root;
    private final FrameLayout body;
    private final View fab;
    private final TextView heading;
    private final LinearLayout filterStrip;
    private int depth = 0;
    private String trail = null;

    ExploreScreen(Activity activity, Tokens t, Shell.Host host) {
        this.activity = activity;
        this.t = t;
        this.host = host;
        this.root = new FrameLayout(activity);
        this.body = new FrameLayout(activity);
        this.heading = M3.type(activity, "Explore", Tokens.TITLE_LARGE, t.onSurface,
                android.graphics.Typeface.BOLD, -0.02f);
        this.filterStrip = M3.row(activity);
        this.fab = M3.fab(activity, t, "m3_shuffle", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showRandom();
            }
        });
    }

    View build() {
        LinearLayout page = M3.column(activity);
        page.setPadding(M3.dp(activity, Tokens.SPACE_XL), 6,
                M3.dp(activity, Tokens.SPACE_XL), M3.dp(activity, 24));
        root.addView(page, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        LinearLayout top = M3.row(activity);
        top.addView(heading, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        FrameLayout search = new FrameLayout(activity);
        search.setBackground(M3.round(t.surfaceContainerHigh, activity, Tokens.SHAPE_PILL));
        search.setContentDescription("Search");
        ImageView searchIcon = M3.icon(activity, "rf_search", 20f, t.onSurfaceVariant);
        FrameLayout.LayoutParams sip = new FrameLayout.LayoutParams(
                M3.dp(activity, 20), M3.dp(activity, 20));
        sip.gravity = Gravity.CENTER;
        search.addView(searchIcon, sip);
        search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSearch();
            }
        });
        M3.press(search);
        top.addView(search, new LinearLayout.LayoutParams(
                M3.dp(activity, 44), M3.dp(activity, 44)));

        FrameLayout gear = new FrameLayout(activity);
        gear.setBackground(M3.round(t.surfaceContainerHigh, activity, Tokens.SHAPE_PILL));
        gear.setContentDescription("Settings");
        ImageView gearIcon = M3.icon(activity, "rf_settings", 20f, t.onSurfaceVariant);
        FrameLayout.LayoutParams gip = new FrameLayout.LayoutParams(
                M3.dp(activity, 20), M3.dp(activity, 20));
        gip.gravity = Gravity.CENTER;
        gear.addView(gearIcon, gip);
        gear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                host.go(Shell.SETTINGS);
            }
        });
        M3.press(gear);
        LinearLayout.LayoutParams gp = new LinearLayout.LayoutParams(
                M3.dp(activity, 44), M3.dp(activity, 44));
        gp.leftMargin = M3.dp(activity, Tokens.SPACE_SM);
        top.addView(gear, gp);
        page.addView(top);

        LinearLayout labelRow = M3.row(activity);
        labelRow.setGravity(Gravity.CENTER_VERTICAL);
        labelRow.addView(M3.type(activity, "BROWSE BY " + allPandals().size() + " PANDALS",
                        Tokens.LABEL_SMALL, t.onSurfaceVariant,
                        android.graphics.Typeface.BOLD, 0.14f),
                new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        labelRow.addView(M3.type(activity, "Swipe", Tokens.LABEL_SMALL, t.outline,
                android.graphics.Typeface.NORMAL, 0.04f));
        page.addView(labelRow, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 2, Tokens.SPACE_XL, 2, 8));

        HorizontalScrollView filters = new HorizontalScrollView(activity);
        filters.setHorizontalScrollBarEnabled(false);
        filters.setClipToPadding(false);
        filters.setPadding(0, 0, M3.dp(activity, Tokens.SPACE_XL), 0);
        filterStrip.setPadding(0, 0, 0, 0);
        buildFilters();
        filters.addView(filterStrip);
        page.addView(filters, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, Tokens.SPACE_LG));

        page.addView(body, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        FrameLayout.LayoutParams fp = new FrameLayout.LayoutParams(
                M3.dp(activity, 56), M3.dp(activity, 56));
        fp.gravity = Gravity.BOTTOM | Gravity.RIGHT;
        fp.rightMargin = M3.dp(activity, 4);
        fp.bottomMargin = M3.dp(activity, Tokens.SPACE_XL);
        root.addView(fab, fp);

        showList(null);
        return root;
    }

    /** Rebuilds the filter slot so the selected category is unmistakable. */
    private void buildFilters() {
        filterStrip.removeAllViews();
        int active = selectedIndex();
        for (int i = 0; i < FILTERS.length; i++) {
            final String key = FILTERS[i][1];
            final boolean on = i == active;

            LinearLayout chip = M3.row(activity);
            chip.setGravity(Gravity.CENTER);
            chip.setMinimumHeight(M3.dp(activity, 44));
            chip.setPadding(M3.dp(activity, 14), M3.dp(activity, 8),
                    M3.dp(activity, 16), M3.dp(activity, 8));

            GradientDrawable bg = new GradientDrawable();
            bg.setColor(on ? t.primary : t.surfaceContainerLow);
            bg.setCornerRadius(M3.pillPx(activity));
            if (!on) bg.setStroke(M3.dp(activity, 1), t.outlineVariant);
            chip.setBackground(new RippleDrawable(
                    ColorStateList.valueOf(t.ripple), bg, null));

            chip.addView(M3.icon(activity, FILTERS[i][2], 16f,
                            on ? t.onPrimary : t.onSurfaceVariant),
                    new LinearLayout.LayoutParams(M3.dp(activity, 16), M3.dp(activity, 16)));
            TextView text = M3.type(activity, FILTERS[i][0], Tokens.LABEL_MEDIUM,
                    on ? t.onPrimary : t.onSurfaceVariant,
                    on ? android.graphics.Typeface.BOLD : android.graphics.Typeface.NORMAL,
                    0.01f);
            LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            tp.leftMargin = M3.dp(activity, 7);
            chip.addView(text, tp);

            chip.setContentDescription(FILTERS[i][0] + (on ? ", selected" : ""));
            chip.setClickable(true);
            chip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (AppPrefs.haptics()) {
                        v.performHapticFeedback(
                                android.view.HapticFeedbackConstants.VIRTUAL_KEY);
                    }
                    trail = key;
                    paintFilters();
                    showList(key);
                }
            });
            M3.press(chip);

            LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            if (i > 0) fp.leftMargin = M3.dp(activity, Tokens.SPACE_SM);
            filterStrip.addView(chip, fp);
        }
    }

    private void paintFilters() {
        buildFilters();
    }

    private int selectedIndex() {
        for (int i = 0; i < FILTERS.length; i++) {
            if (eq(FILTERS[i][1], trail)) return i;
        }
        return 0;
    }

    private static boolean eq(String a, String b) {
        return a == null ? b == null : a.equals(b);
    }

    boolean onBack() {
        if (depth == 0) return false;
        showList(trail);
        return true;
    }

    void showTrail(String value) {
        trail = value;
        paintFilters();
        showList(value);
    }

    void showSearch() {
        hideKeyboard();
        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout col = M3.column(activity);
        col.setPadding(0, 0, 0, M3.dp(activity, Tokens.SPACE_XL));
        scroll.addView(col, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout field = M3.row(activity);
        field.setBackground(M3.round(t.surfaceContainerLow, activity, Tokens.SHAPE_MD));
        field.setPadding(M3.dp(activity, 14), 0, M3.dp(activity, 10), 0);
        field.addView(M3.icon(activity, "rf_search", 18f, t.onSurfaceVariant),
                new LinearLayout.LayoutParams(M3.dp(activity, 18), M3.dp(activity, 18)));
        final EditText input = new EditText(activity);
        input.setHint("Search by pandal or zone");
        input.setHintTextColor(t.outline);
        input.setTextColor(t.onSurface);
        input.setTextSize(Tokens.BODY_LARGE * AppPrefs.fontScale());
        input.setBackgroundColor(Color.TRANSPARENT);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setPadding(M3.dp(activity, 10), M3.dp(activity, 12),
                0, M3.dp(activity, 12));
        field.addView(input, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        col.addView(field);

        final LinearLayout results = M3.column(activity);
        col.addView(results, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_LG, 0, 0));
        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}

            @Override
            public void onTextChanged(CharSequence s, int a, int b, int c) {}

            @Override
            public void afterTextChanged(Editable s) {
                results.removeAllViews();
                List<Data.Pandal> found = Data.search(s.toString());
                if (found.isEmpty()) {
                    empty(results, "No matches. Try another name or zone.");
                } else {
                    render(results, found, 40);
                }
            }
        };
        input.addTextChangedListener(watcher);
        setBody(scroll, "Search", 1);
        watcher.afterTextChanged(input.getText());
        input.postDelayed(new Runnable() {
            @Override
            public void run() {
                try {
                    InputMethodManager imm = (InputMethodManager) activity
                            .getSystemService(Activity.INPUT_METHOD_SERVICE);
                    if (imm != null) imm.showSoftInput(input, InputMethodManager.SHOW_IMPLICIT);
                } catch (Throwable ignored) {}
            }
        }, 160);
    }

    void showRandom() {
        List<Data.Pandal> all = new ArrayList<Data.Pandal>();
        all.addAll(Data.all());
        all.addAll(Data.theme());
        if (all.isEmpty()) return;
        showDetail(all.get(new Random().nextInt(all.size())), false);
    }

    void showDetail(Data.Pandal pandal, boolean fromList) {
        if (pandal == null) return;
        hideKeyboard();
        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout col = M3.column(activity);
        col.setPadding(0, 0, 0, M3.dp(activity, Tokens.SPACE_XL));
        scroll.addView(col, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        col.addView(M3.overline(activity, pandal.meta().length() == 0
                ? "Kolkata" : pandal.meta(), t));
        TextView name = M3.headline(activity, pandal.name, t);
        col.addView(name, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 8, 0, 0));

        LinearLayout meta = M3.row(activity);
        if (pandal.mustVisit) {
            meta.addView(M3.chip(activity, t, "Must visit", true, null));
        }
        if (pandal.toilet.length() > 0) {
            LinearLayout toilet = M3.row(activity);
            toilet.addView(M3.icon(activity, "m3_toilet", 14f, t.secondary),
                    new LinearLayout.LayoutParams(M3.dp(activity, 14), M3.dp(activity, 14)));
            TextView toiletLabel = M3.type(activity, "Toilets nearby", Tokens.BODY_SMALL,
                    t.onSurfaceVariant, android.graphics.Typeface.NORMAL, 0f);
            LinearLayout.LayoutParams tl = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            tl.leftMargin = M3.dp(activity, 5);
            toilet.addView(toiletLabel, tl);
            toilet.setContentDescription("Nearby toilet available");
            LinearLayout.LayoutParams ml = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            if (meta.getChildCount() > 0) ml.leftMargin = M3.dp(activity, Tokens.SPACE_SM);
            meta.addView(toilet, ml);
        }
        if (Visits.is(activity, pandal.id)) {
            LinearLayout.LayoutParams mp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            mp.leftMargin = M3.dp(activity, Tokens.SPACE_SM);
            meta.addView(M3.chip(activity, t, "Visited", true, null), mp);
        }
        if (meta.getChildCount() > 0) {
            col.addView(meta, M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_MD, 0, 0));
        }

        LinearLayout hero = M3.column(activity);
        hero.setBackground(M3.round(t.tertiaryContainer, activity, Tokens.SHAPE_LG));
        hero.setPadding(M3.dp(activity, Tokens.SPACE_XL), M3.dp(activity, Tokens.SPACE_XL),
                M3.dp(activity, Tokens.SPACE_XL), M3.dp(activity, Tokens.SPACE_XL));
        hero.addView(M3.type(activity, trailTitle(pandal.trail), Tokens.LABEL_SMALL,
                t.onTertiaryContainer, android.graphics.Typeface.BOLD, 0.14f));
        hero.addView(M3.type(activity, pandal.highlight.length() == 0
                        ? "A must-see stop on your Kolkata pandal route."
                        : pandal.highlight, Tokens.TITLE_MEDIUM, t.onTertiaryContainer,
                        android.graphics.Typeface.NORMAL, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 10, 0, 0));
        col.addView(hero, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0, 0));

        boolean hasMetro = pandal.metro.length() > 0;
        boolean hasToilet = pandal.toilet.length() > 0;
        boolean hasFood = pandal.food.length() > 0;
        if (hasMetro || hasToilet || hasFood) {
            col.addView(M3.type(activity, "GOOD TO KNOW", Tokens.LABEL_SMALL,
                    t.onSurfaceVariant, android.graphics.Typeface.BOLD, 0.14f),
                    M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_XL, 0,
                            Tokens.SPACE_SM));
            LinearLayout card = M3.column(activity);
            card.setBackground(M3.round(t.surfaceContainerLow, activity, Tokens.SHAPE_MD));
            card.setPadding(M3.dp(activity, 8), M3.dp(activity, 4),
                    M3.dp(activity, 8), M3.dp(activity, 4));
            if (hasMetro) info(card, "rf_train", "Nearest metro", pandal.metro);
            if (hasToilet) info(card, "m3_toilet", "Toilets", pandal.toilet);
            if (hasFood) info(card, "rf_heart", "Food nearby", pandal.food);
            col.addView(card);
        }

        View map = M3.button(activity, t, "Open in Maps", "rf_pin",
                M3.FILLED, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        openMaps(pandal.mapQuery);
                    }
                });
        col.addView(map, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                M3.dp(activity, 48), 0, Tokens.SPACE_XL, 0, 0));

        final boolean visited = Visits.is(activity, pandal.id);
        View toggle = M3.button(activity, t,
                visited ? "Mark as not visited" : "Mark as visited",
                visited ? "rf_check" : "rf_star", M3.TONAL,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Visits.set(activity, pandal.id, !visited);
                        host.refreshTrips();
                        showDetail(pandal, fromList);
                        Toast.makeText(activity,
                                visited ? "Removed from visited" : "Marked as visited",
                                Toast.LENGTH_SHORT).show();
                    }
                });
        col.addView(toggle, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                M3.dp(activity, 48), 0, Tokens.SPACE_SM, 0, 0));

        setBody(scroll, "Pandal details", 1);
    }

    private void info(LinearLayout card, String icon, String label, String value) {
        LinearLayout row = M3.row(activity);
        row.setPadding(M3.dp(activity, 10), M3.dp(activity, 10),
                M3.dp(activity, 10), M3.dp(activity, 10));
        LinearLayout tile = M3.iconTile(activity, t, icon, t.secondary, 17f, 12f);
        row.addView(tile, new LinearLayout.LayoutParams(
                M3.dp(activity, 40), M3.dp(activity, 40)));
        LinearLayout texts = M3.column(activity);
        texts.addView(M3.type(activity, label, Tokens.LABEL_SMALL,
                t.onSurfaceVariant, android.graphics.Typeface.BOLD, 0.12f));
        texts.addView(M3.type(activity, value, Tokens.BODY_MEDIUM, t.onSurface,
                android.graphics.Typeface.NORMAL, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 4, 0, 0));
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        tp.leftMargin = M3.dp(activity, 14);
        row.addView(texts, tp);
        card.addView(row);
        card.addView(M3.divider(activity, t, 62));
    }

    void showList(String key) {
        hideKeyboard();
        List<Data.Pandal> list;
        if ("MUST_VISIT".equals(key)) {
            list = new ArrayList<Data.Pandal>();
            for (Data.Pandal p : allPandals()) if (p.mustVisit) list.add(p);
        } else if ("METRO_ROUTES".equals(key)) {
            showRoutes(true, false);
            return;
        } else if ("TOILETS".equals(key)) {
            list = new ArrayList<Data.Pandal>();
            for (Data.Pandal p : allPandals()) if (p.toilet.length() > 0) list.add(p);
        } else if ("VISITED".equals(key)) {
            list = new ArrayList<Data.Pandal>();
            for (Data.Pandal p : allPandals()) if (Visits.is(activity, p.id)) list.add(p);
        } else if ("ROUTES".equals(key)) {
            showRoutes(false, false);
            return;
        } else if ("TRAIN_ROUTES".equals(key)) {
            showRoutes(false, true);
            return;
        } else if (key == null) {
            list = allPandals();
        } else {
            list = Data.forTrail(key);
        }

        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout col = M3.column(activity);
        col.setPadding(0, 0, 0, M3.dp(activity, Tokens.SPACE_XL));
        scroll.addView(col, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        col.addView(M3.type(activity, list.size() + " pandals", Tokens.BODY_SMALL,
                t.onSurfaceVariant, android.graphics.Typeface.NORMAL, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 2, 0, 0, Tokens.SPACE_MD));

        if (list.isEmpty()) {
            empty(col, "VISITED".equals(key)
                    ? "No visits yet. Open a pandal and tap Mark as visited."
                    : "No pandals in this trail yet. Try another filter.");
        } else {
            Map<String, List<Data.Pandal>> groups = new LinkedHashMap<String, List<Data.Pandal>>();
            for (Data.Pandal p : list) {
                String zone = p.zone.length() == 0 ? "Kolkata" : p.zone;
                if (!groups.containsKey(zone)) groups.put(zone, new ArrayList<Data.Pandal>());
                groups.get(zone).add(p);
            }
            for (Map.Entry<String, List<Data.Pandal>> entry : groups.entrySet()) {
                col.addView(M3.type(activity, entry.getKey().toUpperCase(),
                        Tokens.LABEL_SMALL, t.onSurfaceVariant,
                        android.graphics.Typeface.BOLD, 0.12f),
                        M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT, 2, Tokens.SPACE_MD, 0,
                                Tokens.SPACE_SM));
                LinearLayout card = M3.column(activity);
                card.setBackground(M3.round(t.surfaceContainerLow, activity, Tokens.SHAPE_MD));
                card.setPadding(M3.dp(activity, 4), M3.dp(activity, 2),
                        M3.dp(activity, 4), M3.dp(activity, 2));
                List<Data.Pandal> group = entry.getValue();
                int limit = Math.min(group.size(), 60);
                for (int i = 0; i < limit; i++) {
                    card.addView(row(group.get(i)));
                    if (i < limit - 1) card.addView(M3.divider(activity, t, 64));
                }
                col.addView(card);
            }
        }
        setBody(scroll, "Explore", 0);
    }

    private void showRoutes(boolean metroOnly, boolean trainsOnly) {
        ScrollView scroll = new ScrollView(activity);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout col = M3.column(activity);
        col.setPadding(0, 0, 0, M3.dp(activity, Tokens.SPACE_XL));
        scroll.addView(col, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        if (!trainsOnly) {
            addRoutes(col, "Metro", Data.metro(), t.primary, "rf_train");
        }
        if (!metroOnly) {
            addRoutes(col, "Local trains", Data.trains(), t.secondary, "rf_train");
        }
        boolean emptyMetro = metroOnly && Data.metro().isEmpty();
        boolean emptyTrains = trainsOnly && Data.trains().isEmpty();
        if (!metroOnly && !trainsOnly && Data.metro().isEmpty() && Data.trains().isEmpty()) {
            empty(col, "Route information is unavailable right now.");
        } else if (emptyMetro || emptyTrains) {
            empty(col, "Route information is unavailable right now.");
        }
        setBody(scroll, metroOnly ? "Metro" : (trainsOnly ? "Local trains" : "Metro & trains"), 0);
    }

    private void addRoutes(LinearLayout col, String label, List<Data.Route> routes,
                           int accent, String icon) {
        if (routes.isEmpty()) return;
        col.addView(M3.type(activity, label.toUpperCase(), Tokens.LABEL_SMALL,
                t.onSurfaceVariant, android.graphics.Typeface.BOLD, 0.12f),
                M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 2, Tokens.SPACE_MD, 0,
                        Tokens.SPACE_SM));
        LinearLayout card = M3.column(activity);
        card.setBackground(M3.round(t.surfaceContainerLow, activity, Tokens.SHAPE_MD));
        card.setPadding(M3.dp(activity, 4), M3.dp(activity, 2),
                M3.dp(activity, 4), M3.dp(activity, 2));
        for (int i = 0; i < routes.size(); i++) {
            Data.Route route = routes.get(i);
            LinearLayout r = M3.row(activity);
            r.setPadding(M3.dp(activity, 10), M3.dp(activity, 10),
                    M3.dp(activity, 10), M3.dp(activity, 10));
            LinearLayout tile = M3.iconTile(activity, t, icon, accent, 17f, 12f);
            r.addView(tile, new LinearLayout.LayoutParams(
                    M3.dp(activity, 40), M3.dp(activity, 40)));
            LinearLayout texts = M3.column(activity);
            texts.addView(M3.type(activity, route.title, Tokens.TITLE_SMALL,
                    t.onSurface, android.graphics.Typeface.BOLD, 0f));
            if (route.subtitle.length() > 0) {
                texts.addView(M3.type(activity, route.subtitle, Tokens.BODY_SMALL,
                        t.onSurfaceVariant, android.graphics.Typeface.NORMAL, 0f),
                        M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 2, 0, 0));
            }
            LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            tp.leftMargin = M3.dp(activity, 14);
            r.addView(texts, tp);
            if (route.count.length() > 0) {
                r.addView(M3.type(activity, route.count, Tokens.BODY_SMALL,
                        t.onSurfaceVariant, android.graphics.Typeface.NORMAL, 0f));
            }
            card.addView(r);
            if (i < routes.size() - 1) card.addView(M3.divider(activity, t, 64));
        }
        col.addView(card);
    }

    private View row(final Data.Pandal pandal) {
        LinearLayout r = M3.row(activity);
        r.setGravity(Gravity.CENTER_VERTICAL);
        r.setMinimumHeight(M3.dp(activity, 60));
        r.setPadding(M3.dp(activity, 12), M3.dp(activity, 12),
                M3.dp(activity, 12), M3.dp(activity, 12));
        boolean visited = Visits.is(activity, pandal.id);
        int accent = visited ? t.visited : (pandal.mustVisit ? t.tertiary : t.primary);

        // Leading slot: icon tile.
        LinearLayout tile = M3.iconTile(activity, t,
                visited ? "rf_check" : (pandal.mustVisit ? "rf_star" : "rf_pin"),
                accent, 18f, 13f);
        r.addView(tile, new LinearLayout.LayoutParams(
                M3.dp(activity, 44), M3.dp(activity, 44)));

        // Supporting slot: headline + supporting text.
        LinearLayout texts = M3.column(activity);
        TextView name = M3.type(activity, pandal.name, Tokens.TITLE_MEDIUM,
                t.onSurface, android.graphics.Typeface.BOLD, 0f);
        name.setMaxLines(1);
        name.setEllipsize(android.text.TextUtils.TruncateAt.END);
        texts.addView(name);
        texts.addView(M3.type(activity, pandal.meta(), Tokens.BODY_SMALL,
                t.onSurfaceVariant, android.graphics.Typeface.NORMAL, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, 3, 0, 0));
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        tp.leftMargin = M3.dp(activity, 14);
        r.addView(texts, tp);

        // Trailing slot: status cluster + chevron.
        LinearLayout trailing = M3.row(activity);
        trailing.setGravity(Gravity.CENTER_VERTICAL);
        if (pandal.mustVisit) {
            android.widget.ImageView star = M3.icon(activity, "rf_star", 14f, t.tertiary);
            star.setContentDescription("Must visit");
            LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(
                    M3.dp(activity, 14), M3.dp(activity, 14));
            trailing.addView(star, sp);
        }
        if (pandal.toilet.length() > 0) {
            ImageView toiletIcon = M3.icon(activity, "m3_toilet", 15f, t.secondary);
            toiletIcon.setContentDescription("Nearby toilet");
            LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(
                    M3.dp(activity, 15), M3.dp(activity, 15));
            if (trailing.getChildCount() > 0) ip.leftMargin = M3.dp(activity, 6);
            trailing.addView(toiletIcon, ip);
        }
        if (visited) {
            ImageView check = M3.icon(activity, "rf_check", 14f, t.visited);
            check.setContentDescription("Visited");
            LinearLayout.LayoutParams vp = new LinearLayout.LayoutParams(
                    M3.dp(activity, 14), M3.dp(activity, 14));
            if (trailing.getChildCount() > 0) vp.leftMargin = M3.dp(activity, 6);
            trailing.addView(check, vp);
        }
        if (trailing.getChildCount() > 0) {
            LinearLayout.LayoutParams cl = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            cl.leftMargin = M3.dp(activity, Tokens.SPACE_SM);
            r.addView(trailing, cl);
        }
        r.addView(M3.icon(activity, "rf_arrow_right", 16f, t.outline),
                new LinearLayout.LayoutParams(M3.dp(activity, 16), M3.dp(activity, 16)));
        r.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDetail(pandal, true);
            }
        });
        M3.press(r);
        return r;
    }

    private void render(LinearLayout parent, List<Data.Pandal> list, int limit) {
        LinearLayout card = M3.column(activity);
        card.setBackground(M3.round(t.surfaceContainerLow, activity, Tokens.SHAPE_MD));
        card.setPadding(M3.dp(activity, 4), M3.dp(activity, 2),
                M3.dp(activity, 4), M3.dp(activity, 2));
        for (int i = 0; i < limit; i++) {
            card.addView(row(list.get(i)));
            if (i < limit - 1) card.addView(M3.divider(activity, t, 64));
        }
        parent.addView(card, M3.lp(activity, LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 0, 0, 0));
        if (list.size() > limit) {
            parent.addView(M3.type(activity, "Showing " + limit + " of " + list.size(),
                    Tokens.BODY_SMALL, t.onSurfaceVariant, android.graphics.Typeface.NORMAL, 0f),
                    M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT, 4, Tokens.SPACE_SM, 0, 0));
        }
    }

    private void empty(LinearLayout parent, String message) {
        LinearLayout box = M3.column(activity);
        box.setGravity(Gravity.CENTER);
        box.setPadding(M3.dp(activity, 24), M3.dp(activity, 40),
                M3.dp(activity, 24), M3.dp(activity, 40));
        box.addView(M3.icon(activity, "rf_search", 34f, t.outline),
                new LinearLayout.LayoutParams(M3.dp(activity, 34), M3.dp(activity, 34)));
        box.addView(M3.type(activity, message, Tokens.BODY_MEDIUM, t.onSurfaceVariant,
                android.graphics.Typeface.NORMAL, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_MD, 0, 0));
        parent.addView(box);
    }

    private void setBody(View view, String headingText, int newDepth) {
        hideKeyboard();
        body.removeAllViews();
        body.addView(view, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        heading.setText(headingText);
        depth = newDepth;
        fab.setVisibility(newDepth == 0 ? View.VISIBLE : View.GONE);
        if (!AppPrefs.reduceMotion()) {
            view.setAlpha(0f);
            view.setTranslationY(M3.dp(activity, 8));
            view.animate().alpha(1f).translationY(0f)
                    .setDuration(AppPrefs.scaledDuration(220)).start();
        }
    }

    private void hideKeyboard() {
        try {
            InputMethodManager imm = (InputMethodManager) activity
                    .getSystemService(Activity.INPUT_METHOD_SERVICE);
            View focus = activity.getCurrentFocus();
            if (imm != null && focus != null) {
                imm.hideSoftInputFromWindow(focus.getWindowToken(), 0);
            }
        } catch (Throwable ignored) {}
    }

    private static List<Data.Pandal> allPandals() {
        List<Data.Pandal> all = new ArrayList<Data.Pandal>();
        all.addAll(Data.all());
        all.addAll(Data.theme());
        return all;
    }

    private void openMaps(String query) {
        try {
            activity.startActivity(new Intent(Intent.ACTION_VIEW,
                    Uri.parse("geo:0,0?q=" + Uri.encode(query))));
        } catch (Throwable ignored) {
            try {
                activity.startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/maps/search/?api=1&query="
                                + Uri.encode(query))));
            } catch (Throwable error) {
                Toast.makeText(activity, "No maps app available", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private String trailTitle(String value) {
        if (value == null) return "Kolkata";
        if ("NORTH_KOLKATA".equals(value)) return "North Kolkata";
        if ("SOUTH_KOLKATA".equals(value)) return "South Kolkata";
        if ("BONEDI_BARI".equals(value)) return "Bonedi Bari";
        if ("KALYANI".equals(value)) return "Kalyani";
        if ("KOLKATA_THEME_2026".equals(value)) return "Theme 2026";
        return "Durga Puja";
    }
}
