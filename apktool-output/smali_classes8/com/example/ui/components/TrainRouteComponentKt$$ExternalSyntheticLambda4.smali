.class public final synthetic Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Lcom/example/data/LocalTrainRouteData;

.field public final synthetic f$1:Z

.field public final synthetic f$2:Ljava/util/Set;

.field public final synthetic f$3:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$4:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$5:Landroidx/compose/ui/Modifier;

.field public final synthetic f$6:I

.field public final synthetic f$7:I


# direct methods
.method public synthetic constructor <init>(Lcom/example/data/LocalTrainRouteData;ZLjava/util/Set;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;II)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$0:Lcom/example/data/LocalTrainRouteData;

    iput-boolean p2, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$1:Z

    iput-object p3, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$2:Ljava/util/Set;

    iput-object p4, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$3:Lkotlin/jvm/functions/Function0;

    iput-object p5, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$4:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$5:Landroidx/compose/ui/Modifier;

    iput p7, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$6:I

    iput p8, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$7:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$0:Lcom/example/data/LocalTrainRouteData;

    iget-boolean v1, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$1:Z

    iget-object v2, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$2:Ljava/util/Set;

    iget-object v3, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$3:Lkotlin/jvm/functions/Function0;

    iget-object v4, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$4:Lkotlin/jvm/functions/Function1;

    iget-object v5, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$5:Landroidx/compose/ui/Modifier;

    iget v6, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$6:I

    iget v7, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda4;->f$7:I

    move-object v8, p1

    check-cast v8, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v9

    invoke-static/range {v0 .. v9}, Lcom/example/ui/components/TrainRouteComponentKt;->LocalTrainRouteCard$lambda$15(Lcom/example/data/LocalTrainRouteData;ZLjava/util/Set;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;IILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
