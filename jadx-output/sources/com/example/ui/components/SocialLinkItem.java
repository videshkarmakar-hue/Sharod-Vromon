package com.example.ui.components;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AboutMeSection.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006$"}, d2 = {"Lcom/example/ui/components/SocialLinkItem;", "", "title", "", "handle", ImagesContract.URL, "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "brandTint", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getHandle", "getUrl", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getBrandTint-0d7_KjU", "()J", "J", "component1", "component2", "component3", "component4", "component5", "component5-0d7_KjU", "copy", "copy-xwkQ0AY", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;J)Lcom/example/ui/components/SocialLinkItem;", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SocialLinkItem {
    public static final int $stable = 0;
    private final long brandTint;
    private final String handle;
    private final ImageVector icon;
    private final String title;
    private final String url;

    public /* synthetic */ SocialLinkItem(String str, String str2, String str3, ImageVector imageVector, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, imageVector, j);
    }

    /* JADX INFO: renamed from: copy-xwkQ0AY$default, reason: not valid java name */
    public static /* synthetic */ SocialLinkItem m6996copyxwkQ0AY$default(SocialLinkItem socialLinkItem, String str, String str2, String str3, ImageVector imageVector, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = socialLinkItem.title;
        }
        if ((i & 2) != 0) {
            str2 = socialLinkItem.handle;
        }
        if ((i & 4) != 0) {
            str3 = socialLinkItem.url;
        }
        if ((i & 8) != 0) {
            imageVector = socialLinkItem.icon;
        }
        if ((i & 16) != 0) {
            j = socialLinkItem.brandTint;
        }
        long j2 = j;
        return socialLinkItem.m6998copyxwkQ0AY(str, str2, str3, imageVector, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHandle() {
        return this.handle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getBrandTint() {
        return this.brandTint;
    }

    /* JADX INFO: renamed from: copy-xwkQ0AY, reason: not valid java name */
    public final SocialLinkItem m6998copyxwkQ0AY(String title, String handle, String url, ImageVector icon, long brandTint) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new SocialLinkItem(title, handle, url, icon, brandTint, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialLinkItem)) {
            return false;
        }
        SocialLinkItem socialLinkItem = (SocialLinkItem) other;
        return Intrinsics.areEqual(this.title, socialLinkItem.title) && Intrinsics.areEqual(this.handle, socialLinkItem.handle) && Intrinsics.areEqual(this.url, socialLinkItem.url) && Intrinsics.areEqual(this.icon, socialLinkItem.icon) && Color.m4160equalsimpl0(this.brandTint, socialLinkItem.brandTint);
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.handle.hashCode()) * 31) + this.url.hashCode()) * 31) + this.icon.hashCode()) * 31) + Color.m4166hashCodeimpl(this.brandTint);
    }

    public String toString() {
        return "SocialLinkItem(title=" + this.title + ", handle=" + this.handle + ", url=" + this.url + ", icon=" + this.icon + ", brandTint=" + Color.m4167toStringimpl(this.brandTint) + ")";
    }

    private SocialLinkItem(String title, String handle, String url, ImageVector icon, long brandTint) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.title = title;
        this.handle = handle;
        this.url = url;
        this.icon = icon;
        this.brandTint = brandTint;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getHandle() {
        return this.handle;
    }

    public final String getUrl() {
        return this.url;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getBrandTint-0d7_KjU, reason: not valid java name */
    public final long m6999getBrandTint0d7_KjU() {
        return this.brandTint;
    }
}
