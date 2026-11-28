.class public final synthetic Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda5;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Landroidx/compose/animation/core/Animatable;

.field public final synthetic f$1:Landroidx/compose/runtime/State;

.field public final synthetic f$2:Landroidx/compose/runtime/State;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/Animatable;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda5;->f$0:Landroidx/compose/animation/core/Animatable;

    iput-object p2, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda5;->f$1:Landroidx/compose/runtime/State;

    iput-object p3, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda5;->f$2:Landroidx/compose/runtime/State;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda5;->f$0:Landroidx/compose/animation/core/Animatable;

    iget-object v1, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda5;->f$1:Landroidx/compose/runtime/State;

    iget-object v2, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda5;->f$2:Landroidx/compose/runtime/State;

    check-cast p1, Landroidx/compose/ui/graphics/GraphicsLayerScope;

    invoke-static {v0, v1, v2, p1}, Lcom/example/ui/components/PandalDetailDialogKt;->PandalDetailDialog$lambda$56$lambda$15$lambda$14(Landroidx/compose/animation/core/Animatable;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/ui/graphics/GraphicsLayerScope;)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
