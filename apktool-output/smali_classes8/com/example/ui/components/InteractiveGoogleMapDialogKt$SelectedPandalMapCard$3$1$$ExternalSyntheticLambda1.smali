.class public final synthetic Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Lkotlinx/coroutines/CoroutineScope;

.field public final synthetic f$1:Landroidx/compose/animation/core/Animatable;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/animation/core/Animatable;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda1;->f$0:Lkotlinx/coroutines/CoroutineScope;

    iput-object p2, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda1;->f$1:Landroidx/compose/animation/core/Animatable;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda1;->f$0:Lkotlinx/coroutines/CoroutineScope;

    iget-object v1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda1;->f$1:Landroidx/compose/animation/core/Animatable;

    invoke-static {v0, v1}, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1;->invokeSuspend$lambda$1(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/animation/core/Animatable;)Lkotlin/Unit;

    move-result-object v0

    return-object v0
.end method
