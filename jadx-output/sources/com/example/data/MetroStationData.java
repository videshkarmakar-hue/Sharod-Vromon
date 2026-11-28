package com.example.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PandalData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/example/data/MetroStationData;", "", "stationName", "", "code", "pandals", "", "travelTips", "mapQuery", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getStationName", "()Ljava/lang/String;", "getCode", "getPandals", "()Ljava/util/List;", "getTravelTips", "getMapQuery", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MetroStationData {
    public static final int $stable = 8;
    private final String code;
    private final String mapQuery;
    private final List<String> pandals;
    private final String stationName;
    private final String travelTips;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MetroStationData copy$default(MetroStationData metroStationData, String str, String str2, List list, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = metroStationData.stationName;
        }
        if ((i & 2) != 0) {
            str2 = metroStationData.code;
        }
        if ((i & 4) != 0) {
            list = metroStationData.pandals;
        }
        if ((i & 8) != 0) {
            str3 = metroStationData.travelTips;
        }
        if ((i & 16) != 0) {
            str4 = metroStationData.mapQuery;
        }
        String str5 = str4;
        List list2 = list;
        return metroStationData.copy(str, str2, list2, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStationName() {
        return this.stationName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final List<String> component3() {
        return this.pandals;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTravelTips() {
        return this.travelTips;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMapQuery() {
        return this.mapQuery;
    }

    public final MetroStationData copy(String stationName, String code, List<String> pandals, String travelTips, String mapQuery) {
        Intrinsics.checkNotNullParameter(stationName, "stationName");
        Intrinsics.checkNotNullParameter(pandals, "pandals");
        Intrinsics.checkNotNullParameter(mapQuery, "mapQuery");
        return new MetroStationData(stationName, code, pandals, travelTips, mapQuery);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetroStationData)) {
            return false;
        }
        MetroStationData metroStationData = (MetroStationData) other;
        return Intrinsics.areEqual(this.stationName, metroStationData.stationName) && Intrinsics.areEqual(this.code, metroStationData.code) && Intrinsics.areEqual(this.pandals, metroStationData.pandals) && Intrinsics.areEqual(this.travelTips, metroStationData.travelTips) && Intrinsics.areEqual(this.mapQuery, metroStationData.mapQuery);
    }

    public int hashCode() {
        return (((((((this.stationName.hashCode() * 31) + (this.code == null ? 0 : this.code.hashCode())) * 31) + this.pandals.hashCode()) * 31) + (this.travelTips != null ? this.travelTips.hashCode() : 0)) * 31) + this.mapQuery.hashCode();
    }

    public String toString() {
        return "MetroStationData(stationName=" + this.stationName + ", code=" + this.code + ", pandals=" + this.pandals + ", travelTips=" + this.travelTips + ", mapQuery=" + this.mapQuery + ")";
    }

    public MetroStationData(String stationName, String code, List<String> pandals, String travelTips, String mapQuery) {
        Intrinsics.checkNotNullParameter(stationName, "stationName");
        Intrinsics.checkNotNullParameter(pandals, "pandals");
        Intrinsics.checkNotNullParameter(mapQuery, "mapQuery");
        this.stationName = stationName;
        this.code = code;
        this.pandals = pandals;
        this.travelTips = travelTips;
        this.mapQuery = mapQuery;
    }

    public /* synthetic */ MetroStationData(String str, String str2, List list, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, list, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? str + " Metro Station, Kolkata" : str4);
    }

    public final String getStationName() {
        return this.stationName;
    }

    public final String getCode() {
        return this.code;
    }

    public final List<String> getPandals() {
        return this.pandals;
    }

    public final String getTravelTips() {
        return this.travelTips;
    }

    public final String getMapQuery() {
        return this.mapQuery;
    }
}
