package com.example.ui.components;

import android.content.Context;
import android.location.Location;
import androidx.compose.runtime.MutableState;
import com.example.data.PandalItem;
import com.example.location.LocationStatus;
import com.example.location.LocationTracker;
import com.google.android.gms.maps.GoogleMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InteractiveGoogleMapDialog.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.components.InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1", f = "InteractiveGoogleMapDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<GoogleMap> $googleMapInstance$delegate;
    final /* synthetic */ MutableState<LocationStatus> $locationStatus$delegate;
    final /* synthetic */ LocationTracker $locationTracker;
    final /* synthetic */ MutableState<PandalItem> $selectedPandal$delegate;
    final /* synthetic */ MutableState<Location> $userLocation$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1(Context context, LocationTracker locationTracker, MutableState<LocationStatus> mutableState, MutableState<Location> mutableState2, MutableState<GoogleMap> mutableState3, MutableState<PandalItem> mutableState4, Continuation<? super InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$locationTracker = locationTracker;
        this.$locationStatus$delegate = mutableState;
        this.$userLocation$delegate = mutableState2;
        this.$googleMapInstance$delegate = mutableState3;
        this.$selectedPandal$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1(this.$context, this.$locationTracker, this.$locationStatus$delegate, this.$userLocation$delegate, this.$googleMapInstance$delegate, this.$selectedPandal$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$checkAndRefreshLocation(this.$context, this.$locationTracker, this.$locationStatus$delegate, this.$userLocation$delegate, this.$googleMapInstance$delegate, this.$selectedPandal$delegate);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
