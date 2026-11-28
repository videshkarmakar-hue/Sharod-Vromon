.class final Lcom/google/android/gms/internal/maps/zzbv;
.super Lcom/google/android/gms/internal/maps/zzbn;
.source "com.google.android.gms:play-services-maps@@19.1.0"


# static fields
.field static final zza:Lcom/google/android/gms/internal/maps/zzbn;


# instance fields
.field final transient zzb:[Ljava/lang/Object;

.field private final transient zzc:Ljava/lang/Object;

.field private final transient zzd:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/google/android/gms/internal/maps/zzbv;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    const/4 v3, 0x0

    invoke-direct {v0, v3, v2, v1}, Lcom/google/android/gms/internal/maps/zzbv;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    sput-object v0, Lcom/google/android/gms/internal/maps/zzbv;->zza:Lcom/google/android/gms/internal/maps/zzbn;

    return-void
.end method

.method private constructor <init>(Ljava/lang/Object;[Ljava/lang/Object;I)V
    .locals 0

    invoke-direct {p0}, Lcom/google/android/gms/internal/maps/zzbn;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzc:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzb:[Ljava/lang/Object;

    iput p3, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzd:I

    return-void
.end method

.method static zzg(I[Ljava/lang/Object;Lcom/google/android/gms/internal/maps/zzbm;)Lcom/google/android/gms/internal/maps/zzbv;
    .locals 19

    .line 1
    move/from16 v0, p0

    move-object/from16 v1, p1

    if-nez v0, :cond_0

    sget-object v0, Lcom/google/android/gms/internal/maps/zzbv;->zza:Lcom/google/android/gms/internal/maps/zzbn;

    check-cast v0, Lcom/google/android/gms/internal/maps/zzbv;

    return-object v0

    :cond_0
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne v0, v4, :cond_1

    .line 2
    aget-object v0, v1, v3

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    aget-object v3, v1, v4

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 2
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/maps/zzbf;->zza(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lcom/google/android/gms/internal/maps/zzbv;

    invoke-direct {v0, v2, v1, v4}, Lcom/google/android/gms/internal/maps/zzbv;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    return-object v0

    .line 4
    :cond_1
    array-length v5, v1

    shr-int/2addr v5, v4

    .line 5
    const-string v6, "index"

    invoke-static {v0, v5, v6}, Lcom/google/android/gms/internal/maps/zzbc;->zzb(IILjava/lang/String;)I

    .line 6
    invoke-static {v0}, Lcom/google/android/gms/internal/maps/zzbo;->zzf(I)I

    move-result v5

    const/4 v6, 0x2

    if-ne v0, v4, :cond_2

    .line 7
    aget-object v0, v1, v3

    .line 8
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    aget-object v5, v1, v4

    .line 9
    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 7
    invoke-static {v0, v5}, Lcom/google/android/gms/internal/maps/zzbf;->zza(Ljava/lang/Object;Ljava/lang/Object;)V

    move/from16 v16, v3

    move v0, v4

    move/from16 v17, v0

    goto/16 :goto_9

    .line 58
    :cond_2
    add-int/lit8 v7, v5, -0x1

    const/16 v8, 0x80

    const/4 v9, 0x3

    const/4 v10, -0x1

    if-gt v5, v8, :cond_8

    .line 10
    new-array v5, v5, [B

    .line 11
    invoke-static {v5, v10}, Ljava/util/Arrays;->fill([BB)V

    move v8, v3

    move v10, v8

    :goto_0
    if-ge v8, v0, :cond_6

    add-int v11, v10, v10

    add-int v12, v8, v8

    .line 12
    aget-object v13, v1, v12

    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    xor-int/2addr v12, v4

    .line 13
    aget-object v12, v1, v12

    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    .line 14
    invoke-static {v13, v12}, Lcom/google/android/gms/internal/maps/zzbf;->zza(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v13}, Ljava/lang/Object;->hashCode()I

    move-result v14

    invoke-static {v14}, Lcom/google/android/gms/internal/maps/zzbg;->zza(I)I

    move-result v14

    :goto_1
    and-int/2addr v14, v7

    .line 16
    aget-byte v15, v5, v14

    move/from16 v16, v3

    const/16 v3, 0xff

    and-int/2addr v15, v3

    if-ne v15, v3, :cond_4

    int-to-byte v3, v11

    .line 18
    aput-byte v3, v5, v14

    if-ge v10, v8, :cond_3

    .line 19
    aput-object v13, v1, v11

    xor-int/lit8 v3, v11, 0x1

    .line 20
    aput-object v12, v1, v3

    :cond_3
    add-int/lit8 v10, v10, 0x1

    goto :goto_2

    .line 17
    :cond_4
    aget-object v3, v1, v15

    invoke-virtual {v13, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    xor-int/lit8 v2, v15, 0x1

    new-instance v3, Lcom/google/android/gms/internal/maps/zzbl;

    .line 21
    aget-object v11, v1, v2

    .line 22
    invoke-static {v11}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-direct {v3, v13, v12, v11}, Lcom/google/android/gms/internal/maps/zzbl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    aput-object v12, v1, v2

    move-object v2, v3

    .line 20
    :goto_2
    add-int/lit8 v8, v8, 0x1

    move/from16 v3, v16

    goto :goto_0

    .line 23
    :cond_5
    add-int/lit8 v14, v14, 0x1

    move/from16 v3, v16

    goto :goto_1

    :cond_6
    move/from16 v16, v3

    if-ne v10, v0, :cond_7

    move/from16 v17, v4

    move-object v2, v5

    goto/16 :goto_9

    :cond_7
    new-array v3, v9, [Ljava/lang/Object;

    aput-object v5, v3, v16

    .line 24
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    aput-object v5, v3, v4

    aput-object v2, v3, v6

    move-object v2, v3

    move/from16 v17, v4

    goto/16 :goto_9

    :cond_8
    move/from16 v16, v3

    const v3, 0x8000

    if-gt v5, v3, :cond_e

    new-array v3, v5, [S

    .line 25
    invoke-static {v3, v10}, Ljava/util/Arrays;->fill([SS)V

    move/from16 v5, v16

    move v8, v5

    :goto_3
    if-ge v5, v0, :cond_c

    add-int v10, v8, v8

    add-int v11, v5, v5

    .line 26
    aget-object v12, v1, v11

    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    xor-int/2addr v11, v4

    .line 27
    aget-object v11, v1, v11

    invoke-static {v11}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    .line 28
    invoke-static {v12, v11}, Lcom/google/android/gms/internal/maps/zzbf;->zza(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    invoke-virtual {v12}, Ljava/lang/Object;->hashCode()I

    move-result v13

    invoke-static {v13}, Lcom/google/android/gms/internal/maps/zzbg;->zza(I)I

    move-result v13

    :goto_4
    and-int/2addr v13, v7

    .line 30
    aget-short v14, v3, v13

    int-to-char v14, v14

    const v15, 0xffff

    if-ne v14, v15, :cond_a

    int-to-short v14, v10

    .line 32
    aput-short v14, v3, v13

    if-ge v8, v5, :cond_9

    .line 33
    aput-object v12, v1, v10

    xor-int/lit8 v10, v10, 0x1

    .line 34
    aput-object v11, v1, v10

    :cond_9
    add-int/lit8 v8, v8, 0x1

    goto :goto_5

    .line 31
    :cond_a
    aget-object v15, v1, v14

    invoke-virtual {v12, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_b

    xor-int/lit8 v2, v14, 0x1

    new-instance v10, Lcom/google/android/gms/internal/maps/zzbl;

    .line 35
    aget-object v13, v1, v2

    .line 36
    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    invoke-direct {v10, v12, v11, v13}, Lcom/google/android/gms/internal/maps/zzbl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    aput-object v11, v1, v2

    move-object v2, v10

    .line 34
    :goto_5
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    .line 37
    :cond_b
    add-int/lit8 v13, v13, 0x1

    goto :goto_4

    :cond_c
    if-ne v8, v0, :cond_d

    move-object v2, v3

    move/from16 v17, v4

    goto/16 :goto_9

    :cond_d
    new-array v5, v9, [Ljava/lang/Object;

    aput-object v3, v5, v16

    .line 38
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v5, v4

    aput-object v2, v5, v6

    move/from16 v17, v4

    move-object v2, v5

    goto/16 :goto_9

    :cond_e
    new-array v3, v5, [I

    .line 39
    invoke-static {v3, v10}, Ljava/util/Arrays;->fill([II)V

    move/from16 v5, v16

    move v8, v5

    :goto_6
    if-ge v5, v0, :cond_12

    add-int v11, v8, v8

    add-int v12, v5, v5

    .line 40
    aget-object v13, v1, v12

    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    xor-int/2addr v12, v4

    .line 41
    aget-object v12, v1, v12

    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    .line 42
    invoke-static {v13, v12}, Lcom/google/android/gms/internal/maps/zzbf;->zza(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    invoke-virtual {v13}, Ljava/lang/Object;->hashCode()I

    move-result v14

    invoke-static {v14}, Lcom/google/android/gms/internal/maps/zzbg;->zza(I)I

    move-result v14

    :goto_7
    and-int/2addr v14, v7

    .line 44
    aget v15, v3, v14

    if-ne v15, v10, :cond_10

    .line 46
    aput v11, v3, v14

    if-ge v8, v5, :cond_f

    .line 47
    aput-object v13, v1, v11

    xor-int/lit8 v11, v11, 0x1

    .line 48
    aput-object v12, v1, v11

    :cond_f
    add-int/lit8 v8, v8, 0x1

    move/from16 v17, v4

    goto :goto_8

    .line 45
    :cond_10
    move/from16 v17, v4

    aget-object v4, v1, v15

    invoke-virtual {v13, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_11

    xor-int/lit8 v2, v15, 0x1

    new-instance v4, Lcom/google/android/gms/internal/maps/zzbl;

    .line 49
    aget-object v11, v1, v2

    .line 50
    invoke-static {v11}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-direct {v4, v13, v12, v11}, Lcom/google/android/gms/internal/maps/zzbl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    aput-object v12, v1, v2

    move-object v2, v4

    .line 48
    :goto_8
    add-int/lit8 v5, v5, 0x1

    move/from16 v4, v17

    goto :goto_6

    .line 51
    :cond_11
    add-int/lit8 v14, v14, 0x1

    move/from16 v4, v17

    goto :goto_7

    :cond_12
    move/from16 v17, v4

    if-ne v8, v0, :cond_13

    move-object v2, v3

    goto :goto_9

    :cond_13
    new-array v4, v9, [Ljava/lang/Object;

    aput-object v3, v4, v16

    .line 52
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v4, v17

    aput-object v2, v4, v6

    move-object v2, v4

    .line 53
    :goto_9
    instance-of v3, v2, [Ljava/lang/Object;

    if-eqz v3, :cond_14

    .line 54
    check-cast v2, [Ljava/lang/Object;

    .line 55
    aget-object v0, v2, v6

    check-cast v0, Lcom/google/android/gms/internal/maps/zzbl;

    move-object/from16 v3, p2

    iput-object v0, v3, Lcom/google/android/gms/internal/maps/zzbm;->zzc:Lcom/google/android/gms/internal/maps/zzbl;

    .line 56
    aget-object v0, v2, v16

    .line 57
    aget-object v2, v2, v17

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    add-int v3, v2, v2

    .line 58
    invoke-static {v1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    move/from16 v18, v2

    move-object v2, v0

    move/from16 v0, v18

    :cond_14
    new-instance v3, Lcom/google/android/gms/internal/maps/zzbv;

    invoke-direct {v3, v2, v1, v0}, Lcom/google/android/gms/internal/maps/zzbv;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    return-object v3
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object p1, v0

    goto/16 :goto_3

    :cond_0
    iget v1, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzd:I

    iget-object v2, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzb:[Ljava/lang/Object;

    const/4 v3, 0x1

    if-ne v1, v3, :cond_1

    const/4 v1, 0x0

    aget-object v1, v2, v1

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 2
    aget-object p1, v2, v3

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    goto/16 :goto_3

    :cond_1
    iget-object v1, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzc:Ljava/lang/Object;

    if-nez v1, :cond_3

    :cond_2
    move-object p1, v0

    goto/16 :goto_3

    .line 3
    :cond_3
    instance-of v4, v1, [B

    const/4 v5, -0x1

    if-eqz v4, :cond_6

    .line 4
    move-object v4, v1

    check-cast v4, [B

    array-length v1, v4

    add-int/lit8 v6, v1, -0x1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-static {v1}, Lcom/google/android/gms/internal/maps/zzbg;->zza(I)I

    move-result v1

    :goto_0
    and-int/2addr v1, v6

    .line 6
    aget-byte v5, v4, v1

    const/16 v7, 0xff

    and-int/2addr v5, v7

    if-ne v5, v7, :cond_4

    move-object p1, v0

    goto :goto_3

    .line 7
    :cond_4
    aget-object v7, v2, v5

    invoke-virtual {p1, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    xor-int/lit8 p1, v5, 0x1

    .line 8
    aget-object p1, v2, p1

    goto :goto_3

    :cond_5
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 9
    :cond_6
    instance-of v4, v1, [S

    if-eqz v4, :cond_9

    .line 10
    move-object v4, v1

    check-cast v4, [S

    array-length v1, v4

    add-int/lit8 v6, v1, -0x1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-static {v1}, Lcom/google/android/gms/internal/maps/zzbg;->zza(I)I

    move-result v1

    :goto_1
    and-int/2addr v1, v6

    .line 12
    aget-short v5, v4, v1

    int-to-char v5, v5

    const v7, 0xffff

    if-ne v5, v7, :cond_7

    move-object p1, v0

    goto :goto_3

    .line 13
    :cond_7
    aget-object v7, v2, v5

    invoke-virtual {p1, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    xor-int/lit8 p1, v5, 0x1

    .line 14
    aget-object p1, v2, p1

    goto :goto_3

    :cond_8
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    .line 15
    :cond_9
    check-cast v1, [I

    array-length v4, v1

    add-int/2addr v4, v5

    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v6

    invoke-static {v6}, Lcom/google/android/gms/internal/maps/zzbg;->zza(I)I

    move-result v6

    :goto_2
    and-int/2addr v6, v4

    .line 17
    aget v7, v1, v6

    if-ne v7, v5, :cond_a

    move-object p1, v0

    goto :goto_3

    .line 18
    :cond_a
    aget-object v8, v2, v7

    invoke-virtual {p1, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_c

    xor-int/lit8 p1, v7, 0x1

    .line 19
    aget-object p1, v2, p1

    .line 1
    :goto_3
    if-nez p1, :cond_b

    return-object v0

    :cond_b
    return-object p1

    .line 19
    :cond_c
    add-int/lit8 v6, v6, 0x1

    goto :goto_2
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzd:I

    return v0
.end method

.method final zza()Lcom/google/android/gms/internal/maps/zzbh;
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzd:I

    new-instance v1, Lcom/google/android/gms/internal/maps/zzbu;

    iget-object v2, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzb:[Ljava/lang/Object;

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v0}, Lcom/google/android/gms/internal/maps/zzbu;-><init>([Ljava/lang/Object;II)V

    return-object v1
.end method

.method final zzd()Lcom/google/android/gms/internal/maps/zzbo;
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzd:I

    iget-object v1, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzb:[Ljava/lang/Object;

    new-instance v2, Lcom/google/android/gms/internal/maps/zzbs;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v1, v3, v0}, Lcom/google/android/gms/internal/maps/zzbs;-><init>(Lcom/google/android/gms/internal/maps/zzbn;[Ljava/lang/Object;II)V

    return-object v2
.end method

.method final zze()Lcom/google/android/gms/internal/maps/zzbo;
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzd:I

    new-instance v1, Lcom/google/android/gms/internal/maps/zzbu;

    iget-object v2, p0, Lcom/google/android/gms/internal/maps/zzbv;->zzb:[Ljava/lang/Object;

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3, v0}, Lcom/google/android/gms/internal/maps/zzbu;-><init>([Ljava/lang/Object;II)V

    new-instance v0, Lcom/google/android/gms/internal/maps/zzbt;

    .line 2
    invoke-direct {v0, p0, v1}, Lcom/google/android/gms/internal/maps/zzbt;-><init>(Lcom/google/android/gms/internal/maps/zzbn;Lcom/google/android/gms/internal/maps/zzbk;)V

    return-object v0
.end method
