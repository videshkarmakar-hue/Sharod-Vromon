.class public final synthetic Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda15;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lcom/google/android/gms/maps/GoogleMap$OnMarkerClickListener;


# instance fields
.field public final synthetic f$0:Ljava/util/Map;

.field public final synthetic f$1:Landroidx/compose/runtime/State;


# direct methods
.method public synthetic constructor <init>(Ljava/util/Map;Landroidx/compose/runtime/State;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda15;->f$0:Ljava/util/Map;

    iput-object p2, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda15;->f$1:Landroidx/compose/runtime/State;

    return-void
.end method


# virtual methods
.method public final onMarkerClick(Lcom/google/android/gms/maps/model/Marker;)Z
    .locals 2

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda15;->f$0:Ljava/util/Map;

    iget-object v1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda15;->f$1:Landroidx/compose/runtime/State;

    invoke-static {v0, v1, p1}, Lcom/example/ui/components/InteractiveGoogleMapDialogKt;->GoogleMapViewContainer$lambda$81$lambda$80$lambda$79$lambda$78(Ljava/util/Map;Landroidx/compose/runtime/State;Lcom/google/android/gms/maps/model/Marker;)Z

    move-result p1

    return p1
.end method
