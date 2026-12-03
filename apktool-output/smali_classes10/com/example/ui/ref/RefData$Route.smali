.class public final Lcom/example/ui/ref/RefData$Route;
.super Ljava/lang/Object;
.source "RefData.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/example/ui/ref/RefData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Route"
.end annotation


# instance fields
.field public final count:Ljava/lang/String;

.field public final subtitle:Ljava/lang/String;

.field public final title:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 4

    .line 54
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 55
    iput-object p1, p0, Lcom/example/ui/ref/RefData$Route;->title:Ljava/lang/String;

    .line 56
    iput-object p2, p0, Lcom/example/ui/ref/RefData$Route;->subtitle:Ljava/lang/String;

    .line 57
    iput-object p3, p0, Lcom/example/ui/ref/RefData$Route;->count:Ljava/lang/String;

    .line 58
    return-void
.end method
