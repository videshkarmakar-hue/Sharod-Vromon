.class public final synthetic Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda23;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Lkotlinx/coroutines/CoroutineScope;

.field public final synthetic f$1:Lcom/example/data/update/UpdateManager;

.field public final synthetic f$2:Lcom/example/data/update/UpdateManifest;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/coroutines/CoroutineScope;Lcom/example/data/update/UpdateManager;Lcom/example/data/update/UpdateManifest;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda23;->f$0:Lkotlinx/coroutines/CoroutineScope;

    iput-object p2, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda23;->f$1:Lcom/example/data/update/UpdateManager;

    iput-object p3, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda23;->f$2:Lcom/example/data/update/UpdateManifest;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda23;->f$0:Lkotlinx/coroutines/CoroutineScope;

    iget-object v1, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda23;->f$1:Lcom/example/data/update/UpdateManager;

    iget-object v2, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda23;->f$2:Lcom/example/data/update/UpdateManifest;

    invoke-static {v0, v1, v2}, Lcom/example/ui/components/SettingsDialogKt;->CheckForUpdatesView$lambda$131$lambda$126$lambda$125$lambda$124$lambda$123(Lkotlinx/coroutines/CoroutineScope;Lcom/example/data/update/UpdateManager;Lcom/example/data/update/UpdateManifest;)Lkotlin/Unit;

    move-result-object v0

    return-object v0
.end method
