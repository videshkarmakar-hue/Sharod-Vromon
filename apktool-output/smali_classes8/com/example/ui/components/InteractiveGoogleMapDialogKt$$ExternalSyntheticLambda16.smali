.class public final synthetic Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lcom/google/android/gms/maps/OnMapReadyCallback;


# instance fields
.field public final synthetic f$0:Ljava/util/Map;

.field public final synthetic f$1:Ljava/util/List;

.field public final synthetic f$2:Lcom/example/data/PandalItem;

.field public final synthetic f$3:Landroidx/compose/runtime/State;

.field public final synthetic f$4:Landroidx/compose/runtime/State;


# direct methods
.method public synthetic constructor <init>(Ljava/util/Map;Ljava/util/List;Lcom/example/data/PandalItem;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16;->f$0:Ljava/util/Map;

    iput-object p2, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16;->f$1:Ljava/util/List;

    iput-object p3, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16;->f$2:Lcom/example/data/PandalItem;

    iput-object p4, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16;->f$3:Landroidx/compose/runtime/State;

    iput-object p5, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16;->f$4:Landroidx/compose/runtime/State;

    return-void
.end method


# virtual methods
.method public final onMapReady(Lcom/google/android/gms/maps/GoogleMap;)V
    .locals 6

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16;->f$0:Ljava/util/Map;

    iget-object v1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16;->f$1:Ljava/util/List;

    iget-object v2, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16;->f$2:Lcom/example/data/PandalItem;

    iget-object v3, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16;->f$3:Landroidx/compose/runtime/State;

    iget-object v4, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16;->f$4:Landroidx/compose/runtime/State;

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Lcom/example/ui/components/InteractiveGoogleMapDialogKt;->GoogleMapViewContainer$lambda$81$lambda$80$lambda$79(Ljava/util/Map;Ljava/util/List;Lcom/example/data/PandalItem;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Lcom/google/android/gms/maps/GoogleMap;)V

    return-void
.end method
