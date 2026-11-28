.class final Lcom/example/ui/screens/MainPandalScreenKt$BonediBariView$3$1$5$1$1;
.super Ljava/lang/Object;
.source "MainPandalScreen.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/screens/MainPandalScreenKt;->BonediBariView(Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $viewModel:Lcom/example/ui/PandalViewModel;

.field final synthetic $zone:Lcom/example/data/ZoneSection;


# direct methods
.method constructor <init>(Lcom/example/ui/PandalViewModel;Lcom/example/data/ZoneSection;)V
    .locals 0

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$BonediBariView$3$1$5$1$1;->$viewModel:Lcom/example/ui/PandalViewModel;

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$BonediBariView$3$1$5$1$1;->$zone:Lcom/example/data/ZoneSection;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1448
    invoke-virtual {p0}, Lcom/example/ui/screens/MainPandalScreenKt$BonediBariView$3$1$5$1$1;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 1448
    iget-object v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$BonediBariView$3$1$5$1$1;->$viewModel:Lcom/example/ui/PandalViewModel;

    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$BonediBariView$3$1$5$1$1;->$zone:Lcom/example/data/ZoneSection;

    invoke-virtual {v1}, Lcom/example/data/ZoneSection;->getId()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v0, v1, v2, v3, v2}, Lcom/example/ui/PandalViewModel;->toggleZoneExpansion$default(Lcom/example/ui/PandalViewModel;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    return-void
.end method
