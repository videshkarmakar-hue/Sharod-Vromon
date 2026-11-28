.class final Lcom/example/ui/screens/MainPandalScreenKt$BonediBariView$3$1$5$5$1;
.super Ljava/lang/Object;
.source "MainPandalScreen.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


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
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/example/data/PandalItem;",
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


# direct methods
.method constructor <init>(Lcom/example/ui/PandalViewModel;)V
    .locals 0

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$BonediBariView$3$1$5$5$1;->$viewModel:Lcom/example/ui/PandalViewModel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1, "p1"    # Ljava/lang/Object;

    .line 1452
    move-object v0, p1

    check-cast v0, Lcom/example/data/PandalItem;

    invoke-virtual {p0, v0}, Lcom/example/ui/screens/MainPandalScreenKt$BonediBariView$3$1$5$5$1;->invoke(Lcom/example/data/PandalItem;)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke(Lcom/example/data/PandalItem;)V
    .locals 1
    .param p1, "pandalItem"    # Lcom/example/data/PandalItem;

    const-string v0, "pandalItem"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1452
    iget-object v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$BonediBariView$3$1$5$5$1;->$viewModel:Lcom/example/ui/PandalViewModel;

    invoke-virtual {v0, p1}, Lcom/example/ui/PandalViewModel;->openPandalDetail(Lcom/example/data/PandalItem;)V

    return-void
.end method
