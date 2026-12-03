package com.example.ui.m3;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.ui.settings.AppPrefs;

/** Root of the Material 3 shell: four destinations and a floating nav bar. */
final class Shell {

    interface Host {
        void go(int destination);

        void openSearch();

        void openTrail(String trail);

        void openPandal(Data.Pandal pandal);

        void openRandom();

        void refreshTrips();
    }

    static final int HOME = 0;
    static final int EXPLORE = 1;
    static final int TRIPS = 2;
    static final int SETTINGS = 3;

    private final Activity activity;
    final Tokens t;
    private final FrameLayout root;
    private final FrameLayout content;
    private final FrameLayout navHost;
    private final LinearLayout navBar;
    private final View[] tabs = new View[4];
    private final View[] indicators = new View[4];
    private final ImageView[] icons = new ImageView[4];
    private final TextView[] labels = new TextView[4];
    private int current = HOME;

    private HomeScreen home;
    private ExploreScreen explore;
    private TripsScreen trips;
    private SettingsScreen settings;

    private static final String[] NAV_ICONS = {"rf_home", "rf_compass", "rf_check", "rf_settings"};
    private static final String[] NAV_LABELS = {"Home", "Explore", "Trips", "Settings"};

    Shell(Activity activity) {
        this.activity = activity;
        this.t = Tokens.of(activity);
        SharedPreferences saved = activity.getSharedPreferences("pandal_prefs", 0);
        int tab = saved.getInt("m3_tab", HOME);
        this.current = (tab >= HOME && tab <= SETTINGS) ? tab : HOME;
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

        for (int i = 0; i < 4; i++) {
            final int index = i;
            FrameLayout item = new FrameLayout(activity);
            item.setClickable(true);
            item.setContentDescription(NAV_LABELS[i]);

            View indicator = new View(activity);
            indicator.setBackground(M3.round(t.secondaryContainer, activity, Tokens.SHAPE_PILL));
            FrameLayout.LayoutParams ip = new FrameLayout.LayoutParams(
                    M3.dp(activity, 62), M3.dp(activity, 40));
            ip.gravity = Gravity.CENTER;
            item.addView(indicator, ip);

            LinearLayout stack = M3.column(activity);
            stack.setGravity(Gravity.CENTER);
            ImageView iv = M3.icon(activity, NAV_ICONS[i], 22f, t.onSurfaceVariant);
            stack.addView(iv, new LinearLayout.LayoutParams(
                    M3.dp(activity, 22), M3.dp(activity, 22)));
            TextView tv = M3.type(activity, NAV_LABELS[i], Tokens.LABEL_SMALL,
                    t.onSurfaceVariant, 0, 0.01f);
            LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            tp.topMargin = M3.dp(activity, 3);
            stack.addView(tv, tp);
            FrameLayout.LayoutParams sp = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            sp.gravity = Gravity.CENTER;
            item.addView(stack, sp);

            indicators[i] = indicator;
            icons[i] = iv;
            labels[i] = tv;
            item.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (AppPrefs.haptics()) {
                        v.performHapticFeedback(android.view.HapticFeedbackConstants.VIRTUAL_KEY);
                    }
                    go(index);
                }
            });
            navBar.addView(item, new LinearLayout.LayoutParams(0,
                    ViewGroup.LayoutParams.MATCH_PARENT, 1f));
        }

        root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @Override
            public android.view.WindowInsets onApplyWindowInsets(View v, android.view.WindowInsets insets) {
                int top = insets.getSystemWindowInsetTop();
                int bottom = insets.getSystemWindowInsetBottom();
                v.setPadding(0, top, 0, 0);
                FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) navHost.getLayoutParams();
                params.bottomMargin = M3.dp(activity, Tokens.SPACE_MD) + bottom;
                navHost.setLayoutParams(params);
                content.setPadding(0, 0, 0, M3.dp(activity, 96) + bottom);
                return insets;
            }
        });

        go(current);
        return root;
    }

    void go(int index) {
        if (index == current && tabs[index] != null) return;
        View previous = tabs[current];
        if (previous != null) content.removeView(previous);
        View next = tabs[index];
        if (next == null) {
            next = create(index);
            tabs[index] = next;
        }
        content.addView(next, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        current = index;
        activity.getSharedPreferences("pandal_prefs", 0).edit()
                .putInt("m3_tab", index).apply();
        paintNav();
        if (previous != null) transition(next);
    }

    private View create(int index) {
        try {
            switch (index) {
                case EXPLORE:
                    explore = new ExploreScreen(activity, t, host);
                    return explore.build();
                case TRIPS:
                    trips = new TripsScreen(activity, t, host);
                    return trips.build();
                case SETTINGS:
                    settings = new SettingsScreen(activity, t, host);
                    return settings.build();
                default:
                    home = new HomeScreen(activity, t, host);
                    return home.build();
            }
        } catch (Throwable error) {
            return errorView(index, error);
        }
    }

    private View errorView(final int index, Throwable error) {
        LinearLayout box = M3.column(activity);
        box.setGravity(Gravity.CENTER);
        box.setPadding(M3.dp(activity, 32), M3.dp(activity, 48),
                M3.dp(activity, 32), M3.dp(activity, 48));
        box.addView(M3.icon(activity, "rf_info", 32f, t.error),
                new LinearLayout.LayoutParams(M3.dp(activity, 32), M3.dp(activity, 32)));
        box.addView(M3.type(activity, "This screen could not load",
                Tokens.TITLE_MEDIUM, t.onSurface, android.graphics.Typeface.BOLD, 0f),
                M3.lp(activity, LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 0, Tokens.SPACE_MD, 0, 0));
        String detail = error == null ? "" : error.getMessage();
        box.addView(M3.type(activity,
                detail == null || detail.length() == 0 ? "Please try again."
                        : detail, Tokens.BODY_SMALL, t.onSurfaceVariant,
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
        for (int i = 0; i < 4; i++) {
            boolean active = i == current;
            indicators[i].setVisibility(active ? View.VISIBLE : View.INVISIBLE);
            icons[i].setColorFilter(active ? t.onSecondaryContainer : t.onSurfaceVariant);
            labels[i].setTextColor(active ? t.onSecondaryContainer : t.onSurfaceVariant);
        }
    }

    void invalidate(int index) {
        View old = tabs[index];
        if (old != null && old.getParent() == content) content.removeView(old);
        tabs[index] = null;
        if (current == index) go(index);
    }

    boolean onBack() {
        if (current == EXPLORE && explore != null && explore.onBack()) return true;
        if (current != HOME) {
            go(HOME);
            return true;
        }
        return false;
    }

    private final Host host = new Host() {
        @Override
        public void go(int destination) {
            Shell.this.go(destination);
        }

        @Override
        public void openSearch() {
            go(EXPLORE);
            if (explore != null) explore.showSearch();
        }

        @Override
        public void openTrail(String trail) {
            go(EXPLORE);
            if (explore != null) explore.showTrail(trail);
        }

        @Override
        public void openPandal(Data.Pandal pandal) {
            go(EXPLORE);
            if (explore != null) explore.showDetail(pandal, false);
        }

        @Override
        public void openRandom() {
            go(EXPLORE);
            if (explore != null) explore.showRandom();
        }

        @Override
        public void refreshTrips() {
            trips = null;
            invalidate(TRIPS);
        }
    };
}
