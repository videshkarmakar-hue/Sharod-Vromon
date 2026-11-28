package com.example.data.update;

import android.net.Uri;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateState.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/example/data/update/UpdateDownloadState;", "", "Idle", "Downloading", "Validating", "ReadyToInstall", "Error", "Lcom/example/data/update/UpdateDownloadState$Downloading;", "Lcom/example/data/update/UpdateDownloadState$Error;", "Lcom/example/data/update/UpdateDownloadState$Idle;", "Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;", "Lcom/example/data/update/UpdateDownloadState$Validating;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UpdateDownloadState {

    /* JADX INFO: compiled from: UpdateState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/data/update/UpdateDownloadState$Idle;", "Lcom/example/data/update/UpdateDownloadState;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Idle implements UpdateDownloadState {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        private Idle() {
        }
    }

    /* JADX INFO: compiled from: UpdateState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/example/data/update/UpdateDownloadState$Downloading;", "Lcom/example/data/update/UpdateDownloadState;", "bytesDownloaded", "", "totalBytes", "percentage", "", "<init>", "(JJLjava/lang/Integer;)V", "getBytesDownloaded", "()J", "getTotalBytes", "getPercentage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(JJLjava/lang/Integer;)Lcom/example/data/update/UpdateDownloadState$Downloading;", "equals", "", "other", "", "hashCode", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Downloading implements UpdateDownloadState {
        public static final int $stable = 0;
        private final long bytesDownloaded;
        private final Integer percentage;
        private final long totalBytes;

        public static /* synthetic */ Downloading copy$default(Downloading downloading, long j, long j2, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                j = downloading.bytesDownloaded;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = downloading.totalBytes;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                num = downloading.percentage;
            }
            return downloading.copy(j3, j4, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getBytesDownloaded() {
            return this.bytesDownloaded;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTotalBytes() {
            return this.totalBytes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getPercentage() {
            return this.percentage;
        }

        public final Downloading copy(long bytesDownloaded, long totalBytes, Integer percentage) {
            return new Downloading(bytesDownloaded, totalBytes, percentage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Downloading)) {
                return false;
            }
            Downloading downloading = (Downloading) other;
            return this.bytesDownloaded == downloading.bytesDownloaded && this.totalBytes == downloading.totalBytes && Intrinsics.areEqual(this.percentage, downloading.percentage);
        }

        public int hashCode() {
            return (((Long.hashCode(this.bytesDownloaded) * 31) + Long.hashCode(this.totalBytes)) * 31) + (this.percentage == null ? 0 : this.percentage.hashCode());
        }

        public String toString() {
            return "Downloading(bytesDownloaded=" + this.bytesDownloaded + ", totalBytes=" + this.totalBytes + ", percentage=" + this.percentage + ")";
        }

        public Downloading(long bytesDownloaded, long totalBytes, Integer percentage) {
            this.bytesDownloaded = bytesDownloaded;
            this.totalBytes = totalBytes;
            this.percentage = percentage;
        }

        public final long getBytesDownloaded() {
            return this.bytesDownloaded;
        }

        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final Integer getPercentage() {
            return this.percentage;
        }
    }

    /* JADX INFO: compiled from: UpdateState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/example/data/update/UpdateDownloadState$Validating;", "Lcom/example/data/update/UpdateDownloadState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Validating implements UpdateDownloadState {
        public static final int $stable = 0;
        private final String message;

        public static /* synthetic */ Validating copy$default(Validating validating, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = validating.message;
            }
            return validating.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Validating copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Validating(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Validating) && Intrinsics.areEqual(this.message, ((Validating) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "Validating(message=" + this.message + ")";
        }

        public Validating(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: UpdateState.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;", "Lcom/example/data/update/UpdateDownloadState;", "apkUri", "Landroid/net/Uri;", "apkFile", "Ljava/io/File;", "<init>", "(Landroid/net/Uri;Ljava/io/File;)V", "getApkUri", "()Landroid/net/Uri;", "getApkFile", "()Ljava/io/File;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReadyToInstall implements UpdateDownloadState {
        public static final int $stable = 8;
        private final File apkFile;
        private final Uri apkUri;

        public static /* synthetic */ ReadyToInstall copy$default(ReadyToInstall readyToInstall, Uri uri, File file, int i, Object obj) {
            if ((i & 1) != 0) {
                uri = readyToInstall.apkUri;
            }
            if ((i & 2) != 0) {
                file = readyToInstall.apkFile;
            }
            return readyToInstall.copy(uri, file);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Uri getApkUri() {
            return this.apkUri;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final File getApkFile() {
            return this.apkFile;
        }

        public final ReadyToInstall copy(Uri apkUri, File apkFile) {
            Intrinsics.checkNotNullParameter(apkUri, "apkUri");
            Intrinsics.checkNotNullParameter(apkFile, "apkFile");
            return new ReadyToInstall(apkUri, apkFile);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReadyToInstall)) {
                return false;
            }
            ReadyToInstall readyToInstall = (ReadyToInstall) other;
            return Intrinsics.areEqual(this.apkUri, readyToInstall.apkUri) && Intrinsics.areEqual(this.apkFile, readyToInstall.apkFile);
        }

        public int hashCode() {
            return (this.apkUri.hashCode() * 31) + this.apkFile.hashCode();
        }

        public String toString() {
            return "ReadyToInstall(apkUri=" + this.apkUri + ", apkFile=" + this.apkFile + ")";
        }

        public ReadyToInstall(Uri apkUri, File apkFile) {
            Intrinsics.checkNotNullParameter(apkUri, "apkUri");
            Intrinsics.checkNotNullParameter(apkFile, "apkFile");
            this.apkUri = apkUri;
            this.apkFile = apkFile;
        }

        public final Uri getApkUri() {
            return this.apkUri;
        }

        public final File getApkFile() {
            return this.apkFile;
        }
    }

    /* JADX INFO: compiled from: UpdateState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/example/data/update/UpdateDownloadState$Error;", "Lcom/example/data/update/UpdateDownloadState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error implements UpdateDownloadState {
        public static final int $stable = 0;
        private final String message;

        public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = error.message;
            }
            return error.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Error copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.message + ")";
        }

        public Error(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }
    }
}
