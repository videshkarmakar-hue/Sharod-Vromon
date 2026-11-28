package com.example.data.update;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UpdateRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.update.UpdateRepository", f = "UpdateRepository.kt", i = {0}, l = {26}, m = "fetchUpdateManifest-gIAlu-s", n = {ImagesContract.URL}, s = {"L$0"})
final class UpdateRepository$fetchUpdateManifest$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UpdateRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateRepository$fetchUpdateManifest$1(UpdateRepository updateRepository, Continuation<? super UpdateRepository$fetchUpdateManifest$1> continuation) {
        super(continuation);
        this.this$0 = updateRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM6974fetchUpdateManifestgIAlus = this.this$0.m6974fetchUpdateManifestgIAlus(null, this);
        return objM6974fetchUpdateManifestgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM6974fetchUpdateManifestgIAlus : Result.m7019boximpl(objM6974fetchUpdateManifestgIAlus);
    }
}
