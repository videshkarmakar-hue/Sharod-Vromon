package com.example.ui.screens;

import androidx.compose.ui.graphics.vector.ImageVector;
import com.example.data.TrailType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainPandalScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/example/ui/screens/TrailNavItem;", "", "trailType", "Lcom/example/data/TrailType;", "title", "", "bengaliTitle", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;)V", "getTrailType", "()Lcom/example/data/TrailType;", "getTitle", "()Ljava/lang/String;", "getBengaliTitle", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TrailNavItem {
    public static final int $stable = 0;
    private final String bengaliTitle;
    private final ImageVector icon;
    private final String title;
    private final TrailType trailType;

    public static /* synthetic */ TrailNavItem copy$default(TrailNavItem trailNavItem, TrailType trailType, String str, String str2, ImageVector imageVector, int i, Object obj) {
        if ((i & 1) != 0) {
            trailType = trailNavItem.trailType;
        }
        if ((i & 2) != 0) {
            str = trailNavItem.title;
        }
        if ((i & 4) != 0) {
            str2 = trailNavItem.bengaliTitle;
        }
        if ((i & 8) != 0) {
            imageVector = trailNavItem.icon;
        }
        return trailNavItem.copy(trailType, str, str2, imageVector);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TrailType getTrailType() {
        return this.trailType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBengaliTitle() {
        return this.bengaliTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    public final TrailNavItem copy(TrailType trailType, String title, String bengaliTitle, ImageVector icon) {
        Intrinsics.checkNotNullParameter(trailType, "trailType");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(bengaliTitle, "bengaliTitle");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new TrailNavItem(trailType, title, bengaliTitle, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrailNavItem)) {
            return false;
        }
        TrailNavItem trailNavItem = (TrailNavItem) other;
        return this.trailType == trailNavItem.trailType && Intrinsics.areEqual(this.title, trailNavItem.title) && Intrinsics.areEqual(this.bengaliTitle, trailNavItem.bengaliTitle) && Intrinsics.areEqual(this.icon, trailNavItem.icon);
    }

    public int hashCode() {
        return (((((this.trailType.hashCode() * 31) + this.title.hashCode()) * 31) + this.bengaliTitle.hashCode()) * 31) + this.icon.hashCode();
    }

    public String toString() {
        return "TrailNavItem(trailType=" + this.trailType + ", title=" + this.title + ", bengaliTitle=" + this.bengaliTitle + ", icon=" + this.icon + ")";
    }

    public TrailNavItem(TrailType trailType, String title, String bengaliTitle, ImageVector icon) {
        Intrinsics.checkNotNullParameter(trailType, "trailType");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(bengaliTitle, "bengaliTitle");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.trailType = trailType;
        this.title = title;
        this.bengaliTitle = bengaliTitle;
        this.icon = icon;
    }

    public final TrailType getTrailType() {
        return this.trailType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBengaliTitle() {
        return this.bengaliTitle;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }
}
