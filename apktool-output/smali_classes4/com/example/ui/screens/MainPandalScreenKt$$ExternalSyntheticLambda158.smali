.class public final synthetic Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda158;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Z

.field public final synthetic f$1:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$2:Landroidx/compose/runtime/MutableState;


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda158;->f$0:Z

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda158;->f$1:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda158;->f$2:Landroidx/compose/runtime/MutableState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 0
    iget-boolean v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda158;->f$0:Z

    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda158;->f$1:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda158;->f$2:Landroidx/compose/runtime/MutableState;

    check-cast p1, Landroidx/compose/ui/layout/LayoutCoordinates;

    invoke-static {v0, v1, v2, p1}, Lcom/example/ui/screens/MainPandalScreenKt;->KalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$399$lambda$398$lambda$397(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/layout/LayoutCoordinates;)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
