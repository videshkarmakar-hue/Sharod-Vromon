.class public final synthetic Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$1:Landroidx/compose/runtime/State;

.field public final synthetic f$2:Landroidx/compose/runtime/State;

.field public final synthetic f$3:Z

.field public final synthetic f$4:Landroid/view/View;

.field public final synthetic f$5:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$6:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$7:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;ZLandroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$0:Lkotlin/jvm/functions/Function0;

    iput-object p2, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$1:Landroidx/compose/runtime/State;

    iput-object p3, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$2:Landroidx/compose/runtime/State;

    iput-boolean p4, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$3:Z

    iput-object p5, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$4:Landroid/view/View;

    iput-object p6, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$5:Lkotlin/jvm/functions/Function0;

    iput-object p7, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$6:Lkotlin/jvm/functions/Function0;

    iput-object p8, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$7:Lkotlin/jvm/functions/Function0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$0:Lkotlin/jvm/functions/Function0;

    iget-object v1, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$1:Landroidx/compose/runtime/State;

    iget-object v2, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$2:Landroidx/compose/runtime/State;

    iget-boolean v3, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$3:Z

    iget-object v4, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$4:Landroid/view/View;

    iget-object v5, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$5:Lkotlin/jvm/functions/Function0;

    iget-object v6, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$6:Lkotlin/jvm/functions/Function0;

    iget-object v7, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda9;->f$7:Lkotlin/jvm/functions/Function0;

    move-object v8, p1

    check-cast v8, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v9

    invoke-static/range {v0 .. v9}, Lcom/example/ui/components/BonediBariShortcutDialogKt;->BonediBariShortcutDialog$lambda$27(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;ZLandroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
