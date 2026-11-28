package com.example.ui.components;

import android.view.View;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PandalDetailDialog.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.components.PandalDetailDialogKt$PandalDetailDialog$3$3$1$1$1", f = "PandalDetailDialog.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
final class PandalDetailDialogKt$PandalDetailDialog$3$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $dragOffsetY;
    final /* synthetic */ MutableState<Boolean> $isDialogVisible$delegate;
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ View $view;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PandalDetailDialogKt$PandalDetailDialog$3$3$1$1$1(Animatable<Float, AnimationVector1D> animatable, View view, CoroutineScope coroutineScope, Function0<Unit> function0, MutableState<Boolean> mutableState, Continuation<? super PandalDetailDialogKt$PandalDetailDialog$3$3$1$1$1> continuation) {
        super(2, continuation);
        this.$dragOffsetY = animatable;
        this.$view = view;
        this.$coroutineScope = coroutineScope;
        this.$onDismiss = function0;
        this.$isDialogVisible$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PandalDetailDialogKt$PandalDetailDialog$3$3$1$1$1(this.$dragOffsetY, this.$view, this.$coroutineScope, this.$onDismiss, this.$isDialogVisible$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PandalDetailDialogKt$PandalDetailDialog$3$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Animatable<Float, AnimationVector1D> animatable = this.$dragOffsetY;
                Float fBoxFloat = Boxing.boxFloat(600.0f);
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(160, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
                this.label = 1;
                if (animatable.animateTo(fBoxFloat, (4 & 2) != 0 ? animatable.defaultSpringSpec : tweenSpecTween$default, (4 & 4) != 0 ? animatable.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            this.$view.performHapticFeedback(4);
        } catch (Exception e) {
        }
        PandalDetailDialogKt.PandalDetailDialog$animateDismiss(this.$coroutineScope, this.$onDismiss, this.$isDialogVisible$delegate);
        return Unit.INSTANCE;
    }
}
