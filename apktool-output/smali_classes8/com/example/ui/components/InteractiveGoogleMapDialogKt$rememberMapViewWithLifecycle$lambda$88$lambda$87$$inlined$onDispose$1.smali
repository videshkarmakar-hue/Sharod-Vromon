.class public final Lcom/example/ui/components/InteractiveGoogleMapDialogKt$rememberMapViewWithLifecycle$lambda$88$lambda$87$$inlined$onDispose$1;
.super Ljava/lang/Object;
.source "Effects.kt"

# interfaces
.implements Landroidx/compose/runtime/DisposableEffectResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/components/InteractiveGoogleMapDialogKt;->rememberMapViewWithLifecycle(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;Landroidx/compose/runtime/Composer;I)Lcom/google/android/gms/maps/MapView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 InteractiveGoogleMapDialog.kt\ncom/example/ui/components/InteractiveGoogleMapDialogKt\n*L\n1#1,490:1\n555#2,5:491\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0008\u0010\u0002\u001a\u00020\u0003H\u0016\u00a8\u0006\u0004\u00b8\u0006\u0000"
    }
    d2 = {
        "androidx/compose/runtime/DisposableEffectScope$onDispose$1",
        "Landroidx/compose/runtime/DisposableEffectResult;",
        "dispose",
        "",
        "runtime_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $lifecycleOwner$inlined:Landroidx/lifecycle/LifecycleOwner;

.field final synthetic $mapView$inlined:Lcom/google/android/gms/maps/MapView;

.field final synthetic $observer$inlined:Landroidx/lifecycle/LifecycleEventObserver;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/LifecycleEventObserver;Lcom/google/android/gms/maps/MapView;)V
    .locals 0

    iput-object p1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$rememberMapViewWithLifecycle$lambda$88$lambda$87$$inlined$onDispose$1;->$lifecycleOwner$inlined:Landroidx/lifecycle/LifecycleOwner;

    iput-object p2, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$rememberMapViewWithLifecycle$lambda$88$lambda$87$$inlined$onDispose$1;->$observer$inlined:Landroidx/lifecycle/LifecycleEventObserver;

    iput-object p3, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$rememberMapViewWithLifecycle$lambda$88$lambda$87$$inlined$onDispose$1;->$mapView$inlined:Lcom/google/android/gms/maps/MapView;

    .line 64
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 3

    .line 66
    const/4 v0, 0x0

    .line 491
    .local v0, "$i$a$-onDispose-InteractiveGoogleMapDialogKt$rememberMapViewWithLifecycle$1$1$1\\1\\66\\0":I
    iget-object v1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$rememberMapViewWithLifecycle$lambda$88$lambda$87$$inlined$onDispose$1;->$lifecycleOwner$inlined:Landroidx/lifecycle/LifecycleOwner;

    invoke-interface {v1}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    move-result-object v1

    iget-object v2, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$rememberMapViewWithLifecycle$lambda$88$lambda$87$$inlined$onDispose$1;->$observer$inlined:Landroidx/lifecycle/LifecycleEventObserver;

    check-cast v2, Landroidx/lifecycle/LifecycleObserver;

    invoke-virtual {v1, v2}, Landroidx/lifecycle/Lifecycle;->removeObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 492
    nop

    .line 493
    :try_start_0
    iget-object v1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$rememberMapViewWithLifecycle$lambda$88$lambda$87$$inlined$onDispose$1;->$mapView$inlined:Lcom/google/android/gms/maps/MapView;

    invoke-virtual {v1}, Lcom/google/android/gms/maps/MapView;->onDestroy()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 494
    :catch_0
    move-exception v1

    .line 495
    :goto_0
    nop

    .line 66
    .end local v0    # "$i$a$-onDispose-InteractiveGoogleMapDialogKt$rememberMapViewWithLifecycle$1$1$1\\1\\66\\0":I
    nop

    .line 67
    return-void
.end method
