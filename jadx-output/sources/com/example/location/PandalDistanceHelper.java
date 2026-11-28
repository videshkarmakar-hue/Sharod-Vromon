package com.example.location;

import android.location.Location;
import com.example.data.PandalItem;
import com.google.android.gms.maps.model.LatLng;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PandalDistanceHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/example/location/PandalDistanceHelper;", "", "<init>", "()V", "calculateTravelEstimate", "Lcom/example/location/TravelEstimate;", "fromLocation", "Landroid/location/Location;", "toPandal", "Lcom/example/data/PandalItem;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PandalDistanceHelper {
    public static final int $stable = 0;
    public static final PandalDistanceHelper INSTANCE = new PandalDistanceHelper();

    private PandalDistanceHelper() {
    }

    public final TravelEstimate calculateTravelEstimate(Location fromLocation, PandalItem toPandal) {
        String distFormatted;
        StringBuilder sb;
        StringBuilder sbAppend;
        String walkFormatted;
        String driveFormatted;
        Intrinsics.checkNotNullParameter(toPandal, "toPandal");
        LatLng pandalCoord = PandalCoordinates.INSTANCE.getCoordinates(toPandal);
        boolean isRealGps = fromLocation != null;
        double startLat = fromLocation != null ? fromLocation.getLatitude() : PandalCoordinates.INSTANCE.getKOLKATA_CENTER().latitude;
        double startLng = fromLocation != null ? fromLocation.getLongitude() : PandalCoordinates.INSTANCE.getKOLKATA_CENTER().longitude;
        float[] results = new float[1];
        Location.distanceBetween(startLat, startLng, pandalCoord.latitude, pandalCoord.longitude, results);
        float straightDistance = results[0];
        float routeDistance = straightDistance * 1.3f;
        float distanceKm = routeDistance / 1000.0f;
        if (distanceKm < 1.0f) {
            distFormatted = MathKt.roundToInt(routeDistance) + " m";
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.1f km", Arrays.copyOf(new Object[]{Float.valueOf(distanceKm)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            distFormatted = str;
        }
        int walkMins = RangesKt.coerceAtLeast(MathKt.roundToInt((distanceKm / 4.0f) * 60.0f), 1);
        if (walkMins < 60) {
            walkFormatted = walkMins + " mins";
        } else {
            int h = walkMins / 60;
            int m = walkMins % 60;
            if (m == 0) {
                sb = new StringBuilder();
                sbAppend = sb.append(h).append(" hr");
            } else {
                sb = new StringBuilder();
                sbAppend = sb.append(h).append(" hr ").append(m).append(" min");
            }
            walkFormatted = sbAppend.toString();
        }
        int driveMins = RangesKt.coerceAtLeast(MathKt.roundToInt(((distanceKm / 16.0f) * 60.0f) + 2.0f), 2);
        if (driveMins < 60) {
            driveFormatted = driveMins + " mins";
        } else {
            int h2 = driveMins / 60;
            int m2 = driveMins % 60;
            driveFormatted = (m2 == 0 ? new StringBuilder().append(h2).append(" hr") : new StringBuilder().append(h2).append(" hr ").append(m2).append(" min")).toString();
        }
        return new TravelEstimate(straightDistance, routeDistance, distFormatted, walkMins, walkFormatted, driveMins, driveFormatted, isRealGps);
    }
}
