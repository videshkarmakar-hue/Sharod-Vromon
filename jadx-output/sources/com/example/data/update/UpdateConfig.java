package com.example.data.update;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/example/data/update/UpdateConfig;", "", "<init>", "()V", "PRIMARY_UPDATE_MANIFEST_URL", "", "UPDATE_MANIFEST_URL", "getUPDATE_MANIFEST_URL", "()Ljava/lang/String;", "setUPDATE_MANIFEST_URL", "(Ljava/lang/String;)V", "BACKUP_MANIFEST_URL", "CONNECT_TIMEOUT_SECONDS", "", "READ_TIMEOUT_SECONDS", "UPDATE_FILE_NAME", "TEMP_FILE_NAME", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateConfig {
    public static final String BACKUP_MANIFEST_URL = "https://api.github.com/repos/SharadiyarBhraman/updates/contents/update.json";
    public static final long CONNECT_TIMEOUT_SECONDS = 15;
    public static final long READ_TIMEOUT_SECONDS = 30;
    public static final String TEMP_FILE_NAME = "update.apk.part";
    public static final String UPDATE_FILE_NAME = "update.apk";
    public static final UpdateConfig INSTANCE = new UpdateConfig();
    public static final String PRIMARY_UPDATE_MANIFEST_URL = "https://httpbin.org/base64/eyJ2ZXJzaW9uTmFtZSI6IlY1LjEuMS4wIiwidmVyc2lvbkNvZGUiOjUxMTAsImFwa1VybCI6Imh0dHBzOi8vZ2l0aHViLmNvbS92aWRlc2hrYXJtYWthci9zaGFyYWQtYmhyb21vbi9yZWxlYXNlcy9kb3dubG9hZC92NS4xLjEuMC9zaGFyYWQtYmhyb21vbi12NS4xLjEuMC5hcGsifQ==";
    private static String UPDATE_MANIFEST_URL = PRIMARY_UPDATE_MANIFEST_URL;
    public static final int $stable = 8;

    private UpdateConfig() {
    }

    public final String getUPDATE_MANIFEST_URL() {
        return UPDATE_MANIFEST_URL;
    }

    public final void setUPDATE_MANIFEST_URL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        UPDATE_MANIFEST_URL = str;
    }
}
