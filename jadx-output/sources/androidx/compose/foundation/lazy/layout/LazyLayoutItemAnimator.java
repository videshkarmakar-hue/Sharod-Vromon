package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0003IJKB\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u000bJ1\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00028\u00002\u0006\u0010&\u001a\u00020\u000b2\u0012\b\u0002\u0010.\u001a\f0\u0010R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0002\u0010/J\u0082\u0001\u00100\u001a\u00020,2\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\f\u001a\u00020\r2\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u0000062\u0006\u00107\u001a\u00020#2\u0006\u00108\u001a\u00020#2\u0006\u00109\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020#2\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@J\u0010\u0010A\u001a\u00020,2\u0006\u0010)\u001a\u00020\u0003H\u0002J\u0006\u0010B\u001a\u00020,J\u001f\u0010C\u001a\u00020,2\u0006\u0010-\u001a\u00028\u00002\b\b\u0002\u0010D\u001a\u00020#H\u0002¢\u0006\u0002\u0010EJ\u0019\u0010F\u001a\u00020\u000b*\u00020G2\u0006\u0010-\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010HR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000e\u0012\f0\u0010R\b\u0012\u0004\u0012\u00028\u00000\u00000\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\u00020\u00128Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001f\u001a\u00020\u000b*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0018\u0010\"\u001a\u00020#*\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0018\u0010&\u001a\u00020\u000b*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006L"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "", "()V", "disappearingItems", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "displayingNode", "Landroidx/compose/ui/node/DrawModifierNode;", "firstVisibleIndex", "", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "keyToItemInfoMap", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;", "minSizeToFitDisappearingItems", "Landroidx/compose/ui/unit/IntSize;", "getMinSizeToFitDisappearingItems-YbymL2g", "()J", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "movingAwayKeys", "Landroidx/collection/MutableScatterSet;", "movingAwayToEndBound", "movingAwayToStartBound", "movingInFromEndBound", "movingInFromStartBound", "crossAxisOffset", "getCrossAxisOffset", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)I", "hasAnimations", "", "getHasAnimations", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)Z", "mainAxisOffset", "getMainAxisOffset", "getAnimation", "key", "placeableIndex", "initializeAnimation", "", "item", "itemInfo", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;ILandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;)V", "onMeasured", "consumedScroll", "layoutWidth", "layoutHeight", "positionedItems", "itemProvider", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItemProvider;", "isVertical", "isLookingAhead", "laneCount", "hasLookaheadOccurred", "layoutMinOffset", "layoutMaxOffset", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "removeInfoForKey", "reset", "startPlacementAnimationsIfNeeded", "isMovingAway", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;Z)V", "updateAndReturnOffsetFor", "", "([ILandroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)I", "DisplayingDisappearingItemsElement", "DisplayingDisappearingItemsNode", "ItemInfo", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutItemAnimator<T extends LazyLayoutMeasuredItem> {
    public static final int $stable = 8;
    private DrawModifierNode displayingNode;
    private int firstVisibleIndex;
    private LazyLayoutKeyIndexMap keyIndexMap;
    private final MutableScatterMap<Object, LazyLayoutItemAnimator<T>.ItemInfo> keyToItemInfoMap = ScatterMapKt.mutableScatterMapOf();
    private final MutableScatterSet<Object> movingAwayKeys = ScatterSetKt.mutableScatterSetOf();
    private final List<T> movingInFromStartBound = new ArrayList();
    private final List<T> movingInFromEndBound = new ArrayList();
    private final List<T> movingAwayToStartBound = new ArrayList();
    private final List<T> movingAwayToEndBound = new ArrayList();
    private final List<LazyLayoutItemAnimation> disappearingItems = new ArrayList();
    private final Modifier modifier = new DisplayingDisappearingItemsElement(this);

    /* JADX WARN: Code duplicated, block: B:199:0x0577 A[LOOP:13: B:189:0x0557->B:199:0x0577, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x0594  */
    /* JADX WARN: Code duplicated, block: B:212:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:213:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:303:0x0575 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onMeasured(int consumedScroll, int layoutWidth, int layoutHeight, List<T> positionedItems, final LazyLayoutKeyIndexMap keyIndexMap, LazyLayoutMeasuredItemProvider<T> itemProvider, boolean isVertical, boolean isLookingAhead, int laneCount, boolean hasLookaheadOccurred, int layoutMinOffset, int layoutMaxOffset, CoroutineScope coroutineScope, GraphicsContext graphicsContext) {
        boolean z;
        long jIntOffset;
        int[] iArr;
        int i;
        LazyLayoutItemAnimator<T>.ItemInfo itemInfo;
        int layoutMaxOffset2;
        LazyLayoutItemAnimator<T>.ItemInfo itemInfo2;
        int layoutMinOffset2;
        long[] jArr;
        int i2;
        int i3;
        long[] jArr2;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        int i6;
        int i7;
        long j;
        int i8;
        int i9;
        int i10;
        long j2;
        LazyLayoutItemAnimation lazyLayoutItemAnimation;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = laneCount;
        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap = this.keyIndexMap;
        this.keyIndexMap = keyIndexMap;
        int i16 = 0;
        int size = positionedItems.size();
        while (true) {
            if (i16 < size) {
                if (getHasAnimations(positionedItems.get(i16))) {
                    z = true;
                    break;
                }
                i16++;
            } else {
                z = false;
                break;
            }
        }
        boolean z4 = z;
        if (!z4 && this.keyToItemInfoMap.isEmpty()) {
            reset();
            return;
        }
        int i17 = this.firstVisibleIndex;
        LazyLayoutMeasuredItem lazyLayoutMeasuredItem = (LazyLayoutMeasuredItem) CollectionsKt.firstOrNull((List) positionedItems);
        this.firstVisibleIndex = lazyLayoutMeasuredItem != null ? lazyLayoutMeasuredItem.getIndex() : 0;
        if (isVertical) {
            jIntOffset = IntOffsetKt.IntOffset(0, consumedScroll);
        } else {
            jIntOffset = IntOffsetKt.IntOffset(consumedScroll, 0);
        }
        boolean z5 = isLookingAhead || !hasLookaheadOccurred;
        MutableScatterMap<Object, LazyLayoutItemAnimator<T>.ItemInfo> mutableScatterMap = this.keyToItemInfoMap;
        Object[] objArr = mutableScatterMap.keys;
        MutableScatterMap<Object, LazyLayoutItemAnimator<T>.ItemInfo> mutableScatterMap2 = mutableScatterMap;
        long[] jArr3 = mutableScatterMap2.metadata;
        int length = jArr3.length - 2;
        int i18 = 0;
        if (0 <= length) {
            while (true) {
                long j3 = jArr3[i18];
                boolean z6 = z4;
                MutableScatterMap<Object, LazyLayoutItemAnimator<T>.ItemInfo> mutableScatterMap3 = mutableScatterMap2;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i19 = 8 - ((~(i18 - length)) >>> 31);
                    for (int i20 = 0; i20 < i19; i20++) {
                        if ((j3 & 255) < 128) {
                            this.movingAwayKeys.add(objArr[(i18 << 3) + i20]);
                        }
                        j3 >>= 8;
                    }
                    if (i19 != 8) {
                        break;
                    }
                }
                if (i18 == length) {
                    break;
                }
                i18++;
                z4 = z6;
                mutableScatterMap2 = mutableScatterMap3;
            }
        }
        List<T> list = positionedItems;
        int i21 = 0;
        int i22 = 0;
        int size2 = list.size();
        while (i22 < size2) {
            T t = list.get(i22);
            List<T> list2 = list;
            this.movingAwayKeys.remove(t.getKey());
            if (getHasAnimations(t)) {
                LazyLayoutItemAnimator<T>.ItemInfo itemInfo3 = this.keyToItemInfoMap.get(t.getKey());
                int index = lazyLayoutKeyIndexMap != null ? lazyLayoutKeyIndexMap.getIndex(t.getKey()) : -1;
                boolean z7 = index == -1 && lazyLayoutKeyIndexMap != null;
                if (itemInfo3 == null) {
                    boolean z8 = z7;
                    LazyLayoutItemAnimator<T>.ItemInfo itemInfo4 = new ItemInfo();
                    ItemInfo.updateAnimation$default(itemInfo4, t, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, 0, 32, null);
                    i8 = i21;
                    i9 = i22;
                    this.keyToItemInfoMap.set(t.getKey(), itemInfo4);
                    if (t.getIndex() != index && index != -1) {
                        if (index < i17) {
                            this.movingInFromStartBound.add(t);
                            j = jIntOffset;
                            i10 = size2;
                        } else {
                            this.movingInFromEndBound.add(t);
                            j = jIntOffset;
                            i10 = size2;
                        }
                    } else {
                        long jMo782getOffsetBjo55l4 = t.mo782getOffsetBjo55l4(0);
                        initializeAnimation(t, t.getIsVertical() ? IntOffset.m6751getYimpl(jMo782getOffsetBjo55l4) : IntOffset.m6750getXimpl(jMo782getOffsetBjo55l4), itemInfo4);
                        if (z8) {
                            for (LazyLayoutItemAnimation lazyLayoutItemAnimation2 : itemInfo4.getAnimations()) {
                                if (lazyLayoutItemAnimation2 != null) {
                                    lazyLayoutItemAnimation2.animateAppearance();
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                            i10 = size2;
                            j = jIntOffset;
                        } else {
                            i10 = size2;
                            j = jIntOffset;
                        }
                    }
                } else {
                    boolean z9 = z7;
                    i8 = i21;
                    i9 = i22;
                    if (z5) {
                        ItemInfo.updateAnimation$default(itemInfo3, t, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, 0, 32, null);
                        LazyLayoutItemAnimation[] animations = itemInfo3.getAnimations();
                        int i23 = 0;
                        int length2 = animations.length;
                        int i24 = 0;
                        while (i24 < length2) {
                            LazyLayoutItemAnimation lazyLayoutItemAnimation3 = animations[i24];
                            if (lazyLayoutItemAnimation3 == null) {
                                i11 = i24;
                                i12 = i23;
                                i13 = size2;
                                i14 = index;
                            } else {
                                i11 = i24;
                                i12 = i23;
                                i13 = size2;
                                i14 = index;
                                if (!IntOffset.m6749equalsimpl0(lazyLayoutItemAnimation3.getRawOffset(), LazyLayoutItemAnimation.INSTANCE.m834getNotInitializednOccac())) {
                                    lazyLayoutItemAnimation3.m833setRawOffsetgyyYBs(IntOffset.m6754plusqkQi6aY(lazyLayoutItemAnimation3.getRawOffset(), jIntOffset));
                                }
                            }
                            i24 = i11 + 1;
                            i23 = i12;
                            size2 = i13;
                            index = i14;
                        }
                        i10 = size2;
                        if (!z9) {
                            j = jIntOffset;
                        } else {
                            LazyLayoutItemAnimation[] animations2 = itemInfo3.getAnimations();
                            int length3 = animations2.length;
                            int i25 = 0;
                            while (i25 < length3) {
                                LazyLayoutItemAnimation lazyLayoutItemAnimation4 = animations2[i25];
                                if (lazyLayoutItemAnimation4 == null) {
                                    j2 = jIntOffset;
                                } else {
                                    if (!lazyLayoutItemAnimation4.isDisappearanceAnimationInProgress()) {
                                        j2 = jIntOffset;
                                        lazyLayoutItemAnimation = lazyLayoutItemAnimation4;
                                    } else {
                                        j2 = jIntOffset;
                                        lazyLayoutItemAnimation = lazyLayoutItemAnimation4;
                                        this.disappearingItems.remove(lazyLayoutItemAnimation);
                                        DrawModifierNode drawModifierNode = this.displayingNode;
                                        if (drawModifierNode != null) {
                                            DrawModifierNodeKt.invalidateDraw(drawModifierNode);
                                            Unit unit2 = Unit.INSTANCE;
                                        }
                                    }
                                    lazyLayoutItemAnimation.animateAppearance();
                                }
                                i25++;
                                jIntOffset = j2;
                            }
                            j = jIntOffset;
                        }
                        startPlacementAnimationsIfNeeded$default(this, t, false, 2, null);
                    } else {
                        i10 = size2;
                        j = jIntOffset;
                    }
                }
            } else {
                j = jIntOffset;
                i8 = i21;
                i9 = i22;
                i10 = size2;
                removeInfoForKey(t.getKey());
            }
            i22 = i9 + 1;
            list = list2;
            i21 = i8;
            jIntOffset = j;
            size2 = i10;
        }
        int i26 = 2;
        int[] iArr2 = new int[i15];
        for (int i27 = 0; i27 < i15; i27++) {
            iArr2[i27] = 0;
        }
        int[] iArr3 = iArr2;
        if (!z5 || lazyLayoutKeyIndexMap == null) {
            iArr = iArr3;
            i = 2;
        } else {
            if (this.movingInFromStartBound.isEmpty()) {
                iArr = iArr3;
                i = 2;
            } else {
                List<T> list3 = this.movingInFromStartBound;
                if (list3.size() > 1) {
                    CollectionsKt.sortWith(list3, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$1
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            LazyLayoutMeasuredItem it = (LazyLayoutMeasuredItem) t3;
                            LazyLayoutMeasuredItem it2 = (LazyLayoutMeasuredItem) t2;
                            return ComparisonsKt.compareValues(Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(it.getKey())), Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(it2.getKey())));
                        }
                    });
                }
                List<T> list4 = this.movingInFromStartBound;
                int i28 = 0;
                int size3 = list4.size();
                while (i28 < size3) {
                    int i29 = i28;
                    T t2 = list4.get(i28);
                    int i30 = i26;
                    initializeAnimation$default(this, t2, layoutMinOffset - updateAndReturnOffsetFor(iArr3, t2), null, 4, null);
                    startPlacementAnimationsIfNeeded$default(this, t2, false, i30, null);
                    i28 = i29 + 1;
                    i26 = i30;
                    size3 = size3;
                    iArr3 = iArr3;
                }
                int[] iArr4 = iArr3;
                i = i26;
                ArraysKt.fill$default(iArr4, 0, 0, 0, 6, (Object) null);
                iArr = iArr4;
            }
            if (!this.movingInFromEndBound.isEmpty()) {
                List<T> list5 = this.movingInFromEndBound;
                if (list5.size() > 1) {
                    CollectionsKt.sortWith(list5, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1
                        @Override // java.util.Comparator
                        public final int compare(T t3, T t4) {
                            LazyLayoutMeasuredItem it = (LazyLayoutMeasuredItem) t3;
                            LazyLayoutMeasuredItem it2 = (LazyLayoutMeasuredItem) t4;
                            return ComparisonsKt.compareValues(Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(it.getKey())), Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(it2.getKey())));
                        }
                    });
                }
                List<T> list6 = this.movingInFromEndBound;
                int i31 = 0;
                for (int size4 = list6.size(); i31 < size4; size4 = size4) {
                    int i32 = i31;
                    T t3 = list6.get(i31);
                    initializeAnimation$default(this, t3, (layoutMaxOffset + updateAndReturnOffsetFor(iArr, t3)) - t3.getMainAxisSizeWithSpacings(), null, 4, null);
                    startPlacementAnimationsIfNeeded$default(this, t3, false, i, null);
                    i31 = i32 + 1;
                }
                ArraysKt.fill$default(iArr, 0, 0, 0, 6, (Object) null);
            }
        }
        MutableScatterSet<Object> mutableScatterSet = this.movingAwayKeys;
        int i33 = 0;
        Object[] objArr2 = mutableScatterSet.elements;
        MutableScatterSet<Object> mutableScatterSet2 = mutableScatterSet;
        int i34 = 0;
        long[] jArr4 = mutableScatterSet2.metadata;
        int length4 = jArr4.length - 2;
        int i35 = 0;
        if (0 <= length4) {
            while (true) {
                long j4 = jArr4[i35];
                int i36 = i33;
                Object[] objArr3 = objArr2;
                MutableScatterSet<Object> mutableScatterSet3 = mutableScatterSet2;
                int i37 = i34;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    jArr = jArr4;
                } else {
                    int i38 = 8;
                    int i39 = 8 - ((~(i35 - length4)) >>> 31);
                    int i40 = 0;
                    while (i40 < i39) {
                        if (((j4 & 255) < 128 ? 1 : 0) == 0) {
                            i2 = i40;
                            i3 = i38;
                            jArr2 = jArr4;
                        } else {
                            i3 = i38;
                            Object obj = objArr3[(i35 << 3) + i40];
                            i2 = i40;
                            LazyLayoutItemAnimator<T>.ItemInfo itemInfo5 = this.keyToItemInfoMap.get(obj);
                            Intrinsics.checkNotNull(itemInfo5);
                            LazyLayoutItemAnimator<T>.ItemInfo itemInfo6 = itemInfo5;
                            int index2 = keyIndexMap.getIndex(obj);
                            jArr2 = jArr4;
                            itemInfo6.setSpan(Math.min(i15, itemInfo6.getSpan()));
                            itemInfo6.setLane(Math.min(i15 - itemInfo6.getSpan(), itemInfo6.getLane()));
                            if (index2 == -1) {
                                LazyLayoutItemAnimation[] animations3 = itemInfo6.getAnimations();
                                int length5 = animations3.length;
                                int i41 = 0;
                                int i42 = 0;
                                int i43 = 0;
                                while (i43 < length5) {
                                    LazyLayoutItemAnimation lazyLayoutItemAnimation5 = animations3[i43];
                                    int i44 = i41 + 1;
                                    if (lazyLayoutItemAnimation5 == null) {
                                        i6 = length5;
                                        i7 = index2;
                                    } else if (lazyLayoutItemAnimation5.isDisappearanceAnimationInProgress()) {
                                        i42 = 1;
                                        i6 = length5;
                                        i7 = index2;
                                    } else if (lazyLayoutItemAnimation5.isDisappearanceAnimationFinished()) {
                                        lazyLayoutItemAnimation5.release();
                                        itemInfo6.getAnimations()[i41] = null;
                                        i6 = length5;
                                        i7 = index2;
                                        this.disappearingItems.remove(lazyLayoutItemAnimation5);
                                        DrawModifierNode drawModifierNode2 = this.displayingNode;
                                        if (drawModifierNode2 != null) {
                                            DrawModifierNodeKt.invalidateDraw(drawModifierNode2);
                                            Unit unit3 = Unit.INSTANCE;
                                        }
                                    } else {
                                        i6 = length5;
                                        i7 = index2;
                                        if (lazyLayoutItemAnimation5.getLayer() != null) {
                                            lazyLayoutItemAnimation5.animateDisappearance();
                                        }
                                        if (lazyLayoutItemAnimation5.isDisappearanceAnimationInProgress()) {
                                            this.disappearingItems.add(lazyLayoutItemAnimation5);
                                            DrawModifierNode drawModifierNode3 = this.displayingNode;
                                            if (drawModifierNode3 != null) {
                                                DrawModifierNodeKt.invalidateDraw(drawModifierNode3);
                                                Unit unit4 = Unit.INSTANCE;
                                            }
                                            i42 = 1;
                                        } else {
                                            lazyLayoutItemAnimation5.release();
                                            itemInfo6.getAnimations()[i41] = null;
                                        }
                                    }
                                    i43++;
                                    i41 = i44;
                                    length5 = i6;
                                    index2 = i7;
                                }
                                if (i42 == 0) {
                                    removeInfoForKey(obj);
                                }
                            } else {
                                Constraints constraints = itemInfo6.getConstraints();
                                Intrinsics.checkNotNull(constraints);
                                LazyLayoutMeasuredItem lazyLayoutMeasuredItemMo784getAndMeasurehBUhpc = itemProvider.mo784getAndMeasurehBUhpc(index2, itemInfo6.getLane(), itemInfo6.getSpan(), constraints.getValue());
                                lazyLayoutMeasuredItemMo784getAndMeasurehBUhpc.setNonScrollableItem(true);
                                LazyLayoutItemAnimation[] animations4 = itemInfo6.getAnimations();
                                int length6 = animations4.length;
                                int i45 = 0;
                                while (true) {
                                    if (i45 < length6) {
                                        LazyLayoutItemAnimation lazyLayoutItemAnimation6 = animations4[i45];
                                        if (lazyLayoutItemAnimation6 != null) {
                                            i4 = length6;
                                            i5 = i45;
                                            z3 = lazyLayoutItemAnimation6.isPlacementAnimationInProgress();
                                            if (z3) {
                                                z2 = true;
                                                break;
                                            } else {
                                                i45 = i5 + 1;
                                                length6 = i4;
                                            }
                                        } else {
                                            i4 = length6;
                                            i5 = i45;
                                        }
                                        if (z3) {
                                            z2 = true;
                                            break;
                                        } else {
                                            i45 = i5 + 1;
                                            length6 = i4;
                                        }
                                    } else {
                                        z2 = false;
                                        break;
                                    }
                                }
                                if (!z2) {
                                    if (lazyLayoutKeyIndexMap != null && index2 == lazyLayoutKeyIndexMap.getIndex(obj)) {
                                        removeInfoForKey(obj);
                                    } else {
                                        itemInfo6.updateAnimation(lazyLayoutMeasuredItemMo784getAndMeasurehBUhpc, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, itemInfo6.getCrossAxisOffset());
                                        if (index2 < this.firstVisibleIndex) {
                                            this.movingAwayToStartBound.add((T) lazyLayoutMeasuredItemMo784getAndMeasurehBUhpc);
                                        } else {
                                            this.movingAwayToEndBound.add((T) lazyLayoutMeasuredItemMo784getAndMeasurehBUhpc);
                                        }
                                    }
                                } else {
                                    itemInfo6.updateAnimation(lazyLayoutMeasuredItemMo784getAndMeasurehBUhpc, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, itemInfo6.getCrossAxisOffset());
                                    if (index2 < this.firstVisibleIndex) {
                                        this.movingAwayToStartBound.add((T) lazyLayoutMeasuredItemMo784getAndMeasurehBUhpc);
                                    } else {
                                        this.movingAwayToEndBound.add((T) lazyLayoutMeasuredItemMo784getAndMeasurehBUhpc);
                                    }
                                }
                            }
                        }
                        j4 >>= i3;
                        i40 = i2 + 1;
                        i15 = laneCount;
                        i38 = i3;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i39 != i38) {
                        break;
                    }
                }
                if (i35 == length4) {
                    break;
                }
                i35++;
                i15 = laneCount;
                i33 = i36;
                objArr2 = objArr3;
                mutableScatterSet2 = mutableScatterSet3;
                i34 = i37;
                jArr4 = jArr;
            }
        }
        if (!this.movingAwayToStartBound.isEmpty()) {
            List<T> list7 = this.movingAwayToStartBound;
            if (list7.size() > 1) {
                CollectionsKt.sortWith(list7, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$2
                    @Override // java.util.Comparator
                    public final int compare(T t4, T t5) {
                        LazyLayoutMeasuredItem it = (LazyLayoutMeasuredItem) t5;
                        LazyLayoutMeasuredItem it2 = (LazyLayoutMeasuredItem) t4;
                        return ComparisonsKt.compareValues(Integer.valueOf(keyIndexMap.getIndex(it.getKey())), Integer.valueOf(keyIndexMap.getIndex(it2.getKey())));
                    }
                });
            }
            List<T> list8 = this.movingAwayToStartBound;
            int i46 = 0;
            int i47 = 0;
            int size5 = list8.size();
            while (i47 < size5) {
                T t4 = list8.get(i47);
                List<T> list9 = list8;
                LazyLayoutItemAnimator<T>.ItemInfo itemInfo7 = this.keyToItemInfoMap.get(t4.getKey());
                Intrinsics.checkNotNull(itemInfo7);
                LazyLayoutItemAnimator<T>.ItemInfo itemInfo8 = itemInfo7;
                int iUpdateAndReturnOffsetFor = updateAndReturnOffsetFor(iArr, t4);
                if (isLookingAhead) {
                    itemInfo2 = itemInfo8;
                    layoutMinOffset2 = getMainAxisOffset((LazyLayoutMeasuredItem) CollectionsKt.first((List) positionedItems));
                } else {
                    itemInfo2 = itemInfo8;
                    layoutMinOffset2 = itemInfo2.getLayoutMinOffset();
                }
                int i48 = i46;
                t4.position(layoutMinOffset2 - iUpdateAndReturnOffsetFor, itemInfo2.getCrossAxisOffset(), layoutWidth, layoutHeight);
                if (z5) {
                    startPlacementAnimationsIfNeeded(t4, true);
                }
                i47++;
                list8 = list9;
                i46 = i48;
            }
            ArraysKt.fill$default(iArr, 0, 0, 0, 6, (Object) null);
        }
        if (!this.movingAwayToEndBound.isEmpty()) {
            List<T> list10 = this.movingAwayToEndBound;
            if (list10.size() > 1) {
                CollectionsKt.sortWith(list10, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$2
                    @Override // java.util.Comparator
                    public final int compare(T t5, T t6) {
                        LazyLayoutMeasuredItem it = (LazyLayoutMeasuredItem) t5;
                        LazyLayoutMeasuredItem it2 = (LazyLayoutMeasuredItem) t6;
                        return ComparisonsKt.compareValues(Integer.valueOf(keyIndexMap.getIndex(it.getKey())), Integer.valueOf(keyIndexMap.getIndex(it2.getKey())));
                    }
                });
            }
            List<T> list11 = this.movingAwayToEndBound;
            int i49 = 0;
            int i50 = 0;
            int size6 = list11.size();
            while (i50 < size6) {
                T t5 = list11.get(i50);
                List<T> list12 = list11;
                LazyLayoutItemAnimator<T>.ItemInfo itemInfo9 = this.keyToItemInfoMap.get(t5.getKey());
                Intrinsics.checkNotNull(itemInfo9);
                LazyLayoutItemAnimator<T>.ItemInfo itemInfo10 = itemInfo9;
                int iUpdateAndReturnOffsetFor2 = updateAndReturnOffsetFor(iArr, t5);
                if (isLookingAhead) {
                    itemInfo = itemInfo10;
                    layoutMaxOffset2 = getMainAxisOffset((LazyLayoutMeasuredItem) CollectionsKt.last((List) positionedItems));
                } else {
                    itemInfo = itemInfo10;
                    layoutMaxOffset2 = itemInfo.getLayoutMaxOffset() - t5.getMainAxisSizeWithSpacings();
                }
                int i51 = i49;
                t5.position(layoutMaxOffset2 + iUpdateAndReturnOffsetFor2, itemInfo.getCrossAxisOffset(), layoutWidth, layoutHeight);
                if (z5) {
                    startPlacementAnimationsIfNeeded(t5, true);
                }
                i50++;
                list11 = list12;
                i49 = i51;
            }
        }
        List<T> list13 = this.movingAwayToStartBound;
        CollectionsKt.reverse(list13);
        Unit unit5 = Unit.INSTANCE;
        positionedItems.addAll(0, list13);
        positionedItems.addAll(this.movingAwayToEndBound);
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.clear();
    }

    private final void removeInfoForKey(Object key) {
        LazyLayoutItemAnimation[] animations;
        LazyLayoutItemAnimator<T>.ItemInfo itemInfoRemove = this.keyToItemInfoMap.remove(key);
        if (itemInfoRemove == null || (animations = itemInfoRemove.getAnimations()) == null) {
            return;
        }
        for (LazyLayoutItemAnimation lazyLayoutItemAnimation : animations) {
            if (lazyLayoutItemAnimation != null) {
                lazyLayoutItemAnimation.release();
            }
        }
    }

    public final void reset() {
        ScatterMap this_$iv;
        int $i$f$forEachValue;
        if (this.keyToItemInfoMap.isNotEmpty()) {
            ScatterMap this_$iv2 = this.keyToItemInfoMap;
            int $i$f$forEachValue2 = 0;
            Object[] v$iv = this_$iv2.values;
            long[] m$iv$iv = this_$iv2.metadata;
            int lastIndex$iv$iv = m$iv$iv.length - 2;
            int i$iv$iv = 0;
            if (0 <= lastIndex$iv$iv) {
                while (true) {
                    long slot$iv$iv = m$iv$iv[i$iv$iv];
                    long $this$maskEmptyOrDeleted$iv$iv$iv = ((~slot$iv$iv) << 7) & slot$iv$iv & (-9187201950435737472L);
                    if ($this$maskEmptyOrDeleted$iv$iv$iv == -9187201950435737472L) {
                        this_$iv = this_$iv2;
                        $i$f$forEachValue = $i$f$forEachValue2;
                    } else {
                        int i = 8;
                        int bitCount$iv$iv = 8 - ((~(i$iv$iv - lastIndex$iv$iv)) >>> 31);
                        int j$iv$iv = 0;
                        while (j$iv$iv < bitCount$iv$iv) {
                            long value$iv$iv$iv = 255 & slot$iv$iv;
                            if (value$iv$iv$iv < 128) {
                                int index$iv$iv = (i$iv$iv << 3) + j$iv$iv;
                                ItemInfo it = (ItemInfo) v$iv[index$iv$iv];
                                for (LazyLayoutItemAnimation lazyLayoutItemAnimation : it.getAnimations()) {
                                    if (lazyLayoutItemAnimation != null) {
                                        lazyLayoutItemAnimation.release();
                                    }
                                }
                            }
                            slot$iv$iv >>= i;
                            j$iv$iv++;
                            i = i;
                            this_$iv2 = this_$iv2;
                            $i$f$forEachValue2 = $i$f$forEachValue2;
                        }
                        this_$iv = this_$iv2;
                        $i$f$forEachValue = $i$f$forEachValue2;
                        if (bitCount$iv$iv != i) {
                            break;
                        }
                    }
                    if (i$iv$iv == lastIndex$iv$iv) {
                        break;
                    }
                    i$iv$iv++;
                    this_$iv2 = this_$iv;
                    $i$f$forEachValue2 = $i$f$forEachValue;
                }
            }
            this.keyToItemInfoMap.clear();
        }
        this.keyIndexMap = LazyLayoutKeyIndexMap.INSTANCE;
        this.firstVisibleIndex = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void initializeAnimation$default(LazyLayoutItemAnimator lazyLayoutItemAnimator, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, int i, ItemInfo itemInfo, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            LazyLayoutItemAnimator<T>.ItemInfo itemInfo2 = lazyLayoutItemAnimator.keyToItemInfoMap.get(lazyLayoutMeasuredItem.getKey());
            Intrinsics.checkNotNull(itemInfo2);
            itemInfo = itemInfo2;
        }
        lazyLayoutItemAnimator.initializeAnimation(lazyLayoutMeasuredItem, i, itemInfo);
    }

    private final void initializeAnimation(T item, int mainAxisOffset, LazyLayoutItemAnimator<T>.ItemInfo itemInfo) {
        long targetFirstPlaceableOffset;
        T t = item;
        int i = 0;
        long firstPlaceableOffset = t.mo782getOffsetBjo55l4(0);
        if (t.getIsVertical()) {
            targetFirstPlaceableOffset = IntOffset.m6746copyiSbpLlY$default(firstPlaceableOffset, 0, mainAxisOffset, 1, null);
        } else {
            targetFirstPlaceableOffset = IntOffset.m6746copyiSbpLlY$default(firstPlaceableOffset, mainAxisOffset, 0, 2, null);
        }
        LazyLayoutItemAnimation[] animations = itemInfo.getAnimations();
        int index$iv = 0;
        int length = animations.length;
        while (i < length) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = animations[i];
            int index$iv2 = index$iv + 1;
            if (lazyLayoutItemAnimation != null) {
                long diffToFirstPlaceableOffset = IntOffset.m6753minusqkQi6aY(t.mo782getOffsetBjo55l4(index$iv), firstPlaceableOffset);
                lazyLayoutItemAnimation.m833setRawOffsetgyyYBs(IntOffset.m6754plusqkQi6aY(targetFirstPlaceableOffset, diffToFirstPlaceableOffset));
            }
            i++;
            t = item;
            index$iv = index$iv2;
        }
    }

    static /* synthetic */ void startPlacementAnimationsIfNeeded$default(LazyLayoutItemAnimator lazyLayoutItemAnimator, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        lazyLayoutItemAnimator.startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem, z);
    }

    private final void startPlacementAnimationsIfNeeded(T item, boolean isMovingAway) {
        LazyLayoutItemAnimator<T>.ItemInfo itemInfo = this.keyToItemInfoMap.get(item.getKey());
        Intrinsics.checkNotNull(itemInfo);
        LazyLayoutItemAnimator<T>.ItemInfo itemInfo2 = itemInfo;
        LazyLayoutItemAnimation[] animations = itemInfo2.getAnimations();
        int index$iv = 0;
        int length = animations.length;
        int i = 0;
        while (i < length) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = animations[i];
            int index$iv2 = index$iv + 1;
            if (lazyLayoutItemAnimation != null) {
                long newTarget = item.mo782getOffsetBjo55l4(index$iv);
                long currentTarget = lazyLayoutItemAnimation.getRawOffset();
                if (!IntOffset.m6749equalsimpl0(currentTarget, LazyLayoutItemAnimation.INSTANCE.m834getNotInitializednOccac()) && !IntOffset.m6749equalsimpl0(currentTarget, newTarget)) {
                    lazyLayoutItemAnimation.m826animatePlacementDeltaar5cAso(IntOffset.m6753minusqkQi6aY(newTarget, currentTarget), isMovingAway);
                }
                lazyLayoutItemAnimation.m833setRawOffsetgyyYBs(newTarget);
            } else {
                animations = animations;
            }
            i++;
            index$iv = index$iv2;
            animations = animations;
            itemInfo2 = itemInfo2;
        }
    }

    public final LazyLayoutItemAnimation getAnimation(Object key, int placeableIndex) {
        LazyLayoutItemAnimation[] animations;
        LazyLayoutItemAnimator<T>.ItemInfo itemInfo = this.keyToItemInfoMap.get(key);
        if (itemInfo == null || (animations = itemInfo.getAnimations()) == null) {
            return null;
        }
        return animations[placeableIndex];
    }

    private final int updateAndReturnOffsetFor(int[] $this$updateAndReturnOffsetFor, T t) {
        int lane = t.getLane();
        int span = t.getSpan();
        int maxOffset = 0;
        int i = lane + span;
        for (int i2 = lane; i2 < i; i2++) {
            $this$updateAndReturnOffsetFor[i2] = $this$updateAndReturnOffsetFor[i2] + t.getMainAxisSizeWithSpacings();
            maxOffset = Math.max(maxOffset, $this$updateAndReturnOffsetFor[i2]);
        }
        return maxOffset;
    }

    /* JADX INFO: renamed from: getMinSizeToFitDisappearingItems-YbymL2g, reason: not valid java name */
    public final long m835getMinSizeToFitDisappearingItemsYbymL2g() {
        long size = IntSize.INSTANCE.m6797getZeroYbymL2g();
        List<LazyLayoutItemAnimation> list = this.disappearingItems;
        int size2 = list.size();
        for (int index$iv = 0; index$iv < size2; index$iv++) {
            Object item$iv = list.get(index$iv);
            LazyLayoutItemAnimation it = (LazyLayoutItemAnimation) item$iv;
            GraphicsLayer layer = it.getLayer();
            if (layer != null) {
                size = IntSizeKt.IntSize(Math.max(IntSize.m6792getWidthimpl(size), IntOffset.m6750getXimpl(it.getRawOffset()) + IntSize.m6792getWidthimpl(layer.getSize())), Math.max(IntSize.m6791getHeightimpl(size), IntOffset.m6751getYimpl(it.getRawOffset()) + IntSize.m6791getHeightimpl(layer.getSize())));
            }
        }
        return size;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    private final boolean getHasAnimations(T t) {
        int placeablesCount = t.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            int index = i;
            if (LazyLayoutItemAnimatorKt.getSpecs(t.getParentData(index)) != null) {
                return true;
            }
        }
        return false;
    }

    private final int getMainAxisOffset(LazyLayoutMeasuredItem $this$mainAxisOffset) {
        long it = $this$mainAxisOffset.mo782getOffsetBjo55l4(0);
        return $this$mainAxisOffset.getIsVertical() ? IntOffset.m6751getYimpl(it) : IntOffset.m6750getXimpl(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCrossAxisOffset(LazyLayoutMeasuredItem $this$crossAxisOffset) {
        long it = $this$crossAxisOffset.mo782getOffsetBjo55l4(0);
        return !$this$crossAxisOffset.getIsVertical() ? IntOffset.m6751getYimpl(it) : IntOffset.m6750getXimpl(it);
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J=\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00028\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010*R0\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001e\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u001e\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u001a\u0010 \u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;", "", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "<set-?>", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "animations", "getAnimations", "()[Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "[Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "getConstraints-DWUhwKw", "()Landroidx/compose/ui/unit/Constraints;", "setConstraints-_Sx5XlM", "(Landroidx/compose/ui/unit/Constraints;)V", "crossAxisOffset", "", "getCrossAxisOffset", "()I", "setCrossAxisOffset", "(I)V", "isRunningPlacement", "", "()Z", "lane", "getLane", "setLane", "layoutMaxOffset", "getLayoutMaxOffset", "layoutMinOffset", "getLayoutMinOffset", "span", "getSpan", "setSpan", "updateAnimation", "", "positionedItem", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;III)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private final class ItemInfo {
        private Constraints constraints;
        private int crossAxisOffset;
        private int lane;
        private int layoutMaxOffset;
        private int layoutMinOffset;
        private LazyLayoutItemAnimation[] animations = LazyLayoutItemAnimatorKt.EmptyArray;
        private int span = 1;

        public ItemInfo() {
        }

        public final LazyLayoutItemAnimation[] getAnimations() {
            return this.animations;
        }

        /* JADX INFO: renamed from: getConstraints-DWUhwKw, reason: not valid java name and from getter */
        public final Constraints getConstraints() {
            return this.constraints;
        }

        /* JADX INFO: renamed from: setConstraints-_Sx5XlM, reason: not valid java name */
        public final void m837setConstraints_Sx5XlM(Constraints constraints) {
            this.constraints = constraints;
        }

        public final int getCrossAxisOffset() {
            return this.crossAxisOffset;
        }

        public final void setCrossAxisOffset(int i) {
            this.crossAxisOffset = i;
        }

        public final int getLane() {
            return this.lane;
        }

        public final void setLane(int i) {
            this.lane = i;
        }

        public final int getSpan() {
            return this.span;
        }

        public final void setSpan(int i) {
            this.span = i;
        }

        private final boolean isRunningPlacement() {
            LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr = this.animations;
            int length = lazyLayoutItemAnimationArr.length;
            for (int i = 0; i < length; i++) {
                LazyLayoutItemAnimation lazyLayoutItemAnimation = lazyLayoutItemAnimationArr[i];
                if (lazyLayoutItemAnimation != null && lazyLayoutItemAnimation.getIsRunningMovingAwayAnimation()) {
                    return true;
                }
            }
            return false;
        }

        public final int getLayoutMinOffset() {
            return this.layoutMinOffset;
        }

        public final int getLayoutMaxOffset() {
            return this.layoutMaxOffset;
        }

        public static /* synthetic */ void updateAnimation$default(ItemInfo itemInfo, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, CoroutineScope coroutineScope, GraphicsContext graphicsContext, int i, int i2, int i3, int i4, Object obj) {
            int crossAxisOffset;
            if ((i4 & 32) != 0) {
                crossAxisOffset = LazyLayoutItemAnimator.this.getCrossAxisOffset(lazyLayoutMeasuredItem);
            } else {
                crossAxisOffset = i3;
            }
            itemInfo.updateAnimation(lazyLayoutMeasuredItem, coroutineScope, graphicsContext, i, i2, crossAxisOffset);
        }

        public final void updateAnimation(T positionedItem, CoroutineScope coroutineScope, GraphicsContext graphicsContext, int layoutMinOffset, int layoutMaxOffset, int crossAxisOffset) {
            LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr;
            if (!isRunningPlacement()) {
                this.layoutMinOffset = layoutMinOffset;
                this.layoutMaxOffset = layoutMaxOffset;
            }
            int i = positionedItem.getPlaceablesCount();
            int length = this.animations.length;
            while (true) {
                lazyLayoutItemAnimationArr = this.animations;
                if (i >= length) {
                    break;
                }
                LazyLayoutItemAnimation lazyLayoutItemAnimation = lazyLayoutItemAnimationArr[i];
                if (lazyLayoutItemAnimation != null) {
                    lazyLayoutItemAnimation.release();
                }
                i++;
            }
            int i2 = lazyLayoutItemAnimationArr.length;
            if (i2 != positionedItem.getPlaceablesCount()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.animations, positionedItem.getPlaceablesCount());
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                this.animations = (LazyLayoutItemAnimation[]) objArrCopyOf;
            }
            this.constraints = Constraints.m6563boximpl(positionedItem.getConstraints());
            this.crossAxisOffset = crossAxisOffset;
            this.lane = positionedItem.getLane();
            this.span = positionedItem.getSpan();
            int placeablesCount = positionedItem.getPlaceablesCount();
            final LazyLayoutItemAnimator<T> lazyLayoutItemAnimator = LazyLayoutItemAnimator.this;
            for (int i3 = 0; i3 < placeablesCount; i3++) {
                int index = i3;
                LazyLayoutAnimationSpecsNode specs = LazyLayoutItemAnimatorKt.getSpecs(positionedItem.getParentData(index));
                LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr2 = this.animations;
                if (specs == null) {
                    LazyLayoutItemAnimation lazyLayoutItemAnimation2 = lazyLayoutItemAnimationArr2[index];
                    if (lazyLayoutItemAnimation2 != null) {
                        lazyLayoutItemAnimation2.release();
                    }
                    this.animations[index] = null;
                } else {
                    LazyLayoutItemAnimation it = lazyLayoutItemAnimationArr2[index];
                    if (it == null) {
                        it = new LazyLayoutItemAnimation(coroutineScope, graphicsContext, new Function0<Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo$updateAnimation$1$animation$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                DrawModifierNode drawModifierNode = ((LazyLayoutItemAnimator) lazyLayoutItemAnimator).displayingNode;
                                if (drawModifierNode != null) {
                                    DrawModifierNodeKt.invalidateDraw(drawModifierNode);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }
                        });
                        this.animations[index] = it;
                    }
                    it.setFadeInSpec(specs.getFadeInSpec());
                    it.setPlacementSpec(specs.getPlacementSpec());
                    it.setFadeOutSpec(specs.getFadeOutSpec());
                }
            }
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0004HÂ\u0003J\u0017\u0010\u0007\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004HÆ\u0001J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\f\u0010\u0014\u001a\u00020\u0012*\u00020\u0015H\u0016R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode;", "animator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "component1", "copy", "create", "equals", "", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final /* data */ class DisplayingDisappearingItemsElement extends ModifierNodeElement<DisplayingDisappearingItemsNode> {
        private final LazyLayoutItemAnimator<?> animator;

        private final LazyLayoutItemAnimator<?> component1() {
            return this.animator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayingDisappearingItemsElement copy$default(DisplayingDisappearingItemsElement displayingDisappearingItemsElement, LazyLayoutItemAnimator lazyLayoutItemAnimator, int i, Object obj) {
            if ((i & 1) != 0) {
                lazyLayoutItemAnimator = displayingDisappearingItemsElement.animator;
            }
            return displayingDisappearingItemsElement.copy(lazyLayoutItemAnimator);
        }

        public final DisplayingDisappearingItemsElement copy(LazyLayoutItemAnimator<?> animator) {
            return new DisplayingDisappearingItemsElement(animator);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingDisappearingItemsElement) && Intrinsics.areEqual(this.animator, ((DisplayingDisappearingItemsElement) other).animator);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public int hashCode() {
            return this.animator.hashCode();
        }

        public String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.animator + ')';
        }

        public DisplayingDisappearingItemsElement(LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        /* JADX INFO: renamed from: create */
        public DisplayingDisappearingItemsNode getNode() {
            return new DisplayingDisappearingItemsNode(this.animator);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void update(DisplayingDisappearingItemsNode node) {
            node.setAnimator(this.animator);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void inspectableProperties(InspectorInfo $this$inspectableProperties) {
            $this$inspectableProperties.setName("DisplayingDisappearingItemsElement");
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0004HÂ\u0003J\u0017\u0010\u0007\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004HÆ\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0012\u0010\u0011\u001a\u00020\u000f2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\f\u0010\u0014\u001a\u00020\u000f*\u00020\u0015H\u0016R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "animator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "component1", "copy", "equals", "", "other", "", "hashCode", "", "onAttach", "", "onDetach", "setAnimator", "toString", "", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final /* data */ class DisplayingDisappearingItemsNode extends Modifier.Node implements DrawModifierNode {
        private LazyLayoutItemAnimator<?> animator;

        private final LazyLayoutItemAnimator<?> component1() {
            return this.animator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayingDisappearingItemsNode copy$default(DisplayingDisappearingItemsNode displayingDisappearingItemsNode, LazyLayoutItemAnimator lazyLayoutItemAnimator, int i, Object obj) {
            if ((i & 1) != 0) {
                lazyLayoutItemAnimator = displayingDisappearingItemsNode.animator;
            }
            return displayingDisappearingItemsNode.copy(lazyLayoutItemAnimator);
        }

        public final DisplayingDisappearingItemsNode copy(LazyLayoutItemAnimator<?> animator) {
            return new DisplayingDisappearingItemsNode(animator);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingDisappearingItemsNode) && Intrinsics.areEqual(this.animator, ((DisplayingDisappearingItemsNode) other).animator);
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        public String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.animator + ')';
        }

        public DisplayingDisappearingItemsNode(LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        @Override // androidx.compose.ui.node.DrawModifierNode
        public void draw(ContentDrawScope $this$draw) {
            List $this$fastForEach$iv = ((LazyLayoutItemAnimator) this.animator).disappearingItems;
            int size = $this$fastForEach$iv.size();
            int index$iv = 0;
            while (index$iv < size) {
                Object item$iv = $this$fastForEach$iv.get(index$iv);
                LazyLayoutItemAnimation it = (LazyLayoutItemAnimation) item$iv;
                GraphicsLayer layer = it.getLayer();
                if (layer != null) {
                    float x = IntOffset.m6750getXimpl(it.getFinalOffset());
                    float y = IntOffset.m6751getYimpl(it.getFinalOffset());
                    ContentDrawScope $this$translate$iv = $this$draw;
                    float left$iv = x - IntOffset.m6750getXimpl(layer.getTopLeft());
                    float top$iv = y - IntOffset.m6751getYimpl(layer.getTopLeft());
                    $this$translate$iv.getDrawContext().getTransform().translate(left$iv, top$iv);
                    try {
                        GraphicsLayerKt.drawLayer($this$translate$iv, layer);
                        $this$translate$iv.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                    } catch (Throwable th) {
                        $this$translate$iv.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                        throw th;
                    }
                }
                index$iv++;
                $this$fastForEach$iv = $this$fastForEach$iv;
            }
            $this$draw.drawContent();
        }

        @Override // androidx.compose.ui.Modifier.Node
        public void onAttach() {
            ((LazyLayoutItemAnimator) this.animator).displayingNode = this;
        }

        @Override // androidx.compose.ui.Modifier.Node
        public void onDetach() {
            this.animator.reset();
        }

        public final void setAnimator(LazyLayoutItemAnimator<?> animator) {
            if (!Intrinsics.areEqual(this.animator, animator) && getNode().getIsAttached()) {
                this.animator.reset();
                ((LazyLayoutItemAnimator) animator).displayingNode = this;
                this.animator = animator;
            }
        }
    }
}
