package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyListMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008c\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a\\\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002\u001a4\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H\u0002\u001a£\u0002\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u0002012\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u00102\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u00103\u001a\u0004\u0018\u00010!2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092/\u0010:\u001a+\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020>0<¢\u0006\u0002\b?\u0012\u0004\u0012\u00020@0;H\u0000ø\u0001\u0000¢\u0006\u0004\bA\u0010B\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006C"}, d2 = {"calculateItemsOffsets", "", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "items", "", "extraItemsBefore", "extraItemsAfter", "layoutWidth", "", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", "isVertical", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "createItemsAfterList", "visibleItems", "measuredItemProvider", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "itemsCount", "beyondBoundsItemCount", "pinnedItems", "consumedScroll", "", "isLookingAhead", "lastPostLookaheadLayoutInfo", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "createItemsBeforeList", "currentFirstItemIndex", "measureLazyList", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenItems", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "scrollToBeConsumed", "constraints", "Landroidx/compose/ui/unit/Constraints;", "headerIndexes", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "hasLookaheadPassOccurred", "postLookaheadLayoutInfo", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "layout", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyList-x0Ok8Vo", "(ILandroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;IIIIIIFJZLjava/util/List;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/LazyListLayoutInfo;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/graphics/GraphicsContext;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyListMeasureKt {
    /* JADX INFO: renamed from: measureLazyList-x0Ok8Vo, reason: not valid java name */
    public static final LazyListMeasureResult m777measureLazyListx0Ok8Vo(int itemsCount, LazyListMeasuredItemProvider measuredItemProvider, int mainAxisAvailableSize, int beforeContentPadding, int afterContentPadding, int spaceBetweenItems, int firstVisibleItemIndex, int firstVisibleItemScrollOffset, float scrollToBeConsumed, long constraints, boolean isVertical, List<Integer> list, Arrangement.Vertical verticalArrangement, Arrangement.Horizontal horizontalArrangement, boolean reverseLayout, Density density, LazyLayoutItemAnimator<LazyListMeasuredItem> lazyLayoutItemAnimator, int beyondBoundsItemCount, List<Integer> list2, boolean hasLookaheadPassOccurred, final boolean isLookingAhead, LazyListLayoutInfo postLookaheadLayoutInfo, CoroutineScope coroutineScope, final MutableState<Unit> mutableState, GraphicsContext graphicsContext, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> function3) {
        int scrollDelta;
        int currentFirstItemScrollOffset;
        boolean z;
        int currentMainAxisOffset;
        int scrollDelta2;
        int currentMainAxisOffset2;
        int currentFirstItemScrollOffset2;
        float f;
        int currentFirstItemScrollOffset3;
        int currentFirstItemScrollOffset4;
        LazyListMeasuredItem firstItem;
        int layoutHeight;
        int i;
        int layoutWidth;
        final ArrayList arrayList;
        LazyListMeasuredItem lazyListMeasuredItemFindOrComposeLazyListHeader;
        int preScrollBackScrollDelta = beforeContentPadding;
        if (!(preScrollBackScrollDelta >= 0)) {
            throw new IllegalArgumentException("invalid beforeContentPadding".toString());
        }
        if (!(afterContentPadding >= 0)) {
            throw new IllegalArgumentException("invalid afterContentPadding".toString());
        }
        if (itemsCount <= 0) {
            int layoutWidth2 = Constraints.m6577getMinWidthimpl(constraints);
            int layoutHeight2 = Constraints.m6576getMinHeightimpl(constraints);
            lazyLayoutItemAnimator.onMeasured(0, layoutWidth2, layoutHeight2, new ArrayList(), measuredItemProvider.getKeyIndexMap(), measuredItemProvider, isVertical, isLookingAhead, 1, hasLookaheadPassOccurred, 0, 0, coroutineScope, graphicsContext);
            if (!isLookingAhead) {
                long disappearingItemsSize = lazyLayoutItemAnimator.m835getMinSizeToFitDisappearingItemsYbymL2g();
                if (!IntSize.m6790equalsimpl0(disappearingItemsSize, IntSize.INSTANCE.m6797getZeroYbymL2g())) {
                    layoutWidth2 = ConstraintsKt.m6592constrainWidthK40F9xA(constraints, IntSize.m6792getWidthimpl(disappearingItemsSize));
                    layoutHeight2 = ConstraintsKt.m6591constrainHeightK40F9xA(constraints, IntSize.m6791getHeightimpl(disappearingItemsSize));
                }
            }
            return new LazyListMeasureResult(null, 0, false, 0.0f, function3.invoke(Integer.valueOf(layoutWidth2), Integer.valueOf(layoutHeight2), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Placeable.PlacementScope $this$invoke) {
                }
            }), 0.0f, false, coroutineScope, density, measuredItemProvider.getChildConstraints(), CollectionsKt.emptyList(), -preScrollBackScrollDelta, mainAxisAvailableSize + afterContentPadding, 0, reverseLayout, isVertical ? Orientation.Vertical : Orientation.Horizontal, afterContentPadding, spaceBetweenItems, null);
        }
        int currentFirstItemIndex = firstVisibleItemIndex;
        int currentFirstItemScrollOffset5 = firstVisibleItemScrollOffset;
        if (currentFirstItemIndex >= itemsCount) {
            currentFirstItemIndex = itemsCount - 1;
            currentFirstItemScrollOffset5 = 0;
        }
        int scrollDelta3 = Math.round(scrollToBeConsumed);
        int currentFirstItemScrollOffset6 = currentFirstItemScrollOffset5 - scrollDelta3;
        if (currentFirstItemIndex == 0 && currentFirstItemScrollOffset6 < 0) {
            int scrollDelta4 = scrollDelta3 + currentFirstItemScrollOffset6;
            currentFirstItemScrollOffset6 = 0;
            scrollDelta = scrollDelta4;
        } else {
            scrollDelta = scrollDelta3;
        }
        ArrayDeque visibleItems = new ArrayDeque();
        int minOffset = (-preScrollBackScrollDelta) + (spaceBetweenItems < 0 ? spaceBetweenItems : 0);
        int previous = currentFirstItemScrollOffset6 + minOffset;
        int maxCrossAxis = 0;
        boolean remeasureNeeded = false;
        int currentFirstItemIndex2 = currentFirstItemIndex;
        while (previous < 0 && currentFirstItemIndex2 > 0) {
            int currentFirstItemScrollOffset7 = previous;
            int currentFirstItemScrollOffset8 = currentFirstItemIndex2 - 1;
            int maxCrossAxis2 = maxCrossAxis;
            LazyListMeasuredItem measuredItem = LazyListMeasuredItemProvider.m783getAndMeasure0kLqBqw$default(measuredItemProvider, currentFirstItemScrollOffset8, 0L, 2, null);
            visibleItems.add(0, measuredItem);
            int maxCrossAxis3 = Math.max(maxCrossAxis2, measuredItem.getCrossAxisSize());
            int maxCrossAxis4 = measuredItem.getMainAxisSizeWithSpacings();
            currentFirstItemIndex2 = currentFirstItemScrollOffset8;
            maxCrossAxis = maxCrossAxis3;
            previous = maxCrossAxis4 + currentFirstItemScrollOffset7;
        }
        int currentFirstItemScrollOffset9 = previous;
        int currentFirstItemIndex3 = maxCrossAxis;
        if (currentFirstItemScrollOffset9 >= minOffset) {
            currentFirstItemScrollOffset = currentFirstItemScrollOffset9;
        } else {
            scrollDelta += currentFirstItemScrollOffset9;
            currentFirstItemScrollOffset = minOffset;
        }
        int currentFirstItemScrollOffset10 = currentFirstItemScrollOffset - minOffset;
        int index = currentFirstItemIndex2;
        int maxMainAxis = RangesKt.coerceAtLeast(mainAxisAvailableSize + afterContentPadding, 0);
        int currentMainAxisOffset3 = -currentFirstItemScrollOffset10;
        int indexInVisibleItems = 0;
        while (indexInVisibleItems < visibleItems.size()) {
            if (currentMainAxisOffset3 >= maxMainAxis) {
                visibleItems.remove(indexInVisibleItems);
                remeasureNeeded = true;
            } else {
                index++;
                currentMainAxisOffset3 += ((LazyListMeasuredItem) visibleItems.get(indexInVisibleItems)).getMainAxisSizeWithSpacings();
                indexInVisibleItems++;
            }
        }
        int currentFirstItemScrollOffset11 = currentFirstItemScrollOffset10;
        boolean remeasureNeeded2 = remeasureNeeded;
        int currentMainAxisOffset4 = index;
        int index2 = currentMainAxisOffset3;
        while (currentMainAxisOffset4 < itemsCount && (index2 < maxMainAxis || index2 <= 0 || visibleItems.isEmpty())) {
            int indexInVisibleItems2 = indexInVisibleItems;
            int maxMainAxis2 = maxMainAxis;
            int maxCrossAxis5 = currentFirstItemIndex3;
            int scrollDelta5 = scrollDelta;
            int scrollDelta6 = index2;
            LazyListMeasuredItem measuredItem2 = LazyListMeasuredItemProvider.m783getAndMeasure0kLqBqw$default(measuredItemProvider, currentMainAxisOffset4, 0L, 2, null);
            int index3 = currentMainAxisOffset4;
            int index4 = measuredItem2.getMainAxisSizeWithSpacings();
            int currentMainAxisOffset5 = index4 + scrollDelta6;
            if (currentMainAxisOffset5 <= minOffset && index3 != itemsCount - 1) {
                currentFirstItemScrollOffset11 -= measuredItem2.getMainAxisSizeWithSpacings();
                currentFirstItemIndex2 = index3 + 1;
                remeasureNeeded2 = true;
                currentFirstItemIndex3 = maxCrossAxis5;
            } else {
                currentFirstItemIndex3 = Math.max(maxCrossAxis5, measuredItem2.getCrossAxisSize());
                visibleItems.add(measuredItem2);
            }
            currentMainAxisOffset4 = index3 + 1;
            index2 = currentMainAxisOffset5;
            scrollDelta = scrollDelta5;
            maxMainAxis = maxMainAxis2;
            indexInVisibleItems = indexInVisibleItems2;
        }
        int previousIndex = scrollDelta;
        if (index2 >= mainAxisAvailableSize) {
            currentMainAxisOffset4 = currentMainAxisOffset4;
            previousIndex = previousIndex;
            z = false;
            measuredItemProvider = measuredItemProvider;
            currentMainAxisOffset = index2;
            scrollDelta2 = currentFirstItemScrollOffset11;
            currentMainAxisOffset2 = currentFirstItemIndex2;
            currentFirstItemScrollOffset2 = scrollDelta;
        } else {
            int toScrollBack = mainAxisAvailableSize - index2;
            int currentFirstItemScrollOffset12 = currentFirstItemScrollOffset11 - toScrollBack;
            int currentMainAxisOffset6 = index2 + toScrollBack;
            while (true) {
                if (currentFirstItemScrollOffset12 >= preScrollBackScrollDelta) {
                    z = false;
                    break;
                }
                if (currentFirstItemIndex2 <= 0) {
                    z = false;
                    break;
                }
                int preScrollBackScrollDelta2 = previousIndex;
                int preScrollBackScrollDelta3 = currentFirstItemIndex2 - 1;
                int index5 = currentMainAxisOffset4;
                LazyListMeasuredItem measuredItem3 = LazyListMeasuredItemProvider.m783getAndMeasure0kLqBqw$default(measuredItemProvider, preScrollBackScrollDelta3, 0L, 2, null);
                visibleItems.add(0, measuredItem3);
                currentFirstItemIndex3 = Math.max(currentFirstItemIndex3, measuredItem3.getCrossAxisSize());
                currentFirstItemScrollOffset12 += measuredItem3.getMainAxisSizeWithSpacings();
                currentFirstItemIndex2 = preScrollBackScrollDelta3;
                previousIndex = preScrollBackScrollDelta2;
                currentMainAxisOffset4 = index5;
                preScrollBackScrollDelta = beforeContentPadding;
            }
            int preScrollBackScrollDelta4 = scrollDelta + toScrollBack;
            if (currentFirstItemScrollOffset12 >= 0) {
                int currentMainAxisOffset7 = currentFirstItemScrollOffset12;
                currentFirstItemScrollOffset2 = preScrollBackScrollDelta4;
                scrollDelta2 = currentMainAxisOffset7;
                currentMainAxisOffset = currentMainAxisOffset6;
                currentMainAxisOffset2 = currentFirstItemIndex2;
            } else {
                int currentMainAxisOffset8 = currentMainAxisOffset6 + currentFirstItemScrollOffset12;
                currentFirstItemScrollOffset2 = preScrollBackScrollDelta4 + currentFirstItemScrollOffset12;
                scrollDelta2 = 0;
                currentMainAxisOffset = currentMainAxisOffset8;
                currentMainAxisOffset2 = currentFirstItemIndex2;
            }
        }
        float consumedScroll = (MathKt.getSign(Math.round(scrollToBeConsumed)) == MathKt.getSign(currentFirstItemScrollOffset2) && Math.abs(Math.round(scrollToBeConsumed)) >= Math.abs(currentFirstItemScrollOffset2)) ? currentFirstItemScrollOffset2 : scrollToBeConsumed;
        float unconsumedScroll = scrollToBeConsumed - consumedScroll;
        if (isLookingAhead && currentFirstItemScrollOffset2 > previousIndex && unconsumedScroll <= 0.0f) {
            f = (currentFirstItemScrollOffset2 - previousIndex) + unconsumedScroll;
        } else {
            f = 0.0f;
        }
        float scrollBackAmount = f;
        if (!(scrollDelta2 >= 0 ? true : z)) {
            throw new IllegalArgumentException("negative currentFirstItemScrollOffset".toString());
        }
        int maxCrossAxis6 = -scrollDelta2;
        LazyListMeasuredItem firstItem2 = (LazyListMeasuredItem) visibleItems.first();
        if (beforeContentPadding > 0 || spaceBetweenItems < 0) {
            int size = visibleItems.size();
            int visibleItemsScrollOffset = 0;
            while (true) {
                if (visibleItemsScrollOffset >= size) {
                    currentFirstItemScrollOffset3 = scrollDelta2;
                    break;
                }
                int i2 = size;
                int size2 = ((LazyListMeasuredItem) visibleItems.get(visibleItemsScrollOffset)).getMainAxisSizeWithSpacings();
                if (scrollDelta2 == 0 || size2 > scrollDelta2) {
                    currentFirstItemScrollOffset3 = scrollDelta2;
                    break;
                }
                currentFirstItemScrollOffset3 = scrollDelta2;
                int currentFirstItemScrollOffset13 = CollectionsKt.getLastIndex(visibleItems);
                if (visibleItemsScrollOffset == currentFirstItemScrollOffset13) {
                    break;
                }
                int currentFirstItemScrollOffset14 = visibleItemsScrollOffset + 1;
                firstItem2 = (LazyListMeasuredItem) visibleItems.get(currentFirstItemScrollOffset14);
                visibleItemsScrollOffset++;
                scrollDelta2 = currentFirstItemScrollOffset3 - size2;
                size = i2;
            }
            currentFirstItemScrollOffset4 = currentFirstItemScrollOffset3;
            firstItem = firstItem2;
        } else {
            currentFirstItemScrollOffset4 = scrollDelta2;
            firstItem = firstItem2;
        }
        List<LazyListMeasuredItem> listCreateItemsBeforeList = createItemsBeforeList(currentMainAxisOffset2, measuredItemProvider, beyondBoundsItemCount, list2);
        LazyListMeasuredItem firstItem3 = firstItem;
        int index$iv = 0;
        for (int size3 = listCreateItemsBeforeList.size(); index$iv < size3; size3 = size3) {
            Object item$iv = listCreateItemsBeforeList.get(index$iv);
            currentFirstItemIndex3 = Math.max(currentFirstItemIndex3, ((LazyListMeasuredItem) item$iv).getCrossAxisSize());
            index$iv++;
        }
        List<LazyListMeasuredItem> listCreateItemsAfterList = createItemsAfterList(visibleItems, measuredItemProvider, itemsCount, beyondBoundsItemCount, list2, consumedScroll, isLookingAhead, postLookaheadLayoutInfo);
        float consumedScroll2 = consumedScroll;
        List<LazyListMeasuredItem> list3 = listCreateItemsAfterList;
        int index$iv2 = 0;
        int size4 = list3.size();
        int maxCrossAxis7 = currentFirstItemIndex3;
        while (index$iv2 < size4) {
            Object item$iv2 = list3.get(index$iv2);
            maxCrossAxis7 = Math.max(maxCrossAxis7, ((LazyListMeasuredItem) item$iv2).getCrossAxisSize());
            index$iv2++;
            list3 = list3;
        }
        boolean noExtraItems = Intrinsics.areEqual(firstItem3, visibleItems.first()) && listCreateItemsBeforeList.isEmpty() && listCreateItemsAfterList.isEmpty();
        int layoutWidth3 = ConstraintsKt.m6592constrainWidthK40F9xA(constraints, isVertical ? maxCrossAxis7 : currentMainAxisOffset);
        int layoutHeight3 = ConstraintsKt.m6591constrainHeightK40F9xA(constraints, isVertical ? currentMainAxisOffset : maxCrossAxis7);
        List<LazyListMeasuredItem> listCalculateItemsOffsets = calculateItemsOffsets(visibleItems, listCreateItemsBeforeList, listCreateItemsAfterList, layoutWidth3, layoutHeight3, currentMainAxisOffset, mainAxisAvailableSize, maxCrossAxis6, isVertical, verticalArrangement, horizontalArrangement, reverseLayout, density);
        int newMainAxisSize = layoutWidth3;
        lazyLayoutItemAnimator.onMeasured((int) consumedScroll2, newMainAxisSize, layoutHeight3, listCalculateItemsOffsets, measuredItemProvider.getKeyIndexMap(), measuredItemProvider, isVertical, isLookingAhead, 1, hasLookaheadPassOccurred, currentFirstItemScrollOffset4, currentMainAxisOffset, coroutineScope, graphicsContext);
        int currentMainAxisOffset9 = currentMainAxisOffset;
        if (!isLookingAhead) {
            long disappearingItemsSize2 = lazyLayoutItemAnimator.m835getMinSizeToFitDisappearingItemsYbymL2g();
            if (!IntSize.m6790equalsimpl0(disappearingItemsSize2, IntSize.INSTANCE.m6797getZeroYbymL2g())) {
                int oldMainAxisSize = isVertical ? layoutHeight3 : newMainAxisSize;
                int layoutWidth4 = ConstraintsKt.m6592constrainWidthK40F9xA(constraints, Math.max(newMainAxisSize, IntSize.m6792getWidthimpl(disappearingItemsSize2)));
                layoutHeight = ConstraintsKt.m6591constrainHeightK40F9xA(constraints, Math.max(layoutHeight3, IntSize.m6791getHeightimpl(disappearingItemsSize2)));
                int newMainAxisSize2 = isVertical ? layoutHeight : layoutWidth4;
                if (newMainAxisSize2 != oldMainAxisSize) {
                    int index$iv3 = 0;
                    for (int size5 = listCalculateItemsOffsets.size(); index$iv3 < size5; size5 = size5) {
                        Object item$iv3 = listCalculateItemsOffsets.get(index$iv3);
                        ((LazyListMeasuredItem) item$iv3).updateMainAxisLayoutSize(newMainAxisSize2);
                        index$iv3++;
                    }
                }
                newMainAxisSize = layoutWidth4;
            } else {
                layoutHeight = layoutHeight3;
            }
        } else {
            layoutHeight = layoutHeight3;
        }
        if (!list.isEmpty()) {
            int maxCrossAxis8 = newMainAxisSize;
            arrayList = listCalculateItemsOffsets;
            lazyListMeasuredItemFindOrComposeLazyListHeader = LazyListHeadersKt.findOrComposeLazyListHeader(arrayList, measuredItemProvider, list, beforeContentPadding, maxCrossAxis8, layoutHeight);
            i = beforeContentPadding;
            layoutWidth = maxCrossAxis8;
        } else {
            i = beforeContentPadding;
            layoutWidth = newMainAxisSize;
            arrayList = listCalculateItemsOffsets;
            lazyListMeasuredItemFindOrComposeLazyListHeader = null;
        }
        final LazyListMeasuredItem headerItem = lazyListMeasuredItemFindOrComposeLazyListHeader;
        int index6 = currentMainAxisOffset4;
        boolean z2 = index6 < itemsCount || currentMainAxisOffset9 > mainAxisAvailableSize;
        MeasureResult measureResultInvoke = function3.invoke(Integer.valueOf(layoutWidth), Integer.valueOf(layoutHeight), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$8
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
                List<LazyListMeasuredItem> list4 = arrayList;
                LazyListMeasuredItem lazyListMeasuredItem = headerItem;
                boolean z3 = isLookingAhead;
                int size6 = list4.size();
                for (int index$iv4 = 0; index$iv4 < size6; index$iv4++) {
                    Object item$iv4 = list4.get(index$iv4);
                    LazyListMeasuredItem it = (LazyListMeasuredItem) item$iv4;
                    if (it != lazyListMeasuredItem) {
                        it.place($this$invoke, z3);
                    }
                }
                LazyListMeasuredItem lazyListMeasuredItem2 = headerItem;
                if (lazyListMeasuredItem2 != null) {
                    lazyListMeasuredItem2.place($this$invoke, isLookingAhead);
                }
                ObservableScopeInvalidator.m844attachToScopeimpl(mutableState);
            }
        });
        if (!noExtraItems) {
            List<LazyListMeasuredItem> list4 = arrayList;
            ArrayList target$iv = new ArrayList(list4.size());
            List<LazyListMeasuredItem> list5 = list4;
            int size6 = list5.size();
            int index$iv$iv = 0;
            while (index$iv$iv < size6) {
                LazyListMeasuredItem lazyListMeasuredItem = list5.get(index$iv$iv);
                int i3 = size6;
                LazyListMeasuredItem it = lazyListMeasuredItem;
                List<LazyListMeasuredItem> list6 = list5;
                int index7 = it.getIndex();
                int index$iv$iv2 = index$iv$iv;
                int index$iv$iv3 = ((LazyListMeasuredItem) visibleItems.first()).getIndex();
                if ((index7 >= index$iv$iv3 && it.getIndex() <= ((LazyListMeasuredItem) visibleItems.last()).getIndex()) || it == headerItem) {
                    target$iv.add(lazyListMeasuredItem);
                }
                index$iv$iv = index$iv$iv2 + 1;
                size6 = i3;
                list5 = list6;
            }
            arrayList = target$iv;
        }
        int maxOffset = r33 + afterContentPadding;
        return new LazyListMeasureResult(firstItem3, currentFirstItemScrollOffset4, z2, consumedScroll2, measureResultInvoke, scrollBackAmount, remeasureNeeded2, coroutineScope, density, measuredItemProvider.getChildConstraints(), arrayList, -i, maxOffset, itemsCount, reverseLayout, isVertical ? Orientation.Vertical : Orientation.Horizontal, afterContentPadding, spaceBetweenItems, null);
    }

    private static final List<LazyListMeasuredItem> createItemsAfterList(List<LazyListMeasuredItem> list, LazyListMeasuredItemProvider measuredItemProvider, int itemsCount, int beyondBoundsItemCount, List<Integer> list2, float consumedScroll, boolean isLookingAhead, LazyListLayoutInfo lastPostLookaheadLayoutInfo) {
        boolean z;
        LazyListMeasuredItem item;
        Object it$iv;
        Object it$iv2;
        int i;
        int iMin;
        LazyListMeasuredItem lazyListMeasuredItem;
        Object it$iv3;
        List list3 = null;
        int end = Math.min(((LazyListMeasuredItem) CollectionsKt.last((List) list)).getIndex() + beyondBoundsItemCount, itemsCount - 1);
        boolean z2 = true;
        int i2 = ((LazyListMeasuredItem) CollectionsKt.last((List) list)).getIndex() + 1;
        if (i2 <= end) {
            int i3 = i2;
            while (true) {
                if (list3 == null) {
                    Object list4 = new ArrayList();
                    list3 = (List) list4;
                }
                list3.add(LazyListMeasuredItemProvider.m783getAndMeasure0kLqBqw$default(measuredItemProvider, i3, 0L, 2, null));
                if (i3 == end) {
                    break;
                }
                i3++;
            }
        }
        if (isLookingAhead && lastPostLookaheadLayoutInfo != null && !lastPostLookaheadLayoutInfo.getVisibleItemsInfo().isEmpty()) {
            List<LazyListItemInfo> visibleItemsInfo = lastPostLookaheadLayoutInfo.getVisibleItemsInfo();
            LazyListItemInfo found = null;
            for (int i4 = visibleItemsInfo.size() - 1; -1 < i4; i4--) {
                if (visibleItemsInfo.get(i4).getIndex() > end && (i4 == 0 || visibleItemsInfo.get(i4 - 1).getIndex() <= end)) {
                    LazyListItemInfo found2 = visibleItemsInfo.get(i4);
                    found = found2;
                    break;
                }
            }
            LazyListItemInfo lastVisibleItem = (LazyListItemInfo) CollectionsKt.last((List) lastPostLookaheadLayoutInfo.getVisibleItemsInfo());
            if (found != null && (i = found.getIndex()) <= (iMin = Math.min(lastVisibleItem.getIndex(), itemsCount - 1))) {
                int i5 = i;
                while (true) {
                    if (list3 != null) {
                        List $this$fastFirstOrNull$iv = list3;
                        int index$iv$iv = 0;
                        int size = $this$fastFirstOrNull$iv.size();
                        while (true) {
                            if (index$iv$iv < size) {
                                Object item$iv$iv = $this$fastFirstOrNull$iv.get(index$iv$iv);
                                it$iv3 = item$iv$iv;
                                z = z2;
                                if (((LazyListMeasuredItem) it$iv3).getIndex() == i5 ? z : false) {
                                    break;
                                }
                                index$iv$iv++;
                                z2 = z;
                            } else {
                                z = z2;
                                it$iv3 = null;
                                break;
                            }
                        }
                        lazyListMeasuredItem = (LazyListMeasuredItem) it$iv3;
                    } else {
                        z = z2;
                        lazyListMeasuredItem = null;
                    }
                    if (lazyListMeasuredItem == null) {
                        if (list3 == null) {
                            Object list5 = new ArrayList();
                            list3 = (List) list5;
                        }
                        list3.add(LazyListMeasuredItemProvider.m783getAndMeasure0kLqBqw$default(measuredItemProvider, i5, 0L, 2, null));
                    }
                    if (i5 == iMin) {
                        break;
                    }
                    i5++;
                    z2 = z;
                }
            } else {
                z = true;
            }
            float additionalOffset = ((lastPostLookaheadLayoutInfo.getViewportEndOffset() - lastVisibleItem.getOffset()) - lastVisibleItem.getSize()) - consumedScroll;
            if (additionalOffset > 0.0f) {
                int index = lastVisibleItem.getIndex() + 1;
                int totalOffset = 0;
                while (index < itemsCount && totalOffset < additionalOffset) {
                    if (index > end) {
                        if (list3 == null) {
                            item = null;
                        } else {
                            List $this$fastFirstOrNull$iv2 = list3;
                            int index$iv$iv2 = 0;
                            int size2 = $this$fastFirstOrNull$iv2.size();
                            while (true) {
                                if (index$iv$iv2 < size2) {
                                    Object item$iv$iv2 = $this$fastFirstOrNull$iv2.get(index$iv$iv2);
                                    it$iv = item$iv$iv2;
                                    if (((LazyListMeasuredItem) it$iv).getIndex() == index ? z : false) {
                                        break;
                                    }
                                    index$iv$iv2++;
                                } else {
                                    it$iv = null;
                                    break;
                                }
                            }
                            item = (LazyListMeasuredItem) it$iv;
                        }
                    } else {
                        int index$iv$iv3 = 0;
                        int size3 = list.size();
                        while (true) {
                            if (index$iv$iv3 < size3) {
                                Object item$iv$iv3 = list.get(index$iv$iv3);
                                it$iv2 = item$iv$iv3;
                                if (((LazyListMeasuredItem) it$iv2).getIndex() == index ? z : false) {
                                    break;
                                }
                                index$iv$iv3++;
                            } else {
                                it$iv2 = null;
                                break;
                            }
                        }
                        item = (LazyListMeasuredItem) it$iv2;
                    }
                    if (item != null) {
                        index++;
                        totalOffset += item.getMainAxisSizeWithSpacings();
                    } else {
                        if (list3 == null) {
                            Object list6 = new ArrayList();
                            list3 = (List) list6;
                        }
                        list3.add(LazyListMeasuredItemProvider.m783getAndMeasure0kLqBqw$default(measuredItemProvider, index, 0L, 2, null));
                        index++;
                        totalOffset += ((LazyListMeasuredItem) CollectionsKt.last(list3)).getMainAxisSizeWithSpacings();
                    }
                }
            }
        }
        if (list3 != null) {
            List it = list3;
            if (((LazyListMeasuredItem) CollectionsKt.last(it)).getIndex() > end) {
                end = ((LazyListMeasuredItem) CollectionsKt.last(it)).getIndex();
            }
        }
        int size4 = list2.size();
        for (int index$iv = 0; index$iv < size4; index$iv++) {
            Object item$iv = list2.get(index$iv);
            int index2 = ((Number) item$iv).intValue();
            if (index2 > end) {
                if (list3 == null) {
                    List list7 = new ArrayList();
                    list3 = list7;
                }
                list3.add(LazyListMeasuredItemProvider.m783getAndMeasure0kLqBqw$default(measuredItemProvider, index2, 0L, 2, null));
            }
        }
        return list3 == null ? CollectionsKt.emptyList() : list3;
    }

    private static final List<LazyListMeasuredItem> createItemsBeforeList(int currentFirstItemIndex, LazyListMeasuredItemProvider measuredItemProvider, int beyondBoundsItemCount, List<Integer> list) {
        ArrayList arrayList = null;
        int start = Math.max(0, currentFirstItemIndex - beyondBoundsItemCount);
        int i = currentFirstItemIndex - 1;
        if (start <= i) {
            int i2 = i;
            while (true) {
                if (arrayList == null) {
                    Object list2 = new ArrayList();
                    arrayList = (List) list2;
                }
                arrayList.add(LazyListMeasuredItemProvider.m783getAndMeasure0kLqBqw$default(measuredItemProvider, i2, 0L, 2, null));
                if (i2 == start) {
                    break;
                }
                i2--;
            }
        }
        int size = list.size() - 1;
        if (size >= 0) {
            do {
                int index$iv = size;
                size--;
                Object item$iv = list.get(index$iv);
                int index = ((Number) item$iv).intValue();
                if (index < start) {
                    if (arrayList == null) {
                        Object list3 = new ArrayList();
                        arrayList = (List) list3;
                    }
                    arrayList.add(LazyListMeasuredItemProvider.m783getAndMeasure0kLqBqw$default(measuredItemProvider, index, 0L, 2, null));
                }
            } while (size >= 0);
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final List<LazyListMeasuredItem> calculateItemsOffsets(List<LazyListMeasuredItem> list, List<LazyListMeasuredItem> list2, List<LazyListMeasuredItem> list3, int layoutWidth, int layoutHeight, int finalMainAxisOffset, int maxOffset, int itemsScrollOffset, boolean isVertical, Arrangement.Vertical verticalArrangement, Arrangement.Horizontal horizontalArrangement, boolean reverseLayout, Density density) {
        int size;
        List<LazyListMeasuredItem> list4 = list;
        int mainAxisLayoutSize = isVertical ? layoutHeight : layoutWidth;
        boolean hasSpareSpace = finalMainAxisOffset < Math.min(mainAxisLayoutSize, maxOffset);
        if (hasSpareSpace) {
            if (!(itemsScrollOffset == 0)) {
                throw new IllegalStateException("non-zero itemsScrollOffset".toString());
            }
        }
        ArrayList positionedItems = new ArrayList(list4.size() + list2.size() + list3.size());
        if (hasSpareSpace) {
            if (!(list2.isEmpty() && list3.isEmpty())) {
                throw new IllegalArgumentException("no extra items".toString());
            }
            int itemsCount = list4.size();
            int[] sizes = new int[itemsCount];
            for (int i = 0; i < itemsCount; i++) {
                sizes[i] = list4.get(calculateItemsOffsets$reverseAware(i, reverseLayout, itemsCount)).getSize();
            }
            int[] offsets = new int[itemsCount];
            for (int i2 = 0; i2 < itemsCount; i2++) {
                offsets[i2] = 0;
            }
            if (isVertical) {
                if (verticalArrangement != null) {
                    verticalArrangement.arrange(density, mainAxisLayoutSize, sizes, offsets);
                } else {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true".toString());
                }
            } else if (horizontalArrangement != null) {
                horizontalArrangement.arrange(density, mainAxisLayoutSize, sizes, LayoutDirection.Ltr, offsets);
            } else {
                throw new IllegalArgumentException("null horizontalArrangement when isVertical == false".toString());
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
                    LazyListMeasuredItem item = list4.get(calculateItemsOffsets$reverseAware(index, reverseLayout, itemsCount));
                    if (reverseLayout) {
                        size = (mainAxisLayoutSize - absoluteOffset) - item.getSize();
                    } else {
                        size = absoluteOffset;
                    }
                    int relativeOffset = size;
                    item.position(relativeOffset, layoutWidth, layoutHeight);
                    positionedItems.add(item);
                    if (index == last) {
                        break;
                    }
                    index += step;
                    list4 = list;
                }
            }
        } else {
            int currentMainAxis = itemsScrollOffset;
            int size2 = list2.size();
            for (int index$iv = 0; index$iv < size2; index$iv++) {
                Object item$iv = list2.get(index$iv);
                LazyListMeasuredItem it = (LazyListMeasuredItem) item$iv;
                currentMainAxis -= it.getMainAxisSizeWithSpacings();
                it.position(currentMainAxis, layoutWidth, layoutHeight);
                positionedItems.add(it);
            }
            int currentMainAxis2 = itemsScrollOffset;
            int size3 = list.size();
            for (int index$iv2 = 0; index$iv2 < size3; index$iv2++) {
                Object item$iv2 = list.get(index$iv2);
                LazyListMeasuredItem it2 = (LazyListMeasuredItem) item$iv2;
                it2.position(currentMainAxis2, layoutWidth, layoutHeight);
                positionedItems.add(it2);
                currentMainAxis2 += it2.getMainAxisSizeWithSpacings();
            }
            int size4 = list3.size();
            for (int index$iv3 = 0; index$iv3 < size4; index$iv3++) {
                Object item$iv3 = list3.get(index$iv3);
                LazyListMeasuredItem it3 = (LazyListMeasuredItem) item$iv3;
                it3.position(currentMainAxis2, layoutWidth, layoutHeight);
                positionedItems.add(it3);
                currentMainAxis2 += it3.getMainAxisSizeWithSpacings();
            }
        }
        return positionedItems;
    }

    private static final int calculateItemsOffsets$reverseAware(int $this$calculateItemsOffsets_u24reverseAware, boolean $reverseLayout, int itemsCount) {
        return !$reverseLayout ? $this$calculateItemsOffsets_u24reverseAware : (itemsCount - $this$calculateItemsOffsets_u24reverseAware) - 1;
    }
}
