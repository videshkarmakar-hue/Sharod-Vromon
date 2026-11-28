package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyStaggeredGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082\b\u001a5\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002H\n0\u000e¢\u0006\u0002\b\u000fH\u0083\b¢\u0006\u0002\u0010\u0010\u001aR\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u000e2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u0001H\u0083\b\u001a;\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00142\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\"\u001a\u001d\u0010#\u001a\u00020\b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e0\u001dH\u0002¢\u0006\u0002\u0010$\u001a\u001c\u0010%\u001a\u00020\u0005*\u00020\u00142\u0006\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u0003H\u0002\u001a7\u0010(\u001a\u00020\u0005\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00122\b\b\u0002\u0010)\u001a\u00020\u00012\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00050\u000eH\u0082\b\u001a\u001c\u0010+\u001a\u00020\u0003*\u00020\u00142\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003H\u0002\u001a+\u0010.\u001a\u00020\u0005*\u00020/2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u000eH\u0082\bø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a\f\u00102\u001a\u00020\u0003*\u00020 H\u0002\u001a2\u00103\u001a\u00020\u0003\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u001d2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00030\u000eH\u0082\b¢\u0006\u0002\u00104\u001a\u0016\u00105\u001a\u00020\u0003*\u00020 2\b\b\u0002\u00106\u001a\u00020\u0003H\u0000\u001a\u001e\u00107\u001a\u00020\u0003*\u00020 2\u0006\u00108\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001a,\u0010;\u001a\u00020<*\u00020\u00142\u0006\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020 2\u0006\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u00020\u0001H\u0003\u001a\u008c\u0001\u0010A\u001a\u00020<*\u00020\f2\u0006\u0010B\u001a\u00020C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00012\u0006\u0010L\u001a\u00020\u00012\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020VH\u0001ø\u0001\u0000¢\u0006\u0004\bW\u0010X\u001a\u0014\u0010Y\u001a\u00020\u0005*\u00020 2\u0006\u0010Z\u001a\u00020\u0003H\u0002\u001a!\u0010[\u001a\u00020 *\u00020 2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eH\u0082\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\\"}, d2 = {"DebugLoggingEnabled", "", "Unset", "", "debugLog", "", "message", "Lkotlin/Function0;", "", "withDebugLogging", ExifInterface.GPS_DIRECTION_TRUE, "scope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "calculateExtraItems", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "position", "filter", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "itemIndex", "beforeVisibleBounds", "calculateVisibleItems", "measuredItems", "", "Lkotlin/collections/ArrayDeque;", "itemScrollOffsets", "", "mainAxisLayoutSize", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;[Lkotlin/collections/ArrayDeque;[II)Ljava/util/List;", "debugRender", "([Lkotlin/collections/ArrayDeque;)Ljava/lang/String;", "ensureIndicesInRange", "indices", "itemCount", "fastForEach", "reverse", "action", "findPreviousItemIndex", "item", "lane", "forEach", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "forEach-nIS5qE8", "(JLkotlin/jvm/functions/Function1;)V", "indexOfMaxValue", "indexOfMinBy", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)I", "indexOfMinValue", "minBound", "maxInRange", "indexRange", "maxInRange-jy6DScQ", "([IJ)I", "measure", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "initialScrollDelta", "initialItemIndices", "initialItemOffsets", "canRestartMeasure", "measureStaggeredGrid", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "pinnedItems", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "resolvedSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "isVertical", "reverseLayout", "contentOffset", "Landroidx/compose/ui/unit/IntOffset;", "mainAxisAvailableSize", "mainAxisSpacing", "beforeContentPadding", "afterContentPadding", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "measureStaggeredGrid-XtK8cYQ", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZZJIIIILkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "offsetBy", "delta", "transform", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridMeasureKt {
    private static final boolean DebugLoggingEnabled = false;
    private static final int Unset = Integer.MIN_VALUE;

    private static final <T> T withDebugLogging(LazyLayoutMeasureScope scope, Function1<? super LazyLayoutMeasureScope, ? extends T> function1) {
        return function1.invoke(scope);
    }

    private static final String debugRender(ArrayDeque<LazyStaggeredGridMeasuredItem>[] arrayDequeArr) {
        return "";
    }

    private static final void debugLog(Function0<String> function0) {
    }

    /* JADX INFO: renamed from: measureStaggeredGrid-XtK8cYQ, reason: not valid java name */
    public static final LazyStaggeredGridMeasureResult m881measureStaggeredGridXtK8cYQ(LazyLayoutMeasureScope $this$measureStaggeredGrid_u2dXtK8cYQ, LazyStaggeredGridState state, List<Integer> list, LazyStaggeredGridItemProvider itemProvider, LazyStaggeredGridSlots resolvedSlots, long constraints, boolean isVertical, boolean reverseLayout, long contentOffset, int mainAxisAvailableSize, int mainAxisSpacing, int beforeContentPadding, int afterContentPadding, CoroutineScope coroutineScope, GraphicsContext graphicsContext) {
        int[] initialItemIndices;
        int iM880maxInRangejy6DScQ;
        int[] initialItemOffsets;
        int i;
        LazyStaggeredGridMeasureContext context = new LazyStaggeredGridMeasureContext(state, list, itemProvider, resolvedSlots, constraints, isVertical, $this$measureStaggeredGrid_u2dXtK8cYQ, mainAxisAvailableSize, contentOffset, beforeContentPadding, afterContentPadding, reverseLayout, mainAxisSpacing, coroutineScope, graphicsContext, null);
        int[] firstVisibleIndices = state.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(itemProvider, state.getScrollPosition().getIndices());
        int[] firstVisibleOffsets = state.getScrollPosition().getScrollOffsets();
        if (firstVisibleIndices.length == context.getLaneCount()) {
            initialItemIndices = firstVisibleIndices;
        } else {
            context.getLaneInfo().reset();
            initialItemIndices = new int[context.getLaneCount()];
            int length = initialItemIndices.length;
            for (int lane = 0; lane < length; lane++) {
                if (lane < firstVisibleIndices.length && firstVisibleIndices[lane] != -1) {
                    iM880maxInRangejy6DScQ = firstVisibleIndices[lane];
                } else if (lane == 0) {
                    iM880maxInRangejy6DScQ = 0;
                } else {
                    iM880maxInRangejy6DScQ = m880maxInRangejy6DScQ(initialItemIndices, SpanRange.m891constructorimpl(0, lane)) + 1;
                }
                initialItemIndices[lane] = iM880maxInRangejy6DScQ;
                context.getLaneInfo().setLane(initialItemIndices[lane], lane);
            }
        }
        if (firstVisibleOffsets.length == context.getLaneCount()) {
            initialItemOffsets = firstVisibleOffsets;
        } else {
            initialItemOffsets = new int[context.getLaneCount()];
            int lane2 = 0;
            int length2 = initialItemOffsets.length;
            while (lane2 < length2) {
                if (lane2 < firstVisibleOffsets.length) {
                    i = firstVisibleOffsets[lane2];
                } else {
                    i = lane2 == 0 ? 0 : initialItemOffsets[lane2 - 1];
                }
                initialItemOffsets[lane2] = i;
                lane2++;
            }
        }
        float $this$fastRoundToInt$iv = state.getScrollToBeConsumed();
        return measure(context, Math.round($this$fastRoundToInt$iv), initialItemIndices, initialItemOffsets, true);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0395  */
    /* JADX WARN: Code duplicated, block: B:253:0x0688  */
    /* JADX WARN: Code duplicated, block: B:399:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:402:0x0b5a  */
    /* JADX WARN: Code duplicated, block: B:404:0x0ba1  */
    /* JADX WARN: Code duplicated, block: B:405:0x0ba3  */
    /* JADX WARN: Code duplicated, block: B:407:0x0ba6  */
    /* JADX WARN: Code duplicated, block: B:408:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:411:0x0be9  */
    /* JADX WARN: Code duplicated, block: B:412:0x0beb  */
    /* JADX WARN: Code duplicated, block: B:414:0x0bee  */
    /* JADX WARN: Code duplicated, block: B:416:0x0bf8  */
    /* JADX WARN: Code duplicated, block: B:417:0x0bff  */
    /* JADX WARN: Code duplicated, block: B:420:0x0c20  */
    /* JADX WARN: Code duplicated, block: B:422:0x0c26  */
    /* JADX WARN: Code duplicated, block: B:463:0x03a5 A[EDGE_INSN: B:463:0x03a5->B:129:0x03a5 BREAK  A[LOOP:9: B:105:0x035c->B:468:0x035c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x0c2c A[SYNTHETIC] */
    private static final LazyStaggeredGridMeasureResult measure(final LazyStaggeredGridMeasureContext $this$measure, int initialScrollDelta, int[] initialItemIndices, int[] initialItemOffsets, boolean canRestartMeasure) {
        int layoutWidth;
        int layoutHeight;
        int scrollDelta;
        long j;
        int i;
        int scrollDelta2;
        boolean z;
        int currentLaneIndex;
        int itemIndex;
        long spanRange;
        boolean z2;
        int i2;
        LazyStaggeredGridMeasuredItem measuredItem;
        int offset;
        boolean z3;
        int[] gaps;
        int i3;
        int i$iv;
        int lane;
        int initialItemsMeasured;
        boolean z4;
        int[] firstItemIndices;
        int scrollDelta3;
        float scrollToBeConsumed;
        int contentPadding;
        int[] firstItemOffsets;
        int[] firstItemIndices2;
        int layoutHeight2;
        int layoutWidth2;
        boolean z5;
        boolean canScrollForward;
        boolean z6;
        int newMainAxisSize;
        List $this$fastForEach$iv;
        boolean beforeVisibleBounds$iv;
        int $i$f$calculateExtraItems;
        boolean beforeVisibleBounds$iv2;
        List list;
        boolean z7;
        boolean beforeVisibleBounds$iv3;
        List list2;
        int scrollDelta4;
        int laneIndex;
        int maxOffsetLane;
        int toScrollBack;
        int maxOffsetLane2;
        boolean z8;
        $this$measure = $this$measure;
        LazyLayoutMeasureScope scope$iv = $this$measure.getMeasureScope();
        int itemCount = $this$measure.getItemProvider().getItemCount();
        if (itemCount <= 0 || $this$measure.getLaneCount() == 0) {
            int layoutWidth3 = Constraints.m6577getMinWidthimpl($this$measure.getConstraints());
            int layoutHeight3 = Constraints.m6576getMinHeightimpl($this$measure.getConstraints());
            $this$measure.getState().getItemAnimator$foundation_release().onMeasured(0, layoutWidth3, layoutHeight3, new ArrayList(), $this$measure.getMeasuredItemProvider().getKeyIndexMap(), $this$measure.getMeasuredItemProvider(), $this$measure.getIsVertical(), false, $this$measure.getLaneCount(), false, 0, 0, $this$measure.getCoroutineScope(), $this$measure.getGraphicsContext());
            long disappearingItemsSize = $this$measure.getState().getItemAnimator$foundation_release().m835getMinSizeToFitDisappearingItemsYbymL2g();
            if (IntSize.m6790equalsimpl0(disappearingItemsSize, IntSize.INSTANCE.m6797getZeroYbymL2g())) {
                layoutWidth = layoutWidth3;
                layoutHeight = layoutHeight3;
            } else {
                layoutWidth = ConstraintsKt.m6592constrainWidthK40F9xA($this$measure.getConstraints(), IntSize.m6792getWidthimpl(disappearingItemsSize));
                layoutHeight = ConstraintsKt.m6591constrainHeightK40F9xA($this$measure.getConstraints(), IntSize.m6791getHeightimpl(disappearingItemsSize));
            }
            return new LazyStaggeredGridMeasureResult(initialItemIndices, initialItemOffsets, 0.0f, MeasureScope.layout$default(scope$iv, layoutWidth, layoutHeight, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Placeable.PlacementScope $this$layout) {
                }
            }, 4, null), false, $this$measure.getIsVertical(), false, $this$measure.getResolvedSlots(), $this$measure.getItemProvider().getSpanProvider(), scope$iv, itemCount, CollectionsKt.emptyList(), IntSizeKt.IntSize(Constraints.m6577getMinWidthimpl($this$measure.getConstraints()), Constraints.m6576getMinHeightimpl($this$measure.getConstraints())), -$this$measure.getBeforeContentPadding(), $this$measure.getMainAxisAvailableSize() + $this$measure.getAfterContentPadding(), $this$measure.getBeforeContentPadding(), $this$measure.getAfterContentPadding(), $this$measure.getMainAxisSpacing(), $this$measure.getCoroutineScope(), null);
        }
        int scrollDelta5 = initialScrollDelta;
        int[] firstItemIndices3 = Arrays.copyOf(initialItemIndices, initialItemIndices.length);
        String str = "copyOf(this, size)";
        Intrinsics.checkNotNullExpressionValue(firstItemIndices3, "copyOf(this, size)");
        int[] firstItemOffsets2 = Arrays.copyOf(initialItemOffsets, initialItemOffsets.length);
        Intrinsics.checkNotNullExpressionValue(firstItemOffsets2, "copyOf(this, size)");
        boolean remeasureNeeded = false;
        ensureIndicesInRange($this$measure, firstItemIndices3, itemCount);
        offsetBy(firstItemOffsets2, -scrollDelta5);
        int laneCount = $this$measure.getLaneCount();
        ArrayDeque[] measuredItems = new ArrayDeque[laneCount];
        for (int i4 = 0; i4 < laneCount; i4++) {
            measuredItems[i4] = new ArrayDeque(16);
        }
        offsetBy(firstItemOffsets2, -$this$measure.getBeforeContentPadding());
        int laneToCheckForGaps = -1;
        while (true) {
            if (!measure$lambda$38$hasSpaceBeforeFirst(firstItemIndices3, firstItemOffsets2, $this$measure)) {
                scrollDelta = scrollDelta5;
                j = 4294967295L;
                i = 0;
                break;
            }
            int laneIndex2 = indexOfMaxValue(firstItemIndices3);
            j = 4294967295L;
            int itemIndex2 = firstItemIndices3[laneIndex2];
            int length = firstItemOffsets2.length;
            int i5 = 0;
            i = 0;
            while (i5 < length) {
                int scrollDelta6 = scrollDelta5;
                if (firstItemIndices3[i5] != firstItemIndices3[laneIndex2] && firstItemOffsets2[i5] < firstItemOffsets2[laneIndex2]) {
                    firstItemOffsets2[i5] = firstItemOffsets2[laneIndex2];
                }
                i5++;
                scrollDelta5 = scrollDelta6;
            }
            scrollDelta = scrollDelta5;
            int previousItemIndex = findPreviousItemIndex($this$measure, itemIndex2, laneIndex2);
            if (previousItemIndex < 0) {
                laneToCheckForGaps = laneIndex2;
                break;
            }
            long spanRange2 = $this$measure.m876getSpanRangelOCCd4c($this$measure.getItemProvider(), previousItemIndex, laneIndex2);
            $this$measure.getLaneInfo().setLane(previousItemIndex, ((int) (spanRange2 & 4294967295L)) - ((int) (spanRange2 >> 32)) != 1 ? -2 : (int) (spanRange2 >> 32));
            LazyStaggeredGridMeasuredItem measuredItem2 = $this$measure.getMeasuredItemProvider().m885getAndMeasurejy6DScQ(previousItemIndex, spanRange2);
            int offset2 = m880maxInRangejy6DScQ(firstItemOffsets2, spanRange2);
            int[] gaps2 = ((int) (spanRange2 & 4294967295L)) - ((int) (spanRange2 >> 32)) != 1 ? $this$measure.getLaneInfo().getGaps(previousItemIndex) : null;
            int[] gaps3 = gaps2;
            int i$iv2 = (int) (spanRange2 >> 32);
            int i6 = (int) (spanRange2 & 4294967295L);
            for (int i$iv3 = i$iv2; i$iv3 < i6; i$iv3++) {
                int lane2 = i$iv3;
                firstItemIndices3[lane2] = previousItemIndex;
                int gap = gaps3 == null ? 0 : gaps3[lane2];
                int newOffset = offset2 + measuredItem2.getMainAxisSizeWithSpacings() + gap;
                firstItemOffsets2[lane2] = newOffset;
                if ($this$measure.getMainAxisAvailableSize() + newOffset <= 0) {
                    remeasureNeeded = true;
                }
            }
            scrollDelta5 = scrollDelta;
        }
        int $i$f$debugLog = $this$measure.getBeforeContentPadding();
        int minOffset = -$i$f$debugLog;
        if (firstItemOffsets2[i] < minOffset) {
            scrollDelta2 = scrollDelta + firstItemOffsets2[i];
            offsetBy(firstItemOffsets2, minOffset - firstItemOffsets2[i]);
        } else {
            scrollDelta2 = scrollDelta;
        }
        offsetBy(firstItemOffsets2, $this$measure.getBeforeContentPadding());
        int laneToCheckForGaps2 = laneToCheckForGaps == -1 ? ArraysKt.indexOf(firstItemIndices3, i) : laneToCheckForGaps;
        if (laneToCheckForGaps2 != -1) {
            int lane3 = laneToCheckForGaps2;
            if (measure$lambda$38$misalignedStart(firstItemIndices3, $this$measure, firstItemOffsets2, lane3) && canRestartMeasure) {
                $this$measure.getLaneInfo().reset();
                int length2 = firstItemIndices3.length;
                int[] iArr = new int[length2];
                for (int i7 = 0; i7 < length2; i7++) {
                    iArr[i7] = -1;
                }
                int length3 = firstItemOffsets2.length;
                int[] iArr2 = new int[length3];
                for (int i8 = 0; i8 < length3; i8++) {
                    iArr2[i8] = firstItemOffsets2[lane3];
                }
                return measure($this$measure, scrollDelta2, iArr, iArr2, false);
            }
        }
        int[] currentItemIndices = Arrays.copyOf(firstItemIndices3, firstItemIndices3.length);
        Intrinsics.checkNotNullExpressionValue(currentItemIndices, "copyOf(this, size)");
        int length4 = firstItemOffsets2.length;
        int[] currentItemOffsets = new int[length4];
        for (int i9 = 0; i9 < length4; i9++) {
            currentItemOffsets[i9] = -firstItemOffsets2[i9];
        }
        int minVisibleOffset = $this$measure.getMainAxisSpacing() + minOffset;
        int offset3 = RangesKt.coerceAtLeast($this$measure.getMainAxisAvailableSize() + $this$measure.getAfterContentPadding(), 0);
        boolean remeasureNeeded2 = remeasureNeeded;
        int initialItemsMeasured2 = 0;
        int initialLaneToMeasure = indexOfMinValue$default(currentItemIndices, 0, 1, null);
        while (initialLaneToMeasure != -1 && initialItemsMeasured2 < $this$measure.getLaneCount()) {
            int itemIndex3 = currentItemIndices[initialLaneToMeasure];
            int laneIndex3 = initialLaneToMeasure;
            initialLaneToMeasure = indexOfMinValue(currentItemIndices, itemIndex3);
            initialItemsMeasured2++;
            if (itemIndex3 >= 0) {
                int scrollDelta7 = scrollDelta2;
                long spanRange3 = $this$measure.m876getSpanRangelOCCd4c($this$measure.getItemProvider(), itemIndex3, laneIndex3);
                LazyStaggeredGridMeasuredItem measuredItem3 = $this$measure.getMeasuredItemProvider().m885getAndMeasurejy6DScQ(itemIndex3, spanRange3);
                int[] currentItemIndices2 = currentItemIndices;
                int[] firstItemIndices4 = firstItemIndices3;
                String str2 = str;
                $this$measure.getLaneInfo().setLane(itemIndex3, ((int) (spanRange3 & j)) - ((int) (spanRange3 >> 32)) != 1 ? -2 : (int) (spanRange3 >> 32));
                int offset4 = m880maxInRangejy6DScQ(currentItemOffsets, spanRange3);
                int i$iv4 = (int) (spanRange3 >> 32);
                int i$iv5 = i$iv4;
                for (int i10 = (int) (spanRange3 & j); i$iv5 < i10; i10 = i10) {
                    int lane4 = i$iv5;
                    currentItemOffsets[lane4] = offset4 + measuredItem3.getMainAxisSizeWithSpacings();
                    currentItemIndices2[lane4] = itemIndex3;
                    measuredItems[lane4].addLast(measuredItem3);
                    i$iv5++;
                }
                if (offset4 < minVisibleOffset && currentItemOffsets[(int) (spanRange3 >> 32)] <= minVisibleOffset) {
                    measuredItem3.setVisible(false);
                    remeasureNeeded2 = true;
                }
                long $this$isFullSpan$iv = spanRange3 & j;
                if (((int) $this$isFullSpan$iv) - ((int) (spanRange3 >> 32)) != 1) {
                    initialItemsMeasured2 = $this$measure.getLaneCount();
                    scrollDelta2 = scrollDelta7;
                    initialLaneToMeasure = initialLaneToMeasure;
                    firstItemIndices3 = firstItemIndices4;
                    str = str2;
                    currentItemIndices = currentItemIndices2;
                } else {
                    initialItemsMeasured2 = initialItemsMeasured2;
                    scrollDelta2 = scrollDelta7;
                    initialLaneToMeasure = initialLaneToMeasure;
                    firstItemIndices3 = firstItemIndices4;
                    str = str2;
                    currentItemIndices = currentItemIndices2;
                }
            }
        }
        int scrollDelta8 = scrollDelta2;
        int[] firstItemIndices5 = firstItemIndices3;
        String str3 = str;
        int[] currentItemIndices3 = currentItemIndices;
        while (true) {
            int length5 = currentItemOffsets.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length5) {
                    z = false;
                    break;
                }
                int element$iv = currentItemOffsets[i11];
                if (element$iv < offset3 || element$iv <= 0) {
                    z = true;
                    break;
                }
                i11++;
            }
            if (!z) {
                int length6 = measuredItems.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length6) {
                        z8 = true;
                        break;
                    }
                    if (!measuredItems[i12].isEmpty()) {
                        z8 = false;
                        break;
                    }
                    i12++;
                }
                if (!z8) {
                    break;
                }
                currentLaneIndex = indexOfMinValue$default(currentItemOffsets, 0, 1, null);
                itemIndex = ArraysKt.maxOrThrow(currentItemIndices3) + 1;
                if (itemIndex >= itemCount) {
                    break;
                }
                initialItemsMeasured2 = initialItemsMeasured2;
                initialLaneToMeasure = initialLaneToMeasure;
                itemCount = itemCount;
                offset3 = offset3;
                int initialLaneToMeasure2 = scrollDelta8;
                str3 = str3;
                firstItemOffsets2 = firstItemOffsets2;
                laneToCheckForGaps2 = laneToCheckForGaps2;
                spanRange = $this$measure.m876getSpanRangelOCCd4c($this$measure.getItemProvider(), itemIndex, currentLaneIndex);
                LazyStaggeredGridLaneInfo laneInfo = $this$measure.getLaneInfo();
                if (((int) (spanRange & j)) - ((int) (spanRange >> 32)) != 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i2 = -2;
                } else {
                    i2 = (int) (spanRange >> 32);
                }
                laneInfo.setLane(itemIndex, i2);
                measuredItem = $this$measure.getMeasuredItemProvider().m885getAndMeasurejy6DScQ(itemIndex, spanRange);
                offset = m880maxInRangejy6DScQ(currentItemOffsets, spanRange);
                scrollDelta8 = initialLaneToMeasure2;
                if (((int) (spanRange & j)) - ((int) (spanRange >> 32)) != 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    gaps = $this$measure.getLaneInfo().getGaps(itemIndex);
                    if (gaps == null) {
                        gaps = new int[$this$measure.getLaneCount()];
                    }
                } else {
                    gaps = null;
                }
                int i$iv6 = (int) (spanRange >> 32);
                i$iv = i$iv6;
                for (i3 = (int) (spanRange & j); i$iv < i3; i3 = i3) {
                    lane = i$iv;
                    if (gaps != null) {
                        gaps[lane] = offset - currentItemOffsets[lane];
                    }
                    currentItemIndices3[lane] = itemIndex;
                    currentItemOffsets[lane] = offset + measuredItem.getMainAxisSizeWithSpacings();
                    measuredItems[lane].addLast(measuredItem);
                    i$iv++;
                }
                $this$measure.getLaneInfo().setGaps(itemIndex, gaps);
                if (offset >= minVisibleOffset && currentItemOffsets[(int) (spanRange >> 32)] <= minVisibleOffset) {
                    measuredItem.setVisible(false);
                }
            } else {
                currentLaneIndex = indexOfMinValue$default(currentItemOffsets, 0, 1, null);
                itemIndex = ArraysKt.maxOrThrow(currentItemIndices3) + 1;
                if (itemIndex >= itemCount) {
                    break;
                    break;
                }
                initialItemsMeasured2 = initialItemsMeasured2;
                initialLaneToMeasure = initialLaneToMeasure;
                itemCount = itemCount;
                offset3 = offset3;
                int initialLaneToMeasure3 = scrollDelta8;
                str3 = str3;
                firstItemOffsets2 = firstItemOffsets2;
                laneToCheckForGaps2 = laneToCheckForGaps2;
                spanRange = $this$measure.m876getSpanRangelOCCd4c($this$measure.getItemProvider(), itemIndex, currentLaneIndex);
                LazyStaggeredGridLaneInfo laneInfo2 = $this$measure.getLaneInfo();
                if (((int) (spanRange & j)) - ((int) (spanRange >> 32)) != 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i2 = -2;
                } else {
                    i2 = (int) (spanRange >> 32);
                }
                laneInfo2.setLane(itemIndex, i2);
                measuredItem = $this$measure.getMeasuredItemProvider().m885getAndMeasurejy6DScQ(itemIndex, spanRange);
                offset = m880maxInRangejy6DScQ(currentItemOffsets, spanRange);
                scrollDelta8 = initialLaneToMeasure3;
                if (((int) (spanRange & j)) - ((int) (spanRange >> 32)) != 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    gaps = $this$measure.getLaneInfo().getGaps(itemIndex);
                    if (gaps == null) {
                        gaps = new int[$this$measure.getLaneCount()];
                    }
                } else {
                    gaps = null;
                }
                int i$iv7 = (int) (spanRange >> 32);
                i$iv = i$iv7;
                while (i$iv < i3) {
                    lane = i$iv;
                    if (gaps != null) {
                        gaps[lane] = offset - currentItemOffsets[lane];
                    }
                    currentItemIndices3[lane] = itemIndex;
                    currentItemOffsets[lane] = offset + measuredItem.getMainAxisSizeWithSpacings();
                    measuredItems[lane].addLast(measuredItem);
                    i$iv++;
                }
                $this$measure.getLaneInfo().setGaps(itemIndex, gaps);
                if (offset >= minVisibleOffset) {
                }
            }
        }
        int length7 = measuredItems.length;
        for (int laneIndex4 = 0; laneIndex4 < length7; laneIndex4++) {
            ArrayDeque laneItems = measuredItems[laneIndex4];
            while (laneItems.size() > 1 && !((LazyStaggeredGridMeasuredItem) laneItems.first()).getIsVisible()) {
                LazyStaggeredGridMeasuredItem item = (LazyStaggeredGridMeasuredItem) laneItems.removeFirst();
                int[] gaps4 = item.getSpan() != 1 ? $this$measure.getLaneInfo().getGaps(item.getIndex()) : null;
                firstItemOffsets2[laneIndex4] = firstItemOffsets2[laneIndex4] - (item.getMainAxisSizeWithSpacings() + (gaps4 == null ? 0 : gaps4[laneIndex4]));
            }
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (LazyStaggeredGridMeasuredItem) laneItems.firstOrNull();
            firstItemIndices5[laneIndex4] = lazyStaggeredGridMeasuredItem != null ? lazyStaggeredGridMeasuredItem.getIndex() : -1;
        }
        int length8 = currentItemIndices3.length;
        int i13 = 0;
        while (true) {
            if (i13 >= length8) {
                initialItemsMeasured = 0;
                break;
            }
            int element$iv2 = currentItemIndices3[i13];
            int initialItemsMeasured3 = initialItemsMeasured2;
            int initialItemsMeasured4 = itemCount - 1;
            if (element$iv2 == initialItemsMeasured4) {
                initialItemsMeasured = 1;
                break;
            }
            i13++;
            initialItemsMeasured2 = initialItemsMeasured3;
        }
        if (initialItemsMeasured != 0) {
            offsetBy(currentItemOffsets, -$this$measure.getMainAxisSpacing());
        }
        int[] $this$all$iv = currentItemOffsets;
        int length9 = $this$all$iv.length;
        int i14 = 0;
        while (true) {
            if (i14 >= length9) {
                z4 = true;
                break;
            }
            int element$iv3 = $this$all$iv[i14];
            int[] $this$all$iv2 = $this$all$iv;
            if (!(element$iv3 < $this$measure.getMainAxisAvailableSize())) {
                z4 = false;
                break;
            }
            i14++;
            $this$all$iv = $this$all$iv2;
        }
        if (z4) {
            int maxOffsetLane3 = indexOfMaxValue(currentItemOffsets);
            int toScrollBack2 = $this$measure.getMainAxisAvailableSize() - currentItemOffsets[maxOffsetLane3];
            offsetBy(firstItemOffsets2, -toScrollBack2);
            offsetBy(currentItemOffsets, toScrollBack2);
            boolean gapDetected = false;
            while (true) {
                int[] $this$any$iv = firstItemOffsets2;
                int length10 = $this$any$iv.length;
                int i15 = 0;
                while (true) {
                    if (i15 >= length10) {
                        maxOffsetLane = maxOffsetLane3;
                        toScrollBack = toScrollBack2;
                        maxOffsetLane2 = 0;
                        break;
                    }
                    int element$iv4 = $this$any$iv[i15];
                    maxOffsetLane = maxOffsetLane3;
                    toScrollBack = toScrollBack2;
                    if (element$iv4 < $this$measure.getBeforeContentPadding()) {
                        maxOffsetLane2 = 1;
                        break;
                    }
                    i15++;
                    maxOffsetLane3 = maxOffsetLane;
                    toScrollBack2 = toScrollBack;
                }
                if (maxOffsetLane2 == 0) {
                    scrollDelta8 = scrollDelta8;
                    firstItemIndices = firstItemIndices5;
                    break;
                }
                int laneIndex5 = indexOfMinValue$default(firstItemOffsets2, 0, 1, null);
                int nextLaneIndex = indexOfMaxValue(firstItemIndices5);
                if (laneIndex5 != nextLaneIndex) {
                    if (firstItemOffsets2[laneIndex5] == firstItemOffsets2[nextLaneIndex]) {
                        laneIndex5 = nextLaneIndex;
                    } else {
                        gapDetected = true;
                    }
                }
                int currentIndex = firstItemIndices5[laneIndex5] == -1 ? itemCount : firstItemIndices5[laneIndex5];
                int previousIndex = findPreviousItemIndex($this$measure, currentIndex, laneIndex5);
                if (previousIndex < 0) {
                    if (!gapDetected) {
                        firstItemIndices = firstItemIndices5;
                        if (measure$lambda$38$misalignedStart(firstItemIndices, $this$measure, firstItemOffsets2, laneIndex5)) {
                        }
                        gapDetected = gapDetected;
                        break;
                    }
                    firstItemIndices = firstItemIndices5;
                    if (!canRestartMeasure) {
                        gapDetected = gapDetected;
                        break;
                    }
                    $this$measure.getLaneInfo().reset();
                    int length11 = firstItemIndices.length;
                    int[] iArr3 = new int[length11];
                    for (int initialLaneToMeasure4 = 0; initialLaneToMeasure4 < length11; initialLaneToMeasure4++) {
                        iArr3[initialLaneToMeasure4] = -1;
                    }
                    int length12 = firstItemOffsets2.length;
                    int[] iArr4 = new int[length12];
                    for (int i16 = 0; i16 < length12; i16++) {
                        iArr4[i16] = firstItemOffsets2[laneIndex5];
                    }
                    return measure($this$measure, scrollDelta8, iArr3, iArr4, false);
                }
                int initialLaneToMeasure5 = initialLaneToMeasure;
                boolean gapDetected2 = gapDetected;
                int initialLaneToMeasure6 = scrollDelta8;
                int[] firstItemIndices6 = firstItemIndices5;
                long spanRange4 = $this$measure.m876getSpanRangelOCCd4c($this$measure.getItemProvider(), previousIndex, laneIndex5);
                int maxOffset = offset3;
                $this$measure.getLaneInfo().setLane(previousIndex, ((int) (spanRange4 & j)) - ((int) (spanRange4 >> 32)) != 1 ? -2 : (int) (spanRange4 >> 32));
                LazyStaggeredGridMeasuredItem measuredItem4 = $this$measure.getMeasuredItemProvider().m885getAndMeasurejy6DScQ(previousIndex, spanRange4);
                int offset5 = m880maxInRangejy6DScQ(firstItemOffsets2, spanRange4);
                int[] gaps5 = ((int) (spanRange4 & j)) - ((int) (spanRange4 >> 32)) != 1 ? $this$measure.getLaneInfo().getGaps(previousIndex) : null;
                int[] gaps6 = gaps5;
                int i$iv8 = (int) (spanRange4 >> 32);
                int i17 = (int) (spanRange4 & j);
                int i$iv9 = i$iv8;
                while (i$iv9 < i17) {
                    int lane5 = i$iv9;
                    int laneIndex6 = laneIndex5;
                    int laneIndex7 = firstItemOffsets2[lane5];
                    if (laneIndex7 != offset5) {
                        gapDetected2 = true;
                    }
                    measuredItems[lane5].addFirst(measuredItem4);
                    firstItemIndices6[lane5] = previousIndex;
                    int gap2 = gaps6 == null ? 0 : gaps6[lane5];
                    firstItemOffsets2[lane5] = offset5 + measuredItem4.getMainAxisSizeWithSpacings() + gap2;
                    i$iv9++;
                    laneIndex5 = laneIndex6;
                }
                scrollDelta8 = initialLaneToMeasure6;
                firstItemIndices5 = firstItemIndices6;
                gapDetected = gapDetected2;
                maxOffsetLane3 = maxOffsetLane;
                toScrollBack2 = toScrollBack;
                offset3 = maxOffset;
                initialLaneToMeasure = initialLaneToMeasure5;
            }
            if (gapDetected && canRestartMeasure) {
                $this$measure.getLaneInfo().reset();
                return measure($this$measure, scrollDelta8, firstItemIndices, firstItemOffsets2, false);
            }
            scrollDelta3 = scrollDelta8 + toScrollBack;
            int minOffsetLane = indexOfMinValue$default(firstItemOffsets2, 0, 1, null);
            if (firstItemOffsets2[minOffsetLane] < 0) {
                int offsetValue = firstItemOffsets2[minOffsetLane];
                scrollDelta3 += offsetValue;
                offsetBy(currentItemOffsets, offsetValue);
                offsetBy(firstItemOffsets2, -offsetValue);
            }
        } else {
            offset3 = offset3;
            int initialLaneToMeasure7 = scrollDelta8;
            firstItemIndices = firstItemIndices5;
            scrollDelta3 = initialLaneToMeasure7;
        }
        float $this$fastRoundToInt$iv = $this$measure.getState().getScrollToBeConsumed();
        if (MathKt.getSign(Math.round($this$fastRoundToInt$iv)) == MathKt.getSign(scrollDelta3)) {
            float $this$fastRoundToInt$iv2 = $this$measure.getState().getScrollToBeConsumed();
            if (Math.abs(Math.round($this$fastRoundToInt$iv2)) >= Math.abs(scrollDelta3)) {
                scrollToBeConsumed = scrollDelta3;
            } else {
                scrollToBeConsumed = $this$measure.getState().getScrollToBeConsumed();
            }
        } else {
            scrollToBeConsumed = $this$measure.getState().getScrollToBeConsumed();
        }
        float consumedScroll = scrollToBeConsumed;
        int[] $this$transform$iv = Arrays.copyOf(firstItemOffsets2, firstItemOffsets2.length);
        Intrinsics.checkNotNullExpressionValue($this$transform$iv, str3);
        int length13 = $this$transform$iv.length;
        for (int i$iv10 = 0; i$iv10 < length13; i$iv10++) {
            int it = $this$transform$iv[i$iv10];
            $this$transform$iv[i$iv10] = -it;
        }
        int $i$f$debugLog2 = $this$measure.getBeforeContentPadding();
        if ($i$f$debugLog2 > $this$measure.getMainAxisSpacing()) {
            int laneIndex8 = 0;
            int length14 = measuredItems.length;
            while (laneIndex8 < length14) {
                ArrayDeque laneItems2 = measuredItems[laneIndex8];
                int i18 = 0;
                int size = laneItems2.size();
                while (true) {
                    if (i18 >= size) {
                        scrollDelta4 = scrollDelta3;
                        laneIndex = laneIndex8;
                        break;
                    }
                    LazyStaggeredGridMeasuredItem item2 = (LazyStaggeredGridMeasuredItem) laneItems2.get(i18);
                    scrollDelta4 = scrollDelta3;
                    LazyStaggeredGridLaneInfo laneInfo3 = $this$measure.getLaneInfo();
                    laneIndex = laneIndex8;
                    int laneIndex9 = item2.getIndex();
                    int[] gaps7 = laneInfo3.getGaps(laneIndex9);
                    int size2 = item2.getMainAxisSizeWithSpacings() + (gaps7 == null ? 0 : gaps7[laneIndex]);
                    if (i18 == CollectionsKt.getLastIndex(laneItems2) || firstItemOffsets2[laneIndex] == 0 || firstItemOffsets2[laneIndex] < size2) {
                        break;
                    }
                    firstItemOffsets2[laneIndex] = firstItemOffsets2[laneIndex] - size2;
                    firstItemIndices[laneIndex] = ((LazyStaggeredGridMeasuredItem) laneItems2.get(i18 + 1)).getIndex();
                    i18++;
                    scrollDelta3 = scrollDelta4;
                    laneIndex8 = laneIndex;
                }
                laneIndex8 = laneIndex + 1;
                scrollDelta3 = scrollDelta4;
            }
        }
        int $i$f$debugLog3 = $this$measure.getBeforeContentPadding();
        int contentPadding2 = $i$f$debugLog3 + $this$measure.getAfterContentPadding();
        int layoutWidth4 = $this$measure.getIsVertical() ? Constraints.m6575getMaxWidthimpl($this$measure.getConstraints()) : ConstraintsKt.m6592constrainWidthK40F9xA($this$measure.getConstraints(), ArraysKt.maxOrThrow(currentItemOffsets) + contentPadding2);
        int layoutHeight4 = $this$measure.getIsVertical() ? ConstraintsKt.m6591constrainHeightK40F9xA($this$measure.getConstraints(), ArraysKt.maxOrThrow(currentItemOffsets) + contentPadding2) : Constraints.m6574getMaxHeightimpl($this$measure.getConstraints());
        int it2 = Math.min($this$measure.getIsVertical() ? layoutHeight4 : layoutWidth4, $this$measure.getMainAxisAvailableSize());
        int mainAxisLayoutSize = (it2 - $this$measure.getBeforeContentPadding()) + $this$measure.getAfterContentPadding();
        int extraItemOffset = $this$transform$iv[0];
        LazyStaggeredGridMeasureContext $this$calculateExtraItems$iv = $this$measure;
        boolean beforeVisibleBounds$iv4 = true;
        int $i$f$calculateExtraItems2 = 0;
        List extraItemsBefore = null;
        List<Integer> pinnedItems = $this$calculateExtraItems$iv.getPinnedItems();
        int size3 = pinnedItems.size() - 1;
        if (size3 >= 0) {
            while (true) {
                int index$iv$iv$iv = size3;
                size3--;
                contentPadding = contentPadding2;
                List<Integer> list3 = pinnedItems;
                int extraItemOffset2 = extraItemOffset;
                Object item$iv$iv$iv = list3.get(index$iv$iv$iv);
                int index$iv = ((Number) item$iv$iv$iv).intValue();
                firstItemOffsets = firstItemOffsets2;
                int lane6 = $this$measure.getLaneInfo().getLane(index$iv);
                switch (lane6) {
                    case -2:
                    case -1:
                        int[] $this$all$iv3 = firstItemIndices;
                        firstItemIndices2 = firstItemIndices;
                        int length15 = $this$all$iv3.length;
                        int i19 = 0;
                        while (true) {
                            if (i19 >= length15) {
                                z7 = true;
                            } else {
                                int element$iv5 = $this$all$iv3[i19];
                                int i20 = i19;
                                int it3 = element$iv5 > index$iv ? 1 : 0;
                                if (it3 == 0) {
                                    z7 = false;
                                } else {
                                    i19 = i20 + 1;
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        firstItemIndices2 = firstItemIndices;
                        z7 = firstItemIndices2[lane6] > index$iv;
                        break;
                }
                if (z7) {
                    boolean beforeVisibleBounds$iv5 = beforeVisibleBounds$iv4;
                    long spanRange$iv = $this$calculateExtraItems$iv.m876getSpanRangelOCCd4c($this$calculateExtraItems$iv.getItemProvider(), index$iv, 0);
                    if (extraItemsBefore == null) {
                        Object result$iv = new ArrayList();
                        list2 = (List) result$iv;
                    } else {
                        list2 = extraItemsBefore;
                    }
                    LazyStaggeredGridMeasuredItem measuredItem$iv = $this$calculateExtraItems$iv.getMeasuredItemProvider().m885getAndMeasurejy6DScQ(index$iv, spanRange$iv);
                    int index$iv2 = extraItemOffset2 - measuredItem$iv.getMainAxisSizeWithSpacings();
                    beforeVisibleBounds$iv3 = beforeVisibleBounds$iv5;
                    measuredItem$iv.position(index$iv2, 0, mainAxisLayoutSize);
                    list2.add(measuredItem$iv);
                    extraItemsBefore = list2;
                    extraItemOffset = index$iv2;
                } else {
                    beforeVisibleBounds$iv3 = beforeVisibleBounds$iv4;
                    extraItemOffset = extraItemOffset2;
                }
                if (size3 >= 0) {
                    pinnedItems = list3;
                    $i$f$calculateExtraItems2 = $i$f$calculateExtraItems2;
                    firstItemOffsets2 = firstItemOffsets;
                    $this$calculateExtraItems$iv = $this$calculateExtraItems$iv;
                    beforeVisibleBounds$iv4 = beforeVisibleBounds$iv3;
                    firstItemIndices = firstItemIndices2;
                    contentPadding2 = contentPadding;
                }
            }
        } else {
            contentPadding = contentPadding2;
            firstItemOffsets = firstItemOffsets2;
            firstItemIndices2 = firstItemIndices;
        }
        if (extraItemsBefore == null) {
            extraItemsBefore = CollectionsKt.emptyList();
        }
        List<LazyStaggeredGridMeasuredItem> listCalculateVisibleItems = calculateVisibleItems($this$measure, measuredItems, $this$transform$iv, mainAxisLayoutSize);
        int extraItemOffset3 = $this$transform$iv[0];
        boolean beforeVisibleBounds$iv6 = false;
        LazyStaggeredGridMeasureContext $this$calculateExtraItems$iv2 = $this$measure;
        int laneToCheckForGaps3 = 0;
        List<Integer> pinnedItems2 = $this$calculateExtraItems$iv2.getPinnedItems();
        int extraItemOffset4 = pinnedItems2.size();
        int index$iv$iv$iv2 = 0;
        List extraItemsAfter = null;
        int extraItemOffset5 = extraItemOffset3;
        while (index$iv$iv$iv2 < extraItemOffset4) {
            int i21 = extraItemOffset4;
            List<Integer> list4 = pinnedItems2;
            Object item$iv$iv$iv2 = list4.get(index$iv$iv$iv2);
            int index$iv3 = ((Number) item$iv$iv$iv2).intValue();
            int index$iv$iv$iv3 = index$iv$iv$iv2;
            if (index$iv3 < itemCount) {
                beforeVisibleBounds$iv = beforeVisibleBounds$iv6;
                int lane7 = $this$measure.getLaneInfo().getLane(index$iv3);
                switch (lane7) {
                    case -2:
                    case -1:
                        $i$f$calculateExtraItems = laneToCheckForGaps3;
                        int $i$f$calculateExtraItems3 = currentItemIndices3.length;
                        int i22 = 0;
                        while (true) {
                            if (i22 >= $i$f$calculateExtraItems3) {
                                beforeVisibleBounds$iv2 = true;
                            } else {
                                int element$iv6 = currentItemIndices3[i22];
                                int i23 = i22;
                                int it4 = element$iv6 < index$iv3 ? 1 : 0;
                                if (it4 == 0) {
                                    beforeVisibleBounds$iv2 = false;
                                } else {
                                    i22 = i23 + 1;
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        $i$f$calculateExtraItems = laneToCheckForGaps3;
                        beforeVisibleBounds$iv2 = currentItemIndices3[lane7] < index$iv3;
                        break;
                }
            } else {
                beforeVisibleBounds$iv = beforeVisibleBounds$iv6;
                $i$f$calculateExtraItems = laneToCheckForGaps3;
                beforeVisibleBounds$iv2 = false;
            }
            if (beforeVisibleBounds$iv2) {
                long spanRange$iv2 = $this$calculateExtraItems$iv2.m876getSpanRangelOCCd4c($this$calculateExtraItems$iv2.getItemProvider(), index$iv3, 0);
                if (extraItemsAfter == null) {
                    Object result$iv2 = new ArrayList();
                    list = (List) result$iv2;
                } else {
                    list = extraItemsAfter;
                }
                LazyStaggeredGridMeasuredItem measuredItem$iv2 = $this$calculateExtraItems$iv2.getMeasuredItemProvider().m885getAndMeasurejy6DScQ(index$iv3, spanRange$iv2);
                measuredItem$iv2.position(extraItemOffset5, 0, mainAxisLayoutSize);
                extraItemOffset5 += measuredItem$iv2.getMainAxisSizeWithSpacings();
                list.add(measuredItem$iv2);
                extraItemsAfter = list;
            }
            index$iv$iv$iv2 = index$iv$iv$iv3 + 1;
            laneToCheckForGaps2 = laneToCheckForGaps2;
            extraItemOffset4 = i21;
            pinnedItems2 = list4;
            beforeVisibleBounds$iv6 = beforeVisibleBounds$iv;
            laneToCheckForGaps3 = $i$f$calculateExtraItems;
            $this$calculateExtraItems$iv2 = $this$calculateExtraItems$iv2;
            itemCount = itemCount;
        }
        int itemCount2 = itemCount;
        if (extraItemsAfter == null) {
            extraItemsAfter = CollectionsKt.emptyList();
        }
        final List positionedItems = new ArrayList();
        positionedItems.addAll(extraItemsBefore);
        positionedItems.addAll(listCalculateVisibleItems);
        positionedItems.addAll(extraItemsAfter);
        $this$measure.getState().getItemAnimator$foundation_release().onMeasured((int) consumedScroll, layoutWidth4, layoutHeight4, positionedItems, $this$measure.getMeasuredItemProvider().getKeyIndexMap(), $this$measure.getMeasuredItemProvider(), $this$measure.getIsVertical(), false, $this$measure.getLaneCount(), false, ArraysKt.minOrThrow(firstItemOffsets), ArraysKt.maxOrThrow(currentItemOffsets) + contentPadding, $this$measure.getCoroutineScope(), $this$measure.getGraphicsContext());
        int layoutHeight5 = layoutHeight4;
        long disappearingItemsSize2 = $this$measure.getState().getItemAnimator$foundation_release().m835getMinSizeToFitDisappearingItemsYbymL2g();
        if (IntSize.m6790equalsimpl0(disappearingItemsSize2, IntSize.INSTANCE.m6797getZeroYbymL2g())) {
            layoutHeight2 = layoutHeight5;
            layoutWidth2 = layoutWidth4;
        } else {
            int oldMainAxisSize = $this$measure.getIsVertical() ? layoutHeight5 : layoutWidth4;
            int layoutWidth5 = ConstraintsKt.m6592constrainWidthK40F9xA($this$measure.getConstraints(), Math.max(layoutWidth4, IntSize.m6792getWidthimpl(disappearingItemsSize2)));
            int layoutHeight6 = ConstraintsKt.m6591constrainHeightK40F9xA($this$measure.getConstraints(), Math.max(layoutHeight5, IntSize.m6791getHeightimpl(disappearingItemsSize2)));
            if ($this$measure.getIsVertical()) {
            }
            if (newMainAxisSize != oldMainAxisSize) {
                newMainAxisSize = layoutWidth5;
                int index$iv4 = 0;
                int size4 = $this$fastForEach$iv.size();
                while (index$iv4 < size4) {
                    newMainAxisSize = layoutHeight6;
                    $this$fastForEach$iv = positionedItems;
                    Object item$iv = $this$fastForEach$iv.get(index$iv4);
                    List $this$fastForEach$iv2 = $this$fastForEach$iv;
                    LazyStaggeredGridMeasuredItem it5 = (LazyStaggeredGridMeasuredItem) item$iv;
                    it5.updateMainAxisLayoutSize(newMainAxisSize);
                    index$iv4++;
                    $this$fastForEach$iv = $this$fastForEach$iv2;
                }
                newMainAxisSize = layoutHeight6;
                $this$fastForEach$iv = positionedItems;
            }
            newMainAxisSize = layoutWidth5;
            newMainAxisSize = layoutHeight6;
            layoutWidth2 = layoutWidth5;
            layoutHeight2 = layoutHeight6;
        }
        int[] $this$any$iv2 = currentItemOffsets;
        int length16 = $this$any$iv2.length;
        int i24 = 0;
        while (true) {
            if (i24 < length16) {
                int element$iv7 = $this$any$iv2[i24];
                int[] $this$any$iv3 = $this$any$iv2;
                if (element$iv7 > $this$measure.getMainAxisAvailableSize()) {
                    z5 = true;
                } else {
                    i24++;
                    $this$any$iv2 = $this$any$iv3;
                }
            } else {
                z5 = false;
            }
        }
        if (z5) {
            canScrollForward = true;
        } else {
            int[] $this$all$iv4 = currentItemIndices3;
            int length17 = $this$all$iv4.length;
            int i25 = 0;
            while (true) {
                if (i25 < length17) {
                    int element$iv8 = $this$all$iv4[i25];
                    int[] $this$all$iv5 = $this$all$iv4;
                    if (element$iv8 < itemCount2 + (-1)) {
                        i25++;
                        $this$all$iv4 = $this$all$iv5;
                    } else {
                        z6 = false;
                    }
                } else {
                    z6 = true;
                }
            }
            if (z6) {
                canScrollForward = true;
            } else {
                canScrollForward = false;
            }
        }
        int maxOffset2 = offset3;
        return new LazyStaggeredGridMeasureResult(firstItemIndices2, firstItemOffsets, consumedScroll, MeasureScope.layout$default(scope$iv, layoutWidth2, layoutHeight2, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$30
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Placeable.PlacementScope $this$layout) {
                List<LazyStaggeredGridMeasuredItem> list5 = positionedItems;
                LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext = $this$measure;
                int size5 = list5.size();
                for (int index$iv5 = 0; index$iv5 < size5; index$iv5++) {
                    Object item$iv2 = list5.get(index$iv5);
                    LazyStaggeredGridMeasuredItem item3 = (LazyStaggeredGridMeasuredItem) item$iv2;
                    item3.place($this$layout, lazyStaggeredGridMeasureContext);
                }
                ObservableScopeInvalidator.m844attachToScopeimpl($this$measure.getState().m889getPlacementScopeInvalidatorzYiylxw$foundation_release());
            }
        }, 4, null), canScrollForward, $this$measure.getIsVertical(), remeasureNeeded2, $this$measure.getResolvedSlots(), $this$measure.getItemProvider().getSpanProvider(), scope$iv, itemCount2, listCalculateVisibleItems, IntSizeKt.IntSize(layoutWidth2, layoutHeight2), minOffset, maxOffset2, $this$measure.getBeforeContentPadding(), $this$measure.getAfterContentPadding(), $this$measure.getMainAxisSpacing(), $this$measure.getCoroutineScope(), null);
    }

    private static final boolean measure$lambda$38$hasSpaceBeforeFirst(int[] firstItemIndices, int[] firstItemOffsets, LazyStaggeredGridMeasureContext $this_measure) {
        int length = firstItemIndices.length;
        for (int lane = 0; lane < length; lane++) {
            int itemIndex = firstItemIndices[lane];
            int itemOffset = firstItemOffsets[lane];
            if (itemOffset < Math.max(-$this_measure.getMainAxisSpacing(), 0) && itemIndex > 0) {
                return true;
            }
        }
        return false;
    }

    private static final boolean measure$lambda$38$misalignedStart(int[] firstItemIndices, LazyStaggeredGridMeasureContext $this_measure, int[] firstItemOffsets, int referenceLane) {
        int lane = 0;
        int length = firstItemIndices.length;
        while (true) {
            boolean misalignedOffsets = false;
            if (lane < length) {
                if (findPreviousItemIndex($this_measure, firstItemIndices[lane], lane) == -1 && firstItemOffsets[lane] != firstItemOffsets[referenceLane]) {
                    misalignedOffsets = true;
                }
                if (misalignedOffsets) {
                    return true;
                }
                lane++;
            } else {
                int length2 = firstItemIndices.length;
                for (int lane2 = 0; lane2 < length2; lane2++) {
                    boolean moreItemsInOtherLanes = findPreviousItemIndex($this_measure, firstItemIndices[lane2], lane2) != -1 && firstItemOffsets[lane2] >= firstItemOffsets[referenceLane];
                    if (moreItemsInOtherLanes) {
                        return true;
                    }
                }
                int firstItemLane = $this_measure.getLaneInfo().getLane(0);
                return (firstItemLane == 0 || firstItemLane == -1 || firstItemLane == -2) ? false : true;
            }
        }
    }

    private static final List<LazyStaggeredGridMeasuredItem> calculateVisibleItems(LazyStaggeredGridMeasureContext $this$calculateVisibleItems, ArrayDeque<LazyStaggeredGridMeasuredItem>[] arrayDequeArr, int[] itemScrollOffsets, int mainAxisLayoutSize) {
        boolean z;
        ArrayDeque<LazyStaggeredGridMeasuredItem>[] arrayDequeArr2 = arrayDequeArr;
        int[] iArr = itemScrollOffsets;
        int size = 0;
        for (ArrayDeque<LazyStaggeredGridMeasuredItem> arrayDeque : arrayDequeArr2) {
            size += arrayDeque.size();
        }
        ArrayList positionedItems = new ArrayList(size);
        while (true) {
            int length = arrayDequeArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                if (!arrayDequeArr[i].isEmpty()) {
                    z = true;
                    break;
                }
                i++;
            }
            if (!z) {
                return positionedItems;
            }
            int result$iv = -1;
            int min$iv = Integer.MAX_VALUE;
            int length2 = arrayDequeArr.length;
            for (int i$iv = 0; i$iv < length2; i$iv++) {
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemFirstOrNull = arrayDequeArr[i$iv].firstOrNull();
                int value$iv = lazyStaggeredGridMeasuredItemFirstOrNull != null ? lazyStaggeredGridMeasuredItemFirstOrNull.getIndex() : Integer.MAX_VALUE;
                if (min$iv > value$iv) {
                    min$iv = value$iv;
                    result$iv = i$iv;
                }
            }
            LazyStaggeredGridMeasuredItem item = arrayDequeArr2[result$iv].removeFirst();
            if (item.getLane() == result$iv) {
                long spanRange = SpanRange.m891constructorimpl(item.getLane(), item.getSpan());
                int mainAxisOffset = m880maxInRangejy6DScQ(iArr, spanRange);
                int crossAxisOffset = $this$calculateVisibleItems.getResolvedSlots().getPositions()[result$iv];
                item.position(mainAxisOffset, crossAxisOffset, mainAxisLayoutSize);
                positionedItems.add(item);
                int i2 = (int) (spanRange & 4294967295L);
                for (int i$iv2 = (int) (spanRange >> 32); i$iv2 < i2; i$iv2++) {
                    int lane = i$iv2;
                    itemScrollOffsets[lane] = item.getMainAxisSizeWithSpacings() + mainAxisOffset;
                }
                arrayDequeArr2 = arrayDequeArr;
                iArr = itemScrollOffsets;
            }
        }
    }

    private static final List<LazyStaggeredGridMeasuredItem> calculateExtraItems(LazyStaggeredGridMeasureContext $this$calculateExtraItems, Function1<? super LazyStaggeredGridMeasuredItem, Unit> function1, Function1<? super Integer, Boolean> function2, boolean beforeVisibleBounds) {
        Function1<? super Integer, Boolean> function3 = function2;
        int $i$f$calculateExtraItems = 0;
        ArrayList arrayList = null;
        List<Integer> pinnedItems = $this$calculateExtraItems.getPinnedItems();
        int i = 0;
        if (beforeVisibleBounds) {
            int size = pinnedItems.size() - 1;
            if (size >= 0) {
                while (true) {
                    int index$iv$iv = size;
                    size--;
                    Object item$iv$iv = pinnedItems.get(index$iv$iv);
                    int index = ((Number) item$iv$iv).intValue();
                    if (function3.invoke(Integer.valueOf(index)).booleanValue()) {
                        ArrayList arrayList2 = arrayList;
                        long spanRange = $this$calculateExtraItems.m876getSpanRangelOCCd4c($this$calculateExtraItems.getItemProvider(), index, i);
                        ArrayList arrayList3 = arrayList2 == null ? new ArrayList() : arrayList2;
                        LazyStaggeredGridMeasuredItem measuredItem = $this$calculateExtraItems.getMeasuredItemProvider().m885getAndMeasurejy6DScQ(index, spanRange);
                        function1.invoke(measuredItem);
                        arrayList3.add(measuredItem);
                        arrayList = arrayList3;
                    }
                    if (size < 0) {
                        break;
                    }
                    $i$f$calculateExtraItems = $i$f$calculateExtraItems;
                    i = 0;
                }
            }
        } else {
            List<Integer> list = pinnedItems;
            int index$iv$iv2 = 0;
            int size2 = list.size();
            while (index$iv$iv2 < size2) {
                Object item$iv$iv2 = list.get(index$iv$iv2);
                int index2 = ((Number) item$iv$iv2).intValue();
                if (function3.invoke(Integer.valueOf(index2)).booleanValue()) {
                    long spanRange2 = $this$calculateExtraItems.m876getSpanRangelOCCd4c($this$calculateExtraItems.getItemProvider(), index2, 0);
                    if (arrayList == null) {
                        Object result = new ArrayList();
                        arrayList = (List) result;
                    }
                    LazyStaggeredGridMeasuredItem measuredItem2 = $this$calculateExtraItems.getMeasuredItemProvider().m885getAndMeasurejy6DScQ(index2, spanRange2);
                    function1.invoke(measuredItem2);
                    arrayList.add(measuredItem2);
                }
                index$iv$iv2++;
                function3 = function2;
                list = list;
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    static /* synthetic */ void fastForEach$default(List $this$fastForEach_u24default, boolean reverse, Function1 action, int i, Object obj) {
        if ((i & 1) != 0) {
            reverse = false;
        }
        if (reverse) {
            int size = $this$fastForEach_u24default.size() - 1;
            if (size < 0) {
                return;
            }
            do {
                int index$iv = size;
                size--;
                Object item$iv = $this$fastForEach_u24default.get(index$iv);
                action.invoke(item$iv);
            } while (size >= 0);
            return;
        }
        int size2 = $this$fastForEach_u24default.size();
        for (int index$iv2 = 0; index$iv2 < size2; index$iv2++) {
            Object item$iv2 = $this$fastForEach_u24default.get(index$iv2);
            action.invoke(item$iv2);
        }
    }

    private static final <T> void fastForEach(List<? extends T> list, boolean reverse, Function1<? super T, Unit> function1) {
        if (reverse) {
            int size = list.size() - 1;
            if (size < 0) {
                return;
            }
            do {
                int index$iv = size;
                size--;
                Object item$iv = list.get(index$iv);
                function1.invoke(item$iv);
            } while (size >= 0);
            return;
        }
        int size2 = list.size();
        for (int index$iv2 = 0; index$iv2 < size2; index$iv2++) {
            Object item$iv2 = list.get(index$iv2);
            function1.invoke(item$iv2);
        }
    }

    /* JADX INFO: renamed from: forEach-nIS5qE8, reason: not valid java name */
    private static final void m879forEachnIS5qE8(long $this$forEach_u2dnIS5qE8, Function1<? super Integer, Unit> function1) {
        int i = (int) (4294967295L & $this$forEach_u2dnIS5qE8);
        for (int i2 = (int) ($this$forEach_u2dnIS5qE8 >> 32); i2 < i; i2++) {
            function1.invoke(Integer.valueOf(i2));
        }
    }

    private static final void offsetBy(int[] $this$offsetBy, int delta) {
        int length = $this$offsetBy.length;
        for (int i = 0; i < length; i++) {
            $this$offsetBy[i] = $this$offsetBy[i] + delta;
        }
    }

    /* JADX INFO: renamed from: maxInRange-jy6DScQ, reason: not valid java name */
    private static final int m880maxInRangejy6DScQ(int[] $this$maxInRange_u2djy6DScQ, long indexRange) {
        int max = Integer.MIN_VALUE;
        int i = (int) (4294967295L & indexRange);
        for (int i$iv = (int) (indexRange >> 32); i$iv < i; i$iv++) {
            int it = i$iv;
            max = Math.max(max, $this$maxInRange_u2djy6DScQ[it]);
        }
        return max;
    }

    public static /* synthetic */ int indexOfMinValue$default(int[] iArr, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Integer.MIN_VALUE;
        }
        return indexOfMinValue(iArr, i);
    }

    public static final int indexOfMinValue(int[] $this$indexOfMinValue, int minBound) {
        int result = -1;
        int min = Integer.MAX_VALUE;
        int length = $this$indexOfMinValue.length;
        for (int i = 0; i < length; i++) {
            int i2 = minBound + 1;
            int i3 = $this$indexOfMinValue[i];
            boolean z = false;
            if (i2 <= i3 && i3 < min) {
                z = true;
            }
            if (z) {
                min = $this$indexOfMinValue[i];
                result = i;
            }
        }
        return result;
    }

    private static final <T> int indexOfMinBy(T[] tArr, Function1<? super T, Integer> function1) {
        int result = -1;
        int min = Integer.MAX_VALUE;
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            int value = function1.invoke(tArr[i]).intValue();
            if (min > value) {
                min = value;
                result = i;
            }
        }
        return result;
    }

    private static final int indexOfMaxValue(int[] $this$indexOfMaxValue) {
        int result = -1;
        int max = Integer.MIN_VALUE;
        int length = $this$indexOfMaxValue.length;
        for (int i = 0; i < length; i++) {
            if (max < $this$indexOfMaxValue[i]) {
                max = $this$indexOfMaxValue[i];
                result = i;
            }
        }
        return result;
    }

    private static final int[] transform(int[] $this$transform, Function1<? super Integer, Integer> function1) {
        int length = $this$transform.length;
        for (int i = 0; i < length; i++) {
            $this$transform[i] = function1.invoke(Integer.valueOf($this$transform[i])).intValue();
        }
        return $this$transform;
    }

    private static final void ensureIndicesInRange(LazyStaggeredGridMeasureContext $this$ensureIndicesInRange, int[] indices, int itemCount) {
        int length = indices.length - 1;
        if (length >= 0) {
            do {
                int i = length;
                length--;
                while (true) {
                    if (indices[i] < itemCount && $this$ensureIndicesInRange.getLaneInfo().assignedToLane(indices[i], i)) {
                        break;
                    } else {
                        indices[i] = findPreviousItemIndex($this$ensureIndicesInRange, indices[i], i);
                    }
                }
                if (indices[i] >= 0 && !$this$ensureIndicesInRange.isFullSpan($this$ensureIndicesInRange.getItemProvider(), indices[i])) {
                    $this$ensureIndicesInRange.getLaneInfo().setLane(indices[i], i);
                }
            } while (length >= 0);
        }
    }

    private static final int findPreviousItemIndex(LazyStaggeredGridMeasureContext $this$findPreviousItemIndex, int item, int lane) {
        return $this$findPreviousItemIndex.getLaneInfo().findPreviousItemIndex(item, lane);
    }
}
