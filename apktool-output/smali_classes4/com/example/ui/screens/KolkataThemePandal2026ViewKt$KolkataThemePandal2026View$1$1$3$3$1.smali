.class final Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$1$1$3$3$1;
.super Ljava/lang/Object;
.source "KolkataThemePandal2026View.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/screens/KolkataThemePandal2026ViewKt;->KolkataThemePandal2026View(Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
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
.field final synthetic $context:Landroid/content/Context;

.field final synthetic $item:Lcom/example/data/ThemePandalItem;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/example/data/ThemePandalItem;)V
    .locals 0

    iput-object p1, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$1$1$3$3$1;->$context:Landroid/content/Context;

    iput-object p2, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$1$1$3$3$1;->$item:Lcom/example/data/ThemePandalItem;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 202
    invoke-virtual {p0}, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$1$1$3$3$1;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 203
    sget-object v0, Lcom/example/utils/IntentUtils;->INSTANCE:Lcom/example/utils/IntentUtils;

    iget-object v1, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$1$1$3$3$1;->$context:Landroid/content/Context;

    iget-object v2, p0, Lcom/example/ui/screens/KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$1$1$3$3$1;->$item:Lcom/example/data/ThemePandalItem;

    invoke-virtual {v2}, Lcom/example/data/ThemePandalItem;->getMapQuery()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/example/utils/IntentUtils;->openGoogleMaps(Landroid/content/Context;Ljava/lang/String;)V

    .line 204
    return-void
.end method
