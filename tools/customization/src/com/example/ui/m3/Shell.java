package com.example.ui.m3;

import android.app.Activity;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.ui.settings.AppPrefs;

/**
 * Material 3 Expressive shell. Splash -> this app. Five expressive navigation
 * destinations (North / South / Bonedi Bari / Metro / Train); Settings opens
 * over the current destination and returns with Back.
 */
final class Shell {

    interface Host {
        void go(int destination);

        void openSearch();

        void openTrail(String trail);

        void openPandal(Data.Pandal pandal);

        void openRandom();

        void refreshTrips();
    }

    static final int NORTH = 0;
    static final int SOUTH = 1;
    static final int BONEDI = 2;
    static final int METRO = 3;
    static final int TRAIN = 4;
    static final int SETTINGS = 5;

    // Compatibility aliases for older callers inside the package.
    static final int HOME = NORTH;
    static final int EXPLORE = NORTH;
    static final int TRIPS = NORTH;

    static final int TAB_COUNT = 5;

    private static final String[] NAV_ICONS = {
            "rf_city", "rf_temple", "rf_layers", "rf_train", "rf_train"};
    private static final String[] NAV_LABELS = {
            "North", "South", "Bonedi Bari", "Metro", "Train"};
    private static final String[] NAV_KEYS = {
            "NORTH_KOLKATA", "SOUTH_KOLKATA", "BONEDI_BARI",
            "METRO_ROUTES", "TRAIN_ROUTES"};

    private final Activity activity;
    final Tokens t;
    private final FrameLayout root;
    private final FrameLayout content;
    private final FrameLayout navHost;
    private final LinearLayout navBar;
    private final View[] indicators = new View[TAB_COUNT];
    private final ImageView[] icons = new ImageView[TAB_COUNT];
    private final TextView[] labels = new TextView[TAB_COUNT];

    private int current = NORTH;
    private final View[] tabs = new View[TAB_COUNT];
    private final ExploreScreen[] screens = new ExploreScreen[TAB_COUNT];

    private SettingsScreen settings;
    private View settingsView;
    private boolean settingsShown = false;

    Shell(Activity activity) {
        this.activity = activity;
        this.t = Tokens.of(activity);
        this.root = new FrameLayout(activity);
        this.content = new FrameLayout(activity);
        this.navHost = new FrameLayout(activity);
        this.navBar = new LinearLayout(activity);
    }

    View build() {
        root.setBackground(M3.round(t.background, activity, 0));
        root.setClipChildren(false);
        root.setClipToPadding(false);
        content.setClipChildren(false);
        root.addView(content, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        // Expressive floating navigation bar.
        navHost.setClipChildren(false);
        FrameLayout.LayoutParams nh = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nh.gravity = Gravity.BOTTOM;
        nh.leftMargin = M3.dp(activity, Tokens.SPACE_LG);
        nh.rightMargin = M3.dp(activity, Tokens.SPACE_LG);
        nh.bottomMargin = M3.dp(activity, Tokens.SPACE_MD);
        root.addView(navHost, nh);

        navBar.setOrientation(LinearLayout.HORIZONTAL);
        navBar.setGravity(Gravity.CENTER);
        navBar.setBackground(M3.round(t.surfaceContainerHigh, activity, Tokens.SHAPE_XL));
        navBar.setElevation(M3.dp(activity, t.dark ? 3f : 6f));
        navBar.setPadding(M3.dp(activity, 6), M3.dp(activity, 6),
                M3.dp(activity, 6), M3.dp(activity, 6));
        navHost.addView(navBar, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, M3.dp(activity, 72)));

        for (int i = 0; i < TAB_COUNT; i++) {
            navBar.addView(navItem(i), new LinearLayout.LayoutParams(0,
                    ViewGroup.LayoutParams.MATCH_PARENT, 1f));
        }

        root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @Override
            public android.view.WindowInsets onApplyWindowInsets(View v,
                                                                android.view.WindowInsets insets) {
                int top = insets.getSystemWindowInsetTop();
                int bottom = insets.getSystemWindowInsetBottom();
                v.setPadding(0, top, 0, 0);
                FrameLayout.LayoutParams params =
                        (FrameLayout.LayoutParams) navHost.getLayoutParams();
                params.bottomMargin = M3.dp(activity, Tokens.SPACE_MD) + bottom;
                navHost.setLayoutParams(params);
                content.setPadding(0, 0, 0, M3.dp(activity, 96) + bottom);
                return insets;
            }
        });

        go(NORTH);
        return root;
    }

    private View navItem(final int index) {
        FrameLayout item = new FrameLayout(activity);
        item.setClickable(true);
        item.setContentDescription(NAV_LABELS[index]);

        View indicator = new View(activity);
        indicator.setBackground(M3.round(t.secondaryContainer, activity, Tokens.SHAPE_PILL));
        FrameLayout.LayoutParams ip = new FrameLayout.LayoutParams(
                M3.dp(activity, 56), M3.dp(activity, 32));
        ip.gravity = Gravity.CENTER;
        item.addView(indicator, ip);

        LinearLayout stack = M3.column(activity);
        stack.setGravity(Gravity.CENTER);
        ImageView iv = M3.icon(activity, NAV_ICONS[index], 22f, t.onSurfaceVariant);
        stack.addView(iv, new LinearLayout.LayoutParams(M3.dp(activity, 22), M3.dp(activity, 22)));
        TextView tv = M3.type(activity, NAV_LABELS[index], Tokens.LABEL_SMALL,
                t.onSurfaceVariant, 0, 0.01f);
        tv.setMaxLines(1);
        tv.setEllipsize(android.text.TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        tp.topMargin = M3.dp(activity, 3);
        stack.addView(tv, tp);
        FrameLayout.LayoutParams sp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        sp.gravity = Gravity.CENTER;
        item.addView(stack, sp);

        indicators[index] = indicator;
        icons[index] = iv;
        labels[index] = tv;

        item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (AppPrefs.haptics()) {
                    v.performHapticFeedback(android.view.HapticFeedbackConstants.VIRTUAL_KEY);
                }
                go(index);
            }
        });
        return item;
    }

    void go(int index) {
        if (index == SETTINGS) {
            showSettings();
            return;
        }
        if (index < NORTH || index >= TAB_COUNT) index = NORTH;

        hideSettings();

        View previous = currentContent();
        if (tabs[index] == null) {
            try {
                ExploreScreen screen = new ExploreScreen(activity, t, host);
                screens[index] = screen;
                View view = screen.build();
                tabs[index] = view;
                screens[index].showTrail(NAV_KEYS[index]);
            } catch (Throwable error) {
                tabs[index] = errorView(index, error);
            }
        }

        content.removeAllViews();
        content.addView(tabs[index], new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        boolean changed = current != index;
        current = index;
        paintNav();
        navBar.setVisibility(View.VISIBLE);
        if (changed && previous != null) transition(tabs[index]);
    }

    private View currentContent() {
        return content.getChildCount() > 0 ? content.getChildAt(0) : null;
    }

    private void showSettings() {
        if (settingsView == null) {
            try {
                settings = new SettingsScreen(activity, t, host);
                settingsView = settings.build();
            } catch (Throwable error) {
                settingsView = errorView(SETTINGS, error);
            }
        }
        View previous = currentContent();
        content.removeAllViews();
        content.addView(settingsView, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        settingsShown = true;
        // Keep the nav bar visible so users can leave Settings.
        navBar.setVisibility(View.VISIBLE);
        if (previous != null) transition(settingsView);
    }

    private void hideSettings() {
        settingsShown = false;
    }

    private View errorView(final int index, Throwable error) {
        LinearLayout box = M3.column(activity);
        box.setGravity(Gravity.CENTER);
        box.setPadding(M3.dp(activity, 32), M3.dp(activity, 48),
                M3.dp(activity, 32), M3.dp(activity, 48));
        box.addView(M3.icon(activity, "rf_info", 32f, t.error),
                new LinearLayout.LayoutParams(M3.dp(activity, 32), M3.dp(activity, 32)));
        box.addView(M3.type(activity, "This section could not load",
                        Tokens.TITLE_MEDIUM, t.onSurface, android.graphics.Typeface.BOLD, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_MD, 0, 0));
        String detail = error == null ? "" : error.getMessage();
        box.addView(M3.type(activity, detail == null || detail.length() == 0
                        ? "Please try again." : detail, Tokens.BODY_SMALL, t.onSurfaceVariant,
                        android.graphics.Typeface.NORMAL, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_SM, 0, 0));
        box.addView(M3.button(activity, t, "Retry", "rf_back", M3.FILLED,
                        new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                invalidate(index);
                            }
                        }), M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        M3.dp(activity, 48), 0, Tokens.SPACE_XL, 0, 0));
        return box;
    }

    private void transition(View next) {
        if (AppPrefs.reduceMotion()) {
            next.setAlpha(1f);
            return;
        }
        next.setAlpha(0f);
        next.setTranslationY(M3.dp(activity, 10));
        next.animate().alpha(1f).translationY(0f)
                .setDuration(AppPrefs.scaledDuration(240)).start();
    }

    private void paintNav() {
        for (int i = 0; i < TAB_COUNT; i++) {
            boolean active = !settingsShown && i == current;
            indicators[i].setVisibility(active ? View.VISIBLE : View.INVISIBLE);
            icons[i].setColorFilter(active ? t.onSecondaryContainer : t.onSurfaceVariant);
            labels[i].setTextColor(active ? t.onSecondaryContainer : t.onSurfaceVariant);
            labels[i].setTypeface(android.graphics.Typeface.create(
                    "sans-serif", active ? android.graphics.Typeface.BOLD
                            : android.graphics.Typeface.NORMAL));
        }
    }

    void invalidate(int index) {
        if (index == SETTINGS) {
            settingsView = null;
            if (settingsShown) {
                content.removeAllViews();
                showSettings();
            }
            return;
        }
        if (index < 0 || index >= TAB_COUNT) return;
        if (tabs[index] != null && tabs[index].getParent() == content) content.removeView(tabs[index]);
        tabs[index] = null;
        screens[index] = null;
        if (current == index && !settingsShown) go(index);
    }

    boolean onBack() {
        if (settingsShown) {
            go(current);
            paintNav();
            return true;
        }
        ExploreScreen screen = screens[current];
        if (screen != null && screen.onBack()) return true;
        return false;
    }

    private final Host host = new Host() {
        @Override
        public void go(int destination) {
            Shell.this.go(destination);
        }

        @Override
        public void openSearch() {
            hideSettings();
            go(current);
            ExploreScreen screen = screens[current];
            if (screen != null) screen.showSearch();
        }

        @Override
        public void openTrail(String trail) {
            hideSettings();
            go(current);
            ExploreScreen screen = screens[current];
            if (screen != null) screen.showTrail(trail);
        }

        @Override
        public void openPandal(Data.Pandal pandal) {
            hideSettings();
            go(current);
            ExploreScreen screen = screens[current];
            if (screen != null) screen.showDetail(pandal, false);
        }

        @Override
        public void openRandom() {
            hideSettings();
            go(current);
            ExploreScreen screen = screens[current];
            if (screen != null) screen.showRandom();
        }

        @Override
        public void refreshTrips() {
            // Visited flags are read live; nothing to rebuild.
        }
    };
}
