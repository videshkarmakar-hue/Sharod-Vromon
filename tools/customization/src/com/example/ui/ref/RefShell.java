package com.example.ui.ref;

import android.app.Activity;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.ui.settings.AppPrefs;

/** Root of the reference UI: page canvas, tab content and floating dock. */
public final class RefShell {

    public interface Host {
        void openHome();

        void openSearch();

        void openTrail(String trail);

        void openPandal(RefData.Pandal pandal);

        void openProfile();
    }

    private final Activity activity;
    public final Palette p;
    private final FrameLayout root;
    private final FrameLayout content;
    private final FrameLayout navHost;
    private final LinearLayout navBar;
    private final ImageView[] navIcons = new ImageView[4];
    private final TextView[] navLabels = new TextView[4];
    private final View[] tabs = new View[4];
    private int current;
    private int bottomInset = 0;

    private RefHome home;
    private RefExplore explore;
    private RefSettings settings;
    private RefProfile profile;

    private static final String[] NAV_ICONS = {"rf_home", "rf_compass", "rf_settings", "rf_profile"};
    private static final String[] NAV_LABELS = {"Home", "Explore", "Settings", "Profile"};

    public RefShell(Activity activity) {
        this.activity = activity;
        this.p = Palette.of(activity);
        int saved = activity.getSharedPreferences("pandal_prefs", 0).getInt("ref_tab", 0);
        this.current = (saved >= 0 && saved <= 3) ? saved : 0;
        this.root = new FrameLayout(activity);
        this.content = new FrameLayout(activity);
        this.navHost = new FrameLayout(activity);
        this.navBar = new LinearLayout(activity);
    }

    public View build() {
        root.setBackground(Ref.vertical(p.bgTop, p.bgBottom));
        root.setClipChildren(false);
        root.setClipToPadding(false);

        content.setClipChildren(false);
        root.addView(content, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        navHost.setClipChildren(false);
        FrameLayout.LayoutParams navHostParams = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        navHostParams.gravity = Gravity.BOTTOM;
        navHostParams.bottomMargin = Ref.dp(activity, 12);
        navHostParams.leftMargin = Ref.dp(activity, 16);
        navHostParams.rightMargin = Ref.dp(activity, 16);
        root.addView(navHost, navHostParams);

        navBar.setOrientation(LinearLayout.HORIZONTAL);
        navBar.setGravity(Gravity.CENTER);
        navBar.setBackground(Ref.round(p.card, activity, 21));
        navBar.setElevation(Ref.dp(activity, 10));
        navBar.setPadding(Ref.dp(activity, 6), 0, Ref.dp(activity, 6), 0);
        navBar.setClipToOutline(false);
        navHost.addView(navBar, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ref.dp(activity, 64)));

        for (int i = 0; i < 4; i++) {
            final int index = i;
            LinearLayout item = Ref.column(activity);
            item.setGravity(Gravity.CENTER);
            item.setClickable(true);
            item.setBackgroundColor(Color.TRANSPARENT);

            ImageView icon = Ref.icon(activity, NAV_ICONS[i], 21f, p.navInactive);
            item.addView(icon, new LinearLayout.LayoutParams(
                    Ref.dp(activity, 21), Ref.dp(activity, 21)));

            TextView label = Ref.medium(activity, NAV_LABELS[i], 9f, p.navInactive);
            LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            labelParams.topMargin = Ref.dp(activity, 3);
            item.addView(label, labelParams);

            navIcons[i] = icon;
            navLabels[i] = label;

            item.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (AppPrefs.haptics()) {
                        v.performHapticFeedback(android.view.HapticFeedbackConstants.VIRTUAL_KEY);
                    }
                    select(index);
                }
            });

            navBar.addView(item, new LinearLayout.LayoutParams(0,
                    ViewGroup.LayoutParams.MATCH_PARENT, 1f));
        }

        root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @Override
            public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                int top = insets.getSystemWindowInsetTop();
                bottomInset = insets.getSystemWindowInsetBottom();
                v.setPadding(0, top, 0, 0);
                FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) navHost.getLayoutParams();
                params.bottomMargin = Ref.dp(activity, 12) + bottomInset;
                navHost.setLayoutParams(params);
                content.setPadding(0, 0, 0, Ref.dp(activity, 64 + 26) + bottomInset);
                return insets;
            }
        });

        select(current);
        return root;
    }

    public void select(int index) {
        if (index == current && tabs[index] != null) return;
        View previous = tabs[current];
        if (previous != null) {
            content.removeView(previous);
        }
        View next = tabs[index];
        if (next == null) {
            next = create(index);
            tabs[index] = next;
        }
        content.addView(next, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        current = index;
        activity.getSharedPreferences("pandal_prefs", 0).edit().putInt("ref_tab", index).apply();
        paintNav();

        if (!AppPrefs.reduceMotion() && previous != null) {
            next.setAlpha(0f);
            next.setTranslationY(Ref.dp(activity, 7));
            next.animate().alpha(1f).translationY(0f)
                    .setDuration(AppPrefs.scaledDuration(190)).start();
        } else {
            next.setAlpha(1f);
            next.setTranslationY(0f);
        }
    }

    private View create(int index) {
        switch (index) {
            case 0:
                home = new RefHome(activity, p, host);
                return home.build();
            case 1:
                explore = new RefExplore(activity, p, host);
                return explore.build();
            case 2:
                settings = new RefSettings(activity, p, host);
                return settings.build();
            default:
                profile = new RefProfile(activity, p, host);
                return profile.build();
        }
    }

    private void paintNav() {
        for (int i = 0; i < 4; i++) {
            boolean active = i == current;
            navIcons[i].setColorFilter(active ? p.primary : p.navInactive);
            navLabels[i].setTextColor(active ? p.primary : p.navInactive);
        }
    }

    public boolean onBack() {
        if (current == 1 && explore != null && explore.onBack()) return true;
        if (current != 0) {
            select(0);
            return true;
        }
        return false;
    }

    private final Host host = new Host() {
        @Override
        public void openHome() {
            select(0);
        }

        @Override
        public void openSearch() {
            select(1);
            if (explore != null) explore.showSearch();
        }

        @Override
        public void openTrail(String trail) {
            select(1);
            if (explore != null) explore.showTrail(trail);
        }

        @Override
        public void openPandal(RefData.Pandal pandal) {
            select(1);
            if (explore != null) explore.showDetailRoot(pandal);
        }

        @Override
        public void openProfile() {
            select(3);
        }
    };
}
