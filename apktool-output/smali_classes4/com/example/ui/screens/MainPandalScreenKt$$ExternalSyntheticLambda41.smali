.class public final synthetic Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Lcom/example/data/ZoneSection;

.field public final synthetic f$1:Ljava/util/Set;

.field public final synthetic f$10:I

.field public final synthetic f$11:I

.field public final synthetic f$2:Ljava/util/Set;

.field public final synthetic f$3:Ljava/lang/String;

.field public final synthetic f$4:J

.field public final synthetic f$5:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$6:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$7:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$8:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$9:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lcom/example/data/ZoneSection;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;II)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$0:Lcom/example/data/ZoneSection;

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$1:Ljava/util/Set;

    iput-object p3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$2:Ljava/util/Set;

    iput-object p4, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$3:Ljava/lang/String;

    iput-wide p5, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$4:J

    iput-object p7, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$5:Lkotlin/jvm/functions/Function1;

    iput-object p8, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$6:Lkotlin/jvm/functions/Function1;

    iput-object p9, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$7:Lkotlin/jvm/functions/Function1;

    iput-object p10, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$8:Lkotlin/jvm/functions/Function1;

    iput-object p11, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$9:Lkotlin/jvm/functions/Function1;

    iput p12, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$10:I

    iput p13, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$11:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 0
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$0:Lcom/example/data/ZoneSection;

    iget-object v2, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$1:Ljava/util/Set;

    iget-object v3, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$2:Ljava/util/Set;

    iget-object v4, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$3:Ljava/lang/String;

    iget-wide v5, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$4:J

    iget-object v7, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$5:Lkotlin/jvm/functions/Function1;

    iget-object v8, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$6:Lkotlin/jvm/functions/Function1;

    iget-object v9, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$7:Lkotlin/jvm/functions/Function1;

    iget-object v10, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$8:Lkotlin/jvm/functions/Function1;

    iget-object v11, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$9:Lkotlin/jvm/functions/Function1;

    iget v12, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$10:I

    iget v13, v0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda41;->f$11:I

    move-object/from16 v14, p1

    check-cast v14, Landroidx/compose/runtime/Composer;

    move-object/from16 v15, p2

    check-cast v15, Ljava/lang/Integer;

    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    move-result v15

    invoke-static/range {v1 .. v15}, Lcom/example/ui/screens/MainPandalScreenKt;->KalyaniSpecialCard$lambda$403(Lcom/example/data/ZoneSection;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object v1

    return-object v1
.end method
