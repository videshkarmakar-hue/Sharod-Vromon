package com.example.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: NetworkMonitor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/example/utils/NetworkMonitor;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "connectivityManager", "Landroid/net/ConnectivityManager;", "isCurrentlyOnline", "", "networkStatusFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/example/utils/NetworkQuality;", "getNetworkStatusFlow", "()Lkotlinx/coroutines/flow/Flow;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NetworkMonitor {
    public static final int $stable = 8;
    private final ConnectivityManager connectivityManager;
    private final Flow<NetworkQuality> networkStatusFlow;

    public NetworkMonitor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        this.networkStatusFlow = FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new NetworkMonitor$networkStatusFlow$1(this, null)));
    }

    public final boolean isCurrentlyOnline() {
        NetworkCapabilities capabilities;
        Network activeNetwork = this.connectivityManager.getActiveNetwork();
        return activeNetwork != null && (capabilities = this.connectivityManager.getNetworkCapabilities(activeNetwork)) != null && capabilities.hasCapability(12) && capabilities.hasCapability(16);
    }

    public final Flow<NetworkQuality> getNetworkStatusFlow() {
        return this.networkStatusFlow;
    }
}
