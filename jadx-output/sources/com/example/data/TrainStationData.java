package com.example.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PandalData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JI\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/example/data/TrainStationData;", "", "stationName", "", "exitGroups", "", "Lcom/example/data/TrainPlatformExitGroup;", "directPandals", "stationTips", "mapQuery", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getStationName", "()Ljava/lang/String;", "getExitGroups", "()Ljava/util/List;", "getDirectPandals", "getStationTips", "getMapQuery", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TrainStationData {
    public static final int $stable = 8;
    private final List<String> directPandals;
    private final List<TrainPlatformExitGroup> exitGroups;
    private final String mapQuery;
    private final String stationName;
    private final String stationTips;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrainStationData copy$default(TrainStationData trainStationData, String str, List list, List list2, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = trainStationData.stationName;
        }
        if ((i & 2) != 0) {
            list = trainStationData.exitGroups;
        }
        if ((i & 4) != 0) {
            list2 = trainStationData.directPandals;
        }
        if ((i & 8) != 0) {
            str2 = trainStationData.stationTips;
        }
        if ((i & 16) != 0) {
            str3 = trainStationData.mapQuery;
        }
        String str4 = str3;
        List list3 = list2;
        return trainStationData.copy(str, list, list3, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStationName() {
        return this.stationName;
    }

    public final List<TrainPlatformExitGroup> component2() {
        return this.exitGroups;
    }

    public final List<String> component3() {
        return this.directPandals;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStationTips() {
        return this.stationTips;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMapQuery() {
        return this.mapQuery;
    }

    public final TrainStationData copy(String stationName, List<TrainPlatformExitGroup> exitGroups, List<String> directPandals, String stationTips, String mapQuery) {
        Intrinsics.checkNotNullParameter(stationName, "stationName");
        Intrinsics.checkNotNullParameter(exitGroups, "exitGroups");
        Intrinsics.checkNotNullParameter(directPandals, "directPandals");
        Intrinsics.checkNotNullParameter(mapQuery, "mapQuery");
        return new TrainStationData(stationName, exitGroups, directPandals, stationTips, mapQuery);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrainStationData)) {
            return false;
        }
        TrainStationData trainStationData = (TrainStationData) other;
        return Intrinsics.areEqual(this.stationName, trainStationData.stationName) && Intrinsics.areEqual(this.exitGroups, trainStationData.exitGroups) && Intrinsics.areEqual(this.directPandals, trainStationData.directPandals) && Intrinsics.areEqual(this.stationTips, trainStationData.stationTips) && Intrinsics.areEqual(this.mapQuery, trainStationData.mapQuery);
    }

    public int hashCode() {
        return (((((((this.stationName.hashCode() * 31) + this.exitGroups.hashCode()) * 31) + this.directPandals.hashCode()) * 31) + (this.stationTips == null ? 0 : this.stationTips.hashCode())) * 31) + this.mapQuery.hashCode();
    }

    public String toString() {
        return "TrainStationData(stationName=" + this.stationName + ", exitGroups=" + this.exitGroups + ", directPandals=" + this.directPandals + ", stationTips=" + this.stationTips + ", mapQuery=" + this.mapQuery + ")";
    }

    public TrainStationData(String stationName, List<TrainPlatformExitGroup> exitGroups, List<String> directPandals, String stationTips, String mapQuery) {
        Intrinsics.checkNotNullParameter(stationName, "stationName");
        Intrinsics.checkNotNullParameter(exitGroups, "exitGroups");
        Intrinsics.checkNotNullParameter(directPandals, "directPandals");
        Intrinsics.checkNotNullParameter(mapQuery, "mapQuery");
        this.stationName = stationName;
        this.exitGroups = exitGroups;
        this.directPandals = directPandals;
        this.stationTips = stationTips;
        this.mapQuery = mapQuery;
    }

    public /* synthetic */ TrainStationData(String str, List list, List list2, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? str + " Railway Station, West Bengal" : str3);
    }

    public final String getStationName() {
        return this.stationName;
    }

    public final List<TrainPlatformExitGroup> getExitGroups() {
        return this.exitGroups;
    }

    public final List<String> getDirectPandals() {
        return this.directPandals;
    }

    public final String getStationTips() {
        return this.stationTips;
    }

    public final String getMapQuery() {
        return this.mapQuery;
    }
}
