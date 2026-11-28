package com.example.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PandalData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jq\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012R\u0011\u0010\u001f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b \u0010\u0012¨\u00061"}, d2 = {"Lcom/example/data/ZoneSection;", "", "id", "", "zoneName", "code", "trailType", "Lcom/example/data/TrailType;", "pandals", "", "Lcom/example/data/PandalItem;", "transitTips", "areaMapQuery", "nearbyToiletInfo", "nearbyFoodInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getZoneName", "getCode", "getTrailType", "()Lcom/example/data/TrailType;", "getPandals", "()Ljava/util/List;", "getTransitTips", "getAreaMapQuery", "getNearbyToiletInfo", "getNearbyFoodInfo", "zoneToiletMapQuery", "getZoneToiletMapQuery", "zoneFoodMapQuery", "getZoneFoodMapQuery", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ZoneSection {
    public static final int $stable = 8;
    private final String areaMapQuery;
    private final String code;
    private final String id;
    private final String nearbyFoodInfo;
    private final String nearbyToiletInfo;
    private final List<PandalItem> pandals;
    private final TrailType trailType;
    private final String transitTips;
    private final String zoneName;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZoneSection copy$default(ZoneSection zoneSection, String str, String str2, String str3, TrailType trailType, List list, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zoneSection.id;
        }
        if ((i & 2) != 0) {
            str2 = zoneSection.zoneName;
        }
        if ((i & 4) != 0) {
            str3 = zoneSection.code;
        }
        if ((i & 8) != 0) {
            trailType = zoneSection.trailType;
        }
        if ((i & 16) != 0) {
            list = zoneSection.pandals;
        }
        if ((i & 32) != 0) {
            str4 = zoneSection.transitTips;
        }
        if ((i & 64) != 0) {
            str5 = zoneSection.areaMapQuery;
        }
        if ((i & 128) != 0) {
            str6 = zoneSection.nearbyToiletInfo;
        }
        if ((i & 256) != 0) {
            str7 = zoneSection.nearbyFoodInfo;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        List list2 = list;
        String str12 = str3;
        return zoneSection.copy(str, str2, str12, trailType, list2, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getZoneName() {
        return this.zoneName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TrailType getTrailType() {
        return this.trailType;
    }

    public final List<PandalItem> component5() {
        return this.pandals;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTransitTips() {
        return this.transitTips;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAreaMapQuery() {
        return this.areaMapQuery;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNearbyToiletInfo() {
        return this.nearbyToiletInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNearbyFoodInfo() {
        return this.nearbyFoodInfo;
    }

    public final ZoneSection copy(String id, String zoneName, String code, TrailType trailType, List<PandalItem> pandals, String transitTips, String areaMapQuery, String nearbyToiletInfo, String nearbyFoodInfo) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(zoneName, "zoneName");
        Intrinsics.checkNotNullParameter(trailType, "trailType");
        Intrinsics.checkNotNullParameter(pandals, "pandals");
        Intrinsics.checkNotNullParameter(areaMapQuery, "areaMapQuery");
        return new ZoneSection(id, zoneName, code, trailType, pandals, transitTips, areaMapQuery, nearbyToiletInfo, nearbyFoodInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZoneSection)) {
            return false;
        }
        ZoneSection zoneSection = (ZoneSection) other;
        return Intrinsics.areEqual(this.id, zoneSection.id) && Intrinsics.areEqual(this.zoneName, zoneSection.zoneName) && Intrinsics.areEqual(this.code, zoneSection.code) && this.trailType == zoneSection.trailType && Intrinsics.areEqual(this.pandals, zoneSection.pandals) && Intrinsics.areEqual(this.transitTips, zoneSection.transitTips) && Intrinsics.areEqual(this.areaMapQuery, zoneSection.areaMapQuery) && Intrinsics.areEqual(this.nearbyToiletInfo, zoneSection.nearbyToiletInfo) && Intrinsics.areEqual(this.nearbyFoodInfo, zoneSection.nearbyFoodInfo);
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.zoneName.hashCode()) * 31) + (this.code == null ? 0 : this.code.hashCode())) * 31) + this.trailType.hashCode()) * 31) + this.pandals.hashCode()) * 31) + (this.transitTips == null ? 0 : this.transitTips.hashCode())) * 31) + this.areaMapQuery.hashCode()) * 31) + (this.nearbyToiletInfo == null ? 0 : this.nearbyToiletInfo.hashCode())) * 31) + (this.nearbyFoodInfo != null ? this.nearbyFoodInfo.hashCode() : 0);
    }

    public String toString() {
        return "ZoneSection(id=" + this.id + ", zoneName=" + this.zoneName + ", code=" + this.code + ", trailType=" + this.trailType + ", pandals=" + this.pandals + ", transitTips=" + this.transitTips + ", areaMapQuery=" + this.areaMapQuery + ", nearbyToiletInfo=" + this.nearbyToiletInfo + ", nearbyFoodInfo=" + this.nearbyFoodInfo + ")";
    }

    public ZoneSection(String id, String zoneName, String code, TrailType trailType, List<PandalItem> pandals, String transitTips, String areaMapQuery, String nearbyToiletInfo, String nearbyFoodInfo) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(zoneName, "zoneName");
        Intrinsics.checkNotNullParameter(trailType, "trailType");
        Intrinsics.checkNotNullParameter(pandals, "pandals");
        Intrinsics.checkNotNullParameter(areaMapQuery, "areaMapQuery");
        this.id = id;
        this.zoneName = zoneName;
        this.code = code;
        this.trailType = trailType;
        this.pandals = pandals;
        this.transitTips = transitTips;
        this.areaMapQuery = areaMapQuery;
        this.nearbyToiletInfo = nearbyToiletInfo;
        this.nearbyFoodInfo = nearbyFoodInfo;
    }

    public /* synthetic */ ZoneSection(String str, String str2, String str3, TrailType trailType, List list, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, trailType, list, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? str2 + " Kolkata Durga Puja" : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7);
    }

    public final String getId() {
        return this.id;
    }

    public final String getZoneName() {
        return this.zoneName;
    }

    public final String getCode() {
        return this.code;
    }

    public final TrailType getTrailType() {
        return this.trailType;
    }

    public final List<PandalItem> getPandals() {
        return this.pandals;
    }

    public final String getTransitTips() {
        return this.transitTips;
    }

    public final String getAreaMapQuery() {
        return this.areaMapQuery;
    }

    public final String getNearbyToiletInfo() {
        return this.nearbyToiletInfo;
    }

    public final String getNearbyFoodInfo() {
        return this.nearbyFoodInfo;
    }

    public final String getZoneToiletMapQuery() {
        return "public toilet near " + this.zoneName + ", Kolkata";
    }

    public final String getZoneFoodMapQuery() {
        return "restaurants and food near " + this.zoneName + ", Kolkata";
    }
}
