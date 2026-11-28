.class public final synthetic Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$1:Lcom/example/data/PandalItem;

.field public final synthetic f$2:Landroid/location/Location;

.field public final synthetic f$3:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$4:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Lcom/example/data/PandalItem;Landroid/location/Location;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24;->f$0:Lkotlin/jvm/functions/Function0;

    iput-object p2, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24;->f$1:Lcom/example/data/PandalItem;

    iput-object p3, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24;->f$2:Landroid/location/Location;

    iput-object p4, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24;->f$3:Lkotlin/jvm/functions/Function0;

    iput-object p5, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24;->f$4:Lkotlin/jvm/functions/Function0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24;->f$0:Lkotlin/jvm/functions/Function0;

    iget-object v1, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24;->f$1:Lcom/example/data/PandalItem;

    iget-object v2, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24;->f$2:Landroid/location/Location;

    iget-object v3, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24;->f$3:Lkotlin/jvm/functions/Function0;

    iget-object v4, p0, Lcom/example/ui/components/InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24;->f$4:Lkotlin/jvm/functions/Function0;

    move-object v5, p1

    check-cast v5, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static/range {v0 .. v6}, Lcom/example/ui/components/InteractiveGoogleMapDialogKt;->SelectedPandalMapCard$lambda$109(Lkotlin/jvm/functions/Function0;Lcom/example/data/PandalItem;Landroid/location/Location;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
