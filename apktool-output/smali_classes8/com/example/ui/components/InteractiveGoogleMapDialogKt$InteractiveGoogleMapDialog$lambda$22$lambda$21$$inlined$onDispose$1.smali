.class public final Lcom/example/ui/components/InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$lambda$22$lambda$21$$inlined$onDispose$1;
.super Ljava/lang/Object;
.source "Effects.kt"

# interfaces
.implements Landroidx/compose/runtime/DisposableEffectResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/components/InteractiveGoogleMapDialogKt;->InteractiveGoogleMapDialog(Lcom/example/data/PandalItem;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 InteractiveGoogleMapDialog.kt\ncom/example/ui/components/InteractiveGoogleMapDialogKt\n*L\n1#1,490:1\n184#2,2:491\n*E\n"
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
.field final synthetic $locationTracker$inlined:Lcom/example/location/LocationTracker;


# direct methods
.method public constructor <init>(Lcom/example/location/LocationTracker;)V
    .locals 0

    iput-object p1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$lambda$22$lambda$21$$inlined$onDispose$1;->$locationTracker$inlined:Lcom/example/location/LocationTracker;

    .line 64
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 2

    .line 66
    const/4 v0, 0x0

    .line 491
    .local v0, "$i$a$-onDispose-InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$2$1$1\\1\\66\\0":I
    iget-object v1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$lambda$22$lambda$21$$inlined$onDispose$1;->$locationTracker$inlined:Lcom/example/location/LocationTracker;

    invoke-virtual {v1}, Lcom/example/location/LocationTracker;->stopLocationUpdates()V

    .line 492
    nop

    .line 66
    .end local v0    # "$i$a$-onDispose-InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$2$1$1\\1\\66\\0":I
    nop

    .line 67
    return-void
.end method
