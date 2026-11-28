package com.example.data.update;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import com.example.BuildConfig;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.UnknownHostException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: UpdateManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\"J\u0012\u0010%\u001a\u0004\u0018\u00010\u000b2\u0006\u0010&\u001a\u00020'H\u0002J\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020)J\b\u0010-\u001a\u0004\u0018\u00010.J\u0006\u0010/\u001a\u00020 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001a¨\u00060"}, d2 = {"Lcom/example/data/update/UpdateManager;", "", "context", "Landroid/content/Context;", "repository", "Lcom/example/data/update/UpdateRepository;", "httpClient", "Lokhttp3/OkHttpClient;", "<init>", "(Landroid/content/Context;Lcom/example/data/update/UpdateRepository;Lokhttp3/OkHttpClient;)V", "currentVersionName", "", "getCurrentVersionName", "()Ljava/lang/String;", "currentVersionCode", "", "getCurrentVersionCode", "()J", "packageName", "getPackageName", "_checkState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/data/update/UpdateCheckState;", "checkState", "Lkotlinx/coroutines/flow/StateFlow;", "getCheckState", "()Lkotlinx/coroutines/flow/StateFlow;", "_downloadState", "Lcom/example/data/update/UpdateDownloadState;", "downloadState", "getDownloadState", "checkForUpdates", "", ImagesContract.URL, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadUpdate", "downloadUrl", "validateApk", "apkFile", "Ljava/io/File;", "launchInstaller", "", "apkUri", "Landroid/net/Uri;", "canRequestPackageInstalls", "getManageUnknownAppSourcesIntent", "Landroid/content/Intent;", "resetStates", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateManager {
    public static final int $stable = 8;
    private final MutableStateFlow<UpdateCheckState> _checkState;
    private final MutableStateFlow<UpdateDownloadState> _downloadState;
    private final StateFlow<UpdateCheckState> checkState;
    private final Context context;
    private final long currentVersionCode;
    private final String currentVersionName;
    private final StateFlow<UpdateDownloadState> downloadState;
    private final OkHttpClient httpClient;
    private final String packageName;
    private final UpdateRepository repository;

    /* JADX INFO: renamed from: com.example.data.update.UpdateManager$checkForUpdates$1, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.example.data.update.UpdateManager", f = "UpdateManager.kt", i = {0}, l = {52}, m = "checkForUpdates", n = {ImagesContract.URL}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdateManager.this.checkForUpdates(null, this);
        }
    }

    public UpdateManager(Context context, UpdateRepository repository, OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.context = context;
        this.repository = repository;
        this.httpClient = httpClient;
        this.currentVersionName = BuildConfig.VERSION_NAME;
        this.currentVersionCode = 5110L;
        String packageName = this.context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        this.packageName = packageName;
        this._checkState = StateFlowKt.MutableStateFlow(UpdateCheckState.Idle.INSTANCE);
        this.checkState = FlowKt.asStateFlow(this._checkState);
        this._downloadState = StateFlowKt.MutableStateFlow(UpdateDownloadState.Idle.INSTANCE);
        this.downloadState = FlowKt.asStateFlow(this._downloadState);
    }

    public /* synthetic */ UpdateManager(Context context, UpdateRepository updateRepository, OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new UpdateRepository(null, 1, null) : updateRepository, (i & 4) != 0 ? new OkHttpClient.Builder().connectTimeout(15L, TimeUnit.SECONDS).readTimeout(60L, TimeUnit.SECONDS).followRedirects(true).build() : okHttpClient);
    }

    public final String getCurrentVersionName() {
        return this.currentVersionName;
    }

    public final long getCurrentVersionCode() {
        return this.currentVersionCode;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final StateFlow<UpdateCheckState> getCheckState() {
        return this.checkState;
    }

    public final StateFlow<UpdateDownloadState> getDownloadState() {
        return this.downloadState;
    }

    public static /* synthetic */ Object checkForUpdates$default(UpdateManager updateManager, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = UpdateConfig.INSTANCE.getUPDATE_MANIFEST_URL();
        }
        return updateManager.checkForUpdates(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object checkForUpdates(String url, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object result;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this._checkState.setValue(UpdateCheckState.Checking.INSTANCE);
                    UpdateRepository updateRepository = this.repository;
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(url);
                    anonymousClass1.label = 1;
                    Object objM6974fetchUpdateManifestgIAlus = updateRepository.m6974fetchUpdateManifestgIAlus(url, anonymousClass1);
                    if (objM6974fetchUpdateManifestgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = objM6974fetchUpdateManifestgIAlus;
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    result = ((Result) $result).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Throwable thM7023exceptionOrNullimpl = Result.m7023exceptionOrNullimpl(result);
            if (thM7023exceptionOrNullimpl == null) {
                UpdateManifest updateManifest = (UpdateManifest) result;
                long versionCode = updateManifest.getVersionCode();
                long j = this.currentVersionCode;
                MutableStateFlow<UpdateCheckState> mutableStateFlow = this._checkState;
                if (versionCode > j) {
                    mutableStateFlow.setValue(new UpdateCheckState.UpdateAvailable(updateManifest, this.currentVersionName, this.currentVersionCode));
                } else {
                    mutableStateFlow.setValue(new UpdateCheckState.UpToDate(this.currentVersionName, this.currentVersionCode));
                }
            } else {
                MutableStateFlow<UpdateCheckState> mutableStateFlow2 = this._checkState;
                String localizedMessage = thM7023exceptionOrNullimpl.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Unable to check for updates. Please check your internet connection and try again.";
                }
                mutableStateFlow2.setValue(new UpdateCheckState.Error(localizedMessage));
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            MutableStateFlow<UpdateCheckState> mutableStateFlow3 = this._checkState;
            String localizedMessage2 = e2.getLocalizedMessage();
            if (localizedMessage2 == null) {
                localizedMessage2 = "An unexpected error occurred while checking for updates.";
            }
            mutableStateFlow3.setValue(new UpdateCheckState.Error(localizedMessage2));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.example.data.update.UpdateManager$downloadUpdate$2, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.example.data.update.UpdateManager$downloadUpdate$2", f = "UpdateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $downloadUrl;
        int label;
        final /* synthetic */ UpdateManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, UpdateManager updateManager, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$downloadUrl = str;
            this.this$0 = updateManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$downloadUrl, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v24, types: [okhttp3.OkHttpClient] */
        /* JADX WARN: Type inference failed for: r23v2 */
        /* JADX WARN: Type inference failed for: r23v3 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v11, types: [okhttp3.Request] */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v14 */
        /* JADX WARN: Type inference failed for: r5v15 */
        /* JADX WARN: Type inference failed for: r5v18 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v23 */
        /* JADX WARN: Type inference failed for: r5v24 */
        /* JADX WARN: Type inference failed for: r5v25 */
        /* JADX WARN: Type inference failed for: r5v26 */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v31 */
        /* JADX WARN: Type inference failed for: r5v32 */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v5, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r5v6, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r5v7, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.io.File] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ?? Build;
            InputStream inputStream;
            Throwable th;
            Throwable th2;
            InputStream inputStream2;
            long j;
            FileOutputStream fileOutputStream;
            Integer numBoxInt;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!StringsKt.startsWith(this.$downloadUrl, "https://", true)) {
                        this.this$0._downloadState.setValue(new UpdateDownloadState.Error("Security error: Insecure update download URL rejected."));
                        return Unit.INSTANCE;
                    }
                    File file = new File(this.this$0.context.getCacheDir(), "updates");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, UpdateConfig.TEMP_FILE_NAME);
                    File file3 = new File(file, UpdateConfig.UPDATE_FILE_NAME);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    if (file3.exists()) {
                        file3.delete();
                    }
                    this.this$0._downloadState.setValue(new UpdateDownloadState.Downloading(0L, -1L, null));
                    try {
                        Build = new Request.Builder().url(this.$downloadUrl).header("User-Agent", "SharadiyarBhraman-Android-App").build();
                        Response responseExecute = this.this$0.httpClient.newCall(Build).execute();
                        try {
                            if (!responseExecute.isSuccessful()) {
                                this.this$0._downloadState.setValue(new UpdateDownloadState.Error("Download failed: Server returned HTTP " + responseExecute.code() + "."));
                                return Unit.INSTANCE;
                            }
                            ResponseBody responseBodyBody = responseExecute.body();
                            if (responseBodyBody == null) {
                                this.this$0._downloadState.setValue(new UpdateDownloadState.Error("Download failed: Server sent empty content."));
                                return Unit.INSTANCE;
                            }
                            try {
                                long contentLength = responseBodyBody.getContentLength();
                                long j2 = 0;
                                byte[] bArr = new byte[8192];
                                InputStream inputStreamByteStream = responseBodyBody.byteStream();
                                UpdateManager updateManager = this.this$0;
                                try {
                                    InputStream inputStream3 = inputStreamByteStream;
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                                    try {
                                        FileOutputStream fileOutputStream3 = fileOutputStream2;
                                        int i = inputStream3.read(bArr);
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        int i2 = i;
                                        ?? r5 = Build;
                                        while (true) {
                                            File file4 = file;
                                            if (i2 >= 0) {
                                                ?? r23 = r5;
                                                FileOutputStream fileOutputStream4 = fileOutputStream3;
                                                try {
                                                    fileOutputStream4.write(bArr, 0, i2);
                                                    File file5 = file2;
                                                    long j3 = j2 + ((long) i2);
                                                    try {
                                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                        if (jCurrentTimeMillis2 - jCurrentTimeMillis >= 150) {
                                                            jCurrentTimeMillis = jCurrentTimeMillis2;
                                                            if (contentLength > 0) {
                                                                try {
                                                                    numBoxInt = Boxing.boxInt(RangesKt.coerceIn((int) ((100 * j3) / contentLength), 0, 100));
                                                                } catch (Throwable th3) {
                                                                    inputStream = inputStreamByteStream;
                                                                    th2 = th3;
                                                                }
                                                            } else {
                                                                numBoxInt = null;
                                                            }
                                                            try {
                                                                FileOutputStream fileOutputStream5 = fileOutputStream2;
                                                                Integer num = numBoxInt;
                                                                inputStream = inputStreamByteStream;
                                                                inputStream2 = inputStream3;
                                                                j = j3;
                                                                fileOutputStream = fileOutputStream5;
                                                                try {
                                                                    updateManager._downloadState.setValue(new UpdateDownloadState.Downloading(j, contentLength, num));
                                                                } catch (Throwable th4) {
                                                                    fileOutputStream2 = fileOutputStream;
                                                                    th2 = th4;
                                                                }
                                                            } catch (Throwable th5) {
                                                                inputStream = inputStreamByteStream;
                                                                th2 = th5;
                                                            }
                                                        } else {
                                                            inputStream = inputStreamByteStream;
                                                            inputStream2 = inputStream3;
                                                            j = j3;
                                                            fileOutputStream = fileOutputStream2;
                                                        }
                                                        i2 = inputStream2.read(bArr);
                                                        bArr = bArr;
                                                        fileOutputStream2 = fileOutputStream;
                                                        file2 = file5;
                                                        fileOutputStream3 = fileOutputStream4;
                                                        r5 = r23;
                                                        long j4 = j;
                                                        inputStreamByteStream = inputStream;
                                                        inputStream3 = inputStream2;
                                                        j2 = j4;
                                                        file = file4;
                                                    } catch (Throwable th6) {
                                                        inputStream = inputStreamByteStream;
                                                        th2 = th6;
                                                    }
                                                } catch (Throwable th7) {
                                                    inputStream = inputStreamByteStream;
                                                    th2 = th7;
                                                }
                                                break;
                                            } else {
                                                inputStream = inputStreamByteStream;
                                                FileOutputStream fileOutputStream6 = fileOutputStream3;
                                                File file6 = file2;
                                                try {
                                                    fileOutputStream6.flush();
                                                    Unit unit = Unit.INSTANCE;
                                                    try {
                                                        CloseableKt.closeFinally(fileOutputStream2, null);
                                                        Unit unit2 = Unit.INSTANCE;
                                                        try {
                                                            CloseableKt.closeFinally(inputStream, null);
                                                            boolean zRenameTo = file6.renameTo(file3);
                                                            UpdateManager updateManager2 = this.this$0;
                                                            if (!zRenameTo) {
                                                                updateManager2._downloadState.setValue(new UpdateDownloadState.Error("Failed to finalize downloaded update file."));
                                                                return Unit.INSTANCE;
                                                            }
                                                            updateManager2._downloadState.setValue(new UpdateDownloadState.Validating("Verifying APK package integrity..."));
                                                            String strValidateApk = this.this$0.validateApk(file3);
                                                            if (strValidateApk != null) {
                                                                file3.delete();
                                                                this.this$0._downloadState.setValue(new UpdateDownloadState.Error(strValidateApk));
                                                                return Unit.INSTANCE;
                                                            }
                                                            Uri uriForFile = FileProvider.getUriForFile(this.this$0.context, this.this$0.context.getPackageName() + ".fileprovider", file3);
                                                            MutableStateFlow mutableStateFlow = this.this$0._downloadState;
                                                            Intrinsics.checkNotNull(uriForFile);
                                                            mutableStateFlow.setValue(new UpdateDownloadState.ReadyToInstall(uriForFile, file3));
                                                            return Unit.INSTANCE;
                                                        } catch (UnknownHostException e) {
                                                            Build = file6;
                                                            Build.delete();
                                                            this.this$0._downloadState.setValue(new UpdateDownloadState.Error("Unable to download update. Please check your internet connection."));
                                                        } catch (IOException e2) {
                                                            e = e2;
                                                            Build = file6;
                                                            Build.delete();
                                                            this.this$0._downloadState.setValue(new UpdateDownloadState.Error("Update download was interrupted: " + e.getLocalizedMessage()));
                                                        } catch (CancellationException e3) {
                                                            e = e3;
                                                            Build = file6;
                                                            Build.delete();
                                                            throw e;
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            Build = file6;
                                                            Build.delete();
                                                            this.this$0._downloadState.setValue(new UpdateDownloadState.Error("Unexpected error during update: " + e.getLocalizedMessage()));
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        try {
                                                            throw th;
                                                        } catch (Throwable th9) {
                                                            CloseableKt.closeFinally(inputStream, th);
                                                            throw th9;
                                                        }
                                                    }
                                                } catch (Throwable th10) {
                                                    th2 = th10;
                                                    throw th2;
                                                }
                                            }
                                            try {
                                                throw th2;
                                            } catch (Throwable th11) {
                                                try {
                                                    CloseableKt.closeFinally(fileOutputStream2, th2);
                                                    throw th11;
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    throw th;
                                                }
                                            }
                                        }
                                    } catch (Throwable th13) {
                                        inputStream = inputStreamByteStream;
                                        th2 = th13;
                                    }
                                } catch (Throwable th14) {
                                    inputStream = inputStreamByteStream;
                                    th = th14;
                                }
                            } catch (UnknownHostException e5) {
                            } catch (IOException e6) {
                                e = e6;
                            } catch (CancellationException e7) {
                                e = e7;
                            } catch (Exception e8) {
                                e = e8;
                            }
                        } catch (UnknownHostException e9) {
                            Build = file2;
                        } catch (IOException e10) {
                            e = e10;
                            Build = file2;
                        } catch (CancellationException e11) {
                            e = e11;
                            Build = file2;
                        } catch (Exception e12) {
                            e = e12;
                            Build = file2;
                        }
                    } catch (UnknownHostException e13) {
                        Build = file2;
                    } catch (IOException e14) {
                        e = e14;
                        Build = file2;
                    } catch (CancellationException e15) {
                        e = e15;
                        Build = file2;
                    } catch (Exception e16) {
                        e = e16;
                        Build = file2;
                    }
                    Build.delete();
                    this.this$0._downloadState.setValue(new UpdateDownloadState.Error("Unable to download update. Please check your internet connection."));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object downloadUpdate(String downloadUrl, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(downloadUrl, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String validateApk(File apkFile) {
        long apkVersionCode;
        if (!apkFile.exists() || apkFile.length() <= 0) {
            return "The downloaded update file is missing or empty.";
        }
        PackageInfo packageInfo = this.context.getPackageManager().getPackageArchiveInfo(apkFile.getAbsolutePath(), 1);
        if (packageInfo == null) {
            return "The downloaded update file is invalid.";
        }
        if (!Intrinsics.areEqual(packageInfo.packageName, this.context.getPackageName())) {
            return "Package identity mismatch: Expected " + this.context.getPackageName() + ", got " + packageInfo.packageName + ".";
        }
        if (Build.VERSION.SDK_INT >= 28) {
            apkVersionCode = packageInfo.getLongVersionCode();
        } else {
            apkVersionCode = packageInfo.versionCode;
        }
        if (apkVersionCode <= this.currentVersionCode) {
            return "The downloaded APK version (" + apkVersionCode + ") is not newer than current (" + this.currentVersionCode + ").";
        }
        return null;
    }

    public final boolean launchInstaller(Uri apkUri) {
        Intrinsics.checkNotNullParameter(apkUri, "apkUri");
        try {
            Intent installIntent = new Intent("android.intent.action.VIEW");
            installIntent.setDataAndType(apkUri, "application/vnd.android.package-archive");
            installIntent.addFlags(1);
            installIntent.addFlags(268435456);
            this.context.startActivity(installIntent);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public final boolean canRequestPackageInstalls() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.context.getPackageManager().canRequestPackageInstalls();
        }
        return true;
    }

    public final Intent getManageUnknownAppSourcesIntent() {
        if (Build.VERSION.SDK_INT >= 26) {
            Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
            intent.setData(Uri.parse("package:" + this.context.getPackageName()));
            intent.addFlags(268435456);
            return intent;
        }
        return null;
    }

    public final void resetStates() {
        this._checkState.setValue(UpdateCheckState.Idle.INSTANCE);
        this._downloadState.setValue(UpdateDownloadState.Idle.INSTANCE);
    }
}
