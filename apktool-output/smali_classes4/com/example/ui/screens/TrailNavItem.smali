.class public final Lcom/example/ui/screens/TrailNavItem;
.super Ljava/lang/Object;
.source "MainPandalScreen.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0008H\u00c6\u0003J1\u0010\u0016\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0008H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0008\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/example/ui/screens/TrailNavItem;",
        "",
        "trailType",
        "Lcom/example/data/TrailType;",
        "title",
        "",
        "bengaliTitle",
        "icon",
        "Landroidx/compose/ui/graphics/vector/ImageVector;",
        "<init>",
        "(Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;)V",
        "getTrailType",
        "()Lcom/example/data/TrailType;",
        "getTitle",
        "()Ljava/lang/String;",
        "getBengaliTitle",
        "getIcon",
        "()Landroidx/compose/ui/graphics/vector/ImageVector;",
        "component1",
        "component2",
        "component3",
        "component4",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "app"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final bengaliTitle:Ljava/lang/String;

.field private final icon:Landroidx/compose/ui/graphics/vector/ImageVector;

.field private final title:Ljava/lang/String;

.field private final trailType:Lcom/example/data/TrailType;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;)V
    .locals 1
    .param p1, "trailType"    # Lcom/example/data/TrailType;
    .param p2, "title"    # Ljava/lang/String;
    .param p3, "bengaliTitle"    # Ljava/lang/String;
    .param p4, "icon"    # Landroidx/compose/ui/graphics/vector/ImageVector;

    const-string v0, "trailType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "title"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bengaliTitle"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "icon"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1646
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1647
    iput-object p1, p0, Lcom/example/ui/screens/TrailNavItem;->trailType:Lcom/example/data/TrailType;

    .line 1648
    iput-object p2, p0, Lcom/example/ui/screens/TrailNavItem;->title:Ljava/lang/String;

    .line 1649
    iput-object p3, p0, Lcom/example/ui/screens/TrailNavItem;->bengaliTitle:Ljava/lang/String;

    .line 1650
    iput-object p4, p0, Lcom/example/ui/screens/TrailNavItem;->icon:Landroidx/compose/ui/graphics/vector/ImageVector;

    .line 1646
    return-void
.end method

.method public static synthetic copy$default(Lcom/example/ui/screens/TrailNavItem;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ILjava/lang/Object;)Lcom/example/ui/screens/TrailNavItem;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    iget-object p1, p0, Lcom/example/ui/screens/TrailNavItem;->trailType:Lcom/example/data/TrailType;

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    iget-object p2, p0, Lcom/example/ui/screens/TrailNavItem;->title:Ljava/lang/String;

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    iget-object p3, p0, Lcom/example/ui/screens/TrailNavItem;->bengaliTitle:Ljava/lang/String;

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    iget-object p4, p0, Lcom/example/ui/screens/TrailNavItem;->icon:Landroidx/compose/ui/graphics/vector/ImageVector;

    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/example/ui/screens/TrailNavItem;->copy(Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;)Lcom/example/ui/screens/TrailNavItem;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/example/data/TrailType;
    .locals 1

    iget-object v0, p0, Lcom/example/ui/screens/TrailNavItem;->trailType:Lcom/example/data/TrailType;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/example/ui/screens/TrailNavItem;->title:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/example/ui/screens/TrailNavItem;->bengaliTitle:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Landroidx/compose/ui/graphics/vector/ImageVector;
    .locals 1

    iget-object v0, p0, Lcom/example/ui/screens/TrailNavItem;->icon:Landroidx/compose/ui/graphics/vector/ImageVector;

    return-object v0
.end method

.method public final copy(Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;)Lcom/example/ui/screens/TrailNavItem;
    .locals 1

    const-string v0, "trailType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "title"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bengaliTitle"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "icon"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/example/ui/screens/TrailNavItem;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/example/ui/screens/TrailNavItem;-><init>(Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/example/ui/screens/TrailNavItem;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    move-object v1, p1

    check-cast v1, Lcom/example/ui/screens/TrailNavItem;

    iget-object v3, p0, Lcom/example/ui/screens/TrailNavItem;->trailType:Lcom/example/data/TrailType;

    iget-object v4, v1, Lcom/example/ui/screens/TrailNavItem;->trailType:Lcom/example/data/TrailType;

    if-eq v3, v4, :cond_2

    return v2

    :cond_2
    iget-object v3, p0, Lcom/example/ui/screens/TrailNavItem;->title:Ljava/lang/String;

    iget-object v4, v1, Lcom/example/ui/screens/TrailNavItem;->title:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    return v2

    :cond_3
    iget-object v3, p0, Lcom/example/ui/screens/TrailNavItem;->bengaliTitle:Ljava/lang/String;

    iget-object v4, v1, Lcom/example/ui/screens/TrailNavItem;->bengaliTitle:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    return v2

    :cond_4
    iget-object v3, p0, Lcom/example/ui/screens/TrailNavItem;->icon:Landroidx/compose/ui/graphics/vector/ImageVector;

    iget-object v1, v1, Lcom/example/ui/screens/TrailNavItem;->icon:Landroidx/compose/ui/graphics/vector/ImageVector;

    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getBengaliTitle()Ljava/lang/String;
    .locals 1

    .line 1649
    iget-object v0, p0, Lcom/example/ui/screens/TrailNavItem;->bengaliTitle:Ljava/lang/String;

    return-object v0
.end method

.method public final getIcon()Landroidx/compose/ui/graphics/vector/ImageVector;
    .locals 1

    .line 1650
    iget-object v0, p0, Lcom/example/ui/screens/TrailNavItem;->icon:Landroidx/compose/ui/graphics/vector/ImageVector;

    return-object v0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 1

    .line 1648
    iget-object v0, p0, Lcom/example/ui/screens/TrailNavItem;->title:Ljava/lang/String;

    return-object v0
.end method

.method public final getTrailType()Lcom/example/data/TrailType;
    .locals 1

    .line 1647
    iget-object v0, p0, Lcom/example/ui/screens/TrailNavItem;->trailType:Lcom/example/data/TrailType;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/example/ui/screens/TrailNavItem;->trailType:Lcom/example/data/TrailType;

    invoke-virtual {v0}, Lcom/example/data/TrailType;->hashCode()I

    move-result v0

    mul-int/lit8 v1, v0, 0x1f

    iget-object v2, p0, Lcom/example/ui/screens/TrailNavItem;->title:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    add-int/2addr v1, v2

    mul-int/lit8 v0, v1, 0x1f

    iget-object v2, p0, Lcom/example/ui/screens/TrailNavItem;->bengaliTitle:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    add-int/2addr v0, v2

    mul-int/lit8 v1, v0, 0x1f

    iget-object v2, p0, Lcom/example/ui/screens/TrailNavItem;->icon:Landroidx/compose/ui/graphics/vector/ImageVector;

    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/ImageVector;->hashCode()I

    move-result v2

    add-int/2addr v1, v2

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lcom/example/ui/screens/TrailNavItem;->trailType:Lcom/example/data/TrailType;

    iget-object v1, p0, Lcom/example/ui/screens/TrailNavItem;->title:Ljava/lang/String;

    iget-object v2, p0, Lcom/example/ui/screens/TrailNavItem;->bengaliTitle:Ljava/lang/String;

    iget-object v3, p0, Lcom/example/ui/screens/TrailNavItem;->icon:Landroidx/compose/ui/graphics/vector/ImageVector;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "TrailNavItem(trailType="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, ", title="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", bengaliTitle="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", icon="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
