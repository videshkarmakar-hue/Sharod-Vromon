.class public final synthetic Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda9;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lcom/google/android/gms/maps/MapView;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/maps/MapView;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda9;->f$0:Lcom/google/android/gms/maps/MapView;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda9;->f$0:Lcom/google/android/gms/maps/MapView;

    check-cast p1, Landroid/content/Context;

    invoke-static {v0, p1}, Lcom/example/ui/components/InteractiveGoogleMapDialogKt;->GoogleMapViewContainer$lambda$76$lambda$75(Lcom/google/android/gms/maps/MapView;Landroid/content/Context;)Lcom/google/android/gms/maps/MapView;

    move-result-object p1

    return-object p1
.end method
