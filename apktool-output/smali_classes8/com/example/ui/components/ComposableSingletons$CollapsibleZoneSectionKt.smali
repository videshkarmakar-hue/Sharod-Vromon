.class public final Lcom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt;
.super Ljava/lang/Object;
.source "CollapsibleZoneSection.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCollapsibleZoneSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollapsibleZoneSection.kt\ncom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,457:1\n148#2:458\n*S KotlinDebug\n*F\n+ 1 CollapsibleZoneSection.kt\ncom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt\n*L\n220#1:458\n*E\n"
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


# static fields
.field public static final INSTANCE:Lcom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt;

.field private static lambda$1980880561:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/Composer;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt;

    invoke-direct {v0}, Lcom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt;-><init>()V

    sput-object v0, Lcom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt;->INSTANCE:Lcom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt;

    .line 215
    new-instance v0, Lcom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt$$ExternalSyntheticLambda0;

    invoke-direct {v0}, Lcom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt$$ExternalSyntheticLambda0;-><init>()V

    const v1, 0x7611d6b1

    const/4 v2, 0x0

    invoke-static {v1, v2, v0}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->composableLambdaInstance(IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function2;

    sput-object v0, Lcom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt;->lambda$1980880561:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static final lambda_1980880561$lambda$0(Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;
    .locals 9
    .param p0, "$composer"    # Landroidx/compose/runtime/Composer;
    .param p1, "$changed"    # I

    const-string v0, "C215@9039L265:CollapsibleZoneSection.kt#qonjpd"

    invoke-static {p0, v0}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    and-int/lit8 v0, p1, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 215
    :cond_0
    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    move-object v6, p0

    goto :goto_1

    .line 0
    :cond_1
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, -0x1

    const-string v1, "com.example.ui.components.ComposableSingletons$CollapsibleZoneSectionKt.lambda$1980880561.<anonymous> (CollapsibleZoneSection.kt:215)"

    const v2, 0x7611d6b1

    invoke-static {v2, p1, v0, v1}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 217
    :cond_2
    sget-object v0, Landroidx/compose/material/icons/Icons$Filled;->INSTANCE:Landroidx/compose/material/icons/Icons$Filled;

    invoke-static {v0}, Landroidx/compose/material/icons/filled/LocationOnKt;->getLocationOn(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;

    move-result-object v1

    .line 219
    invoke-static {}, Lcom/example/ui/theme/ColorKt;->getEmberOrangePrimary()J

    move-result-wide v4

    .line 220
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v0, Landroidx/compose/ui/Modifier;

    const/16 v2, 0x10

    .local v2, "$this$dp\\1":I
    const/4 v3, 0x0

    .line 458
    .local v3, "$i$f$getDp\\1\\220":I
    int-to-float v6, v2

    invoke-static {v6}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v2

    .line 220
    .end local v2    # "$this$dp\\1":I
    .end local v3    # "$i$f$getDp\\1\\220":I
    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/SizeKt;->size-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    move-result-object v3

    .line 217
    nop

    .line 218
    nop

    .line 220
    nop

    .line 219
    nop

    .line 216
    const-string v2, "Explore zone on map"

    const/16 v7, 0xdb0

    const/4 v8, 0x0

    move-object v6, p0

    .end local p0    # "$composer":Landroidx/compose/runtime/Composer;
    .local v6, "$composer":Landroidx/compose/runtime/Composer;
    invoke-static/range {v1 .. v8}, Landroidx/compose/material3/IconKt;->Icon-ww6aTOc(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result p0

    if-eqz p0, :cond_3

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 222
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method


# virtual methods
.method public final getLambda$1980880561$app()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/Composer;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/example/ui/components/ComposableSingletons$CollapsibleZoneSectionKt;->lambda$1980880561:Lkotlin/jvm/functions/Function2;

    return-object v0
.end method
