package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.compose.runtime.DerivedSnapshotState, reason: from toString */
/* JADX INFO: compiled from: DerivedState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001'B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001eJ:\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002J\b\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u0015H\u0016J\b\u0010&\u001a\u00020#H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00018\u00008G¢\u0006\f\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011¨\u0006("}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/DerivedState;", "calculation", "Lkotlin/Function0;", "policy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SnapshotMutationPolicy;)V", "currentRecord", "Landroidx/compose/runtime/DerivedState$Record;", "getCurrentRecord", "()Landroidx/compose/runtime/DerivedState$Record;", "debuggerDisplayValue", "getDebuggerDisplayValue$annotations", "()V", "getDebuggerDisplayValue", "()Ljava/lang/Object;", "first", "Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", "firstStateRecord", "Landroidx/compose/runtime/snapshots/StateRecord;", "getFirstStateRecord", "()Landroidx/compose/runtime/snapshots/StateRecord;", "getPolicy", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "value", "getValue", "current", "snapshot", "Landroidx/compose/runtime/snapshots/Snapshot;", "readable", "forceDependencyReads", "", "displayValue", "", "prependStateRecord", "", "toString", "ResultRecord", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DerivedState<T> extends StateObjectImpl implements androidx.compose.runtime.DerivedState<T> {
    private final Function0<T> calculation;
    private ResultRecord<T> first = new ResultRecord<>();
    private final SnapshotMutationPolicy<T> policy;

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
    }

    @Override // androidx.compose.runtime.DerivedState
    public SnapshotMutationPolicy<T> getPolicy() {
        return this.policy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DerivedState(Function0<? extends T> function0, SnapshotMutationPolicy<T> snapshotMutationPolicy) {
        this.calculation = function0;
        this.policy = snapshotMutationPolicy;
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.DerivedSnapshotState$ResultRecord */
    /* JADX INFO: compiled from: DerivedState.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 +*\u0004\b\u0001\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001+B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0002H\u0016J\b\u0010#\u001a\u00020\u0002H\u0016J\u001a\u0010$\u001a\u00020%2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030'2\u0006\u0010(\u001a\u00020)J\u001a\u0010*\u001a\u00020\u00152\n\u0010&\u001a\u0006\u0012\u0002\b\u00030'2\u0006\u0010(\u001a\u00020)R\u0014\u0010\u0005\u001a\u00028\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019¨\u0006,"}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/DerivedState$Record;", "()V", "currentValue", "getCurrentValue", "()Ljava/lang/Object;", "dependencies", "Landroidx/collection/ObjectIntMap;", "Landroidx/compose/runtime/snapshots/StateObject;", "getDependencies", "()Landroidx/collection/ObjectIntMap;", "setDependencies", "(Landroidx/collection/ObjectIntMap;)V", "result", "", "getResult", "setResult", "(Ljava/lang/Object;)V", "resultHash", "", "getResultHash", "()I", "setResultHash", "(I)V", "validSnapshotId", "getValidSnapshotId", "setValidSnapshotId", "validSnapshotWriteCount", "getValidSnapshotWriteCount", "setValidSnapshotWriteCount", "assign", "", "value", "create", "isValid", "", "derivedState", "Landroidx/compose/runtime/DerivedState;", "snapshot", "Landroidx/compose/runtime/snapshots/Snapshot;", "readableHash", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ResultRecord<T> extends StateRecord implements androidx.compose.runtime.DerivedState.Record<T> {
        private ObjectIntMap<StateObject> dependencies = ObjectIntMapKt.emptyObjectIntMap();
        private Object result = Unset;
        private int resultHash;
        private int validSnapshotId;
        private int validSnapshotWriteCount;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final Object Unset = new Object();

        /* JADX INFO: renamed from: androidx.compose.runtime.DerivedSnapshotState$ResultRecord$Companion, reason: from kotlin metadata */
        /* JADX INFO: compiled from: DerivedState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord$Companion;", "", "()V", "Unset", "getUnset", "()Ljava/lang/Object;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Object getUnset() {
                return ResultRecord.Unset;
            }
        }

        public final int getValidSnapshotId() {
            return this.validSnapshotId;
        }

        public final void setValidSnapshotId(int i) {
            this.validSnapshotId = i;
        }

        public final int getValidSnapshotWriteCount() {
            return this.validSnapshotWriteCount;
        }

        public final void setValidSnapshotWriteCount(int i) {
            this.validSnapshotWriteCount = i;
        }

        @Override // androidx.compose.runtime.DerivedState.Record
        public ObjectIntMap<StateObject> getDependencies() {
            return this.dependencies;
        }

        public void setDependencies(ObjectIntMap<StateObject> objectIntMap) {
            this.dependencies = objectIntMap;
        }

        public final Object getResult() {
            return this.result;
        }

        public final void setResult(Object obj) {
            this.result = obj;
        }

        public final int getResultHash() {
            return this.resultHash;
        }

        public final void setResultHash(int i) {
            this.resultHash = i;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public void assign(StateRecord value) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            ResultRecord other = (ResultRecord) value;
            setDependencies(other.getDependencies());
            this.result = other.result;
            this.resultHash = other.resultHash;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public StateRecord create() {
            return new ResultRecord();
        }

        public final boolean isValid(androidx.compose.runtime.DerivedState<?> derivedState, Snapshot snapshot) {
            boolean isValid;
            int i;
            Object lock$iv$iv = SnapshotKt.getLock();
            synchronized (lock$iv$iv) {
                isValid = false;
                i = (this.validSnapshotId == snapshot.getId() && this.validSnapshotWriteCount == snapshot.getWriteCount()) ? 0 : 1;
            }
            if (this.result != Unset && (i == 0 || this.resultHash == readableHash(derivedState, snapshot))) {
                isValid = true;
            }
            if (isValid && i != 0) {
                Object lock$iv$iv2 = SnapshotKt.getLock();
                synchronized (lock$iv$iv2) {
                    this.validSnapshotId = snapshot.getId();
                    this.validSnapshotWriteCount = snapshot.getWriteCount();
                    Unit unit = Unit.INSTANCE;
                }
            }
            return isValid;
        }

        /* JADX WARN: Code duplicated, block: B:70:0x0158  */
        public final int readableHash(androidx.compose.runtime.DerivedState<?> derivedState, Snapshot snapshot) throws Throwable {
            ObjectIntMap<StateObject> dependencies;
            MutableVector<DerivedStateObserver> mutableVector;
            MutableVector<DerivedStateObserver> mutableVector2;
            int size$iv$iv;
            int i$iv$iv;
            Object[] content$iv$iv;
            int i;
            int i2;
            int readLevel;
            int hash = 7;
            Object lock$iv$iv = SnapshotKt.getLock();
            synchronized (lock$iv$iv) {
                dependencies = getDependencies();
            }
            if (dependencies.isNotEmpty()) {
                int $i$f$notifyObservers = 0;
                MutableVector<DerivedStateObserver> mutableVectorDerivedStateObservers = SnapshotStateKt.derivedStateObservers();
                int size$iv$iv2 = mutableVectorDerivedStateObservers.getSize();
                if (size$iv$iv2 > 0) {
                    int i$iv$iv2 = 0;
                    Object[] content$iv$iv2 = mutableVectorDerivedStateObservers.getContent();
                    do {
                        DerivedStateObserver it$iv = (DerivedStateObserver) content$iv$iv2[i$iv$iv2];
                        it$iv.start(derivedState);
                        i$iv$iv2++;
                    } while (i$iv$iv2 < size$iv$iv2);
                }
                int i3 = 0;
                ObjectIntMap<StateObject> objectIntMap = dependencies;
                try {
                    Object[] k$iv = objectIntMap.keys;
                    int[] v$iv = objectIntMap.values;
                    long[] m$iv$iv = objectIntMap.metadata;
                    int lastIndex$iv$iv = m$iv$iv.length - 2;
                    int i$iv$iv3 = 0;
                    if (0 > lastIndex$iv$iv) {
                        mutableVector = mutableVectorDerivedStateObservers;
                        break;
                    }
                    while (true) {
                        try {
                            long slot$iv$iv = m$iv$iv[i$iv$iv3];
                            int hash2 = hash;
                            int $i$f$notifyObservers2 = $i$f$notifyObservers;
                            mutableVector = mutableVectorDerivedStateObservers;
                            ObjectIntMap<StateObject> objectIntMap2 = objectIntMap;
                            long $this$maskEmptyOrDeleted$iv$iv$iv = ((~slot$iv$iv) << 7) & slot$iv$iv & (-9187201950435737472L);
                            if ($this$maskEmptyOrDeleted$iv$iv$iv != -9187201950435737472L) {
                                int i4 = 8;
                                int bitCount$iv$iv = 8 - ((~(i$iv$iv3 - lastIndex$iv$iv)) >>> 31);
                                int j$iv$iv = 0;
                                while (j$iv$iv < bitCount$iv$iv) {
                                    long value$iv$iv$iv = slot$iv$iv & 255;
                                    if (value$iv$iv$iv < 128) {
                                        int index$iv$iv = (i$iv$iv3 << 3) + j$iv$iv;
                                        try {
                                            Object obj = k$iv[index$iv$iv];
                                            int readLevel2 = v$iv[index$iv$iv];
                                            StateObject stateObject = (StateObject) obj;
                                            i2 = i4;
                                            readLevel = j$iv$iv;
                                            if (readLevel2 == 1) {
                                                StateRecord record = stateObject instanceof DerivedState ? ((DerivedState) stateObject).current(snapshot) : SnapshotKt.current(stateObject.getFirstStateRecord(), snapshot);
                                                hash2 = (((hash2 * 31) + ActualJvm_jvmKt.identityHashCode(record)) * 31) + record.getSnapshotId();
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            mutableVector2 = mutableVector;
                                            size$iv$iv = mutableVector2.getSize();
                                            if (size$iv$iv > 0) {
                                                i$iv$iv = 0;
                                                content$iv$iv = mutableVector2.getContent();
                                                do {
                                                    DerivedStateObserver it$iv2 = (DerivedStateObserver) content$iv$iv[i$iv$iv];
                                                    it$iv2.done(derivedState);
                                                    i$iv$iv++;
                                                } while (i$iv$iv < size$iv$iv);
                                            }
                                            throw th;
                                        }
                                    } else {
                                        i2 = i4;
                                        readLevel = j$iv$iv;
                                    }
                                    slot$iv$iv >>= i2;
                                    j$iv$iv = readLevel + 1;
                                    i3 = i3;
                                    i4 = i2;
                                }
                                i = i3;
                                if (bitCount$iv$iv != i4) {
                                    hash = hash2;
                                    break;
                                }
                                hash = hash2;
                            } else {
                                i = i3;
                                hash = hash2;
                            }
                            if (i$iv$iv3 == lastIndex$iv$iv) {
                                break;
                            }
                            i$iv$iv3++;
                            mutableVectorDerivedStateObservers = mutableVector;
                            objectIntMap = objectIntMap2;
                            $i$f$notifyObservers = $i$f$notifyObservers2;
                            i3 = i;
                        } catch (Throwable th2) {
                            th = th2;
                            mutableVector = mutableVectorDerivedStateObservers;
                        }
                    }
                    try {
                        Unit unit = Unit.INSTANCE;
                        MutableVector<DerivedStateObserver> mutableVector3 = mutableVector;
                        int size$iv$iv3 = mutableVector3.getSize();
                        if (size$iv$iv3 > 0) {
                            int i$iv$iv4 = 0;
                            Object[] content$iv$iv3 = mutableVector3.getContent();
                            do {
                                DerivedStateObserver it$iv3 = (DerivedStateObserver) content$iv$iv3[i$iv$iv4];
                                it$iv3.done(derivedState);
                                i$iv$iv4++;
                            } while (i$iv$iv4 < size$iv$iv3);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        mutableVector2 = mutableVector;
                        size$iv$iv = mutableVector2.getSize();
                        if (size$iv$iv > 0) {
                            i$iv$iv = 0;
                            content$iv$iv = mutableVector2.getContent();
                            do {
                                DerivedStateObserver it$iv4 = (DerivedStateObserver) content$iv$iv[i$iv$iv];
                                it$iv4.done(derivedState);
                                i$iv$iv++;
                            } while (i$iv$iv < size$iv$iv);
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    mutableVector = mutableVectorDerivedStateObservers;
                }
            }
            return hash;
        }

        @Override // androidx.compose.runtime.DerivedState.Record
        public T getCurrentValue() {
            return (T) this.result;
        }
    }

    public final StateRecord current(Snapshot snapshot) {
        return currentRecord((ResultRecord) SnapshotKt.current(this.first, snapshot), snapshot, false, this.calculation);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0268 A[Catch: all -> 0x02ce, TRY_LEAVE, TryCatch #7 {, blocks: (B:96:0x022b, B:98:0x023e, B:100:0x0244, B:106:0x0256, B:107:0x0268), top: B:157:0x022b }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0119 A[EDGE_INSN: B:160:0x0119->B:47:0x0119 BREAK  A[LOOP:1: B:23:0x0085->B:44:0x0104], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0119 A[EDGE_INSN: B:161:0x0119->B:47:0x0119 BREAK  A[LOOP:1: B:23:0x0085->B:44:0x0104], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0085 A[Catch: all -> 0x0147, LOOP:1: B:23:0x0085->B:44:0x0104, LOOP_START, PHI: r3 r4 r5 r6 r7
  0x0085: PHI (r3v18 int) = (r3v16 int), (r3v19 int) binds: [B:22:0x0083, B:44:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r4v17 java.lang.Object[]) = (r4v15 java.lang.Object[]), (r4v21 java.lang.Object[]) binds: [B:22:0x0083, B:44:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r5v7 int[]) = (r5v3 int[]), (r5v8 int[]) binds: [B:22:0x0083, B:44:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r6v10 int) = (r6v3 int), (r6v14 int) binds: [B:22:0x0083, B:44:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r7v10 androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedStateObserver>) = 
  (r7v4 androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedStateObserver>)
  (r7v11 androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedStateObserver>)
 binds: [B:22:0x0083, B:44:0x0104] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x0147, blocks: (B:21:0x006f, B:23:0x0085), top: B:149:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e1 A[Catch: all -> 0x0145, TryCatch #2 {all -> 0x0145, blocks: (B:34:0x00ca, B:36:0x00e1, B:40:0x00f5, B:47:0x0119, B:44:0x0104), top: B:147:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:43:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0104 A[Catch: all -> 0x0145, LOOP:1: B:23:0x0085->B:44:0x0104, LOOP_END, TryCatch #2 {all -> 0x0145, blocks: (B:34:0x00ca, B:36:0x00e1, B:40:0x00f5, B:47:0x0119, B:44:0x0104), top: B:147:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0110  */
    /* JADX WARN: Code duplicated, block: B:50:0x012d  */
    /* JADX WARN: Code duplicated, block: B:64:0x015a  */
    /* JADX WARN: Multi-variable type inference failed */
    private final ResultRecord<T> currentRecord(ResultRecord<T> readable, Snapshot snapshot, boolean forceDependencyReads, Function0<? extends T> calculation) throws Throwable {
        Object obj;
        ResultRecord<T> resultRecord;
        MutableVector<DerivedStateObserver> mutableVector;
        MutableVector<DerivedStateObserver> mutableVector2;
        int size;
        int i;
        DerivedStateObserver[] content;
        IntRef intRef;
        int element;
        Object[] objArr;
        int[] iArr;
        long[] jArr;
        int length;
        int i2;
        MutableVector<DerivedStateObserver> mutableVector3;
        int size2;
        int i3;
        DerivedStateObserver[] content2;
        long j;
        Object[] objArr2;
        int[] iArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        StateObject stateObject;
        Function1<Object, Unit> readObserver;
        if (readable.isValid(this, snapshot)) {
            if (forceDependencyReads) {
                int i9 = 0;
                MutableVector<DerivedStateObserver> mutableVectorDerivedStateObservers = SnapshotStateKt.derivedStateObservers();
                int size3 = mutableVectorDerivedStateObservers.getSize();
                if (size3 > 0) {
                    int i10 = 0;
                    DerivedStateObserver[] content3 = mutableVectorDerivedStateObservers.getContent();
                    do {
                        content3[i10].start(this);
                        i10++;
                    } while (i10 < size3);
                }
                try {
                    ObjectIntMap<StateObject> dependencies = readable.getDependencies();
                    IntRef intRef2 = (IntRef) SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel.get();
                    if (intRef2 == null) {
                        try {
                            intRef2 = new IntRef(0);
                            SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel.set(intRef2);
                            intRef = intRef2;
                            element = intRef.getElement();
                            objArr = dependencies.keys;
                            try {
                                iArr = dependencies.values;
                                jArr = dependencies.metadata;
                                length = jArr.length - 2;
                                i2 = 0;
                                if (0 <= length) {
                                    while (true) {
                                        j = jArr[i2];
                                        objArr2 = objArr;
                                        iArr2 = iArr;
                                        i4 = i9;
                                        mutableVector = mutableVectorDerivedStateObservers;
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            if (i2 != length) {
                                                break;
                                                break;
                                            }
                                            i2++;
                                            i9 = i4;
                                            mutableVectorDerivedStateObservers = mutableVector;
                                            objArr = objArr2;
                                            iArr = iArr2;
                                        } else {
                                            i5 = 8;
                                            i6 = 8 - ((~(i2 - length)) >>> 31);
                                            i7 = 0;
                                            while (i7 < i6) {
                                                if ((j & 255) < 128) {
                                                    i8 = 1;
                                                } else {
                                                    i8 = 0;
                                                }
                                                if (i8 != 0) {
                                                    int i11 = (i2 << 3) + i7;
                                                    try {
                                                        stateObject = (StateObject) objArr2[i11];
                                                        intRef.setElement(element + iArr2[i11]);
                                                        readObserver = snapshot.getReadObserver();
                                                        if (readObserver != null) {
                                                            readObserver.invoke(stateObject);
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        mutableVector2 = mutableVector;
                                                        size = mutableVector2.getSize();
                                                        if (size > 0) {
                                                            i = 0;
                                                            content = mutableVector2.getContent();
                                                            do {
                                                                content[i].done(this);
                                                                i++;
                                                            } while (i < size);
                                                        }
                                                        throw th;
                                                    }
                                                } else {
                                                    i7 = i7;
                                                }
                                                j >>= i5;
                                                i7++;
                                                i5 = i5;
                                            }
                                            if (i6 == i5) {
                                                break;
                                            }
                                            if (i2 != length) {
                                                break;
                                            }
                                            i2++;
                                            i9 = i4;
                                            mutableVectorDerivedStateObservers = mutableVector;
                                            objArr = objArr2;
                                            iArr = iArr2;
                                        }
                                    }
                                } else {
                                    mutableVector = mutableVectorDerivedStateObservers;
                                }
                                intRef.setElement(element);
                                Unit unit = Unit.INSTANCE;
                                mutableVector3 = mutableVector;
                                size2 = mutableVector3.getSize();
                                if (size2 > 0) {
                                    i3 = 0;
                                    content2 = mutableVector3.getContent();
                                    do {
                                        content2[i3].done(this);
                                        i3++;
                                    } while (i3 < size2);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                mutableVector = mutableVectorDerivedStateObservers;
                                mutableVector2 = mutableVector;
                                size = mutableVector2.getSize();
                                if (size > 0) {
                                    i = 0;
                                    content = mutableVector2.getContent();
                                    do {
                                        content[i].done(this);
                                        i++;
                                    } while (i < size);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            mutableVector = mutableVectorDerivedStateObservers;
                            mutableVector2 = mutableVector;
                            size = mutableVector2.getSize();
                            if (size > 0) {
                                i = 0;
                                content = mutableVector2.getContent();
                                do {
                                    content[i].done(this);
                                    i++;
                                } while (i < size);
                            }
                            throw th;
                        }
                    } else {
                        intRef = intRef2;
                        element = intRef.getElement();
                        objArr = dependencies.keys;
                        iArr = dependencies.values;
                        jArr = dependencies.metadata;
                        length = jArr.length - 2;
                        i2 = 0;
                        if (0 <= length) {
                            while (true) {
                                j = jArr[i2];
                                objArr2 = objArr;
                                iArr2 = iArr;
                                i4 = i9;
                                mutableVector = mutableVectorDerivedStateObservers;
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    if (i2 != length) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                    i9 = i4;
                                    mutableVectorDerivedStateObservers = mutableVector;
                                    objArr = objArr2;
                                    iArr = iArr2;
                                } else {
                                    i5 = 8;
                                    i6 = 8 - ((~(i2 - length)) >>> 31);
                                    i7 = 0;
                                    while (i7 < i6) {
                                        if ((j & 255) < 128) {
                                            i8 = 1;
                                        } else {
                                            i8 = 0;
                                        }
                                        if (i8 != 0) {
                                            int i12 = (i2 << 3) + i7;
                                            stateObject = (StateObject) objArr2[i12];
                                            intRef.setElement(element + iArr2[i12]);
                                            readObserver = snapshot.getReadObserver();
                                            if (readObserver != null) {
                                                readObserver.invoke(stateObject);
                                            }
                                        } else {
                                            i7 = i7;
                                        }
                                        j >>= i5;
                                        i7++;
                                        i5 = i5;
                                    }
                                    if (i6 == i5) {
                                        break;
                                        break;
                                    }
                                    if (i2 != length) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                    i9 = i4;
                                    mutableVectorDerivedStateObservers = mutableVector;
                                    objArr = objArr2;
                                    iArr = iArr2;
                                }
                            }
                        } else {
                            mutableVector = mutableVectorDerivedStateObservers;
                        }
                        intRef.setElement(element);
                        Unit unit2 = Unit.INSTANCE;
                        mutableVector3 = mutableVector;
                        size2 = mutableVector3.getSize();
                        if (size2 > 0) {
                            i3 = 0;
                            content2 = mutableVector3.getContent();
                            do {
                                content2[i3].done(this);
                                i3++;
                            } while (i3 < size2);
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            return readable;
        }
        final MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap(0, 1, null);
        IntRef intRef3 = (IntRef) SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel.get();
        if (intRef3 == null) {
            intRef3 = new IntRef(0);
            SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel.set(intRef3);
        }
        final IntRef intRef4 = intRef3;
        final int element2 = intRef4.getElement();
        MutableVector<DerivedStateObserver> mutableVectorDerivedStateObservers2 = SnapshotStateKt.derivedStateObservers();
        int size4 = mutableVectorDerivedStateObservers2.getSize();
        if (size4 > 0) {
            int i13 = 0;
            DerivedStateObserver[] content4 = mutableVectorDerivedStateObservers2.getContent();
            do {
                content4[i13].start(this);
                i13++;
            } while (i13 < size4);
        }
        try {
            intRef4.setElement(element2 + 1);
            try {
                Object objObserve = Snapshot.INSTANCE.observe(new Function1<Object, Unit>(this) { // from class: androidx.compose.runtime.DerivedSnapshotState$currentRecord$result$1$1$result$1
                    final /* synthetic */ DerivedState<T> this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.this$0 = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Object p1) {
                        invoke2(p1);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object it) {
                        if (it == this.this$0) {
                            throw new IllegalStateException("A derived state calculation cannot read itself".toString());
                        }
                        if (it instanceof StateObject) {
                            int readNestedLevel = intRef4.getElement();
                            mutableObjectIntMap.set(it, Math.min(readNestedLevel - element2, mutableObjectIntMap.getOrDefault(it, Integer.MAX_VALUE)));
                        }
                    }
                }, null, calculation);
                intRef4.setElement(element2);
                MutableVector<DerivedStateObserver> mutableVector4 = mutableVectorDerivedStateObservers2;
                int size5 = mutableVector4.getSize();
                if (size5 > 0) {
                    int i14 = 0;
                    DerivedStateObserver[] content5 = mutableVector4.getContent();
                    while (true) {
                        MutableVector<DerivedStateObserver> mutableVector5 = mutableVector4;
                        obj = objObserve;
                        content5[i14].done(this);
                        i14++;
                        if (i14 >= size5) {
                            break;
                        }
                        mutableVector4 = mutableVector5;
                        objObserve = obj;
                    }
                } else {
                    obj = objObserve;
                }
                Object obj2 = obj;
                synchronized (SnapshotKt.getLock()) {
                    Snapshot current = Snapshot.INSTANCE.getCurrent();
                    if (readable.getResult() == ResultRecord.INSTANCE.getUnset()) {
                        resultRecord = (ResultRecord) SnapshotKt.newWritableRecord(this.first, this, current);
                        resultRecord.setDependencies(mutableObjectIntMap);
                        resultRecord.setResultHash(resultRecord.readableHash(this, current));
                        resultRecord.setResult(obj2);
                    } else {
                        SnapshotMutationPolicy<T> policy = getPolicy();
                        boolean z = policy != 0 && policy.equivalent(obj2, readable.getResult());
                        if (z) {
                            readable.setDependencies(mutableObjectIntMap);
                            readable.setResultHash(readable.readableHash(this, current));
                            resultRecord = readable;
                        } else {
                            resultRecord = (ResultRecord) SnapshotKt.newWritableRecord(this.first, this, current);
                            resultRecord.setDependencies(mutableObjectIntMap);
                            resultRecord.setResultHash(resultRecord.readableHash(this, current));
                            resultRecord.setResult(obj2);
                        }
                    }
                }
                IntRef intRef5 = (IntRef) SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel.get();
                if (intRef5 != null && intRef5.getElement() == 0) {
                    Snapshot.INSTANCE.notifyObjectsInitialized();
                    synchronized (SnapshotKt.getLock()) {
                        Snapshot current2 = Snapshot.INSTANCE.getCurrent();
                        resultRecord.setValidSnapshotId(current2.getId());
                        resultRecord.setValidSnapshotWriteCount(current2.getWriteCount());
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
                return resultRecord;
            } catch (Throwable th5) {
                th = th5;
                int size6 = mutableVectorDerivedStateObservers2.getSize();
                if (size6 <= 0) {
                    throw th;
                }
                int i15 = 0;
                DerivedStateObserver[] content6 = mutableVectorDerivedStateObservers2.getContent();
                while (true) {
                    Throwable th6 = th;
                    content6[i15].done(this);
                    i15++;
                    if (i15 >= size6) {
                        throw th6;
                    }
                    th = th6;
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public StateRecord getFirstStateRecord() {
        return this.first;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public void prependStateRecord(StateRecord value) {
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.first = (ResultRecord) value;
    }

    @Override // androidx.compose.runtime.State
    public T getValue() {
        Function1<Object, Unit> readObserver = Snapshot.INSTANCE.getCurrent().getReadObserver();
        if (readObserver != null) {
            readObserver.invoke(this);
        }
        Snapshot current = Snapshot.INSTANCE.getCurrent();
        return (T) currentRecord((ResultRecord) SnapshotKt.current(this.first, current), current, true, this.calculation).getResult();
    }

    @Override // androidx.compose.runtime.DerivedState
    public androidx.compose.runtime.DerivedState.Record<T> getCurrentRecord() {
        Snapshot snapshot = Snapshot.INSTANCE.getCurrent();
        ResultRecord<T> record = (ResultRecord) SnapshotKt.current(this.first, snapshot);
        return currentRecord(record, snapshot, false, this.calculation);
    }

    public String toString() {
        StateRecord $this$withCurrent$iv = this.first;
        return "DerivedState(value=" + displayValue() + ")@" + hashCode();
    }

    public final T getDebuggerDisplayValue() {
        ResultRecord resultRecord = (ResultRecord) SnapshotKt.current(this.first);
        if (resultRecord.isValid(this, Snapshot.INSTANCE.getCurrent())) {
            return (T) resultRecord.getResult();
        }
        return null;
    }

    private final String displayValue() {
        StateRecord $this$withCurrent$iv = this.first;
        ResultRecord it = (ResultRecord) SnapshotKt.current($this$withCurrent$iv);
        if (it.isValid(this, Snapshot.INSTANCE.getCurrent())) {
            return String.valueOf(it.getResult());
        }
        return "<Not calculated>";
    }
}
