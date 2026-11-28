.class public final synthetic Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda20;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroidx/lifecycle/LifecycleEventObserver;


# instance fields
.field public final synthetic f$0:Lcom/google/android/gms/maps/MapView;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/maps/MapView;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda20;->f$0:Lcom/google/android/gms/maps/MapView;

    return-void
.end method


# virtual methods
.method public final onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V
    .locals 1

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda20;->f$0:Lcom/google/android/gms/maps/MapView;

    invoke-static {v0, p1, p2}, Lcom/example/ui/components/InteractiveGoogleMapDialogKt;->rememberMapViewWithLifecycle$lambda$88$lambda$87$lambda$85(Lcom/google/android/gms/maps/MapView;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V

    return-void
.end method
