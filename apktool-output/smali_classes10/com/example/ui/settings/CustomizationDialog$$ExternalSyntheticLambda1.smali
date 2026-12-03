.class public final synthetic Lcom/example/ui/settings/CustomizationDialog$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic f$0:Landroid/widget/Switch;

.field public final synthetic f$1:Landroid/widget/LinearLayout;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/Switch;Landroid/widget/LinearLayout;)V
    .registers 3

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/settings/CustomizationDialog$$ExternalSyntheticLambda1;->f$0:Landroid/widget/Switch;

    iput-object p2, p0, Lcom/example/ui/settings/CustomizationDialog$$ExternalSyntheticLambda1;->f$1:Landroid/widget/LinearLayout;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .registers 4

    .line 0
    iget-object v0, p0, Lcom/example/ui/settings/CustomizationDialog$$ExternalSyntheticLambda1;->f$0:Landroid/widget/Switch;

    iget-object v1, p0, Lcom/example/ui/settings/CustomizationDialog$$ExternalSyntheticLambda1;->f$1:Landroid/widget/LinearLayout;

    invoke-static {v0, v1, p1}, Lcom/example/ui/settings/CustomizationDialog;->lambda$addSwitch$1(Landroid/widget/Switch;Landroid/widget/LinearLayout;Landroid/view/View;)V

    return-void
.end method
