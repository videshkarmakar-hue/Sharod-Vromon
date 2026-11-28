package com.example.ui;

import com.example.data.PandalItem;
import com.example.data.TrailType;
import com.example.ui.components.SettingsSubPage;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PandalViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b8\b\u0087\b\u0018\u00002\u00020\u0001Bÿ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u001b\u001a\u00020\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\t\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b \u0010!J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\t\u0010?\u001a\u00020\tHÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0012HÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bHÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00150\u000bHÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00150\u000bHÆ\u0003J\t\u0010I\u001a\u00020\tHÆ\u0003J\t\u0010J\u001a\u00020\tHÆ\u0003J\t\u0010K\u001a\u00020\tHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010M\u001a\u00020\tHÆ\u0003J\t\u0010N\u001a\u00020\tHÆ\u0003J\t\u0010O\u001a\u00020\u001eHÆ\u0003J\t\u0010P\u001a\u00020\tHÆ\u0003J\u0081\u0002\u0010Q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\tHÆ\u0001J\u0013\u0010R\u001a\u00020\t2\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020\u0015HÖ\u0001J\t\u0010U\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010(R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010*R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010*R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0011\u0010\u0017\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010(R\u0011\u0010\u0018\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b5\u0010(R\u0011\u0010\u0019\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b6\u0010(R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0011\u0010\u001b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b8\u0010(R\u0011\u0010\u001c\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b9\u0010(R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u001f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010(¨\u0006V"}, d2 = {"Lcom/example/ui/PandalUiState;", "", "selectedTrail", "Lcom/example/data/TrailType;", "searchQuery", "", "filterStatus", "Lcom/example/ui/FilterStatus;", "isDarkTheme", "", "visitedIds", "", "itineraryIds", "selectedPandalDetail", "Lcom/example/data/PandalItem;", "selectedPandalId", "lastExpandedZoneId", "autoScrollTrigger", "", "expandedZoneIds", "expandedMetroPartIds", "", "expandedTrainRouteIds", "isAllExpanded", "showAboutDialog", "showGoogleMap", "focusedPandalOnMap", "showLocationRationale", "showSettingsDialog", "settingsInitialPage", "Lcom/example/ui/components/SettingsSubPage;", "isTheme2026QuickSlotUnlocked", "<init>", "(Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;Z)V", "getSelectedTrail", "()Lcom/example/data/TrailType;", "getSearchQuery", "()Ljava/lang/String;", "getFilterStatus", "()Lcom/example/ui/FilterStatus;", "()Z", "getVisitedIds", "()Ljava/util/Set;", "getItineraryIds", "getSelectedPandalDetail", "()Lcom/example/data/PandalItem;", "getSelectedPandalId", "getLastExpandedZoneId", "getAutoScrollTrigger", "()J", "getExpandedZoneIds", "getExpandedMetroPartIds", "getExpandedTrainRouteIds", "getShowAboutDialog", "getShowGoogleMap", "getFocusedPandalOnMap", "getShowLocationRationale", "getShowSettingsDialog", "getSettingsInitialPage", "()Lcom/example/ui/components/SettingsSubPage;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PandalUiState {
    public static final int $stable = 8;
    private final long autoScrollTrigger;
    private final Set<Integer> expandedMetroPartIds;
    private final Set<Integer> expandedTrainRouteIds;
    private final Set<String> expandedZoneIds;
    private final FilterStatus filterStatus;
    private final PandalItem focusedPandalOnMap;
    private final boolean isAllExpanded;
    private final boolean isDarkTheme;
    private final boolean isTheme2026QuickSlotUnlocked;
    private final Set<String> itineraryIds;
    private final String lastExpandedZoneId;
    private final String searchQuery;
    private final PandalItem selectedPandalDetail;
    private final String selectedPandalId;
    private final TrailType selectedTrail;
    private final SettingsSubPage settingsInitialPage;
    private final boolean showAboutDialog;
    private final boolean showGoogleMap;
    private final boolean showLocationRationale;
    private final boolean showSettingsDialog;
    private final Set<String> visitedIds;

    public PandalUiState() {
        this(null, null, null, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 2097151, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PandalUiState copy$default(PandalUiState pandalUiState, TrailType trailType, String str, FilterStatus filterStatus, boolean z, Set set, Set set2, PandalItem pandalItem, String str2, String str3, long j, Set set3, Set set4, Set set5, boolean z2, boolean z3, boolean z4, PandalItem pandalItem2, boolean z5, boolean z6, SettingsSubPage settingsSubPage, boolean z7, int i, Object obj) {
        boolean z8;
        SettingsSubPage settingsSubPage2;
        TrailType trailType2 = (i & 1) != 0 ? pandalUiState.selectedTrail : trailType;
        String str4 = (i & 2) != 0 ? pandalUiState.searchQuery : str;
        FilterStatus filterStatus2 = (i & 4) != 0 ? pandalUiState.filterStatus : filterStatus;
        boolean z9 = (i & 8) != 0 ? pandalUiState.isDarkTheme : z;
        Set set6 = (i & 16) != 0 ? pandalUiState.visitedIds : set;
        Set set7 = (i & 32) != 0 ? pandalUiState.itineraryIds : set2;
        PandalItem pandalItem3 = (i & 64) != 0 ? pandalUiState.selectedPandalDetail : pandalItem;
        String str5 = (i & 128) != 0 ? pandalUiState.selectedPandalId : str2;
        String str6 = (i & 256) != 0 ? pandalUiState.lastExpandedZoneId : str3;
        long j2 = (i & 512) != 0 ? pandalUiState.autoScrollTrigger : j;
        Set set8 = (i & 1024) != 0 ? pandalUiState.expandedZoneIds : set3;
        Set set9 = (i & 2048) != 0 ? pandalUiState.expandedMetroPartIds : set4;
        Set set10 = (i & 4096) != 0 ? pandalUiState.expandedTrainRouteIds : set5;
        TrailType trailType3 = trailType2;
        boolean z10 = (i & 8192) != 0 ? pandalUiState.isAllExpanded : z2;
        boolean z11 = (i & 16384) != 0 ? pandalUiState.showAboutDialog : z3;
        boolean z12 = (i & 32768) != 0 ? pandalUiState.showGoogleMap : z4;
        PandalItem pandalItem4 = (i & 65536) != 0 ? pandalUiState.focusedPandalOnMap : pandalItem2;
        boolean z13 = (i & 131072) != 0 ? pandalUiState.showLocationRationale : z5;
        boolean z14 = (i & 262144) != 0 ? pandalUiState.showSettingsDialog : z6;
        SettingsSubPage settingsSubPage3 = (i & 524288) != 0 ? pandalUiState.settingsInitialPage : settingsSubPage;
        if ((i & 1048576) != 0) {
            settingsSubPage2 = settingsSubPage3;
            z8 = pandalUiState.isTheme2026QuickSlotUnlocked;
        } else {
            z8 = z7;
            settingsSubPage2 = settingsSubPage3;
        }
        return pandalUiState.copy(trailType3, str4, filterStatus2, z9, set6, set7, pandalItem3, str5, str6, j2, set8, set9, set10, z10, z11, z12, pandalItem4, z13, z14, settingsSubPage2, z8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TrailType getSelectedTrail() {
        return this.selectedTrail;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getAutoScrollTrigger() {
        return this.autoScrollTrigger;
    }

    public final Set<String> component11() {
        return this.expandedZoneIds;
    }

    public final Set<Integer> component12() {
        return this.expandedMetroPartIds;
    }

    public final Set<Integer> component13() {
        return this.expandedTrainRouteIds;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsAllExpanded() {
        return this.isAllExpanded;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getShowAboutDialog() {
        return this.showAboutDialog;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getShowGoogleMap() {
        return this.showGoogleMap;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final PandalItem getFocusedPandalOnMap() {
        return this.focusedPandalOnMap;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getShowLocationRationale() {
        return this.showLocationRationale;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getShowSettingsDialog() {
        return this.showSettingsDialog;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSearchQuery() {
        return this.searchQuery;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final SettingsSubPage getSettingsInitialPage() {
        return this.settingsInitialPage;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsTheme2026QuickSlotUnlocked() {
        return this.isTheme2026QuickSlotUnlocked;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FilterStatus getFilterStatus() {
        return this.filterStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDarkTheme() {
        return this.isDarkTheme;
    }

    public final Set<String> component5() {
        return this.visitedIds;
    }

    public final Set<String> component6() {
        return this.itineraryIds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PandalItem getSelectedPandalDetail() {
        return this.selectedPandalDetail;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSelectedPandalId() {
        return this.selectedPandalId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLastExpandedZoneId() {
        return this.lastExpandedZoneId;
    }

    public final PandalUiState copy(TrailType selectedTrail, String searchQuery, FilterStatus filterStatus, boolean isDarkTheme, Set<String> visitedIds, Set<String> itineraryIds, PandalItem selectedPandalDetail, String selectedPandalId, String lastExpandedZoneId, long autoScrollTrigger, Set<String> expandedZoneIds, Set<Integer> expandedMetroPartIds, Set<Integer> expandedTrainRouteIds, boolean isAllExpanded, boolean showAboutDialog, boolean showGoogleMap, PandalItem focusedPandalOnMap, boolean showLocationRationale, boolean showSettingsDialog, SettingsSubPage settingsInitialPage, boolean isTheme2026QuickSlotUnlocked) {
        Intrinsics.checkNotNullParameter(selectedTrail, "selectedTrail");
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(filterStatus, "filterStatus");
        Intrinsics.checkNotNullParameter(visitedIds, "visitedIds");
        Intrinsics.checkNotNullParameter(itineraryIds, "itineraryIds");
        Intrinsics.checkNotNullParameter(expandedZoneIds, "expandedZoneIds");
        Intrinsics.checkNotNullParameter(expandedMetroPartIds, "expandedMetroPartIds");
        Intrinsics.checkNotNullParameter(expandedTrainRouteIds, "expandedTrainRouteIds");
        Intrinsics.checkNotNullParameter(settingsInitialPage, "settingsInitialPage");
        return new PandalUiState(selectedTrail, searchQuery, filterStatus, isDarkTheme, visitedIds, itineraryIds, selectedPandalDetail, selectedPandalId, lastExpandedZoneId, autoScrollTrigger, expandedZoneIds, expandedMetroPartIds, expandedTrainRouteIds, isAllExpanded, showAboutDialog, showGoogleMap, focusedPandalOnMap, showLocationRationale, showSettingsDialog, settingsInitialPage, isTheme2026QuickSlotUnlocked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PandalUiState)) {
            return false;
        }
        PandalUiState pandalUiState = (PandalUiState) other;
        return this.selectedTrail == pandalUiState.selectedTrail && Intrinsics.areEqual(this.searchQuery, pandalUiState.searchQuery) && this.filterStatus == pandalUiState.filterStatus && this.isDarkTheme == pandalUiState.isDarkTheme && Intrinsics.areEqual(this.visitedIds, pandalUiState.visitedIds) && Intrinsics.areEqual(this.itineraryIds, pandalUiState.itineraryIds) && Intrinsics.areEqual(this.selectedPandalDetail, pandalUiState.selectedPandalDetail) && Intrinsics.areEqual(this.selectedPandalId, pandalUiState.selectedPandalId) && Intrinsics.areEqual(this.lastExpandedZoneId, pandalUiState.lastExpandedZoneId) && this.autoScrollTrigger == pandalUiState.autoScrollTrigger && Intrinsics.areEqual(this.expandedZoneIds, pandalUiState.expandedZoneIds) && Intrinsics.areEqual(this.expandedMetroPartIds, pandalUiState.expandedMetroPartIds) && Intrinsics.areEqual(this.expandedTrainRouteIds, pandalUiState.expandedTrainRouteIds) && this.isAllExpanded == pandalUiState.isAllExpanded && this.showAboutDialog == pandalUiState.showAboutDialog && this.showGoogleMap == pandalUiState.showGoogleMap && Intrinsics.areEqual(this.focusedPandalOnMap, pandalUiState.focusedPandalOnMap) && this.showLocationRationale == pandalUiState.showLocationRationale && this.showSettingsDialog == pandalUiState.showSettingsDialog && this.settingsInitialPage == pandalUiState.settingsInitialPage && this.isTheme2026QuickSlotUnlocked == pandalUiState.isTheme2026QuickSlotUnlocked;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((this.selectedTrail.hashCode() * 31) + this.searchQuery.hashCode()) * 31) + this.filterStatus.hashCode()) * 31) + Boolean.hashCode(this.isDarkTheme)) * 31) + this.visitedIds.hashCode()) * 31) + this.itineraryIds.hashCode()) * 31) + (this.selectedPandalDetail == null ? 0 : this.selectedPandalDetail.hashCode())) * 31) + (this.selectedPandalId == null ? 0 : this.selectedPandalId.hashCode())) * 31) + (this.lastExpandedZoneId == null ? 0 : this.lastExpandedZoneId.hashCode())) * 31) + Long.hashCode(this.autoScrollTrigger)) * 31) + this.expandedZoneIds.hashCode()) * 31) + this.expandedMetroPartIds.hashCode()) * 31) + this.expandedTrainRouteIds.hashCode()) * 31) + Boolean.hashCode(this.isAllExpanded)) * 31) + Boolean.hashCode(this.showAboutDialog)) * 31) + Boolean.hashCode(this.showGoogleMap)) * 31) + (this.focusedPandalOnMap != null ? this.focusedPandalOnMap.hashCode() : 0)) * 31) + Boolean.hashCode(this.showLocationRationale)) * 31) + Boolean.hashCode(this.showSettingsDialog)) * 31) + this.settingsInitialPage.hashCode()) * 31) + Boolean.hashCode(this.isTheme2026QuickSlotUnlocked);
    }

    public String toString() {
        return "PandalUiState(selectedTrail=" + this.selectedTrail + ", searchQuery=" + this.searchQuery + ", filterStatus=" + this.filterStatus + ", isDarkTheme=" + this.isDarkTheme + ", visitedIds=" + this.visitedIds + ", itineraryIds=" + this.itineraryIds + ", selectedPandalDetail=" + this.selectedPandalDetail + ", selectedPandalId=" + this.selectedPandalId + ", lastExpandedZoneId=" + this.lastExpandedZoneId + ", autoScrollTrigger=" + this.autoScrollTrigger + ", expandedZoneIds=" + this.expandedZoneIds + ", expandedMetroPartIds=" + this.expandedMetroPartIds + ", expandedTrainRouteIds=" + this.expandedTrainRouteIds + ", isAllExpanded=" + this.isAllExpanded + ", showAboutDialog=" + this.showAboutDialog + ", showGoogleMap=" + this.showGoogleMap + ", focusedPandalOnMap=" + this.focusedPandalOnMap + ", showLocationRationale=" + this.showLocationRationale + ", showSettingsDialog=" + this.showSettingsDialog + ", settingsInitialPage=" + this.settingsInitialPage + ", isTheme2026QuickSlotUnlocked=" + this.isTheme2026QuickSlotUnlocked + ")";
    }

    public PandalUiState(TrailType selectedTrail, String searchQuery, FilterStatus filterStatus, boolean isDarkTheme, Set<String> visitedIds, Set<String> itineraryIds, PandalItem selectedPandalDetail, String selectedPandalId, String lastExpandedZoneId, long autoScrollTrigger, Set<String> expandedZoneIds, Set<Integer> expandedMetroPartIds, Set<Integer> expandedTrainRouteIds, boolean isAllExpanded, boolean showAboutDialog, boolean showGoogleMap, PandalItem focusedPandalOnMap, boolean showLocationRationale, boolean showSettingsDialog, SettingsSubPage settingsInitialPage, boolean isTheme2026QuickSlotUnlocked) {
        Intrinsics.checkNotNullParameter(selectedTrail, "selectedTrail");
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(filterStatus, "filterStatus");
        Intrinsics.checkNotNullParameter(visitedIds, "visitedIds");
        Intrinsics.checkNotNullParameter(itineraryIds, "itineraryIds");
        Intrinsics.checkNotNullParameter(expandedZoneIds, "expandedZoneIds");
        Intrinsics.checkNotNullParameter(expandedMetroPartIds, "expandedMetroPartIds");
        Intrinsics.checkNotNullParameter(expandedTrainRouteIds, "expandedTrainRouteIds");
        Intrinsics.checkNotNullParameter(settingsInitialPage, "settingsInitialPage");
        this.selectedTrail = selectedTrail;
        this.searchQuery = searchQuery;
        this.filterStatus = filterStatus;
        this.isDarkTheme = isDarkTheme;
        this.visitedIds = visitedIds;
        this.itineraryIds = itineraryIds;
        this.selectedPandalDetail = selectedPandalDetail;
        this.selectedPandalId = selectedPandalId;
        this.lastExpandedZoneId = lastExpandedZoneId;
        this.autoScrollTrigger = autoScrollTrigger;
        this.expandedZoneIds = expandedZoneIds;
        this.expandedMetroPartIds = expandedMetroPartIds;
        this.expandedTrainRouteIds = expandedTrainRouteIds;
        this.isAllExpanded = isAllExpanded;
        this.showAboutDialog = showAboutDialog;
        this.showGoogleMap = showGoogleMap;
        this.focusedPandalOnMap = focusedPandalOnMap;
        this.showLocationRationale = showLocationRationale;
        this.showSettingsDialog = showSettingsDialog;
        this.settingsInitialPage = settingsInitialPage;
        this.isTheme2026QuickSlotUnlocked = isTheme2026QuickSlotUnlocked;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PandalUiState(TrailType trailType, String str, FilterStatus filterStatus, boolean z, Set set, Set set2, PandalItem pandalItem, String str2, String str3, long j, Set set3, Set set4, Set set5, boolean z2, boolean z3, boolean z4, PandalItem pandalItem2, boolean z5, boolean z6, SettingsSubPage settingsSubPage, boolean z7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        TrailType trailType2 = (i & 1) != 0 ? TrailType.NORTH_KOLKATA : trailType;
        String str4 = (i & 2) != 0 ? "" : str;
        FilterStatus filterStatus2 = (i & 4) != 0 ? FilterStatus.ALL : filterStatus;
        boolean z8 = (i & 8) != 0 ? true : z;
        Set setEmptySet = (i & 16) != 0 ? SetsKt.emptySet() : set;
        Set setEmptySet2 = (i & 32) != 0 ? SetsKt.emptySet() : set2;
        PandalItem pandalItem3 = (i & 64) != 0 ? null : pandalItem;
        String str5 = (i & 128) != 0 ? null : str2;
        String str6 = (i & 256) != 0 ? null : str3;
        long j2 = (i & 512) != 0 ? 0L : j;
        Set setEmptySet3 = (i & 1024) != 0 ? SetsKt.emptySet() : set3;
        Set setEmptySet4 = (i & 2048) != 0 ? SetsKt.emptySet() : set4;
        Set setEmptySet5 = (i & 4096) != 0 ? SetsKt.emptySet() : set5;
        boolean z9 = (i & 8192) != 0 ? false : z2;
        this(trailType2, str4, filterStatus2, z8, setEmptySet, setEmptySet2, pandalItem3, str5, str6, j2, setEmptySet3, setEmptySet4, setEmptySet5, z9, (i & 16384) != 0 ? false : z3, (i & 32768) != 0 ? false : z4, (i & 65536) != 0 ? null : pandalItem2, (i & 131072) != 0 ? false : z5, (i & 262144) != 0 ? false : z6, (i & 524288) != 0 ? SettingsSubPage.MAIN : settingsSubPage, (i & 1048576) == 0 ? z7 : false);
    }

    public final TrailType getSelectedTrail() {
        return this.selectedTrail;
    }

    public final String getSearchQuery() {
        return this.searchQuery;
    }

    public final FilterStatus getFilterStatus() {
        return this.filterStatus;
    }

    public final boolean isDarkTheme() {
        return this.isDarkTheme;
    }

    public final Set<String> getVisitedIds() {
        return this.visitedIds;
    }

    public final Set<String> getItineraryIds() {
        return this.itineraryIds;
    }

    public final PandalItem getSelectedPandalDetail() {
        return this.selectedPandalDetail;
    }

    public final String getSelectedPandalId() {
        return this.selectedPandalId;
    }

    public final String getLastExpandedZoneId() {
        return this.lastExpandedZoneId;
    }

    public final long getAutoScrollTrigger() {
        return this.autoScrollTrigger;
    }

    public final Set<String> getExpandedZoneIds() {
        return this.expandedZoneIds;
    }

    public final Set<Integer> getExpandedMetroPartIds() {
        return this.expandedMetroPartIds;
    }

    public final Set<Integer> getExpandedTrainRouteIds() {
        return this.expandedTrainRouteIds;
    }

    public final boolean isAllExpanded() {
        return this.isAllExpanded;
    }

    public final boolean getShowAboutDialog() {
        return this.showAboutDialog;
    }

    public final boolean getShowGoogleMap() {
        return this.showGoogleMap;
    }

    public final PandalItem getFocusedPandalOnMap() {
        return this.focusedPandalOnMap;
    }

    public final boolean getShowLocationRationale() {
        return this.showLocationRationale;
    }

    public final boolean getShowSettingsDialog() {
        return this.showSettingsDialog;
    }

    public final SettingsSubPage getSettingsInitialPage() {
        return this.settingsInitialPage;
    }

    public final boolean isTheme2026QuickSlotUnlocked() {
        return this.isTheme2026QuickSlotUnlocked;
    }
}
