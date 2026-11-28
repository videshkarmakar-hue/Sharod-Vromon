.class public final synthetic Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda11;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Z

.field public final synthetic f$1:Z

.field public final synthetic f$2:Z


# direct methods
.method public synthetic constructor <init>(ZZZ)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda11;->f$0:Z

    iput-boolean p2, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda11;->f$1:Z

    iput-boolean p3, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda11;->f$2:Z

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 0
    iget-boolean v0, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda11;->f$0:Z

    iget-boolean v1, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda11;->f$1:Z

    iget-boolean v2, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda11;->f$2:Z

    check-cast p1, Landroidx/compose/ui/graphics/drawscope/DrawScope;

    invoke-static {v0, v1, v2, p1}, Lcom/example/ui/components/PandalCardKt;->PandalCard$lambda$21$lambda$20(ZZZLandroidx/compose/ui/graphics/drawscope/DrawScope;)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
