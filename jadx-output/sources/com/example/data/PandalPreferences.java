package com.example.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PandalPreferences.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\tJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013J\u0006\u0010\u0014\u001a\u00020\rJ\u0006\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\tJ\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013J\u0006\u0010\u0019\u001a\u00020\rJ\u0006\u0010\u001a\u001a\u00020\tJ\u000e\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\tJ\u0006\u0010\u001d\u001a\u00020\tJ\u000e\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\tR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/example/data/PandalPreferences;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "isVisited", "", "pandalId", "", "setVisited", "", "visited", "isItinerary", "setItinerary", "inItinerary", "getAllItinerary", "", "clearItinerary", "isDarkTheme", "setDarkTheme", "isDark", "getAllVisited", "clearAllChecklist", "hasPromptedLocationPermission", "setPromptedLocationPermission", "prompted", "isTheme2026QuickSlotUnlocked", "setTheme2026QuickSlotUnlocked", "unlocked", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PandalPreferences {
    public static final int $stable = 8;
    private final SharedPreferences prefs;

    public PandalPreferences(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("durga_puja_prefs", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
    }

    public final boolean isVisited(String pandalId) {
        Intrinsics.checkNotNullParameter(pandalId, "pandalId");
        return this.prefs.getBoolean("visited_" + pandalId, false);
    }

    public final void setVisited(String pandalId, boolean visited) {
        Intrinsics.checkNotNullParameter(pandalId, "pandalId");
        this.prefs.edit().putBoolean("visited_" + pandalId, visited).apply();
    }

    public final boolean isItinerary(String pandalId) {
        Intrinsics.checkNotNullParameter(pandalId, "pandalId");
        return this.prefs.getBoolean("itinerary_" + pandalId, false);
    }

    public final void setItinerary(String pandalId, boolean inItinerary) {
        Intrinsics.checkNotNullParameter(pandalId, "pandalId");
        this.prefs.edit().putBoolean("itinerary_" + pandalId, inItinerary).apply();
    }

    public final Set<String> getAllItinerary() {
        Set<String> setKeySet = this.prefs.getAll().keySet();
        Set itin = new LinkedHashSet();
        for (String key : setKeySet) {
            Intrinsics.checkNotNull(key);
            if (StringsKt.startsWith$default(key, "itinerary_", false, 2, (Object) null) && this.prefs.getBoolean(key, false)) {
                itin.add(StringsKt.removePrefix(key, (CharSequence) "itinerary_"));
            }
        }
        return itin;
    }

    public final void clearItinerary() {
        SharedPreferences.Editor editor = this.prefs.edit();
        for (String key : this.prefs.getAll().keySet()) {
            Intrinsics.checkNotNull(key);
            if (StringsKt.startsWith$default(key, "itinerary_", false, 2, (Object) null)) {
                editor.remove(key);
            }
        }
        editor.apply();
    }

    public final boolean isDarkTheme() {
        return this.prefs.getBoolean("is_dark_theme", true);
    }

    public final void setDarkTheme(boolean isDark) {
        this.prefs.edit().putBoolean("is_dark_theme", isDark).apply();
    }

    public final Set<String> getAllVisited() {
        Set<String> setKeySet = this.prefs.getAll().keySet();
        Set visited = new LinkedHashSet();
        for (String key : setKeySet) {
            Intrinsics.checkNotNull(key);
            if (StringsKt.startsWith$default(key, "visited_", false, 2, (Object) null) && this.prefs.getBoolean(key, false)) {
                visited.add(StringsKt.removePrefix(key, (CharSequence) "visited_"));
            }
        }
        return visited;
    }

    public final void clearAllChecklist() {
        SharedPreferences.Editor editor = this.prefs.edit();
        for (String key : this.prefs.getAll().keySet()) {
            Intrinsics.checkNotNull(key);
            if (StringsKt.startsWith$default(key, "visited_", false, 2, (Object) null)) {
                editor.remove(key);
            }
        }
        editor.apply();
    }

    public final boolean hasPromptedLocationPermission() {
        return this.prefs.getBoolean("has_prompted_location_permission", false);
    }

    public final void setPromptedLocationPermission(boolean prompted) {
        this.prefs.edit().putBoolean("has_prompted_location_permission", prompted).apply();
    }

    public final boolean isTheme2026QuickSlotUnlocked() {
        return this.prefs.getBoolean("theme_2026_quick_slot_unlocked", false);
    }

    public final void setTheme2026QuickSlotUnlocked(boolean unlocked) {
        this.prefs.edit().putBoolean("theme_2026_quick_slot_unlocked", unlocked).apply();
    }
}
