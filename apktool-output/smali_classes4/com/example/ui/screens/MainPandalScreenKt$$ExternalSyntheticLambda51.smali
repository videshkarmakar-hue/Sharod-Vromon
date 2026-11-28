.class public final synthetic Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda51;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lcom/example/ui/PandalViewModel;


# direct methods
.method public synthetic constructor <init>(Lcom/example/ui/PandalViewModel;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda51;->f$0:Lcom/example/ui/PandalViewModel;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda51;->f$0:Lcom/example/ui/PandalViewModel;

    check-cast p1, Lcom/example/ui/FilterStatus;

    invoke-static {v0, p1}, Lcom/example/ui/screens/MainPandalScreenKt;->MainPandalScreen$lambda$111$lambda$110$lambda$109$lambda$108$lambda$86$lambda$83$lambda$82(Lcom/example/ui/PandalViewModel;Lcom/example/ui/FilterStatus;)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
