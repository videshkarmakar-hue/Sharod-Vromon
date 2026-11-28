.class public final synthetic Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda3;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic f$0:Lcom/example/data/LocalTrainRouteData;

.field public final synthetic f$1:Ljava/util/Set;

.field public final synthetic f$2:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lcom/example/data/LocalTrainRouteData;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda3;->f$0:Lcom/example/data/LocalTrainRouteData;

    iput-object p2, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda3;->f$1:Ljava/util/Set;

    iput-object p3, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda3;->f$2:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda3;->f$0:Lcom/example/data/LocalTrainRouteData;

    iget-object v1, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda3;->f$1:Ljava/util/Set;

    iget-object v2, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda3;->f$2:Lkotlin/jvm/functions/Function1;

    move-object v3, p1

    check-cast v3, Landroidx/compose/animation/AnimatedVisibilityScope;

    move-object v4, p2

    check-cast v4, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-static/range {v0 .. v5}, Lcom/example/ui/components/TrainRouteComponentKt;->LocalTrainRouteCard$lambda$14$lambda$13(Lcom/example/data/LocalTrainRouteData;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/AnimatedVisibilityScope;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
