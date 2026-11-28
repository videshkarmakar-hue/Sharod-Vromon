.class final Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "CreativeNavigationBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/components/CreativeNavigationBarKt;->CreativeNavigationBar(Lcom/example/data/TrailType;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/CoroutineScope;",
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
        "Lkotlinx/coroutines/CoroutineScope;"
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
    c = "com.example.ui.components.CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1"
    f = "CreativeNavigationBar.kt"
    i = {
        0x0
    }
    l = {
        0x10f
    }
    m = "invokeSuspend"
    n = {
        "prevTimeNanos"
    }
    s = {
        "L$0"
    }
.end annotation


# instance fields
.field final synthetic $lastSocketXPx$delegate:Landroidx/compose/runtime/MutableFloatState;

.field final synthetic $socketVelocityPxPerSec$delegate:Landroidx/compose/runtime/MutableFloatState;

.field final synthetic $socketXAnim:Landroidx/compose/animation/core/Animatable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/Animatable<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/AnimationVector1D;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $targetSocketXPx:F

.field final synthetic $view:Landroid/view/View;

.field L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/Animatable;FLandroid/view/View;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/MutableFloatState;Lkotlin/coroutines/Continuation;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/Animatable<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/AnimationVector1D;",
            ">;F",
            "Landroid/view/View;",
            "Landroidx/compose/runtime/MutableFloatState;",
            "Landroidx/compose/runtime/MutableFloatState;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$socketXAnim:Landroidx/compose/animation/core/Animatable;

    iput p2, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$targetSocketXPx:F

    iput-object p3, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$view:Landroid/view/View;

    iput-object p4, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$lastSocketXPx$delegate:Landroidx/compose/runtime/MutableFloatState;

    iput-object p5, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$socketVelocityPxPerSec$delegate:Landroidx/compose/runtime/MutableFloatState;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method static final invokeSuspend$lambda$0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/animation/core/Animatable;)Lkotlin/Unit;
    .locals 7
    .param p0, "$prevTimeNanos"    # Lkotlin/jvm/internal/Ref$LongRef;
    .param p1, "$lastSocketXPx$delegate"    # Landroidx/compose/runtime/MutableFloatState;
    .param p2, "$socketVelocityPxPerSec$delegate"    # Landroidx/compose/runtime/MutableFloatState;
    .param p3, "$this$animateTo"    # Landroidx/compose/animation/core/Animatable;

    .line 278
    invoke-virtual {p3}, Landroidx/compose/animation/core/Animatable;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    .line 279
    .local v0, "currentX":F
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v1

    .line 280
    .local v1, "currentTimeNanos":J
    iget-wide v3, p0, Lkotlin/jvm/internal/Ref$LongRef;->element:J

    const-wide/16 v5, 0x0

    cmp-long v3, v3, v5

    if-lez v3, :cond_0

    .line 281
    iget-wide v3, p0, Lkotlin/jvm/internal/Ref$LongRef;->element:J

    sub-long v3, v1, v3

    long-to-float v3, v3

    const v4, 0x4e6e6b28    # 1.0E9f

    div-float/2addr v3, v4

    .line 282
    .local v3, "dt":F
    const v4, 0x3a83126f    # 0.001f

    cmpl-float v4, v3, v4

    if-lez v4, :cond_0

    .line 283
    invoke-static {p1}, Lcom/example/ui/components/CreativeNavigationBarKt;->access$CreativeNavigationBar$lambda$52$lambda$51$lambda$16(Landroidx/compose/runtime/MutableFloatState;)F

    move-result v4

    sub-float v4, v0, v4

    div-float/2addr v4, v3

    invoke-static {p2, v4}, Lcom/example/ui/components/CreativeNavigationBarKt;->access$CreativeNavigationBar$lambda$52$lambda$51$lambda$14(Landroidx/compose/runtime/MutableFloatState;F)V

    .line 286
    .end local v3    # "dt":F
    :cond_0
    invoke-static {p1, v0}, Lcom/example/ui/components/CreativeNavigationBarKt;->access$CreativeNavigationBar$lambda$52$lambda$51$lambda$17(Landroidx/compose/runtime/MutableFloatState;F)V

    .line 287
    iput-wide v1, p0, Lkotlin/jvm/internal/Ref$LongRef;->element:J

    .line 288
    sget-object v3, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v3
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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

    new-instance v0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;

    iget-object v1, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$socketXAnim:Landroidx/compose/animation/core/Animatable;

    iget v2, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$targetSocketXPx:F

    iget-object v3, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$view:Landroid/view/View;

    iget-object v4, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$lastSocketXPx$delegate:Landroidx/compose/runtime/MutableFloatState;

    iget-object v5, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$socketVelocityPxPerSec$delegate:Landroidx/compose/runtime/MutableFloatState;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;-><init>(Landroidx/compose/animation/core/Animatable;FLandroid/view/View;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/MutableFloatState;Lkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/CoroutineScope;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object v0

    check-cast v0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {v0, v1}, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11
    .param p1, "$result"    # Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 269
    iget v1, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->label:I

    const/4 v2, 0x4

    packed-switch v1, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget-object v0, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/internal/Ref$LongRef;

    .local v0, "prevTimeNanos":Lkotlin/jvm/internal/Ref$LongRef;
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object v1, v0

    goto :goto_0

    .end local v0    # "prevTimeNanos":Lkotlin/jvm/internal/Ref$LongRef;
    :pswitch_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 270
    new-instance v1, Lkotlin/jvm/internal/Ref$LongRef;

    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 271
    .local v1, "prevTimeNanos":Lkotlin/jvm/internal/Ref$LongRef;
    iget-object v3, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$socketXAnim:Landroidx/compose/animation/core/Animatable;

    .line 272
    iget v4, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$targetSocketXPx:F

    invoke-static {v4}, Lkotlin/coroutines/jvm/internal/Boxing;->boxFloat(F)Ljava/lang/Float;

    move-result-object v4

    .line 274
    nop

    .line 275
    nop

    .line 273
    const v5, 0x3f428f5c    # 0.76f

    const/high16 v6, 0x43be0000    # 380.0f

    const/4 v7, 0x0

    invoke-static {v5, v6, v7, v2, v7}, Landroidx/compose/animation/core/AnimationSpecKt;->spring$default(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/SpringSpec;

    move-result-object v5

    check-cast v5, Landroidx/compose/animation/core/AnimationSpec;

    .line 271
    iget-object v6, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$lastSocketXPx$delegate:Landroidx/compose/runtime/MutableFloatState;

    iget-object v7, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$socketVelocityPxPerSec$delegate:Landroidx/compose/runtime/MutableFloatState;

    move-object v8, v7

    new-instance v7, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1$$ExternalSyntheticLambda0;

    invoke-direct {v7, v1, v6, v8}, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1$$ExternalSyntheticLambda0;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/MutableFloatState;)V

    move-object v8, p0

    check-cast v8, Lkotlin/coroutines/Continuation;

    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->L$0:Ljava/lang/Object;

    const/4 v6, 0x1

    iput v6, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->label:I

    const/4 v6, 0x0

    const/4 v9, 0x4

    const/4 v10, 0x0

    invoke-static/range {v3 .. v10}, Landroidx/compose/animation/core/Animatable;->animateTo$default(Landroidx/compose/animation/core/Animatable;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_0

    .line 269
    return-object v0

    .line 289
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$socketVelocityPxPerSec$delegate:Landroidx/compose/runtime/MutableFloatState;

    const/4 v3, 0x0

    invoke-static {v0, v3}, Lcom/example/ui/components/CreativeNavigationBarKt;->access$CreativeNavigationBar$lambda$52$lambda$51$lambda$14(Landroidx/compose/runtime/MutableFloatState;F)V

    .line 290
    nop

    .line 291
    :try_start_0
    iget-object v0, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->$view:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->performHapticFeedback(I)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    .line 292
    :catch_0
    move-exception v0

    .line 293
    :goto_1
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
