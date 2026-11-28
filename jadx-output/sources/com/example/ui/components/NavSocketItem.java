package com.example.ui.components;

import androidx.compose.ui.graphics.vector.ImageVector;
import com.example.data.TrailType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreativeNavigationBar.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006$"}, d2 = {"Lcom/example/ui/components/NavSocketItem;", "", "slotIndex", "", "trailType", "Lcom/example/data/TrailType;", "label", "", "iconFilled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "iconOutlined", "contentDescription", "<init>", "(ILcom/example/data/TrailType;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;)V", "getSlotIndex", "()I", "getTrailType", "()Lcom/example/data/TrailType;", "getLabel", "()Ljava/lang/String;", "getIconFilled", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getIconOutlined", "getContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NavSocketItem {
    public static final int $stable = 0;
    private final String contentDescription;
    private final ImageVector iconFilled;
    private final ImageVector iconOutlined;
    private final String label;
    private final int slotIndex;
    private final TrailType trailType;

    public static /* synthetic */ NavSocketItem copy$default(NavSocketItem navSocketItem, int i, TrailType trailType, String str, ImageVector imageVector, ImageVector imageVector2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = navSocketItem.slotIndex;
        }
        if ((i2 & 2) != 0) {
            trailType = navSocketItem.trailType;
        }
        if ((i2 & 4) != 0) {
            str = navSocketItem.label;
        }
        if ((i2 & 8) != 0) {
            imageVector = navSocketItem.iconFilled;
        }
        if ((i2 & 16) != 0) {
            imageVector2 = navSocketItem.iconOutlined;
        }
        if ((i2 & 32) != 0) {
            str2 = navSocketItem.contentDescription;
        }
        ImageVector imageVector3 = imageVector2;
        String str3 = str2;
        return navSocketItem.copy(i, trailType, str, imageVector, imageVector3, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSlotIndex() {
        return this.slotIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TrailType getTrailType() {
        return this.trailType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageVector getIconFilled() {
        return this.iconFilled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ImageVector getIconOutlined() {
        return this.iconOutlined;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final NavSocketItem copy(int slotIndex, TrailType trailType, String label, ImageVector iconFilled, ImageVector iconOutlined, String contentDescription) {
        Intrinsics.checkNotNullParameter(trailType, "trailType");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(iconFilled, "iconFilled");
        Intrinsics.checkNotNullParameter(iconOutlined, "iconOutlined");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        return new NavSocketItem(slotIndex, trailType, label, iconFilled, iconOutlined, contentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavSocketItem)) {
            return false;
        }
        NavSocketItem navSocketItem = (NavSocketItem) other;
        return this.slotIndex == navSocketItem.slotIndex && this.trailType == navSocketItem.trailType && Intrinsics.areEqual(this.label, navSocketItem.label) && Intrinsics.areEqual(this.iconFilled, navSocketItem.iconFilled) && Intrinsics.areEqual(this.iconOutlined, navSocketItem.iconOutlined) && Intrinsics.areEqual(this.contentDescription, navSocketItem.contentDescription);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.slotIndex) * 31) + this.trailType.hashCode()) * 31) + this.label.hashCode()) * 31) + this.iconFilled.hashCode()) * 31) + this.iconOutlined.hashCode()) * 31) + this.contentDescription.hashCode();
    }

    public String toString() {
        return "NavSocketItem(slotIndex=" + this.slotIndex + ", trailType=" + this.trailType + ", label=" + this.label + ", iconFilled=" + this.iconFilled + ", iconOutlined=" + this.iconOutlined + ", contentDescription=" + this.contentDescription + ")";
    }

    public NavSocketItem(int slotIndex, TrailType trailType, String label, ImageVector iconFilled, ImageVector iconOutlined, String contentDescription) {
        Intrinsics.checkNotNullParameter(trailType, "trailType");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(iconFilled, "iconFilled");
        Intrinsics.checkNotNullParameter(iconOutlined, "iconOutlined");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.slotIndex = slotIndex;
        this.trailType = trailType;
        this.label = label;
        this.iconFilled = iconFilled;
        this.iconOutlined = iconOutlined;
        this.contentDescription = contentDescription;
    }

    public final int getSlotIndex() {
        return this.slotIndex;
    }

    public final TrailType getTrailType() {
        return this.trailType;
    }

    public final String getLabel() {
        return this.label;
    }

    public final ImageVector getIconFilled() {
        return this.iconFilled;
    }

    public final ImageVector getIconOutlined() {
        return this.iconOutlined;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }
}
