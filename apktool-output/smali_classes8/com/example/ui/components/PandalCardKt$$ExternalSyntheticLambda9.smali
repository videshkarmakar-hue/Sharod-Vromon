.class public final synthetic Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda9;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Landroidx/compose/animation/core/Animatable;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/Animatable;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda9;->f$0:Landroidx/compose/animation/core/Animatable;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda9;->f$0:Landroidx/compose/animation/core/Animatable;

    check-cast p1, Landroidx/compose/ui/unit/Density;

    invoke-static {v0, p1}, Lcom/example/ui/components/PandalCardKt;->PandalCard$lambda$16$lambda$15(Landroidx/compose/animation/core/Animatable;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/unit/IntOffset;

    move-result-object p1

    return-object p1
.end method
