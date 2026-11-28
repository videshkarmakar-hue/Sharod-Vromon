.class public final synthetic Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Landroidx/compose/animation/core/Animatable;

.field public final synthetic f$1:Lkotlinx/coroutines/CoroutineScope;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/Animatable;Lkotlinx/coroutines/CoroutineScope;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda2;->f$0:Landroidx/compose/animation/core/Animatable;

    iput-object p2, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda2;->f$1:Lkotlinx/coroutines/CoroutineScope;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda2;->f$0:Landroidx/compose/animation/core/Animatable;

    iget-object v1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda2;->f$1:Lkotlinx/coroutines/CoroutineScope;

    check-cast p1, Landroidx/compose/ui/input/pointer/PointerInputChange;

    check-cast p2, Ljava/lang/Float;

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    invoke-static {v0, v1, p1, p2}, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1;->invokeSuspend$lambda$2(Landroidx/compose/animation/core/Animatable;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/input/pointer/PointerInputChange;F)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
