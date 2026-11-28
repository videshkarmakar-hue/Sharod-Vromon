package com.example.data.update;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateManifest.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/example/data/update/UpdateManifest;", "", "versionName", "", "versionCode", "", "downloadUrl", "releaseNotes", "", "mandatory", "", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/util/List;Z)V", "getVersionName", "()Ljava/lang/String;", "getVersionCode", "()J", "getDownloadUrl", "getReleaseNotes", "()Ljava/util/List;", "getMandatory", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpdateManifest {
    public static final int $stable = 8;
    private final String downloadUrl;
    private final boolean mandatory;
    private final List<String> releaseNotes;
    private final long versionCode;
    private final String versionName;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateManifest copy$default(UpdateManifest updateManifest, String str, long j, String str2, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateManifest.versionName;
        }
        if ((i & 2) != 0) {
            j = updateManifest.versionCode;
        }
        if ((i & 4) != 0) {
            str2 = updateManifest.downloadUrl;
        }
        if ((i & 8) != 0) {
            list = updateManifest.releaseNotes;
        }
        if ((i & 16) != 0) {
            z = updateManifest.mandatory;
        }
        boolean z2 = z;
        String str3 = str2;
        return updateManifest.copy(str, j, str3, list, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getVersionCode() {
        return this.versionCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final List<String> component4() {
        return this.releaseNotes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getMandatory() {
        return this.mandatory;
    }

    public final UpdateManifest copy(String versionName, long versionCode, String downloadUrl, List<String> releaseNotes, boolean mandatory) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(releaseNotes, "releaseNotes");
        return new UpdateManifest(versionName, versionCode, downloadUrl, releaseNotes, mandatory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateManifest)) {
            return false;
        }
        UpdateManifest updateManifest = (UpdateManifest) other;
        return Intrinsics.areEqual(this.versionName, updateManifest.versionName) && this.versionCode == updateManifest.versionCode && Intrinsics.areEqual(this.downloadUrl, updateManifest.downloadUrl) && Intrinsics.areEqual(this.releaseNotes, updateManifest.releaseNotes) && this.mandatory == updateManifest.mandatory;
    }

    public int hashCode() {
        return (((((((this.versionName.hashCode() * 31) + Long.hashCode(this.versionCode)) * 31) + this.downloadUrl.hashCode()) * 31) + this.releaseNotes.hashCode()) * 31) + Boolean.hashCode(this.mandatory);
    }

    public String toString() {
        return "UpdateManifest(versionName=" + this.versionName + ", versionCode=" + this.versionCode + ", downloadUrl=" + this.downloadUrl + ", releaseNotes=" + this.releaseNotes + ", mandatory=" + this.mandatory + ")";
    }

    public UpdateManifest(String versionName, long versionCode, String downloadUrl, List<String> releaseNotes, boolean mandatory) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(releaseNotes, "releaseNotes");
        this.versionName = versionName;
        this.versionCode = versionCode;
        this.downloadUrl = downloadUrl;
        this.releaseNotes = releaseNotes;
        this.mandatory = mandatory;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UpdateManifest(String str, long j, String str2, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        if ((i & 16) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        this(str, j, str2, list, z2);
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final List<String> getReleaseNotes() {
        return this.releaseNotes;
    }

    public final boolean getMandatory() {
        return this.mandatory;
    }
}
