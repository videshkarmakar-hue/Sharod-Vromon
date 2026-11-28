.class public final synthetic Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda8;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Landroidx/lifecycle/LifecycleOwner;

.field public final synthetic f$1:Lcom/google/android/gms/maps/MapView;


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/LifecycleOwner;Lcom/google/android/gms/maps/MapView;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda8;->f$0:Landroidx/lifecycle/LifecycleOwner;

    iput-object p2, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda8;->f$1:Lcom/google/android/gms/maps/MapView;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda8;->f$0:Landroidx/lifecycle/LifecycleOwner;

    iget-object v1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda8;->f$1:Lcom/google/android/gms/maps/MapView;

    check-cast p1, Landroidx/compose/runtime/DisposableEffectScope;

    invoke-static {v0, v1, p1}, Lcom/example/ui/components/InteractiveGoogleMapDialogKt;->rememberMapViewWithLifecycle$lambda$88$lambda$87(Landroidx/lifecycle/LifecycleOwner;Lcom/google/android/gms/maps/MapView;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;

    move-result-object p1

    return-object p1
.end method
