.class public final synthetic Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Lcom/example/data/PandalItem;

.field public final synthetic f$1:Z

.field public final synthetic f$10:I

.field public final synthetic f$11:I

.field public final synthetic f$2:Z

.field public final synthetic f$3:Z

.field public final synthetic f$4:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$5:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$6:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$7:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$8:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$9:Landroidx/compose/ui/Modifier;


# direct methods
.method public synthetic constructor <init>(Lcom/example/data/PandalItem;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;II)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$0:Lcom/example/data/PandalItem;

    iput-boolean p2, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$1:Z

    iput-boolean p3, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$2:Z

    iput-boolean p4, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$3:Z

    iput-object p5, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$4:Lkotlin/jvm/functions/Function0;

    iput-object p6, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$5:Lkotlin/jvm/functions/Function0;

    iput-object p7, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$6:Lkotlin/jvm/functions/Function0;

    iput-object p8, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$7:Lkotlin/jvm/functions/Function0;

    iput-object p9, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$8:Lkotlin/jvm/functions/Function0;

    iput-object p10, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$9:Landroidx/compose/ui/Modifier;

    iput p11, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$10:I

    iput p12, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$11:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$0:Lcom/example/data/PandalItem;

    iget-boolean v1, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$1:Z

    iget-boolean v2, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$2:Z

    iget-boolean v3, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$3:Z

    iget-object v4, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$4:Lkotlin/jvm/functions/Function0;

    iget-object v5, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$5:Lkotlin/jvm/functions/Function0;

    iget-object v6, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$6:Lkotlin/jvm/functions/Function0;

    iget-object v7, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$7:Lkotlin/jvm/functions/Function0;

    iget-object v8, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$8:Lkotlin/jvm/functions/Function0;

    iget-object v9, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$9:Landroidx/compose/ui/Modifier;

    iget v10, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$10:I

    iget v11, p0, Lcom/example/ui/components/PandalCardKt$$ExternalSyntheticLambda6;->f$11:I

    move-object v12, p1

    check-cast v12, Landroidx/compose/runtime/Composer;

    move-object/from16 p1, p2

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v13

    invoke-static/range {v0 .. v13}, Lcom/example/ui/components/PandalCardKt;->PandalCard$lambda$49(Lcom/example/data/PandalItem;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;IILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
