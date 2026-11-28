package com.example.data.update;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: UpdateRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/example/data/update/UpdateRepository;", "", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", "fetchUpdateManifest", "Lkotlin/Result;", "Lcom/example/data/update/UpdateManifest;", ImagesContract.URL, "", "fetchUpdateManifest-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseManifestJson", "jsonString", "parseManifestJson-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateRepository {
    public static final int $stable = 8;
    private final OkHttpClient client;

    /* JADX WARN: Multi-variable type inference failed */
    public UpdateRepository() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public UpdateRepository(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    public /* synthetic */ UpdateRepository(OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new OkHttpClient.Builder().connectTimeout(15L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).followRedirects(true).build() : okHttpClient);
    }

    /* JADX INFO: renamed from: fetchUpdateManifest-gIAlu-s$default, reason: not valid java name */
    public static /* synthetic */ Object m6973fetchUpdateManifestgIAlus$default(UpdateRepository updateRepository, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = UpdateConfig.INSTANCE.getUPDATE_MANIFEST_URL();
        }
        return updateRepository.m6974fetchUpdateManifestgIAlus(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: fetchUpdateManifest-gIAlu-s, reason: not valid java name */
    public final Object m6974fetchUpdateManifestgIAlus(String url, Continuation<? super Result<UpdateManifest>> continuation) {
        UpdateRepository$fetchUpdateManifest$1 updateRepository$fetchUpdateManifest$1;
        Object objWithContext;
        if (continuation instanceof UpdateRepository$fetchUpdateManifest$1) {
            updateRepository$fetchUpdateManifest$1 = (UpdateRepository$fetchUpdateManifest$1) continuation;
            if ((updateRepository$fetchUpdateManifest$1.label & Integer.MIN_VALUE) != 0) {
                updateRepository$fetchUpdateManifest$1.label -= Integer.MIN_VALUE;
            } else {
                updateRepository$fetchUpdateManifest$1 = new UpdateRepository$fetchUpdateManifest$1(this, continuation);
            }
        } else {
            updateRepository$fetchUpdateManifest$1 = new UpdateRepository$fetchUpdateManifest$1(this, continuation);
        }
        Object $result = updateRepository$fetchUpdateManifest$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (updateRepository$fetchUpdateManifest$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io = Dispatchers.getIO();
                UpdateRepository$fetchUpdateManifest$2 updateRepository$fetchUpdateManifest$2 = new UpdateRepository$fetchUpdateManifest$2(url, this, null);
                updateRepository$fetchUpdateManifest$1.L$0 = SpillingKt.nullOutSpilledVariable(url);
                updateRepository$fetchUpdateManifest$1.label = 1;
                objWithContext = BuildersKt.withContext(io, updateRepository$fetchUpdateManifest$2, updateRepository$fetchUpdateManifest$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX INFO: renamed from: parseManifestJson-IoAF18A, reason: not valid java name */
    public final Object m6975parseManifestJsonIoAF18A(String jsonString) {
        String strOptString;
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            JSONObject json = new JSONObject(jsonString);
            String strOptString2 = json.optString("versionName", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String versionName = StringsKt.trim((CharSequence) strOptString2).toString();
            boolean z = true;
            if (versionName.length() == 0) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m7020constructorimpl(ResultKt.createFailure(new IllegalArgumentException("Unable to check for updates: Missing 'versionName'.")));
            }
            if (!json.has("versionCode")) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m7020constructorimpl(ResultKt.createFailure(new IllegalArgumentException("Unable to check for updates: Missing 'versionCode'.")));
            }
            long versionCode = json.optLong("versionCode", -1L);
            if (versionCode <= 0) {
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m7020constructorimpl(ResultKt.createFailure(new IllegalArgumentException("Unable to check for updates: Invalid 'versionCode' (" + versionCode + ").")));
            }
            if (json.has("apkUrl")) {
                strOptString = json.optString("apkUrl", "");
            } else {
                strOptString = json.optString("downloadUrl", "");
            }
            Intrinsics.checkNotNull(strOptString);
            String rawApkUrl = StringsKt.trim((CharSequence) strOptString).toString();
            if ((rawApkUrl.length() == 0) || !StringsKt.startsWith(rawApkUrl, "https://", true)) {
                Result.Companion companion4 = Result.INSTANCE;
                return Result.m7020constructorimpl(ResultKt.createFailure(new IllegalArgumentException("Unable to check for updates: Invalid or missing APK download URL.")));
            }
            List releaseNotes = new ArrayList();
            JSONArray notesArray = json.optJSONArray("releaseNotes");
            if (notesArray != null) {
                int length = notesArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString3 = notesArray.optString(i, "");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String note = StringsKt.trim((CharSequence) strOptString3).toString();
                    if (note.length() > 0) {
                        releaseNotes.add(note);
                    }
                }
            } else {
                String strOptString4 = json.optString("releaseNotes", "");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                String singleNote = StringsKt.trim((CharSequence) strOptString4).toString();
                if (singleNote.length() <= 0) {
                    z = false;
                }
                if (z) {
                    releaseNotes.add(singleNote);
                }
            }
            boolean mandatory = json.optBoolean("mandatory", false);
            Result.Companion companion5 = Result.INSTANCE;
            return Result.m7020constructorimpl(new UpdateManifest(versionName, versionCode, rawApkUrl, releaseNotes, mandatory));
        } catch (Exception e) {
            Result.Companion companion6 = Result.INSTANCE;
            return Result.m7020constructorimpl(ResultKt.createFailure(new IllegalArgumentException("Unable to check for updates: Malformed metadata.", e)));
        }
    }
}
