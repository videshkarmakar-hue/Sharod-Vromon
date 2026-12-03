.class public final Lcom/example/ui/ref/RefData$Pandal;
.super Ljava/lang/Object;
.source "RefData.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/example/ui/ref/RefData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Pandal"
.end annotation


# instance fields
.field public final food:Ljava/lang/String;

.field public final highlight:Ljava/lang/String;

.field public final id:Ljava/lang/String;

.field public final mapQuery:Ljava/lang/String;

.field public final metro:Ljava/lang/String;

.field public final mustVisit:Z

.field public final name:Ljava/lang/String;

.field public final toilet:Ljava/lang/String;

.field public final trail:Ljava/lang/String;

.field public final zone:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .registers 12

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    const-string v0, ""

    if-nez p1, :cond_8

    move-object p1, v0

    :cond_8
    iput-object p1, p0, Lcom/example/ui/ref/RefData$Pandal;->id:Ljava/lang/String;

    .line 31
    if-nez p2, :cond_e

    const-string p2, "Pandal"

    :cond_e
    iput-object p2, p0, Lcom/example/ui/ref/RefData$Pandal;->name:Ljava/lang/String;

    .line 32
    if-nez p3, :cond_13

    move-object p3, v0

    :cond_13
    iput-object p3, p0, Lcom/example/ui/ref/RefData$Pandal;->zone:Ljava/lang/String;

    .line 33
    if-nez p4, :cond_18

    move-object p4, v0

    :cond_18
    iput-object p4, p0, Lcom/example/ui/ref/RefData$Pandal;->trail:Ljava/lang/String;

    .line 34
    if-nez p5, :cond_1d

    move-object p5, v0

    :cond_1d
    iput-object p5, p0, Lcom/example/ui/ref/RefData$Pandal;->highlight:Ljava/lang/String;

    .line 35
    if-nez p6, :cond_22

    move-object p6, v0

    :cond_22
    iput-object p6, p0, Lcom/example/ui/ref/RefData$Pandal;->metro:Ljava/lang/String;

    .line 36
    if-nez p7, :cond_27

    move-object p7, v0

    :cond_27
    iput-object p7, p0, Lcom/example/ui/ref/RefData$Pandal;->toilet:Ljava/lang/String;

    .line 37
    if-nez p8, :cond_2c

    move-object p8, v0

    :cond_2c
    iput-object p8, p0, Lcom/example/ui/ref/RefData$Pandal;->food:Ljava/lang/String;

    .line 38
    if-eqz p9, :cond_38

    invoke-virtual {p9}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_37

    goto :goto_38

    .line 39
    :cond_37
    goto :goto_4d

    :cond_38
    :goto_38
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p2, p0, Lcom/example/ui/ref/RefData$Pandal;->name:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string p2, ", Kolkata"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p9

    :goto_4d
    iput-object p9, p0, Lcom/example/ui/ref/RefData$Pandal;->mapQuery:Ljava/lang/String;

    .line 40
    iput-boolean p10, p0, Lcom/example/ui/ref/RefData$Pandal;->mustVisit:Z

    .line 41
    return-void
.end method


# virtual methods
.method public meta()Ljava/lang/String;
    .registers 2

    .line 44
    iget-object v0, p0, Lcom/example/ui/ref/RefData$Pandal;->zone:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_b

    const-string v0, "Kolkata"

    return-object v0

    .line 45
    :cond_b
    iget-object v0, p0, Lcom/example/ui/ref/RefData$Pandal;->zone:Ljava/lang/String;

    return-object v0
.end method
