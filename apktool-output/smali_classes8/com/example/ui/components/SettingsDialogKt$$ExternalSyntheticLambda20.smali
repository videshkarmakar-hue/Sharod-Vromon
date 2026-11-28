.class public final synthetic Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda20;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Lcom/example/data/update/UpdateManager;

.field public final synthetic f$1:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/example/data/update/UpdateManager;Landroid/content/Context;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda20;->f$0:Lcom/example/data/update/UpdateManager;

    iput-object p2, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda20;->f$1:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda20;->f$0:Lcom/example/data/update/UpdateManager;

    iget-object v1, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda20;->f$1:Landroid/content/Context;

    invoke-static {v0, v1}, Lcom/example/ui/components/SettingsDialogKt;->CheckForUpdatesView$lambda$131$lambda$126$lambda$121$lambda$118$lambda$117(Lcom/example/data/update/UpdateManager;Landroid/content/Context;)Lkotlin/Unit;

    move-result-object v0

    return-object v0
.end method
