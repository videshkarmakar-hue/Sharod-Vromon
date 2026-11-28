package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.profileinstaller.ProfileVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001ag\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0002\u0010\u0018\u001ag\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u001b2\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0002\u0010\u001d\u001a%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010!\u001a5\u0010\"\u001a\u00020#2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\u0010&\u001a\u0095\u0001\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2#\u0010,\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172#\u0010.\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172\u0006\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0002¢\u0006\u0002\u00102\u001a[\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\u0006\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0002¢\u0006\u0002\u00106\u001aS\u00107\u001a\u00020\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2#\u0010,\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172\u0006\u00108\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000fH\u0002\u001a\u0090\u0001\u00109\u001a\u00020\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2#\u0010,\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172#\u0010.\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172\u0006\u00108\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0002\u001a%\u0010:\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010;\u001a5\u0010<\u001a\u00020#2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\u0010=\u001a\\\u0010>\u001a\u00020?*\u00020@2\u0006\u0010A\u001a\u00020B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020J2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0000ø\u0001\u0000¢\u0006\u0004\bK\u0010L\u001a\u001c\u0010M\u001a\u00020\u000f*\u00020+2\u0006\u0010N\u001a\u00020O2\u0006\u0010,\u001a\u00020\u000fH\u0000\u001a\u001c\u0010P\u001a\u00020\u000f*\u00020+2\u0006\u0010N\u001a\u00020O2\u0006\u0010.\u001a\u00020\u000fH\u0000\u001a<\u0010Q\u001a\u00020(*\u00020E2\u0006\u0010A\u001a\u00020B2\u0006\u0010I\u001a\u00020R2\u0014\u0010S\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010T\u0012\u0004\u0012\u00020\u00070\u0014H\u0000ø\u0001\u0000¢\u0006\u0004\bU\u0010V\u001aT\u0010W\u001a\u00020?*\u00020@2\u0006\u0010I\u001a\u00020J2\u0006\u0010X\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f2\u0006\u00105\u001a\u0002042\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020?0[2\u0006\u0010\\\u001a\u00020B2\u0006\u0010]\u001a\u000204H\u0000ø\u0001\u0000¢\u0006\u0004\b^\u0010_\u001a\u001e\u0010`\u001a\u0004\u0018\u00010E*\b\u0012\u0004\u0012\u00020E0D2\b\u0010a\u001a\u0004\u0018\u00010bH\u0002\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006c"}, d2 = {"CROSS_AXIS_ALIGNMENT_START", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "getCROSS_AXIS_ALIGNMENT_START", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "CROSS_AXIS_ALIGNMENT_TOP", "getCROSS_AXIS_ALIGNMENT_TOP", "FlowColumn", "", "modifier", "Landroidx/compose/ui/Modifier;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "maxItemsInEachColumn", "", "maxLines", "overflow", "Landroidx/compose/foundation/layout/FlowColumnOverflow;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/FlowColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/FlowColumnOverflow;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "FlowRow", "maxItemsInEachRow", "Landroidx/compose/foundation/layout/FlowRowOverflow;", "Landroidx/compose/foundation/layout/FlowRowScope;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/FlowRowOverflow;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "columnMeasurementHelper", "Landroidx/compose/ui/layout/MeasurePolicy;", "maxItemsInMainAxis", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "columnMeasurementMultiContentHelper", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "overflowState", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "intrinsicCrossAxisSize", "Landroidx/collection/IntIntPair;", "children", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "mainAxisSize", "Lkotlin/Function3;", "crossAxisSize", "mainAxisAvailable", "mainAxisSpacing", "crossAxisSpacing", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)J", "mainAxisSizes", "", "crossAxisSizes", "(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)J", "maxIntrinsicMainAxisSize", "crossAxisAvailable", "minIntrinsicMainAxisSize", "rowMeasurementHelper", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "rowMeasurementMultiContentHelper", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "breakDownItems", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurePolicy", "Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "measurablesIterator", "", "Landroidx/compose/ui/layout/Measurable;", "mainAxisSpacingDp", "Landroidx/compose/ui/unit/Dp;", "crossAxisSpacingDp", "constraints", "Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "breakDownItems-di9J0FM", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)Landroidx/compose/ui/layout/MeasureResult;", "crossAxisMin", "isHorizontal", "", "mainAxisMin", "measureAndCache", "Landroidx/compose/ui/unit/Constraints;", "storePlaceable", "Landroidx/compose/ui/layout/Placeable;", "measureAndCache-rqJ1uqs", "(Landroidx/compose/ui/layout/Measurable;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;JLkotlin/jvm/functions/Function1;)J", "placeHelper", "mainAxisTotalSize", "crossAxisTotalSize", "items", "Landroidx/compose/runtime/collection/MutableVector;", "measureHelper", "outPosition", "placeHelper-BmaY500", "(Landroidx/compose/ui/layout/MeasureScope;JII[ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;[I)Landroidx/compose/ui/layout/MeasureResult;", "safeNext", "info", "Landroidx/compose/foundation/layout/FlowLineInfo;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FlowLayoutKt {
    private static final CrossAxisAlignment CROSS_AXIS_ALIGNMENT_TOP = CrossAxisAlignment.INSTANCE.vertical$foundation_layout_release(Alignment.INSTANCE.getTop());
    private static final CrossAxisAlignment CROSS_AXIS_ALIGNMENT_START = CrossAxisAlignment.INSTANCE.horizontal$foundation_layout_release(Alignment.INSTANCE.getStart());

    /* JADX WARN: Code duplicated, block: B:141:0x0258  */
    /* JADX WARN: Code duplicated, block: B:144:0x0263  */
    /* JADX WARN: Code duplicated, block: B:145:0x0265  */
    /* JADX WARN: Code duplicated, block: B:149:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:152:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:160:0x0315 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x0357  */
    public static final void FlowRow(Modifier modifier, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, int i, int i2, FlowRowOverflow flowRowOverflow, final Function3<? super FlowRowScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        Arrangement.Horizontal horizontal2;
        Arrangement.Vertical top;
        int i5;
        int i6;
        FlowRowOverflow flowRowOverflow2;
        Object objCreateOverflowState$foundation_layout_release;
        int i7;
        Object obj;
        boolean z;
        Object objRememberedValue;
        FlowRowOverflow flowRowOverflow3;
        Object objCreateMeasurePolicy;
        FlowRowOverflow flowRowOverflow4;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer composerM3652constructorimpl;
        final FlowRowOverflow flowRowOverflow5;
        final Arrangement.Horizontal horizontal3;
        final int i8;
        final int i9;
        final Modifier modifier3;
        final Arrangement.Vertical vertical2;
        FlowRowOverflow flowRowOverflow6;
        Composer composerStartRestartGroup = composer.startRestartGroup(437853230);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FlowRow)P(4,1,6,2,3,5)93@4089L65,96@4179L166,103@4391L261,110@4658L105:FlowLayout.kt#2w3rfo");
        int i10 = i3;
        int i11 = i4 & 1;
        if (i11 != 0) {
            i10 |= 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i10 |= composerStartRestartGroup.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        int i12 = i4 & 2;
        if (i12 != 0) {
            i10 |= 48;
            horizontal2 = horizontal;
        } else if ((i3 & 48) == 0) {
            horizontal2 = horizontal;
            i10 |= composerStartRestartGroup.changed(horizontal2) ? 32 : 16;
        } else {
            horizontal2 = horizontal;
        }
        int i13 = i4 & 4;
        if (i13 != 0) {
            i10 |= 384;
            top = vertical;
        } else if ((i3 & 384) == 0) {
            top = vertical;
            i10 |= composerStartRestartGroup.changed(top) ? 256 : 128;
        } else {
            top = vertical;
        }
        int i14 = i4 & 8;
        if (i14 != 0) {
            i10 |= 3072;
            i5 = i;
        } else if ((i3 & 3072) == 0) {
            i5 = i;
            i10 |= composerStartRestartGroup.changed(i5) ? 2048 : 1024;
        } else {
            i5 = i;
        }
        int i15 = i4 & 16;
        if (i15 != 0) {
            i10 |= 24576;
            i6 = i2;
        } else if ((i3 & 24576) == 0) {
            i6 = i2;
            i10 |= composerStartRestartGroup.changed(i6) ? 16384 : 8192;
        } else {
            i6 = i2;
        }
        int i16 = i4 & 32;
        if (i16 != 0) {
            i10 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            flowRowOverflow2 = flowRowOverflow;
        } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            flowRowOverflow2 = flowRowOverflow;
            i10 |= composerStartRestartGroup.changed(flowRowOverflow2) ? 131072 : 65536;
        } else {
            flowRowOverflow2 = flowRowOverflow;
        }
        if ((i4 & 64) != 0) {
            i10 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            i10 |= composerStartRestartGroup.changedInstance(function3) ? 1048576 : 524288;
        }
        if ((i10 & 599187) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            horizontal3 = horizontal2;
            flowRowOverflow5 = flowRowOverflow2;
            i8 = i5;
            i9 = i6;
            vertical2 = top;
        } else {
            Modifier.Companion companion = i11 != 0 ? Modifier.INSTANCE : modifier2;
            Arrangement.Horizontal start = i12 != 0 ? Arrangement.INSTANCE.getStart() : horizontal2;
            if (i13 != 0) {
                top = Arrangement.INSTANCE.getTop();
            }
            int i17 = i14 != 0 ? Integer.MAX_VALUE : i5;
            int i18 = i15 != 0 ? Integer.MAX_VALUE : i6;
            FlowRowOverflow clip = i16 != 0 ? FlowRowOverflow.INSTANCE.getClip() : flowRowOverflow2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(437853230, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 454955587, "CC(remember):FlowLayout.kt#9igjgp");
            boolean z2 = (i10 & 458752) == 131072;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objCreateOverflowState$foundation_layout_release = clip.createOverflowState$foundation_layout_release();
                composerStartRestartGroup.updateRememberedValue(objCreateOverflowState$foundation_layout_release);
            } else {
                objCreateOverflowState$foundation_layout_release = objRememberedValue2;
            }
            FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) objCreateOverflowState$foundation_layout_release;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Arrangement.Horizontal horizontal4 = start;
            MultiContentMeasurePolicy multiContentMeasurePolicyRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(horizontal4, top, i17, i18, flowLayoutOverflowState, composerStartRestartGroup, ((i10 >> 3) & 14) | ((i10 >> 3) & 112) | ((i10 >> 3) & 896) | ((i10 >> 3) & 7168));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 454965447, "CC(remember):FlowLayout.kt#9igjgp");
            boolean z3 = ((i10 & 458752) == 131072) | ((3670016 & i10) == 1048576);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z3) {
                i7 = i10;
            } else {
                i7 = i10;
                if (objRememberedValue3 != Composer.INSTANCE.getEmpty()) {
                    obj = objRememberedValue3;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i19 = (i7 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1399185516, "CC(Layout)P(!1,2)173@6976L62,170@6862L182:Layout.kt#80mrfh");
                Function2<Composer, Integer, Unit> function2CombineAsVirtualLayouts = LayoutKt.combineAsVirtualLayouts((List) obj);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -290761997, "CC(remember):Layout.kt#9igjgp");
                z = (((i19 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(multiContentMeasurePolicyRowMeasurementMultiContentHelper)) || (i19 & 384) == 256;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    flowRowOverflow3 = clip;
                } else {
                    flowRowOverflow6 = clip;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        flowRowOverflow3 = flowRowOverflow6;
                        objCreateMeasurePolicy = objRememberedValue;
                        flowRowOverflow4 = flowRowOverflow6;
                    }
                    MeasurePolicy measurePolicy = (MeasurePolicy) objCreateMeasurePolicy;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier4 = companion;
                    int i20 = (((i19 & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        function0 = constructor;
                        composerStartRestartGroup.createNode(function0);
                    } else {
                        function0 = constructor;
                        composerStartRestartGroup.useNode();
                    }
                    composerM3652constructorimpl = Updater.m3652constructorimpl(composerStartRestartGroup);
                    Updater.m3659setimpl(composerM3652constructorimpl, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    function2CombineAsVirtualLayouts.invoke(composerStartRestartGroup, Integer.valueOf((i20 >> 6) & 14));
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    flowRowOverflow5 = flowRowOverflow4;
                    horizontal3 = horizontal4;
                    i8 = i17;
                    i9 = i18;
                    modifier3 = modifier4;
                    vertical2 = top;
                }
                flowRowOverflow3 = flowRowOverflow6;
                objCreateMeasurePolicy = MultiContentMeasurePolicyKt.createMeasurePolicy(multiContentMeasurePolicyRowMeasurementMultiContentHelper);
                composerStartRestartGroup.updateRememberedValue(objCreateMeasurePolicy);
                flowRowOverflow4 = flowRowOverflow3;
                MeasurePolicy measurePolicy2 = (MeasurePolicy) objCreateMeasurePolicy;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier5 = companion;
                int i21 = (((i19 & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function0 = constructor;
                    composerStartRestartGroup.createNode(function0);
                } else {
                    function0 = constructor;
                    composerStartRestartGroup.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl(composerStartRestartGroup);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting()) {
                }
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                function2CombineAsVirtualLayouts.invoke(composerStartRestartGroup, Integer.valueOf((i21 >> 6) & 14));
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                flowRowOverflow5 = flowRowOverflow4;
                horizontal3 = horizontal4;
                i8 = i17;
                i9 = i18;
                modifier3 = modifier5;
                vertical2 = top;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ComposableLambdaKt.composableLambdaInstance(-139531073, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "C105@4547L9:FlowLayout.kt#2w3rfo");
                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-139531073, $changed, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
                    }
                    function3.invoke(FlowRowScopeInstance.INSTANCE, $composer, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            clip.addOverflowComposables$foundation_layout_release(flowLayoutOverflowState, arrayList);
            composerStartRestartGroup.updateRememberedValue(arrayList);
            obj = arrayList;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i110 = (i7 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1399185516, "CC(Layout)P(!1,2)173@6976L62,170@6862L182:Layout.kt#80mrfh");
            Function2<Composer, Integer, Unit> function2CombineAsVirtualLayouts2 = LayoutKt.combineAsVirtualLayouts((List) obj);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -290761997, "CC(remember):Layout.kt#9igjgp");
            if (((i110 & 896) ^ 384) <= 256) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z) {
                flowRowOverflow6 = clip;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    flowRowOverflow3 = flowRowOverflow6;
                    objCreateMeasurePolicy = objRememberedValue;
                    flowRowOverflow4 = flowRowOverflow6;
                }
                MeasurePolicy measurePolicy3 = (MeasurePolicy) objCreateMeasurePolicy;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier6 = companion;
                int i22 = (((i110 & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function0 = constructor;
                    composerStartRestartGroup.createNode(function0);
                } else {
                    function0 = constructor;
                    composerStartRestartGroup.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl(composerStartRestartGroup);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting()) {
                }
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash3);
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                function2CombineAsVirtualLayouts2.invoke(composerStartRestartGroup, Integer.valueOf((i22 >> 6) & 14));
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                flowRowOverflow5 = flowRowOverflow4;
                horizontal3 = horizontal4;
                i8 = i17;
                i9 = i18;
                modifier3 = modifier6;
                vertical2 = top;
            } else {
                flowRowOverflow3 = clip;
            }
            flowRowOverflow3 = flowRowOverflow6;
            objCreateMeasurePolicy = MultiContentMeasurePolicyKt.createMeasurePolicy(multiContentMeasurePolicyRowMeasurementMultiContentHelper);
            composerStartRestartGroup.updateRememberedValue(objCreateMeasurePolicy);
            flowRowOverflow4 = flowRowOverflow3;
            MeasurePolicy measurePolicy4 = (MeasurePolicy) objCreateMeasurePolicy;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier7 = companion;
            int i23 = (((i110 & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function0 = constructor;
                composerStartRestartGroup.createNode(function0);
            } else {
                function0 = constructor;
                composerStartRestartGroup.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl(composerStartRestartGroup);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash4);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            function2CombineAsVirtualLayouts2.invoke(composerStartRestartGroup, Integer.valueOf((i23 >> 6) & 14));
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            flowRowOverflow5 = flowRowOverflow4;
            horizontal3 = horizontal4;
            i8 = i17;
            i9 = i18;
            modifier3 = modifier7;
            vertical2 = top;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt.FlowRow.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i24) {
                    FlowLayoutKt.FlowRow(modifier3, horizontal3, vertical2, i8, i9, flowRowOverflow5, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0258  */
    /* JADX WARN: Code duplicated, block: B:144:0x0263  */
    /* JADX WARN: Code duplicated, block: B:145:0x0265  */
    /* JADX WARN: Code duplicated, block: B:149:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:152:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:160:0x0315 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x0357  */
    public static final void FlowColumn(Modifier modifier, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, int i, int i2, FlowColumnOverflow flowColumnOverflow, final Function3<? super FlowColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        Arrangement.Vertical vertical2;
        Arrangement.Horizontal start;
        int i5;
        int i6;
        FlowColumnOverflow flowColumnOverflow2;
        Object objCreateOverflowState$foundation_layout_release;
        int i7;
        Object obj;
        boolean z;
        Object objRememberedValue;
        FlowColumnOverflow flowColumnOverflow3;
        Object objCreateMeasurePolicy;
        FlowColumnOverflow flowColumnOverflow4;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer composerM3652constructorimpl;
        final FlowColumnOverflow flowColumnOverflow5;
        final Arrangement.Vertical vertical3;
        final int i8;
        final int i9;
        final Modifier modifier3;
        final Arrangement.Horizontal horizontal2;
        FlowColumnOverflow flowColumnOverflow6;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1704849416);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FlowColumn)P(4,6,1,2,3,5)157@6483L65,160@6573L172,167@6791L264,173@7060L105:FlowLayout.kt#2w3rfo");
        int i10 = i3;
        int i11 = i4 & 1;
        if (i11 != 0) {
            i10 |= 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i10 |= composerStartRestartGroup.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        int i12 = i4 & 2;
        if (i12 != 0) {
            i10 |= 48;
            vertical2 = vertical;
        } else if ((i3 & 48) == 0) {
            vertical2 = vertical;
            i10 |= composerStartRestartGroup.changed(vertical2) ? 32 : 16;
        } else {
            vertical2 = vertical;
        }
        int i13 = i4 & 4;
        if (i13 != 0) {
            i10 |= 384;
            start = horizontal;
        } else if ((i3 & 384) == 0) {
            start = horizontal;
            i10 |= composerStartRestartGroup.changed(start) ? 256 : 128;
        } else {
            start = horizontal;
        }
        int i14 = i4 & 8;
        if (i14 != 0) {
            i10 |= 3072;
            i5 = i;
        } else if ((i3 & 3072) == 0) {
            i5 = i;
            i10 |= composerStartRestartGroup.changed(i5) ? 2048 : 1024;
        } else {
            i5 = i;
        }
        int i15 = i4 & 16;
        if (i15 != 0) {
            i10 |= 24576;
            i6 = i2;
        } else if ((i3 & 24576) == 0) {
            i6 = i2;
            i10 |= composerStartRestartGroup.changed(i6) ? 16384 : 8192;
        } else {
            i6 = i2;
        }
        int i16 = i4 & 32;
        if (i16 != 0) {
            i10 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            flowColumnOverflow2 = flowColumnOverflow;
        } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            flowColumnOverflow2 = flowColumnOverflow;
            i10 |= composerStartRestartGroup.changed(flowColumnOverflow2) ? 131072 : 65536;
        } else {
            flowColumnOverflow2 = flowColumnOverflow;
        }
        if ((i4 & 64) != 0) {
            i10 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            i10 |= composerStartRestartGroup.changedInstance(function3) ? 1048576 : 524288;
        }
        if ((i10 & 599187) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            vertical3 = vertical2;
            flowColumnOverflow5 = flowColumnOverflow2;
            i8 = i5;
            i9 = i6;
            horizontal2 = start;
        } else {
            Modifier.Companion companion = i11 != 0 ? Modifier.INSTANCE : modifier2;
            Arrangement.Vertical top = i12 != 0 ? Arrangement.INSTANCE.getTop() : vertical2;
            if (i13 != 0) {
                start = Arrangement.INSTANCE.getStart();
            }
            int i17 = i14 != 0 ? Integer.MAX_VALUE : i5;
            int i18 = i15 != 0 ? Integer.MAX_VALUE : i6;
            FlowColumnOverflow clip = i16 != 0 ? FlowColumnOverflow.INSTANCE.getClip() : flowColumnOverflow2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1704849416, i10, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1515615249, "CC(remember):FlowLayout.kt#9igjgp");
            boolean z2 = (i10 & 458752) == 131072;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objCreateOverflowState$foundation_layout_release = clip.createOverflowState$foundation_layout_release();
                composerStartRestartGroup.updateRememberedValue(objCreateOverflowState$foundation_layout_release);
            } else {
                objCreateOverflowState$foundation_layout_release = objRememberedValue2;
            }
            FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) objCreateOverflowState$foundation_layout_release;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Arrangement.Vertical vertical4 = top;
            MultiContentMeasurePolicy multiContentMeasurePolicyColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(vertical4, start, i17, i18, flowLayoutOverflowState, composerStartRestartGroup, ((i10 >> 3) & 14) | ((i10 >> 3) & 112) | ((i10 >> 3) & 896) | ((i10 >> 3) & 7168));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1515605194, "CC(remember):FlowLayout.kt#9igjgp");
            boolean z3 = ((i10 & 458752) == 131072) | ((3670016 & i10) == 1048576);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z3) {
                i7 = i10;
            } else {
                i7 = i10;
                if (objRememberedValue3 != Composer.INSTANCE.getEmpty()) {
                    obj = objRememberedValue3;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i19 = (i7 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1399185516, "CC(Layout)P(!1,2)173@6976L62,170@6862L182:Layout.kt#80mrfh");
                Function2<Composer, Integer, Unit> function2CombineAsVirtualLayouts = LayoutKt.combineAsVirtualLayouts((List) obj);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -290761997, "CC(remember):Layout.kt#9igjgp");
                z = (((i19 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(multiContentMeasurePolicyColumnMeasurementMultiContentHelper)) || (i19 & 384) == 256;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    flowColumnOverflow3 = clip;
                } else {
                    flowColumnOverflow6 = clip;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        flowColumnOverflow3 = flowColumnOverflow6;
                        objCreateMeasurePolicy = objRememberedValue;
                        flowColumnOverflow4 = flowColumnOverflow6;
                    }
                    MeasurePolicy measurePolicy = (MeasurePolicy) objCreateMeasurePolicy;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier4 = companion;
                    int i20 = (((i19 & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        function0 = constructor;
                        composerStartRestartGroup.createNode(function0);
                    } else {
                        function0 = constructor;
                        composerStartRestartGroup.useNode();
                    }
                    composerM3652constructorimpl = Updater.m3652constructorimpl(composerStartRestartGroup);
                    Updater.m3659setimpl(composerM3652constructorimpl, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    function2CombineAsVirtualLayouts.invoke(composerStartRestartGroup, Integer.valueOf((i20 >> 6) & 14));
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    flowColumnOverflow5 = flowColumnOverflow4;
                    vertical3 = vertical4;
                    i8 = i17;
                    i9 = i18;
                    modifier3 = modifier4;
                    horizontal2 = start;
                }
                flowColumnOverflow3 = flowColumnOverflow6;
                objCreateMeasurePolicy = MultiContentMeasurePolicyKt.createMeasurePolicy(multiContentMeasurePolicyColumnMeasurementMultiContentHelper);
                composerStartRestartGroup.updateRememberedValue(objCreateMeasurePolicy);
                flowColumnOverflow4 = flowColumnOverflow3;
                MeasurePolicy measurePolicy2 = (MeasurePolicy) objCreateMeasurePolicy;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier5 = companion;
                int i21 = (((i19 & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function0 = constructor;
                    composerStartRestartGroup.createNode(function0);
                } else {
                    function0 = constructor;
                    composerStartRestartGroup.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl(composerStartRestartGroup);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting()) {
                }
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                function2CombineAsVirtualLayouts.invoke(composerStartRestartGroup, Integer.valueOf((i21 >> 6) & 14));
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                flowColumnOverflow5 = flowColumnOverflow4;
                vertical3 = vertical4;
                i8 = i17;
                i9 = i18;
                modifier3 = modifier5;
                horizontal2 = start;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ComposableLambdaKt.composableLambdaInstance(985886665, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "C169@6950L9:FlowLayout.kt#2w3rfo");
                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(985886665, $changed, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
                    }
                    function3.invoke(FlowColumnScopeInstance.INSTANCE, $composer, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            clip.addOverflowComposables$foundation_layout_release(flowLayoutOverflowState, arrayList);
            composerStartRestartGroup.updateRememberedValue(arrayList);
            obj = arrayList;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i110 = (i7 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1399185516, "CC(Layout)P(!1,2)173@6976L62,170@6862L182:Layout.kt#80mrfh");
            Function2<Composer, Integer, Unit> function2CombineAsVirtualLayouts2 = LayoutKt.combineAsVirtualLayouts((List) obj);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -290761997, "CC(remember):Layout.kt#9igjgp");
            if (((i110 & 896) ^ 384) <= 256) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z) {
                flowColumnOverflow6 = clip;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    flowColumnOverflow3 = flowColumnOverflow6;
                    objCreateMeasurePolicy = objRememberedValue;
                    flowColumnOverflow4 = flowColumnOverflow6;
                }
                MeasurePolicy measurePolicy3 = (MeasurePolicy) objCreateMeasurePolicy;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier6 = companion;
                int i22 = (((i110 & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function0 = constructor;
                    composerStartRestartGroup.createNode(function0);
                } else {
                    function0 = constructor;
                    composerStartRestartGroup.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl(composerStartRestartGroup);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting()) {
                }
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash3);
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                function2CombineAsVirtualLayouts2.invoke(composerStartRestartGroup, Integer.valueOf((i22 >> 6) & 14));
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                flowColumnOverflow5 = flowColumnOverflow4;
                vertical3 = vertical4;
                i8 = i17;
                i9 = i18;
                modifier3 = modifier6;
                horizontal2 = start;
            } else {
                flowColumnOverflow3 = clip;
            }
            flowColumnOverflow3 = flowColumnOverflow6;
            objCreateMeasurePolicy = MultiContentMeasurePolicyKt.createMeasurePolicy(multiContentMeasurePolicyColumnMeasurementMultiContentHelper);
            composerStartRestartGroup.updateRememberedValue(objCreateMeasurePolicy);
            flowColumnOverflow4 = flowColumnOverflow3;
            MeasurePolicy measurePolicy4 = (MeasurePolicy) objCreateMeasurePolicy;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier7 = companion;
            int i23 = (((i110 & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function0 = constructor;
                composerStartRestartGroup.createNode(function0);
            } else {
                function0 = constructor;
                composerStartRestartGroup.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl(composerStartRestartGroup);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash4);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            function2CombineAsVirtualLayouts2.invoke(composerStartRestartGroup, Integer.valueOf((i23 >> 6) & 14));
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            flowColumnOverflow5 = flowColumnOverflow4;
            vertical3 = vertical4;
            i8 = i17;
            i9 = i18;
            modifier3 = modifier7;
            horizontal2 = start;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt.FlowColumn.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i24) {
                    FlowLayoutKt.FlowColumn(modifier3, vertical3, horizontal2, i8, i9, flowColumnOverflow5, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039 A[PHI: r8
  0x0039: PHI (r8v3 androidx.compose.foundation.layout.Arrangement$Horizontal) = 
  (r8v1 androidx.compose.foundation.layout.Arrangement$Horizontal)
  (r8v4 androidx.compose.foundation.layout.Arrangement$Horizontal)
 binds: [B:12:0x0037, B:8:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0053 A[PHI: r9
  0x0053: PHI (r9v3 androidx.compose.foundation.layout.Arrangement$Vertical) = 
  (r9v1 androidx.compose.foundation.layout.Arrangement$Vertical)
  (r9v4 androidx.compose.foundation.layout.Arrangement$Vertical)
 binds: [B:22:0x0051, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e A[PHI: r13
  0x006e: PHI (r13v3 int) = (r13v1 int), (r13v4 int) binds: [B:32:0x006c, B:28:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    public static final MeasurePolicy rowMeasurementHelper(Arrangement.Horizontal horizontalArrangement, Arrangement.Vertical verticalArrangement, int maxItemsInMainAxis, Composer $composer, int $changed) {
        Arrangement.Horizontal horizontal;
        boolean z;
        Arrangement.Vertical vertical;
        boolean z2;
        int i;
        boolean invalid$iv;
        MeasurePolicy value$iv;
        ComposerKt.sourceInformationMarkerStart($composer, 1479255111, "C(rowMeasurementHelper)P(!1,2)380@13086L883:FlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1479255111, $changed, -1, "androidx.compose.foundation.layout.rowMeasurementHelper (FlowLayout.kt:379)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, -75342195, "CC(remember):FlowLayout.kt#9igjgp");
        if ((($changed & 14) ^ 6) > 4) {
            horizontal = horizontalArrangement;
            if ($composer.changed(horizontal)) {
                z = true;
            }
            if ((($changed & 112) ^ 48) > 32) {
                vertical = verticalArrangement;
                if (!$composer.changed(vertical)) {
                    z2 = true;
                }
                boolean z3 = z | z2;
                if ((($changed & 896) ^ 384) > 256) {
                    i = maxItemsInMainAxis;
                    if (!$composer.changed(i)) {
                    }
                    invalid$iv = z3 | z;
                    Object it$iv = $composer.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        final MultiContentMeasurePolicy measurePolicy = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                        value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                                MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy;
                                return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    MeasurePolicy measurePolicy2 = (MeasurePolicy) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return measurePolicy2;
                }
                i = maxItemsInMainAxis;
                boolean z4 = ($changed & 384) == 256;
                invalid$iv = z3 | z4;
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv) {
                    final MultiContentMeasurePolicy measurePolicy3 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy3;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final MultiContentMeasurePolicy measurePolicy4 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy4;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                MeasurePolicy measurePolicy5 = (MeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return measurePolicy5;
            }
            vertical = verticalArrangement;
            if (($changed & 48) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z5 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                }
                invalid$iv = z5 | z4;
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv) {
                    final MultiContentMeasurePolicy measurePolicy6 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy6;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final MultiContentMeasurePolicy measurePolicy7 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy7;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                MeasurePolicy measurePolicy8 = (MeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return measurePolicy8;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
            }
            invalid$iv = z5 | z4;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv) {
                final MultiContentMeasurePolicy measurePolicy9 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy9;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                final MultiContentMeasurePolicy measurePolicy10 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy10;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            MeasurePolicy measurePolicy11 = (MeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return measurePolicy11;
        }
        horizontal = horizontalArrangement;
        if (($changed & 6) == 4) {
            z = true;
        } else {
            z = false;
        }
        if ((($changed & 112) ^ 48) > 32) {
            vertical = verticalArrangement;
            if (!$composer.changed(vertical)) {
                z2 = true;
            }
            boolean z6 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                }
                invalid$iv = z6 | z4;
                Object it$iv5 = $composer.rememberedValue();
                if (invalid$iv) {
                    final MultiContentMeasurePolicy measurePolicy12 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy12;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final MultiContentMeasurePolicy measurePolicy13 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy13;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                MeasurePolicy measurePolicy14 = (MeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return measurePolicy14;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
            }
            invalid$iv = z6 | z4;
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv) {
                final MultiContentMeasurePolicy measurePolicy15 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy15;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                final MultiContentMeasurePolicy measurePolicy16 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy16;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            MeasurePolicy measurePolicy17 = (MeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return measurePolicy17;
        }
        vertical = verticalArrangement;
        if (($changed & 48) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = z | z2;
        if ((($changed & 896) ^ 384) > 256) {
            i = maxItemsInMainAxis;
            if (!$composer.changed(i)) {
            }
            invalid$iv = z7 | z4;
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv) {
                final MultiContentMeasurePolicy measurePolicy18 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy18;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                final MultiContentMeasurePolicy measurePolicy19 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy19;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            MeasurePolicy measurePolicy110 = (MeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return measurePolicy110;
        }
        i = maxItemsInMainAxis;
        if (($changed & 384) == 256) {
        }
        invalid$iv = z7 | z4;
        Object it$iv8 = $composer.rememberedValue();
        if (invalid$iv) {
            final MultiContentMeasurePolicy measurePolicy111 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
            value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: measure-3p2s80s */
                public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                    MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy111;
                    return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            final MultiContentMeasurePolicy measurePolicy112 = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
            value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: measure-3p2s80s */
                public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                    MultiContentMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy112;
                    return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                }
            };
            $composer.updateRememberedValue(value$iv);
        }
        MeasurePolicy measurePolicy113 = (MeasurePolicy) value$iv;
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return measurePolicy113;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039 A[PHI: r8
  0x0039: PHI (r8v3 androidx.compose.foundation.layout.Arrangement$Horizontal) = 
  (r8v1 androidx.compose.foundation.layout.Arrangement$Horizontal)
  (r8v4 androidx.compose.foundation.layout.Arrangement$Horizontal)
 binds: [B:12:0x0037, B:8:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0053 A[PHI: r9
  0x0053: PHI (r9v3 androidx.compose.foundation.layout.Arrangement$Vertical) = 
  (r9v1 androidx.compose.foundation.layout.Arrangement$Vertical)
  (r9v4 androidx.compose.foundation.layout.Arrangement$Vertical)
 binds: [B:22:0x0051, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e A[PHI: r13
  0x006e: PHI (r13v3 int) = (r13v1 int), (r13v4 int) binds: [B:32:0x006c, B:28:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[PHI: r14
  0x0089: PHI (r14v3 int) = (r14v1 int), (r14v4 int) binds: [B:42:0x0087, B:38:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    public static final MultiContentMeasurePolicy rowMeasurementMultiContentHelper(Arrangement.Horizontal horizontalArrangement, Arrangement.Vertical verticalArrangement, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflowState, Composer $composer, int $changed) {
        Arrangement.Horizontal horizontal;
        boolean z;
        Arrangement.Vertical vertical;
        boolean z2;
        int i;
        boolean z3;
        int i2;
        boolean invalid$iv;
        Object value$iv;
        ComposerKt.sourceInformationMarkerStart($composer, -2134502475, "C(rowMeasurementMultiContentHelper)P(!1,4)414@14301L649:FlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2134502475, $changed, -1, "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:413)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, 744443043, "CC(remember):FlowLayout.kt#9igjgp");
        if ((($changed & 14) ^ 6) > 4) {
            horizontal = horizontalArrangement;
            if ($composer.changed(horizontal)) {
                z = true;
            }
            if ((($changed & 112) ^ 48) > 32) {
                vertical = verticalArrangement;
                if (!$composer.changed(vertical)) {
                    z2 = true;
                }
                boolean z4 = z | z2;
                if ((($changed & 896) ^ 384) > 256) {
                    i = maxItemsInMainAxis;
                    if (!$composer.changed(i)) {
                        z3 = true;
                    }
                    boolean z5 = z4 | z3;
                    if ((($changed & 7168) ^ 3072) > 2048) {
                        i2 = maxLines;
                        if (!$composer.changed(i2)) {
                        }
                        invalid$iv = z5 | z | $composer.changed(overflowState);
                        Object it$iv = $composer.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return flowMeasurePolicy;
                    }
                    i2 = maxLines;
                    boolean z6 = ($changed & 3072) == 2048;
                    invalid$iv = z5 | z6 | $composer.changed(overflowState);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    }
                    FlowMeasurePolicy flowMeasurePolicy2 = (FlowMeasurePolicy) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return flowMeasurePolicy2;
                }
                i = maxItemsInMainAxis;
                if (($changed & 384) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z7 = z4 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                    }
                    invalid$iv = z7 | z6 | $composer.changed(overflowState);
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    }
                    FlowMeasurePolicy flowMeasurePolicy3 = (FlowMeasurePolicy) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return flowMeasurePolicy3;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                }
                invalid$iv = z7 | z6 | $composer.changed(overflowState);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy4 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy4;
            }
            vertical = verticalArrangement;
            if (($changed & 48) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z8 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                    z3 = true;
                }
                boolean z9 = z8 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                    }
                    invalid$iv = z9 | z6 | $composer.changed(overflowState);
                    Object it$iv5 = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    }
                    FlowMeasurePolicy flowMeasurePolicy5 = (FlowMeasurePolicy) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return flowMeasurePolicy5;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                }
                invalid$iv = z9 | z6 | $composer.changed(overflowState);
                Object it$iv6 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy6 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy6;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z10 = z8 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                }
                invalid$iv = z10 | z6 | $composer.changed(overflowState);
                Object it$iv7 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy7 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy7;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
            }
            invalid$iv = z10 | z6 | $composer.changed(overflowState);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            }
            FlowMeasurePolicy flowMeasurePolicy8 = (FlowMeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return flowMeasurePolicy8;
        }
        horizontal = horizontalArrangement;
        if (($changed & 6) == 4) {
            z = true;
        } else {
            z = false;
        }
        if ((($changed & 112) ^ 48) > 32) {
            vertical = verticalArrangement;
            if (!$composer.changed(vertical)) {
                z2 = true;
            }
            boolean z11 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                    z3 = true;
                }
                boolean z12 = z11 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                    }
                    invalid$iv = z12 | z6 | $composer.changed(overflowState);
                    Object it$iv9 = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    }
                    FlowMeasurePolicy flowMeasurePolicy9 = (FlowMeasurePolicy) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return flowMeasurePolicy9;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                }
                invalid$iv = z12 | z6 | $composer.changed(overflowState);
                Object it$iv10 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy10 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy10;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z13 = z11 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                }
                invalid$iv = z13 | z6 | $composer.changed(overflowState);
                Object it$iv11 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy11 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy11;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
            }
            invalid$iv = z13 | z6 | $composer.changed(overflowState);
            Object it$iv12 = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            }
            FlowMeasurePolicy flowMeasurePolicy12 = (FlowMeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return flowMeasurePolicy12;
        }
        vertical = verticalArrangement;
        if (($changed & 48) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z14 = z | z2;
        if ((($changed & 896) ^ 384) > 256) {
            i = maxItemsInMainAxis;
            if (!$composer.changed(i)) {
                z3 = true;
            }
            boolean z15 = z14 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                }
                invalid$iv = z15 | z6 | $composer.changed(overflowState);
                Object it$iv13 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy13 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy13;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
            }
            invalid$iv = z15 | z6 | $composer.changed(overflowState);
            Object it$iv14 = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            }
            FlowMeasurePolicy flowMeasurePolicy14 = (FlowMeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return flowMeasurePolicy14;
        }
        i = maxItemsInMainAxis;
        if (($changed & 384) == 256) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z16 = z14 | z3;
        if ((($changed & 7168) ^ 3072) > 2048) {
            i2 = maxLines;
            if (!$composer.changed(i2)) {
            }
            invalid$iv = z16 | z6 | $composer.changed(overflowState);
            Object it$iv15 = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            }
            FlowMeasurePolicy flowMeasurePolicy15 = (FlowMeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return flowMeasurePolicy15;
        }
        i2 = maxLines;
        if (($changed & 3072) == 2048) {
        }
        invalid$iv = z16 | z6 | $composer.changed(overflowState);
        Object it$iv16 = $composer.rememberedValue();
        if (invalid$iv) {
            value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.getSpacing(), CROSS_AXIS_ALIGNMENT_TOP, vertical.getSpacing(), i, i2, overflowState, null);
            $composer.updateRememberedValue(value$iv);
        }
        FlowMeasurePolicy flowMeasurePolicy16 = (FlowMeasurePolicy) value$iv;
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return flowMeasurePolicy16;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039 A[PHI: r9
  0x0039: PHI (r9v3 androidx.compose.foundation.layout.Arrangement$Vertical) = 
  (r9v1 androidx.compose.foundation.layout.Arrangement$Vertical)
  (r9v4 androidx.compose.foundation.layout.Arrangement$Vertical)
 binds: [B:12:0x0037, B:8:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0053 A[PHI: r8
  0x0053: PHI (r8v3 androidx.compose.foundation.layout.Arrangement$Horizontal) = 
  (r8v1 androidx.compose.foundation.layout.Arrangement$Horizontal)
  (r8v4 androidx.compose.foundation.layout.Arrangement$Horizontal)
 binds: [B:22:0x0051, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e A[PHI: r13
  0x006e: PHI (r13v3 int) = (r13v1 int), (r13v4 int) binds: [B:32:0x006c, B:28:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    public static final MeasurePolicy columnMeasurementHelper(Arrangement.Vertical verticalArrangement, Arrangement.Horizontal horizontalArrangement, int maxItemsInMainAxis, Composer $composer, int $changed) {
        Arrangement.Vertical vertical;
        boolean z;
        Arrangement.Horizontal horizontal;
        boolean z2;
        int i;
        boolean invalid$iv;
        MeasurePolicy value$iv;
        ComposerKt.sourceInformationMarkerStart($composer, -2013098357, "C(columnMeasurementHelper)P(2)443@15212L856:FlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2013098357, $changed, -1, "androidx.compose.foundation.layout.columnMeasurementHelper (FlowLayout.kt:442)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, 1837869538, "CC(remember):FlowLayout.kt#9igjgp");
        if ((($changed & 14) ^ 6) > 4) {
            vertical = verticalArrangement;
            if ($composer.changed(vertical)) {
                z = true;
            }
            if ((($changed & 112) ^ 48) > 32) {
                horizontal = horizontalArrangement;
                if (!$composer.changed(horizontal)) {
                    z2 = true;
                }
                boolean z3 = z | z2;
                if ((($changed & 896) ^ 384) > 256) {
                    i = maxItemsInMainAxis;
                    if (!$composer.changed(i)) {
                    }
                    invalid$iv = z3 | z;
                    Object it$iv = $composer.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        final FlowMeasurePolicy measurePolicy = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                        value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                                FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy;
                                return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    MeasurePolicy measurePolicy2 = (MeasurePolicy) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return measurePolicy2;
                }
                i = maxItemsInMainAxis;
                boolean z4 = ($changed & 384) == 256;
                invalid$iv = z3 | z4;
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv) {
                    final FlowMeasurePolicy measurePolicy3 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy3;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final FlowMeasurePolicy measurePolicy4 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy4;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                MeasurePolicy measurePolicy5 = (MeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return measurePolicy5;
            }
            horizontal = horizontalArrangement;
            if (($changed & 48) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z5 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                }
                invalid$iv = z5 | z4;
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv) {
                    final FlowMeasurePolicy measurePolicy6 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy6;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final FlowMeasurePolicy measurePolicy7 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy7;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                MeasurePolicy measurePolicy8 = (MeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return measurePolicy8;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
            }
            invalid$iv = z5 | z4;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv) {
                final FlowMeasurePolicy measurePolicy9 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy9;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                final FlowMeasurePolicy measurePolicy10 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy10;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            MeasurePolicy measurePolicy11 = (MeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return measurePolicy11;
        }
        vertical = verticalArrangement;
        if (($changed & 6) == 4) {
            z = true;
        } else {
            z = false;
        }
        if ((($changed & 112) ^ 48) > 32) {
            horizontal = horizontalArrangement;
            if (!$composer.changed(horizontal)) {
                z2 = true;
            }
            boolean z6 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                }
                invalid$iv = z6 | z4;
                Object it$iv5 = $composer.rememberedValue();
                if (invalid$iv) {
                    final FlowMeasurePolicy measurePolicy12 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy12;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final FlowMeasurePolicy measurePolicy13 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                    value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                            FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy13;
                            return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                MeasurePolicy measurePolicy14 = (MeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return measurePolicy14;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
            }
            invalid$iv = z6 | z4;
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv) {
                final FlowMeasurePolicy measurePolicy15 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy15;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                final FlowMeasurePolicy measurePolicy16 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy16;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            MeasurePolicy measurePolicy17 = (MeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return measurePolicy17;
        }
        horizontal = horizontalArrangement;
        if (($changed & 48) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = z | z2;
        if ((($changed & 896) ^ 384) > 256) {
            i = maxItemsInMainAxis;
            if (!$composer.changed(i)) {
            }
            invalid$iv = z7 | z4;
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv) {
                final FlowMeasurePolicy measurePolicy18 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy18;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                final FlowMeasurePolicy measurePolicy19 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
                value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                        FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy19;
                        return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            MeasurePolicy measurePolicy110 = (MeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return measurePolicy110;
        }
        i = maxItemsInMainAxis;
        if (($changed & 384) == 256) {
        }
        invalid$iv = z7 | z4;
        Object it$iv8 = $composer.rememberedValue();
        if (invalid$iv) {
            final FlowMeasurePolicy measurePolicy111 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
            value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: measure-3p2s80s */
                public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                    FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy111;
                    return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            final FlowMeasurePolicy measurePolicy112 = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, Integer.MAX_VALUE, FlowRowOverflow.INSTANCE.getVisible().createOverflowState$foundation_layout_release(), null);
            value$iv = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: measure-3p2s80s */
                public final MeasureResult mo30measure3p2s80s(MeasureScope $this$MeasurePolicy, List<? extends Measurable> list, long constraints) {
                    FlowMeasurePolicy $this$measure_3p2s80s_u24lambda_u240 = measurePolicy112;
                    return $this$measure_3p2s80s_u24lambda_u240.mo618measure3p2s80s($this$MeasurePolicy, CollectionsKt.listOf(list), constraints);
                }
            };
            $composer.updateRememberedValue(value$iv);
        }
        MeasurePolicy measurePolicy113 = (MeasurePolicy) value$iv;
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return measurePolicy113;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039 A[PHI: r9
  0x0039: PHI (r9v3 androidx.compose.foundation.layout.Arrangement$Vertical) = 
  (r9v1 androidx.compose.foundation.layout.Arrangement$Vertical)
  (r9v4 androidx.compose.foundation.layout.Arrangement$Vertical)
 binds: [B:12:0x0037, B:8:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0053 A[PHI: r8
  0x0053: PHI (r8v3 androidx.compose.foundation.layout.Arrangement$Horizontal) = 
  (r8v1 androidx.compose.foundation.layout.Arrangement$Horizontal)
  (r8v4 androidx.compose.foundation.layout.Arrangement$Horizontal)
 binds: [B:22:0x0051, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e A[PHI: r13
  0x006e: PHI (r13v3 int) = (r13v1 int), (r13v4 int) binds: [B:32:0x006c, B:28:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[PHI: r14
  0x0089: PHI (r14v3 int) = (r14v1 int), (r14v4 int) binds: [B:42:0x0087, B:38:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    public static final MultiContentMeasurePolicy columnMeasurementMultiContentHelper(Arrangement.Vertical verticalArrangement, Arrangement.Horizontal horizontalArrangement, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflowState, Composer $composer, int $changed) {
        Arrangement.Vertical vertical;
        boolean z;
        Arrangement.Horizontal horizontal;
        boolean z2;
        int i;
        boolean z3;
        int i2;
        boolean invalid$iv;
        Object value$iv;
        ComposerKt.sourceInformationMarkerStart($composer, 748776953, "C(columnMeasurementMultiContentHelper)P(4)475@16365L652:FlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(748776953, $changed, -1, "androidx.compose.foundation.layout.columnMeasurementMultiContentHelper (FlowLayout.kt:474)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, 287541334, "CC(remember):FlowLayout.kt#9igjgp");
        if ((($changed & 14) ^ 6) > 4) {
            vertical = verticalArrangement;
            if ($composer.changed(vertical)) {
                z = true;
            }
            if ((($changed & 112) ^ 48) > 32) {
                horizontal = horizontalArrangement;
                if (!$composer.changed(horizontal)) {
                    z2 = true;
                }
                boolean z4 = z | z2;
                if ((($changed & 896) ^ 384) > 256) {
                    i = maxItemsInMainAxis;
                    if (!$composer.changed(i)) {
                        z3 = true;
                    }
                    boolean z5 = z4 | z3;
                    if ((($changed & 7168) ^ 3072) > 2048) {
                        i2 = maxLines;
                        if (!$composer.changed(i2)) {
                        }
                        invalid$iv = z5 | z | $composer.changed(overflowState);
                        Object it$iv = $composer.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return flowMeasurePolicy;
                    }
                    i2 = maxLines;
                    boolean z6 = ($changed & 3072) == 2048;
                    invalid$iv = z5 | z6 | $composer.changed(overflowState);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    }
                    FlowMeasurePolicy flowMeasurePolicy2 = (FlowMeasurePolicy) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return flowMeasurePolicy2;
                }
                i = maxItemsInMainAxis;
                if (($changed & 384) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z7 = z4 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                    }
                    invalid$iv = z7 | z6 | $composer.changed(overflowState);
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    }
                    FlowMeasurePolicy flowMeasurePolicy3 = (FlowMeasurePolicy) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return flowMeasurePolicy3;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                }
                invalid$iv = z7 | z6 | $composer.changed(overflowState);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy4 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy4;
            }
            horizontal = horizontalArrangement;
            if (($changed & 48) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z8 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                    z3 = true;
                }
                boolean z9 = z8 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                    }
                    invalid$iv = z9 | z6 | $composer.changed(overflowState);
                    Object it$iv5 = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    }
                    FlowMeasurePolicy flowMeasurePolicy5 = (FlowMeasurePolicy) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return flowMeasurePolicy5;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                }
                invalid$iv = z9 | z6 | $composer.changed(overflowState);
                Object it$iv6 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy6 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy6;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z10 = z8 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                }
                invalid$iv = z10 | z6 | $composer.changed(overflowState);
                Object it$iv7 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy7 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy7;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
            }
            invalid$iv = z10 | z6 | $composer.changed(overflowState);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            }
            FlowMeasurePolicy flowMeasurePolicy8 = (FlowMeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return flowMeasurePolicy8;
        }
        vertical = verticalArrangement;
        if (($changed & 6) == 4) {
            z = true;
        } else {
            z = false;
        }
        if ((($changed & 112) ^ 48) > 32) {
            horizontal = horizontalArrangement;
            if (!$composer.changed(horizontal)) {
                z2 = true;
            }
            boolean z11 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                    z3 = true;
                }
                boolean z12 = z11 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                    }
                    invalid$iv = z12 | z6 | $composer.changed(overflowState);
                    Object it$iv9 = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                        $composer.updateRememberedValue(value$iv);
                    }
                    FlowMeasurePolicy flowMeasurePolicy9 = (FlowMeasurePolicy) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return flowMeasurePolicy9;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                }
                invalid$iv = z12 | z6 | $composer.changed(overflowState);
                Object it$iv10 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy10 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy10;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z13 = z11 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                }
                invalid$iv = z13 | z6 | $composer.changed(overflowState);
                Object it$iv11 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy11 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy11;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
            }
            invalid$iv = z13 | z6 | $composer.changed(overflowState);
            Object it$iv12 = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            }
            FlowMeasurePolicy flowMeasurePolicy12 = (FlowMeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return flowMeasurePolicy12;
        }
        horizontal = horizontalArrangement;
        if (($changed & 48) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z14 = z | z2;
        if ((($changed & 896) ^ 384) > 256) {
            i = maxItemsInMainAxis;
            if (!$composer.changed(i)) {
                z3 = true;
            }
            boolean z15 = z14 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                }
                invalid$iv = z15 | z6 | $composer.changed(overflowState);
                Object it$iv13 = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                    $composer.updateRememberedValue(value$iv);
                }
                FlowMeasurePolicy flowMeasurePolicy13 = (FlowMeasurePolicy) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return flowMeasurePolicy13;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
            }
            invalid$iv = z15 | z6 | $composer.changed(overflowState);
            Object it$iv14 = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            }
            FlowMeasurePolicy flowMeasurePolicy14 = (FlowMeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return flowMeasurePolicy14;
        }
        i = maxItemsInMainAxis;
        if (($changed & 384) == 256) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z16 = z14 | z3;
        if ((($changed & 7168) ^ 3072) > 2048) {
            i2 = maxLines;
            if (!$composer.changed(i2)) {
            }
            invalid$iv = z16 | z6 | $composer.changed(overflowState);
            Object it$iv15 = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
                $composer.updateRememberedValue(value$iv);
            }
            FlowMeasurePolicy flowMeasurePolicy15 = (FlowMeasurePolicy) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return flowMeasurePolicy15;
        }
        i2 = maxLines;
        if (($changed & 3072) == 2048) {
        }
        invalid$iv = z16 | z6 | $composer.changed(overflowState);
        Object it$iv16 = $composer.rememberedValue();
        if (invalid$iv) {
            value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = new FlowMeasurePolicy(false, horizontal, vertical, vertical.getSpacing(), CROSS_AXIS_ALIGNMENT_START, horizontal.getSpacing(), i, i2, overflowState, null);
            $composer.updateRememberedValue(value$iv);
        }
        FlowMeasurePolicy flowMeasurePolicy16 = (FlowMeasurePolicy) value$iv;
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return flowMeasurePolicy16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int maxIntrinsicMainAxisSize(List<? extends IntrinsicMeasurable> list, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> function3, int crossAxisAvailable, int mainAxisSpacing, int maxItemsInMainAxis) {
        int fixedSpace = 0;
        int currentFixedSpace = 0;
        int lastBreak = 0;
        int size = list.size();
        for (int index$iv = 0; index$iv < size; index$iv++) {
            Object item$iv = list.get(index$iv);
            IntrinsicMeasurable child = (IntrinsicMeasurable) item$iv;
            int index = index$iv;
            int size2 = function3.invoke(child, Integer.valueOf(index), Integer.valueOf(crossAxisAvailable)).intValue() + mainAxisSpacing;
            if ((index + 1) - lastBreak == maxItemsInMainAxis || index + 1 == list.size()) {
                lastBreak = index;
                fixedSpace = Math.max(fixedSpace, (currentFixedSpace + size2) - mainAxisSpacing);
                currentFixedSpace = 0;
            } else {
                currentFixedSpace += size2;
            }
        }
        return fixedSpace;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v13, types: [kotlin.collections.IntIterator] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.collections.IntIterator] */
    public static final int minIntrinsicMainAxisSize(List<? extends IntrinsicMeasurable> list, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> function3, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> function4, int crossAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) {
        maxItemsInMainAxis = maxItemsInMainAxis;
        maxLines = maxLines;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int[] mainAxisSizes = new int[size];
        for (int i = 0; i < size; i++) {
            mainAxisSizes[i] = 0;
        }
        int size2 = list.size();
        int[] mainAxisSizes2 = new int[size2];
        for (int i2 = 0; i2 < size2; i2++) {
            mainAxisSizes2[i2] = 0;
        }
        int size3 = list.size();
        for (int index = 0; index < size3; index++) {
            IntrinsicMeasurable child = list.get(index);
            int mainAxisItemSize = function3.invoke(child, Integer.valueOf(index), Integer.valueOf(crossAxisAvailable)).intValue();
            mainAxisSizes[index] = mainAxisItemSize;
            mainAxisSizes2[index] = function4.invoke(child, Integer.valueOf(index), Integer.valueOf(mainAxisItemSize)).intValue();
        }
        list = list;
        int maxItemsThatCanBeShown = Integer.MAX_VALUE;
        if (maxLines != Integer.MAX_VALUE && maxItemsInMainAxis != Integer.MAX_VALUE) {
            maxItemsThatCanBeShown = maxItemsInMainAxis * maxLines;
        }
        boolean mustHaveEllipsis = (maxItemsThatCanBeShown >= list.size() || !(overflow.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.ExpandIndicator || overflow.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator)) ? maxItemsThatCanBeShown >= list.size() && maxLines >= overflow.getMinLinesToShowCollapse$foundation_layout_release() && overflow.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator : true;
        int maxItemsThatCanBeShown2 = Math.min(maxItemsThatCanBeShown - (mustHaveEllipsis ? 1 : 0), list.size());
        int $this$minIntrinsicMainAxisSize_u24lambda_u249 = ArraysKt.sum(mainAxisSizes);
        int maxMainAxisSize = ((list.size() - 1) * mainAxisSpacing) + $this$minIntrinsicMainAxisSize_u24lambda_u249;
        if (mainAxisSizes2.length == 0) {
            throw new NoSuchElementException();
        }
        int crossAxisUsed = mainAxisSizes2[0];
        ?? it = new IntRange(1, ArraysKt.getLastIndex(mainAxisSizes2)).iterator();
        while (it.hasNext()) {
            int it2 = mainAxisSizes2[it.nextInt()];
            if (crossAxisUsed < it2) {
                crossAxisUsed = it2;
            }
        }
        if (mainAxisSizes.length == 0) {
            throw new NoSuchElementException();
        }
        int i3 = mainAxisSizes[0];
        int mainAxisUsed = maxMainAxisSize;
        int mainAxisUsed2 = ArraysKt.getLastIndex(mainAxisSizes);
        ?? it3 = new IntRange(1, mainAxisUsed2).iterator();
        while (it3.hasNext()) {
            int it4 = mainAxisSizes[it3.nextInt()];
            if (i3 < it4) {
                i3 = it4;
            }
        }
        int minimumItemSize = i3;
        int itemShown = minimumItemSize;
        int high = maxMainAxisSize;
        while (itemShown <= high) {
            if (crossAxisUsed == crossAxisAvailable) {
                return mainAxisUsed;
            }
            int mid = (itemShown + high) / 2;
            int high2 = high;
            mainAxisSizes = mainAxisSizes;
            mainAxisSizes2 = mainAxisSizes2;
            mainAxisUsed = mid;
            int low = itemShown;
            mustHaveEllipsis = mustHaveEllipsis;
            long pair = intrinsicCrossAxisSize(list, mainAxisSizes, mainAxisSizes2, mainAxisUsed, mainAxisSpacing, crossAxisSpacing, maxItemsInMainAxis, maxLines, overflow);
            crossAxisUsed = IntIntPair.m20getFirstimpl(pair);
            int itemShown2 = IntIntPair.m21getSecondimpl(pair);
            if (crossAxisUsed > crossAxisAvailable || itemShown2 < maxItemsThatCanBeShown2) {
                int low2 = mid + 1;
                if (low2 > high2) {
                    return low2;
                }
                itemShown = low2;
                high = high2;
            } else {
                if (crossAxisUsed >= crossAxisAvailable) {
                    return mainAxisUsed;
                }
                itemShown = low;
                high = mid - 1;
            }
        }
        return mainAxisUsed;
    }

    private static final long intrinsicCrossAxisSize(List<? extends IntrinsicMeasurable> list, final int[] mainAxisSizes, final int[] crossAxisSizes, int mainAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) {
        return intrinsicCrossAxisSize(list, new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt.intrinsicCrossAxisSize.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num, Integer num2) {
                return invoke(intrinsicMeasurable, num.intValue(), num2.intValue());
            }

            public final Integer invoke(IntrinsicMeasurable $this$intrinsicCrossAxisSize, int index, int i) {
                return Integer.valueOf(mainAxisSizes[index]);
            }
        }, new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt.intrinsicCrossAxisSize.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num, Integer num2) {
                return invoke(intrinsicMeasurable, num.intValue(), num2.intValue());
            }

            public final Integer invoke(IntrinsicMeasurable $this$intrinsicCrossAxisSize, int index, int i) {
                return Integer.valueOf(crossAxisSizes[index]);
            }
        }, mainAxisAvailable, mainAxisSpacing, crossAxisSpacing, maxItemsInMainAxis, maxLines, overflow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long intrinsicCrossAxisSize(List<? extends IntrinsicMeasurable> list, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> function3, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> function4, int mainAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) {
        int remaining;
        List<? extends IntrinsicMeasurable> list2 = list;
        Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> function5 = function3;
        if (list2.isEmpty()) {
            return IntIntPair.m16constructorimpl(0, 0);
        }
        FlowLayoutBuildingBlocks buildingBlocks = new FlowLayoutBuildingBlocks(maxItemsInMainAxis, overflow, OrientationIndependentConstraints.m637constructorimpl(0, mainAxisAvailable, 0, Integer.MAX_VALUE), maxLines, mainAxisSpacing, crossAxisSpacing, null);
        IntrinsicMeasurable nextChild = (IntrinsicMeasurable) CollectionsKt.getOrNull(list2, 0);
        int nextCrossAxisSize = nextChild != null ? function4.invoke(nextChild, 0, Integer.valueOf(mainAxisAvailable)).intValue() : 0;
        int nextMainAxisSize = nextChild != null ? function5.invoke(nextChild, 0, Integer.valueOf(nextCrossAxisSize)).intValue() : 0;
        int totalCrossAxisSize = 0;
        int lineIndex = 0;
        int noOfItemsShown = mainAxisAvailable;
        int nextCrossAxisSize2 = nextCrossAxisSize;
        if (buildingBlocks.m593getWrapInfoOpUlnko(list2.size() > 1, 0, IntIntPair.m16constructorimpl(mainAxisAvailable, Integer.MAX_VALUE), nextChild == null ? null : IntIntPair.m13boximpl(IntIntPair.m16constructorimpl(nextMainAxisSize, nextCrossAxisSize)), 0, 0, 0, false, false).getIsLastItemInContainer()) {
            IntIntPair intIntPairM598ellipsisSizeF35zmw$foundation_layout_release = overflow.m598ellipsisSizeF35zmw$foundation_layout_release(nextChild != null, 0, 0);
            int size = intIntPairM598ellipsisSizeF35zmw$foundation_layout_release != null ? IntIntPair.m21getSecondimpl(intIntPairM598ellipsisSizeF35zmw$foundation_layout_release.getPackedValue()) : 0;
            return IntIntPair.m16constructorimpl(size, 0);
        }
        int noOfItemsShown2 = 0;
        int index = 0;
        int size2 = list2.size();
        int nextMainAxisSize2 = 0;
        int lastBreak = 0;
        int nextCrossAxisSize3 = nextCrossAxisSize2;
        while (index < size2) {
            int childCrossAxisSize = nextCrossAxisSize3;
            int childMainAxisSize = nextMainAxisSize;
            int remaining2 = noOfItemsShown - childMainAxisSize;
            int remaining3 = index + 1;
            int currentCrossAxisSize = Math.max(nextMainAxisSize2, childCrossAxisSize);
            IntrinsicMeasurable nextChild2 = (IntrinsicMeasurable) CollectionsKt.getOrNull(list2, index + 1);
            int nextCrossAxisSize4 = nextChild2 != null ? function4.invoke(nextChild2, Integer.valueOf(index + 1), Integer.valueOf(mainAxisAvailable)).intValue() : 0;
            int nextMainAxisSize3 = nextChild2 != null ? function5.invoke(nextChild2, Integer.valueOf(index + 1), Integer.valueOf(nextCrossAxisSize4)).intValue() + mainAxisSpacing : 0;
            int index2 = index;
            int i = size2;
            FlowLayoutBuildingBlocks.WrapInfo wrapInfo = buildingBlocks.m593getWrapInfoOpUlnko(index + 2 < list.size(), (index + 1) - lastBreak, IntIntPair.m16constructorimpl(remaining2, Integer.MAX_VALUE), nextChild2 == null ? null : IntIntPair.m13boximpl(IntIntPair.m16constructorimpl(nextMainAxisSize3, nextCrossAxisSize4)), lineIndex, totalCrossAxisSize, currentCrossAxisSize, false, false);
            int lineIndex2 = lineIndex;
            if (wrapInfo.getIsLastItemInLine()) {
                int totalCrossAxisSize2 = totalCrossAxisSize + currentCrossAxisSize + crossAxisSpacing;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo ellipsisWrapInfo = buildingBlocks.getWrapEllipsisInfo(wrapInfo, nextChild2 != null, lineIndex2, totalCrossAxisSize2, remaining2, (index2 + 1) - lastBreak);
                remaining = mainAxisAvailable;
                lastBreak = index2 + 1;
                int nextMainAxisSize4 = nextMainAxisSize3 - mainAxisSpacing;
                lineIndex = lineIndex2 + 1;
                if (wrapInfo.getIsLastItemInContainer()) {
                    if (ellipsisWrapInfo != null) {
                        long it = ellipsisWrapInfo.getEllipsisSize();
                        if (!ellipsisWrapInfo.getPlaceEllipsisOnLastContentLine()) {
                            totalCrossAxisSize2 += IntIntPair.m21getSecondimpl(it) + crossAxisSpacing;
                        }
                    }
                    totalCrossAxisSize = totalCrossAxisSize2;
                    noOfItemsShown2 = remaining3;
                    break;
                }
                nextMainAxisSize = nextMainAxisSize4;
                nextMainAxisSize2 = 0;
                totalCrossAxisSize = totalCrossAxisSize2;
            } else {
                lineIndex = lineIndex2;
                nextMainAxisSize = nextMainAxisSize3;
                remaining = remaining2;
                nextMainAxisSize2 = currentCrossAxisSize;
            }
            index = index2 + 1;
            noOfItemsShown2 = remaining3;
            size2 = i;
            function5 = function3;
            nextCrossAxisSize3 = nextCrossAxisSize4;
            noOfItemsShown = remaining;
            list2 = list;
        }
        return IntIntPair.m16constructorimpl(totalCrossAxisSize - crossAxisSpacing, noOfItemsShown2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v8, types: [androidx.compose.ui.layout.Placeable[]] */
    /* JADX WARN: Type inference failed for: r8v9, types: [androidx.compose.ui.layout.Placeable[]] */
    /* JADX INFO: renamed from: breakDownItems-di9J0FM, reason: not valid java name */
    public static final MeasureResult m595breakDownItemsdi9J0FM(MeasureScope measureScope, FlowLineMeasurePolicy flowLineMeasurePolicy, Iterator<? extends Measurable> it, float f, float f2, long j, int i, int i2, FlowLayoutOverflowState flowLayoutOverflowState) {
        int i3;
        int i4;
        FlowLineInfo flowLineInfo;
        final Ref.ObjectRef objectRef;
        Measurable measurable;
        IntIntPair intIntPairM13boximpl;
        int i5;
        MutableIntObjectMap mutableIntObjectMap;
        int i6;
        int i7;
        int i8;
        int i9;
        IntIntPair intIntPairM13boximpl2;
        IntIntPair intIntPairM13boximpl3;
        MutableIntList mutableIntList;
        MutableIntList mutableIntList2;
        MeasureScope measureScope2 = measureScope;
        MutableVector mutableVector = new MutableVector(new MeasureResult[16], 0);
        int iM6575getMaxWidthimpl = Constraints.m6575getMaxWidthimpl(j);
        int iM6577getMinWidthimpl = Constraints.m6577getMinWidthimpl(j);
        int iM6574getMaxHeightimpl = Constraints.m6574getMaxHeightimpl(j);
        MutableIntObjectMap mutableIntObjectMapMutableIntObjectMapOf = IntObjectMapKt.mutableIntObjectMapOf();
        ArrayList arrayList = new ArrayList();
        int iCeil = (int) Math.ceil(measureScope2.mo362toPx0680j_4(f));
        int iCeil2 = (int) Math.ceil(measureScope2.mo362toPx0680j_4(f2));
        long jM637constructorimpl = OrientationIndependentConstraints.m637constructorimpl(0, iM6575getMaxWidthimpl, 0, iM6574getMaxHeightimpl);
        long jM652toBoxConstraintsOenEA2s = OrientationIndependentConstraints.m652toBoxConstraintsOenEA2s(OrientationIndependentConstraints.m640copyyUG9Ft0(jM637constructorimpl, (10 & 1) != 0 ? Constraints.m6577getMinWidthimpl(jM637constructorimpl) : 0, (10 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(jM637constructorimpl) : 0, (10 & 4) != 0 ? Constraints.m6576getMinHeightimpl(jM637constructorimpl) : 0, (10 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(jM637constructorimpl) : 0), flowLineMeasurePolicy.isHorizontal() ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (it instanceof ContextualFlowItemIterator) {
            i3 = iM6575getMaxWidthimpl;
            i4 = iM6574getMaxHeightimpl;
            flowLineInfo = new FlowLineInfo(0, 0, measureScope2.mo359toDpu2uoSUM(i3), measureScope2.mo359toDpu2uoSUM(i4), null);
        } else {
            i3 = iM6575getMaxWidthimpl;
            i4 = iM6574getMaxHeightimpl;
            flowLineInfo = null;
        }
        FlowLineInfo flowLineInfo2 = flowLineInfo;
        Measurable measurableSafeNext = !it.hasNext() ? null : safeNext(it, flowLineInfo2);
        if (measurableSafeNext != null) {
            objectRef = objectRef2;
            measurable = measurableSafeNext;
            intIntPairM13boximpl = IntIntPair.m13boximpl(m596measureAndCacherqJ1uqs(measurable, flowLineMeasurePolicy, jM652toBoxConstraintsOenEA2s, new Function1<Placeable, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$nextSize$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Placeable placeable) {
                    invoke2(placeable);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Placeable placeable) {
                    objectRef.element = placeable;
                }
            }));
        } else {
            objectRef = objectRef2;
            measurable = measurableSafeNext;
            intIntPairM13boximpl = null;
        }
        IntIntPair intIntPair = intIntPairM13boximpl;
        Integer numValueOf = intIntPair != null ? Integer.valueOf(IntIntPair.m20getFirstimpl(intIntPair.getPackedValue())) : null;
        Integer numValueOf2 = intIntPair != null ? Integer.valueOf(IntIntPair.m21getSecondimpl(intIntPair.getPackedValue())) : null;
        int i10 = 0;
        Integer num = numValueOf;
        Measurable measurable2 = measurable;
        MutableIntList mutableIntList3 = new MutableIntList(0, 1, null);
        MutableIntList mutableIntList4 = new MutableIntList(0, 1, null);
        FlowLayoutBuildingBlocks flowLayoutBuildingBlocks = new FlowLayoutBuildingBlocks(i, flowLayoutOverflowState, j, i2, iCeil, iCeil2, null);
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo = null;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfoM593getWrapInfoOpUlnko = flowLayoutBuildingBlocks.m593getWrapInfoOpUlnko(it.hasNext(), 0, IntIntPair.m16constructorimpl(i3, i4), intIntPair, 0, 0, 0, false, false);
        if (wrapInfoM593getWrapInfoOpUlnko.getIsLastItemInContainer()) {
            i5 = i3;
            wrapEllipsisInfo = flowLayoutBuildingBlocks.getWrapEllipsisInfo(wrapInfoM593getWrapInfoOpUlnko, intIntPair != null, -1, 0, i5, 0);
        } else {
            i5 = i3;
        }
        int iMin = iM6577getMinWidthimpl;
        int i11 = 0;
        int i12 = 0;
        Measurable measurableSafeNext2 = measurable2;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo2 = wrapEllipsisInfo;
        int i13 = 0;
        int i14 = 0;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfo = wrapInfoM593getWrapInfoOpUlnko;
        int i15 = i4;
        int i16 = 0;
        while (!wrapInfo.getIsLastItemInContainer() && measurableSafeNext2 != null) {
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            Intrinsics.checkNotNull(numValueOf2);
            MutableIntList mutableIntList5 = mutableIntList4;
            int i17 = iM6575getMaxWidthimpl;
            int i18 = i14 + iIntValue;
            int iMax = Math.max(i13, numValueOf2.intValue());
            int i19 = i5 - iIntValue;
            flowLayoutOverflowState.setItemShown$foundation_layout_release(i16 + 1);
            arrayList.add(measurableSafeNext2);
            mutableIntObjectMapMutableIntObjectMapOf.set(i16, objectRef.element);
            int i20 = (i16 + 1) - i10;
            boolean z = i20 < i;
            if (flowLineInfo2 != null) {
                flowLineInfo2.m606update4j6BHR0$foundation_layout_release(z ? i12 : i12 + 1, z ? i20 : 0, measureScope2.mo359toDpu2uoSUM(z ? RangesKt.coerceAtLeast(i19 - iCeil, 0) : i17), measureScope2.mo359toDpu2uoSUM(z ? i15 : RangesKt.coerceAtLeast((i15 - iMax) - iCeil2, 0)));
            } else {
                mutableIntObjectMapMutableIntObjectMapOf = mutableIntObjectMapMutableIntObjectMapOf;
                i20 = i20;
            }
            measurableSafeNext2 = !it.hasNext() ? null : safeNext(it, flowLineInfo2);
            objectRef.element = null;
            if (measurableSafeNext2 == null) {
                intIntPairM13boximpl2 = null;
            } else {
                intIntPairM13boximpl2 = IntIntPair.m13boximpl(m596measureAndCacherqJ1uqs(measurableSafeNext2, flowLineMeasurePolicy, jM652toBoxConstraintsOenEA2s, new Function1<Placeable, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Placeable placeable) {
                        invoke2(placeable);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Placeable placeable) {
                        objectRef.element = placeable;
                    }
                }));
            }
            IntIntPair intIntPair2 = intIntPairM13boximpl2;
            Integer numValueOf3 = intIntPair2 != null ? Integer.valueOf(IntIntPair.m20getFirstimpl(intIntPair2.getPackedValue()) + iCeil) : null;
            numValueOf2 = intIntPair2 != null ? Integer.valueOf(IntIntPair.m21getSecondimpl(intIntPair2.getPackedValue())) : null;
            boolean zHasNext = it.hasNext();
            long jM16constructorimpl = IntIntPair.m16constructorimpl(i19, i15);
            if (intIntPair2 == null) {
                intIntPairM13boximpl3 = null;
            } else {
                Intrinsics.checkNotNull(numValueOf3);
                int iIntValue2 = numValueOf3.intValue();
                Intrinsics.checkNotNull(numValueOf2);
                intIntPairM13boximpl3 = IntIntPair.m13boximpl(IntIntPair.m16constructorimpl(iIntValue2, numValueOf2.intValue()));
            }
            FlowLayoutBuildingBlocks.WrapInfo wrapInfoM593getWrapInfoOpUlnko2 = flowLayoutBuildingBlocks.m593getWrapInfoOpUlnko(zHasNext, i20, jM16constructorimpl, intIntPairM13boximpl3, i12, i11, iMax, false, false);
            if (!wrapInfoM593getWrapInfoOpUlnko2.getIsLastItemInLine()) {
                i5 = i19;
                mutableIntList = mutableIntList3;
                Integer num2 = numValueOf3;
                mutableIntList2 = mutableIntList5;
                num = num2;
                i13 = iMax;
                i14 = i18;
            } else {
                iMin = Math.min(Math.max(iMin, i18), i17);
                int i21 = i11 + iMax;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo3 = flowLayoutBuildingBlocks.getWrapEllipsisInfo(wrapInfoM593getWrapInfoOpUlnko2, intIntPair2 != null, i12, i21, i19, (i16 + 1) - i10);
                Integer num3 = numValueOf3;
                mutableIntList2 = mutableIntList5;
                mutableIntList2.add(iMax);
                int i22 = (iM6574getMaxHeightimpl - i21) - iCeil2;
                int i23 = i16 + 1;
                i17 = i17;
                mutableIntList = mutableIntList3;
                mutableIntList.add(i16 + 1);
                Integer numValueOf4 = num3 != null ? Integer.valueOf(num3.intValue() - iCeil) : null;
                i12++;
                i14 = 0;
                i10 = i23;
                i5 = i17;
                i15 = i22;
                num = numValueOf4;
                i11 = i21 + iCeil2;
                wrapEllipsisInfo2 = wrapEllipsisInfo3;
                i13 = 0;
            }
            i16++;
            mutableIntList4 = mutableIntList2;
            mutableIntList3 = mutableIntList;
            iM6575getMaxWidthimpl = i17;
            wrapInfo = wrapInfoM593getWrapInfoOpUlnko2;
            mutableIntObjectMapMutableIntObjectMapOf = mutableIntObjectMapMutableIntObjectMapOf;
        }
        MutableIntObjectMap mutableIntObjectMap2 = mutableIntObjectMapMutableIntObjectMapOf;
        MutableIntList mutableIntList6 = mutableIntList4;
        MutableIntList mutableIntList7 = mutableIntList3;
        if (wrapEllipsisInfo2 != null) {
            FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo4 = wrapEllipsisInfo2;
            arrayList.add(wrapEllipsisInfo4.getEllipsis());
            mutableIntObjectMap = mutableIntObjectMap2;
            mutableIntObjectMap.set(arrayList.size() - 1, wrapEllipsisInfo4.getPlaceable());
            int i24 = mutableIntList7._size - 1;
            if (wrapEllipsisInfo4.getPlaceEllipsisOnLastContentLine()) {
                int size = mutableIntList7.getSize() - 1;
                mutableIntList6.set(i24, Math.max(mutableIntList6.get(i24), IntIntPair.m21getSecondimpl(wrapEllipsisInfo4.getEllipsisSize())));
                mutableIntList7.set(size, mutableIntList7.last() + 1);
            } else {
                mutableIntList6.add(IntIntPair.m21getSecondimpl(wrapEllipsisInfo4.getEllipsisSize()));
                mutableIntList7.add(mutableIntList7.last() + 1);
            }
        } else {
            iMin = iMin;
            mutableIntObjectMap = mutableIntObjectMap2;
        }
        int size2 = arrayList.size();
        ?? r8 = new Placeable[size2];
        for (int i25 = 0; i25 < size2; i25++) {
            r8[i25] = mutableIntObjectMap.get(i25);
        }
        int size3 = mutableIntList7.getSize();
        int[] iArr = new int[size3];
        for (int i26 = 0; i26 < size3; i26++) {
            iArr[i26] = 0;
        }
        int size4 = mutableIntList7.getSize();
        int[] iArr2 = new int[size4];
        for (int i27 = 0; i27 < size4; i27++) {
            iArr2[i27] = 0;
        }
        int i28 = 0;
        MutableIntList mutableIntList8 = mutableIntList7;
        int[] iArr3 = mutableIntList8.content;
        int i29 = mutableIntList8._size;
        int i30 = 0;
        int i31 = 0;
        int iMax2 = iMin;
        ?? r9 = r8;
        while (i30 < i29) {
            long j2 = jM652toBoxConstraintsOenEA2s;
            int i32 = iArr3[i30];
            int i33 = i30;
            int[] iArr4 = iArr;
            MutableIntList mutableIntList9 = mutableIntList6;
            int i34 = i13;
            int i35 = i15;
            MutableIntList mutableIntList10 = mutableIntList8;
            int i36 = iCeil;
            MutableIntObjectMap mutableIntObjectMap3 = mutableIntObjectMap;
            MeasureResult measureResultMeasure = RowColumnMeasurePolicyKt.measure(flowLineMeasurePolicy, iMax2, Constraints.m6576getMinHeightimpl(jM637constructorimpl), Constraints.m6575getMaxWidthimpl(jM637constructorimpl), mutableIntList6.get(i33), i36, measureScope2, arrayList, r9, i28, i32, iArr4, i33);
            ?? r11 = r9;
            i28 = i32;
            ArrayList arrayList2 = arrayList;
            if (flowLineMeasurePolicy.isHorizontal()) {
                i8 = measureResultMeasure.getWidth();
                i9 = measureResultMeasure.getHeight();
            } else {
                i8 = measureResultMeasure.getHeight();
                i9 = measureResultMeasure.getWidth();
            }
            iArr2[i33] = i9;
            i31 += i9;
            iMax2 = Math.max(iMax2, i8);
            mutableVector.add(measureResultMeasure);
            i30++;
            iArr = iArr4;
            arrayList = arrayList2;
            r9 = r11;
            i13 = i34;
            mutableIntList8 = mutableIntList10;
            mutableIntList6 = mutableIntList9;
            i15 = i35;
            mutableIntObjectMap = mutableIntObjectMap3;
            measureScope2 = measureScope;
            iCeil = i36;
            jM652toBoxConstraintsOenEA2s = j2;
        }
        int[] iArr5 = iArr;
        if (!mutableVector.isEmpty()) {
            i6 = iMax2;
            i7 = i31;
        } else {
            i6 = 0;
            i7 = 0;
        }
        return m597placeHelperBmaY500(measureScope, j, i6, i7, iArr2, mutableVector, flowLineMeasurePolicy, iArr5);
    }

    private static final Measurable safeNext(Iterator<? extends Measurable> it, FlowLineInfo info) {
        Measurable next;
        try {
            if (it instanceof ContextualFlowItemIterator) {
                Intrinsics.checkNotNull(info);
                next = ((ContextualFlowItemIterator) it).getNext$foundation_layout_release(info);
            } else {
                next = it.next();
            }
            return next;
        } catch (ArrayIndexOutOfBoundsException e) {
            return null;
        }
    }

    public static final int mainAxisMin(IntrinsicMeasurable $this$mainAxisMin, boolean isHorizontal, int crossAxisSize) {
        if (isHorizontal) {
            return $this$mainAxisMin.minIntrinsicWidth(crossAxisSize);
        }
        return $this$mainAxisMin.minIntrinsicHeight(crossAxisSize);
    }

    public static final int crossAxisMin(IntrinsicMeasurable $this$crossAxisMin, boolean isHorizontal, int mainAxisSize) {
        if (isHorizontal) {
            return $this$crossAxisMin.minIntrinsicHeight(mainAxisSize);
        }
        return $this$crossAxisMin.minIntrinsicWidth(mainAxisSize);
    }

    public static final CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_TOP() {
        return CROSS_AXIS_ALIGNMENT_TOP;
    }

    public static final CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_START() {
        return CROSS_AXIS_ALIGNMENT_START;
    }

    /* JADX INFO: renamed from: measureAndCache-rqJ1uqs, reason: not valid java name */
    public static final long m596measureAndCacherqJ1uqs(Measurable $this$measureAndCache_u2drqJ1uqs, FlowLineMeasurePolicy measurePolicy, long constraints, Function1<? super Placeable, Unit> function1) {
        FlowLayoutData flowLayoutData;
        if (RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData($this$measureAndCache_u2drqJ1uqs)) == 0.0f) {
            RowColumnParentData rowColumnParentData = RowColumnImplKt.getRowColumnParentData($this$measureAndCache_u2drqJ1uqs);
            if (((rowColumnParentData == null || (flowLayoutData = rowColumnParentData.getFlowLayoutData()) == null) ? null : Float.valueOf(flowLayoutData.getFillCrossAxisFraction())) == null) {
                Placeable placeable = $this$measureAndCache_u2drqJ1uqs.mo5487measureBRTryo0(constraints);
                function1.invoke(placeable);
                int mainAxis = measurePolicy.mainAxisSize(placeable);
                int crossAxis = measurePolicy.crossAxisSize(placeable);
                return IntIntPair.m16constructorimpl(mainAxis, crossAxis);
            }
        }
        int mainAxis2 = mainAxisMin($this$measureAndCache_u2drqJ1uqs, measurePolicy.isHorizontal(), Integer.MAX_VALUE);
        int crossAxis2 = crossAxisMin($this$measureAndCache_u2drqJ1uqs, measurePolicy.isHorizontal(), mainAxis2);
        return IntIntPair.m16constructorimpl(mainAxis2, crossAxis2);
    }

    /* JADX INFO: renamed from: placeHelper-BmaY500, reason: not valid java name */
    public static final MeasureResult m597placeHelperBmaY500(MeasureScope $this$placeHelper_u2dBmaY500, long constraints, int mainAxisTotalSize, int crossAxisTotalSize, int[] crossAxisSizes, final MutableVector<MeasureResult> mutableVector, FlowLineMeasurePolicy measureHelper, int[] outPosition) {
        int totalCrossAxisSize;
        int layoutWidth;
        int layoutHeight;
        boolean isHorizontal = measureHelper.isHorizontal();
        Arrangement.Vertical verticalArrangement = measureHelper.getVerticalArrangement();
        Arrangement.Horizontal horizontalArrangement = measureHelper.getHorizontalArrangement();
        if (isHorizontal) {
            if (verticalArrangement == null) {
                throw new IllegalArgumentException("null verticalArrangement".toString());
            }
            int totalCrossAxisSpacing = $this$placeHelper_u2dBmaY500.mo356roundToPx0680j_4(verticalArrangement.getSpacing()) * (mutableVector.getSize() - 1);
            int totalCrossAxisSize2 = RangesKt.coerceIn(crossAxisTotalSize + totalCrossAxisSpacing, Constraints.m6576getMinHeightimpl(constraints), Constraints.m6574getMaxHeightimpl(constraints));
            verticalArrangement.arrange($this$placeHelper_u2dBmaY500, totalCrossAxisSize2, crossAxisSizes, outPosition);
            totalCrossAxisSize = totalCrossAxisSize2;
        } else {
            if (horizontalArrangement == null) {
                throw new IllegalArgumentException("null horizontalArrangement".toString());
            }
            int totalCrossAxisSpacing2 = $this$placeHelper_u2dBmaY500.mo356roundToPx0680j_4(horizontalArrangement.getSpacing()) * (mutableVector.getSize() - 1);
            totalCrossAxisSize = RangesKt.coerceIn(crossAxisTotalSize + totalCrossAxisSpacing2, Constraints.m6576getMinHeightimpl(constraints), Constraints.m6574getMaxHeightimpl(constraints));
            horizontalArrangement.arrange($this$placeHelper_u2dBmaY500, totalCrossAxisSize, crossAxisSizes, $this$placeHelper_u2dBmaY500.getLayoutDirection(), outPosition);
        }
        int finalMainAxisTotalSize = RangesKt.coerceIn(mainAxisTotalSize, Constraints.m6577getMinWidthimpl(constraints), Constraints.m6575getMaxWidthimpl(constraints));
        if (isHorizontal) {
            layoutWidth = finalMainAxisTotalSize;
            layoutHeight = totalCrossAxisSize;
        } else {
            layoutWidth = totalCrossAxisSize;
            layoutHeight = finalMainAxisTotalSize;
        }
        return MeasureScope.layout$default($this$placeHelper_u2dBmaY500, layoutWidth, layoutHeight, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$placeHelper$5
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
                MutableVector<MeasureResult> mutableVector2 = mutableVector;
                int size$iv = mutableVector2.getSize();
                if (size$iv <= 0) {
                    return;
                }
                int i$iv = 0;
                Object[] content$iv = mutableVector2.getContent();
                do {
                    MeasureResult measureResult = (MeasureResult) content$iv[i$iv];
                    measureResult.placeChildren();
                    i$iv++;
                } while (i$iv < size$iv);
            }
        }, 4, null);
    }
}
