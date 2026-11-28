package com.example.ui;

import android.app.Application;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.AndroidViewModel;
import com.example.data.LocalTrainRouteData;
import com.example.data.MetroPartData;
import com.example.data.PandalItem;
import com.example.data.PandalPreferences;
import com.example.data.PandalRepository;
import com.example.data.TrailType;
import com.example.data.ZoneSection;
import com.example.data.update.UpdateManager;
import com.example.ui.components.SettingsSubPage;
import com.google.android.gms.actions.SearchIntents;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.CoroutineScheduler;

/* JADX INFO: compiled from: PandalViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020\u001dJ\u000e\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\"J\u000e\u0010)\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\"J\u000e\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u001dJ\u001a\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\"2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\"J\u001a\u00101\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010\"2\b\b\u0002\u00102\u001a\u00020\u0016J\u000e\u00103\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\"J\u000e\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u0018J\u000e\u00106\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\u0018J\u0006\u00108\u001a\u00020\u001dJ\u000e\u00109\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\u0016J\u0012\u0010;\u001a\u00020\u001d2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,J\u0006\u0010<\u001a\u00020\u001dJ\u000e\u0010=\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\u0016J\u0006\u0010>\u001a\u00020\u001dJ\u0006\u0010?\u001a\u00020\u001dJ\u0006\u0010@\u001a\u00020\u0016J\u0006\u0010A\u001a\u00020\u001dJ\u0006\u0010B\u001a\u00020\u001dJ\u0010\u0010C\u001a\u00020\u001d2\b\b\u0002\u0010D\u001a\u00020EJ\u0006\u0010F\u001a\u00020\u001dR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u0019\u0010\u001a¨\u0006G"}, d2 = {"Lcom/example/ui/PandalViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "prefs", "Lcom/example/data/PandalPreferences;", "updateManager", "Lcom/example/data/update/UpdateManager;", "getUpdateManager", "()Lcom/example/data/update/UpdateManager;", "updateManager$delegate", "Lkotlin/Lazy;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/ui/PandalUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "unlockTheme2026QuickSlot", "", "totalPandalsCount", "", "getTotalPandalsCount", "()I", "totalPandalsCount$delegate", "selectTrail", "", "trail", "Lcom/example/data/TrailType;", "updateSearchQuery", SearchIntents.EXTRA_QUERY, "", "updateFilterStatus", NotificationCompat.CATEGORY_STATUS, "Lcom/example/ui/FilterStatus;", "toggleDarkTheme", "toggleVisited", "pandalId", "toggleItinerary", "openPandalDetail", "pandal", "Lcom/example/data/PandalItem;", "closePandalDetail", "toggleZoneExpansion", "zoneId", "preferredPandalId", "selectPandal", "autoScroll", "selectAndFocusPandal", "toggleMetroPartExpansion", "partNumber", "toggleTrainRouteExpansion", "routeNumber", "toggleExpandAllZones", "setShowAboutDialog", "show", "openGoogleMap", "closeGoogleMap", "setShowLocationRationale", "onLocationRationaleProceeded", "onLocationRationaleDismissed", "hasPromptedLocationPermission", "clearVisited", "clearItinerary", "openSettings", "initialPage", "Lcom/example/ui/components/SettingsSubPage;", "closeSettings", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PandalViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<PandalUiState> _uiState;
    private final PandalPreferences prefs;

    /* JADX INFO: renamed from: totalPandalsCount$delegate, reason: from kotlin metadata */
    private final Lazy totalPandalsCount;
    private final StateFlow<PandalUiState> uiState;

    /* JADX INFO: renamed from: updateManager$delegate, reason: from kotlin metadata */
    private final Lazy updateManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PandalViewModel(final Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.prefs = new PandalPreferences(application);
        this.updateManager = LazyKt.lazy(new Function0() { // from class: com.example.ui.PandalViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PandalViewModel.updateManager_delegate$lambda$0(application);
            }
        });
        this._uiState = StateFlowKt.MutableStateFlow(new PandalUiState(null, null, null, this.prefs.isDarkTheme(), this.prefs.getAllVisited(), this.prefs.getAllItinerary(), null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, this.prefs.isTheme2026QuickSlotUnlocked(), 1048519, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this.totalPandalsCount = LazyKt.lazy(new Function0() { // from class: com.example.ui.PandalViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PandalRepository.INSTANCE.getAllPandals().size());
            }
        });
    }

    public final UpdateManager getUpdateManager() {
        return (UpdateManager) this.updateManager.getValue();
    }

    static final UpdateManager updateManager_delegate$lambda$0(Application $application) {
        return new UpdateManager($application, null, null, 6, null);
    }

    public final StateFlow<PandalUiState> getUiState() {
        return this.uiState;
    }

    public final boolean unlockTheme2026QuickSlot() {
        PandalUiState value;
        boolean wasAlreadyUnlocked = this._uiState.getValue().isTheme2026QuickSlotUnlocked();
        if (!wasAlreadyUnlocked) {
            this.prefs.setTheme2026QuickSlotUnlocked(true);
            MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, true, 1048575, null)));
        }
        return !wasAlreadyUnlocked;
    }

    public final int getTotalPandalsCount() {
        return ((Number) this.totalPandalsCount.getValue()).intValue();
    }

    public final void selectTrail(TrailType trail) {
        TrailType trail2 = trail;
        Intrinsics.checkNotNullParameter(trail2, "trail");
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        while (true) {
            PandalUiState value = mutableStateFlow.getValue();
            MutableStateFlow<PandalUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, PandalUiState.copy$default(value, trail2, null, null, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, CoroutineScheduler.MAX_SUPPORTED_POOL_SIZE, null))) {
                return;
            }
            trail2 = trail;
            mutableStateFlow = mutableStateFlow2;
        }
    }

    public final void updateSearchQuery(String query) {
        String query2 = query;
        Intrinsics.checkNotNullParameter(query2, "query");
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        while (true) {
            PandalUiState value = mutableStateFlow.getValue();
            MutableStateFlow<PandalUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, PandalUiState.copy$default(value, null, query2, null, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 2097149, null))) {
                return;
            }
            query2 = query;
            mutableStateFlow = mutableStateFlow2;
        }
    }

    public final void updateFilterStatus(FilterStatus status) {
        FilterStatus status2 = status;
        Intrinsics.checkNotNullParameter(status2, "status");
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        while (true) {
            PandalUiState value = mutableStateFlow.getValue();
            MutableStateFlow<PandalUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, PandalUiState.copy$default(value, null, null, status2, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 2097147, null))) {
                return;
            }
            status2 = status;
            mutableStateFlow = mutableStateFlow2;
        }
    }

    public final void toggleDarkTheme() {
        PandalUiState value;
        boolean newTheme = !this._uiState.getValue().isDarkTheme();
        this.prefs.setDarkTheme(newTheme);
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, newTheme, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 2097143, null)));
    }

    public final void toggleVisited(String pandalId) {
        Intrinsics.checkNotNullParameter(pandalId, "pandalId");
        Set current = CollectionsKt.toMutableSet(this._uiState.getValue().getVisitedIds());
        boolean willBeVisited = !current.contains(pandalId);
        if (willBeVisited) {
            current.add(pandalId);
        } else {
            current.remove(pandalId);
        }
        this.prefs.setVisited(pandalId, willBeVisited);
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        while (true) {
            PandalUiState value = mutableStateFlow.getValue();
            MutableStateFlow<PandalUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, current, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 2097135, null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void toggleItinerary(String pandalId) {
        Intrinsics.checkNotNullParameter(pandalId, "pandalId");
        Set current = CollectionsKt.toMutableSet(this._uiState.getValue().getItineraryIds());
        boolean willBeInItinerary = !current.contains(pandalId);
        if (willBeInItinerary) {
            current.add(pandalId);
        } else {
            current.remove(pandalId);
        }
        this.prefs.setItinerary(pandalId, willBeInItinerary);
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        while (true) {
            PandalUiState value = mutableStateFlow.getValue();
            MutableStateFlow<PandalUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, current, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 2097119, null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void openPandalDetail(PandalItem pandal) {
        PandalItem pandal2 = pandal;
        Intrinsics.checkNotNullParameter(pandal2, "pandal");
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        while (true) {
            PandalUiState value = mutableStateFlow.getValue();
            MutableStateFlow<PandalUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, null, pandal2, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 2097087, null))) {
                return;
            }
            pandal2 = pandal;
            mutableStateFlow = mutableStateFlow2;
        }
    }

    public final void closePandalDetail() {
        PandalUiState value;
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 2097087, null)));
    }

    public static /* synthetic */ void toggleZoneExpansion$default(PandalViewModel pandalViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        pandalViewModel.toggleZoneExpansion(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    public final void toggleZoneExpansion(String zoneId, String preferredPandalId) {
        PandalUiState pandalUiState;
        PandalUiState pandalUiStateCopy$default;
        String id;
        Object next;
        String selectedPandalId;
        List<PandalItem> pandals;
        PandalItem pandalItem;
        boolean z;
        Iterable pandals2;
        boolean z2;
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        while (true) {
            PandalUiState value = mutableStateFlow.getValue();
            PandalUiState pandalUiState2 = value;
            Set mutableSet = CollectionsKt.toMutableSet(pandalUiState2.getExpandedZoneIds());
            if (!mutableSet.contains(zoneId)) {
                mutableSet.add(zoneId);
                Iterator<T> it = PandalRepository.INSTANCE.getAllZones().iterator();
                do {
                    id = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((ZoneSection) next).getId(), zoneId));
                ZoneSection zoneSection = (ZoneSection) next;
                if (preferredPandalId != null) {
                    selectedPandalId = preferredPandalId;
                } else if (pandalUiState2.getSelectedPandalId() == null) {
                    if (zoneSection != null && (pandals = zoneSection.getPandals()) != null && (pandalItem = (PandalItem) CollectionsKt.firstOrNull((List) pandals)) != null) {
                        id = pandalItem.getId();
                    }
                    selectedPandalId = id;
                } else {
                    if (zoneSection != null && (pandals2 = zoneSection.getPandals()) != null) {
                        Iterable iterable = pandals2;
                        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            Iterator it2 = iterable.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (Intrinsics.areEqual(((PandalItem) it2.next()).getId(), pandalUiState2.getSelectedPandalId())) {
                                        z2 = true;
                                        break;
                                    }
                                } else {
                                    z2 = false;
                                    break;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        z = z2;
                    }
                    if (z) {
                        selectedPandalId = pandalUiState2.getSelectedPandalId();
                    } else {
                        if (zoneSection != null) {
                            id = pandalItem.getId();
                        }
                        selectedPandalId = id;
                    }
                }
                pandalUiState = value;
                pandalUiStateCopy$default = PandalUiState.copy$default(pandalUiState2, null, null, null, false, null, null, null, selectedPandalId, zoneId, System.currentTimeMillis(), mutableSet, null, null, false, false, false, null, false, false, null, false, 2095231, null);
            } else {
                pandalUiState = value;
                mutableSet.remove(zoneId);
                pandalUiStateCopy$default = PandalUiState.copy$default(pandalUiState2, null, null, null, false, null, null, null, null, null, 0L, mutableSet, null, null, false, false, false, null, false, false, null, false, 2096127, null);
            }
            if (mutableStateFlow.compareAndSet(pandalUiState, pandalUiStateCopy$default)) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow;
            }
        }
    }

    public static /* synthetic */ void selectPandal$default(PandalViewModel pandalViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        pandalViewModel.selectPandal(str, z);
    }

    public final void selectPandal(String pandalId, boolean autoScroll) {
        PandalUiState value;
        PandalUiState pandalUiState;
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            pandalUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(pandalUiState, null, null, null, false, null, null, null, pandalId, null, autoScroll ? System.currentTimeMillis() : pandalUiState.getAutoScrollTrigger(), null, null, null, false, false, false, null, false, false, null, false, 2096511, null)));
    }

    public final void selectAndFocusPandal(String pandalId) {
        Object next;
        boolean z;
        String pandalId2 = pandalId;
        Intrinsics.checkNotNullParameter(pandalId2, "pandalId");
        Iterator<T> it = PandalRepository.INSTANCE.getAllZones().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Iterable pandals = ((ZoneSection) next).getPandals();
            z = false;
            if (!(pandals instanceof Collection) || !((Collection) pandals).isEmpty()) {
                Iterator it2 = pandals.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((PandalItem) it2.next()).getId(), pandalId2)) {
                        z = true;
                        break;
                    }
                }
            }
        } while (!z);
        ZoneSection targetZone = (ZoneSection) next;
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        while (true) {
            PandalUiState value = mutableStateFlow.getValue();
            PandalUiState pandalUiState = value;
            Set mutableSet = CollectionsKt.toMutableSet(pandalUiState.getExpandedZoneIds());
            if (targetZone != null) {
                mutableSet.add(targetZone.getId());
            }
            MutableStateFlow<PandalUiState> mutableStateFlow2 = mutableStateFlow;
            ZoneSection targetZone2 = targetZone;
            if (mutableStateFlow2.compareAndSet(value, PandalUiState.copy$default(pandalUiState, null, null, null, false, null, null, null, pandalId2, targetZone != null ? targetZone.getId() : null, System.currentTimeMillis(), mutableSet, null, null, false, false, false, null, false, false, null, false, 2095231, null))) {
                return;
            }
            pandalId2 = pandalId;
            mutableStateFlow = mutableStateFlow2;
            targetZone = targetZone2;
        }
    }

    public final void toggleMetroPartExpansion(int partNumber) {
        PandalUiState value;
        PandalUiState pandalUiState;
        Set mutableSet;
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            pandalUiState = value;
            mutableSet = CollectionsKt.toMutableSet(pandalUiState.getExpandedMetroPartIds());
            if (mutableSet.contains(Integer.valueOf(partNumber))) {
                mutableSet.remove(Integer.valueOf(partNumber));
            } else {
                mutableSet.add(Integer.valueOf(partNumber));
            }
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(pandalUiState, null, null, null, false, null, null, null, null, null, 0L, null, mutableSet, null, false, false, false, null, false, false, null, false, 2095103, null)));
    }

    public final void toggleTrainRouteExpansion(int routeNumber) {
        PandalUiState value;
        PandalUiState pandalUiState;
        Set mutableSet;
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            pandalUiState = value;
            mutableSet = CollectionsKt.toMutableSet(pandalUiState.getExpandedTrainRouteIds());
            if (mutableSet.contains(Integer.valueOf(routeNumber))) {
                mutableSet.remove(Integer.valueOf(routeNumber));
            } else {
                mutableSet.add(Integer.valueOf(routeNumber));
            }
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(pandalUiState, null, null, null, false, null, null, null, null, null, 0L, null, null, mutableSet, false, false, false, null, false, false, null, false, 2093055, null)));
    }

    public final void toggleExpandAllZones() {
        PandalUiState value;
        PandalUiState pandalUiState;
        boolean z;
        Set set;
        Set set2;
        Collection arrayList;
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            pandalUiState = value;
            z = !pandalUiState.isAllExpanded();
            Iterable iterablePlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) PandalRepository.INSTANCE.getNorthKolkataZones(), (Iterable) PandalRepository.INSTANCE.getSouthKolkataZones()), (Iterable) PandalRepository.INSTANCE.getBonediBariZones()), (Iterable) CollectionsKt.listOf(PandalRepository.INSTANCE.getKalyaniZone()));
            Collection arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterablePlus, 10));
            Iterator it = iterablePlus.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ZoneSection) it.next()).getId());
            }
            set = CollectionsKt.toSet((List) arrayList2);
            Iterable metroParts = PandalRepository.INSTANCE.getMetroParts();
            Collection arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(metroParts, 10));
            Iterator it2 = metroParts.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Integer.valueOf(((MetroPartData) it2.next()).getPartNumber()));
            }
            set2 = CollectionsKt.toSet((List) arrayList3);
            Iterable localTrainRoutes = PandalRepository.INSTANCE.getLocalTrainRoutes();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(localTrainRoutes, 10));
            Iterator it3 = localTrainRoutes.iterator();
            while (it3.hasNext()) {
                arrayList.add(Integer.valueOf(((LocalTrainRouteData) it3.next()).getRouteNumber()));
            }
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(pandalUiState, null, null, null, false, null, null, null, null, null, 0L, z ? set : SetsKt.emptySet(), z ? set2 : SetsKt.emptySet(), z ? CollectionsKt.toSet((List) arrayList) : SetsKt.emptySet(), z, false, false, null, false, false, null, false, 2081791, null)));
    }

    public final void setShowAboutDialog(boolean show) {
        PandalUiState value;
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, null, null, null, null, 0L, null, null, null, false, show, false, null, false, false, null, false, 2080767, null)));
    }

    public static /* synthetic */ void openGoogleMap$default(PandalViewModel pandalViewModel, PandalItem pandalItem, int i, Object obj) {
        if ((i & 1) != 0) {
            pandalItem = null;
        }
        pandalViewModel.openGoogleMap(pandalItem);
    }

    public final void openGoogleMap(PandalItem pandal) {
        PandalUiState value;
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, null, null, null, null, 0L, null, null, null, false, false, true, pandal, false, false, null, false, 1998847, null)));
    }

    public final void closeGoogleMap() {
        PandalUiState value;
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 1998847, null)));
    }

    public final void setShowLocationRationale(boolean show) {
        PandalUiState value;
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, show, false, null, false, 1966079, null)));
    }

    public final void onLocationRationaleProceeded() {
        PandalUiState value;
        this.prefs.setPromptedLocationPermission(true);
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 1966079, null)));
    }

    public final void onLocationRationaleDismissed() {
        PandalUiState value;
        this.prefs.setPromptedLocationPermission(true);
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 1966079, null)));
    }

    public final boolean hasPromptedLocationPermission() {
        return this.prefs.hasPromptedLocationPermission();
    }

    public final void clearVisited() {
        PandalUiState value;
        this.prefs.clearAllChecklist();
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, SetsKt.emptySet(), null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 2097135, null)));
    }

    public final void clearItinerary() {
        PandalUiState value;
        this.prefs.clearItinerary();
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, SetsKt.emptySet(), null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 2097119, null)));
    }

    public static /* synthetic */ void openSettings$default(PandalViewModel pandalViewModel, SettingsSubPage settingsSubPage, int i, Object obj) {
        if ((i & 1) != 0) {
            settingsSubPage = SettingsSubPage.MAIN;
        }
        pandalViewModel.openSettings(settingsSubPage);
    }

    public final void openSettings(SettingsSubPage initialPage) {
        Intrinsics.checkNotNullParameter(initialPage, "initialPage");
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        while (true) {
            PandalUiState value = mutableStateFlow.getValue();
            MutableStateFlow<PandalUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, true, initialPage, false, 1310719, null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void closeSettings() {
        PandalUiState value;
        MutableStateFlow<PandalUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PandalUiState.copy$default(value, null, null, null, false, null, null, null, null, null, 0L, null, null, null, false, false, false, null, false, false, null, false, 1835007, null)));
    }
}
