package com.example.utils;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: NetworkMonitor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/example/utils/NetworkQuality;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.utils.NetworkMonitor$networkStatusFlow$1", f = "NetworkMonitor.kt", i = {0, 0, 0, 0}, l = {74}, m = "invokeSuspend", n = {"$this$callbackFlow", "callback", "request", "initialStatus"}, s = {"L$0", "L$1", "L$2", "L$3"})
final class NetworkMonitor$networkStatusFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super NetworkQuality>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ NetworkMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NetworkMonitor$networkStatusFlow$1(NetworkMonitor networkMonitor, Continuation<? super NetworkMonitor$networkStatusFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = networkMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NetworkMonitor$networkStatusFlow$1 networkMonitor$networkStatusFlow$1 = new NetworkMonitor$networkStatusFlow$1(this.this$0, continuation);
        networkMonitor$networkStatusFlow$1.L$0 = obj;
        return networkMonitor$networkStatusFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super NetworkQuality> producerScope, Continuation<? super Unit> continuation) {
        return ((NetworkMonitor$networkStatusFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.example.utils.NetworkMonitor$networkStatusFlow$1$callback$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        final ProducerScope $this$callbackFlow = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final NetworkMonitor networkMonitor = this.this$0;
                final ?? r2 = new ConnectivityManager.NetworkCallback() { // from class: com.example.utils.NetworkMonitor$networkStatusFlow$1$callback$1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onAvailable(Network network) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        NetworkCapabilities caps = networkMonitor.connectivityManager.getNetworkCapabilities(network);
                        boolean isValidated = false;
                        if (caps != null && caps.hasCapability(16)) {
                            isValidated = true;
                        }
                        ProducerScope<NetworkQuality> producerScope = $this$callbackFlow;
                        if (isValidated) {
                            producerScope.mo8511trySendJP2dKIU(NetworkQuality.ONLINE_STABLE);
                        } else {
                            producerScope.mo8511trySendJP2dKIU(NetworkQuality.ONLINE_UNSTABLE);
                        }
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
                        boolean hasInternet = networkCapabilities.hasCapability(12);
                        boolean isValidated = networkCapabilities.hasCapability(16);
                        if (hasInternet && isValidated) {
                            $this$callbackFlow.mo8511trySendJP2dKIU(NetworkQuality.ONLINE_STABLE);
                        } else {
                            $this$callbackFlow.mo8511trySendJP2dKIU(NetworkQuality.ONLINE_UNSTABLE);
                        }
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLost(Network network) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        $this$callbackFlow.mo8511trySendJP2dKIU(NetworkQuality.DISCONNECTED);
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onUnavailable() {
                        $this$callbackFlow.mo8511trySendJP2dKIU(NetworkQuality.DISCONNECTED);
                    }
                };
                NetworkRequest request = new NetworkRequest.Builder().addCapability(12).build();
                NetworkQuality initialStatus = this.this$0.isCurrentlyOnline() ? NetworkQuality.ONLINE_STABLE : NetworkQuality.ONLINE_UNSTABLE;
                $this$callbackFlow.mo8511trySendJP2dKIU(initialStatus);
                this.this$0.connectivityManager.registerNetworkCallback(request, (ConnectivityManager.NetworkCallback) r2);
                final NetworkMonitor networkMonitor2 = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable($this$callbackFlow);
                this.L$1 = SpillingKt.nullOutSpilledVariable(r2);
                this.L$2 = SpillingKt.nullOutSpilledVariable(request);
                this.L$3 = SpillingKt.nullOutSpilledVariable(initialStatus);
                this.label = 1;
                if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.example.utils.NetworkMonitor$networkStatusFlow$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkMonitor$networkStatusFlow$1.invokeSuspend$lambda$0(networkMonitor2, r2);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$0(NetworkMonitor this$0, NetworkMonitor$networkStatusFlow$1$callback$1 $callback) {
        this$0.connectivityManager.unregisterNetworkCallback($callback);
        return Unit.INSTANCE;
    }
}
