.class public final synthetic Lcom/example/ui/PandalViewModel$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Landroid/app/Application;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Application;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/PandalViewModel$$ExternalSyntheticLambda0;->f$0:Landroid/app/Application;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Lcom/example/ui/PandalViewModel$$ExternalSyntheticLambda0;->f$0:Landroid/app/Application;

    invoke-static {v0}, Lcom/example/ui/PandalViewModel;->updateManager_delegate$lambda$0(Landroid/app/Application;)Lcom/example/data/update/UpdateManager;

    move-result-object v0

    return-object v0
.end method
