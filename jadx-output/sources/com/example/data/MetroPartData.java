package com.example.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PandalData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/example/data/MetroPartData;", "", "partNumber", "", "title", "", "subtitle", "stations", "", "Lcom/example/data/MetroStationData;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getPartNumber", "()I", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getStations", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MetroPartData {
    public static final int $stable = 8;
    private final int partNumber;
    private final List<MetroStationData> stations;
    private final String subtitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MetroPartData copy$default(MetroPartData metroPartData, int i, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = metroPartData.partNumber;
        }
        if ((i2 & 2) != 0) {
            str = metroPartData.title;
        }
        if ((i2 & 4) != 0) {
            str2 = metroPartData.subtitle;
        }
        if ((i2 & 8) != 0) {
            list = metroPartData.stations;
        }
        return metroPartData.copy(i, str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<MetroStationData> component4() {
        return this.stations;
    }

    public final MetroPartData copy(int partNumber, String title, String subtitle, List<MetroStationData> stations) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(stations, "stations");
        return new MetroPartData(partNumber, title, subtitle, stations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetroPartData)) {
            return false;
        }
        MetroPartData metroPartData = (MetroPartData) other;
        return this.partNumber == metroPartData.partNumber && Intrinsics.areEqual(this.title, metroPartData.title) && Intrinsics.areEqual(this.subtitle, metroPartData.subtitle) && Intrinsics.areEqual(this.stations, metroPartData.stations);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.partNumber) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.stations.hashCode();
    }

    public String toString() {
        return "MetroPartData(partNumber=" + this.partNumber + ", title=" + this.title + ", subtitle=" + this.subtitle + ", stations=" + this.stations + ")";
    }

    public MetroPartData(int partNumber, String title, String subtitle, List<MetroStationData> stations) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(stations, "stations");
        this.partNumber = partNumber;
        this.title = title;
        this.subtitle = subtitle;
        this.stations = stations;
    }

    public final int getPartNumber() {
        return this.partNumber;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<MetroStationData> getStations() {
        return this.stations;
    }
}
