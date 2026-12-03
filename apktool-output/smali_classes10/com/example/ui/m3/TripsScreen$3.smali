.class Lcom/example/ui/m3/TripsScreen$3;
.super Ljava/lang/Object;
.source "TripsScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/TripsScreen;->content()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/TripsScreen;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/TripsScreen;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 144
    iput-object p1, p0, Lcom/example/ui/m3/TripsScreen$3;->this$0:Lcom/example/ui/m3/TripsScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 147
    new-instance p1, Landroid/app/AlertDialog$Builder;

    iget-object v0, p0, Lcom/example/ui/m3/TripsScreen$3;->this$0:Lcom/example/ui/m3/TripsScreen;

    # getter for: Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;
    invoke-static {v0}, Lcom/example/ui/m3/TripsScreen;->access$100(Lcom/example/ui/m3/TripsScreen;)Landroid/app/Activity;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 148
    const-string v0, "Clear visited pandals?"

    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 149
    const-string v0, "This removes your visited marks. It cannot be undone."

    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 150
    const-string v0, "Cancel"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    new-instance v0, Lcom/example/ui/m3/TripsScreen$3$1;

    invoke-direct {v0, p0}, Lcom/example/ui/m3/TripsScreen$3$1;-><init>(Lcom/example/ui/m3/TripsScreen$3;)V

    .line 151
    const-string v1, "Clear"

    invoke-virtual {p1, v1, v0}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 158
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 159
    return-void
.end method
