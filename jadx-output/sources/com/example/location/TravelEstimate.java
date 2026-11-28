package com.example.location;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PandalDistanceHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JY\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\bHÖ\u0001J\t\u0010'\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001a¨\u0006("}, d2 = {"Lcom/example/location/TravelEstimate;", "", "straightDistanceMeters", "", "routeDistanceMeters", "distanceFormatted", "", "walkingMinutes", "", "walkingFormatted", "travelMinutes", "travelFormatted", "isFromGps", "", "<init>", "(FFLjava/lang/String;ILjava/lang/String;ILjava/lang/String;Z)V", "getStraightDistanceMeters", "()F", "getRouteDistanceMeters", "getDistanceFormatted", "()Ljava/lang/String;", "getWalkingMinutes", "()I", "getWalkingFormatted", "getTravelMinutes", "getTravelFormatted", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TravelEstimate {
    public static final int $stable = 0;
    private final String distanceFormatted;
    private final boolean isFromGps;
    private final float routeDistanceMeters;
    private final float straightDistanceMeters;
    private final String travelFormatted;
    private final int travelMinutes;
    private final String walkingFormatted;
    private final int walkingMinutes;

    public static /* synthetic */ TravelEstimate copy$default(TravelEstimate travelEstimate, float f, float f2, String str, int i, String str2, int i2, String str3, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f = travelEstimate.straightDistanceMeters;
        }
        if ((i3 & 2) != 0) {
            f2 = travelEstimate.routeDistanceMeters;
        }
        if ((i3 & 4) != 0) {
            str = travelEstimate.distanceFormatted;
        }
        if ((i3 & 8) != 0) {
            i = travelEstimate.walkingMinutes;
        }
        if ((i3 & 16) != 0) {
            str2 = travelEstimate.walkingFormatted;
        }
        if ((i3 & 32) != 0) {
            i2 = travelEstimate.travelMinutes;
        }
        if ((i3 & 64) != 0) {
            str3 = travelEstimate.travelFormatted;
        }
        if ((i3 & 128) != 0) {
            z = travelEstimate.isFromGps;
        }
        String str4 = str3;
        boolean z2 = z;
        String str5 = str2;
        int i4 = i2;
        return travelEstimate.copy(f, f2, str, i, str5, i4, str4, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getStraightDistanceMeters() {
        return this.straightDistanceMeters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getRouteDistanceMeters() {
        return this.routeDistanceMeters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDistanceFormatted() {
        return this.distanceFormatted;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWalkingMinutes() {
        return this.walkingMinutes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWalkingFormatted() {
        return this.walkingFormatted;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTravelMinutes() {
        return this.travelMinutes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTravelFormatted() {
        return this.travelFormatted;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsFromGps() {
        return this.isFromGps;
    }

    public final TravelEstimate copy(float straightDistanceMeters, float routeDistanceMeters, String distanceFormatted, int walkingMinutes, String walkingFormatted, int travelMinutes, String travelFormatted, boolean isFromGps) {
        Intrinsics.checkNotNullParameter(distanceFormatted, "distanceFormatted");
        Intrinsics.checkNotNullParameter(walkingFormatted, "walkingFormatted");
        Intrinsics.checkNotNullParameter(travelFormatted, "travelFormatted");
        return new TravelEstimate(straightDistanceMeters, routeDistanceMeters, distanceFormatted, walkingMinutes, walkingFormatted, travelMinutes, travelFormatted, isFromGps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelEstimate)) {
            return false;
        }
        TravelEstimate travelEstimate = (TravelEstimate) other;
        return Float.compare(this.straightDistanceMeters, travelEstimate.straightDistanceMeters) == 0 && Float.compare(this.routeDistanceMeters, travelEstimate.routeDistanceMeters) == 0 && Intrinsics.areEqual(this.distanceFormatted, travelEstimate.distanceFormatted) && this.walkingMinutes == travelEstimate.walkingMinutes && Intrinsics.areEqual(this.walkingFormatted, travelEstimate.walkingFormatted) && this.travelMinutes == travelEstimate.travelMinutes && Intrinsics.areEqual(this.travelFormatted, travelEstimate.travelFormatted) && this.isFromGps == travelEstimate.isFromGps;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.straightDistanceMeters) * 31) + Float.hashCode(this.routeDistanceMeters)) * 31) + this.distanceFormatted.hashCode()) * 31) + Integer.hashCode(this.walkingMinutes)) * 31) + this.walkingFormatted.hashCode()) * 31) + Integer.hashCode(this.travelMinutes)) * 31) + this.travelFormatted.hashCode()) * 31) + Boolean.hashCode(this.isFromGps);
    }

    public String toString() {
        return "TravelEstimate(straightDistanceMeters=" + this.straightDistanceMeters + ", routeDistanceMeters=" + this.routeDistanceMeters + ", distanceFormatted=" + this.distanceFormatted + ", walkingMinutes=" + this.walkingMinutes + ", walkingFormatted=" + this.walkingFormatted + ", travelMinutes=" + this.travelMinutes + ", travelFormatted=" + this.travelFormatted + ", isFromGps=" + this.isFromGps + ")";
    }

    public TravelEstimate(float straightDistanceMeters, float routeDistanceMeters, String distanceFormatted, int walkingMinutes, String walkingFormatted, int travelMinutes, String travelFormatted, boolean isFromGps) {
        Intrinsics.checkNotNullParameter(distanceFormatted, "distanceFormatted");
        Intrinsics.checkNotNullParameter(walkingFormatted, "walkingFormatted");
        Intrinsics.checkNotNullParameter(travelFormatted, "travelFormatted");
        this.straightDistanceMeters = straightDistanceMeters;
        this.routeDistanceMeters = routeDistanceMeters;
        this.distanceFormatted = distanceFormatted;
        this.walkingMinutes = walkingMinutes;
        this.walkingFormatted = walkingFormatted;
        this.travelMinutes = travelMinutes;
        this.travelFormatted = travelFormatted;
        this.isFromGps = isFromGps;
    }

    public final float getStraightDistanceMeters() {
        return this.straightDistanceMeters;
    }

    public final float getRouteDistanceMeters() {
        return this.routeDistanceMeters;
    }

    public final String getDistanceFormatted() {
        return this.distanceFormatted;
    }

    public final int getWalkingMinutes() {
        return this.walkingMinutes;
    }

    public final String getWalkingFormatted() {
        return this.walkingFormatted;
    }

    public final int getTravelMinutes() {
        return this.travelMinutes;
    }

    public final String getTravelFormatted() {
        return this.travelFormatted;
    }

    public final boolean isFromGps() {
        return this.isFromGps;
    }
}
