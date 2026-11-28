package androidx.compose.foundation.lazy.grid;

import androidx.autofill.HintConstants;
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
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\u001aA\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nH\u0083\b\u001a\u008c\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002\u001a¸\u0002\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020-2\u0006\u0010.\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020423\u00105\u001a/\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020+090\u00010\n2/\u0010:\u001a+\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020=0\n¢\u0006\u0002\b>\u0012\u0004\u0012\u00020?0;H\u0000ø\u0001\u0000¢\u0006\u0004\b@\u0010A\u001a+\u0010B\u001a\u00020=\"\u0004\b\u0000\u0010C*\b\u0012\u0004\u0012\u0002HC0\r2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HC0EH\u0002¢\u0006\u0002\u0010F\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006G"}, d2 = {"calculateExtraItems", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "pinnedItems", "", "measuredItemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "measuredLineProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;", "filter", "Lkotlin/Function1;", "", "calculateItemsOffsets", "", "lines", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "itemsBefore", "itemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "firstLineScrollOffset", "isVertical", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "measureLazyGrid", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "itemsCount", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenLines", "firstVisibleLineIndex", "firstVisibleLineScrollOffset", "scrollToBeConsumed", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "slotsPerLine", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "prefetchInfoRetriever", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "line", "Lkotlin/Pair;", "layout", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyGrid-OZKpZRA", "(ILandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;IIIIIIFJZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/graphics/GraphicsContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "addAllFromArray", ExifInterface.GPS_DIRECTION_TRUE, "arr", "", "(Ljava/util/List;[Ljava/lang/Object;)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyGridMeasureKt {
    /* JADX WARN: Code duplicated, block: B:106:0x029a  */
    /* JADX WARN: Code duplicated, block: B:108:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:111:0x02ca  */
    /* JADX INFO: renamed from: measureLazyGrid-OZKpZRA, reason: not valid java name */
    public static final LazyGridMeasureResult m811measureLazyGridOZKpZRA(int itemsCount, LazyGridMeasuredLineProvider measuredLineProvider, LazyGridMeasuredItemProvider measuredItemProvider, int mainAxisAvailableSize, int beforeContentPadding, int afterContentPadding, int spaceBetweenLines, int firstVisibleLineIndex, int firstVisibleLineScrollOffset, float scrollToBeConsumed, long constraints, boolean isVertical, Arrangement.Vertical verticalArrangement, Arrangement.Horizontal horizontalArrangement, boolean reverseLayout, Density density, LazyLayoutItemAnimator<LazyGridMeasuredItem> lazyLayoutItemAnimator, int slotsPerLine, List<Integer> list, CoroutineScope coroutineScope, final MutableState<Unit> mutableState, GraphicsContext graphicsContext, Function1<? super Integer, ? extends List<Pair<Integer, Constraints>>> function1, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> function3) {
        int scrollDelta;
        int currentFirstLineScrollOffset;
        LazyGridMeasuredLine firstLine;
        int layoutWidth;
        int layoutHeight;
        int layoutWidth2;
        int layoutHeight2;
        List<LazyGridMeasuredItem> list2;
        ArrayList arrayList;
        int index$iv$iv;
        int index$iv$iv2;
        int firstItemIndex;
        int it;
        ArrayList arrayList2;
        LazyGridMeasuredItem[] items;
        LazyGridMeasuredItem lazyGridMeasuredItem;
        int currentFirstLineIndex;
        int currentMainAxisOffset;
        if (!(beforeContentPadding >= 0)) {
            throw new IllegalArgumentException("negative beforeContentPadding".toString());
        }
        if (!(afterContentPadding >= 0)) {
            throw new IllegalArgumentException("negative afterContentPadding".toString());
        }
        if (itemsCount <= 0) {
            int layoutWidth3 = Constraints.m6577getMinWidthimpl(constraints);
            int layoutHeight3 = Constraints.m6576getMinHeightimpl(constraints);
            lazyLayoutItemAnimator.onMeasured(0, layoutWidth3, layoutHeight3, new ArrayList(), measuredItemProvider.getKeyIndexMap(), measuredItemProvider, isVertical, false, slotsPerLine, false, 0, 0, coroutineScope, graphicsContext);
            long disappearingItemsSize = lazyLayoutItemAnimator.m835getMinSizeToFitDisappearingItemsYbymL2g();
            if (!IntSize.m6790equalsimpl0(disappearingItemsSize, IntSize.INSTANCE.m6797getZeroYbymL2g())) {
                layoutWidth3 = ConstraintsKt.m6592constrainWidthK40F9xA(constraints, IntSize.m6792getWidthimpl(disappearingItemsSize));
                layoutHeight3 = ConstraintsKt.m6591constrainHeightK40F9xA(constraints, IntSize.m6791getHeightimpl(disappearingItemsSize));
            }
            return new LazyGridMeasureResult(null, 0, false, 0.0f, function3.invoke(Integer.valueOf(layoutWidth3), Integer.valueOf(layoutHeight3), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Placeable.PlacementScope $this$invoke) {
                }
            }), false, coroutineScope, density, slotsPerLine, function1, CollectionsKt.emptyList(), -beforeContentPadding, mainAxisAvailableSize + afterContentPadding, 0, reverseLayout, isVertical ? Orientation.Vertical : Orientation.Horizontal, afterContentPadding, spaceBetweenLines);
        }
        int currentFirstLineIndex2 = firstVisibleLineIndex;
        int scrollDelta2 = Math.round(scrollToBeConsumed);
        int currentFirstLineScrollOffset2 = firstVisibleLineScrollOffset - scrollDelta2;
        if (currentFirstLineIndex2 == 0 && currentFirstLineScrollOffset2 < 0) {
            scrollDelta2 += currentFirstLineScrollOffset2;
            currentFirstLineScrollOffset2 = 0;
        }
        ArrayDeque visibleLines = new ArrayDeque();
        int minOffset = (-beforeContentPadding) + (spaceBetweenLines < 0 ? spaceBetweenLines : 0);
        int currentFirstLineScrollOffset3 = currentFirstLineScrollOffset2 + minOffset;
        while (currentFirstLineScrollOffset3 < 0 && currentFirstLineIndex2 > 0) {
            int previous = currentFirstLineIndex2 - 1;
            LazyGridMeasuredLine measuredLine = measuredLineProvider.getAndMeasure(previous);
            visibleLines.add(0, measuredLine);
            currentFirstLineScrollOffset3 += measuredLine.getMainAxisSizeWithSpacings();
            currentFirstLineIndex2 = previous;
        }
        if (currentFirstLineScrollOffset3 < minOffset) {
            scrollDelta2 += currentFirstLineScrollOffset3;
            currentFirstLineScrollOffset3 = minOffset;
        }
        int currentFirstLineScrollOffset4 = currentFirstLineScrollOffset3 - minOffset;
        int index = currentFirstLineIndex2;
        int maxMainAxis = RangesKt.coerceAtLeast(mainAxisAvailableSize + afterContentPadding, 0);
        int currentMainAxisOffset2 = -currentFirstLineScrollOffset4;
        boolean remeasureNeeded = false;
        int indexInVisibleLines = 0;
        while (true) {
            currentFirstLineIndex2 = currentFirstLineIndex2;
            if (indexInVisibleLines >= visibleLines.size()) {
                break;
            }
            if (currentMainAxisOffset2 >= maxMainAxis) {
                visibleLines.remove(indexInVisibleLines);
                remeasureNeeded = true;
            } else {
                index++;
                currentMainAxisOffset2 += ((LazyGridMeasuredLine) visibleLines.get(indexInVisibleLines)).getMainAxisSizeWithSpacings();
                indexInVisibleLines++;
            }
        }
        int currentFirstLineIndex3 = currentFirstLineIndex2;
        while (index < itemsCount && (currentMainAxisOffset2 < maxMainAxis || currentMainAxisOffset2 <= 0 || visibleLines.isEmpty())) {
            int indexInVisibleLines2 = indexInVisibleLines;
            LazyGridMeasuredLine measuredLine2 = measuredLineProvider.getAndMeasure(index);
            if (measuredLine2.isEmpty()) {
                break;
            }
            int currentMainAxisOffset3 = currentMainAxisOffset2 + measuredLine2.getMainAxisSizeWithSpacings();
            if (currentMainAxisOffset3 > minOffset) {
                currentMainAxisOffset = currentMainAxisOffset3;
            } else {
                currentMainAxisOffset = currentMainAxisOffset3;
                int currentMainAxisOffset4 = ((LazyGridMeasuredItem) ArraysKt.last(measuredLine2.getItems())).getIndex();
                if (currentMainAxisOffset4 != itemsCount - 1) {
                    currentFirstLineScrollOffset4 -= measuredLine2.getMainAxisSizeWithSpacings();
                    remeasureNeeded = true;
                    currentFirstLineIndex3 = index + 1;
                }
                index++;
                currentMainAxisOffset2 = currentMainAxisOffset;
                indexInVisibleLines = indexInVisibleLines2;
            }
            visibleLines.add(measuredLine2);
            currentFirstLineIndex3 = currentFirstLineIndex3;
            index++;
            currentMainAxisOffset2 = currentMainAxisOffset;
            indexInVisibleLines = indexInVisibleLines2;
        }
        if (currentMainAxisOffset2 >= mainAxisAvailableSize) {
            scrollDelta = scrollDelta2;
        } else {
            int toScrollBack = mainAxisAvailableSize - currentMainAxisOffset2;
            currentFirstLineScrollOffset4 -= toScrollBack;
            int currentMainAxisOffset5 = currentMainAxisOffset2 + toScrollBack;
            while (true) {
                if (currentFirstLineScrollOffset4 >= beforeContentPadding) {
                    currentFirstLineIndex = currentFirstLineIndex3;
                    break;
                }
                if (currentFirstLineIndex <= 0) {
                    break;
                }
                int toScrollBack2 = toScrollBack;
                int toScrollBack3 = currentFirstLineIndex - 1;
                int currentMainAxisOffset6 = currentMainAxisOffset5;
                LazyGridMeasuredLine measuredLine3 = measuredLineProvider.getAndMeasure(toScrollBack3);
                visibleLines.add(0, measuredLine3);
                currentFirstLineScrollOffset4 += measuredLine3.getMainAxisSizeWithSpacings();
                currentFirstLineIndex = toScrollBack3;
                toScrollBack = toScrollBack2;
                currentMainAxisOffset5 = currentMainAxisOffset6;
            }
            int scrollDelta3 = scrollDelta2 + toScrollBack;
            if (currentFirstLineScrollOffset4 < 0) {
                int scrollDelta4 = scrollDelta3 + currentFirstLineScrollOffset4;
                currentMainAxisOffset2 = currentMainAxisOffset5 + currentFirstLineScrollOffset4;
                currentFirstLineScrollOffset4 = 0;
                scrollDelta = scrollDelta4;
            } else {
                scrollDelta = scrollDelta3;
                currentMainAxisOffset2 = currentMainAxisOffset5;
            }
        }
        float consumedScroll = (MathKt.getSign(Math.round(scrollToBeConsumed)) == MathKt.getSign(scrollDelta) && Math.abs(Math.round(scrollToBeConsumed)) >= Math.abs(scrollDelta)) ? scrollDelta : scrollToBeConsumed;
        if (!(currentFirstLineScrollOffset4 >= 0)) {
            throw new IllegalArgumentException("negative initial offset".toString());
        }
        int visibleLinesScrollOffset = -currentFirstLineScrollOffset4;
        LazyGridMeasuredLine firstLine2 = (LazyGridMeasuredLine) visibleLines.first();
        LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) ArraysKt.firstOrNull(firstLine2.getItems());
        int visibleLinesScrollOffset2 = lazyGridMeasuredItem2 != null ? lazyGridMeasuredItem2.getIndex() : 0;
        LazyGridMeasuredLine lazyGridMeasuredLine = (LazyGridMeasuredLine) visibleLines.lastOrNull();
        int lastItemIndex = (lazyGridMeasuredLine == null || (items = lazyGridMeasuredLine.getItems()) == null || (lazyGridMeasuredItem = (LazyGridMeasuredItem) ArraysKt.lastOrNull(items)) == null) ? 0 : lazyGridMeasuredItem.getIndex();
        ArrayList arrayList3 = null;
        List<Integer> list3 = list;
        int scrollDelta5 = list3.size();
        int index$iv$iv3 = currentFirstLineScrollOffset4;
        int firstItemIndex2 = 0;
        while (firstItemIndex2 < scrollDelta5) {
            int i = scrollDelta5;
            List<Integer> list4 = list3;
            Object item$iv$iv = list4.get(firstItemIndex2);
            int index$iv = ((Number) item$iv$iv).intValue();
            if (index$iv >= 0) {
                index$iv$iv = firstItemIndex2;
                index$iv$iv2 = visibleLinesScrollOffset2;
                firstItemIndex = visibleLinesScrollOffset;
                it = index$iv < index$iv$iv2 ? 1 : 0;
                if (it != 0) {
                    int span$iv = measuredLineProvider.spanOf(index$iv);
                    long constraints$iv = measuredLineProvider.m815childConstraintsJhjzzOo$foundation_release(0, span$iv);
                    LazyGridMeasuredItem measuredItem$iv = measuredItemProvider.mo784getAndMeasurehBUhpc(index$iv, 0, span$iv, constraints$iv);
                    if (arrayList3 == null) {
                        arrayList2 = arrayList3;
                    } else {
                        Object items$iv = new ArrayList();
                        arrayList2 = (List) items$iv;
                    }
                    arrayList2.add(measuredItem$iv);
                    arrayList3 = arrayList2;
                }
                list3 = list4;
                visibleLinesScrollOffset = firstItemIndex;
                visibleLinesScrollOffset2 = index$iv$iv2;
                firstItemIndex2 = index$iv$iv + 1;
                scrollDelta5 = i;
            } else {
                index$iv$iv = firstItemIndex2;
                index$iv$iv2 = visibleLinesScrollOffset2;
                firstItemIndex = visibleLinesScrollOffset;
            }
            if (it != 0) {
                int span$iv2 = measuredLineProvider.spanOf(index$iv);
                long constraints$iv2 = measuredLineProvider.m815childConstraintsJhjzzOo$foundation_release(0, span$iv2);
                LazyGridMeasuredItem measuredItem$iv2 = measuredItemProvider.mo784getAndMeasurehBUhpc(index$iv, 0, span$iv2, constraints$iv2);
                if (arrayList3 == null) {
                    arrayList2 = arrayList3;
                } else {
                    Object items$iv2 = new ArrayList();
                    arrayList2 = (List) items$iv2;
                }
                arrayList2.add(measuredItem$iv2);
                arrayList3 = arrayList2;
            }
            list3 = list4;
            visibleLinesScrollOffset = firstItemIndex;
            visibleLinesScrollOffset2 = index$iv$iv2;
            firstItemIndex2 = index$iv$iv + 1;
            scrollDelta5 = i;
        }
        int index$iv$iv4 = visibleLinesScrollOffset2;
        int firstItemIndex3 = visibleLinesScrollOffset;
        List extraItemsBefore = arrayList3 == null ? CollectionsKt.emptyList() : arrayList3;
        List<Integer> list5 = list;
        int $i$f$calculateExtraItems = list5.size();
        ArrayList arrayList4 = null;
        int index$iv$iv5 = 0;
        while (index$iv$iv5 < $i$f$calculateExtraItems) {
            int i2 = $i$f$calculateExtraItems;
            List<Integer> list6 = list5;
            Object item$iv$iv2 = list6.get(index$iv$iv5);
            int index$iv2 = ((Number) item$iv$iv2).intValue();
            int index$iv$iv6 = index$iv$iv5;
            int minOffset2 = minOffset;
            if (lastItemIndex + 1 <= index$iv2 && index$iv2 < itemsCount) {
                int span$iv3 = measuredLineProvider.spanOf(index$iv2);
                long constraints$iv3 = measuredLineProvider.m815childConstraintsJhjzzOo$foundation_release(0, span$iv3);
                LazyGridMeasuredItem measuredItem$iv3 = measuredItemProvider.mo784getAndMeasurehBUhpc(index$iv2, 0, span$iv3, constraints$iv3);
                if (arrayList4 != null) {
                    arrayList = arrayList4;
                } else {
                    arrayList = new ArrayList();
                }
                arrayList.add(measuredItem$iv3);
                arrayList4 = arrayList;
            }
            index$iv$iv5 = index$iv$iv6 + 1;
            $i$f$calculateExtraItems = i2;
            list5 = list6;
            minOffset = minOffset2;
        }
        List extraItemsAfter = arrayList4 == null ? CollectionsKt.emptyList() : arrayList4;
        if (beforeContentPadding > 0 || spaceBetweenLines < 0) {
            int size = visibleLines.size();
            currentFirstLineScrollOffset = index$iv$iv3;
            for (int i3 = 0; i3 < size; i3++) {
                int size2 = ((LazyGridMeasuredLine) visibleLines.get(i3)).getMainAxisSizeWithSpacings();
                if (currentFirstLineScrollOffset == 0 || size2 > currentFirstLineScrollOffset) {
                    break;
                }
                if (i3 == CollectionsKt.getLastIndex(visibleLines)) {
                    break;
                }
                currentFirstLineScrollOffset -= size2;
                firstLine2 = (LazyGridMeasuredLine) visibleLines.get(i3 + 1);
            }
            firstLine = firstLine2;
        } else {
            currentFirstLineScrollOffset = index$iv$iv3;
            firstLine = firstLine2;
        }
        if (isVertical) {
            layoutWidth = Constraints.m6575getMaxWidthimpl(constraints);
        } else {
            layoutWidth = ConstraintsKt.m6592constrainWidthK40F9xA(constraints, currentMainAxisOffset2);
        }
        if (isVertical) {
            layoutHeight = ConstraintsKt.m6591constrainHeightK40F9xA(constraints, currentMainAxisOffset2);
        } else {
            layoutHeight = Constraints.m6574getMaxHeightimpl(constraints);
        }
        int currentMainAxisOffset7 = currentMainAxisOffset2;
        final List<LazyGridMeasuredItem> listCalculateItemsOffsets = calculateItemsOffsets(visibleLines, extraItemsBefore, extraItemsAfter, layoutWidth, layoutHeight, currentMainAxisOffset7, mainAxisAvailableSize, firstItemIndex3, isVertical, verticalArrangement, horizontalArrangement, reverseLayout, density);
        List extraItemsBefore2 = extraItemsBefore;
        List extraItemsAfter2 = extraItemsAfter;
        int layoutWidth4 = layoutWidth;
        int currentFirstLineScrollOffset5 = currentFirstLineScrollOffset;
        int layoutHeight4 = layoutHeight;
        lazyLayoutItemAnimator.onMeasured((int) consumedScroll, layoutWidth4, layoutHeight4, listCalculateItemsOffsets, measuredItemProvider.getKeyIndexMap(), measuredItemProvider, isVertical, false, slotsPerLine, false, currentFirstLineScrollOffset5, currentMainAxisOffset7, coroutineScope, graphicsContext);
        long disappearingItemsSize2 = lazyLayoutItemAnimator.m835getMinSizeToFitDisappearingItemsYbymL2g();
        float consumedScroll2 = consumedScroll;
        int firstItemIndex4 = index$iv$iv4;
        if (IntSize.m6790equalsimpl0(disappearingItemsSize2, IntSize.INSTANCE.m6797getZeroYbymL2g())) {
            firstLine = firstLine;
            layoutWidth2 = layoutWidth4;
            layoutHeight2 = layoutHeight4;
        } else {
            int oldMainAxisSize = isVertical ? layoutHeight4 : layoutWidth4;
            int layoutWidth5 = ConstraintsKt.m6592constrainWidthK40F9xA(constraints, Math.max(layoutWidth4, IntSize.m6792getWidthimpl(disappearingItemsSize2)));
            int layoutWidth6 = IntSize.m6791getHeightimpl(disappearingItemsSize2);
            layoutHeight2 = ConstraintsKt.m6591constrainHeightK40F9xA(constraints, Math.max(layoutHeight4, layoutWidth6));
            int newMainAxisSize = isVertical ? layoutHeight2 : layoutWidth5;
            if (newMainAxisSize != oldMainAxisSize) {
                int size3 = listCalculateItemsOffsets.size();
                int index$iv3 = 0;
                while (index$iv3 < size3) {
                    Object item$iv = listCalculateItemsOffsets.get(index$iv3);
                    int i4 = size3;
                    LazyGridMeasuredItem it2 = (LazyGridMeasuredItem) item$iv;
                    it2.updateMainAxisLayoutSize(newMainAxisSize);
                    index$iv3++;
                    size3 = i4;
                }
            }
            layoutWidth2 = layoutWidth5;
        }
        boolean z = lastItemIndex != itemsCount + (-1) || currentMainAxisOffset7 > mainAxisAvailableSize;
        MeasureResult measureResultInvoke = function3.invoke(Integer.valueOf(layoutWidth2), Integer.valueOf(layoutHeight2), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$6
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
                List<LazyGridMeasuredItem> list7 = listCalculateItemsOffsets;
                int size4 = list7.size();
                for (int index$iv4 = 0; index$iv4 < size4; index$iv4++) {
                    Object item$iv2 = list7.get(index$iv4);
                    LazyGridMeasuredItem it3 = (LazyGridMeasuredItem) item$iv2;
                    it3.place($this$invoke);
                }
                ObservableScopeInvalidator.m844attachToScopeimpl(mutableState);
            }
        });
        int currentMainAxisOffset8 = -beforeContentPadding;
        int i5 = mainAxisAvailableSize + afterContentPadding;
        if (extraItemsBefore2.isEmpty() && extraItemsAfter2.isEmpty()) {
            list2 = listCalculateItemsOffsets;
        } else {
            ArrayList target$iv = new ArrayList(listCalculateItemsOffsets.size());
            List<LazyGridMeasuredItem> list7 = listCalculateItemsOffsets;
            int size4 = list7.size();
            int index$iv$iv7 = 0;
            while (index$iv$iv7 < size4) {
                LazyGridMeasuredItem lazyGridMeasuredItem3 = list7.get(index$iv$iv7);
                LazyGridMeasuredItem it3 = lazyGridMeasuredItem3;
                int i6 = size4;
                int index2 = it3.getIndex();
                List<LazyGridMeasuredItem> list8 = list7;
                firstItemIndex4 = firstItemIndex4;
                if (firstItemIndex4 <= index2 && index2 <= lastItemIndex) {
                    target$iv.add(lazyGridMeasuredItem3);
                }
                index$iv$iv7++;
                size4 = i6;
                list7 = list8;
            }
            list2 = target$iv;
        }
        return new LazyGridMeasureResult(firstLine, currentFirstLineScrollOffset5, z, consumedScroll2, measureResultInvoke, remeasureNeeded, coroutineScope, density, slotsPerLine, function1, list2, currentMainAxisOffset8, i5, itemsCount, reverseLayout, isVertical ? Orientation.Vertical : Orientation.Horizontal, afterContentPadding, spaceBetweenLines);
    }

    private static final List<LazyGridMeasuredItem> calculateExtraItems(List<Integer> list, LazyGridMeasuredItemProvider measuredItemProvider, LazyGridMeasuredLineProvider measuredLineProvider, Function1<? super Integer, Boolean> function1) {
        ArrayList arrayList = null;
        int size = list.size();
        for (int index$iv = 0; index$iv < size; index$iv++) {
            Object item$iv = list.get(index$iv);
            int index = ((Number) item$iv).intValue();
            if (function1.invoke(Integer.valueOf(index)).booleanValue()) {
                int span = measuredLineProvider.spanOf(index);
                long constraints = measuredLineProvider.m815childConstraintsJhjzzOo$foundation_release(0, span);
                LazyGridMeasuredItem measuredItem = measuredItemProvider.mo784getAndMeasurehBUhpc(index, 0, span, constraints);
                if (arrayList == null) {
                    Object items = new ArrayList();
                    arrayList = (List) items;
                }
                arrayList.add(measuredItem);
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final List<LazyGridMeasuredItem> calculateItemsOffsets(List<LazyGridMeasuredLine> list, List<LazyGridMeasuredItem> list2, List<LazyGridMeasuredItem> list3, int layoutWidth, int layoutHeight, int finalMainAxisOffset, int maxOffset, int firstLineScrollOffset, boolean isVertical, Arrangement.Vertical verticalArrangement, Arrangement.Horizontal horizontalArrangement, boolean reverseLayout, Density density) {
        List<LazyGridMeasuredLine> list4 = list;
        boolean z = reverseLayout;
        int mainAxisLayoutSize = isVertical ? layoutHeight : layoutWidth;
        boolean hasSpareSpace = finalMainAxisOffset < Math.min(mainAxisLayoutSize, maxOffset);
        if (hasSpareSpace) {
            if (!(firstLineScrollOffset == 0)) {
                throw new IllegalStateException("non-zero firstLineScrollOffset".toString());
            }
        }
        int sum$iv = 0;
        int size = list.size();
        for (int index$iv$iv = 0; index$iv$iv < size; index$iv$iv++) {
            Object item$iv$iv = list.get(index$iv$iv);
            sum$iv += ((LazyGridMeasuredLine) item$iv$iv).getItems().length;
        }
        int i = 0;
        ArrayList positionedItems = new ArrayList(sum$iv);
        if (hasSpareSpace) {
            if (!(list2.isEmpty() && list3.isEmpty())) {
                throw new IllegalArgumentException("no items".toString());
            }
            int linesCount = list4.size();
            int[] sizes = new int[linesCount];
            for (int i2 = 0; i2 < linesCount; i2++) {
                sizes[i2] = list4.get(calculateItemsOffsets$reverseAware(i2, z, linesCount)).getMainAxisSize();
            }
            int[] offsets = new int[linesCount];
            for (int i3 = 0; i3 < linesCount; i3++) {
                offsets[i3] = 0;
            }
            if (isVertical) {
                if (verticalArrangement == null) {
                    throw new IllegalArgumentException("null verticalArrangement".toString());
                }
                verticalArrangement.arrange(density, mainAxisLayoutSize, sizes, offsets);
            } else {
                if (horizontalArrangement == null) {
                    throw new IllegalArgumentException("null horizontalArrangement".toString());
                }
                horizontalArrangement.arrange(density, mainAxisLayoutSize, sizes, LayoutDirection.Ltr, offsets);
            }
            IntRange reverseAwareOffsetIndices = ArraysKt.getIndices(offsets);
            if (z) {
                reverseAwareOffsetIndices = RangesKt.reversed(reverseAwareOffsetIndices);
            }
            int index = reverseAwareOffsetIndices.getFirst();
            int last = reverseAwareOffsetIndices.getLast();
            int step = reverseAwareOffsetIndices.getStep();
            if ((step > 0 && index <= last) || (step < 0 && last <= index)) {
                while (true) {
                    int absoluteOffset = offsets[index];
                    LazyGridMeasuredLine line = list4.get(calculateItemsOffsets$reverseAware(index, z, linesCount));
                    int relativeOffset = z ? (mainAxisLayoutSize - absoluteOffset) - line.getMainAxisSize() : absoluteOffset;
                    IntProgression reverseAwareOffsetIndices2 = reverseAwareOffsetIndices;
                    addAllFromArray(positionedItems, line.position(relativeOffset, layoutWidth, layoutHeight));
                    if (index == last) {
                        break;
                    }
                    index += step;
                    list4 = list;
                    z = reverseLayout;
                    reverseAwareOffsetIndices = reverseAwareOffsetIndices2;
                }
            }
        } else {
            int currentMainAxis = firstLineScrollOffset;
            int size2 = list2.size() - 1;
            if (size2 >= 0) {
                while (true) {
                    int index$iv = size2;
                    size2--;
                    Object item$iv = list2.get(index$iv);
                    LazyGridMeasuredItem it = (LazyGridMeasuredItem) item$iv;
                    currentMainAxis -= it.getMainAxisSizeWithSpacings();
                    it.position(currentMainAxis, i, layoutWidth, layoutHeight);
                    positionedItems.add(it);
                    if (size2 < 0) {
                        break;
                    }
                    i = 0;
                }
            }
            int currentMainAxis2 = firstLineScrollOffset;
            int size3 = list.size();
            for (int index$iv2 = 0; index$iv2 < size3; index$iv2++) {
                Object item$iv2 = list.get(index$iv2);
                LazyGridMeasuredLine it2 = (LazyGridMeasuredLine) item$iv2;
                addAllFromArray(positionedItems, it2.position(currentMainAxis2, layoutWidth, layoutHeight));
                currentMainAxis2 += it2.getMainAxisSizeWithSpacings();
            }
            int size4 = list3.size();
            for (int index$iv3 = 0; index$iv3 < size4; index$iv3++) {
                Object item$iv3 = list3.get(index$iv3);
                LazyGridMeasuredItem it3 = (LazyGridMeasuredItem) item$iv3;
                it3.position(currentMainAxis2, 0, layoutWidth, layoutHeight);
                positionedItems.add(it3);
                currentMainAxis2 += it3.getMainAxisSizeWithSpacings();
            }
        }
        return positionedItems;
    }

    private static final int calculateItemsOffsets$reverseAware(int $this$calculateItemsOffsets_u24reverseAware, boolean $reverseLayout, int linesCount) {
        return !$reverseLayout ? $this$calculateItemsOffsets_u24reverseAware : (linesCount - $this$calculateItemsOffsets_u24reverseAware) - 1;
    }

    private static final <T> void addAllFromArray(List<T> list, T[] tArr) {
        for (T t : tArr) {
            list.add(t);
        }
    }
}
