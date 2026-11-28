.class public final synthetic Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda7;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Ljava/lang/String;

.field public final synthetic f$1:Lcom/example/data/TrainPlatformExitGroup;

.field public final synthetic f$2:Ljava/util/Set;

.field public final synthetic f$3:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$4:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lcom/example/data/TrainPlatformExitGroup;Ljava/util/Set;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda7;->f$0:Ljava/lang/String;

    iput-object p2, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda7;->f$1:Lcom/example/data/TrainPlatformExitGroup;

    iput-object p3, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda7;->f$2:Ljava/util/Set;

    iput-object p4, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda7;->f$3:Lkotlin/jvm/functions/Function1;

    iput p5, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda7;->f$4:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda7;->f$0:Ljava/lang/String;

    iget-object v1, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda7;->f$1:Lcom/example/data/TrainPlatformExitGroup;

    iget-object v2, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda7;->f$2:Ljava/util/Set;

    iget-object v3, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda7;->f$3:Lkotlin/jvm/functions/Function1;

    iget v4, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda7;->f$4:I

    move-object v5, p1

    check-cast v5, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static/range {v0 .. v6}, Lcom/example/ui/components/TrainRouteComponentKt;->TrainPlatformExitSection$lambda$46(Ljava/lang/String;Lcom/example/data/TrainPlatformExitGroup;Ljava/util/Set;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
