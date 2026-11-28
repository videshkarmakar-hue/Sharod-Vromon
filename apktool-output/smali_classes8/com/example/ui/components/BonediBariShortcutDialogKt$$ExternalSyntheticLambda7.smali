.class public final synthetic Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda7;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Landroidx/compose/ui/graphics/vector/ImageVector;

.field public final synthetic f$1:Ljava/lang/String;

.field public final synthetic f$2:Ljava/lang/String;

.field public final synthetic f$3:Z

.field public final synthetic f$4:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda7;->f$0:Landroidx/compose/ui/graphics/vector/ImageVector;

    iput-object p2, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda7;->f$1:Ljava/lang/String;

    iput-object p3, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda7;->f$2:Ljava/lang/String;

    iput-boolean p4, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda7;->f$3:Z

    iput-object p5, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda7;->f$4:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda7;->f$0:Landroidx/compose/ui/graphics/vector/ImageVector;

    iget-object v1, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda7;->f$1:Ljava/lang/String;

    iget-object v2, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda7;->f$2:Ljava/lang/String;

    iget-boolean v3, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda7;->f$3:Z

    iget-object v4, p0, Lcom/example/ui/components/BonediBariShortcutDialogKt$$ExternalSyntheticLambda7;->f$4:Ljava/lang/String;

    move-object v5, p1

    check-cast v5, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static/range {v0 .. v6}, Lcom/example/ui/components/BonediBariShortcutDialogKt;->ShortcutItemRow$lambda$38(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
