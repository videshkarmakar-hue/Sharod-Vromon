package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.gestures.snapping.SnapPositionKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PagerMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aH\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002\u001aH\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0015H\u0002\u001a@\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0015H\u0002\u001a\u0017\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0082\b\u001a\u008c\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e*\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002\u001aj\u0010\u0014\u001a\u00020\u0004*\u00020\u001f2\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010(\u001a\u00020)2\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020<2\u0006\u0010*\u001a\u00020+2\u0006\u0010/\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001añ\u0001\u0010?\u001a\u00020@*\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u00103\u001a\u0002042\u0006\u0010A\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00062\u0006\u0010D\u001a\u0002022\u0006\u0010(\u001a\u00020)2\b\u00109\u001a\u0004\u0018\u00010:2\b\u00107\u001a\u0004\u0018\u0001082\u0006\u0010*\u001a\u00020+2\u0006\u00105\u001a\u0002062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2/\u0010I\u001a+\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u00190\u0015¢\u0006\u0002\bL\u0012\u0004\u0012\u00020M0JH\u0000ø\u0001\u0000¢\u0006\u0004\bN\u0010O\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006P"}, d2 = {"MaxPageOffset", "", "MinPageOffset", "calculateNewCurrentPage", "Landroidx/compose/foundation/pager/MeasuredPage;", "viewportSize", "", "visiblePagesInfo", "", "beforeContentPadding", "afterContentPadding", "itemSize", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "pageCount", "createPagesAfterList", "currentLastPage", "pagesCount", "beyondViewportPageCount", "pinnedPages", "getAndMeasure", "Lkotlin/Function1;", "createPagesBeforeList", "currentFirstPage", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "calculatePagesOffsets", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "pages", "extraPagesBefore", "extraPagesAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "pagesScrollOffset", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "reverseLayout", "", "density", "Landroidx/compose/ui/unit/Density;", "spaceBetweenPages", "pageAvailableSize", "index", "childConstraints", "Landroidx/compose/ui/unit/Constraints;", "pagerItemProvider", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "visualPageOffset", "Landroidx/compose/ui/unit/IntOffset;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getAndMeasure-SGf7dI0", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;IJLandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;JLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZI)Landroidx/compose/foundation/pager/MeasuredPage;", "measurePager", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "mainAxisAvailableSize", "currentPage", "currentPageOffset", "constraints", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "layout", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measurePager-bmk8ZPk", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;ILandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;IIIIIIJLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/Alignment$Horizontal;ZJIILjava/util/List;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Landroidx/compose/runtime/MutableState;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/pager/PagerMeasureResult;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PagerMeasureKt {
    public static final float MaxPageOffset = 0.5f;
    public static final float MinPageOffset = -0.5f;

    /* JADX INFO: renamed from: measurePager-bmk8ZPk, reason: not valid java name */
    public static final PagerMeasureResult m912measurePagerbmk8ZPk(final LazyLayoutMeasureScope $this$measurePager_u2dbmk8ZPk, int pageCount, final PagerLazyLayoutItemProvider pagerItemProvider, int mainAxisAvailableSize, int beforeContentPadding, int afterContentPadding, int spaceBetweenPages, int currentPage, int currentPageOffset, long constraints, final Orientation orientation, final Alignment.Vertical verticalAlignment, final Alignment.Horizontal horizontalAlignment, final boolean reverseLayout, final long visualPageOffset, final int pageAvailableSize, int beyondViewportPageCount, List<Integer> list, SnapPosition snapPosition, final MutableState<Unit> mutableState, CoroutineScope coroutineScope, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> function3) {
        int iM6575getMaxWidthimpl;
        int iM6574getMaxHeightimpl;
        int currentFirstPageScrollOffset;
        int index;
        int index2;
        int currentMainAxisOffset;
        int currentFirstPageScrollOffset2;
        int currentFirstPageScrollOffset3;
        MeasuredPage firstPage;
        int i;
        int i2;
        List<MeasuredPage> list2;
        List positionedPagesBefore;
        ArrayList arrayListEmptyList;
        float currentPageOffsetFraction;
        int i3;
        int i4 = beforeContentPadding;
        boolean z = true;
        if (!(i4 >= 0)) {
            throw new IllegalArgumentException("negative beforeContentPadding".toString());
        }
        if (!(afterContentPadding >= 0)) {
            throw new IllegalArgumentException("negative afterContentPadding".toString());
        }
        int pageSizeWithSpacing = RangesKt.coerceAtLeast(pageAvailableSize + spaceBetweenPages, 0);
        if (pageCount <= 0) {
            return new PagerMeasureResult(CollectionsKt.emptyList(), pageAvailableSize, spaceBetweenPages, afterContentPadding, orientation, -i4, mainAxisAvailableSize + afterContentPadding, false, beyondViewportPageCount, null, null, 0.0f, 0, false, snapPosition, function3.invoke(Integer.valueOf(Constraints.m6577getMinWidthimpl(constraints)), Integer.valueOf(Constraints.m6576getMinHeightimpl(constraints)), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Placeable.PlacementScope $this$invoke) {
                }
            }), false, null, null, coroutineScope, 393216, null);
        }
        Orientation orientation2 = orientation;
        if (orientation2 == Orientation.Vertical) {
            iM6575getMaxWidthimpl = Constraints.m6575getMaxWidthimpl(constraints);
        } else {
            iM6575getMaxWidthimpl = pageAvailableSize;
        }
        if (orientation2 != Orientation.Vertical) {
            iM6574getMaxHeightimpl = Constraints.m6574getMaxHeightimpl(constraints);
        } else {
            iM6574getMaxHeightimpl = pageAvailableSize;
        }
        final long childConstraints = ConstraintsKt.Constraints$default(0, iM6575getMaxWidthimpl, 0, iM6574getMaxHeightimpl, 5, null);
        int firstVisiblePage = currentPage;
        int firstVisiblePageOffset = currentPageOffset;
        while (firstVisiblePage > 0 && firstVisiblePageOffset > 0) {
            firstVisiblePage--;
            firstVisiblePageOffset -= pageSizeWithSpacing;
        }
        int firstVisiblePageScrollOffset = firstVisiblePageOffset * (-1);
        int currentFirstPage = firstVisiblePage;
        int currentFirstPageScrollOffset4 = firstVisiblePageScrollOffset;
        if (currentFirstPage >= pageCount) {
            currentFirstPage = pageCount - 1;
            currentFirstPageScrollOffset4 = 0;
        }
        ArrayDeque visiblePages = new ArrayDeque();
        int minOffset = (-i4) + (spaceBetweenPages < 0 ? spaceBetweenPages : 0);
        int previous = currentFirstPageScrollOffset4 + minOffset;
        int maxCrossAxis = 0;
        int currentFirstPage2 = currentFirstPage;
        while (previous < 0 && currentFirstPage2 > 0) {
            int currentFirstPageScrollOffset5 = previous;
            int currentFirstPageScrollOffset6 = currentFirstPage2 - 1;
            ArrayDeque visiblePages2 = visiblePages;
            MeasuredPage measuredPage = m911getAndMeasureSGf7dI0($this$measurePager_u2dbmk8ZPk, currentFirstPageScrollOffset6, childConstraints, pagerItemProvider, visualPageOffset, orientation2, horizontalAlignment, verticalAlignment, $this$measurePager_u2dbmk8ZPk.getLayoutDirection(), reverseLayout, pageAvailableSize);
            visiblePages2.add(0, measuredPage);
            maxCrossAxis = Math.max(maxCrossAxis, measuredPage.getCrossAxisSize());
            currentFirstPage2 = currentFirstPageScrollOffset6;
            orientation2 = orientation;
            visiblePages = visiblePages2;
            previous = currentFirstPageScrollOffset5 + pageSizeWithSpacing;
            minOffset = minOffset;
        }
        int currentFirstPageScrollOffset7 = previous;
        ArrayDeque visiblePages3 = visiblePages;
        int minOffset2 = minOffset;
        int maxCrossAxis2 = maxCrossAxis;
        if (currentFirstPageScrollOffset7 >= minOffset2) {
            currentFirstPageScrollOffset = currentFirstPageScrollOffset7;
        } else {
            currentFirstPageScrollOffset = minOffset2;
        }
        int currentFirstPageScrollOffset8 = currentFirstPageScrollOffset - minOffset2;
        int index3 = currentFirstPage2;
        int maxMainAxis = RangesKt.coerceAtLeast(mainAxisAvailableSize + afterContentPadding, 0);
        int currentMainAxisOffset2 = -currentFirstPageScrollOffset8;
        boolean remeasureNeeded = false;
        int pageSizeWithSpacing2 = 0;
        while (true) {
            index = index3;
            int index4 = visiblePages3.size();
            if (pageSizeWithSpacing2 >= index4) {
                break;
            }
            if (currentMainAxisOffset2 >= maxMainAxis) {
                visiblePages3.remove(pageSizeWithSpacing2);
                remeasureNeeded = true;
                index3 = index;
            } else {
                index3 = index + 1;
                currentMainAxisOffset2 += pageSizeWithSpacing;
                pageSizeWithSpacing2++;
            }
        }
        int index5 = currentMainAxisOffset2;
        int currentFirstPage3 = currentFirstPage2;
        int currentMainAxisOffset3 = pageSizeWithSpacing;
        int currentFirstPageScrollOffset9 = currentFirstPageScrollOffset8;
        boolean remeasureNeeded2 = remeasureNeeded;
        int currentFirstPageScrollOffset10 = index;
        int maxCrossAxis3 = maxCrossAxis2;
        while (currentFirstPageScrollOffset10 < pageCount && (index5 < maxMainAxis || index5 <= 0 || visiblePages3.isEmpty())) {
            int pageSizeWithSpacing3 = currentMainAxisOffset3;
            int pageSizeWithSpacing4 = index5;
            int maxMainAxis2 = maxMainAxis;
            int maxCrossAxis4 = maxCrossAxis3;
            MeasuredPage measuredPage2 = m911getAndMeasureSGf7dI0($this$measurePager_u2dbmk8ZPk, currentFirstPageScrollOffset10, childConstraints, pagerItemProvider, visualPageOffset, orientation, horizontalAlignment, verticalAlignment, $this$measurePager_u2dbmk8ZPk.getLayoutDirection(), reverseLayout, pageAvailableSize);
            int index6 = currentFirstPageScrollOffset10;
            int $i$f$debugLog = pageCount - 1;
            if (index6 == $i$f$debugLog) {
                i3 = pageAvailableSize;
            } else {
                i3 = pageSizeWithSpacing3;
            }
            int currentMainAxisOffset4 = pageSizeWithSpacing4 + i3;
            if (currentMainAxisOffset4 <= minOffset2 && index6 != pageCount - 1) {
                currentFirstPageScrollOffset9 -= pageSizeWithSpacing3;
                currentFirstPage3 = index6 + 1;
                remeasureNeeded2 = true;
            } else {
                maxCrossAxis4 = Math.max(maxCrossAxis4, measuredPage2.getCrossAxisSize());
                visiblePages3.add(measuredPage2);
            }
            maxCrossAxis3 = maxCrossAxis4;
            currentFirstPageScrollOffset10 = index6 + 1;
            index5 = currentMainAxisOffset4;
            currentMainAxisOffset3 = pageSizeWithSpacing3;
            maxMainAxis = maxMainAxis2;
        }
        int index7 = mainAxisAvailableSize;
        if (index5 >= index7) {
            index7 = index7;
            currentFirstPageScrollOffset10 = currentFirstPageScrollOffset10;
            index2 = 0;
            currentMainAxisOffset = currentFirstPageScrollOffset9;
        } else {
            int toScrollBack = index7 - index5;
            index5 += toScrollBack;
            int previousIndex = currentFirstPageScrollOffset9 - toScrollBack;
            while (true) {
                if (previousIndex >= i4) {
                    index2 = 0;
                    break;
                }
                if (currentFirstPage3 <= 0) {
                    index2 = 0;
                    break;
                }
                int currentFirstPageScrollOffset11 = previousIndex;
                int currentFirstPageScrollOffset12 = currentFirstPage3 - 1;
                MeasuredPage measuredPage3 = m911getAndMeasureSGf7dI0($this$measurePager_u2dbmk8ZPk, currentFirstPageScrollOffset12, childConstraints, pagerItemProvider, visualPageOffset, orientation, horizontalAlignment, verticalAlignment, $this$measurePager_u2dbmk8ZPk.getLayoutDirection(), reverseLayout, pageAvailableSize);
                visiblePages3.add(0, measuredPage3);
                maxCrossAxis3 = Math.max(maxCrossAxis3, measuredPage3.getCrossAxisSize());
                currentFirstPage3 = currentFirstPageScrollOffset12;
                i4 = beforeContentPadding;
                currentFirstPageScrollOffset10 = currentFirstPageScrollOffset10;
                previousIndex = currentFirstPageScrollOffset11 + currentMainAxisOffset3;
                index7 = index7;
            }
            if (previousIndex >= 0) {
                currentMainAxisOffset = previousIndex;
            } else {
                int currentMainAxisOffset5 = index5 + previousIndex;
                index5 = currentMainAxisOffset5;
                currentMainAxisOffset = 0;
            }
        }
        if ((currentMainAxisOffset >= 0 ? 1 : index2) == 0) {
            throw new IllegalArgumentException("invalid currentFirstPageScrollOffset".toString());
        }
        int visiblePagesScrollOffset = -currentMainAxisOffset;
        MeasuredPage firstPage2 = (MeasuredPage) visiblePages3.first();
        if (beforeContentPadding > 0 || spaceBetweenPages < 0) {
            int i5 = 0;
            int size = visiblePages3.size();
            while (true) {
                if (i5 >= size) {
                    currentFirstPageScrollOffset2 = currentMainAxisOffset;
                    break;
                }
                int size2 = currentMainAxisOffset3;
                if (currentMainAxisOffset == 0) {
                    currentFirstPageScrollOffset2 = currentMainAxisOffset;
                    break;
                }
                if (size2 > currentMainAxisOffset) {
                    currentFirstPageScrollOffset2 = currentMainAxisOffset;
                    break;
                }
                currentFirstPageScrollOffset2 = currentMainAxisOffset;
                int currentFirstPageScrollOffset13 = CollectionsKt.getLastIndex(visiblePages3);
                if (i5 == currentFirstPageScrollOffset13) {
                    break;
                }
                int currentFirstPageScrollOffset14 = i5 + 1;
                firstPage2 = (MeasuredPage) visiblePages3.get(currentFirstPageScrollOffset14);
                i5++;
                currentMainAxisOffset = currentFirstPageScrollOffset2 - size2;
            }
            currentFirstPageScrollOffset3 = currentFirstPageScrollOffset2;
            firstPage = firstPage2;
        } else {
            currentFirstPageScrollOffset3 = currentMainAxisOffset;
            firstPage = firstPage2;
        }
        int maxCrossAxis5 = maxCrossAxis3;
        int maxCrossAxis6 = currentFirstPage3;
        List<MeasuredPage> listCreatePagesBeforeList = createPagesBeforeList(maxCrossAxis6, beyondViewportPageCount, list, new Function1<Integer, MeasuredPage>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesBefore$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ MeasuredPage invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final MeasuredPage invoke(int it) {
                return PagerMeasureKt.m911getAndMeasureSGf7dI0($this$measurePager_u2dbmk8ZPk, it, childConstraints, pagerItemProvider, visualPageOffset, orientation, horizontalAlignment, verticalAlignment, $this$measurePager_u2dbmk8ZPk.getLayoutDirection(), reverseLayout, pageAvailableSize);
            }
        });
        int size3 = listCreatePagesBeforeList.size();
        int index$iv = 0;
        int maxCrossAxis7 = maxCrossAxis5;
        while (index$iv < size3) {
            Object item$iv = listCreatePagesBeforeList.get(index$iv);
            maxCrossAxis7 = Math.max(maxCrossAxis7, ((MeasuredPage) item$iv).getCrossAxisSize());
            index$iv++;
            visiblePages3 = visiblePages3;
        }
        ArrayDeque visiblePages4 = visiblePages3;
        List<MeasuredPage> listCreatePagesAfterList = createPagesAfterList(((MeasuredPage) visiblePages4.last()).getIndex(), pageCount, beyondViewportPageCount, list, new Function1<Integer, MeasuredPage>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesAfter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ MeasuredPage invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final MeasuredPage invoke(int it) {
                return PagerMeasureKt.m911getAndMeasureSGf7dI0($this$measurePager_u2dbmk8ZPk, it, childConstraints, pagerItemProvider, visualPageOffset, orientation, horizontalAlignment, verticalAlignment, $this$measurePager_u2dbmk8ZPk.getLayoutDirection(), reverseLayout, pageAvailableSize);
            }
        });
        int size4 = listCreatePagesAfterList.size();
        int maxCrossAxis8 = maxCrossAxis7;
        for (int index$iv2 = 0; index$iv2 < size4; index$iv2++) {
            Object item$iv2 = listCreatePagesAfterList.get(index$iv2);
            maxCrossAxis8 = Math.max(maxCrossAxis8, ((MeasuredPage) item$iv2).getCrossAxisSize());
        }
        boolean noExtraPages = Intrinsics.areEqual(firstPage, visiblePages4.first()) && listCreatePagesBeforeList.isEmpty() && listCreatePagesAfterList.isEmpty();
        if (orientation == Orientation.Vertical) {
            i = maxCrossAxis8;
        } else {
            i = index5;
        }
        int layoutWidth = ConstraintsKt.m6592constrainWidthK40F9xA(constraints, i);
        if (orientation == Orientation.Vertical) {
            i2 = index5;
        } else {
            i2 = maxCrossAxis8;
        }
        int layoutHeight = ConstraintsKt.m6591constrainHeightK40F9xA(constraints, i2);
        int currentMainAxisOffset6 = index5;
        int maxOffset = index7;
        final List<MeasuredPage> listCalculatePagesOffsets = calculatePagesOffsets($this$measurePager_u2dbmk8ZPk, visiblePages4, listCreatePagesBeforeList, listCreatePagesAfterList, layoutWidth, layoutHeight, currentMainAxisOffset6, maxOffset, visiblePagesScrollOffset, orientation, reverseLayout, $this$measurePager_u2dbmk8ZPk, spaceBetweenPages, pageAvailableSize);
        if (noExtraPages) {
            list2 = listCalculatePagesOffsets;
        } else {
            int $i$f$fastFilter = 0;
            ArrayList target$iv = new ArrayList(listCalculatePagesOffsets.size());
            int index$iv$iv = 0;
            int size5 = listCalculatePagesOffsets.size();
            while (index$iv$iv < size5) {
                MeasuredPage measuredPage4 = listCalculatePagesOffsets.get(index$iv$iv);
                MeasuredPage it = measuredPage4;
                int i6 = size5;
                int index8 = it.getIndex();
                int $i$f$fastFilter2 = $i$f$fastFilter;
                int $i$f$fastFilter3 = ((MeasuredPage) visiblePages4.first()).getIndex();
                if (index8 >= $i$f$fastFilter3 && it.getIndex() <= ((MeasuredPage) visiblePages4.last()).getIndex()) {
                    target$iv.add(measuredPage4);
                }
                index$iv$iv++;
                size5 = i6;
                $i$f$fastFilter = $i$f$fastFilter2;
            }
            list2 = target$iv;
        }
        if (listCreatePagesBeforeList.isEmpty()) {
            positionedPagesBefore = CollectionsKt.emptyList();
        } else {
            ArrayList target$iv2 = new ArrayList(listCalculatePagesOffsets.size());
            int size6 = listCalculatePagesOffsets.size();
            int index$iv$iv2 = 0;
            while (index$iv$iv2 < size6) {
                MeasuredPage it2 = listCalculatePagesOffsets.get(index$iv$iv2);
                int i7 = size6;
                int index9 = it2.getIndex();
                int index$iv$iv3 = index$iv$iv2;
                int index$iv$iv4 = ((MeasuredPage) visiblePages4.first()).getIndex();
                if (index9 < index$iv$iv4) {
                    target$iv2.add(it2);
                }
                index$iv$iv2 = index$iv$iv3 + 1;
                size6 = i7;
            }
            positionedPagesBefore = target$iv2;
        }
        if (listCreatePagesAfterList.isEmpty()) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            int $i$f$fastFilter4 = 0;
            ArrayList target$iv3 = new ArrayList(listCalculatePagesOffsets.size());
            int index$iv$iv5 = 0;
            int size7 = listCalculatePagesOffsets.size();
            while (index$iv$iv5 < size7) {
                MeasuredPage it3 = listCalculatePagesOffsets.get(index$iv$iv5);
                int i8 = size7;
                int index10 = it3.getIndex();
                int $i$f$fastFilter5 = $i$f$fastFilter4;
                int $i$f$fastFilter6 = ((MeasuredPage) visiblePages4.last()).getIndex();
                if (index10 > $i$f$fastFilter6) {
                    target$iv3.add(it3);
                }
                index$iv$iv5++;
                size7 = i8;
                $i$f$fastFilter4 = $i$f$fastFilter5;
            }
            arrayListEmptyList = target$iv3;
        }
        List positionedPagesAfter = arrayListEmptyList;
        int i9 = orientation == Orientation.Vertical ? layoutHeight : layoutWidth;
        MeasuredPage firstPage3 = firstPage;
        List visiblePagesInfo = list2;
        int pageSizeWithSpacing5 = currentMainAxisOffset3;
        MeasuredPage newCurrentPage = calculateNewCurrentPage(i9, visiblePagesInfo, beforeContentPadding, afterContentPadding, pageSizeWithSpacing5, snapPosition, pageCount);
        int snapOffset = snapPosition.position(mainAxisAvailableSize, pageAvailableSize, beforeContentPadding, afterContentPadding, newCurrentPage != null ? newCurrentPage.getIndex() : 0, pageCount);
        int currentPagePositionOffset = newCurrentPage != null ? newCurrentPage.getOffset() : 0;
        if (pageSizeWithSpacing5 == 0) {
            currentPageOffsetFraction = 0.0f;
        } else {
            currentPageOffsetFraction = RangesKt.coerceIn((snapOffset - currentPagePositionOffset) / pageSizeWithSpacing5, -0.5f, 0.5f);
        }
        MeasureResult measureResultInvoke = function3.invoke(Integer.valueOf(layoutWidth), Integer.valueOf(layoutHeight), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$14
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
            public final void invoke2(Placeable.PlacementScope $this$invoke) {
                List<MeasuredPage> list3 = listCalculatePagesOffsets;
                int size8 = list3.size();
                for (int index$iv3 = 0; index$iv3 < size8; index$iv3++) {
                    Object item$iv3 = list3.get(index$iv3);
                    MeasuredPage it4 = (MeasuredPage) item$iv3;
                    it4.place($this$invoke);
                }
                ObservableScopeInvalidator.m844attachToScopeimpl(mutableState);
            }
        });
        int pageSizeWithSpacing6 = -beforeContentPadding;
        int i10 = maxOffset + afterContentPadding;
        if (currentFirstPageScrollOffset10 >= pageCount && currentMainAxisOffset6 <= maxOffset) {
            z = false;
        }
        return new PagerMeasureResult(list2, pageAvailableSize, spaceBetweenPages, afterContentPadding, orientation, pageSizeWithSpacing6, i10, reverseLayout, beyondViewportPageCount, firstPage3, newCurrentPage, currentPageOffsetFraction, currentFirstPageScrollOffset3, z, snapPosition, measureResultInvoke, remeasureNeeded2, positionedPagesBefore, positionedPagesAfter, coroutineScope);
    }

    private static final List<MeasuredPage> createPagesAfterList(int currentLastPage, int pagesCount, int beyondViewportPageCount, List<Integer> list, Function1<? super Integer, MeasuredPage> function1) {
        ArrayList arrayList = null;
        int end = Math.min(currentLastPage + beyondViewportPageCount, pagesCount - 1);
        int i = currentLastPage + 1;
        if (i <= end) {
            while (true) {
                if (arrayList == null) {
                    Object list2 = new ArrayList();
                    arrayList = (List) list2;
                }
                arrayList.add(function1.invoke(Integer.valueOf(i)));
                if (i == end) {
                    break;
                }
                i++;
            }
        }
        int size = list.size();
        for (int index$iv = 0; index$iv < size; index$iv++) {
            Object item$iv = list.get(index$iv);
            int pageIndex = ((Number) item$iv).intValue();
            boolean z = false;
            if (end + 1 <= pageIndex && pageIndex < pagesCount) {
                z = true;
            }
            if (z) {
                if (arrayList == null) {
                    Object list3 = new ArrayList();
                    arrayList = (List) list3;
                }
                arrayList.add(function1.invoke(Integer.valueOf(pageIndex)));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final List<MeasuredPage> createPagesBeforeList(int currentFirstPage, int beyondViewportPageCount, List<Integer> list, Function1<? super Integer, MeasuredPage> function1) {
        ArrayList arrayList = null;
        int start = Math.max(0, currentFirstPage - beyondViewportPageCount);
        int i = currentFirstPage - 1;
        if (start <= i) {
            while (true) {
                if (arrayList == null) {
                    Object list2 = new ArrayList();
                    arrayList = (List) list2;
                }
                arrayList.add(function1.invoke(Integer.valueOf(i)));
                if (i == start) {
                    break;
                }
                i--;
            }
        }
        int size = list.size();
        for (int index$iv = 0; index$iv < size; index$iv++) {
            Object item$iv = list.get(index$iv);
            int pageIndex = ((Number) item$iv).intValue();
            if (pageIndex < start) {
                if (arrayList == null) {
                    Object list3 = new ArrayList();
                    arrayList = (List) list3;
                }
                arrayList.add(function1.invoke(Integer.valueOf(pageIndex)));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final MeasuredPage calculateNewCurrentPage(int viewportSize, List<MeasuredPage> list, int beforeContentPadding, int afterContentPadding, int itemSize, SnapPosition snapPosition, int pageCount) {
        Object maxElem$iv;
        if (!list.isEmpty()) {
            maxElem$iv = list.get(0);
            MeasuredPage it = (MeasuredPage) maxElem$iv;
            float maxValue$iv = -Math.abs(SnapPositionKt.calculateDistanceToDesiredSnapPosition(viewportSize, beforeContentPadding, afterContentPadding, itemSize, it.getOffset(), it.getIndex(), snapPosition, pageCount));
            int i$iv = 1;
            int lastIndex = CollectionsKt.getLastIndex(list);
            if (1 <= lastIndex) {
                while (true) {
                    Object e$iv = list.get(i$iv);
                    MeasuredPage it2 = (MeasuredPage) e$iv;
                    float v$iv = -Math.abs(SnapPositionKt.calculateDistanceToDesiredSnapPosition(viewportSize, beforeContentPadding, afterContentPadding, itemSize, it2.getOffset(), it2.getIndex(), snapPosition, pageCount));
                    if (Float.compare(maxValue$iv, v$iv) < 0) {
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    }
                    if (i$iv == lastIndex) {
                        break;
                    }
                    i$iv++;
                }
            }
        } else {
            maxElem$iv = null;
        }
        return (MeasuredPage) maxElem$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAndMeasure-SGf7dI0, reason: not valid java name */
    public static final MeasuredPage m911getAndMeasureSGf7dI0(LazyLayoutMeasureScope $this$getAndMeasure_u2dSGf7dI0, int index, long childConstraints, PagerLazyLayoutItemProvider pagerItemProvider, long visualPageOffset, Orientation orientation, Alignment.Horizontal horizontalAlignment, Alignment.Vertical verticalAlignment, LayoutDirection layoutDirection, boolean reverseLayout, int pageAvailableSize) {
        Object key = pagerItemProvider.getKey(index);
        return new MeasuredPage(index, pageAvailableSize, $this$getAndMeasure_u2dSGf7dI0.mo841measure0kLqBqw(index, childConstraints), visualPageOffset, key, orientation, horizontalAlignment, verticalAlignment, layoutDirection, reverseLayout, null);
    }

    private static final List<MeasuredPage> calculatePagesOffsets(LazyLayoutMeasureScope $this$calculatePagesOffsets, List<MeasuredPage> list, List<MeasuredPage> list2, List<MeasuredPage> list3, int layoutWidth, int layoutHeight, int finalMainAxisOffset, int maxOffset, int pagesScrollOffset, Orientation orientation, boolean reverseLayout, Density density, int spaceBetweenPages, int pageAvailableSize) {
        ArrayList positionedPages;
        int pagesCount;
        int size;
        int pageSizeWithSpacing = pageAvailableSize + spaceBetweenPages;
        int mainAxisLayoutSize = orientation == Orientation.Vertical ? layoutHeight : layoutWidth;
        boolean hasSpareSpace = finalMainAxisOffset < Math.min(mainAxisLayoutSize, maxOffset);
        if (hasSpareSpace) {
            if (!(pagesScrollOffset == 0)) {
                throw new IllegalStateException(("non-zero pagesScrollOffset=" + pagesScrollOffset).toString());
            }
        }
        ArrayList positionedPages2 = new ArrayList(list.size() + list2.size() + list3.size());
        if (hasSpareSpace) {
            if (!(list2.isEmpty() && list3.isEmpty())) {
                throw new IllegalArgumentException("No extra pages".toString());
            }
            int pagesCount2 = list.size();
            int[] sizes = new int[pagesCount2];
            for (int i = 0; i < pagesCount2; i++) {
                sizes[i] = pageAvailableSize;
            }
            int[] offsets = new int[pagesCount2];
            for (int i2 = 0; i2 < pagesCount2; i2++) {
                offsets[i2] = 0;
            }
            Arrangement.HorizontalOrVertical arrangement = Arrangement.Absolute.INSTANCE.m553spacedBy0680j_4($this$calculatePagesOffsets.mo359toDpu2uoSUM(spaceBetweenPages));
            if (orientation == Orientation.Vertical) {
                arrangement.arrange(density, mainAxisLayoutSize, sizes, offsets);
                positionedPages = positionedPages2;
                pagesCount = pagesCount2;
            } else {
                positionedPages = positionedPages2;
                pagesCount = pagesCount2;
                arrangement.arrange(density, mainAxisLayoutSize, sizes, LayoutDirection.Ltr, offsets);
            }
            IntRange reverseAwareOffsetIndices = ArraysKt.getIndices(offsets);
            if (reverseLayout) {
                reverseAwareOffsetIndices = RangesKt.reversed(reverseAwareOffsetIndices);
            }
            int index = reverseAwareOffsetIndices.getFirst();
            int last = reverseAwareOffsetIndices.getLast();
            int step = reverseAwareOffsetIndices.getStep();
            if ((step > 0 && index <= last) || (step < 0 && last <= index)) {
                while (true) {
                    int absoluteOffset = offsets[index];
                    int pagesCount3 = pagesCount;
                    MeasuredPage page = list.get(calculatePagesOffsets$reverseAware(index, reverseLayout, pagesCount));
                    if (reverseLayout) {
                        size = (mainAxisLayoutSize - absoluteOffset) - page.getSize();
                    } else {
                        size = absoluteOffset;
                    }
                    int relativeOffset = size;
                    page.position(relativeOffset, layoutWidth, layoutHeight);
                    positionedPages.add(page);
                    if (index == last) {
                        break;
                    }
                    index += step;
                    pagesCount = pagesCount3;
                }
            }
        } else {
            positionedPages = positionedPages2;
            int currentMainAxis = pagesScrollOffset;
            int size2 = list2.size();
            for (int index$iv = 0; index$iv < size2; index$iv++) {
                Object item$iv = list2.get(index$iv);
                MeasuredPage it = (MeasuredPage) item$iv;
                currentMainAxis -= pageSizeWithSpacing;
                it.position(currentMainAxis, layoutWidth, layoutHeight);
                positionedPages.add(it);
            }
            int currentMainAxis2 = pagesScrollOffset;
            int size3 = list.size();
            for (int index$iv2 = 0; index$iv2 < size3; index$iv2++) {
                Object item$iv2 = list.get(index$iv2);
                MeasuredPage it2 = (MeasuredPage) item$iv2;
                it2.position(currentMainAxis2, layoutWidth, layoutHeight);
                positionedPages.add(it2);
                currentMainAxis2 += pageSizeWithSpacing;
            }
            int size4 = list3.size();
            for (int index$iv3 = 0; index$iv3 < size4; index$iv3++) {
                Object item$iv3 = list3.get(index$iv3);
                MeasuredPage it3 = (MeasuredPage) item$iv3;
                it3.position(currentMainAxis2, layoutWidth, layoutHeight);
                positionedPages.add(it3);
                currentMainAxis2 += pageSizeWithSpacing;
            }
        }
        return positionedPages;
    }

    private static final int calculatePagesOffsets$reverseAware(int $this$calculatePagesOffsets_u24reverseAware, boolean $reverseLayout, int pagesCount) {
        return !$reverseLayout ? $this$calculatePagesOffsets_u24reverseAware : (pagesCount - $this$calculatePagesOffsets_u24reverseAware) - 1;
    }

    private static final void debugLog(Function0<String> function0) {
    }
}
