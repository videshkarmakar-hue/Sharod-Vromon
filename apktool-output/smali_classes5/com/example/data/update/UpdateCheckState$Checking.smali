.class public final Lcom/example/data/update/UpdateCheckState$Checking;
.super Ljava/lang/Object;
.source "UpdateState.kt"

# interfaces
.implements Lcom/example/data/update/UpdateCheckState;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/example/data/update/UpdateCheckState;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Checking"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/example/data/update/UpdateCheckState$Checking;",
        "Lcom/example/data/update/UpdateCheckState;",
        "<init>",
        "()V",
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

.field public static final INSTANCE:Lcom/example/data/update/UpdateCheckState$Checking;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/example/data/update/UpdateCheckState$Checking;

    invoke-direct {v0}, Lcom/example/data/update/UpdateCheckState$Checking;-><init>()V

    sput-object v0, Lcom/example/data/update/UpdateCheckState$Checking;->INSTANCE:Lcom/example/data/update/UpdateCheckState$Checking;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
