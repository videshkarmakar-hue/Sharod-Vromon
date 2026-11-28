.class public final synthetic Lcom/example/ui/components/CollapsibleZoneSectionKt$$ExternalSyntheticLambda6;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Z

.field public final synthetic f$1:Z

.field public final synthetic f$2:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$3:Landroidx/compose/runtime/MutableState;

.field public final synthetic f$4:Landroidx/compose/runtime/MutableState;


# direct methods
.method public synthetic constructor <init>(ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$$ExternalSyntheticLambda6;->f$0:Z

    iput-boolean p2, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$$ExternalSyntheticLambda6;->f$1:Z

    iput-object p3, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$$ExternalSyntheticLambda6;->f$2:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$$ExternalSyntheticLambda6;->f$3:Landroidx/compose/runtime/MutableState;

    iput-object p5, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$$ExternalSyntheticLambda6;->f$4:Landroidx/compose/runtime/MutableState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 0
    iget-boolean v0, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$$ExternalSyntheticLambda6;->f$0:Z

    iget-boolean v1, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$$ExternalSyntheticLambda6;->f$1:Z

    iget-object v2, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$$ExternalSyntheticLambda6;->f$2:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$$ExternalSyntheticLambda6;->f$3:Landroidx/compose/runtime/MutableState;

    iget-object v4, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$$ExternalSyntheticLambda6;->f$4:Landroidx/compose/runtime/MutableState;

    move-object v5, p1

    check-cast v5, Landroidx/compose/ui/layout/LayoutCoordinates;

    invoke-static/range {v0 .. v5}, Lcom/example/ui/components/CollapsibleZoneSectionKt;->CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55(ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/layout/LayoutCoordinates;)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
