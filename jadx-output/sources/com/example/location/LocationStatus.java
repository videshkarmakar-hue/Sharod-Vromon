package com.example.location;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LocationHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/example/location/LocationStatus;", "", "<init>", "()V", "Granted", "Denied", "PermanentlyDenied", "GpsDisabled", "PlayServicesUnavailable", "Lcom/example/location/LocationStatus$Denied;", "Lcom/example/location/LocationStatus$GpsDisabled;", "Lcom/example/location/LocationStatus$Granted;", "Lcom/example/location/LocationStatus$PermanentlyDenied;", "Lcom/example/location/LocationStatus$PlayServicesUnavailable;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LocationStatus {
    public static final int $stable = 0;

    public /* synthetic */ LocationStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: LocationHelper.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/example/location/LocationStatus$Granted;", "Lcom/example/location/LocationStatus;", "isPrecise", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Granted extends LocationStatus {
        public static final int $stable = 0;
        private final boolean isPrecise;

        public static /* synthetic */ Granted copy$default(Granted granted, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = granted.isPrecise;
            }
            return granted.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsPrecise() {
            return this.isPrecise;
        }

        public final Granted copy(boolean isPrecise) {
            return new Granted(isPrecise);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Granted) && this.isPrecise == ((Granted) other).isPrecise;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPrecise);
        }

        public String toString() {
            return "Granted(isPrecise=" + this.isPrecise + ")";
        }

        public Granted(boolean isPrecise) {
            super(null);
            this.isPrecise = isPrecise;
        }

        public final boolean isPrecise() {
            return this.isPrecise;
        }
    }

    private LocationStatus() {
    }

    /* JADX INFO: compiled from: LocationHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/location/LocationStatus$Denied;", "Lcom/example/location/LocationStatus;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Denied extends LocationStatus {
        public static final int $stable = 0;
        public static final Denied INSTANCE = new Denied();

        private Denied() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LocationHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/location/LocationStatus$PermanentlyDenied;", "Lcom/example/location/LocationStatus;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PermanentlyDenied extends LocationStatus {
        public static final int $stable = 0;
        public static final PermanentlyDenied INSTANCE = new PermanentlyDenied();

        private PermanentlyDenied() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LocationHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/location/LocationStatus$GpsDisabled;", "Lcom/example/location/LocationStatus;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GpsDisabled extends LocationStatus {
        public static final int $stable = 0;
        public static final GpsDisabled INSTANCE = new GpsDisabled();

        private GpsDisabled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LocationHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/location/LocationStatus$PlayServicesUnavailable;", "Lcom/example/location/LocationStatus;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PlayServicesUnavailable extends LocationStatus {
        public static final int $stable = 0;
        public static final PlayServicesUnavailable INSTANCE = new PlayServicesUnavailable();

        private PlayServicesUnavailable() {
            super(null);
        }
    }
}
