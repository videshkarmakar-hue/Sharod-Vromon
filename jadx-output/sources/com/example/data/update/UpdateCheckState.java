package com.example.data.update;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateState.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/example/data/update/UpdateCheckState;", "", "Idle", "Checking", "UpToDate", "UpdateAvailable", "Error", "Lcom/example/data/update/UpdateCheckState$Checking;", "Lcom/example/data/update/UpdateCheckState$Error;", "Lcom/example/data/update/UpdateCheckState$Idle;", "Lcom/example/data/update/UpdateCheckState$UpToDate;", "Lcom/example/data/update/UpdateCheckState$UpdateAvailable;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UpdateCheckState {

    /* JADX INFO: compiled from: UpdateState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/data/update/UpdateCheckState$Idle;", "Lcom/example/data/update/UpdateCheckState;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Idle implements UpdateCheckState {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        private Idle() {
        }
    }

    /* JADX INFO: compiled from: UpdateState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/data/update/UpdateCheckState$Checking;", "Lcom/example/data/update/UpdateCheckState;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Checking implements UpdateCheckState {
        public static final int $stable = 0;
        public static final Checking INSTANCE = new Checking();

        private Checking() {
        }
    }

    /* JADX INFO: compiled from: UpdateState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/example/data/update/UpdateCheckState$UpToDate;", "Lcom/example/data/update/UpdateCheckState;", "currentVersionName", "", "currentVersionCode", "", "<init>", "(Ljava/lang/String;J)V", "getCurrentVersionName", "()Ljava/lang/String;", "getCurrentVersionCode", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UpToDate implements UpdateCheckState {
        public static final int $stable = 0;
        private final long currentVersionCode;
        private final String currentVersionName;

        public static /* synthetic */ UpToDate copy$default(UpToDate upToDate, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = upToDate.currentVersionName;
            }
            if ((i & 2) != 0) {
                j = upToDate.currentVersionCode;
            }
            return upToDate.copy(str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCurrentVersionName() {
            return this.currentVersionName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getCurrentVersionCode() {
            return this.currentVersionCode;
        }

        public final UpToDate copy(String currentVersionName, long currentVersionCode) {
            Intrinsics.checkNotNullParameter(currentVersionName, "currentVersionName");
            return new UpToDate(currentVersionName, currentVersionCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpToDate)) {
                return false;
            }
            UpToDate upToDate = (UpToDate) other;
            return Intrinsics.areEqual(this.currentVersionName, upToDate.currentVersionName) && this.currentVersionCode == upToDate.currentVersionCode;
        }

        public int hashCode() {
            return (this.currentVersionName.hashCode() * 31) + Long.hashCode(this.currentVersionCode);
        }

        public String toString() {
            return "UpToDate(currentVersionName=" + this.currentVersionName + ", currentVersionCode=" + this.currentVersionCode + ")";
        }

        public UpToDate(String currentVersionName, long currentVersionCode) {
            Intrinsics.checkNotNullParameter(currentVersionName, "currentVersionName");
            this.currentVersionName = currentVersionName;
            this.currentVersionCode = currentVersionCode;
        }

        public final String getCurrentVersionName() {
            return this.currentVersionName;
        }

        public final long getCurrentVersionCode() {
            return this.currentVersionCode;
        }
    }

    /* JADX INFO: compiled from: UpdateState.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/example/data/update/UpdateCheckState$UpdateAvailable;", "Lcom/example/data/update/UpdateCheckState;", "manifest", "Lcom/example/data/update/UpdateManifest;", "currentVersionName", "", "currentVersionCode", "", "<init>", "(Lcom/example/data/update/UpdateManifest;Ljava/lang/String;J)V", "getManifest", "()Lcom/example/data/update/UpdateManifest;", "getCurrentVersionName", "()Ljava/lang/String;", "getCurrentVersionCode", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UpdateAvailable implements UpdateCheckState {
        public static final int $stable = 8;
        private final long currentVersionCode;
        private final String currentVersionName;
        private final UpdateManifest manifest;

        public static /* synthetic */ UpdateAvailable copy$default(UpdateAvailable updateAvailable, UpdateManifest updateManifest, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                updateManifest = updateAvailable.manifest;
            }
            if ((i & 2) != 0) {
                str = updateAvailable.currentVersionName;
            }
            if ((i & 4) != 0) {
                j = updateAvailable.currentVersionCode;
            }
            return updateAvailable.copy(updateManifest, str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UpdateManifest getManifest() {
            return this.manifest;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCurrentVersionName() {
            return this.currentVersionName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getCurrentVersionCode() {
            return this.currentVersionCode;
        }

        public final UpdateAvailable copy(UpdateManifest manifest, String currentVersionName, long currentVersionCode) {
            Intrinsics.checkNotNullParameter(manifest, "manifest");
            Intrinsics.checkNotNullParameter(currentVersionName, "currentVersionName");
            return new UpdateAvailable(manifest, currentVersionName, currentVersionCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateAvailable)) {
                return false;
            }
            UpdateAvailable updateAvailable = (UpdateAvailable) other;
            return Intrinsics.areEqual(this.manifest, updateAvailable.manifest) && Intrinsics.areEqual(this.currentVersionName, updateAvailable.currentVersionName) && this.currentVersionCode == updateAvailable.currentVersionCode;
        }

        public int hashCode() {
            return (((this.manifest.hashCode() * 31) + this.currentVersionName.hashCode()) * 31) + Long.hashCode(this.currentVersionCode);
        }

        public String toString() {
            return "UpdateAvailable(manifest=" + this.manifest + ", currentVersionName=" + this.currentVersionName + ", currentVersionCode=" + this.currentVersionCode + ")";
        }

        public UpdateAvailable(UpdateManifest manifest, String currentVersionName, long currentVersionCode) {
            Intrinsics.checkNotNullParameter(manifest, "manifest");
            Intrinsics.checkNotNullParameter(currentVersionName, "currentVersionName");
            this.manifest = manifest;
            this.currentVersionName = currentVersionName;
            this.currentVersionCode = currentVersionCode;
        }

        public final UpdateManifest getManifest() {
            return this.manifest;
        }

        public final String getCurrentVersionName() {
            return this.currentVersionName;
        }

        public final long getCurrentVersionCode() {
            return this.currentVersionCode;
        }
    }

    /* JADX INFO: compiled from: UpdateState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/example/data/update/UpdateCheckState$Error;", "Lcom/example/data/update/UpdateCheckState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error implements UpdateCheckState {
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
