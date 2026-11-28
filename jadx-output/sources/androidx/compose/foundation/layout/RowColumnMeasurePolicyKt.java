package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RowColumnMeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\u001a\u0085\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;", "mainAxisMin", "", "crossAxisMin", "mainAxisMax", "crossAxisMax", "arrangementSpacingInt", "measureScope", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "startIndex", "endIndex", "crossAxisOffset", "", "currentLineIndex", "(Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;IIIIILandroidx/compose/ui/layout/MeasureScope;Ljava/util/List;[Landroidx/compose/ui/layout/Placeable;II[II)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RowColumnMeasurePolicyKt {
    public static /* synthetic */ MeasureResult measure$default(RowColumnMeasurePolicy rowColumnMeasurePolicy, int i, int i2, int i3, int i4, int i5, MeasureScope measureScope, List list, Placeable[] placeableArr, int i6, int i7, int[] iArr, int i8, int i9, Object obj) {
        int[] iArr2;
        int i10;
        if ((i9 & 1024) == 0) {
            iArr2 = iArr;
        } else {
            iArr2 = null;
        }
        if ((i9 & 2048) == 0) {
            i10 = i8;
        } else {
            i10 = 0;
        }
        return measure(rowColumnMeasurePolicy, i, i2, i3, i4, i5, measureScope, list, placeableArr, i6, i7, iArr2, i10);
    }

    public static final MeasureResult measure(RowColumnMeasurePolicy $this$measure, int mainAxisMin, int crossAxisMin, int mainAxisMax, int crossAxisMax, int arrangementSpacingInt, MeasureScope measureScope, List<? extends Measurable> list, Placeable[] placeables, int startIndex, int endIndex, int[] crossAxisOffset, int currentLineIndex) {
        long arrangementSpacingPx;
        int weightedSpace;
        int weightChildrenCount;
        String str;
        String str2;
        String str3;
        float weightUnitSpace;
        String str4;
        String str5;
        String str6;
        String str7;
        long remainingToTarget;
        int fixedSpace;
        int weightedSpace2;
        String str8;
        long arrangementSpacingTotal;
        String str9;
        int i;
        float totalWeight;
        int crossAxisSpace;
        int weightedSpace3;
        String str10;
        int weightedSpace4;
        int fixedSpace2;
        float weightUnitSpace2;
        String str11;
        Integer numValueOf;
        FlowLayoutData it;
        long arrangementSpacingTotal2;
        int remainderUnit;
        String str12;
        float weightUnitSpace3;
        String str13;
        String str14;
        int iIntValue;
        int i2;
        int afterCrossAxisAlignmentLine;
        int remaining;
        int[] childrenMainAxisSize;
        long arrangementSpacingPx2;
        RowColumnMeasurePolicy rowColumnMeasurePolicy;
        int subSize;
        boolean z;
        int iCoerceAtLeast;
        FlowLayoutData it2;
        int i3 = endIndex;
        long arrangementSpacingPx3 = arrangementSpacingInt;
        int subSize2 = i3 - startIndex;
        int[] childrenMainAxisSize2 = new int[subSize2];
        int afterCrossAxisAlignmentLine2 = 0;
        float totalWeight2 = 0.0f;
        int i4 = startIndex;
        boolean anyAlignBy = false;
        int weightChildrenCount2 = 0;
        int weightChildrenCount3 = 0;
        int crossAxisSpace2 = 0;
        int spaceAfterLastNoWeight = 0;
        while (true) {
            Integer crossAxisDesiredSize = null;
            boolean z2 = true;
            arrangementSpacingPx = arrangementSpacingPx3;
            if (i4 >= i3) {
                break;
            }
            Measurable child = list.get(i4);
            RowColumnParentData parentData = RowColumnImplKt.getRowColumnParentData(child);
            float weight = RowColumnImplKt.getWeight(parentData);
            if (!anyAlignBy && !RowColumnImplKt.isRelative(parentData)) {
                z2 = false;
            }
            anyAlignBy = z2;
            if (weight > 0.0f) {
                totalWeight2 += weight;
                weightChildrenCount2++;
                i4 = i4;
                childrenMainAxisSize = childrenMainAxisSize2;
                arrangementSpacingPx2 = arrangementSpacingPx;
                subSize2 = subSize2;
            } else {
                if (crossAxisMax != 2147483647 && parentData != null && (it2 = parentData.getFlowLayoutData()) != null) {
                    float $this$fastRoundToInt$iv = it2.getFillCrossAxisFraction() * crossAxisMax;
                    int $i$f$fastRoundToInt = Math.round($this$fastRoundToInt$iv);
                    crossAxisDesiredSize = Integer.valueOf($i$f$fastRoundToInt);
                }
                int remaining2 = mainAxisMax - crossAxisSpace2;
                Placeable placeableMo5487measureBRTryo0 = placeables[i4];
                if (placeableMo5487measureBRTryo0 == null) {
                    int iIntValue2 = crossAxisDesiredSize != null ? crossAxisDesiredSize.intValue() : 0;
                    if (mainAxisMax == Integer.MAX_VALUE) {
                        iCoerceAtLeast = Integer.MAX_VALUE;
                        z = false;
                    } else {
                        z = false;
                        iCoerceAtLeast = RangesKt.coerceAtLeast(remaining2, 0);
                    }
                    int crossAxisSpace3 = crossAxisDesiredSize != null ? crossAxisDesiredSize.intValue() : crossAxisMax;
                    rowColumnMeasurePolicy = $this$measure;
                    int fixedSpace3 = iCoerceAtLeast;
                    remaining = remaining2;
                    subSize = weightChildrenCount2;
                    childrenMainAxisSize = childrenMainAxisSize2;
                    arrangementSpacingPx2 = arrangementSpacingPx;
                    placeableMo5487measureBRTryo0 = child.mo5487measureBRTryo0(RowColumnMeasurePolicy.m695createConstraintsxF2OJ5Q$default(rowColumnMeasurePolicy, 0, iIntValue2, fixedSpace3, crossAxisSpace3, false, 16, null));
                } else {
                    remaining = remaining2;
                    childrenMainAxisSize = childrenMainAxisSize2;
                    arrangementSpacingPx2 = arrangementSpacingPx;
                    rowColumnMeasurePolicy = $this$measure;
                    subSize = weightChildrenCount2;
                }
                Placeable placeable = placeableMo5487measureBRTryo0;
                int placeableMainAxisSize = rowColumnMeasurePolicy.mainAxisSize(placeable);
                int placeableCrossAxisSize = rowColumnMeasurePolicy.crossAxisSize(placeable);
                childrenMainAxisSize[i4 - startIndex] = placeableMainAxisSize;
                int spaceAfterLastNoWeight2 = Math.min(arrangementSpacingInt, RangesKt.coerceAtLeast(remaining - placeableMainAxisSize, 0));
                int crossAxisSpace4 = Math.max(weightChildrenCount3, placeableCrossAxisSize);
                placeables[i4] = placeable;
                spaceAfterLastNoWeight = spaceAfterLastNoWeight2;
                crossAxisSpace2 += placeableMainAxisSize + spaceAfterLastNoWeight2;
                weightChildrenCount3 = crossAxisSpace4;
                totalWeight2 = totalWeight2;
                weightChildrenCount2 = subSize;
            }
            i4++;
            subSize2 = subSize2;
            arrangementSpacingPx3 = arrangementSpacingPx2;
            childrenMainAxisSize2 = childrenMainAxisSize;
        }
        float totalWeight3 = totalWeight2;
        int crossAxisSpace5 = weightChildrenCount3;
        int[] childrenMainAxisSize3 = childrenMainAxisSize2;
        int fixedSpace4 = crossAxisSpace2;
        int subSize3 = subSize2;
        int weightChildrenCount4 = weightChildrenCount2;
        int weightedSpace5 = 0;
        if (weightChildrenCount4 != 0) {
            int targetSpace = mainAxisMax != Integer.MAX_VALUE ? mainAxisMax : mainAxisMin;
            long arrangementSpacingTotal3 = ((long) (weightChildrenCount4 - 1)) * arrangementSpacingPx;
            float totalWeight4 = totalWeight3;
            long remainingToTarget2 = RangesKt.coerceAtLeast(((long) (targetSpace - fixedSpace4)) - arrangementSpacingTotal3, 0L);
            float weightUnitSpace4 = remainingToTarget2 / totalWeight4;
            long remainder = remainingToTarget2;
            int i5 = startIndex;
            while (true) {
                weightedSpace = crossAxisSpace5;
                weightChildrenCount = weightedSpace5;
                str = "remainingToTarget ";
                str2 = "weightedSize ";
                str3 = "arrangementSpacingTotal ";
                weightUnitSpace = weightUnitSpace4;
                str4 = "fixedSpace ";
                str5 = "weightUnitSpace ";
                str6 = "totalWeight ";
                str7 = "arrangementSpacingPx ";
                remainingToTarget = remainingToTarget2;
                if (i5 >= i3) {
                    break;
                }
                Measurable measurable = list.get(i5);
                int i6 = i5;
                float itemWeight = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(measurable));
                float weightedSize = weightUnitSpace * itemWeight;
                try {
                    remainder -= (long) Math.round(weightedSize);
                    i5 = i6 + 1;
                    i3 = endIndex;
                    crossAxisSpace5 = weightedSpace;
                    weightedSpace5 = weightChildrenCount;
                    weightUnitSpace4 = weightUnitSpace;
                    remainingToTarget2 = remainingToTarget;
                } catch (IllegalArgumentException e) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax ").append(mainAxisMax).append("mainAxisMin ").append(mainAxisMin).append("targetSpace ").append(targetSpace).append("arrangementSpacingPx ").append(arrangementSpacingPx).append("weightChildrenCount ").append(weightChildrenCount4).append("fixedSpace ").append(fixedSpace4).append("arrangementSpacingTotal ").append(arrangementSpacingTotal3).append("remainingToTarget ").append(remainingToTarget).append(str6).append(totalWeight4).append(str5).append(weightUnitSpace).append("itemWeight ").append(itemWeight).append(str2);
                    sb.append(weightedSize);
                    throw new IllegalArgumentException(sb.toString()).initCause(e);
                }
            }
            int fixedSpace5 = fixedSpace4;
            long remainingToTarget3 = remainingToTarget;
            int i7 = startIndex;
            while (true) {
                String str15 = str3;
                if (i7 >= endIndex) {
                    crossAxisSpace5 = weightedSpace;
                    int crossAxisSpace6 = weightChildrenCount;
                    fixedSpace = fixedSpace5;
                    weightedSpace2 = RangesKt.coerceIn((int) (((long) crossAxisSpace6) + arrangementSpacingTotal3), 0, mainAxisMax - fixedSpace);
                    break;
                }
                if (placeables[i7] == null) {
                    i = i7;
                    Measurable child2 = list.get(i7);
                    RowColumnParentData parentData2 = RowColumnImplKt.getRowColumnParentData(child2);
                    float weight2 = RowColumnImplKt.getWeight(parentData2);
                    if (crossAxisMax == Integer.MAX_VALUE || parentData2 == null || (it = parentData2.getFlowLayoutData()) == null) {
                        numValueOf = null;
                    } else {
                        float $this$fastRoundToInt$iv2 = it.getFillCrossAxisFraction() * crossAxisMax;
                        int $i$f$fastRoundToInt2 = Math.round($this$fastRoundToInt$iv2);
                        numValueOf = Integer.valueOf($i$f$fastRoundToInt2);
                    }
                    Integer crossAxisDesiredSize2 = numValueOf;
                    if (!(weight2 > 0.0f)) {
                        throw new IllegalStateException("All weights <= 0 should have placeables".toString());
                    }
                    int remainderUnit2 = MathKt.getSign(remainder);
                    String str16 = str7;
                    remainder -= (long) remainderUnit2;
                    float weightedSize2 = weightUnitSpace * weight2;
                    String str17 = str;
                    int childMainAxisSize = Math.max(0, Math.round(weightedSize2) + remainderUnit2);
                    try {
                        if (!RowColumnImplKt.getFill(parentData2) || childMainAxisSize == Integer.MAX_VALUE) {
                            childMainAxisSize = 0;
                        }
                        if (crossAxisDesiredSize2 != null) {
                            try {
                                iIntValue = crossAxisDesiredSize2.intValue();
                            } catch (IllegalArgumentException e2) {
                                e = e2;
                                str9 = str4;
                                remainderUnit = remainderUnit2;
                                totalWeight = totalWeight4;
                                str12 = str2;
                                weightUnitSpace3 = weightUnitSpace;
                                str13 = str5;
                                str14 = str6;
                                str8 = str17;
                                arrangementSpacingTotal2 = arrangementSpacingTotal3;
                                weightedSpace4 = weightChildrenCount4;
                                fixedSpace2 = fixedSpace5;
                                str11 = str16;
                                StringBuilder sb2 = new StringBuilder();
                                int weightChildrenCount5 = weightedSpace4;
                                sb2.append("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ").append(mainAxisMax).append("mainAxisMin ").append(mainAxisMin).append("targetSpace ").append(targetSpace).append(str11).append(arrangementSpacingPx).append("weightChildrenCount ").append(weightChildrenCount5).append(str9).append(fixedSpace2).append(str15).append(arrangementSpacingTotal2).append(str8).append(remainingToTarget3).append(str14).append(totalWeight).append(str13).append(weightUnitSpace3).append("weight ").append(weight2).append(str12);
                                IllegalArgumentException e3 = e;
                                sb2.append(weightedSize2).append("crossAxisDesiredSize ").append(crossAxisDesiredSize2).append("remainderUnit ").append(remainderUnit).append("childMainAxisSize ").append(childMainAxisSize);
                                throw new IllegalArgumentException(sb2.toString()).initCause(e3);
                            }
                        } else {
                            iIntValue = 0;
                        }
                        str9 = str4;
                        totalWeight = totalWeight4;
                        int crossAxisSpace7 = weightedSpace;
                        int crossAxisSpace8 = weightChildrenCount;
                        str12 = str2;
                        weightUnitSpace3 = weightUnitSpace;
                        str13 = str5;
                        str14 = str6;
                        remainderUnit = remainderUnit2;
                        str8 = str17;
                        arrangementSpacingTotal2 = arrangementSpacingTotal3;
                        weightedSpace4 = weightChildrenCount4;
                        fixedSpace2 = fixedSpace5;
                        str11 = str16;
                        try {
                            long childConstraints = $this$measure.mo585createConstraintsxF2OJ5Q(childMainAxisSize, iIntValue, childMainAxisSize, crossAxisDesiredSize2 != null ? crossAxisDesiredSize2.intValue() : crossAxisMax, true);
                            Placeable placeable2 = child2.mo5487measureBRTryo0(childConstraints);
                            int placeableMainAxisSize2 = $this$measure.mainAxisSize(placeable2);
                            int placeableCrossAxisSize2 = $this$measure.crossAxisSize(placeable2);
                            childrenMainAxisSize3[i - startIndex] = placeableMainAxisSize2;
                            weightedSpace3 = crossAxisSpace8 + placeableMainAxisSize2;
                            crossAxisSpace = Math.max(crossAxisSpace7, placeableCrossAxisSize2);
                            placeables[i] = placeable2;
                            arrangementSpacingTotal = arrangementSpacingTotal2;
                            str10 = str12;
                            str5 = str13;
                            str6 = str14;
                            weightUnitSpace2 = weightUnitSpace3;
                        } catch (IllegalArgumentException e4) {
                            e = e4;
                            StringBuilder sb3 = new StringBuilder();
                            int weightChildrenCount6 = weightedSpace4;
                            sb3.append("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ").append(mainAxisMax).append("mainAxisMin ").append(mainAxisMin).append("targetSpace ").append(targetSpace).append(str11).append(arrangementSpacingPx).append("weightChildrenCount ").append(weightChildrenCount6).append(str9).append(fixedSpace2).append(str15).append(arrangementSpacingTotal2).append(str8).append(remainingToTarget3).append(str14).append(totalWeight).append(str13).append(weightUnitSpace3).append("weight ").append(weight2).append(str12);
                            IllegalArgumentException e5 = e;
                            sb3.append(weightedSize2).append("crossAxisDesiredSize ").append(crossAxisDesiredSize2).append("remainderUnit ").append(remainderUnit).append("childMainAxisSize ").append(childMainAxisSize);
                            throw new IllegalArgumentException(sb3.toString()).initCause(e5);
                        }
                    } catch (IllegalArgumentException e6) {
                        e = e6;
                        arrangementSpacingTotal2 = arrangementSpacingTotal3;
                        str9 = str4;
                        remainderUnit = remainderUnit2;
                        totalWeight = totalWeight4;
                        str12 = str2;
                        weightUnitSpace3 = weightUnitSpace;
                        str13 = str5;
                        str14 = str6;
                        str8 = str17;
                        childMainAxisSize = childMainAxisSize;
                        weightedSpace4 = weightChildrenCount4;
                        fixedSpace2 = fixedSpace5;
                        str11 = str16;
                    }
                } else {
                    str8 = str;
                    arrangementSpacingTotal = arrangementSpacingTotal3;
                    str9 = str4;
                    i = i7;
                    totalWeight = totalWeight4;
                    crossAxisSpace = weightedSpace;
                    weightedSpace3 = weightChildrenCount;
                    str10 = str2;
                    weightedSpace4 = weightChildrenCount4;
                    fixedSpace2 = fixedSpace5;
                    weightUnitSpace2 = weightUnitSpace;
                    str11 = str7;
                }
                int weightedSpace6 = weightedSpace3;
                weightedSpace = crossAxisSpace;
                str3 = str15;
                str2 = str10;
                weightUnitSpace = weightUnitSpace2;
                str7 = str11;
                targetSpace = targetSpace;
                fixedSpace5 = fixedSpace2;
                weightChildrenCount4 = weightedSpace4;
                remainingToTarget3 = remainingToTarget3;
                totalWeight4 = totalWeight;
                str = str8;
                str4 = str9;
                weightChildrenCount = weightedSpace6;
                i7 = i + 1;
                arrangementSpacingTotal3 = arrangementSpacingTotal;
            }
        } else {
            fixedSpace = fixedSpace4 - spaceAfterLastNoWeight;
            weightedSpace2 = 0;
        }
        if (anyAlignBy) {
            int i8 = startIndex;
            int beforeCrossAxisAlignmentLine = 0;
            int afterCrossAxisAlignmentLine3 = 0;
            while (true) {
                i2 = endIndex;
                if (i8 >= i2) {
                    break;
                }
                Placeable placeable3 = placeables[i8];
                Intrinsics.checkNotNull(placeable3);
                CrossAxisAlignment crossAxisAlignment = RowColumnImplKt.getCrossAxisAlignment(RowColumnImplKt.getRowColumnParentData(placeable3));
                Integer alignmentLinePosition = crossAxisAlignment != null ? crossAxisAlignment.calculateAlignmentLinePosition$foundation_layout_release(placeable3) : null;
                if (alignmentLinePosition != null) {
                    int it3 = alignmentLinePosition.intValue();
                    int placeableCrossAxisSize3 = $this$measure.crossAxisSize(placeable3);
                    beforeCrossAxisAlignmentLine = Math.max(beforeCrossAxisAlignmentLine, it3 != Integer.MIN_VALUE ? alignmentLinePosition.intValue() : 0);
                    afterCrossAxisAlignmentLine3 = Math.max(afterCrossAxisAlignmentLine3, placeableCrossAxisSize3 - (it3 != Integer.MIN_VALUE ? it3 : placeableCrossAxisSize3));
                }
                i8++;
            }
            afterCrossAxisAlignmentLine2 = afterCrossAxisAlignmentLine3;
            afterCrossAxisAlignmentLine = beforeCrossAxisAlignmentLine;
        } else {
            i2 = endIndex;
            afterCrossAxisAlignmentLine = 0;
        }
        int mainAxisLayoutSize = Math.max(RangesKt.coerceAtLeast(fixedSpace + weightedSpace2, 0), mainAxisMin);
        int crossAxisLayoutSize = Math.max(crossAxisSpace5, Math.max(crossAxisMin, afterCrossAxisAlignmentLine + afterCrossAxisAlignmentLine2));
        int[] mainAxisPositions = new int[subSize3];
        for (int i9 = 0; i9 < subSize3; i9++) {
            mainAxisPositions[i9] = 0;
        }
        $this$measure.populateMainAxisPositions(mainAxisLayoutSize, childrenMainAxisSize3, mainAxisPositions, measureScope);
        return $this$measure.placeHelper(placeables, measureScope, afterCrossAxisAlignmentLine, mainAxisPositions, mainAxisLayoutSize, crossAxisLayoutSize, crossAxisOffset, currentLineIndex, startIndex, i2);
    }
}
