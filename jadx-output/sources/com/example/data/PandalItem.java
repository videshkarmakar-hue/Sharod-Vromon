package com.example.data;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PandalData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\"\u001a\u00020\u0003J\u0006\u0010#\u001a\u00020\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003Ju\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010/\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012R\u0011\u0010 \u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b!\u0010\u0012¨\u00064"}, d2 = {"Lcom/example/data/PandalItem;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "zone", "trailType", "Lcom/example/data/TrailType;", "metroNear", "mapQuery", "highlight", "nearbyToilet", "nearbyRestaurants", "isMustVisit", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getName", "getZone", "getTrailType", "()Lcom/example/data/TrailType;", "getMetroNear", "getMapQuery", "getHighlight", "getNearbyToilet", "getNearbyRestaurants", "()Z", "isHighlyRated", "toiletMapQuery", "getToiletMapQuery", "restaurantMapQuery", "getRestaurantMapQuery", "getEffectiveToiletInfo", "getEffectiveRestaurantInfo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PandalItem {
    public static final int $stable = 0;
    private final String highlight;
    private final String id;
    private final boolean isMustVisit;
    private final String mapQuery;
    private final String metroNear;
    private final String name;
    private final String nearbyRestaurants;
    private final String nearbyToilet;
    private final TrailType trailType;
    private final String zone;

    public static /* synthetic */ PandalItem copy$default(PandalItem pandalItem, String str, String str2, String str3, TrailType trailType, String str4, String str5, String str6, String str7, String str8, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pandalItem.id;
        }
        if ((i & 2) != 0) {
            str2 = pandalItem.name;
        }
        if ((i & 4) != 0) {
            str3 = pandalItem.zone;
        }
        if ((i & 8) != 0) {
            trailType = pandalItem.trailType;
        }
        if ((i & 16) != 0) {
            str4 = pandalItem.metroNear;
        }
        if ((i & 32) != 0) {
            str5 = pandalItem.mapQuery;
        }
        if ((i & 64) != 0) {
            str6 = pandalItem.highlight;
        }
        if ((i & 128) != 0) {
            str7 = pandalItem.nearbyToilet;
        }
        if ((i & 256) != 0) {
            str8 = pandalItem.nearbyRestaurants;
        }
        if ((i & 512) != 0) {
            z = pandalItem.isMustVisit;
        }
        String str9 = str8;
        boolean z2 = z;
        String str10 = str6;
        String str11 = str7;
        String str12 = str4;
        String str13 = str5;
        return pandalItem.copy(str, str2, str3, trailType, str12, str13, str10, str11, str9, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsMustVisit() {
        return this.isMustVisit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getZone() {
        return this.zone;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TrailType getTrailType() {
        return this.trailType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMetroNear() {
        return this.metroNear;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMapQuery() {
        return this.mapQuery;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getHighlight() {
        return this.highlight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNearbyToilet() {
        return this.nearbyToilet;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNearbyRestaurants() {
        return this.nearbyRestaurants;
    }

    public final PandalItem copy(String id, String name, String zone, TrailType trailType, String metroNear, String mapQuery, String highlight, String nearbyToilet, String nearbyRestaurants, boolean isMustVisit) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(trailType, "trailType");
        Intrinsics.checkNotNullParameter(mapQuery, "mapQuery");
        return new PandalItem(id, name, zone, trailType, metroNear, mapQuery, highlight, nearbyToilet, nearbyRestaurants, isMustVisit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PandalItem)) {
            return false;
        }
        PandalItem pandalItem = (PandalItem) other;
        return Intrinsics.areEqual(this.id, pandalItem.id) && Intrinsics.areEqual(this.name, pandalItem.name) && Intrinsics.areEqual(this.zone, pandalItem.zone) && this.trailType == pandalItem.trailType && Intrinsics.areEqual(this.metroNear, pandalItem.metroNear) && Intrinsics.areEqual(this.mapQuery, pandalItem.mapQuery) && Intrinsics.areEqual(this.highlight, pandalItem.highlight) && Intrinsics.areEqual(this.nearbyToilet, pandalItem.nearbyToilet) && Intrinsics.areEqual(this.nearbyRestaurants, pandalItem.nearbyRestaurants) && this.isMustVisit == pandalItem.isMustVisit;
    }

    public int hashCode() {
        return (((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.zone.hashCode()) * 31) + this.trailType.hashCode()) * 31) + (this.metroNear == null ? 0 : this.metroNear.hashCode())) * 31) + this.mapQuery.hashCode()) * 31) + (this.highlight == null ? 0 : this.highlight.hashCode())) * 31) + (this.nearbyToilet == null ? 0 : this.nearbyToilet.hashCode())) * 31) + (this.nearbyRestaurants != null ? this.nearbyRestaurants.hashCode() : 0)) * 31) + Boolean.hashCode(this.isMustVisit);
    }

    public String toString() {
        return "PandalItem(id=" + this.id + ", name=" + this.name + ", zone=" + this.zone + ", trailType=" + this.trailType + ", metroNear=" + this.metroNear + ", mapQuery=" + this.mapQuery + ", highlight=" + this.highlight + ", nearbyToilet=" + this.nearbyToilet + ", nearbyRestaurants=" + this.nearbyRestaurants + ", isMustVisit=" + this.isMustVisit + ")";
    }

    public PandalItem(String id, String name, String zone, TrailType trailType, String metroNear, String mapQuery, String highlight, String nearbyToilet, String nearbyRestaurants, boolean isMustVisit) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(trailType, "trailType");
        Intrinsics.checkNotNullParameter(mapQuery, "mapQuery");
        this.id = id;
        this.name = name;
        this.zone = zone;
        this.trailType = trailType;
        this.metroNear = metroNear;
        this.mapQuery = mapQuery;
        this.highlight = highlight;
        this.nearbyToilet = nearbyToilet;
        this.nearbyRestaurants = nearbyRestaurants;
        this.isMustVisit = isMustVisit;
    }

    public /* synthetic */ PandalItem(String str, String str2, String str3, TrailType trailType, String str4, String str5, String str6, String str7, String str8, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, trailType, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? str2 + ", Kolkata" : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? false : z);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getZone() {
        return this.zone;
    }

    public final TrailType getTrailType() {
        return this.trailType;
    }

    public final String getMetroNear() {
        return this.metroNear;
    }

    public final String getMapQuery() {
        return this.mapQuery;
    }

    public final String getHighlight() {
        return this.highlight;
    }

    public final String getNearbyToilet() {
        return this.nearbyToilet;
    }

    public final String getNearbyRestaurants() {
        return this.nearbyRestaurants;
    }

    public final boolean isMustVisit() {
        return this.isMustVisit;
    }

    public final boolean isHighlyRated() {
        return this.isMustVisit || PandalDataKt.isPandalIconicMustVisit(this.name, this.zone);
    }

    public final String getToiletMapQuery() {
        return "public toilet near " + this.name + ", " + this.zone + ", Kolkata";
    }

    public final String getRestaurantMapQuery() {
        return "restaurants and food near " + this.name + ", " + this.zone + ", Kolkata";
    }

    public final String getEffectiveToiletInfo() {
        String str = this.nearbyToilet;
        if (!(str == null || StringsKt.isBlank(str))) {
            return this.nearbyToilet;
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "MANIKTALA", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "ULTADANGA", true)) {
            return "KMC Public Washrooms near Maniktala Crossing, Ultadanga Hudco crossing, and bio-toilets along puja pandal entry points.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "SHYAMBAZAR", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "HATIBAGAN", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "BAGBAZAR", true)) {
            return "Shyambazar Metro Pay & Use Toilets, Sovabazar Metro Restrooms, KMC e-toilets near Five-Point Crossing & ghats.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "KUMARTULI", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "AHIRITOLA", true)) {
            return "Ahiritola Launch Ghat Public Toilets, Sovabazar Sutanuti KMC Washrooms & Pandal sanitation units.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "COLLEGE STREET", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "SEALDAH", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "BOWBAZAR", true)) {
            return "Sealdah Metro / Railway Station Washrooms, MG Road Metro Restrooms, KMC College Square Public Facilities.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "BELGHACHIA", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "DUM DUM", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "LAKE TOWN", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "SREEBHUMI", true)) {
            return "Dum Dum Metro Washrooms, Sreebhumi VIP Road KMC Public Restrooms, Lake Town Clock Tower Bio-toilets.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "GARIAHAT", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "BALLYGUNGE", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "DHAKURIA", true)) {
            return "Gariahat Crossing KMC E-Toilet, Ballygunge Station Toilets, Kalighat/Rabindra Sarobar Metro Washrooms.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "CHETLA", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "NEW ALIPORE", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "ALIPORE", true)) {
            return "Chetla Central Park Public Toilet, Kalighat Temple KMC Complex, Majerhat Station Restrooms.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "BEHALA", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "TARATALA", true)) {
            return "Behala Chowrasta KMC Public Washrooms, Taratala Crossing Facilities, Pandal entrance bio-toilets.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "BHOWANIPORE", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "KALIGHAT", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "PARK STREET", true)) {
            return "Netaji Bhavan & Jatin Das Park Metro Station Washrooms, Forum Mall / Park Street Public Facilities.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "KALYANI", true)) {
            return "Kalyani Central Park & Station Restrooms, Kalyani Municipality Pay-and-Use Washrooms near ITI & Twin Lake.";
        }
        return "KMC Public Toilet, nearest Metro Station pay-and-use washrooms & designated Puja bio-toilets in " + this.zone + ".";
    }

    public final String getEffectiveRestaurantInfo() {
        String str = this.nearbyRestaurants;
        if (!(str == null || StringsKt.isBlank(str))) {
            return this.nearbyRestaurants;
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "SHYAMBAZAR", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "HATIBAGAN", true)) {
            return "Mitra Cafe (Brain Chop & Kabiraji), Golbari (Kosha Mangsho), Girish Dey Sweets, Hatibagan street food & kathi rolls.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "MANIKTALA", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "ULTADANGA", true)) {
            return "Arsalan Ultadanga, VIP Sweets, Machhli Baba Fries, Maniktala fish fry stalls & egg-chicken roll counters.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "BAGBAZAR", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "KUMARTULI", true)) {
            return "Bagbazar Ghat Tea & Kachori, Chittaranjan German Rosogolla, Sen Mahasay Sweets, local phuchka stalls.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "COLLEGE STREET", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "BOWBAZAR", true)) {
            return "Indian Coffee House, Paramount Sherbet (Daab Sherbet), Putiram Sweets (Radhaballavi), Dilkhusha Cabin.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "SREEBHUMI", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "LAKE TOWN", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "SALT LAKE", true)) {
            return "Oudh 1590 Lake Town, Kaidi Kitchen, City Centre 1 Food Court, Sreebhumi Puja Mega Food Stalls.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "GARIAHAT", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "BALLYGUNGE", true)) {
            return "6 Ballygunge Place, Bedwin Kathi Rolls, Bhojohori Manna, Campari Fish Fry, Gariahat street food hubs.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "CHETLA", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "ALIPORE", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "NEW ALIPORE", true)) {
            return "Suruchi Restaurant, Aminia New Alipore, Kalighat Mishti Hub, Balaram Mullick Sweets.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "BHOWANIPORE", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "KALIGHAT", true)) {
            return "Balwant Singh Dhaba (Doodh Cola), Balaram Mullick & Radharaman Mullick, Gupta Brothers, Bijoli Grill.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "BEHALA", true) || StringsKt.contains((CharSequence) this.zone, (CharSequence) "TARATALA", true)) {
            return "Haji Biryani Behala, Chowrasta Momos & Kathi Rolls, Wow! Momo, local Puja special food stalls.";
        }
        if (StringsKt.contains((CharSequence) this.zone, (CharSequence) "KALYANI", true)) {
            return "Dighir Par Lake Cafes, Dada Boudi Biryani (nearby), Kalyani Station Food Plaza, Bengali thali joints.";
        }
        return "Famous Kolkata biryani, kathi rolls, Bengali sweets & festive street food stalls around " + this.zone + ".";
    }
}
