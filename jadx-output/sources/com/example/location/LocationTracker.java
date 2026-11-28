package com.example.location;

import android.content.Context;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\u0010\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00110\u00132\u0018\b\u0002\u0010\u0015\u001a\u0012\u0012\b\u0012\u00060\u0016j\u0002`\u0017\u0012\u0004\u0012\u00020\u00110\u0013J6\u0010\u0018\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00110\u00132\u0018\b\u0002\u0010\u0015\u001a\u0012\u0012\b\u0012\u00060\u0016j\u0002`\u0017\u0012\u0004\u0012\u00020\u00110\u0013J$\u0010\u0019\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013J\u0006\u0010\u001d\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/example/location/LocationTracker;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "getFusedLocationClient", "()Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationClient$delegate", "Lkotlin/Lazy;", "locationCallback", "Lcom/google/android/gms/location/LocationCallback;", "cancellationTokenSource", "Lcom/google/android/gms/tasks/CancellationTokenSource;", "getCurrentLocation", "", "onSuccess", "Lkotlin/Function1;", "Landroid/location/Location;", "onError", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getLastLocation", "startLocationUpdates", "intervalMs", "", "onLocationChanged", "stopLocationUpdates", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationTracker {
    public static final int $stable = 8;
    private CancellationTokenSource cancellationTokenSource;
    private final Context context;

    /* JADX INFO: renamed from: fusedLocationClient$delegate, reason: from kotlin metadata */
    private final Lazy fusedLocationClient;
    private LocationCallback locationCallback;

    public LocationTracker(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.fusedLocationClient = LazyKt.lazy(new Function0() { // from class: com.example.location.LocationTracker$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LocationTracker.fusedLocationClient_delegate$lambda$0(this.f$0);
            }
        });
    }

    private final FusedLocationProviderClient getFusedLocationClient() {
        return (FusedLocationProviderClient) this.fusedLocationClient.getValue();
    }

    static final FusedLocationProviderClient fusedLocationClient_delegate$lambda$0(LocationTracker this$0) {
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this$0.context.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        return fusedLocationProviderClient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getCurrentLocation$default(LocationTracker locationTracker, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = new Function1() { // from class: com.example.location.LocationTracker$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LocationTracker.getCurrentLocation$lambda$1((Exception) obj2);
                }
            };
        }
        locationTracker.getCurrentLocation(function1, function2);
    }

    static final Unit getCurrentLocation$lambda$1(Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void getCurrentLocation(final Function1<? super Location, Unit> onSuccess, final Function1<? super Exception, Unit> onError) {
        int priority;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (!LocationHelper.INSTANCE.hasAnyLocationPermission(this.context)) {
            onError.invoke(new SecurityException("Location permission not granted"));
            return;
        }
        try {
            if (LocationHelper.INSTANCE.hasFineLocationPermission(this.context)) {
                priority = 100;
            } else {
                priority = 102;
            }
            CancellationTokenSource cancellationTokenSource = this.cancellationTokenSource;
            if (cancellationTokenSource != null) {
                cancellationTokenSource.cancel();
            }
            CancellationTokenSource cts = new CancellationTokenSource();
            this.cancellationTokenSource = cts;
            Task<Location> currentLocation = getFusedLocationClient().getCurrentLocation(priority, cts.getToken());
            final Function1 function1 = new Function1() { // from class: com.example.location.LocationTracker$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LocationTracker.getCurrentLocation$lambda$2(onSuccess, this, onError, (Location) obj);
                }
            };
            Intrinsics.checkNotNull(currentLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.example.location.LocationTracker$$ExternalSyntheticLambda6
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.location.LocationTracker$$ExternalSyntheticLambda7
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    LocationTracker.getCurrentLocation$lambda$4(onError, exc);
                }
            }));
        } catch (SecurityException se) {
            onError.invoke(se);
        } catch (Exception e) {
            onError.invoke(e);
        }
    }

    static final Unit getCurrentLocation$lambda$2(Function1 $onSuccess, LocationTracker this$0, Function1 $onError, Location location) {
        if (location != null) {
            $onSuccess.invoke(location);
        } else {
            this$0.getLastLocation($onSuccess, $onError);
        }
        return Unit.INSTANCE;
    }

    static final void getCurrentLocation$lambda$4(Function1 $onError, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        $onError.invoke(exception);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getLastLocation$default(LocationTracker locationTracker, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = new Function1() { // from class: com.example.location.LocationTracker$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LocationTracker.getLastLocation$lambda$5((Exception) obj2);
                }
            };
        }
        locationTracker.getLastLocation(function1, function2);
    }

    static final Unit getLastLocation$lambda$5(Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void getLastLocation(final Function1<? super Location, Unit> onSuccess, final Function1<? super Exception, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (!LocationHelper.INSTANCE.hasAnyLocationPermission(this.context)) {
            onError.invoke(new SecurityException("Location permission not granted"));
            return;
        }
        try {
            Task<Location> lastLocation = getFusedLocationClient().getLastLocation();
            final Function1 function1 = new Function1() { // from class: com.example.location.LocationTracker$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LocationTracker.getLastLocation$lambda$6(onSuccess, (Location) obj);
                }
            };
            Intrinsics.checkNotNull(lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.example.location.LocationTracker$$ExternalSyntheticLambda3
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.location.LocationTracker$$ExternalSyntheticLambda4
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    LocationTracker.getLastLocation$lambda$8(onError, exc);
                }
            }));
        } catch (SecurityException se) {
            onError.invoke(se);
        } catch (Exception e) {
            onError.invoke(e);
        }
    }

    static final Unit getLastLocation$lambda$6(Function1 $onSuccess, Location location) {
        $onSuccess.invoke(location);
        return Unit.INSTANCE;
    }

    static final void getLastLocation$lambda$8(Function1 $onError, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        $onError.invoke(exception);
    }

    public static /* synthetic */ void startLocationUpdates$default(LocationTracker locationTracker, long j, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 15000;
        }
        locationTracker.startLocationUpdates(j, function1);
    }

    public final void startLocationUpdates(long intervalMs, final Function1<? super Location, Unit> onLocationChanged) {
        int priority;
        Intrinsics.checkNotNullParameter(onLocationChanged, "onLocationChanged");
        if (LocationHelper.INSTANCE.hasAnyLocationPermission(this.context)) {
            stopLocationUpdates();
            if (LocationHelper.INSTANCE.hasFineLocationPermission(this.context)) {
                priority = 100;
            } else {
                priority = 102;
            }
            LocationRequest locationRequest = new LocationRequest.Builder(priority, intervalMs).setMinUpdateIntervalMillis(intervalMs / 2).setMaxUpdateDelayMillis(2 * intervalMs).build();
            Intrinsics.checkNotNullExpressionValue(locationRequest, "build(...)");
            LocationCallback locationCallback = new LocationCallback() { // from class: com.example.location.LocationTracker$startLocationUpdates$callback$1
                @Override // com.google.android.gms.location.LocationCallback
                public void onLocationResult(LocationResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Location lastLocation = result.getLastLocation();
                    if (lastLocation != null) {
                        onLocationChanged.invoke(lastLocation);
                    }
                }
            };
            this.locationCallback = locationCallback;
            try {
                Intrinsics.checkNotNull(getFusedLocationClient().requestLocationUpdates(locationRequest, locationCallback, Looper.getMainLooper()));
            } catch (SecurityException e) {
                stopLocationUpdates();
            } catch (Exception e2) {
                stopLocationUpdates();
            }
        }
    }

    public final void stopLocationUpdates() {
        CancellationTokenSource cancellationTokenSource = this.cancellationTokenSource;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
        }
        this.cancellationTokenSource = null;
        LocationCallback locationCallback = this.locationCallback;
        if (locationCallback != null) {
            try {
                Intrinsics.checkNotNull(getFusedLocationClient().removeLocationUpdates(locationCallback));
            } catch (Exception e) {
            }
            this.locationCallback = null;
        }
    }
}
