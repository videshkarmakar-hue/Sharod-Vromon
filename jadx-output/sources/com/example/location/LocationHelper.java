package com.example.location;

import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.net.Uri;
import androidx.core.content.ContextCompat;
import androidx.core.location.LocationManagerCompat;
import com.google.android.gms.common.GoogleApiAvailability;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/example/location/LocationHelper;", "", "<init>", "()V", "REQUIRED_PERMISSIONS", "", "", "getREQUIRED_PERMISSIONS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "hasFineLocationPermission", "", "context", "Landroid/content/Context;", "hasCoarseLocationPermission", "hasAnyLocationPermission", "isGpsEnabled", "isGooglePlayServicesAvailable", "determineLocationStatus", "Lcom/example/location/LocationStatus;", "isPermanentlyDenied", "openAppSettings", "", "openLocationSettings", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationHelper {
    public static final LocationHelper INSTANCE = new LocationHelper();
    private static final String[] REQUIRED_PERMISSIONS = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
    public static final int $stable = 8;

    private LocationHelper() {
    }

    public final String[] getREQUIRED_PERMISSIONS() {
        return REQUIRED_PERMISSIONS;
    }

    public final boolean hasFineLocationPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public final boolean hasCoarseLocationPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final boolean hasAnyLocationPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return hasFineLocationPermission(context) || hasCoarseLocationPermission(context);
    }

    public final boolean isGpsEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("location");
            LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
            if (locationManager == null) {
                return false;
            }
            return LocationManagerCompat.isLocationEnabled(locationManager);
        } catch (Exception e) {
            return false;
        }
    }

    public final boolean isGooglePlayServicesAvailable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            GoogleApiAvailability availability = GoogleApiAvailability.getInstance();
            Intrinsics.checkNotNullExpressionValue(availability, "getInstance(...)");
            int resultCode = availability.isGooglePlayServicesAvailable(context);
            return resultCode == 0;
        } catch (Exception e) {
            return false;
        }
    }

    public static /* synthetic */ LocationStatus determineLocationStatus$default(LocationHelper locationHelper, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return locationHelper.determineLocationStatus(context, z);
    }

    public final LocationStatus determineLocationStatus(Context context, boolean isPermanentlyDenied) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isGooglePlayServicesAvailable(context)) {
            return LocationStatus.PlayServicesUnavailable.INSTANCE;
        }
        boolean hasFine = hasFineLocationPermission(context);
        boolean hasCoarse = hasCoarseLocationPermission(context);
        if (!hasFine && !hasCoarse) {
            return isPermanentlyDenied ? LocationStatus.PermanentlyDenied.INSTANCE : LocationStatus.Denied.INSTANCE;
        }
        if (!isGpsEnabled(context)) {
            return LocationStatus.GpsDisabled.INSTANCE;
        }
        return new LocationStatus.Granted(hasFine);
    }

    public final void openAppSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            Intent fallbackIntent = new Intent("android.settings.SETTINGS");
            fallbackIntent.setFlags(268435456);
            context.startActivity(fallbackIntent);
        }
    }

    public final void openLocationSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            Intent fallbackIntent = new Intent("android.settings.SETTINGS");
            fallbackIntent.setFlags(268435456);
            context.startActivity(fallbackIntent);
        }
    }
}
