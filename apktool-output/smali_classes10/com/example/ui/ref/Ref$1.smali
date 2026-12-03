.class Lcom/example/ui/ref/Ref$1;
.super Landroid/view/ViewOutlineProvider;
.source "Ref.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/Ref;->outline(Landroid/view/View;F)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$radiusDp:F


# direct methods
.method constructor <init>(Landroid/content/Context;F)V
    .registers 3

    .line 91
    iput-object p1, p0, Lcom/example/ui/ref/Ref$1;->val$context:Landroid/content/Context;

    iput p2, p0, Lcom/example/ui/ref/Ref$1;->val$radiusDp:F

    invoke-direct {p0}, Landroid/view/ViewOutlineProvider;-><init>()V

    return-void
.end method


# virtual methods
.method public getOutline(Landroid/view/View;Landroid/graphics/Outline;)V
    .registers 9

    .line 94
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v3

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v4

    iget-object p1, p0, Lcom/example/ui/ref/Ref$1;->val$context:Landroid/content/Context;

    iget v0, p0, Lcom/example/ui/ref/Ref$1;->val$radiusDp:F

    invoke-static {p1, v0}, Lcom/example/ui/ref/Ref;->radiusPx(Landroid/content/Context;F)I

    move-result p1

    int-to-float v5, p1

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v0, p2

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 95
    return-void
.end method
