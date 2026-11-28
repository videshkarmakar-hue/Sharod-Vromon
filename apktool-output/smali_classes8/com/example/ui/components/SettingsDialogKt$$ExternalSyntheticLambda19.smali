.class public final synthetic Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda19;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Lcom/example/data/update/UpdateDownloadState;


# direct methods
.method public synthetic constructor <init>(Lcom/example/data/update/UpdateDownloadState;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda19;->f$0:Lcom/example/data/update/UpdateDownloadState;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda19;->f$0:Lcom/example/data/update/UpdateDownloadState;

    invoke-static {v0}, Lcom/example/ui/components/SettingsDialogKt;->CheckForUpdatesView$lambda$131$lambda$126$lambda$114$lambda$113$lambda$112(Lcom/example/data/update/UpdateDownloadState;)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0
.end method
