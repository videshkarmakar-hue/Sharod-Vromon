.class public final synthetic Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda10;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Landroid/content/Context;

.field public final synthetic f$1:Lcom/example/data/TrainStationData;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/example/data/TrainStationData;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda10;->f$0:Landroid/content/Context;

    iput-object p2, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda10;->f$1:Lcom/example/data/TrainStationData;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda10;->f$0:Landroid/content/Context;

    iget-object v1, p0, Lcom/example/ui/components/TrainRouteComponentKt$$ExternalSyntheticLambda10;->f$1:Lcom/example/data/TrainStationData;

    invoke-static {v0, v1}, Lcom/example/ui/components/TrainRouteComponentKt;->TrainStationCard$lambda$32$lambda$27$lambda$26$lambda$21$lambda$20(Landroid/content/Context;Lcom/example/data/TrainStationData;)Lkotlin/Unit;

    move-result-object v0

    return-object v0
.end method
