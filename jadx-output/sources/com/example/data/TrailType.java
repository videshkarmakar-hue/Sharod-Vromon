package com.example.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PandalData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/example/data/TrailType;", "", "title", "", "bengaliTitle", "iconName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBengaliTitle", "getIconName", "NORTH_KOLKATA", "SOUTH_KOLKATA", "KOLKATA_THEME_2026", "BONEDI_BARI", "METRO_ROUTES", "LOCAL_TRAINS", "KALYANI", "ABOUT", "HELP_FEEDBACK", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum TrailType {
    NORTH_KOLKATA("North Kolkata", "", "north"),
    SOUTH_KOLKATA("South Kolkata", "", "south"),
    KOLKATA_THEME_2026("Kolkata Theme Pandal (2026)", "", "theme"),
    BONEDI_BARI("BONEDI BARIR PUJO", "", "heritage"),
    METRO_ROUTES("Near Metro", "", "metro"),
    LOCAL_TRAINS("Local Train Guide", "", "train"),
    KALYANI("Kalyani Puja", "", "kalyani"),
    ABOUT("About Creator", "", "about"),
    HELP_FEEDBACK("Help & Improvement", "", "help");

    private final String bengaliTitle;
    private final String iconName;
    private final String title;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<TrailType> getEntries() {
        return $ENTRIES;
    }

    TrailType(String title, String bengaliTitle, String iconName) {
        this.title = title;
        this.bengaliTitle = bengaliTitle;
        this.iconName = iconName;
    }

    /* synthetic */ TrailType(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    public final String getBengaliTitle() {
        return this.bengaliTitle;
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final String getTitle() {
        return this.title;
    }
}
