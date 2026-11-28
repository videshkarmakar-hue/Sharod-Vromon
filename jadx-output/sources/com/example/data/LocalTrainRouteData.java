package com.example.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PandalData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\tHÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, d2 = {"Lcom/example/data/LocalTrainRouteData;", "", "routeNumber", "", "routeName", "", "bengaliRouteName", "routeSubtitle", "stations", "", "Lcom/example/data/TrainStationData;", "routeTips", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getRouteNumber", "()I", "getRouteName", "()Ljava/lang/String;", "getBengaliRouteName", "getRouteSubtitle", "getStations", "()Ljava/util/List;", "getRouteTips", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocalTrainRouteData {
    public static final int $stable = 8;
    private final String bengaliRouteName;
    private final String routeName;
    private final int routeNumber;
    private final String routeSubtitle;
    private final List<String> routeTips;
    private final List<TrainStationData> stations;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocalTrainRouteData copy$default(LocalTrainRouteData localTrainRouteData, int i, String str, String str2, String str3, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = localTrainRouteData.routeNumber;
        }
        if ((i2 & 2) != 0) {
            str = localTrainRouteData.routeName;
        }
        if ((i2 & 4) != 0) {
            str2 = localTrainRouteData.bengaliRouteName;
        }
        if ((i2 & 8) != 0) {
            str3 = localTrainRouteData.routeSubtitle;
        }
        if ((i2 & 16) != 0) {
            list = localTrainRouteData.stations;
        }
        if ((i2 & 32) != 0) {
            list2 = localTrainRouteData.routeTips;
        }
        List list3 = list;
        List list4 = list2;
        return localTrainRouteData.copy(i, str, str2, str3, list3, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRouteNumber() {
        return this.routeNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRouteName() {
        return this.routeName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBengaliRouteName() {
        return this.bengaliRouteName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRouteSubtitle() {
        return this.routeSubtitle;
    }

    public final List<TrainStationData> component5() {
        return this.stations;
    }

    public final List<String> component6() {
        return this.routeTips;
    }

    public final LocalTrainRouteData copy(int routeNumber, String routeName, String bengaliRouteName, String routeSubtitle, List<TrainStationData> stations, List<String> routeTips) {
        Intrinsics.checkNotNullParameter(routeName, "routeName");
        Intrinsics.checkNotNullParameter(bengaliRouteName, "bengaliRouteName");
        Intrinsics.checkNotNullParameter(routeSubtitle, "routeSubtitle");
        Intrinsics.checkNotNullParameter(stations, "stations");
        Intrinsics.checkNotNullParameter(routeTips, "routeTips");
        return new LocalTrainRouteData(routeNumber, routeName, bengaliRouteName, routeSubtitle, stations, routeTips);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalTrainRouteData)) {
            return false;
        }
        LocalTrainRouteData localTrainRouteData = (LocalTrainRouteData) other;
        return this.routeNumber == localTrainRouteData.routeNumber && Intrinsics.areEqual(this.routeName, localTrainRouteData.routeName) && Intrinsics.areEqual(this.bengaliRouteName, localTrainRouteData.bengaliRouteName) && Intrinsics.areEqual(this.routeSubtitle, localTrainRouteData.routeSubtitle) && Intrinsics.areEqual(this.stations, localTrainRouteData.stations) && Intrinsics.areEqual(this.routeTips, localTrainRouteData.routeTips);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.routeNumber) * 31) + this.routeName.hashCode()) * 31) + this.bengaliRouteName.hashCode()) * 31) + this.routeSubtitle.hashCode()) * 31) + this.stations.hashCode()) * 31) + this.routeTips.hashCode();
    }

    public String toString() {
        return "LocalTrainRouteData(routeNumber=" + this.routeNumber + ", routeName=" + this.routeName + ", bengaliRouteName=" + this.bengaliRouteName + ", routeSubtitle=" + this.routeSubtitle + ", stations=" + this.stations + ", routeTips=" + this.routeTips + ")";
    }

    public LocalTrainRouteData(int routeNumber, String routeName, String bengaliRouteName, String routeSubtitle, List<TrainStationData> stations, List<String> routeTips) {
        Intrinsics.checkNotNullParameter(routeName, "routeName");
        Intrinsics.checkNotNullParameter(bengaliRouteName, "bengaliRouteName");
        Intrinsics.checkNotNullParameter(routeSubtitle, "routeSubtitle");
        Intrinsics.checkNotNullParameter(stations, "stations");
        Intrinsics.checkNotNullParameter(routeTips, "routeTips");
        this.routeNumber = routeNumber;
        this.routeName = routeName;
        this.bengaliRouteName = bengaliRouteName;
        this.routeSubtitle = routeSubtitle;
        this.stations = stations;
        this.routeTips = routeTips;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LocalTrainRouteData(int i, String str, String str2, String str3, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        if ((i2 & 32) == 0) {
            listEmptyList = list2;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        this(i, str, str2, str3, list, listEmptyList);
    }

    public final int getRouteNumber() {
        return this.routeNumber;
    }

    public final String getRouteName() {
        return this.routeName;
    }

    public final String getBengaliRouteName() {
        return this.bengaliRouteName;
    }

    public final String getRouteSubtitle() {
        return this.routeSubtitle;
    }

    public final List<TrainStationData> getStations() {
        return this.stations;
    }

    public final List<String> getRouteTips() {
        return this.routeTips;
    }
}
