package com.example.data.update;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.CacheControl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;

/* JADX INFO: compiled from: UpdateRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/example/data/update/UpdateManifest;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.update.UpdateRepository$fetchUpdateManifest$2", f = "UpdateRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class UpdateRepository$fetchUpdateManifest$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends UpdateManifest>>, Object> {
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ UpdateRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateRepository$fetchUpdateManifest$2(String str, UpdateRepository updateRepository, Continuation<? super UpdateRepository$fetchUpdateManifest$2> continuation) {
        super(2, continuation);
        this.$url = str;
        this.this$0 = updateRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateRepository$fetchUpdateManifest$2(this.$url, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends UpdateManifest>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<UpdateManifest>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<UpdateManifest>> continuation) {
        return ((UpdateRepository$fetchUpdateManifest$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object objM7020constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    boolean z = true;
                    if (!StringsKt.startsWith(this.$url, "https://", true)) {
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m7019boximpl(Result.m7020constructorimpl(ResultKt.createFailure(new SecurityException("Unable to check for updates: Insecure update URL rejected. Update endpoints must use HTTPS."))));
                    }
                    Request request = new Request.Builder().url(this.$url).header("Accept", "application/json").header("User-Agent", "SharadBhromon-Android-App").cacheControl(CacheControl.FORCE_NETWORK).build();
                    Response response = this.this$0.client.newCall(request).execute();
                    if (!response.isSuccessful()) {
                        int code = response.code();
                        Result.Companion companion2 = Result.INSTANCE;
                        return Result.m7019boximpl(Result.m7020constructorimpl(ResultKt.createFailure(new IOException("Unable to check for updates (Server returned HTTP " + code + ")"))));
                    }
                    ResponseBody responseBodyBody = response.body();
                    String responseBody = responseBodyBody != null ? responseBodyBody.string() : null;
                    String str = responseBody;
                    if (str != null && !StringsKt.isBlank(str)) {
                        z = false;
                    }
                    if (z) {
                        Result.Companion companion3 = Result.INSTANCE;
                        return Result.m7019boximpl(Result.m7020constructorimpl(ResultKt.createFailure(new IOException("Unable to check for updates: Empty response received."))));
                    }
                    objM7020constructorimpl = this.this$0.m6975parseManifestJsonIoAF18A(responseBody);
                    return Result.m7019boximpl(objM7020constructorimpl);
                } catch (SocketTimeoutException e) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM7020constructorimpl = Result.m7020constructorimpl(ResultKt.createFailure(new IOException("Unable to check for updates: Server connection timed out.", e)));
                } catch (UnknownHostException e2) {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM7020constructorimpl = Result.m7020constructorimpl(ResultKt.createFailure(new IOException("Unable to check for updates. Please check your internet connection.", e2)));
                } catch (JSONException e3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM7020constructorimpl = Result.m7020constructorimpl(ResultKt.createFailure(new IllegalArgumentException("Unable to check for updates: Invalid update metadata format.", e3)));
                } catch (Exception e4) {
                    Result.Companion companion7 = Result.INSTANCE;
                    String message = e4.getMessage();
                    if (message == null) {
                        message = "Unable to check for updates";
                    }
                    objM7020constructorimpl = Result.m7020constructorimpl(ResultKt.createFailure(new IOException(message, e4)));
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
