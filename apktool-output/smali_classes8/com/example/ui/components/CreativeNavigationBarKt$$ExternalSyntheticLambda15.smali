.class public final synthetic Lcom/example/ui/components/CreativeNavigationBarKt$$ExternalSyntheticLambda15;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic f$0:J

.field public final synthetic f$1:Landroidx/compose/runtime/State;


# direct methods
.method public synthetic constructor <init>(JLandroidx/compose/runtime/State;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/example/ui/components/CreativeNavigationBarKt$$ExternalSyntheticLambda15;->f$0:J

    iput-object p3, p0, Lcom/example/ui/components/CreativeNavigationBarKt$$ExternalSyntheticLambda15;->f$1:Landroidx/compose/runtime/State;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 0
    iget-wide v0, p0, Lcom/example/ui/components/CreativeNavigationBarKt$$ExternalSyntheticLambda15;->f$0:J

    iget-object v2, p0, Lcom/example/ui/components/CreativeNavigationBarKt$$ExternalSyntheticLambda15;->f$1:Landroidx/compose/runtime/State;

    move-object v3, p1

    check-cast v3, Lcom/example/ui/components/NavSocketItem;

    move-object v4, p2

    check-cast v4, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-static/range {v0 .. v5}, Lcom/example/ui/components/CreativeNavigationBarKt;->CreativeNavigationBar$lambda$52$lambda$51$lambda$50$lambda$49(JLandroidx/compose/runtime/State;Lcom/example/ui/components/NavSocketItem;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
