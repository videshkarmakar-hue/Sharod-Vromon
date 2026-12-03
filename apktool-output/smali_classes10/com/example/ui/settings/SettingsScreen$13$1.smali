.class Lcom/example/ui/settings/SettingsScreen$13$1;
.super Ljava/lang/Object;
.source "SettingsScreen.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/settings/SettingsScreen$13;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/settings/SettingsScreen$13;

.field final synthetic val$body:Landroid/widget/LinearLayout;


# direct methods
.method constructor <init>(Lcom/example/ui/settings/SettingsScreen$13;Landroid/widget/LinearLayout;)V
    .registers 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 304
    iput-object p2, p0, Lcom/example/ui/settings/SettingsScreen$13$1;->val$body:Landroid/widget/LinearLayout;

    iput-object p1, p0, Lcom/example/ui/settings/SettingsScreen$13$1;->this$0:Lcom/example/ui/settings/SettingsScreen$13;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 305
    iget-object v0, p0, Lcom/example/ui/settings/SettingsScreen$13$1;->val$body:Landroid/widget/LinearLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    return-void
.end method
