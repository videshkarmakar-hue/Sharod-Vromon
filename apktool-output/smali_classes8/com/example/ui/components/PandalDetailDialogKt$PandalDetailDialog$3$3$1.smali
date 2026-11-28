.class final Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "PandalDetailDialog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/components/PandalDetailDialogKt;->PandalDetailDialog(Lcom/example/data/PandalItem;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/input/pointer/PointerInputScope;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Landroidx/compose/ui/input/pointer/PointerInputScope;"
    }
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.example.ui.components.PandalDetailDialogKt$PandalDetailDialog$3$3$1"
    f = "PandalDetailDialog.kt"
    i = {
        0x0
    }
    l = {
        0xb2
    }
    m = "invokeSuspend"
    n = {
        "$this$pointerInput"
    }
    s = {
        "L$0"
    }
.end annotation


# instance fields
.field final synthetic $coroutineScope:Lkotlinx/coroutines/CoroutineScope;

.field final synthetic $dismissThresholdPx:F

.field final synthetic $dragOffsetY:Landroidx/compose/animation/core/Animatable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/Animatable<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/AnimationVector1D;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $isDialogVisible$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $onDismiss:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $view:Landroid/view/View;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/Animatable;FLkotlinx/coroutines/CoroutineScope;Landroid/view/View;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/Animatable<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/AnimationVector1D;",
            ">;F",
            "Lkotlinx/coroutines/CoroutineScope;",
            "Landroid/view/View;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$dragOffsetY:Landroidx/compose/animation/core/Animatable;

    iput p2, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$dismissThresholdPx:F

    iput-object p3, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$coroutineScope:Lkotlinx/coroutines/CoroutineScope;

    iput-object p4, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$view:Landroid/view/View;

    iput-object p5, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$onDismiss:Lkotlin/jvm/functions/Function0;

    iput-object p6, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$isDialogVisible$delegate:Landroidx/compose/runtime/MutableState;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p7}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method static final invokeSuspend$lambda$0(Landroidx/compose/animation/core/Animatable;FLkotlinx/coroutines/CoroutineScope;Landroid/view/View;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;)Lkotlin/Unit;
    .locals 9
    .param p0, "$dragOffsetY"    # Landroidx/compose/animation/core/Animatable;
    .param p1, "$dismissThresholdPx"    # F
    .param p2, "$coroutineScope"    # Lkotlinx/coroutines/CoroutineScope;
    .param p3, "$view"    # Landroid/view/View;
    .param p4, "$onDismiss"    # Lkotlin/jvm/functions/Function0;
    .param p5, "$isDialogVisible$delegate"    # Landroidx/compose/runtime/MutableState;

    .line 180
    invoke-virtual {p0}, Landroidx/compose/animation/core/Animatable;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    cmpl-float v0, v0, p1

    if-lez v0, :cond_0

    .line 181
    new-instance v1, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$1$1;

    const/4 v7, 0x0

    move-object v2, p0

    move-object v4, p2

    move-object v3, p3

    move-object v5, p4

    move-object v6, p5

    .end local p0    # "$dragOffsetY":Landroidx/compose/animation/core/Animatable;
    .end local p2    # "$coroutineScope":Lkotlinx/coroutines/CoroutineScope;
    .end local p3    # "$view":Landroid/view/View;
    .end local p4    # "$onDismiss":Lkotlin/jvm/functions/Function0;
    .end local p5    # "$isDialogVisible$delegate":Landroidx/compose/runtime/MutableState;
    .local v2, "$dragOffsetY":Landroidx/compose/animation/core/Animatable;
    .local v3, "$view":Landroid/view/View;
    .local v4, "$coroutineScope":Lkotlinx/coroutines/CoroutineScope;
    .local v5, "$onDismiss":Lkotlin/jvm/functions/Function0;
    .local v6, "$isDialogVisible$delegate":Landroidx/compose/runtime/MutableState;
    invoke-direct/range {v1 .. v7}, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$1$1;-><init>(Landroidx/compose/animation/core/Animatable;Landroid/view/View;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    move-object p0, v3

    move-object v3, v4

    move-object p2, v5

    move-object p3, v6

    .end local v4    # "$coroutineScope":Lkotlinx/coroutines/CoroutineScope;
    .end local v5    # "$onDismiss":Lkotlin/jvm/functions/Function0;
    .end local v6    # "$isDialogVisible$delegate":Landroidx/compose/runtime/MutableState;
    .local v3, "$coroutineScope":Lkotlinx/coroutines/CoroutineScope;
    .local p0, "$view":Landroid/view/View;
    .local p2, "$onDismiss":Lkotlin/jvm/functions/Function0;
    .local p3, "$isDialogVisible$delegate":Landroidx/compose/runtime/MutableState;
    move-object v6, v1

    check-cast v6, Lkotlin/jvm/functions/Function2;

    const/4 v7, 0x3

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    goto :goto_0

    .line 192
    .end local v2    # "$dragOffsetY":Landroidx/compose/animation/core/Animatable;
    .end local v3    # "$coroutineScope":Lkotlinx/coroutines/CoroutineScope;
    .local p0, "$dragOffsetY":Landroidx/compose/animation/core/Animatable;
    .local p2, "$coroutineScope":Lkotlinx/coroutines/CoroutineScope;
    .local p3, "$view":Landroid/view/View;
    .restart local p4    # "$onDismiss":Lkotlin/jvm/functions/Function0;
    .restart local p5    # "$isDialogVisible$delegate":Landroidx/compose/runtime/MutableState;
    :cond_0
    move-object v2, p0

    move-object v3, p2

    move-object p0, p3

    move-object p2, p4

    move-object p3, p5

    .end local p4    # "$onDismiss":Lkotlin/jvm/functions/Function0;
    .end local p5    # "$isDialogVisible$delegate":Landroidx/compose/runtime/MutableState;
    .restart local v2    # "$dragOffsetY":Landroidx/compose/animation/core/Animatable;
    .restart local v3    # "$coroutineScope":Lkotlinx/coroutines/CoroutineScope;
    .local p0, "$view":Landroid/view/View;
    .local p2, "$onDismiss":Lkotlin/jvm/functions/Function0;
    .local p3, "$isDialogVisible$delegate":Landroidx/compose/runtime/MutableState;
    new-instance p4, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$1$2;

    const/4 p5, 0x0

    invoke-direct {p4, v2, p5}, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$1$2;-><init>(Landroidx/compose/animation/core/Animatable;Lkotlin/coroutines/Continuation;)V

    move-object v6, p4

    check-cast v6, Lkotlin/jvm/functions/Function2;

    const/4 v7, 0x3

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    .line 202
    :goto_0
    sget-object p4, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p4
.end method

.method static final invokeSuspend$lambda$1(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/animation/core/Animatable;)Lkotlin/Unit;
    .locals 8
    .param p0, "$coroutineScope"    # Lkotlinx/coroutines/CoroutineScope;
    .param p1, "$dragOffsetY"    # Landroidx/compose/animation/core/Animatable;

    .line 204
    new-instance v0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$2$1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$2$1;-><init>(Landroidx/compose/animation/core/Animatable;Lkotlin/coroutines/Continuation;)V

    move-object v5, v0

    check-cast v5, Lkotlin/jvm/functions/Function2;

    const/4 v6, 0x3

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p0

    .end local p0    # "$coroutineScope":Lkotlinx/coroutines/CoroutineScope;
    .local v2, "$coroutineScope":Lkotlinx/coroutines/CoroutineScope;
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    .line 213
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method static final invokeSuspend$lambda$2(Landroidx/compose/animation/core/Animatable;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/input/pointer/PointerInputChange;F)Lkotlin/Unit;
    .locals 8
    .param p0, "$dragOffsetY"    # Landroidx/compose/animation/core/Animatable;
    .param p1, "$coroutineScope"    # Lkotlinx/coroutines/CoroutineScope;
    .param p2, "change"    # Landroidx/compose/ui/input/pointer/PointerInputChange;
    .param p3, "dragAmount"    # F

    .line 215
    const/4 v0, 0x0

    cmpl-float v1, p3, v0

    if-gtz v1, :cond_1

    invoke-virtual {p0}, Landroidx/compose/animation/core/Animatable;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    cmpl-float v0, v1, v0

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, p1

    goto :goto_1

    .line 216
    :cond_1
    :goto_0
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/PointerInputChange;->consume()V

    .line 217
    new-instance v0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$3$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p3, v1}, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$3$1;-><init>(Landroidx/compose/animation/core/Animatable;FLkotlin/coroutines/Continuation;)V

    move-object v5, v0

    check-cast v5, Lkotlin/jvm/functions/Function2;

    const/4 v6, 0x3

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p1

    .end local p1    # "$coroutineScope":Lkotlinx/coroutines/CoroutineScope;
    .local v2, "$coroutineScope":Lkotlinx/coroutines/CoroutineScope;
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    .line 221
    :goto_1
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    new-instance v0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;

    iget-object v1, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$dragOffsetY:Landroidx/compose/animation/core/Animatable;

    iget v2, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$dismissThresholdPx:F

    iget-object v3, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$coroutineScope:Lkotlinx/coroutines/CoroutineScope;

    iget-object v4, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$view:Landroid/view/View;

    iget-object v5, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$onDismiss:Lkotlin/jvm/functions/Function0;

    iget-object v6, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$isDialogVisible$delegate:Landroidx/compose/runtime/MutableState;

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;-><init>(Landroidx/compose/animation/core/Animatable;FLkotlinx/coroutines/CoroutineScope;Landroid/view/View;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    iput-object p1, v0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public final invoke(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/PointerInputScope;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object v0

    check-cast v0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {v0, v1}, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Landroidx/compose/ui/input/pointer/PointerInputScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->invoke(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10
    .param p1, "$result"    # Ljava/lang/Object;

    iget-object v0, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->L$0:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroidx/compose/ui/input/pointer/PointerInputScope;

    .local v1, "$this$pointerInput":Landroidx/compose/ui/input/pointer/PointerInputScope;
    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 177
    iget v2, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->label:I

    packed-switch v2, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 178
    iget-object v4, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$dragOffsetY:Landroidx/compose/animation/core/Animatable;

    iget v5, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$dismissThresholdPx:F

    iget-object v6, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$coroutineScope:Lkotlinx/coroutines/CoroutineScope;

    iget-object v7, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$view:Landroid/view/View;

    iget-object v8, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$onDismiss:Lkotlin/jvm/functions/Function0;

    iget-object v9, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$isDialogVisible$delegate:Landroidx/compose/runtime/MutableState;

    new-instance v3, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$$ExternalSyntheticLambda0;

    invoke-direct/range {v3 .. v9}, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$$ExternalSyntheticLambda0;-><init>(Landroidx/compose/animation/core/Animatable;FLkotlinx/coroutines/CoroutineScope;Landroid/view/View;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;)V

    iget-object v2, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$coroutineScope:Lkotlinx/coroutines/CoroutineScope;

    iget-object v4, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$dragOffsetY:Landroidx/compose/animation/core/Animatable;

    move-object v5, v4

    new-instance v4, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$$ExternalSyntheticLambda1;

    invoke-direct {v4, v2, v5}, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$$ExternalSyntheticLambda1;-><init>(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/animation/core/Animatable;)V

    iget-object v2, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$dragOffsetY:Landroidx/compose/animation/core/Animatable;

    iget-object v5, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->$coroutineScope:Lkotlinx/coroutines/CoroutineScope;

    move-object v6, v5

    new-instance v5, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$$ExternalSyntheticLambda2;

    invoke-direct {v5, v2, v6}, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1$$ExternalSyntheticLambda2;-><init>(Landroidx/compose/animation/core/Animatable;Lkotlinx/coroutines/CoroutineScope;)V

    move-object v6, p0

    check-cast v6, Lkotlin/coroutines/Continuation;

    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->L$0:Ljava/lang/Object;

    const/4 v2, 0x1

    iput v2, p0, Lcom/example/ui/components/PandalDetailDialogKt$PandalDetailDialog$3$3$1;->label:I

    const/4 v2, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/gestures/DragGestureDetectorKt;->detectVerticalDragGestures$default(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v0, :cond_0

    .line 177
    return-object v0

    .line 223
    :cond_0
    :goto_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
