package com.example.ui.m3;

import android.app.Activity;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.ui.settings.AppPrefs;

/**
 * Root of the Material 3 shell. The browse screen is the app: there are no
 * top-level tabs. Settings opens over it and returns with Back.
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

    static final int HOME = 0;
    static final int EXPLORE = 1;
    static final int TRIPS = 2;
    static final int SETTINGS = 3;

    private final Activity activity;
    final Tokens t;
    private final FrameLayout root;
    private final FrameLayout content;

    private int current = EXPLORE;
    private ExploreScreen explore;
    private SettingsScreen settings;
    private View exploreView;
    private View settingsView;

    Shell(Activity activity) {
        this.activity = activity;
        this.t = Tokens.of(activity);
        this.root = new FrameLayout(activity);
        this.content = new FrameLayout(activity);
    }

    View build() {
        root.setBackground(M3.round(t.background, activity, 0));
        root.setClipChildren(false);
        root.setClipToPadding(false);
        content.setClipChildren(false);
        root.addView(content, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @Override
            public android.view.WindowInsets onApplyWindowInsets(View v,
                                                                android.view.WindowInsets insets) {
                int top = insets.getSystemWindowInsetTop();
                int bottom = insets.getSystemWindowInsetBottom();
                v.setPadding(0, top, 0, 0);
                content.setPadding(0, 0, 0, bottom);
                return insets;
            }
        });

        showExplore(false);
        return root;
    }

    private void showExplore(boolean animate) {
        if (exploreView == null) {
            try {
                explore = new ExploreScreen(activity, t, host);
                exploreView = explore.build();
            } catch (Throwable error) {
                exploreView = errorView(EXPLORE, error);
            }
        }
        View previous = content.getChildCount() > 0 ? content.getChildAt(0) : null;
        if (previous == exploreView) {
            current = EXPLORE;
            return;
        }
        content.removeAllViews();
        content.addView(exploreView, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        current = EXPLORE;
        if (animate && previous != null) transition(exploreView);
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
        View previous = content.getChildCount() > 0 ? content.getChildAt(0) : null;
        content.removeAllViews();
        content.addView(settingsView, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        current = SETTINGS;
        if (previous != null) transition(settingsView);
    }

    void go(int index) {
        if (index == SETTINGS) showSettings();
        else showExplore(true);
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
                        detail == null || detail.length() == 0 ? "Please try again." : detail,
                        Tokens.BODY_SMALL, t.onSurfaceVariant,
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

    void invalidate(int index) {
        if (index == SETTINGS) {
            settingsView = null;
            if (current == SETTINGS) {
                content.removeAllViews();
                showSettings();
            }
        } else {
            exploreView = null;
            explore = null;
            if (current == EXPLORE) {
                content.removeAllViews();
                showExplore(false);
            }
        }
    }

    boolean onBack() {
        if (current == SETTINGS) {
            showExplore(true);
            return true;
        }
        return current == EXPLORE && explore != null && explore.onBack();
    }

    private final Host host = new Host() {
        @Override
        public void go(int destination) {
            Shell.this.go(destination);
        }

        @Override
        public void openSearch() {
            showExplore(true);
            if (explore != null) explore.showSearch();
        }

        @Override
        public void openTrail(String trail) {
            showExplore(true);
            if (explore != null) explore.showTrail(trail);
        }

        @Override
        public void openPandal(Data.Pandal pandal) {
            showExplore(true);
            if (explore != null) explore.showDetail(pandal, false);
        }

        @Override
        public void openRandom() {
            showExplore(true);
            if (explore != null) explore.showRandom();
        }

        @Override
        public void refreshTrips() {
            // Visited state is read live by the Visited filter; nothing to refresh.
        }
    };
}
