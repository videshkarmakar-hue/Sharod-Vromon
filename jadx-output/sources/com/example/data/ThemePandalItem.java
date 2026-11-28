package com.example.data;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThemePandalData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006'"}, d2 = {"Lcom/example/data/ThemePandalItem;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "bengaliName", "theme", "zone", "nearestMetro", "highlight", "mapQuery", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getBengaliName", "getTheme", "getZone", "getNearestMetro", "getHighlight", "getMapQuery", "toPandalItem", "Lcom/example/data/PandalItem;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ThemePandalItem {
    public static final int $stable = 0;
    private final String bengaliName;
    private final String highlight;
    private final String id;
    private final String mapQuery;
    private final String name;
    private final String nearestMetro;
    private final String theme;
    private final String zone;

    public static /* synthetic */ ThemePandalItem copy$default(ThemePandalItem themePandalItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = themePandalItem.id;
        }
        if ((i & 2) != 0) {
            str2 = themePandalItem.name;
        }
        if ((i & 4) != 0) {
            str3 = themePandalItem.bengaliName;
        }
        if ((i & 8) != 0) {
            str4 = themePandalItem.theme;
        }
        if ((i & 16) != 0) {
            str5 = themePandalItem.zone;
        }
        if ((i & 32) != 0) {
            str6 = themePandalItem.nearestMetro;
        }
        if ((i & 64) != 0) {
            str7 = themePandalItem.highlight;
        }
        if ((i & 128) != 0) {
            str8 = themePandalItem.mapQuery;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return themePandalItem.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBengaliName() {
        return this.bengaliName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getZone() {
        return this.zone;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNearestMetro() {
        return this.nearestMetro;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getHighlight() {
        return this.highlight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMapQuery() {
        return this.mapQuery;
    }

    public final ThemePandalItem copy(String id, String name, String bengaliName, String theme, String zone, String nearestMetro, String highlight, String mapQuery) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bengaliName, "bengaliName");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(nearestMetro, "nearestMetro");
        Intrinsics.checkNotNullParameter(highlight, "highlight");
        Intrinsics.checkNotNullParameter(mapQuery, "mapQuery");
        return new ThemePandalItem(id, name, bengaliName, theme, zone, nearestMetro, highlight, mapQuery);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemePandalItem)) {
            return false;
        }
        ThemePandalItem themePandalItem = (ThemePandalItem) other;
        return Intrinsics.areEqual(this.id, themePandalItem.id) && Intrinsics.areEqual(this.name, themePandalItem.name) && Intrinsics.areEqual(this.bengaliName, themePandalItem.bengaliName) && Intrinsics.areEqual(this.theme, themePandalItem.theme) && Intrinsics.areEqual(this.zone, themePandalItem.zone) && Intrinsics.areEqual(this.nearestMetro, themePandalItem.nearestMetro) && Intrinsics.areEqual(this.highlight, themePandalItem.highlight) && Intrinsics.areEqual(this.mapQuery, themePandalItem.mapQuery);
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.bengaliName.hashCode()) * 31) + this.theme.hashCode()) * 31) + this.zone.hashCode()) * 31) + this.nearestMetro.hashCode()) * 31) + this.highlight.hashCode()) * 31) + this.mapQuery.hashCode();
    }

    public String toString() {
        return "ThemePandalItem(id=" + this.id + ", name=" + this.name + ", bengaliName=" + this.bengaliName + ", theme=" + this.theme + ", zone=" + this.zone + ", nearestMetro=" + this.nearestMetro + ", highlight=" + this.highlight + ", mapQuery=" + this.mapQuery + ")";
    }

    public ThemePandalItem(String id, String name, String bengaliName, String theme, String zone, String nearestMetro, String highlight, String mapQuery) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bengaliName, "bengaliName");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(nearestMetro, "nearestMetro");
        Intrinsics.checkNotNullParameter(highlight, "highlight");
        Intrinsics.checkNotNullParameter(mapQuery, "mapQuery");
        this.id = id;
        this.name = name;
        this.bengaliName = bengaliName;
        this.theme = theme;
        this.zone = zone;
        this.nearestMetro = nearestMetro;
        this.highlight = highlight;
        this.mapQuery = mapQuery;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ThemePandalItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str9;
        String str10;
        if ((i & 4) == 0) {
            str9 = str3;
        } else {
            str9 = "";
        }
        if ((i & 128) == 0) {
            str10 = str8;
        } else {
            str10 = str2 + ", " + str5 + ", Kolkata";
        }
        this(str, str2, str9, str4, str5, str6, str7, str10);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getBengaliName() {
        return this.bengaliName;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final String getZone() {
        return this.zone;
    }

    public final String getNearestMetro() {
        return this.nearestMetro;
    }

    public final String getHighlight() {
        return this.highlight;
    }

    public final String getMapQuery() {
        return this.mapQuery;
    }

    public final PandalItem toPandalItem() {
        return new PandalItem(this.id, this.name, this.zone, TrailType.KOLKATA_THEME_2026, this.nearestMetro, this.mapQuery, "Theme 2026: " + this.theme + " — " + this.highlight, null, null, true, 384, null);
    }
}
