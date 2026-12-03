.class final Lcom/example/update/UpdateGate$Release;
.super Ljava/lang/Object;
.source "UpdateGate.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/example/update/UpdateGate;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Release"
.end annotation


# instance fields
.field final apkUrl:Ljava/lang/String;

.field final versionCode:J

.field final versionName:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;JLjava/lang/String;)V
    .registers 5

    .line 660
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 661
    iput-object p1, p0, Lcom/example/update/UpdateGate$Release;->versionName:Ljava/lang/String;

    .line 662
    iput-wide p2, p0, Lcom/example/update/UpdateGate$Release;->versionCode:J

    .line 663
    iput-object p4, p0, Lcom/example/update/UpdateGate$Release;->apkUrl:Ljava/lang/String;

    .line 664
    return-void
.end method
