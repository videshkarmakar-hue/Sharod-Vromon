.class public final Lcom/example/ui/ref/RefData;
.super Ljava/lang/Object;
.source "RefData.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/example/ui/ref/RefData$Pandal;,
        Lcom/example/ui/ref/RefData$Route;
    }
.end annotation


# static fields
.field private static all:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Pandal;",
            ">;"
        }
    .end annotation
.end field

.field private static failed:Z

.field private static metro:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Route;",
            ">;"
        }
    .end annotation
.end field

.field private static mustVisitCount:I

.field private static theme:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Pandal;",
            ">;"
        }
    .end annotation
.end field

.field private static trains:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Route;",
            ">;"
        }
    .end annotation
.end field

.field private static zoneCount:I


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 69
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static all()Ljava/util/List;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Pandal;",
            ">;"
        }
    .end annotation

    .line 216
    invoke-static {}, Lcom/example/ui/ref/RefData;->ensure()V

    .line 217
    sget-object v0, Lcom/example/ui/ref/RefData;->all:Ljava/util/List;

    return-object v0
.end method

.method private static convert(Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)Lcom/example/ui/ref/RefData$Pandal;
    .registers 21

    .line 187
    const/4 v0, 0x0

    :try_start_1
    new-array v1, v0, [Ljava/lang/Object;

    invoke-virtual {p4, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 188
    if-nez v1, :cond_c

    const-string v1, ""

    goto :goto_22

    .line 189
    :cond_c
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "name"

    new-array v4, v0, [Ljava/lang/Class;

    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    new-array v3, v0, [Ljava/lang/Object;

    invoke-virtual {v2, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 188
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 190
    :goto_22
    new-instance v2, Lcom/example/ui/ref/RefData$Pandal;

    new-array v3, v0, [Ljava/lang/Object;

    .line 191
    invoke-virtual {p1, p0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    new-array v3, v0, [Ljava/lang/Object;

    .line 192
    invoke-virtual {p2, p0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    new-array v3, v0, [Ljava/lang/Object;

    .line 193
    invoke-virtual {p3, p0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    new-array v4, v0, [Ljava/lang/Object;

    .line 195
    invoke-virtual {p5, p0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    new-array v5, v0, [Ljava/lang/Object;

    .line 196
    move-object/from16 v6, p6

    invoke-virtual {v6, p0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    new-array v6, v0, [Ljava/lang/Object;

    .line 197
    move-object/from16 v7, p7

    invoke-virtual {v7, p0, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    new-array v7, v0, [Ljava/lang/Object;

    .line 198
    move-object/from16 v8, p8

    invoke-virtual {v8, p0, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    new-array v8, v0, [Ljava/lang/Object;

    .line 199
    move-object/from16 v9, p9

    invoke-virtual {v9, p0, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    new-array v0, v0, [Ljava/lang/Object;

    .line 200
    move-object/from16 v9, p10

    invoke-virtual {v9, p0, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    move/from16 p10, p0

    move-object p4, v1

    move-object p0, v2

    move-object p3, v3

    move-object p5, v4

    move-object/from16 p6, v5

    move-object/from16 p7, v6

    move-object/from16 p8, v7

    move-object/from16 p9, v8

    invoke-direct/range {p0 .. p10}, Lcom/example/ui/ref/RefData$Pandal;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    :try_end_8b
    .catchall {:try_start_1 .. :try_end_8b} :catchall_8c

    .line 190
    return-object p0

    .line 201
    :catchall_8c
    move-exception v0

    .line 202
    const/4 p0, 0x0

    return-object p0
.end method

.method public static count()I
    .registers 1

    .line 236
    invoke-static {}, Lcom/example/ui/ref/RefData;->all()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public static declared-synchronized ensure()V
    .registers 2

    const-class v0, Lcom/example/ui/ref/RefData;

    monitor-enter v0

    .line 72
    :try_start_3
    sget-object v1, Lcom/example/ui/ref/RefData;->all:Ljava/util/List;

    if-nez v1, :cond_32

    sget-boolean v1, Lcom/example/ui/ref/RefData;->failed:Z
    :try_end_9
    .catchall {:try_start_3 .. :try_end_9} :catchall_34

    if-eqz v1, :cond_c

    goto :goto_32

    .line 74
    :cond_c
    :try_start_c
    invoke-static {}, Lcom/example/ui/ref/RefData;->load()V
    :try_end_f
    .catchall {:try_start_c .. :try_end_f} :catchall_10

    .line 81
    goto :goto_30

    .line 75
    :catchall_10
    move-exception v1

    .line 76
    const/4 v1, 0x1

    :try_start_12
    sput-boolean v1, Lcom/example/ui/ref/RefData;->failed:Z

    .line 77
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    sput-object v1, Lcom/example/ui/ref/RefData;->all:Ljava/util/List;

    .line 78
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    sput-object v1, Lcom/example/ui/ref/RefData;->theme:Ljava/util/List;

    .line 79
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    sput-object v1, Lcom/example/ui/ref/RefData;->metro:Ljava/util/List;

    .line 80
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    sput-object v1, Lcom/example/ui/ref/RefData;->trains:Ljava/util/List;
    :try_end_30
    .catchall {:try_start_12 .. :try_end_30} :catchall_34

    .line 82
    :goto_30
    monitor-exit v0

    return-void

    .line 72
    :cond_32
    :goto_32
    monitor-exit v0

    return-void

    .line 71
    :catchall_34
    move-exception v1

    :try_start_35
    monitor-exit v0
    :try_end_36
    .catchall {:try_start_35 .. :try_end_36} :catchall_34

    throw v1
.end method

.method public static featured()Lcom/example/ui/ref/RefData$Pandal;
    .registers 3

    .line 271
    invoke-static {}, Lcom/example/ui/ref/RefData;->all()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/example/ui/ref/RefData$Pandal;

    .line 272
    iget-boolean v2, v1, Lcom/example/ui/ref/RefData$Pandal;->mustVisit:Z

    if-eqz v2, :cond_19

    return-object v1

    .line 273
    :cond_19
    goto :goto_8

    .line 274
    :cond_1a
    invoke-static {}, Lcom/example/ui/ref/RefData;->all()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_26

    const/4 v0, 0x0

    goto :goto_31

    :cond_26
    invoke-static {}, Lcom/example/ui/ref/RefData;->all()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/example/ui/ref/RefData$Pandal;

    :goto_31
    return-object v0
.end method

.method public static forTrail(Ljava/lang/String;)Ljava/util/List;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Pandal;",
            ">;"
        }
    .end annotation

    .line 240
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 241
    if-nez p0, :cond_8

    return-object v0

    .line 242
    :cond_8
    const-string v1, "KOLKATA_THEME_2026"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_18

    .line 243
    invoke-static {}, Lcom/example/ui/ref/RefData;->theme()Ljava/util/List;

    move-result-object p0

    invoke-interface {v0, p0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 244
    return-object v0

    .line 246
    :cond_18
    invoke-static {}, Lcom/example/ui/ref/RefData;->all()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_20
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_38

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/ref/RefData$Pandal;

    .line 247
    iget-object v3, v2, Lcom/example/ui/ref/RefData$Pandal;->trail:Ljava/lang/String;

    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_37

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 248
    :cond_37
    goto :goto_20

    .line 249
    :cond_38
    return-object v0
.end method

.method private static load()V
    .registers 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 85
    const-string v1, "getStations"

    const-string v2, ""

    const-string v0, "com.example.data.PandalRepository"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 86
    const-string v0, "INSTANCE"

    invoke-virtual {v3, v0}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    .line 88
    const-string v6, "com.example.data.PandalItem"

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 89
    const/4 v7, 0x0

    new-array v8, v7, [Ljava/lang/Class;

    const-string v9, "getId"

    invoke-virtual {v6, v9, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v11

    .line 90
    const-string v8, "getName"

    new-array v9, v7, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    .line 91
    const-string v8, "getZone"

    new-array v9, v7, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v13

    .line 92
    const-string v8, "getTrailType"

    new-array v9, v7, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v14

    .line 93
    const-string v8, "getHighlight"

    new-array v9, v7, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v15

    .line 94
    const-string v8, "getMetroNear"

    new-array v9, v7, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v16

    .line 95
    const-string v8, "getNearbyToilet"

    new-array v9, v7, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v17

    .line 96
    const-string v8, "getNearbyRestaurants"

    new-array v9, v7, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v18

    .line 97
    const-string v8, "getMapQuery"

    new-array v9, v7, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v19

    .line 98
    const-string v8, "isMustVisit"

    new-array v9, v7, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v20

    .line 100
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 101
    new-instance v8, Ljava/util/LinkedHashMap;

    invoke-direct {v8}, Ljava/util/LinkedHashMap;-><init>()V

    .line 102
    const-string v9, "getAllPandals"

    new-array v10, v7, [Ljava/lang/Class;

    invoke-virtual {v3, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    new-array v10, v7, [Ljava/lang/Object;

    invoke-virtual {v9, v4, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    .line 103
    instance-of v10, v9, Ljava/util/List;

    if-eqz v10, :cond_b3

    .line 104
    check-cast v9, Ljava/util/List;

    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_8e
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_b3

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .line 105
    invoke-static/range {v10 .. v20}, Lcom/example/ui/ref/RefData;->convert(Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)Lcom/example/ui/ref/RefData$Pandal;

    move-result-object v10

    .line 107
    if-eqz v10, :cond_b0

    iget-object v7, v10, Lcom/example/ui/ref/RefData$Pandal;->id:Ljava/lang/String;

    invoke-interface {v8, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_b0

    .line 108
    iget-object v7, v10, Lcom/example/ui/ref/RefData$Pandal;->id:Ljava/lang/String;

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v8, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    invoke-interface {v6, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 111
    :cond_b0
    const/4 v5, 0x0

    const/4 v7, 0x0

    goto :goto_8e

    .line 113
    :cond_b3
    sput-object v6, Lcom/example/ui/ref/RefData;->all:Ljava/util/List;

    .line 115
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 117
    :try_start_ba
    const-string v6, "com.example.data.ThemePandalRepository"

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 118
    invoke-virtual {v6, v0}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    const/4 v7, 0x0

    invoke-virtual {v0, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 119
    const-string v7, "getAsPandalItems"

    const/4 v9, 0x0

    new-array v10, v9, [Ljava/lang/Class;

    invoke-virtual {v6, v7, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    new-array v7, v9, [Ljava/lang/Object;

    invoke-virtual {v6, v0, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 120
    instance-of v6, v0, Ljava/util/List;

    if-eqz v6, :cond_105

    .line 121
    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_e2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_105

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .line 122
    invoke-static/range {v10 .. v20}, Lcom/example/ui/ref/RefData;->convert(Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)Lcom/example/ui/ref/RefData$Pandal;

    move-result-object v6

    .line 124
    if-eqz v6, :cond_104

    iget-object v7, v6, Lcom/example/ui/ref/RefData$Pandal;->id:Ljava/lang/String;

    invoke-interface {v8, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_104

    .line 125
    iget-object v7, v6, Lcom/example/ui/ref/RefData$Pandal;->id:Ljava/lang/String;

    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v8, v7, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_104
    .catchall {:try_start_ba .. :try_end_104} :catchall_106

    .line 128
    :cond_104
    goto :goto_e2

    .line 132
    :cond_105
    goto :goto_107

    .line 130
    :catchall_106
    move-exception v0

    .line 133
    :goto_107
    sput-object v5, Lcom/example/ui/ref/RefData;->theme:Ljava/util/List;

    .line 135
    nop

    .line 137
    :try_start_10a
    const-string v0, "getAllZones"

    const/4 v9, 0x0

    new-array v5, v9, [Ljava/lang/Class;

    invoke-virtual {v3, v0, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v5, v9, [Ljava/lang/Object;

    invoke-virtual {v0, v4, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 138
    instance-of v5, v0, Ljava/util/List;

    if-eqz v5, :cond_124

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0
    :try_end_123
    .catchall {:try_start_10a .. :try_end_123} :catchall_126

    goto :goto_125

    :cond_124
    const/4 v0, 0x0

    .line 139
    :goto_125
    goto :goto_128

    :catchall_126
    move-exception v0

    const/4 v0, 0x0

    .line 140
    :goto_128
    sput v0, Lcom/example/ui/ref/RefData;->zoneCount:I

    .line 142
    nop

    .line 143
    sget-object v0, Lcom/example/ui/ref/RefData;->all:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v5, 0x0

    :cond_132
    :goto_132
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_145

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/example/ui/ref/RefData$Pandal;

    iget-boolean v6, v6, Lcom/example/ui/ref/RefData$Pandal;->mustVisit:Z

    if-eqz v6, :cond_132

    add-int/lit8 v5, v5, 0x1

    goto :goto_132

    .line 144
    :cond_145
    sget-object v0, Lcom/example/ui/ref/RefData;->theme:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_14b
    :goto_14b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_15e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/example/ui/ref/RefData$Pandal;

    iget-boolean v6, v6, Lcom/example/ui/ref/RefData$Pandal;->mustVisit:Z

    if-eqz v6, :cond_14b

    add-int/lit8 v5, v5, 0x1

    goto :goto_14b

    .line 145
    :cond_15e
    sput v5, Lcom/example/ui/ref/RefData;->mustVisitCount:I

    .line 147
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lcom/example/ui/ref/RefData;->metro:Ljava/util/List;

    .line 149
    :try_start_167
    const-string v0, "getMetroParts"

    const/4 v9, 0x0

    new-array v5, v9, [Ljava/lang/Class;

    invoke-virtual {v3, v0, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v5, v9, [Ljava/lang/Object;

    invoke-virtual {v0, v4, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 150
    instance-of v5, v0, Ljava/util/List;

    if-eqz v5, :cond_1d6

    .line 151
    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_180
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1d6

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 152
    const-string v6, "getTitle"

    invoke-static {v0, v6}, Lcom/example/ui/ref/RefData;->string(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 153
    const-string v7, "getSubtitle"

    invoke-static {v0, v7}, Lcom/example/ui/ref/RefData;->string(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7
    :try_end_196
    .catchall {:try_start_167 .. :try_end_196} :catchall_1d5

    .line 154
    nop

    .line 156
    :try_start_197
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    const/4 v9, 0x0

    new-array v10, v9, [Ljava/lang/Class;

    invoke-virtual {v8, v1, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    new-array v10, v9, [Ljava/lang/Object;

    invoke-virtual {v8, v0, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 157
    instance-of v8, v0, Ljava/util/List;

    if-eqz v8, :cond_1c6

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v8, " stations"

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_1c5
    .catchall {:try_start_197 .. :try_end_1c5} :catchall_1c8

    goto :goto_1c7

    :cond_1c6
    move-object v0, v2

    .line 158
    :goto_1c7
    goto :goto_1ca

    :catchall_1c8
    move-exception v0

    move-object v0, v2

    .line 159
    :goto_1ca
    :try_start_1ca
    sget-object v8, Lcom/example/ui/ref/RefData;->metro:Ljava/util/List;

    new-instance v9, Lcom/example/ui/ref/RefData$Route;

    invoke-direct {v9, v6, v7, v0}, Lcom/example/ui/ref/RefData$Route;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v8, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1d4
    .catchall {:try_start_1ca .. :try_end_1d4} :catchall_1d5

    .line 160
    goto :goto_180

    .line 162
    :catchall_1d5
    move-exception v0

    :cond_1d6
    nop

    .line 164
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lcom/example/ui/ref/RefData;->trains:Ljava/util/List;

    .line 166
    :try_start_1de
    const-string v0, "getLocalTrainRoutes"

    const/4 v9, 0x0

    new-array v5, v9, [Ljava/lang/Class;

    invoke-virtual {v3, v0, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v3, v9, [Ljava/lang/Object;

    invoke-virtual {v0, v4, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 167
    instance-of v3, v0, Ljava/util/List;

    if-eqz v3, :cond_250

    .line 168
    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1f7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_250

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 169
    const-string v4, "getRouteName"

    invoke-static {v0, v4}, Lcom/example/ui/ref/RefData;->string(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 170
    const-string v5, "getRouteSubtitle"

    invoke-static {v0, v5}, Lcom/example/ui/ref/RefData;->string(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5
    :try_end_20d
    .catchall {:try_start_1de .. :try_end_20d} :catchall_24f

    .line 171
    nop

    .line 173
    :try_start_20e
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6
    :try_end_212
    .catchall {:try_start_20e .. :try_end_212} :catchall_241

    const/4 v9, 0x0

    :try_start_213
    new-array v7, v9, [Ljava/lang/Class;

    invoke-virtual {v6, v1, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    new-array v7, v9, [Ljava/lang/Object;

    invoke-virtual {v6, v0, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 174
    instance-of v6, v0, Ljava/util/List;

    if-eqz v6, :cond_23d

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v6, " halts"

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_23c
    .catchall {:try_start_213 .. :try_end_23c} :catchall_23f

    goto :goto_23e

    :cond_23d
    move-object v0, v2

    .line 175
    :goto_23e
    goto :goto_244

    :catchall_23f
    move-exception v0

    goto :goto_243

    :catchall_241
    move-exception v0

    const/4 v9, 0x0

    :goto_243
    move-object v0, v2

    .line 176
    :goto_244
    :try_start_244
    sget-object v6, Lcom/example/ui/ref/RefData;->trains:Ljava/util/List;

    new-instance v7, Lcom/example/ui/ref/RefData$Route;

    invoke-direct {v7, v4, v5, v0}, Lcom/example/ui/ref/RefData$Route;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_24e
    .catchall {:try_start_244 .. :try_end_24e} :catchall_24f

    .line 177
    goto :goto_1f7

    .line 179
    :catchall_24f
    move-exception v0

    :cond_250
    nop

    .line 180
    return-void
.end method

.method public static metro()Ljava/util/List;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Route;",
            ">;"
        }
    .end annotation

    .line 278
    invoke-static {}, Lcom/example/ui/ref/RefData;->ensure()V

    .line 279
    sget-object v0, Lcom/example/ui/ref/RefData;->metro:Ljava/util/List;

    return-object v0
.end method

.method public static mustVisit()I
    .registers 1

    .line 231
    invoke-static {}, Lcom/example/ui/ref/RefData;->ensure()V

    .line 232
    sget v0, Lcom/example/ui/ref/RefData;->mustVisitCount:I

    return v0
.end method

.method public static search(Ljava/lang/String;)Ljava/util/List;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Pandal;",
            ">;"
        }
    .end annotation

    .line 253
    if-nez p0, :cond_5

    const-string p0, ""

    goto :goto_d

    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object p0

    .line 254
    :goto_d
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_18

    invoke-static {}, Lcom/example/ui/ref/RefData;->all()Ljava/util/List;

    move-result-object p0

    return-object p0

    .line 255
    :cond_18
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 256
    invoke-static {}, Lcom/example/ui/ref/RefData;->all()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_25
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/ref/RefData$Pandal;

    .line 257
    iget-object v3, v2, Lcom/example/ui/ref/RefData$Pandal;->name:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_49

    iget-object v3, v2, Lcom/example/ui/ref/RefData$Pandal;->zone:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_4c

    .line 258
    :cond_49
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 260
    :cond_4c
    goto :goto_25

    .line 261
    :cond_4d
    invoke-static {}, Lcom/example/ui/ref/RefData;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_55
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_89

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/ref/RefData$Pandal;

    .line 262
    iget-object v3, v2, Lcom/example/ui/ref/RefData$Pandal;->name:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_85

    iget-object v3, v2, Lcom/example/ui/ref/RefData$Pandal;->zone:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_85

    iget-object v3, v2, Lcom/example/ui/ref/RefData$Pandal;->highlight:Ljava/lang/String;

    .line 263
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_88

    .line 264
    :cond_85
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 266
    :cond_88
    goto :goto_55

    .line 267
    :cond_89
    return-object v0
.end method

.method private static string(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;
    .registers 6

    .line 208
    const-string v0, ""

    :try_start_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Class;

    invoke-virtual {v1, p1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    new-array v1, v2, [Ljava/lang/Object;

    invoke-virtual {p1, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 209
    if-nez p0, :cond_16

    goto :goto_1a

    :cond_16
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0
    :try_end_1a
    .catchall {:try_start_2 .. :try_end_1a} :catchall_1b

    :goto_1a
    return-object v0

    .line 210
    :catchall_1b
    move-exception p0

    .line 211
    return-object v0
.end method

.method public static theme()Ljava/util/List;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Pandal;",
            ">;"
        }
    .end annotation

    .line 221
    invoke-static {}, Lcom/example/ui/ref/RefData;->ensure()V

    .line 222
    sget-object v0, Lcom/example/ui/ref/RefData;->theme:Ljava/util/List;

    return-object v0
.end method

.method public static trains()Ljava/util/List;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Route;",
            ">;"
        }
    .end annotation

    .line 283
    invoke-static {}, Lcom/example/ui/ref/RefData;->ensure()V

    .line 284
    sget-object v0, Lcom/example/ui/ref/RefData;->trains:Ljava/util/List;

    return-object v0
.end method

.method public static zones()I
    .registers 1

    .line 226
    invoke-static {}, Lcom/example/ui/ref/RefData;->ensure()V

    .line 227
    sget v0, Lcom/example/ui/ref/RefData;->zoneCount:I

    return v0
.end method
