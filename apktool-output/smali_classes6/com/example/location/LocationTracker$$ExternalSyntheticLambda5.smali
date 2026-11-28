.class public final synthetic Lcom/example/location/LocationTracker$$ExternalSyntheticLambda5;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$1:Lcom/example/location/LocationTracker;

.field public final synthetic f$2:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;Lcom/example/location/LocationTracker;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda5;->f$0:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda5;->f$1:Lcom/example/location/LocationTracker;

    iput-object p3, p0, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda5;->f$2:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 0
    iget-object v0, p0, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda5;->f$0:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda5;->f$1:Lcom/example/location/LocationTracker;

    iget-object v2, p0, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda5;->f$2:Lkotlin/jvm/functions/Function1;

    check-cast p1, Landroid/location/Location;

    invoke-static {v0, v1, v2, p1}, Lcom/example/location/LocationTracker;->getCurrentLocation$lambda$2(Lkotlin/jvm/functions/Function1;Lcom/example/location/LocationTracker;Lkotlin/jvm/functions/Function1;Landroid/location/Location;)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
