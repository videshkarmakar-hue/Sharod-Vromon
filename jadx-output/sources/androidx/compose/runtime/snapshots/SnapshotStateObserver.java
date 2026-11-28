package androidx.compose.runtime.snapshots;

import androidx.autofill.HintConstants;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectIntMap;
import androidx.collection.ScatterMap;
import androidx.collection.ScatterSet;
import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import androidx.compose.runtime.ActualJvm_jvmKt;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DerivedState;
import androidx.compose.runtime.DerivedStateObserver;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.exifinterface.media.ExifInterface;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: SnapshotStateObserver.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0001\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u00017B.\u0012'\u0010\u0002\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\tJ\u0016\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0002J\u0006\u0010\u001f\u001a\u00020\u0005J\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0001J)\u0010!\u001a\u00020\u00052!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00150\u0003J\b\u0010#\u001a\u00020\u0015H\u0002J&\u0010$\u001a\u00020\u0011\"\b\b\u0000\u0010%*\u00020\u00012\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H%\u0012\u0004\u0012\u00020\u00050\u0003H\u0002J\u001d\u0010'\u001a\u00020\u00052\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u0003H\u0082\bJ\u001e\u0010)\u001a\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010+\u001a\u00020\rH\u0007J?\u0010,\u001a\u00020\u0005\"\b\b\u0000\u0010%*\u00020\u00012\u0006\u0010 \u001a\u0002H%2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u0002H%\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0002J\u001d\u00100\u001a\u00020\u00052\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0003H\u0082\bJ\b\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020\u0005H\u0002J\u0006\u00104\u001a\u00020\u0005J\u0006\u00105\u001a\u00020\u0005J\u0016\u00106\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007R&\u0010\n\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0002\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0018\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "", "onChangedExecutor", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "callback", "(Lkotlin/jvm/functions/Function1;)V", "applyObserver", "Lkotlin/Function2;", "", "Landroidx/compose/runtime/snapshots/Snapshot;", "applyUnsubscribe", "Landroidx/compose/runtime/snapshots/ObserverHandle;", "currentMap", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap;", "currentMapThreadId", "", "isPaused", "", "observedScopeMaps", "Landroidx/compose/runtime/collection/MutableVector;", "pendingChanges", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/AtomicReference;", "readObserver", "sendingNotifications", "addChanges", "set", "clear", "scope", "clearIf", "predicate", "drainChanges", "ensureMap", ExifInterface.GPS_DIRECTION_TRUE, "onChanged", "forEachScopeMap", "block", "notifyChanges", "changes", "snapshot", "observeReads", "onValueChangedForScope", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "removeChanges", "removeScopeMapIf", "report", "", "sendNotifications", "start", "stop", "withNoObservations", "ObservedScopeMap", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapshotStateObserver {
    public static final int $stable = 8;
    private ObserverHandle applyUnsubscribe;
    private ObservedScopeMap currentMap;
    private boolean isPaused;
    private final Function1<Function0<Unit>, Unit> onChangedExecutor;
    private boolean sendingNotifications;
    private final AtomicReference<Object> pendingChanges = new AtomicReference<>(null);
    private final Function2<Set<? extends Object>, Snapshot, Unit> applyObserver = new Function2<Set<? extends Object>, Snapshot, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$applyObserver$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends Object> set, Snapshot snapshot) {
            invoke2(set, snapshot);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Set<? extends Object> set, Snapshot snapshot) {
            this.this$0.addChanges(set);
            if (this.this$0.drainChanges()) {
                this.this$0.sendNotifications();
            }
        }
    };
    private final Function1<Object, Unit> readObserver = new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$readObserver$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object p1) {
            invoke2(p1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object state) {
            if (!this.this$0.isPaused) {
                Object lock$iv = this.this$0.observedScopeMaps;
                SnapshotStateObserver snapshotStateObserver = this.this$0;
                synchronized (lock$iv) {
                    SnapshotStateObserver.ObservedScopeMap observedScopeMap = snapshotStateObserver.currentMap;
                    Intrinsics.checkNotNull(observedScopeMap);
                    observedScopeMap.recordRead(state);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    };
    private final MutableVector<ObservedScopeMap> observedScopeMaps = new MutableVector<>(new ObservedScopeMap[16], 0);
    private long currentMapThreadId = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public SnapshotStateObserver(Function1<? super Function0<Unit>, Unit> function1) {
        this.onChangedExecutor = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean drainChanges() {
        boolean z;
        Object lock$iv = this.observedScopeMaps;
        synchronized (lock$iv) {
            z = this.sendingNotifications;
        }
        if (z) {
            return false;
        }
        boolean hasValues = false;
        while (true) {
            Set<? extends Object> setRemoveChanges = removeChanges();
            if (setRemoveChanges == null) {
                return hasValues;
            }
            Object lock$iv$iv = this.observedScopeMaps;
            synchronized (lock$iv$iv) {
                MutableVector<ObservedScopeMap> mutableVector = this.observedScopeMaps;
                int size$iv$iv = mutableVector.getSize();
                if (size$iv$iv > 0) {
                    int i$iv$iv = 0;
                    Object[] content$iv$iv = mutableVector.getContent();
                    do {
                        ObservedScopeMap scopeMap = (ObservedScopeMap) content$iv$iv[i$iv$iv];
                        hasValues = scopeMap.recordInvalidation(setRemoveChanges) || hasValues;
                        i$iv$iv++;
                    } while (i$iv$iv < size$iv$iv);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendNotifications() {
        this.onChangedExecutor.invoke(new Function0<Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver.sendNotifications.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                do {
                    Object lock$iv = SnapshotStateObserver.this.observedScopeMaps;
                    SnapshotStateObserver snapshotStateObserver = SnapshotStateObserver.this;
                    synchronized (lock$iv) {
                        if (!snapshotStateObserver.sendingNotifications) {
                            snapshotStateObserver.sendingNotifications = true;
                            try {
                                MutableVector this_$iv = snapshotStateObserver.observedScopeMaps;
                                int size$iv = this_$iv.getSize();
                                if (size$iv > 0) {
                                    int i$iv = 0;
                                    Object[] content$iv = this_$iv.getContent();
                                    do {
                                        ObservedScopeMap scopeMap = (ObservedScopeMap) content$iv[i$iv];
                                        scopeMap.notifyInvalidatedScopes();
                                        i$iv++;
                                    } while (i$iv < size$iv);
                                }
                                snapshotStateObserver.sendingNotifications = false;
                            } catch (Throwable th) {
                                snapshotStateObserver.sendingNotifications = false;
                                throw th;
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } while (SnapshotStateObserver.this.drainChanges());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void addChanges(Set<? extends Object> set) {
        Object old;
        Collection collectionPlus;
        do {
            old = this.pendingChanges.get();
            if (old == null) {
                collectionPlus = set;
            } else if (old instanceof Set) {
                collectionPlus = CollectionsKt.listOf((Object[]) new Set[]{old, set});
            } else {
                if (!(old instanceof List)) {
                    report();
                    throw new KotlinNothingValueException();
                }
                collectionPlus = CollectionsKt.plus((Collection) old, (Iterable) CollectionsKt.listOf(set));
            }
        } while (!MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.pendingChanges, old, collectionPlus));
    }

    private final Set<Object> removeChanges() {
        Object old;
        Set<Object> set;
        Object obj;
        do {
            old = this.pendingChanges.get();
            Object objSubList = null;
            if (old == null) {
                return null;
            }
            if (old instanceof Set) {
                set = (Set) old;
                obj = null;
            } else if (old instanceof List) {
                set = (Set) ((List) old).get(0);
                if (((List) old).size() == 2) {
                    objSubList = ((List) old).get(1);
                } else if (((List) old).size() > 2) {
                    objSubList = ((List) old).subList(1, ((List) old).size());
                }
                obj = objSubList;
            } else {
                report();
                throw new KotlinNothingValueException();
            }
        } while (!MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.pendingChanges, old, obj));
        return set;
    }

    private final Void report() {
        ComposerKt.composeRuntimeError("Unexpected notification");
        throw new KotlinNothingValueException();
    }

    private final void forEachScopeMap(Function1<? super ObservedScopeMap, Unit> block) {
        Object lock$iv = this.observedScopeMaps;
        synchronized (lock$iv) {
            MutableVector<ObservedScopeMap> mutableVector = this.observedScopeMaps;
            int size$iv = mutableVector.getSize();
            if (size$iv > 0) {
                int i$iv = 0;
                Object[] content$iv = mutableVector.getContent();
                do {
                    block.invoke(content$iv[i$iv]);
                    i$iv++;
                } while (i$iv < size$iv);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void removeScopeMapIf(Function1<? super ObservedScopeMap, Boolean> block) {
        Object lock$iv = this.observedScopeMaps;
        synchronized (lock$iv) {
            MutableVector<ObservedScopeMap> mutableVector = this.observedScopeMaps;
            int gap$iv = 0;
            int size$iv = mutableVector.getSize();
            for (int i$iv = 0; i$iv < size$iv; i$iv++) {
                if (block.invoke(mutableVector.getContent()[i$iv]).booleanValue()) {
                    gap$iv++;
                } else if (gap$iv > 0) {
                    mutableVector.getContent()[i$iv - gap$iv] = mutableVector.getContent()[i$iv];
                }
            }
            ArraysKt.fill(mutableVector.getContent(), (Object) null, size$iv - gap$iv, size$iv);
            mutableVector.setSize(size$iv - gap$iv);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final <T> void observeReads(T scope, Function1<? super T, Unit> onValueChangedForScope, Function0<Unit> block) {
        ObservedScopeMap scopeMap;
        Object lock$iv = this.observedScopeMaps;
        synchronized (lock$iv) {
            scopeMap = ensureMap(onValueChangedForScope);
        }
        boolean oldPaused = this.isPaused;
        ObservedScopeMap oldMap = this.currentMap;
        long oldThreadId = this.currentMapThreadId;
        if (oldThreadId != -1) {
            boolean value$iv = oldThreadId == ActualJvm_jvmKt.currentThreadId();
            if (!value$iv) {
                PreconditionsKt.throwIllegalArgumentException("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + oldThreadId + "), currentThread={id=" + ActualJvm_jvmKt.currentThreadId() + ", name=" + ActualJvm_jvmKt.currentThreadName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            }
        }
        try {
            this.isPaused = false;
            this.currentMap = scopeMap;
            this.currentMapThreadId = ActualJvm_jvmKt.currentThreadId();
            scopeMap.observe(scope, this.readObserver, block);
        } finally {
            this.currentMap = oldMap;
            this.isPaused = oldPaused;
            this.currentMapThreadId = oldThreadId;
        }
    }

    @Deprecated(message = "Replace with Snapshot.withoutReadObservation()", replaceWith = @ReplaceWith(expression = "Snapshot.withoutReadObservation(block)", imports = {"androidx.compose.runtime.snapshots.Snapshot"}))
    public final void withNoObservations(Function0<Unit> block) {
        boolean oldPaused = this.isPaused;
        this.isPaused = true;
        try {
            block.invoke();
        } finally {
            this.isPaused = oldPaused;
        }
    }

    public final void clear(Object scope) {
        Object lock$iv$iv = this.observedScopeMaps;
        synchronized (lock$iv$iv) {
            MutableVector<ObservedScopeMap> mutableVector = this.observedScopeMaps;
            int gap$iv$iv = 0;
            int size$iv$iv = mutableVector.getSize();
            for (int i$iv$iv = 0; i$iv$iv < size$iv$iv; i$iv$iv++) {
                ObservedScopeMap it = mutableVector.getContent()[i$iv$iv];
                it.clearScopeObservations(scope);
                if (!it.hasScopeObservations()) {
                    gap$iv$iv++;
                } else if (gap$iv$iv > 0) {
                    mutableVector.getContent()[i$iv$iv - gap$iv$iv] = mutableVector.getContent()[i$iv$iv];
                }
            }
            ArraysKt.fill(mutableVector.getContent(), (Object) null, size$iv$iv - gap$iv$iv, size$iv$iv);
            mutableVector.setSize(size$iv$iv - gap$iv$iv);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void clearIf(Function1<Object, Boolean> predicate) {
        Object lock$iv$iv = this.observedScopeMaps;
        synchronized (lock$iv$iv) {
            MutableVector<ObservedScopeMap> mutableVector = this.observedScopeMaps;
            int gap$iv$iv = 0;
            int size$iv$iv = mutableVector.getSize();
            for (int i$iv$iv = 0; i$iv$iv < size$iv$iv; i$iv$iv++) {
                ObservedScopeMap scopeMap = mutableVector.getContent()[i$iv$iv];
                scopeMap.removeScopeIf(predicate);
                if (!scopeMap.hasScopeObservations()) {
                    gap$iv$iv++;
                } else if (gap$iv$iv > 0) {
                    mutableVector.getContent()[i$iv$iv - gap$iv$iv] = mutableVector.getContent()[i$iv$iv];
                }
            }
            ArraysKt.fill(mutableVector.getContent(), (Object) null, size$iv$iv - gap$iv$iv, size$iv$iv);
            mutableVector.setSize(size$iv$iv - gap$iv$iv);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void start() {
        this.applyUnsubscribe = Snapshot.INSTANCE.registerApplyObserver(this.applyObserver);
    }

    public final void stop() {
        ObserverHandle observerHandle = this.applyUnsubscribe;
        if (observerHandle != null) {
            observerHandle.dispose();
        }
    }

    public final void notifyChanges(Set<? extends Object> changes, Snapshot snapshot) {
        this.applyObserver.invoke(changes, snapshot);
    }

    public final void clear() {
        Object lock$iv$iv = this.observedScopeMaps;
        synchronized (lock$iv$iv) {
            MutableVector<ObservedScopeMap> mutableVector = this.observedScopeMaps;
            int size$iv$iv = mutableVector.getSize();
            if (size$iv$iv > 0) {
                int i$iv$iv = 0;
                Object[] content$iv$iv = mutableVector.getContent();
                do {
                    ObservedScopeMap scopeMap = (ObservedScopeMap) content$iv$iv[i$iv$iv];
                    scopeMap.clear();
                    i$iv$iv++;
                } while (i$iv$iv < size$iv$iv);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final <T> ObservedScopeMap ensureMap(Function1<? super T, Unit> onChanged) {
        ObservedScopeMap item$iv;
        MutableVector<ObservedScopeMap> mutableVector = this.observedScopeMaps;
        int size$iv = mutableVector.getSize();
        if (size$iv > 0) {
            int i$iv = 0;
            ObservedScopeMap[] content$iv = mutableVector.getContent();
            while (true) {
                item$iv = content$iv[i$iv];
                if (item$iv.getOnChanged() == onChanged) {
                    break;
                }
                i$iv++;
                if (i$iv >= size$iv) {
                    item$iv = null;
                    break;
                }
            }
        } else {
            item$iv = null;
            break;
        }
        ObservedScopeMap scopeMap = item$iv;
        if (scopeMap == null) {
            Intrinsics.checkNotNull(onChanged, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
            ObservedScopeMap map = new ObservedScopeMap((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onChanged, 1));
            this.observedScopeMaps.add(map);
            return map;
        }
        return scopeMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SnapshotStateObserver.kt */
    @Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\u001f\u001a\u00020\u0004J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0001H\u0002J\u000e\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0001J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u0004J0\u0010&\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00012\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040)J\u0014\u0010*\u001a\u00020$2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010,J\u000e\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0001J.\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00012\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0002J\u0018\u00100\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u0001H\u0002J)\u00101\u001a\u00020\u00042!\u00102\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020$0\u0003J\u0012\u00105\u001a\u00020\u00042\n\u00106\u001a\u0006\u0012\u0002\b\u00030\rR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R6\u0010\u0017\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018j\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap;", "", "onChanged", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;)V", "currentScope", "currentScopeReads", "Landroidx/collection/MutableObjectIntMap;", "currentToken", "", "dependencyToDerivedStates", "Landroidx/compose/runtime/collection/ScopeMap;", "Landroidx/compose/runtime/DerivedState;", "deriveStateScopeCount", "derivedStateObserver", "Landroidx/compose/runtime/DerivedStateObserver;", "getDerivedStateObserver", "()Landroidx/compose/runtime/DerivedStateObserver;", "invalidated", "Landroidx/collection/MutableScatterSet;", "getOnChanged", "()Lkotlin/jvm/functions/Function1;", "recordedDerivedStateValues", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "scopeToValues", "Landroidx/collection/MutableScatterMap;", "statesToReread", "Landroidx/compose/runtime/collection/MutableVector;", "valueToScopes", "clear", "clearObsoleteStateReads", "scope", "clearScopeObservations", "hasScopeObservations", "", "notifyInvalidatedScopes", "observe", "readObserver", "block", "Lkotlin/Function0;", "recordInvalidation", "changes", "", "recordRead", "value", "recordedValues", "removeObservation", "removeScopeIf", "predicate", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "rereadDerivedState", "derivedState", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class ObservedScopeMap {
        private Object currentScope;
        private MutableObjectIntMap<Object> currentScopeReads;
        private int deriveStateScopeCount;
        private final MutableScatterSet<Object> invalidated;
        private final Function1<Object, Unit> onChanged;
        private final MutableScatterMap<Object, MutableObjectIntMap<Object>> scopeToValues;
        private int currentToken = -1;
        private final ScopeMap<Object, Object> valueToScopes = new ScopeMap<>();
        private final MutableVector<DerivedState<?>> statesToReread = new MutableVector<>(new DerivedState[16], 0);
        private final DerivedStateObserver derivedStateObserver = new DerivedStateObserver() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1
            @Override // androidx.compose.runtime.DerivedStateObserver
            public void start(DerivedState<?> derivedState) {
                this.this$0.deriveStateScopeCount++;
            }

            @Override // androidx.compose.runtime.DerivedStateObserver
            public void done(DerivedState<?> derivedState) {
                this.this$0.deriveStateScopeCount--;
            }
        };
        private final ScopeMap<Object, DerivedState<?>> dependencyToDerivedStates = new ScopeMap<>();
        private final HashMap<DerivedState<?>, Object> recordedDerivedStateValues = new HashMap<>();

        public ObservedScopeMap(Function1<Object, Unit> function1) {
            this.onChanged = function1;
            int i = 0;
            int i2 = 1;
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.scopeToValues = new MutableScatterMap<>(i, i2, defaultConstructorMarker);
            this.invalidated = new MutableScatterSet<>(i, i2, defaultConstructorMarker);
        }

        public final Function1<Object, Unit> getOnChanged() {
            return this.onChanged;
        }

        public final DerivedStateObserver getDerivedStateObserver() {
            return this.derivedStateObserver;
        }

        public final void recordRead(Object value) {
            Object scope = this.currentScope;
            Intrinsics.checkNotNull(scope);
            int i = this.currentToken;
            MutableObjectIntMap<Object> mutableObjectIntMap = this.currentScopeReads;
            if (mutableObjectIntMap == null) {
                mutableObjectIntMap = new MutableObjectIntMap<>(0, 1, null);
                this.currentScopeReads = mutableObjectIntMap;
                this.scopeToValues.set(scope, mutableObjectIntMap);
                Unit unit = Unit.INSTANCE;
            }
            recordRead(value, i, scope, mutableObjectIntMap);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00bf A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x00c1 A[LOOP:0: B:10:0x0043->B:28:0x00c1, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:42:0x00dd A[EDGE_INSN: B:42:0x00dd->B:33:0x00dd BREAK  A[LOOP:0: B:10:0x0043->B:28:0x00c1], SYNTHETIC] */
        private final void recordRead(Object value, int currentToken, Object currentScope, MutableObjectIntMap<Object> recordedValues) {
            int i;
            if (this.deriveStateScopeCount > 0) {
                return;
            }
            int previousToken = recordedValues.put(value, currentToken, -1);
            if (!(value instanceof DerivedState) || previousToken == currentToken) {
                i = 2;
            } else {
                DerivedState.Record record = ((DerivedState) value).getCurrentRecord();
                this.recordedDerivedStateValues.put(value, record.getCurrentValue());
                ObjectIntMap<StateObject> dependencies = record.getDependencies();
                ScopeMap<Object, DerivedState<?>> scopeMap = this.dependencyToDerivedStates;
                scopeMap.removeScope(value);
                ObjectIntMap<StateObject> objectIntMap = dependencies;
                int $i$f$forEachKey = 0;
                Object[] k$iv = objectIntMap.keys;
                ObjectIntMap<StateObject> objectIntMap2 = objectIntMap;
                long[] m$iv$iv = objectIntMap2.metadata;
                i = 2;
                int lastIndex$iv$iv = m$iv$iv.length - 2;
                int i$iv$iv = 0;
                if (0 <= lastIndex$iv$iv) {
                    while (true) {
                        long slot$iv$iv = m$iv$iv[i$iv$iv];
                        ObjectIntMap<StateObject> objectIntMap3 = objectIntMap;
                        int $i$f$forEachKey2 = $i$f$forEachKey;
                        Object[] k$iv2 = k$iv;
                        ObjectIntMap<StateObject> objectIntMap4 = objectIntMap2;
                        long $this$maskEmptyOrDeleted$iv$iv$iv = ((~slot$iv$iv) << 7) & slot$iv$iv & (-9187201950435737472L);
                        if ($this$maskEmptyOrDeleted$iv$iv$iv == -9187201950435737472L) {
                            if (i$iv$iv != lastIndex$iv$iv) {
                                break;
                                break;
                            }
                            i$iv$iv++;
                            k$iv = k$iv2;
                            objectIntMap2 = objectIntMap4;
                            objectIntMap = objectIntMap3;
                            $i$f$forEachKey = $i$f$forEachKey2;
                        } else {
                            int i2 = 8;
                            int bitCount$iv$iv = 8 - ((~(i$iv$iv - lastIndex$iv$iv)) >>> 31);
                            int j$iv$iv = 0;
                            while (j$iv$iv < bitCount$iv$iv) {
                                long value$iv$iv$iv = slot$iv$iv & 255;
                                if (value$iv$iv$iv < 128) {
                                    int index$iv$iv = (i$iv$iv << 3) + j$iv$iv;
                                    StateObject dependency = (StateObject) k$iv2[index$iv$iv];
                                    if (dependency instanceof StateObjectImpl) {
                                        ReaderKind.Companion companion = ReaderKind.INSTANCE;
                                        ((StateObjectImpl) dependency).m3763recordReadInh_f27i8$runtime_release(ReaderKind.m3750constructorimpl(2));
                                    }
                                    scopeMap.add(dependency, value);
                                }
                                slot$iv$iv >>= i2;
                                j$iv$iv++;
                                i2 = i2;
                            }
                            if (bitCount$iv$iv != i2) {
                                break;
                            }
                            if (i$iv$iv != lastIndex$iv$iv) {
                                break;
                            }
                            i$iv$iv++;
                            k$iv = k$iv2;
                            objectIntMap2 = objectIntMap4;
                            objectIntMap = objectIntMap3;
                            $i$f$forEachKey = $i$f$forEachKey2;
                        }
                    }
                }
            }
            if (previousToken == -1) {
                if (value instanceof StateObjectImpl) {
                    ReaderKind.Companion companion2 = ReaderKind.INSTANCE;
                    ((StateObjectImpl) value).m3763recordReadInh_f27i8$runtime_release(ReaderKind.m3750constructorimpl(i));
                }
                this.valueToScopes.add(value, currentScope);
            }
        }

        public final void observe(Object scope, Function1<Object, Unit> readObserver, Function0<Unit> block) {
            Object previousScope = this.currentScope;
            MutableObjectIntMap<Object> mutableObjectIntMap = this.currentScopeReads;
            int previousToken = this.currentToken;
            this.currentScope = scope;
            this.currentScopeReads = this.scopeToValues.get(scope);
            if (this.currentToken == -1) {
                this.currentToken = SnapshotKt.currentSnapshot().getId();
            }
            DerivedStateObserver observer$iv = this.derivedStateObserver;
            MutableVector<DerivedStateObserver> mutableVectorDerivedStateObservers = SnapshotStateKt.derivedStateObservers();
            try {
                mutableVectorDerivedStateObservers.add(observer$iv);
                Snapshot.INSTANCE.observe(readObserver, null, block);
                mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.getSize() - 1);
                Object obj = this.currentScope;
                Intrinsics.checkNotNull(obj);
                clearObsoleteStateReads(obj);
                this.currentScope = previousScope;
                this.currentScopeReads = mutableObjectIntMap;
                this.currentToken = previousToken;
            } catch (Throwable th) {
                mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.getSize() - 1);
                throw th;
            }
        }

        private final void clearObsoleteStateReads(Object scope) {
            int currentToken;
            int $i$f$removeIf;
            int $i$f$removeIf2;
            int i;
            int currentToken2 = this.currentToken;
            MutableObjectIntMap<Object> mutableObjectIntMap = this.currentScopeReads;
            if (mutableObjectIntMap == null) {
                return;
            }
            int $i$f$removeIf3 = 0;
            MutableObjectIntMap<Object> this_$iv$iv = mutableObjectIntMap;
            long[] m$iv$iv = this_$iv$iv.metadata;
            int lastIndex$iv$iv = m$iv$iv.length - 2;
            int i$iv$iv = 0;
            if (0 > lastIndex$iv$iv) {
                return;
            }
            while (true) {
                long slot$iv$iv = m$iv$iv[i$iv$iv];
                long $this$maskEmptyOrDeleted$iv$iv$iv = ((~slot$iv$iv) << 7) & slot$iv$iv & (-9187201950435737472L);
                if ($this$maskEmptyOrDeleted$iv$iv$iv == -9187201950435737472L) {
                    currentToken = currentToken2;
                    $i$f$removeIf = $i$f$removeIf3;
                } else {
                    int i2 = 8;
                    int bitCount$iv$iv = 8 - ((~(i$iv$iv - lastIndex$iv$iv)) >>> 31);
                    int j$iv$iv = 0;
                    while (j$iv$iv < bitCount$iv$iv) {
                        long value$iv$iv$iv = 255 & slot$iv$iv;
                        if (!(value$iv$iv$iv < 128)) {
                            currentToken2 = currentToken2;
                            $i$f$removeIf2 = $i$f$removeIf3;
                            i = i2;
                        } else {
                            int index$iv$iv = (i$iv$iv << 3) + j$iv$iv;
                            i = i2;
                            Object value = mutableObjectIntMap.keys[index$iv$iv];
                            $i$f$removeIf2 = $i$f$removeIf3;
                            int token = mutableObjectIntMap.values[index$iv$iv];
                            boolean z = token != currentToken2;
                            boolean willRemove = z;
                            if (willRemove) {
                                removeObservation(scope, value);
                            }
                            if (z) {
                                mutableObjectIntMap.removeValueAt(index$iv$iv);
                            }
                        }
                        slot$iv$iv >>= i;
                        j$iv$iv++;
                        i2 = i;
                        $i$f$removeIf3 = $i$f$removeIf2;
                        currentToken2 = currentToken2;
                    }
                    currentToken = currentToken2;
                    $i$f$removeIf = $i$f$removeIf3;
                    if (bitCount$iv$iv != i2) {
                        return;
                    }
                }
                if (i$iv$iv == lastIndex$iv$iv) {
                    return;
                }
                i$iv$iv++;
                $i$f$removeIf3 = $i$f$removeIf;
                currentToken2 = currentToken;
            }
        }

        public final void clearScopeObservations(Object scope) {
            MutableObjectIntMap recordedValues = this.scopeToValues.remove(scope);
            if (recordedValues == null) {
                return;
            }
            MutableObjectIntMap this_$iv = recordedValues;
            Object[] k$iv = this_$iv.keys;
            int[] v$iv = this_$iv.values;
            long[] m$iv$iv = this_$iv.metadata;
            int lastIndex$iv$iv = m$iv$iv.length - 2;
            int i$iv$iv = 0;
            if (0 > lastIndex$iv$iv) {
                return;
            }
            while (true) {
                long slot$iv$iv = m$iv$iv[i$iv$iv];
                MutableObjectIntMap recordedValues2 = recordedValues;
                ObjectIntMap this_$iv2 = this_$iv;
                if ((((~slot$iv$iv) << 7) & slot$iv$iv & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i = 8;
                    int bitCount$iv$iv = 8 - ((~(i$iv$iv - lastIndex$iv$iv)) >>> 31);
                    int j$iv$iv = 0;
                    while (j$iv$iv < bitCount$iv$iv) {
                        long value$iv$iv$iv = 255 & slot$iv$iv;
                        if (value$iv$iv$iv < 128) {
                            int index$iv$iv = (i$iv$iv << 3) + j$iv$iv;
                            Object value = k$iv[index$iv$iv];
                            int i2 = v$iv[index$iv$iv];
                            removeObservation(scope, value);
                        }
                        slot$iv$iv >>= i;
                        j$iv$iv++;
                        i = i;
                    }
                    if (bitCount$iv$iv != i) {
                        return;
                    }
                }
                if (i$iv$iv == lastIndex$iv$iv) {
                    return;
                }
                i$iv$iv++;
                recordedValues = recordedValues2;
                this_$iv = this_$iv2;
            }
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00e7 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:32:0x00e9 A[LOOP:2: B:17:0x0094->B:32:0x00e9, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:61:0x0106 A[EDGE_INSN: B:61:0x0106->B:37:0x0106 BREAK  A[LOOP:2: B:17:0x0094->B:32:0x00e9], SYNTHETIC] */
        public final void removeScopeIf(Function1<Object, Boolean> predicate) {
            int $i$f$removeIf;
            ScatterMap this_$iv$iv;
            int $i$f$forEachIndexed;
            long[] m$iv$iv;
            int $i$f$removeIf2;
            ScatterMap this_$iv$iv2;
            int $i$f$forEachIndexed2;
            long[] m$iv$iv2;
            long $this$maskEmptyOrDeleted$iv$iv$iv;
            char c;
            MutableScatterMap<Object, MutableObjectIntMap<Object>> mutableScatterMap = this.scopeToValues;
            int $i$f$removeIf3 = 0;
            MutableScatterMap<Object, MutableObjectIntMap<Object>> this_$iv$iv3 = mutableScatterMap;
            int $i$f$forEachIndexed3 = 0;
            long[] m$iv$iv3 = this_$iv$iv3.metadata;
            int lastIndex$iv$iv = m$iv$iv3.length - 2;
            int i$iv$iv = 0;
            if (0 > lastIndex$iv$iv) {
                return;
            }
            while (true) {
                long slot$iv$iv = m$iv$iv3[i$iv$iv];
                char c2 = 7;
                long $this$maskEmptyOrDeleted$iv$iv$iv2 = ((~slot$iv$iv) << 7) & slot$iv$iv & (-9187201950435737472L);
                if ($this$maskEmptyOrDeleted$iv$iv$iv2 != -9187201950435737472L) {
                    int i = 8;
                    int bitCount$iv$iv = 8 - ((~(i$iv$iv - lastIndex$iv$iv)) >>> 31);
                    int j$iv$iv = 0;
                    while (j$iv$iv < bitCount$iv$iv) {
                        long value$iv$iv$iv = slot$iv$iv & 255;
                        if (!(value$iv$iv$iv < 128)) {
                            $i$f$removeIf2 = $i$f$removeIf3;
                            this_$iv$iv2 = this_$iv$iv3;
                            $i$f$forEachIndexed2 = $i$f$forEachIndexed3;
                            m$iv$iv2 = m$iv$iv3;
                            $this$maskEmptyOrDeleted$iv$iv$iv = slot$iv$iv;
                            c = c2;
                        } else {
                            int index$iv$iv = (i$iv$iv << 3) + j$iv$iv;
                            Object scope = mutableScatterMap.keys[index$iv$iv];
                            ObjectIntMap valueSet = (MutableObjectIntMap) mutableScatterMap.values[index$iv$iv];
                            c = c2;
                            Boolean boolInvoke = predicate.invoke(scope);
                            boolean willRemove = boolInvoke.booleanValue();
                            if (!willRemove) {
                                $i$f$removeIf2 = $i$f$removeIf3;
                                this_$iv$iv2 = this_$iv$iv3;
                                $i$f$forEachIndexed2 = $i$f$forEachIndexed3;
                                m$iv$iv2 = m$iv$iv3;
                                $this$maskEmptyOrDeleted$iv$iv$iv = slot$iv$iv;
                            } else {
                                int i2 = i;
                                ObjectIntMap this_$iv = valueSet;
                                $i$f$removeIf2 = $i$f$removeIf3;
                                Object[] k$iv = this_$iv.keys;
                                int[] v$iv = this_$iv.values;
                                this_$iv$iv2 = this_$iv$iv3;
                                long[] m$iv$iv4 = this_$iv.metadata;
                                int lastIndex$iv$iv2 = m$iv$iv4.length - 2;
                                int i$iv$iv2 = 0;
                                if (0 <= lastIndex$iv$iv2) {
                                    while (true) {
                                        long slot$iv$iv2 = m$iv$iv4[i$iv$iv2];
                                        $i$f$forEachIndexed2 = $i$f$forEachIndexed3;
                                        m$iv$iv2 = m$iv$iv3;
                                        $this$maskEmptyOrDeleted$iv$iv$iv = slot$iv$iv;
                                        long $this$maskEmptyOrDeleted$iv$iv$iv3 = ((~slot$iv$iv2) << c) & slot$iv$iv2 & (-9187201950435737472L);
                                        if ($this$maskEmptyOrDeleted$iv$iv$iv3 == -9187201950435737472L) {
                                            if (i$iv$iv2 != lastIndex$iv$iv2) {
                                                break;
                                                break;
                                            }
                                            i$iv$iv2++;
                                            slot$iv$iv = $this$maskEmptyOrDeleted$iv$iv$iv;
                                            $i$f$forEachIndexed3 = $i$f$forEachIndexed2;
                                            m$iv$iv3 = m$iv$iv2;
                                            i2 = 8;
                                        } else {
                                            int bitCount$iv$iv2 = 8 - ((~(i$iv$iv2 - lastIndex$iv$iv2)) >>> 31);
                                            for (int j$iv$iv2 = 0; j$iv$iv2 < bitCount$iv$iv2; j$iv$iv2++) {
                                                long value$iv$iv$iv2 = slot$iv$iv2 & 255;
                                                if (value$iv$iv$iv2 < 128) {
                                                    int index$iv$iv2 = (i$iv$iv2 << 3) + j$iv$iv2;
                                                    Object value = k$iv[index$iv$iv2];
                                                    int i3 = v$iv[index$iv$iv2];
                                                    removeObservation(scope, value);
                                                }
                                                slot$iv$iv2 >>= i2;
                                            }
                                            int j$iv$iv3 = i2;
                                            if (bitCount$iv$iv2 != j$iv$iv3) {
                                                break;
                                            }
                                            if (i$iv$iv2 != lastIndex$iv$iv2) {
                                                break;
                                            }
                                            i$iv$iv2++;
                                            slot$iv$iv = $this$maskEmptyOrDeleted$iv$iv$iv;
                                            $i$f$forEachIndexed3 = $i$f$forEachIndexed2;
                                            m$iv$iv3 = m$iv$iv2;
                                            i2 = 8;
                                        }
                                    }
                                } else {
                                    $i$f$forEachIndexed2 = $i$f$forEachIndexed3;
                                    m$iv$iv2 = m$iv$iv3;
                                    $this$maskEmptyOrDeleted$iv$iv$iv = slot$iv$iv;
                                }
                            }
                            if (boolInvoke.booleanValue()) {
                                mutableScatterMap.removeValueAt(index$iv$iv);
                            }
                        }
                        slot$iv$iv = $this$maskEmptyOrDeleted$iv$iv$iv >> 8;
                        j$iv$iv++;
                        i = 8;
                        c2 = c;
                        $i$f$removeIf3 = $i$f$removeIf2;
                        this_$iv$iv3 = this_$iv$iv2;
                        $i$f$forEachIndexed3 = $i$f$forEachIndexed2;
                        m$iv$iv3 = m$iv$iv2;
                    }
                    $i$f$removeIf = $i$f$removeIf3;
                    this_$iv$iv = this_$iv$iv3;
                    $i$f$forEachIndexed = $i$f$forEachIndexed3;
                    m$iv$iv = m$iv$iv3;
                    if (bitCount$iv$iv != i) {
                        return;
                    }
                } else {
                    $i$f$removeIf = $i$f$removeIf3;
                    this_$iv$iv = this_$iv$iv3;
                    $i$f$forEachIndexed = $i$f$forEachIndexed3;
                    m$iv$iv = m$iv$iv3;
                }
                if (i$iv$iv == lastIndex$iv$iv) {
                    return;
                }
                i$iv$iv++;
                $i$f$removeIf3 = $i$f$removeIf;
                this_$iv$iv3 = this_$iv$iv;
                $i$f$forEachIndexed3 = $i$f$forEachIndexed;
                m$iv$iv3 = m$iv$iv;
            }
        }

        public final boolean hasScopeObservations() {
            return this.scopeToValues.isNotEmpty();
        }

        private final void removeObservation(Object scope, Object value) {
            this.valueToScopes.remove(value, scope);
            if ((value instanceof DerivedState) && !this.valueToScopes.contains(value)) {
                this.dependencyToDerivedStates.removeScope(value);
                this.recordedDerivedStateValues.remove(value);
            }
        }

        public final void clear() {
            this.valueToScopes.clear();
            this.scopeToValues.clear();
            this.dependencyToDerivedStates.clear();
            this.recordedDerivedStateValues.clear();
        }

        /* JADX WARN: Code duplicated, block: B:109:0x0349 A[DONT_INVERT, PHI: r34
  0x0349: PHI (r34v16 'hasValues' boolean) = (r34v15 'hasValues' boolean), (r34v17 'hasValues' boolean) binds: [B:96:0x030a, B:108:0x0347] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:110:0x034b A[LOOP:8: B:95:0x02f2->B:110:0x034b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:173:0x053c  */
        /* JADX WARN: Code duplicated, block: B:175:0x0542  */
        /* JADX WARN: Code duplicated, block: B:177:0x054e  */
        /* JADX WARN: Code duplicated, block: B:179:0x0552  */
        /* JADX WARN: Code duplicated, block: B:181:0x0574 A[LOOP:12: B:181:0x0574->B:234:0x0709, LOOP_START, PHI: r2 r4 r6 r7 r8 r10 r11 r12 r13 r14 r20
  0x0574: PHI (r2v19 'i$iv$iv$iv' int) = (r2v18 'i$iv$iv$iv' int), (r2v20 'i$iv$iv$iv' int) binds: [B:180:0x0572, B:234:0x0709] A[DONT_GENERATE, DONT_INLINE]
  0x0574: PHI (r4v24 '$this$forEach$iv$iv' java.lang.Iterable) = (r4v3 '$this$forEach$iv$iv' java.lang.Iterable), (r4v25 '$this$forEach$iv$iv' java.lang.Iterable) binds: [B:180:0x0572, B:234:0x0709] A[DONT_GENERATE, DONT_INLINE]
  0x0574: PHI (r6v21 '$i$f$forEach' int) = (r6v2 '$i$f$forEach' int), (r6v25 '$i$f$forEach' int) binds: [B:180:0x0572, B:234:0x0709] A[DONT_GENERATE, DONT_INLINE]
  0x0574: PHI (r7v16 java.util.Iterator) = (r7v2 java.util.Iterator), (r7v17 java.util.Iterator) binds: [B:180:0x0572, B:234:0x0709] A[DONT_GENERATE, DONT_INLINE]
  0x0574: PHI (r8v5 'element$iv$iv' java.lang.Object) = (r8v2 'element$iv$iv' java.lang.Object), (r8v6 'element$iv$iv' java.lang.Object) binds: [B:180:0x0572, B:234:0x0709] A[DONT_GENERATE, DONT_INLINE]
  0x0574: PHI (r10v10 int) = (r10v0 int), (r10v14 int) binds: [B:180:0x0572, B:234:0x0709] A[DONT_GENERATE, DONT_INLINE]
  0x0574: PHI (r11v12 androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>>) = 
  (r11v3 androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>>)
  (r11v13 androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>>)
 binds: [B:180:0x0572, B:234:0x0709] A[DONT_GENERATE, DONT_INLINE]
  0x0574: PHI (r12v3 '$i$f$forEachScopeOf' int) = (r12v1 '$i$f$forEachScopeOf' int), (r12v4 '$i$f$forEachScopeOf' int) binds: [B:180:0x0572, B:234:0x0709] A[DONT_GENERATE, DONT_INLINE]
  0x0574: PHI (r13v5 'value$iv' java.lang.Object) = (r13v3 'value$iv' java.lang.Object), (r13v6 'value$iv' java.lang.Object) binds: [B:180:0x0572, B:234:0x0709] A[DONT_GENERATE, DONT_INLINE]
  0x0574: PHI (r14v8 'this_$iv$iv' androidx.collection.ScatterSet) = (r14v7 'this_$iv$iv' androidx.collection.ScatterSet), (r14v9 'this_$iv$iv' androidx.collection.ScatterSet) binds: [B:180:0x0572, B:234:0x0709] A[DONT_GENERATE, DONT_INLINE]
  0x0574: PHI (r20v17 'hasValues' boolean) = (r20v15 'hasValues' boolean), (r20v18 'hasValues' boolean) binds: [B:180:0x0572, B:234:0x0709] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:183:0x058e  */
        /* JADX WARN: Code duplicated, block: B:185:0x059a  */
        /* JADX WARN: Code duplicated, block: B:187:0x05a1  */
        /* JADX WARN: Code duplicated, block: B:188:0x05a4  */
        /* JADX WARN: Code duplicated, block: B:190:0x05a7  */
        /* JADX WARN: Code duplicated, block: B:192:0x05c8  */
        /* JADX WARN: Code duplicated, block: B:195:0x05e4  */
        /* JADX WARN: Code duplicated, block: B:197:0x05f4  */
        /* JADX WARN: Code duplicated, block: B:199:0x05fa  */
        /* JADX WARN: Code duplicated, block: B:201:0x061b A[LOOP:14: B:201:0x061b->B:218:0x067a, LOOP_START, PHI: r7 r8 r11 r12 r13 r14 r20
  0x061b: PHI (r7v33 'i$iv$iv$iv' int) = (r7v32 'i$iv$iv$iv' int), (r7v34 'i$iv$iv$iv' int) binds: [B:200:0x0619, B:218:0x067a] A[DONT_GENERATE, DONT_INLINE]
  0x061b: PHI (r8v13 androidx.compose.runtime.SnapshotMutationPolicy<?>) = (r8v11 androidx.compose.runtime.SnapshotMutationPolicy<?>), (r8v14 androidx.compose.runtime.SnapshotMutationPolicy<?>) binds: [B:200:0x0619, B:218:0x067a] A[DONT_GENERATE, DONT_INLINE]
  0x061b: PHI (r11v16 'index$iv$iv' int) = (r11v15 'index$iv$iv' int), (r11v20 'index$iv$iv' int) binds: [B:200:0x0619, B:218:0x067a] A[DONT_GENERATE, DONT_INLINE]
  0x061b: PHI (r12v7 '$i$f$forEachScopeOf' int) = (r12v5 '$i$f$forEachScopeOf' int), (r12v8 '$i$f$forEachScopeOf' int) binds: [B:200:0x0619, B:218:0x067a] A[DONT_GENERATE, DONT_INLINE]
  0x061b: PHI (r13v9 'value$iv' java.lang.Object) = (r13v7 'value$iv' java.lang.Object), (r13v13 'value$iv' java.lang.Object) binds: [B:200:0x0619, B:218:0x067a] A[DONT_GENERATE, DONT_INLINE]
  0x061b: PHI (r14v12 'this_$iv$iv' androidx.collection.ScatterSet) = (r14v10 'this_$iv$iv' androidx.collection.ScatterSet), (r14v13 'this_$iv$iv' androidx.collection.ScatterSet) binds: [B:200:0x0619, B:218:0x067a] A[DONT_GENERATE, DONT_INLINE]
  0x061b: PHI (r20v22 'hasValues' boolean) = (r20v19 'hasValues' boolean), (r20v23 'hasValues' boolean) binds: [B:200:0x0619, B:218:0x067a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:203:0x0635  */
        /* JADX WARN: Code duplicated, block: B:205:0x0641  */
        /* JADX WARN: Code duplicated, block: B:207:0x0649  */
        /* JADX WARN: Code duplicated, block: B:208:0x064c  */
        /* JADX WARN: Code duplicated, block: B:210:0x064f  */
        /* JADX WARN: Code duplicated, block: B:211:0x0664  */
        /* JADX WARN: Code duplicated, block: B:216:0x0676  */
        /* JADX WARN: Code duplicated, block: B:218:0x067a A[LOOP:14: B:201:0x061b->B:218:0x067a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:219:0x0687  */
        /* JADX WARN: Code duplicated, block: B:222:0x0694  */
        /* JADX WARN: Code duplicated, block: B:223:0x06a9  */
        /* JADX WARN: Code duplicated, block: B:225:0x06b9  */
        /* JADX WARN: Code duplicated, block: B:227:0x06ce  */
        /* JADX WARN: Code duplicated, block: B:232:0x06fd  */
        /* JADX WARN: Code duplicated, block: B:234:0x0709 A[LOOP:12: B:181:0x0574->B:234:0x0709, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:235:0x071f  */
        /* JADX WARN: Code duplicated, block: B:238:0x0738  */
        /* JADX WARN: Code duplicated, block: B:240:0x075c  */
        /* JADX WARN: Code duplicated, block: B:243:0x0770  */
        /* JADX WARN: Code duplicated, block: B:245:0x077d  */
        /* JADX WARN: Code duplicated, block: B:247:0x0781  */
        /* JADX WARN: Code duplicated, block: B:249:0x079b A[LOOP:18: B:249:0x079b->B:266:0x07f9, LOOP_START, PHI: r2 r4 r6 r7 r10 r11 r20
  0x079b: PHI (r2v15 'i$iv$iv$iv' int) = (r2v14 'i$iv$iv$iv' int), (r2v16 'i$iv$iv$iv' int) binds: [B:248:0x0799, B:266:0x07f9] A[DONT_GENERATE, DONT_INLINE]
  0x079b: PHI (r4v17 'previousValue' java.lang.Object) = (r4v15 'previousValue' java.lang.Object), (r4v18 'previousValue' java.lang.Object) binds: [B:248:0x0799, B:266:0x07f9] A[DONT_GENERATE, DONT_INLINE]
  0x079b: PHI (r6v9 androidx.compose.runtime.SnapshotMutationPolicy<?>) = (r6v8 androidx.compose.runtime.SnapshotMutationPolicy<?>), (r6v13 androidx.compose.runtime.SnapshotMutationPolicy<?>) binds: [B:248:0x0799, B:266:0x07f9] A[DONT_GENERATE, DONT_INLINE]
  0x079b: PHI (r7v8 androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object>) = 
  (r7v7 androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object>)
  (r7v9 androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object>)
 binds: [B:248:0x0799, B:266:0x07f9] A[DONT_GENERATE, DONT_INLINE]
  0x079b: PHI (r10v4 'value$iv' java.lang.Object) = (r10v3 'value$iv' java.lang.Object), (r10v8 'value$iv' java.lang.Object) binds: [B:248:0x0799, B:266:0x07f9] A[DONT_GENERATE, DONT_INLINE]
  0x079b: PHI (r11v8 'this_$iv$iv' androidx.collection.ScatterSet) = (r11v7 'this_$iv$iv' androidx.collection.ScatterSet), (r11v9 'this_$iv$iv' androidx.collection.ScatterSet) binds: [B:248:0x0799, B:266:0x07f9] A[DONT_GENERATE, DONT_INLINE]
  0x079b: PHI (r20v10 'hasValues' boolean) = (r20v7 'hasValues' boolean), (r20v11 'hasValues' boolean) binds: [B:248:0x0799, B:266:0x07f9] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:251:0x07b5  */
        /* JADX WARN: Code duplicated, block: B:253:0x07c1  */
        /* JADX WARN: Code duplicated, block: B:255:0x07c8  */
        /* JADX WARN: Code duplicated, block: B:256:0x07cb  */
        /* JADX WARN: Code duplicated, block: B:258:0x07ce  */
        /* JADX WARN: Code duplicated, block: B:259:0x07e3  */
        /* JADX WARN: Code duplicated, block: B:264:0x07f5  */
        /* JADX WARN: Code duplicated, block: B:266:0x07f9 A[LOOP:18: B:249:0x079b->B:266:0x07f9, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:267:0x0806  */
        /* JADX WARN: Code duplicated, block: B:270:0x0813  */
        /* JADX WARN: Code duplicated, block: B:271:0x082a  */
        /* JADX WARN: Code duplicated, block: B:273:0x0838  */
        /* JADX WARN: Code duplicated, block: B:275:0x0849  */
        /* JADX WARN: Code duplicated, block: B:277:0x0860  */
        /* JADX WARN: Code duplicated, block: B:280:0x087d  */
        /* JADX WARN: Code duplicated, block: B:282:0x0881  */
        /* JADX WARN: Code duplicated, block: B:284:0x0895 A[LOOP:16: B:284:0x0895->B:302:0x08f6, LOOP_START, PHI: r1 r2 r3 r4 r14
  0x0895: PHI (r1v4 'hasValues' boolean) = (r1v2 'hasValues' boolean), (r1v9 'hasValues' boolean) binds: [B:283:0x0893, B:302:0x08f6] A[DONT_GENERATE, DONT_INLINE]
  0x0895: PHI (r2v4 androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object>) = 
  (r2v2 androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object>)
  (r2v5 androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object>)
 binds: [B:283:0x0893, B:302:0x08f6] A[DONT_GENERATE, DONT_INLINE]
  0x0895: PHI (r3v4 '$i$f$forEachScopeOf' int) = (r3v2 '$i$f$forEachScopeOf' int), (r3v8 '$i$f$forEachScopeOf' int) binds: [B:283:0x0893, B:302:0x08f6] A[DONT_GENERATE, DONT_INLINE]
  0x0895: PHI (r4v9 'value$iv' java.lang.Object) = (r4v5 'value$iv' java.lang.Object), (r4v11 'value$iv' java.lang.Object) binds: [B:283:0x0893, B:302:0x08f6] A[DONT_GENERATE, DONT_INLINE]
  0x0895: PHI (r14v1 'i$iv$iv$iv' int) = (r14v0 'i$iv$iv$iv' int), (r14v2 'i$iv$iv$iv' int) binds: [B:283:0x0893, B:302:0x08f6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:286:0x08ae  */
        /* JADX WARN: Code duplicated, block: B:288:0x08ba  */
        /* JADX WARN: Code duplicated, block: B:290:0x08c1  */
        /* JADX WARN: Code duplicated, block: B:291:0x08c4  */
        /* JADX WARN: Code duplicated, block: B:293:0x08c7  */
        /* JADX WARN: Code duplicated, block: B:294:0x08db  */
        /* JADX WARN: Code duplicated, block: B:298:0x08ea  */
        /* JADX WARN: Code duplicated, block: B:300:0x08f0  */
        /* JADX WARN: Code duplicated, block: B:302:0x08f6 A[LOOP:16: B:284:0x0895->B:302:0x08f6, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:303:0x08ff  */
        /* JADX WARN: Code duplicated, block: B:306:0x090a  */
        /* JADX WARN: Code duplicated, block: B:307:0x091b  */
        /* JADX WARN: Code duplicated, block: B:338:0x0236 A[EDGE_INSN: B:338:0x0236->B:74:0x0236 BREAK  A[LOOP:4: B:49:0x0188->B:64:0x01de], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:348:0x03b8 A[EDGE_INSN: B:348:0x03b8->B:122:0x03b8 BREAK  A[LOOP:8: B:95:0x02f2->B:110:0x034b], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:360:0x0925 A[EDGE_INSN: B:360:0x0925->B:309:0x0925 BREAK  A[LOOP:16: B:284:0x0895->B:302:0x08f6], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:361:0x0732 A[EDGE_INSN: B:361:0x0732->B:237:0x0732 BREAK  A[LOOP:12: B:181:0x0574->B:234:0x0709], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:362:0x0732 A[EDGE_INSN: B:362:0x0732->B:237:0x0732 BREAK  A[LOOP:12: B:181:0x0574->B:234:0x0709], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:368:0x06da A[EDGE_INSN: B:368:0x06da->B:228:0x06da BREAK  A[LOOP:14: B:201:0x061b->B:218:0x067a], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:370:0x06da A[EDGE_INSN: B:370:0x06da->B:228:0x06da BREAK  A[LOOP:14: B:201:0x061b->B:218:0x067a], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:374:0x08ed A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:378:0x0845 A[EDGE_INSN: B:378:0x0845->B:274:0x0845 BREAK  A[LOOP:18: B:249:0x079b->B:266:0x07f9], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:379:0x0845 A[EDGE_INSN: B:379:0x0845->B:274:0x0845 BREAK  A[LOOP:18: B:249:0x079b->B:266:0x07f9], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:63:0x01dc A[DONT_INVERT, PHI: r34
  0x01dc: PHI (r34v26 'hasValues' boolean) = (r34v25 'hasValues' boolean), (r34v27 'hasValues' boolean) binds: [B:50:0x01a0, B:62:0x01da] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:64:0x01de A[LOOP:4: B:49:0x0188->B:64:0x01de, LOOP_END] */
        public final boolean recordInvalidation(Set<? extends Object> changes) {
            HashMap<DerivedState<?>, Object> map;
            Iterable $this$forEach$iv$iv;
            int $i$f$forEach;
            Iterator it;
            ScopeMap<Object, Object> scopeMap;
            int $i$f$forEachScopeOf;
            Object value$iv;
            Object[] k$iv$iv;
            long[] m$iv$iv$iv;
            int lastIndex$iv$iv$iv;
            int i$iv$iv$iv;
            long slot$iv$iv$iv;
            boolean hasValues;
            ScopeMap<Object, Object> scopeMap2;
            int $i$f$forEachScopeOf2;
            Object value$iv2;
            long $this$maskEmptyOrDeleted$iv$iv$iv$iv;
            int bitCount$iv$iv$iv;
            int j$iv$iv$iv;
            long value$iv$iv$iv$iv;
            boolean z;
            ScopeMap<Object, DerivedState<?>> scopeMap3;
            int $i$f$forEachScopeOf3;
            Object value$iv3;
            boolean hasValues2;
            DerivedState<?> derivedState;
            Object previousValue;
            SnapshotMutationPolicy<?> policy;
            ScopeMap<Object, Object> scopeMap4;
            Object value$iv4;
            ScatterSet this_$iv$iv;
            Object[] k$iv$iv2;
            long[] m$iv$iv$iv2;
            int lastIndex$iv$iv$iv2;
            int i$iv$iv$iv2;
            long slot$iv$iv$iv2;
            SnapshotMutationPolicy<?> snapshotMutationPolicy;
            ScopeMap<Object, Object> scopeMap5;
            Object value$iv5;
            ScatterSet this_$iv$iv2;
            long $this$maskEmptyOrDeleted$iv$iv$iv$iv2;
            Object previousValue2;
            int bitCount$iv$iv$iv2;
            int j$iv$iv$iv2;
            long value$iv$iv$iv$iv2;
            int $i$f$isFull;
            ScatterSet this_$iv$iv3;
            boolean hasValues3;
            Object[] k$iv$iv3;
            long[] m$iv$iv$iv3;
            int lastIndex$iv$iv$iv3;
            int i$iv$iv$iv3;
            long slot$iv$iv$iv3;
            int i;
            ScopeMap<Object, DerivedState<?>> scopeMap6;
            long $this$maskEmptyOrDeleted$iv$iv$iv$iv3;
            Object element$iv$iv;
            int $i$f$forEachScopeOf4;
            Object value$iv6;
            ScatterSet this_$iv$iv4;
            int bitCount$iv$iv$iv3;
            int j$iv$iv$iv3;
            long value$iv$iv$iv$iv3;
            int $i$f$isFull2;
            Iterable $this$forEach$iv$iv2;
            int j$iv$iv$iv4;
            Object element$iv$iv2;
            int $i$f$forEachScopeOf5;
            Object value$iv7;
            ScatterSet this_$iv$iv5;
            int index$iv$iv;
            DerivedState<?> derivedState2;
            Object previousValue3;
            SnapshotMutationPolicy<?> policy2;
            SnapshotMutationPolicy<?> snapshotMutationPolicy2;
            Object value$iv8;
            Object[] k$iv$iv4;
            long[] m$iv$iv$iv4;
            int lastIndex$iv$iv$iv4;
            int i$iv$iv$iv4;
            long slot$iv$iv$iv4;
            int index$iv$iv2;
            long $this$maskEmptyOrDeleted$iv$iv$iv$iv4;
            SnapshotMutationPolicy<?> snapshotMutationPolicy3;
            int bitCount$iv$iv$iv4;
            int j$iv$iv$iv5;
            long value$iv$iv$iv$iv4;
            boolean z2;
            ScopeMap<Object, Object> scopeMap7;
            ScatterSet this_$iv$iv6;
            String str;
            ScatterSet this_$iv$iv$iv;
            long[] m$iv$iv$iv5;
            int lastIndex$iv$iv$iv5;
            ScopeMap<Object, Object> scopeMap8;
            int j$iv$iv$iv6;
            ScatterSet this_$iv$iv7;
            String str2;
            int bitCount$iv$iv$iv5;
            ScatterSet this_$iv$iv$iv2;
            long[] m$iv$iv$iv6;
            int lastIndex$iv$iv$iv6;
            ScopeMap<Object, Object> scopeMap9;
            Object value$iv9;
            int j$iv$iv$iv7;
            String str3;
            int bitCount$iv$iv$iv6;
            long[] m$iv$iv$iv7;
            int lastIndex$iv$iv$iv7;
            boolean hasValues4 = false;
            ScopeMap<Object, DerivedState<?>> scopeMap10 = this.dependencyToDerivedStates;
            HashMap<DerivedState<?>, Object> map2 = this.recordedDerivedStateValues;
            ScopeMap<Object, Object> scopeMap11 = this.valueToScopes;
            MutableScatterSet<Object> mutableScatterSet = this.invalidated;
            Set $this$fastForEach$iv = changes;
            int $i$f$fastForEach = 0;
            String str4 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
            if ($this$fastForEach$iv instanceof ScatterSetWrapper) {
                ScatterSet this_$iv$iv8 = ((ScatterSetWrapper) $this$fastForEach$iv).getSet$runtime_release();
                Object[] k$iv$iv5 = this_$iv$iv8.elements;
                ScatterSet this_$iv$iv$iv3 = this_$iv$iv8;
                long[] m$iv$iv$iv8 = this_$iv$iv$iv3.metadata;
                int lastIndex$iv$iv$iv8 = m$iv$iv$iv8.length - 2;
                int i$iv$iv$iv5 = 0;
                if (0 <= lastIndex$iv$iv$iv8) {
                    while (true) {
                        long slot$iv$iv$iv5 = m$iv$iv$iv8[i$iv$iv$iv5];
                        Object[] k$iv$iv6 = k$iv$iv5;
                        int i2 = 8;
                        Set $this$fastForEach$iv2 = $this$fastForEach$iv;
                        int $i$f$fastForEach2 = $i$f$fastForEach;
                        if ((((~slot$iv$iv$iv5) << 7) & slot$iv$iv$iv5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int bitCount$iv$iv$iv7 = 8 - ((~(i$iv$iv$iv5 - lastIndex$iv$iv$iv8)) >>> 31);
                            int j$iv$iv$iv8 = 0;
                            while (j$iv$iv$iv8 < bitCount$iv$iv$iv7) {
                                long value$iv$iv$iv$iv5 = slot$iv$iv$iv5 & 255;
                                int $i$f$isFull3 = value$iv$iv$iv$iv5 < 128 ? 1 : 0;
                                if ($i$f$isFull3 != 0) {
                                    int index$iv$iv$iv = (i$iv$iv$iv5 << 3) + j$iv$iv$iv8;
                                    int index$iv$iv3 = index$iv$iv$iv;
                                    boolean hasValues5 = hasValues4;
                                    Object value = k$iv$iv6[index$iv$iv3];
                                    scopeMap8 = scopeMap11;
                                    if (value instanceof StateObjectImpl) {
                                        ReaderKind.Companion companion = ReaderKind.INSTANCE;
                                        j$iv$iv$iv6 = j$iv$iv$iv8;
                                        int j$iv$iv$iv9 = ReaderKind.m3750constructorimpl(2);
                                        if (!((StateObjectImpl) value).m3762isReadInh_f27i8$runtime_release(j$iv$iv$iv9)) {
                                            this_$iv$iv7 = this_$iv$iv8;
                                            str2 = str4;
                                            bitCount$iv$iv$iv5 = bitCount$iv$iv$iv7;
                                            this_$iv$iv$iv2 = this_$iv$iv$iv3;
                                            m$iv$iv$iv6 = m$iv$iv$iv8;
                                            lastIndex$iv$iv$iv6 = lastIndex$iv$iv$iv8;
                                            hasValues4 = hasValues5;
                                        }
                                    } else {
                                        j$iv$iv$iv6 = j$iv$iv$iv8;
                                    }
                                    if (!scopeMap10.contains(value) || (value$iv9 = scopeMap10.getMap().get(value)) == null) {
                                        this_$iv$iv7 = this_$iv$iv8;
                                        str2 = str4;
                                        bitCount$iv$iv$iv5 = bitCount$iv$iv$iv7;
                                        this_$iv$iv$iv2 = this_$iv$iv$iv3;
                                        m$iv$iv$iv6 = m$iv$iv$iv8;
                                        lastIndex$iv$iv$iv6 = lastIndex$iv$iv$iv8;
                                    } else if (value$iv9 instanceof MutableScatterSet) {
                                        ScatterSet this_$iv$iv9 = (MutableScatterSet) value$iv9;
                                        Object[] k$iv$iv7 = this_$iv$iv9.elements;
                                        long[] m$iv$iv$iv9 = this_$iv$iv9.metadata;
                                        int lastIndex$iv$iv$iv9 = m$iv$iv$iv9.length - 2;
                                        int i$iv$iv$iv6 = 0;
                                        if (0 <= lastIndex$iv$iv$iv9) {
                                            while (true) {
                                                long slot$iv$iv$iv6 = m$iv$iv$iv9[i$iv$iv$iv6];
                                                int index$iv$iv$iv2 = index$iv$iv$iv;
                                                this_$iv$iv7 = this_$iv$iv8;
                                                int index$iv$iv4 = index$iv$iv3;
                                                this_$iv$iv$iv2 = this_$iv$iv$iv3;
                                                long $this$maskEmptyOrDeleted$iv$iv$iv$iv5 = ((~slot$iv$iv$iv6) << 7) & slot$iv$iv$iv6 & (-9187201950435737472L);
                                                if ($this$maskEmptyOrDeleted$iv$iv$iv$iv5 != -9187201950435737472L) {
                                                    int bitCount$iv$iv$iv8 = 8 - ((~(i$iv$iv$iv6 - lastIndex$iv$iv$iv9)) >>> 31);
                                                    int j$iv$iv$iv10 = 0;
                                                    while (j$iv$iv$iv10 < bitCount$iv$iv$iv8) {
                                                        long value$iv$iv$iv$iv6 = slot$iv$iv$iv6 & 255;
                                                        if (value$iv$iv$iv$iv6 < 128) {
                                                            int index$iv$iv$iv3 = (i$iv$iv$iv6 << 3) + j$iv$iv$iv10;
                                                            j$iv$iv$iv7 = j$iv$iv$iv10;
                                                            DerivedState<?> derivedState3 = (DerivedState) k$iv$iv7[index$iv$iv$iv3];
                                                            Intrinsics.checkNotNull(derivedState3, str4);
                                                            Object previousValue4 = map2.get(derivedState3);
                                                            SnapshotMutationPolicy<?> policy3 = derivedState3.getPolicy();
                                                            if (policy3 == null) {
                                                                policy3 = SnapshotStateKt.structuralEqualityPolicy();
                                                            }
                                                            SnapshotMutationPolicy<?> snapshotMutationPolicy4 = policy3;
                                                            m$iv$iv$iv7 = m$iv$iv$iv8;
                                                            SnapshotMutationPolicy<?> snapshotMutationPolicy5 = snapshotMutationPolicy4;
                                                            if (snapshotMutationPolicy5.equivalent(derivedState3.getCurrentRecord().getCurrentValue(), previousValue4)) {
                                                                str3 = str4;
                                                                bitCount$iv$iv$iv6 = bitCount$iv$iv$iv7;
                                                                lastIndex$iv$iv$iv7 = lastIndex$iv$iv$iv8;
                                                                this.statesToReread.add(derivedState3);
                                                            } else {
                                                                Object value$iv10 = scopeMap8.getMap().get(derivedState3);
                                                                if (value$iv10 == null) {
                                                                    str3 = str4;
                                                                    bitCount$iv$iv$iv6 = bitCount$iv$iv$iv7;
                                                                    lastIndex$iv$iv$iv7 = lastIndex$iv$iv$iv8;
                                                                } else if (value$iv10 instanceof MutableScatterSet) {
                                                                    ScatterSet this_$iv$iv10 = (MutableScatterSet) value$iv10;
                                                                    Object[] k$iv$iv8 = this_$iv$iv10.elements;
                                                                    long[] m$iv$iv$iv10 = this_$iv$iv10.metadata;
                                                                    int lastIndex$iv$iv$iv10 = m$iv$iv$iv10.length - 2;
                                                                    int i$iv$iv$iv7 = 0;
                                                                    if (0 <= lastIndex$iv$iv$iv10) {
                                                                        while (true) {
                                                                            long slot$iv$iv$iv7 = m$iv$iv$iv10[i$iv$iv$iv7];
                                                                            SnapshotMutationPolicy<?> snapshotMutationPolicy6 = snapshotMutationPolicy5;
                                                                            lastIndex$iv$iv$iv7 = lastIndex$iv$iv$iv8;
                                                                            str3 = str4;
                                                                            bitCount$iv$iv$iv6 = bitCount$iv$iv$iv7;
                                                                            if ((((~slot$iv$iv$iv7) << 7) & slot$iv$iv$iv7 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                                if (i$iv$iv$iv7 != lastIndex$iv$iv$iv10) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                i$iv$iv$iv7++;
                                                                                str4 = str3;
                                                                                bitCount$iv$iv$iv7 = bitCount$iv$iv$iv6;
                                                                                lastIndex$iv$iv$iv8 = lastIndex$iv$iv$iv7;
                                                                                snapshotMutationPolicy5 = snapshotMutationPolicy6;
                                                                                i2 = 8;
                                                                            } else {
                                                                                int bitCount$iv$iv$iv9 = 8 - ((~(i$iv$iv$iv7 - lastIndex$iv$iv$iv10)) >>> 31);
                                                                                for (int j$iv$iv$iv11 = 0; j$iv$iv$iv11 < bitCount$iv$iv$iv9; j$iv$iv$iv11++) {
                                                                                    long value$iv$iv$iv$iv7 = slot$iv$iv$iv7 & 255;
                                                                                    if (value$iv$iv$iv$iv7 < 128) {
                                                                                        int index$iv$iv$iv4 = (i$iv$iv$iv7 << 3) + j$iv$iv$iv11;
                                                                                        Object scope = k$iv$iv8[index$iv$iv$iv4];
                                                                                        mutableScatterSet.add(scope);
                                                                                        hasValues5 = true;
                                                                                    }
                                                                                    slot$iv$iv$iv7 >>= i2;
                                                                                }
                                                                                int j$iv$iv$iv12 = i2;
                                                                                if (bitCount$iv$iv$iv9 != j$iv$iv$iv12) {
                                                                                    break;
                                                                                }
                                                                                if (i$iv$iv$iv7 != lastIndex$iv$iv$iv10) {
                                                                                    break;
                                                                                }
                                                                                i$iv$iv$iv7++;
                                                                                str4 = str3;
                                                                                bitCount$iv$iv$iv7 = bitCount$iv$iv$iv6;
                                                                                lastIndex$iv$iv$iv8 = lastIndex$iv$iv$iv7;
                                                                                snapshotMutationPolicy5 = snapshotMutationPolicy6;
                                                                                i2 = 8;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        str3 = str4;
                                                                        bitCount$iv$iv$iv6 = bitCount$iv$iv$iv7;
                                                                        lastIndex$iv$iv$iv7 = lastIndex$iv$iv$iv8;
                                                                    }
                                                                } else {
                                                                    str3 = str4;
                                                                    bitCount$iv$iv$iv6 = bitCount$iv$iv$iv7;
                                                                    lastIndex$iv$iv$iv7 = lastIndex$iv$iv$iv8;
                                                                    mutableScatterSet.add(value$iv10);
                                                                    hasValues5 = true;
                                                                }
                                                            }
                                                        } else {
                                                            j$iv$iv$iv7 = j$iv$iv$iv10;
                                                            str3 = str4;
                                                            bitCount$iv$iv$iv6 = bitCount$iv$iv$iv7;
                                                            m$iv$iv$iv7 = m$iv$iv$iv8;
                                                            lastIndex$iv$iv$iv7 = lastIndex$iv$iv$iv8;
                                                        }
                                                        slot$iv$iv$iv6 >>= 8;
                                                        j$iv$iv$iv10 = j$iv$iv$iv7 + 1;
                                                        i2 = 8;
                                                        m$iv$iv$iv8 = m$iv$iv$iv7;
                                                        str4 = str3;
                                                        bitCount$iv$iv$iv7 = bitCount$iv$iv$iv6;
                                                        lastIndex$iv$iv$iv8 = lastIndex$iv$iv$iv7;
                                                    }
                                                    str2 = str4;
                                                    bitCount$iv$iv$iv5 = bitCount$iv$iv$iv7;
                                                    m$iv$iv$iv6 = m$iv$iv$iv8;
                                                    lastIndex$iv$iv$iv6 = lastIndex$iv$iv$iv8;
                                                    if (bitCount$iv$iv$iv8 != i2) {
                                                        break;
                                                    }
                                                } else {
                                                    str2 = str4;
                                                    bitCount$iv$iv$iv5 = bitCount$iv$iv$iv7;
                                                    m$iv$iv$iv6 = m$iv$iv$iv8;
                                                    lastIndex$iv$iv$iv6 = lastIndex$iv$iv$iv8;
                                                }
                                                if (i$iv$iv$iv6 == lastIndex$iv$iv$iv9) {
                                                    break;
                                                }
                                                i$iv$iv$iv6++;
                                                this_$iv$iv$iv3 = this_$iv$iv$iv2;
                                                index$iv$iv3 = index$iv$iv4;
                                                this_$iv$iv8 = this_$iv$iv7;
                                                index$iv$iv$iv = index$iv$iv$iv2;
                                                m$iv$iv$iv8 = m$iv$iv$iv6;
                                                str4 = str2;
                                                bitCount$iv$iv$iv7 = bitCount$iv$iv$iv5;
                                                lastIndex$iv$iv$iv8 = lastIndex$iv$iv$iv6;
                                                i2 = 8;
                                            }
                                        } else {
                                            this_$iv$iv7 = this_$iv$iv8;
                                            str2 = str4;
                                            bitCount$iv$iv$iv5 = bitCount$iv$iv$iv7;
                                            this_$iv$iv$iv2 = this_$iv$iv$iv3;
                                            m$iv$iv$iv6 = m$iv$iv$iv8;
                                            lastIndex$iv$iv$iv6 = lastIndex$iv$iv$iv8;
                                        }
                                    } else {
                                        this_$iv$iv7 = this_$iv$iv8;
                                        str2 = str4;
                                        bitCount$iv$iv$iv5 = bitCount$iv$iv$iv7;
                                        this_$iv$iv$iv2 = this_$iv$iv$iv3;
                                        m$iv$iv$iv6 = m$iv$iv$iv8;
                                        lastIndex$iv$iv$iv6 = lastIndex$iv$iv$iv8;
                                        DerivedState<?> derivedState4 = (DerivedState) value$iv9;
                                        Object previousValue5 = map2.get(derivedState4);
                                        SnapshotMutationPolicy<?> policy4 = derivedState4.getPolicy();
                                        if (policy4 == null) {
                                            policy4 = SnapshotStateKt.structuralEqualityPolicy();
                                        }
                                        if (policy4.equivalent(derivedState4.getCurrentRecord().getCurrentValue(), previousValue5)) {
                                            this.statesToReread.add(derivedState4);
                                        } else {
                                            ScopeMap<Object, Object> scopeMap12 = scopeMap8;
                                            int $i$f$forEachScopeOf6 = 0;
                                            Object value$iv11 = scopeMap12.getMap().get(derivedState4);
                                            if (value$iv11 != null) {
                                                if (value$iv11 instanceof MutableScatterSet) {
                                                    ScatterSet this_$iv$iv11 = (MutableScatterSet) value$iv11;
                                                    Object[] k$iv$iv9 = this_$iv$iv11.elements;
                                                    long[] m$iv$iv$iv11 = this_$iv$iv11.metadata;
                                                    int lastIndex$iv$iv$iv11 = m$iv$iv$iv11.length - 2;
                                                    int i$iv$iv$iv8 = 0;
                                                    if (0 <= lastIndex$iv$iv$iv11) {
                                                        while (true) {
                                                            long slot$iv$iv$iv8 = m$iv$iv$iv11[i$iv$iv$iv8];
                                                            SnapshotMutationPolicy<?> snapshotMutationPolicy7 = policy4;
                                                            ScopeMap<Object, Object> scopeMap13 = scopeMap12;
                                                            int $i$f$forEachScopeOf7 = $i$f$forEachScopeOf6;
                                                            Object value$iv12 = value$iv11;
                                                            long $this$maskEmptyOrDeleted$iv$iv$iv$iv6 = ((~slot$iv$iv$iv8) << 7) & slot$iv$iv$iv8 & (-9187201950435737472L);
                                                            if ($this$maskEmptyOrDeleted$iv$iv$iv$iv6 == -9187201950435737472L) {
                                                                if (i$iv$iv$iv8 != lastIndex$iv$iv$iv11) {
                                                                    break;
                                                                    break;
                                                                }
                                                                i$iv$iv$iv8++;
                                                                policy4 = snapshotMutationPolicy7;
                                                                $i$f$forEachScopeOf6 = $i$f$forEachScopeOf7;
                                                                value$iv11 = value$iv12;
                                                                scopeMap12 = scopeMap13;
                                                            } else {
                                                                int bitCount$iv$iv$iv10 = 8 - ((~(i$iv$iv$iv8 - lastIndex$iv$iv$iv11)) >>> 31);
                                                                for (int j$iv$iv$iv13 = 0; j$iv$iv$iv13 < bitCount$iv$iv$iv10; j$iv$iv$iv13++) {
                                                                    long value$iv$iv$iv$iv8 = slot$iv$iv$iv8 & 255;
                                                                    int $i$f$isFull4 = value$iv$iv$iv$iv8 < 128 ? 1 : 0;
                                                                    if ($i$f$isFull4 != 0) {
                                                                        int index$iv$iv$iv5 = (i$iv$iv$iv8 << 3) + j$iv$iv$iv13;
                                                                        Object scope2 = k$iv$iv9[index$iv$iv$iv5];
                                                                        mutableScatterSet.add(scope2);
                                                                        hasValues5 = true;
                                                                    }
                                                                    slot$iv$iv$iv8 >>= 8;
                                                                }
                                                                if (bitCount$iv$iv$iv10 != 8) {
                                                                    break;
                                                                }
                                                                if (i$iv$iv$iv8 != lastIndex$iv$iv$iv11) {
                                                                    break;
                                                                }
                                                                i$iv$iv$iv8++;
                                                                policy4 = snapshotMutationPolicy7;
                                                                $i$f$forEachScopeOf6 = $i$f$forEachScopeOf7;
                                                                value$iv11 = value$iv12;
                                                                scopeMap12 = scopeMap13;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    mutableScatterSet.add(value$iv11);
                                                    hasValues5 = true;
                                                }
                                            }
                                        }
                                    }
                                    ScopeMap<Object, Object> scopeMap14 = scopeMap8;
                                    int $i$f$forEachScopeOf8 = 0;
                                    Object value$iv13 = scopeMap14.getMap().get(value);
                                    if (value$iv13 == null) {
                                        hasValues4 = hasValues5;
                                    } else if (value$iv13 instanceof MutableScatterSet) {
                                        ScatterSet this_$iv$iv12 = (MutableScatterSet) value$iv13;
                                        int $i$f$forEach2 = 0;
                                        Object[] k$iv$iv10 = this_$iv$iv12.elements;
                                        long[] m$iv$iv$iv12 = this_$iv$iv12.metadata;
                                        int lastIndex$iv$iv$iv12 = m$iv$iv$iv12.length - 2;
                                        int i$iv$iv$iv9 = 0;
                                        if (0 <= lastIndex$iv$iv$iv12) {
                                            while (true) {
                                                long slot$iv$iv$iv9 = m$iv$iv$iv12[i$iv$iv$iv9];
                                                int $i$f$forEachScopeOf9 = $i$f$forEachScopeOf8;
                                                Object value$iv14 = value$iv13;
                                                ScatterSet this_$iv$iv13 = this_$iv$iv12;
                                                int $i$f$forEach3 = $i$f$forEach2;
                                                long $this$maskEmptyOrDeleted$iv$iv$iv$iv7 = ((~slot$iv$iv$iv9) << 7) & slot$iv$iv$iv9 & (-9187201950435737472L);
                                                if ($this$maskEmptyOrDeleted$iv$iv$iv$iv7 != -9187201950435737472L) {
                                                    int bitCount$iv$iv$iv11 = 8 - ((~(i$iv$iv$iv9 - lastIndex$iv$iv$iv12)) >>> 31);
                                                    int j$iv$iv$iv14 = 0;
                                                    while (j$iv$iv$iv14 < bitCount$iv$iv$iv11) {
                                                        long value$iv$iv$iv$iv9 = slot$iv$iv$iv9 & 255;
                                                        if (value$iv$iv$iv$iv9 < 128) {
                                                            int index$iv$iv$iv6 = (i$iv$iv$iv9 << 3) + j$iv$iv$iv14;
                                                            Object scope3 = k$iv$iv10[index$iv$iv$iv6];
                                                            mutableScatterSet.add(scope3);
                                                            hasValues5 = true;
                                                        }
                                                        slot$iv$iv$iv9 >>= 8;
                                                        j$iv$iv$iv14++;
                                                        scopeMap14 = scopeMap14;
                                                    }
                                                    scopeMap9 = scopeMap14;
                                                    if (bitCount$iv$iv$iv11 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    scopeMap9 = scopeMap14;
                                                }
                                                if (i$iv$iv$iv9 == lastIndex$iv$iv$iv12) {
                                                    break;
                                                }
                                                i$iv$iv$iv9++;
                                                this_$iv$iv12 = this_$iv$iv13;
                                                $i$f$forEach2 = $i$f$forEach3;
                                                $i$f$forEachScopeOf8 = $i$f$forEachScopeOf9;
                                                value$iv13 = value$iv14;
                                                scopeMap14 = scopeMap9;
                                            }
                                        }
                                        hasValues4 = hasValues5;
                                    } else {
                                        mutableScatterSet.add(value$iv13);
                                        hasValues4 = true;
                                    }
                                } else {
                                    scopeMap8 = scopeMap11;
                                    j$iv$iv$iv6 = j$iv$iv$iv8;
                                    this_$iv$iv7 = this_$iv$iv8;
                                    str2 = str4;
                                    bitCount$iv$iv$iv5 = bitCount$iv$iv$iv7;
                                    this_$iv$iv$iv2 = this_$iv$iv$iv3;
                                    m$iv$iv$iv6 = m$iv$iv$iv8;
                                    lastIndex$iv$iv$iv6 = lastIndex$iv$iv$iv8;
                                }
                                slot$iv$iv$iv5 >>= 8;
                                j$iv$iv$iv8 = j$iv$iv$iv6 + 1;
                                i2 = 8;
                                scopeMap11 = scopeMap8;
                                this_$iv$iv$iv3 = this_$iv$iv$iv2;
                                this_$iv$iv8 = this_$iv$iv7;
                                m$iv$iv$iv8 = m$iv$iv$iv6;
                                str4 = str2;
                                bitCount$iv$iv$iv7 = bitCount$iv$iv$iv5;
                                lastIndex$iv$iv$iv8 = lastIndex$iv$iv$iv6;
                            }
                            scopeMap7 = scopeMap11;
                            this_$iv$iv6 = this_$iv$iv8;
                            str = str4;
                            this_$iv$iv$iv = this_$iv$iv$iv3;
                            m$iv$iv$iv5 = m$iv$iv$iv8;
                            lastIndex$iv$iv$iv5 = lastIndex$iv$iv$iv8;
                            if (bitCount$iv$iv$iv7 != i2) {
                                break;
                            }
                        } else {
                            scopeMap7 = scopeMap11;
                            this_$iv$iv6 = this_$iv$iv8;
                            str = str4;
                            this_$iv$iv$iv = this_$iv$iv$iv3;
                            m$iv$iv$iv5 = m$iv$iv$iv8;
                            lastIndex$iv$iv$iv5 = lastIndex$iv$iv$iv8;
                        }
                        lastIndex$iv$iv$iv8 = lastIndex$iv$iv$iv5;
                        if (i$iv$iv$iv5 == lastIndex$iv$iv$iv8) {
                            break;
                        }
                        i$iv$iv$iv5++;
                        $this$fastForEach$iv = $this$fastForEach$iv2;
                        $i$f$fastForEach = $i$f$fastForEach2;
                        k$iv$iv5 = k$iv$iv6;
                        scopeMap11 = scopeMap7;
                        this_$iv$iv$iv3 = this_$iv$iv$iv;
                        this_$iv$iv8 = this_$iv$iv6;
                        m$iv$iv$iv8 = m$iv$iv$iv5;
                        str4 = str;
                    }
                }
            } else {
                Set $this$forEach$iv$iv3 = $this$fastForEach$iv;
                int $i$f$forEach4 = 0;
                Iterator it2 = $this$forEach$iv$iv3.iterator();
                while (it2.hasNext()) {
                    Object element$iv$iv3 = it2.next();
                    int i3 = 0;
                    if (element$iv$iv3 instanceof StateObjectImpl) {
                        ReaderKind.Companion companion2 = ReaderKind.INSTANCE;
                        if (((StateObjectImpl) element$iv$iv3).m3762isReadInh_f27i8$runtime_release(ReaderKind.m3750constructorimpl(2))) {
                            if (scopeMap10.contains(element$iv$iv3)) {
                                scopeMap3 = scopeMap10;
                                $i$f$forEachScopeOf3 = 0;
                                value$iv3 = scopeMap3.getMap().get(element$iv$iv3);
                                if (value$iv3 != null) {
                                    map = map2;
                                    $this$forEach$iv$iv = $this$forEach$iv$iv3;
                                    $i$f$forEach = $i$f$forEach4;
                                    it = it2;
                                } else if (value$iv3 instanceof MutableScatterSet) {
                                    this_$iv$iv3 = (MutableScatterSet) value$iv3;
                                    hasValues3 = hasValues4;
                                    k$iv$iv3 = this_$iv$iv3.elements;
                                    m$iv$iv$iv3 = this_$iv$iv3.metadata;
                                    lastIndex$iv$iv$iv3 = m$iv$iv$iv3.length - 2;
                                    i$iv$iv$iv3 = 0;
                                    if (0 <= lastIndex$iv$iv$iv3) {
                                        while (true) {
                                            slot$iv$iv$iv3 = m$iv$iv$iv3[i$iv$iv$iv3];
                                            $i$f$forEach = $i$f$forEach4;
                                            it = it2;
                                            i = i3;
                                            scopeMap6 = scopeMap3;
                                            $this$maskEmptyOrDeleted$iv$iv$iv$iv3 = ((~slot$iv$iv$iv3) << 7) & slot$iv$iv$iv3 & (-9187201950435737472L);
                                            if ($this$maskEmptyOrDeleted$iv$iv$iv$iv3 != -9187201950435737472L) {
                                                bitCount$iv$iv$iv3 = 8 - ((~(i$iv$iv$iv3 - lastIndex$iv$iv$iv3)) >>> 31);
                                                j$iv$iv$iv3 = 0;
                                                while (j$iv$iv$iv3 < bitCount$iv$iv$iv3) {
                                                    value$iv$iv$iv$iv3 = slot$iv$iv$iv3 & 255;
                                                    if (value$iv$iv$iv$iv3 < 128) {
                                                        $i$f$isFull2 = 1;
                                                    } else {
                                                        $i$f$isFull2 = 0;
                                                    }
                                                    if ($i$f$isFull2 != 0) {
                                                        int index$iv$iv$iv7 = (i$iv$iv$iv3 << 3) + j$iv$iv$iv3;
                                                        index$iv$iv = index$iv$iv$iv7;
                                                        $this$forEach$iv$iv2 = $this$forEach$iv$iv3;
                                                        derivedState2 = (DerivedState) k$iv$iv3[index$iv$iv];
                                                        j$iv$iv$iv4 = j$iv$iv$iv3;
                                                        Intrinsics.checkNotNull(derivedState2, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                        previousValue3 = map2.get(derivedState2);
                                                        policy2 = derivedState2.getPolicy();
                                                        if (policy2 == null) {
                                                            policy2 = SnapshotStateKt.structuralEqualityPolicy();
                                                        }
                                                        SnapshotMutationPolicy<?> snapshotMutationPolicy8 = policy2;
                                                        element$iv$iv2 = element$iv$iv3;
                                                        snapshotMutationPolicy2 = snapshotMutationPolicy8;
                                                        if (snapshotMutationPolicy2.equivalent(derivedState2.getCurrentRecord().getCurrentValue(), previousValue3)) {
                                                            $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                            value$iv7 = value$iv3;
                                                            this_$iv$iv5 = this_$iv$iv3;
                                                            this.statesToReread.add(derivedState2);
                                                        } else {
                                                            value$iv8 = scopeMap11.getMap().get(derivedState2);
                                                            if (value$iv8 != null) {
                                                                $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                                value$iv7 = value$iv3;
                                                                this_$iv$iv5 = this_$iv$iv3;
                                                            } else if (value$iv8 instanceof MutableScatterSet) {
                                                                ScatterSet this_$iv$iv14 = (MutableScatterSet) value$iv8;
                                                                k$iv$iv4 = this_$iv$iv14.elements;
                                                                m$iv$iv$iv4 = this_$iv$iv14.metadata;
                                                                lastIndex$iv$iv$iv4 = m$iv$iv$iv4.length - 2;
                                                                i$iv$iv$iv4 = 0;
                                                                if (0 <= lastIndex$iv$iv$iv4) {
                                                                    while (true) {
                                                                        slot$iv$iv$iv4 = m$iv$iv$iv4[i$iv$iv$iv4];
                                                                        index$iv$iv2 = index$iv$iv;
                                                                        $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                                        value$iv7 = value$iv3;
                                                                        this_$iv$iv5 = this_$iv$iv3;
                                                                        $this$maskEmptyOrDeleted$iv$iv$iv$iv4 = ((~slot$iv$iv$iv4) << 7) & slot$iv$iv$iv4 & (-9187201950435737472L);
                                                                        if ($this$maskEmptyOrDeleted$iv$iv$iv$iv4 != -9187201950435737472L) {
                                                                            bitCount$iv$iv$iv4 = 8 - ((~(i$iv$iv$iv4 - lastIndex$iv$iv$iv4)) >>> 31);
                                                                            j$iv$iv$iv5 = 0;
                                                                            while (j$iv$iv$iv5 < bitCount$iv$iv$iv4) {
                                                                                value$iv$iv$iv$iv4 = slot$iv$iv$iv4 & 255;
                                                                                if (value$iv$iv$iv$iv4 < 128) {
                                                                                    z2 = true;
                                                                                } else {
                                                                                    z2 = false;
                                                                                }
                                                                                if (z2) {
                                                                                    int index$iv$iv$iv8 = (i$iv$iv$iv4 << 3) + j$iv$iv$iv5;
                                                                                    Object scope4 = k$iv$iv4[index$iv$iv$iv8];
                                                                                    mutableScatterSet.add(scope4);
                                                                                    hasValues3 = true;
                                                                                }
                                                                                slot$iv$iv$iv4 >>= 8;
                                                                                j$iv$iv$iv5++;
                                                                                snapshotMutationPolicy2 = snapshotMutationPolicy2;
                                                                            }
                                                                            snapshotMutationPolicy3 = snapshotMutationPolicy2;
                                                                            if (bitCount$iv$iv$iv4 == 8) {
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            snapshotMutationPolicy3 = snapshotMutationPolicy2;
                                                                        }
                                                                        if (i$iv$iv$iv4 != lastIndex$iv$iv$iv4) {
                                                                            break;
                                                                        }
                                                                        i$iv$iv$iv4++;
                                                                        value$iv3 = value$iv7;
                                                                        this_$iv$iv3 = this_$iv$iv5;
                                                                        $i$f$forEachScopeOf3 = $i$f$forEachScopeOf5;
                                                                        index$iv$iv = index$iv$iv2;
                                                                        snapshotMutationPolicy2 = snapshotMutationPolicy3;
                                                                    }
                                                                } else {
                                                                    $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                                    value$iv7 = value$iv3;
                                                                    this_$iv$iv5 = this_$iv$iv3;
                                                                }
                                                            } else {
                                                                $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                                value$iv7 = value$iv3;
                                                                this_$iv$iv5 = this_$iv$iv3;
                                                                mutableScatterSet.add(value$iv8);
                                                                hasValues3 = true;
                                                            }
                                                        }
                                                    } else {
                                                        $this$forEach$iv$iv2 = $this$forEach$iv$iv3;
                                                        j$iv$iv$iv4 = j$iv$iv$iv3;
                                                        element$iv$iv2 = element$iv$iv3;
                                                        $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                        value$iv7 = value$iv3;
                                                        this_$iv$iv5 = this_$iv$iv3;
                                                    }
                                                    slot$iv$iv$iv3 >>= 8;
                                                    j$iv$iv$iv3 = j$iv$iv$iv4 + 1;
                                                    $this$forEach$iv$iv3 = $this$forEach$iv$iv2;
                                                    element$iv$iv3 = element$iv$iv2;
                                                    value$iv3 = value$iv7;
                                                    this_$iv$iv3 = this_$iv$iv5;
                                                    $i$f$forEachScopeOf3 = $i$f$forEachScopeOf5;
                                                }
                                                $this$forEach$iv$iv = $this$forEach$iv$iv3;
                                                element$iv$iv = element$iv$iv3;
                                                $i$f$forEachScopeOf4 = $i$f$forEachScopeOf3;
                                                value$iv6 = value$iv3;
                                                this_$iv$iv4 = this_$iv$iv3;
                                                if (bitCount$iv$iv$iv3 == 8) {
                                                    break;
                                                }
                                            } else {
                                                $this$forEach$iv$iv = $this$forEach$iv$iv3;
                                                element$iv$iv = element$iv$iv3;
                                                $i$f$forEachScopeOf4 = $i$f$forEachScopeOf3;
                                                value$iv6 = value$iv3;
                                                this_$iv$iv4 = this_$iv$iv3;
                                            }
                                            if (i$iv$iv$iv3 != lastIndex$iv$iv$iv3) {
                                                break;
                                            }
                                            i$iv$iv$iv3++;
                                            i3 = i;
                                            scopeMap3 = scopeMap6;
                                            $i$f$forEach4 = $i$f$forEach;
                                            it2 = it;
                                            $this$forEach$iv$iv3 = $this$forEach$iv$iv;
                                            element$iv$iv3 = element$iv$iv;
                                            value$iv3 = value$iv6;
                                            this_$iv$iv3 = this_$iv$iv4;
                                            $i$f$forEachScopeOf3 = $i$f$forEachScopeOf4;
                                        }
                                    } else {
                                        $this$forEach$iv$iv = $this$forEach$iv$iv3;
                                        $i$f$forEach = $i$f$forEach4;
                                        it = it2;
                                    }
                                    map = map2;
                                    hasValues4 = hasValues3;
                                } else {
                                    hasValues2 = hasValues4;
                                    $this$forEach$iv$iv = $this$forEach$iv$iv3;
                                    $i$f$forEach = $i$f$forEach4;
                                    it = it2;
                                    derivedState = (DerivedState) value$iv3;
                                    previousValue = map2.get(derivedState);
                                    policy = derivedState.getPolicy();
                                    if (policy == null) {
                                        policy = SnapshotStateKt.structuralEqualityPolicy();
                                    }
                                    if (policy.equivalent(derivedState.getCurrentRecord().getCurrentValue(), previousValue)) {
                                        map = map2;
                                        this.statesToReread.add(derivedState);
                                    } else {
                                        scopeMap4 = scopeMap11;
                                        value$iv4 = scopeMap4.getMap().get(derivedState);
                                        if (value$iv4 != null) {
                                            map = map2;
                                        } else if (value$iv4 instanceof MutableScatterSet) {
                                            this_$iv$iv = (MutableScatterSet) value$iv4;
                                            k$iv$iv2 = this_$iv$iv.elements;
                                            m$iv$iv$iv2 = this_$iv$iv.metadata;
                                            map = map2;
                                            lastIndex$iv$iv$iv2 = m$iv$iv$iv2.length - 2;
                                            i$iv$iv$iv2 = 0;
                                            if (0 <= lastIndex$iv$iv$iv2) {
                                                while (true) {
                                                    slot$iv$iv$iv2 = m$iv$iv$iv2[i$iv$iv$iv2];
                                                    snapshotMutationPolicy = policy;
                                                    scopeMap5 = scopeMap4;
                                                    value$iv5 = value$iv4;
                                                    this_$iv$iv2 = this_$iv$iv;
                                                    $this$maskEmptyOrDeleted$iv$iv$iv$iv2 = ((~slot$iv$iv$iv2) << 7) & slot$iv$iv$iv2 & (-9187201950435737472L);
                                                    if ($this$maskEmptyOrDeleted$iv$iv$iv$iv2 != -9187201950435737472L) {
                                                        bitCount$iv$iv$iv2 = 8 - ((~(i$iv$iv$iv2 - lastIndex$iv$iv$iv2)) >>> 31);
                                                        j$iv$iv$iv2 = 0;
                                                        while (j$iv$iv$iv2 < bitCount$iv$iv$iv2) {
                                                            value$iv$iv$iv$iv2 = slot$iv$iv$iv2 & 255;
                                                            if (value$iv$iv$iv$iv2 < 128) {
                                                                $i$f$isFull = 1;
                                                            } else {
                                                                $i$f$isFull = 0;
                                                            }
                                                            if ($i$f$isFull != 0) {
                                                                int index$iv$iv$iv9 = (i$iv$iv$iv2 << 3) + j$iv$iv$iv2;
                                                                mutableScatterSet.add(k$iv$iv2[index$iv$iv$iv9]);
                                                                hasValues2 = true;
                                                            }
                                                            slot$iv$iv$iv2 >>= 8;
                                                            j$iv$iv$iv2++;
                                                            previousValue = previousValue;
                                                        }
                                                        previousValue2 = previousValue;
                                                        if (bitCount$iv$iv$iv2 == 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        previousValue2 = previousValue;
                                                    }
                                                    if (i$iv$iv$iv2 != lastIndex$iv$iv$iv2) {
                                                        break;
                                                    }
                                                    i$iv$iv$iv2++;
                                                    policy = snapshotMutationPolicy;
                                                    scopeMap4 = scopeMap5;
                                                    value$iv4 = value$iv5;
                                                    this_$iv$iv = this_$iv$iv2;
                                                    previousValue = previousValue2;
                                                }
                                            }
                                        } else {
                                            map = map2;
                                            mutableScatterSet.add(value$iv4);
                                            hasValues2 = true;
                                        }
                                    }
                                    hasValues4 = hasValues2;
                                }
                            } else {
                                map = map2;
                                $this$forEach$iv$iv = $this$forEach$iv$iv3;
                                $i$f$forEach = $i$f$forEach4;
                                it = it2;
                            }
                            scopeMap = scopeMap11;
                            $i$f$forEachScopeOf = 0;
                            value$iv = scopeMap.getMap().get(element$iv$iv3);
                            if (value$iv == null) {
                                if (value$iv instanceof MutableScatterSet) {
                                    ScatterSet this_$iv$iv15 = (MutableScatterSet) value$iv;
                                    k$iv$iv = this_$iv$iv15.elements;
                                    m$iv$iv$iv = this_$iv$iv15.metadata;
                                    lastIndex$iv$iv$iv = m$iv$iv$iv.length - 2;
                                    i$iv$iv$iv = 0;
                                    if (0 <= lastIndex$iv$iv$iv) {
                                        while (true) {
                                            slot$iv$iv$iv = m$iv$iv$iv[i$iv$iv$iv];
                                            hasValues = hasValues4;
                                            scopeMap2 = scopeMap;
                                            $i$f$forEachScopeOf2 = $i$f$forEachScopeOf;
                                            value$iv2 = value$iv;
                                            $this$maskEmptyOrDeleted$iv$iv$iv$iv = ((~slot$iv$iv$iv) << 7) & slot$iv$iv$iv & (-9187201950435737472L);
                                            if ($this$maskEmptyOrDeleted$iv$iv$iv$iv != -9187201950435737472L) {
                                                bitCount$iv$iv$iv = 8 - ((~(i$iv$iv$iv - lastIndex$iv$iv$iv)) >>> 31);
                                                for (j$iv$iv$iv = 0; j$iv$iv$iv < bitCount$iv$iv$iv; j$iv$iv$iv++) {
                                                    value$iv$iv$iv$iv = slot$iv$iv$iv & 255;
                                                    if (value$iv$iv$iv$iv < 128) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (z) {
                                                        int index$iv$iv$iv10 = (i$iv$iv$iv << 3) + j$iv$iv$iv;
                                                        Object scope5 = k$iv$iv[index$iv$iv$iv10];
                                                        mutableScatterSet.add(scope5);
                                                        hasValues = true;
                                                    }
                                                    slot$iv$iv$iv >>= 8;
                                                }
                                                if (bitCount$iv$iv$iv == 8) {
                                                    hasValues4 = hasValues;
                                                    break;
                                                }
                                                hasValues4 = hasValues;
                                            } else {
                                                hasValues4 = hasValues;
                                            }
                                            if (i$iv$iv$iv != lastIndex$iv$iv$iv) {
                                                break;
                                            }
                                            i$iv$iv$iv++;
                                            scopeMap = scopeMap2;
                                            $i$f$forEachScopeOf = $i$f$forEachScopeOf2;
                                            value$iv = value$iv2;
                                        }
                                    }
                                } else {
                                    mutableScatterSet.add(value$iv);
                                    hasValues4 = true;
                                }
                            }
                        } else {
                            scopeMap10 = scopeMap10;
                            map = map2;
                            $this$forEach$iv$iv = $this$forEach$iv$iv3;
                            $i$f$forEach = $i$f$forEach4;
                            it = it2;
                        }
                    } else {
                        if (scopeMap10.contains(element$iv$iv3)) {
                            scopeMap3 = scopeMap10;
                            $i$f$forEachScopeOf3 = 0;
                            value$iv3 = scopeMap3.getMap().get(element$iv$iv3);
                            if (value$iv3 != null) {
                                map = map2;
                                $this$forEach$iv$iv = $this$forEach$iv$iv3;
                                $i$f$forEach = $i$f$forEach4;
                                it = it2;
                            } else if (value$iv3 instanceof MutableScatterSet) {
                                this_$iv$iv3 = (MutableScatterSet) value$iv3;
                                hasValues3 = hasValues4;
                                k$iv$iv3 = this_$iv$iv3.elements;
                                m$iv$iv$iv3 = this_$iv$iv3.metadata;
                                lastIndex$iv$iv$iv3 = m$iv$iv$iv3.length - 2;
                                i$iv$iv$iv3 = 0;
                                if (0 <= lastIndex$iv$iv$iv3) {
                                    while (true) {
                                        slot$iv$iv$iv3 = m$iv$iv$iv3[i$iv$iv$iv3];
                                        $i$f$forEach = $i$f$forEach4;
                                        it = it2;
                                        i = i3;
                                        scopeMap6 = scopeMap3;
                                        $this$maskEmptyOrDeleted$iv$iv$iv$iv3 = ((~slot$iv$iv$iv3) << 7) & slot$iv$iv$iv3 & (-9187201950435737472L);
                                        if ($this$maskEmptyOrDeleted$iv$iv$iv$iv3 != -9187201950435737472L) {
                                            bitCount$iv$iv$iv3 = 8 - ((~(i$iv$iv$iv3 - lastIndex$iv$iv$iv3)) >>> 31);
                                            j$iv$iv$iv3 = 0;
                                            while (j$iv$iv$iv3 < bitCount$iv$iv$iv3) {
                                                value$iv$iv$iv$iv3 = slot$iv$iv$iv3 & 255;
                                                if (value$iv$iv$iv$iv3 < 128) {
                                                    $i$f$isFull2 = 1;
                                                } else {
                                                    $i$f$isFull2 = 0;
                                                }
                                                if ($i$f$isFull2 != 0) {
                                                    int index$iv$iv$iv11 = (i$iv$iv$iv3 << 3) + j$iv$iv$iv3;
                                                    index$iv$iv = index$iv$iv$iv11;
                                                    $this$forEach$iv$iv2 = $this$forEach$iv$iv3;
                                                    derivedState2 = (DerivedState) k$iv$iv3[index$iv$iv];
                                                    j$iv$iv$iv4 = j$iv$iv$iv3;
                                                    Intrinsics.checkNotNull(derivedState2, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                    previousValue3 = map2.get(derivedState2);
                                                    policy2 = derivedState2.getPolicy();
                                                    if (policy2 == null) {
                                                        policy2 = SnapshotStateKt.structuralEqualityPolicy();
                                                    }
                                                    SnapshotMutationPolicy<?> snapshotMutationPolicy9 = policy2;
                                                    element$iv$iv2 = element$iv$iv3;
                                                    snapshotMutationPolicy2 = snapshotMutationPolicy9;
                                                    if (snapshotMutationPolicy2.equivalent(derivedState2.getCurrentRecord().getCurrentValue(), previousValue3)) {
                                                        value$iv8 = scopeMap11.getMap().get(derivedState2);
                                                        if (value$iv8 != null) {
                                                            $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                            value$iv7 = value$iv3;
                                                            this_$iv$iv5 = this_$iv$iv3;
                                                        } else if (value$iv8 instanceof MutableScatterSet) {
                                                            ScatterSet this_$iv$iv16 = (MutableScatterSet) value$iv8;
                                                            k$iv$iv4 = this_$iv$iv16.elements;
                                                            m$iv$iv$iv4 = this_$iv$iv16.metadata;
                                                            lastIndex$iv$iv$iv4 = m$iv$iv$iv4.length - 2;
                                                            i$iv$iv$iv4 = 0;
                                                            if (0 <= lastIndex$iv$iv$iv4) {
                                                                while (true) {
                                                                    slot$iv$iv$iv4 = m$iv$iv$iv4[i$iv$iv$iv4];
                                                                    index$iv$iv2 = index$iv$iv;
                                                                    $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                                    value$iv7 = value$iv3;
                                                                    this_$iv$iv5 = this_$iv$iv3;
                                                                    $this$maskEmptyOrDeleted$iv$iv$iv$iv4 = ((~slot$iv$iv$iv4) << 7) & slot$iv$iv$iv4 & (-9187201950435737472L);
                                                                    if ($this$maskEmptyOrDeleted$iv$iv$iv$iv4 != -9187201950435737472L) {
                                                                        bitCount$iv$iv$iv4 = 8 - ((~(i$iv$iv$iv4 - lastIndex$iv$iv$iv4)) >>> 31);
                                                                        j$iv$iv$iv5 = 0;
                                                                        while (j$iv$iv$iv5 < bitCount$iv$iv$iv4) {
                                                                            value$iv$iv$iv$iv4 = slot$iv$iv$iv4 & 255;
                                                                            if (value$iv$iv$iv$iv4 < 128) {
                                                                                z2 = true;
                                                                            } else {
                                                                                z2 = false;
                                                                            }
                                                                            if (z2) {
                                                                                int index$iv$iv$iv12 = (i$iv$iv$iv4 << 3) + j$iv$iv$iv5;
                                                                                Object scope6 = k$iv$iv4[index$iv$iv$iv12];
                                                                                mutableScatterSet.add(scope6);
                                                                                hasValues3 = true;
                                                                            }
                                                                            slot$iv$iv$iv4 >>= 8;
                                                                            j$iv$iv$iv5++;
                                                                            snapshotMutationPolicy2 = snapshotMutationPolicy2;
                                                                        }
                                                                        snapshotMutationPolicy3 = snapshotMutationPolicy2;
                                                                        if (bitCount$iv$iv$iv4 == 8) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        snapshotMutationPolicy3 = snapshotMutationPolicy2;
                                                                    }
                                                                    if (i$iv$iv$iv4 != lastIndex$iv$iv$iv4) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i$iv$iv$iv4++;
                                                                    value$iv3 = value$iv7;
                                                                    this_$iv$iv3 = this_$iv$iv5;
                                                                    $i$f$forEachScopeOf3 = $i$f$forEachScopeOf5;
                                                                    index$iv$iv = index$iv$iv2;
                                                                    snapshotMutationPolicy2 = snapshotMutationPolicy3;
                                                                }
                                                            } else {
                                                                $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                                value$iv7 = value$iv3;
                                                                this_$iv$iv5 = this_$iv$iv3;
                                                            }
                                                        } else {
                                                            $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                            value$iv7 = value$iv3;
                                                            this_$iv$iv5 = this_$iv$iv3;
                                                            mutableScatterSet.add(value$iv8);
                                                            hasValues3 = true;
                                                        }
                                                    } else {
                                                        $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                        value$iv7 = value$iv3;
                                                        this_$iv$iv5 = this_$iv$iv3;
                                                        this.statesToReread.add(derivedState2);
                                                    }
                                                } else {
                                                    $this$forEach$iv$iv2 = $this$forEach$iv$iv3;
                                                    j$iv$iv$iv4 = j$iv$iv$iv3;
                                                    element$iv$iv2 = element$iv$iv3;
                                                    $i$f$forEachScopeOf5 = $i$f$forEachScopeOf3;
                                                    value$iv7 = value$iv3;
                                                    this_$iv$iv5 = this_$iv$iv3;
                                                }
                                                slot$iv$iv$iv3 >>= 8;
                                                j$iv$iv$iv3 = j$iv$iv$iv4 + 1;
                                                $this$forEach$iv$iv3 = $this$forEach$iv$iv2;
                                                element$iv$iv3 = element$iv$iv2;
                                                value$iv3 = value$iv7;
                                                this_$iv$iv3 = this_$iv$iv5;
                                                $i$f$forEachScopeOf3 = $i$f$forEachScopeOf5;
                                            }
                                            $this$forEach$iv$iv = $this$forEach$iv$iv3;
                                            element$iv$iv = element$iv$iv3;
                                            $i$f$forEachScopeOf4 = $i$f$forEachScopeOf3;
                                            value$iv6 = value$iv3;
                                            this_$iv$iv4 = this_$iv$iv3;
                                            if (bitCount$iv$iv$iv3 == 8) {
                                                break;
                                                break;
                                            }
                                        } else {
                                            $this$forEach$iv$iv = $this$forEach$iv$iv3;
                                            element$iv$iv = element$iv$iv3;
                                            $i$f$forEachScopeOf4 = $i$f$forEachScopeOf3;
                                            value$iv6 = value$iv3;
                                            this_$iv$iv4 = this_$iv$iv3;
                                        }
                                        if (i$iv$iv$iv3 != lastIndex$iv$iv$iv3) {
                                            break;
                                            break;
                                        }
                                        i$iv$iv$iv3++;
                                        i3 = i;
                                        scopeMap3 = scopeMap6;
                                        $i$f$forEach4 = $i$f$forEach;
                                        it2 = it;
                                        $this$forEach$iv$iv3 = $this$forEach$iv$iv;
                                        element$iv$iv3 = element$iv$iv;
                                        value$iv3 = value$iv6;
                                        this_$iv$iv3 = this_$iv$iv4;
                                        $i$f$forEachScopeOf3 = $i$f$forEachScopeOf4;
                                    }
                                } else {
                                    $this$forEach$iv$iv = $this$forEach$iv$iv3;
                                    $i$f$forEach = $i$f$forEach4;
                                    it = it2;
                                }
                                map = map2;
                                hasValues4 = hasValues3;
                            } else {
                                hasValues2 = hasValues4;
                                $this$forEach$iv$iv = $this$forEach$iv$iv3;
                                $i$f$forEach = $i$f$forEach4;
                                it = it2;
                                derivedState = (DerivedState) value$iv3;
                                previousValue = map2.get(derivedState);
                                policy = derivedState.getPolicy();
                                if (policy == null) {
                                    policy = SnapshotStateKt.structuralEqualityPolicy();
                                }
                                if (policy.equivalent(derivedState.getCurrentRecord().getCurrentValue(), previousValue)) {
                                    scopeMap4 = scopeMap11;
                                    value$iv4 = scopeMap4.getMap().get(derivedState);
                                    if (value$iv4 != null) {
                                        map = map2;
                                    } else if (value$iv4 instanceof MutableScatterSet) {
                                        this_$iv$iv = (MutableScatterSet) value$iv4;
                                        k$iv$iv2 = this_$iv$iv.elements;
                                        m$iv$iv$iv2 = this_$iv$iv.metadata;
                                        map = map2;
                                        lastIndex$iv$iv$iv2 = m$iv$iv$iv2.length - 2;
                                        i$iv$iv$iv2 = 0;
                                        if (0 <= lastIndex$iv$iv$iv2) {
                                            while (true) {
                                                slot$iv$iv$iv2 = m$iv$iv$iv2[i$iv$iv$iv2];
                                                snapshotMutationPolicy = policy;
                                                scopeMap5 = scopeMap4;
                                                value$iv5 = value$iv4;
                                                this_$iv$iv2 = this_$iv$iv;
                                                $this$maskEmptyOrDeleted$iv$iv$iv$iv2 = ((~slot$iv$iv$iv2) << 7) & slot$iv$iv$iv2 & (-9187201950435737472L);
                                                if ($this$maskEmptyOrDeleted$iv$iv$iv$iv2 != -9187201950435737472L) {
                                                    bitCount$iv$iv$iv2 = 8 - ((~(i$iv$iv$iv2 - lastIndex$iv$iv$iv2)) >>> 31);
                                                    j$iv$iv$iv2 = 0;
                                                    while (j$iv$iv$iv2 < bitCount$iv$iv$iv2) {
                                                        value$iv$iv$iv$iv2 = slot$iv$iv$iv2 & 255;
                                                        if (value$iv$iv$iv$iv2 < 128) {
                                                            $i$f$isFull = 1;
                                                        } else {
                                                            $i$f$isFull = 0;
                                                        }
                                                        if ($i$f$isFull != 0) {
                                                            int index$iv$iv$iv13 = (i$iv$iv$iv2 << 3) + j$iv$iv$iv2;
                                                            mutableScatterSet.add(k$iv$iv2[index$iv$iv$iv13]);
                                                            hasValues2 = true;
                                                        }
                                                        slot$iv$iv$iv2 >>= 8;
                                                        j$iv$iv$iv2++;
                                                        previousValue = previousValue;
                                                    }
                                                    previousValue2 = previousValue;
                                                    if (bitCount$iv$iv$iv2 == 8) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    previousValue2 = previousValue;
                                                }
                                                if (i$iv$iv$iv2 != lastIndex$iv$iv$iv2) {
                                                    break;
                                                    break;
                                                }
                                                i$iv$iv$iv2++;
                                                policy = snapshotMutationPolicy;
                                                scopeMap4 = scopeMap5;
                                                value$iv4 = value$iv5;
                                                this_$iv$iv = this_$iv$iv2;
                                                previousValue = previousValue2;
                                            }
                                        }
                                    } else {
                                        map = map2;
                                        mutableScatterSet.add(value$iv4);
                                        hasValues2 = true;
                                    }
                                } else {
                                    map = map2;
                                    this.statesToReread.add(derivedState);
                                }
                                hasValues4 = hasValues2;
                            }
                        } else {
                            map = map2;
                            $this$forEach$iv$iv = $this$forEach$iv$iv3;
                            $i$f$forEach = $i$f$forEach4;
                            it = it2;
                        }
                        scopeMap = scopeMap11;
                        $i$f$forEachScopeOf = 0;
                        value$iv = scopeMap.getMap().get(element$iv$iv3);
                        if (value$iv == null) {
                            if (value$iv instanceof MutableScatterSet) {
                                ScatterSet this_$iv$iv17 = (MutableScatterSet) value$iv;
                                k$iv$iv = this_$iv$iv17.elements;
                                m$iv$iv$iv = this_$iv$iv17.metadata;
                                lastIndex$iv$iv$iv = m$iv$iv$iv.length - 2;
                                i$iv$iv$iv = 0;
                                if (0 <= lastIndex$iv$iv$iv) {
                                    while (true) {
                                        slot$iv$iv$iv = m$iv$iv$iv[i$iv$iv$iv];
                                        hasValues = hasValues4;
                                        scopeMap2 = scopeMap;
                                        $i$f$forEachScopeOf2 = $i$f$forEachScopeOf;
                                        value$iv2 = value$iv;
                                        $this$maskEmptyOrDeleted$iv$iv$iv$iv = ((~slot$iv$iv$iv) << 7) & slot$iv$iv$iv & (-9187201950435737472L);
                                        if ($this$maskEmptyOrDeleted$iv$iv$iv$iv != -9187201950435737472L) {
                                            bitCount$iv$iv$iv = 8 - ((~(i$iv$iv$iv - lastIndex$iv$iv$iv)) >>> 31);
                                            while (j$iv$iv$iv < bitCount$iv$iv$iv) {
                                                value$iv$iv$iv$iv = slot$iv$iv$iv & 255;
                                                if (value$iv$iv$iv$iv < 128) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (z) {
                                                    int index$iv$iv$iv14 = (i$iv$iv$iv << 3) + j$iv$iv$iv;
                                                    Object scope7 = k$iv$iv[index$iv$iv$iv14];
                                                    mutableScatterSet.add(scope7);
                                                    hasValues = true;
                                                }
                                                slot$iv$iv$iv >>= 8;
                                            }
                                            if (bitCount$iv$iv$iv == 8) {
                                                hasValues4 = hasValues;
                                                break;
                                                break;
                                            }
                                            hasValues4 = hasValues;
                                        } else {
                                            hasValues4 = hasValues;
                                        }
                                        if (i$iv$iv$iv != lastIndex$iv$iv$iv) {
                                            break;
                                            break;
                                        }
                                        i$iv$iv$iv++;
                                        scopeMap = scopeMap2;
                                        $i$f$forEachScopeOf = $i$f$forEachScopeOf2;
                                        value$iv = value$iv2;
                                    }
                                }
                            } else {
                                mutableScatterSet.add(value$iv);
                                hasValues4 = true;
                            }
                        }
                    }
                    scopeMap10 = scopeMap10;
                    map2 = map;
                    $i$f$forEach4 = $i$f$forEach;
                    it2 = it;
                    $this$forEach$iv$iv3 = $this$forEach$iv$iv;
                }
            }
            if (this.statesToReread.isNotEmpty()) {
                MutableVector<DerivedState<?>> mutableVector = this.statesToReread;
                int size$iv = mutableVector.getSize();
                if (size$iv > 0) {
                    int i$iv = 0;
                    Object[] content$iv = mutableVector.getContent();
                    do {
                        rereadDerivedState((DerivedState) content$iv[i$iv]);
                        i$iv++;
                    } while (i$iv < size$iv);
                }
                this.statesToReread.clear();
            }
            return hasValues4;
        }

        public final void rereadDerivedState(DerivedState<?> derivedState) {
            Object value$iv;
            ScatterSet this_$iv$iv;
            MutableObjectIntMap<Object> mutableObjectIntMap;
            MutableScatterMap<Object, MutableObjectIntMap<Object>> mutableScatterMap = this.scopeToValues;
            int token = SnapshotKt.currentSnapshot().getId();
            ScopeMap<Object, Object> scopeMap = this.valueToScopes;
            int $i$f$forEachScopeOf = 0;
            Object value$iv2 = scopeMap.getMap().get(derivedState);
            if (value$iv2 == null) {
                return;
            }
            if (!(value$iv2 instanceof MutableScatterSet)) {
                MutableObjectIntMap<Object> mutableObjectIntMap2 = mutableScatterMap.get(value$iv2);
                if (mutableObjectIntMap2 == null) {
                    mutableObjectIntMap2 = new MutableObjectIntMap<>(0, 1, null);
                    mutableScatterMap.set(value$iv2, mutableObjectIntMap2);
                    Unit unit = Unit.INSTANCE;
                }
                recordRead(derivedState, token, value$iv2, mutableObjectIntMap2);
                return;
            }
            ScatterSet this_$iv$iv2 = (MutableScatterSet) value$iv2;
            int $i$f$forEach = 0;
            Object[] k$iv$iv = this_$iv$iv2.elements;
            long[] m$iv$iv$iv = this_$iv$iv2.metadata;
            int lastIndex$iv$iv$iv = m$iv$iv$iv.length - 2;
            int i$iv$iv$iv = 0;
            if (0 > lastIndex$iv$iv$iv) {
                return;
            }
            while (true) {
                long slot$iv$iv$iv = m$iv$iv$iv[i$iv$iv$iv];
                int $i$f$forEach2 = $i$f$forEach;
                ScopeMap<Object, Object> scopeMap2 = scopeMap;
                int $i$f$forEachScopeOf2 = $i$f$forEachScopeOf;
                if ((((~slot$iv$iv$iv) << 7) & slot$iv$iv$iv & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i = 8;
                    int bitCount$iv$iv$iv = 8 - ((~(i$iv$iv$iv - lastIndex$iv$iv$iv)) >>> 31);
                    int j$iv$iv$iv = 0;
                    while (j$iv$iv$iv < bitCount$iv$iv$iv) {
                        long value$iv$iv$iv$iv = slot$iv$iv$iv & 255;
                        int $i$f$isFull = value$iv$iv$iv$iv < 128 ? 1 : 0;
                        if ($i$f$isFull != 0) {
                            int index$iv$iv$iv = (i$iv$iv$iv << 3) + j$iv$iv$iv;
                            Object scope = k$iv$iv[index$iv$iv$iv];
                            MutableObjectIntMap<Object> mutableObjectIntMap3 = mutableScatterMap.get(scope);
                            if (mutableObjectIntMap3 == null) {
                                mutableObjectIntMap = new MutableObjectIntMap<>(0, 1, null);
                                mutableScatterMap.set(scope, mutableObjectIntMap);
                                Unit unit2 = Unit.INSTANCE;
                            } else {
                                mutableObjectIntMap = mutableObjectIntMap3;
                            }
                            recordRead(derivedState, token, scope, mutableObjectIntMap);
                        } else {
                            value$iv2 = value$iv2;
                            this_$iv$iv2 = this_$iv$iv2;
                            j$iv$iv$iv = j$iv$iv$iv;
                        }
                        slot$iv$iv$iv >>= i;
                        j$iv$iv$iv++;
                        i = i;
                        value$iv2 = value$iv2;
                        this_$iv$iv2 = this_$iv$iv2;
                    }
                    value$iv = value$iv2;
                    this_$iv$iv = this_$iv$iv2;
                    if (bitCount$iv$iv$iv != i) {
                        return;
                    }
                } else {
                    value$iv = value$iv2;
                    this_$iv$iv = this_$iv$iv2;
                }
                if (i$iv$iv$iv == lastIndex$iv$iv$iv) {
                    return;
                }
                i$iv$iv$iv++;
                scopeMap = scopeMap2;
                $i$f$forEachScopeOf = $i$f$forEachScopeOf2;
                $i$f$forEach = $i$f$forEach2;
                value$iv2 = value$iv;
                this_$iv$iv2 = this_$iv$iv;
            }
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0069 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x006b A[LOOP:0: B:4:0x0018->B:19:0x006b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:25:0x0075 A[EDGE_INSN: B:25:0x0075->B:22:0x0075 BREAK  A[LOOP:0: B:4:0x0018->B:19:0x006b], SYNTHETIC] */
        public final void notifyInvalidatedScopes() {
            MutableScatterSet<Object> mutableScatterSet;
            MutableScatterSet<Object> mutableScatterSet2 = this.invalidated;
            MutableScatterSet<Object> this_$iv = mutableScatterSet2;
            Function1<Object, Unit> function1 = this.onChanged;
            Object[] k$iv = this_$iv.elements;
            long[] m$iv$iv = this_$iv.metadata;
            int lastIndex$iv$iv = m$iv$iv.length - 2;
            int i$iv$iv = 0;
            if (0 <= lastIndex$iv$iv) {
                while (true) {
                    long slot$iv$iv = m$iv$iv[i$iv$iv];
                    mutableScatterSet = mutableScatterSet2;
                    if ((((~slot$iv$iv) << 7) & slot$iv$iv & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i$iv$iv != lastIndex$iv$iv) {
                            break;
                            break;
                        } else {
                            i$iv$iv++;
                            mutableScatterSet2 = mutableScatterSet;
                        }
                    } else {
                        int i = 8;
                        int bitCount$iv$iv = 8 - ((~(i$iv$iv - lastIndex$iv$iv)) >>> 31);
                        int j$iv$iv = 0;
                        while (j$iv$iv < bitCount$iv$iv) {
                            long value$iv$iv$iv = 255 & slot$iv$iv;
                            if (value$iv$iv$iv < 128) {
                                int index$iv$iv = (i$iv$iv << 3) + j$iv$iv;
                                function1.invoke(k$iv[index$iv$iv]);
                            }
                            slot$iv$iv >>= i;
                            j$iv$iv++;
                            i = i;
                        }
                        if (bitCount$iv$iv != i) {
                            break;
                        }
                        if (i$iv$iv != lastIndex$iv$iv) {
                            break;
                        }
                        i$iv$iv++;
                        mutableScatterSet2 = mutableScatterSet;
                    }
                }
            } else {
                mutableScatterSet = mutableScatterSet2;
            }
            mutableScatterSet.clear();
        }
    }
}
