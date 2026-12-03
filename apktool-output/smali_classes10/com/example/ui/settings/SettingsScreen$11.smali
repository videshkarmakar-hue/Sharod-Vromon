.class Lcom/example/ui/settings/SettingsScreen$11;
.super Ljava/lang/Object;
.source "SettingsScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/settings/SettingsScreen;->show(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$activity:Landroid/app/Activity;


# direct methods
.method constructor <init>(Landroid/app/Activity;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 167
    iput-object p1, p0, Lcom/example/ui/settings/SettingsScreen$11;->val$activity:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 169
    iget-object p1, p0, Lcom/example/ui/settings/SettingsScreen$11;->val$activity:Landroid/app/Activity;

    const-string v0, "About App"

    const-string v1, "Sharod Vromon \u2014 a guide to the Durga Puja pandals of Kolkata. Discover, plan and explore with a bold, slate-themed interface."

    # invokes: Lcom/example/ui/settings/SettingsScreen;->showInfo(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V
    invoke-static {p1, v0, v1}, Lcom/example/ui/settings/SettingsScreen;->access$100(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    return-void
.end method
