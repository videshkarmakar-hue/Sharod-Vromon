.class public final synthetic Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda31;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# instance fields
.field public final synthetic f$0:Landroid/content/Context;

.field public final synthetic f$1:Lcom/example/data/update/UpdateManager;

.field public final synthetic f$2:Landroidx/compose/runtime/MutableState;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/example/data/update/UpdateManager;Landroidx/compose/runtime/MutableState;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda31;->f$0:Landroid/content/Context;

    iput-object p2, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda31;->f$1:Lcom/example/data/update/UpdateManager;

    iput-object p3, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda31;->f$2:Landroidx/compose/runtime/MutableState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda31;->f$0:Landroid/content/Context;

    iget-object v1, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda31;->f$1:Lcom/example/data/update/UpdateManager;

    iget-object v2, p0, Lcom/example/ui/components/SettingsDialogKt$$ExternalSyntheticLambda31;->f$2:Landroidx/compose/runtime/MutableState;

    move-object v3, p1

    check-cast v3, Landroidx/compose/animation/AnimatedContentScope;

    move-object v4, p2

    check-cast v4, Lcom/example/ui/components/SettingsSubPage;

    move-object v5, p3

    check-cast v5, Landroidx/compose/runtime/Composer;

    check-cast p4, Ljava/lang/Integer;

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static/range {v0 .. v6}, Lcom/example/ui/components/SettingsDialogKt;->SettingsDialog$lambda$24$lambda$23$lambda$22$lambda$21(Landroid/content/Context;Lcom/example/data/update/UpdateManager;Landroidx/compose/runtime/MutableState;Landroidx/compose/animation/AnimatedContentScope;Lcom/example/ui/components/SettingsSubPage;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
