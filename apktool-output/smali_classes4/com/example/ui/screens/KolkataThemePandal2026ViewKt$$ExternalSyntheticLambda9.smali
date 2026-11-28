.class public final synthetic Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Lcom/example/ui/PandalUiState;

.field public final synthetic f$1:Lcom/example/ui/PandalViewModel;

.field public final synthetic f$2:Landroidx/compose/ui/Modifier;

.field public final synthetic f$3:I

.field public final synthetic f$4:I


# direct methods
.method public synthetic constructor <init>(Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Landroidx/compose/ui/Modifier;II)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9;->f$0:Lcom/example/ui/PandalUiState;

    iput-object p2, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9;->f$1:Lcom/example/ui/PandalViewModel;

    iput-object p3, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9;->f$2:Landroidx/compose/ui/Modifier;

    iput p4, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9;->f$3:I

    iput p5, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9;->f$4:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 0
    iget-object v0, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9;->f$0:Lcom/example/ui/PandalUiState;

    iget-object v1, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9;->f$1:Lcom/example/ui/PandalViewModel;

    iget-object v2, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9;->f$2:Landroidx/compose/ui/Modifier;

    iget v3, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9;->f$3:I

    iget v4, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9;->f$4:I

    move-object v5, p1

    check-cast v5, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static/range {v0 .. v6}, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt;->KolkataThemePandal2026View$lambda$17(Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Landroidx/compose/ui/Modifier;IILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
