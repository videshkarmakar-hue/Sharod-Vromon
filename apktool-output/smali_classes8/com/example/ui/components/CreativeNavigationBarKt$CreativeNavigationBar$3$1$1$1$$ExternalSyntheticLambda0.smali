.class public final synthetic Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lkotlin/jvm/internal/Ref$LongRef;

.field public final synthetic f$1:Landroidx/compose/runtime/MutableFloatState;

.field public final synthetic f$2:Landroidx/compose/runtime/MutableFloatState;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/MutableFloatState;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1$$ExternalSyntheticLambda0;->f$0:Lkotlin/jvm/internal/Ref$LongRef;

    iput-object p2, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1$$ExternalSyntheticLambda0;->f$1:Landroidx/compose/runtime/MutableFloatState;

    iput-object p3, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1$$ExternalSyntheticLambda0;->f$2:Landroidx/compose/runtime/MutableFloatState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1$$ExternalSyntheticLambda0;->f$0:Lkotlin/jvm/internal/Ref$LongRef;

    iget-object v1, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1$$ExternalSyntheticLambda0;->f$1:Landroidx/compose/runtime/MutableFloatState;

    iget-object v2, p0, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1$$ExternalSyntheticLambda0;->f$2:Landroidx/compose/runtime/MutableFloatState;

    check-cast p1, Landroidx/compose/animation/core/Animatable;

    invoke-static {v0, v1, v2, p1}, Lcom/example/ui/components/CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1;->invokeSuspend$lambda$0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/animation/core/Animatable;)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
