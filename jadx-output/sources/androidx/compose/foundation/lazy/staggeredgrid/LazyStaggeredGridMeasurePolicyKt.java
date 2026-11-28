package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyStaggeredGridMeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u007f\u0010\u0000\u001a\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\u0002\b\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\u001c\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002¢\u0006\u0002\u0010\u001f\u001a)\u0010 \u001a\u00020\u0012*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002¢\u0006\u0002\u0010\u001f\u001a!\u0010!\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0002¢\u0006\u0002\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"rememberStaggeredGridMeasurePolicy", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "Lkotlin/ExtensionFunctionType;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "mainAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisSpacing", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "slots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "rememberStaggeredGridMeasurePolicy-qKj4JfE", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;FFLkotlinx/coroutines/CoroutineScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "afterPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/ui/unit/LayoutDirection;)F", "beforePadding", "startPadding", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/unit/LayoutDirection;)F", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridMeasurePolicyKt {

    /* JADX INFO: compiled from: LazyStaggeredGridMeasurePolicy.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Orientation.values().length];
            try {
                iArr[Orientation.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Orientation.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040 A[PHI: r8
  0x0040: PHI (r8v3 kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider>) = 
  (r8v1 kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider>)
  (r8v4 kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider>)
 binds: [B:12:0x003e, B:8:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b A[PHI: r9
  0x005b: PHI (r9v3 androidx.compose.foundation.layout.PaddingValues) = (r9v1 androidx.compose.foundation.layout.PaddingValues), (r9v4 androidx.compose.foundation.layout.PaddingValues) binds: [B:22:0x0059, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x0070  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076 A[PHI: r10
  0x0076: PHI (r10v3 boolean) = (r10v1 boolean), (r10v4 boolean) binds: [B:32:0x0074, B:28:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[PHI: r3
  0x0093: PHI (r3v26 androidx.compose.foundation.gestures.Orientation) = (r3v22 androidx.compose.foundation.gestures.Orientation), (r3v27 androidx.compose.foundation.gestures.Orientation) binds: [B:42:0x0091, B:38:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:67:0x00da  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8 A[PHI: r11
  0x00e8: PHI (r11v18 androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider) = 
  (r11v15 androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider)
  (r11v19 androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider)
 binds: [B:72:0x00e6, B:68:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:80:0x0109  */
    /* JADX WARN: Code duplicated, block: B:83:0x012c  */
    /* JADX INFO: renamed from: rememberStaggeredGridMeasurePolicy-qKj4JfE, reason: not valid java name */
    public static final Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> m882rememberStaggeredGridMeasurePolicyqKj4JfE(final LazyStaggeredGridState state, Function0<? extends LazyStaggeredGridItemProvider> function0, PaddingValues contentPadding, boolean reverseLayout, Orientation orientation, final float mainAxisSpacing, float crossAxisSpacing, final CoroutineScope coroutineScope, LazyGridStaggeredGridSlotsProvider slots, final GraphicsContext graphicsContext, Composer $composer, int $changed) {
        final Function0<? extends LazyStaggeredGridItemProvider> function1;
        boolean z;
        final PaddingValues paddingValues;
        boolean z2;
        final boolean z3;
        boolean z4;
        Orientation orientation2;
        boolean z5;
        boolean z6;
        boolean z7;
        LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider;
        boolean invalid$iv;
        Object value$iv;
        ComposerKt.sourceInformationMarkerStart($composer, 1630140849, "C(rememberStaggeredGridMeasurePolicy)P(9,4!1,7,6,5:c#ui.unit.Dp,2:c#ui.unit.Dp!1,8)50@2173L2923:LazyStaggeredGridMeasurePolicy.kt#fzvcnm");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1630140849, $changed, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberStaggeredGridMeasurePolicy (LazyStaggeredGridMeasurePolicy.kt:50)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, -1650675918, "CC(remember):LazyStaggeredGridMeasurePolicy.kt#9igjgp");
        boolean zChanged = $composer.changed(state);
        if ((($changed & 112) ^ 48) <= 32) {
            function1 = function0;
        } else {
            function1 = function0;
            if ($composer.changed(function1)) {
                z = true;
            }
            boolean z8 = zChanged | z;
            if ((($changed & 896) ^ 384) > 256) {
                paddingValues = contentPadding;
            } else {
                paddingValues = contentPadding;
                if (!$composer.changed(paddingValues)) {
                    z2 = true;
                }
                boolean z9 = z8 | z2;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    z3 = reverseLayout;
                } else {
                    z3 = reverseLayout;
                    if (!$composer.changed(z3)) {
                        z4 = true;
                    }
                    boolean z10 = z9 | z4;
                    if (((57344 & $changed) ^ 24576) > 16384) {
                        orientation2 = orientation;
                    } else {
                        orientation2 = orientation;
                        if (!$composer.changed(orientation2)) {
                            z5 = true;
                        }
                        boolean z11 = z10 | z5;
                        if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072 && $composer.changed(mainAxisSpacing)) {
                            z6 = true;
                        } else if ((196608 & $changed) == 131072) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        boolean z12 = z11 | z6;
                        if (((3670016 & $changed) ^ 1572864) <= 1048576 && $composer.changed(crossAxisSpacing)) {
                            z7 = true;
                        } else if (($changed & 1572864) == 1048576) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        boolean z13 = z12 | z7;
                        if (((234881024 & $changed) ^ 100663296) > 67108864) {
                            lazyGridStaggeredGridSlotsProvider = slots;
                        } else {
                            lazyGridStaggeredGridSlotsProvider = slots;
                            if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                            }
                            invalid$iv = z13 | z | $composer.changed(graphicsContext);
                            value$iv = $composer.rememberedValue();
                            if (!invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                final Orientation orientation3 = orientation2;
                                final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider2 = lazyGridStaggeredGridSlotsProvider;
                                value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                        return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                                    }

                                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                    public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                        ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                        CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation3);
                                        LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider2.mo864invoke0kLqBqw($this$null, constraints);
                                        boolean isVertical = orientation3 == Orientation.Vertical;
                                        LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                        int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation3, z3, $this$null.getLayoutDirection()));
                                        int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation3, z3, $this$null.getLayoutDirection()));
                                        int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation3, $this$null.getLayoutDirection()));
                                        int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                        int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                        long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                        float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                        float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                        int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                        float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                        float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                        int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                        LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                        return measureResult;
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            }
                            Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function2 = (Function2) value$iv;
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            return function2;
                        }
                        boolean z14 = (100663296 & $changed) == 67108864;
                        invalid$iv = z13 | z14 | $composer.changed(graphicsContext);
                        value$iv = $composer.rememberedValue();
                        if (!invalid$iv) {
                            final Orientation orientation4 = orientation2;
                            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider3 = lazyGridStaggeredGridSlotsProvider;
                            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation4);
                                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider3.mo864invoke0kLqBqw($this$null, constraints);
                                    boolean isVertical = orientation4 == Orientation.Vertical;
                                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation4, z3, $this$null.getLayoutDirection()));
                                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation4, z3, $this$null.getLayoutDirection()));
                                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation4, $this$null.getLayoutDirection()));
                                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                    return measureResult;
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            final Orientation orientation5 = orientation2;
                            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider4 = lazyGridStaggeredGridSlotsProvider;
                            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation5);
                                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider4.mo864invoke0kLqBqw($this$null, constraints);
                                    boolean isVertical = orientation5 == Orientation.Vertical;
                                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation5, z3, $this$null.getLayoutDirection()));
                                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation5, z3, $this$null.getLayoutDirection()));
                                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation5, $this$null.getLayoutDirection()));
                                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                    return measureResult;
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function3 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function3;
                    }
                    if (($changed & 24576) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z15 = z10 | z5;
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                    }
                    if ((196608 & $changed) == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z16 = z15 | z6;
                    if (((3670016 & $changed) ^ 1572864) <= 1048576) {
                    }
                    if (($changed & 1572864) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z17 = z16 | z7;
                    if (((234881024 & $changed) ^ 100663296) > 67108864) {
                        lazyGridStaggeredGridSlotsProvider = slots;
                    } else {
                        lazyGridStaggeredGridSlotsProvider = slots;
                        if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                        }
                        invalid$iv = z17 | z14 | $composer.changed(graphicsContext);
                        value$iv = $composer.rememberedValue();
                        if (!invalid$iv) {
                            final Orientation orientation6 = orientation2;
                            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider5 = lazyGridStaggeredGridSlotsProvider;
                            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation6);
                                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider5.mo864invoke0kLqBqw($this$null, constraints);
                                    boolean isVertical = orientation6 == Orientation.Vertical;
                                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation6, z3, $this$null.getLayoutDirection()));
                                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation6, z3, $this$null.getLayoutDirection()));
                                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation6, $this$null.getLayoutDirection()));
                                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                    return measureResult;
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            final Orientation orientation7 = orientation2;
                            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider6 = lazyGridStaggeredGridSlotsProvider;
                            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation7);
                                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider6.mo864invoke0kLqBqw($this$null, constraints);
                                    boolean isVertical = orientation7 == Orientation.Vertical;
                                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation7, z3, $this$null.getLayoutDirection()));
                                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation7, z3, $this$null.getLayoutDirection()));
                                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation7, $this$null.getLayoutDirection()));
                                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                    return measureResult;
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function4 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function4;
                    }
                    if ((100663296 & $changed) == 67108864) {
                    }
                    invalid$iv = z17 | z14 | $composer.changed(graphicsContext);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                        final Orientation orientation8 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider7 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation8);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider7.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation8 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation8, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation8, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation8, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        final Orientation orientation9 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider8 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation9);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider8.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation9 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation9, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation9, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation9, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function5 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function5;
                }
                if (($changed & 3072) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z18 = z9 | z4;
                if (((57344 & $changed) ^ 24576) > 16384) {
                    orientation2 = orientation;
                } else {
                    orientation2 = orientation;
                    if (!$composer.changed(orientation2)) {
                        z5 = true;
                    }
                    boolean z19 = z18 | z5;
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                    }
                    if ((196608 & $changed) == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z110 = z19 | z6;
                    if (((3670016 & $changed) ^ 1572864) <= 1048576) {
                    }
                    if (($changed & 1572864) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z111 = z110 | z7;
                    if (((234881024 & $changed) ^ 100663296) > 67108864) {
                        lazyGridStaggeredGridSlotsProvider = slots;
                    } else {
                        lazyGridStaggeredGridSlotsProvider = slots;
                        if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                        }
                        invalid$iv = z111 | z14 | $composer.changed(graphicsContext);
                        value$iv = $composer.rememberedValue();
                        if (!invalid$iv) {
                            final Orientation orientation10 = orientation2;
                            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider9 = lazyGridStaggeredGridSlotsProvider;
                            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation10);
                                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider9.mo864invoke0kLqBqw($this$null, constraints);
                                    boolean isVertical = orientation10 == Orientation.Vertical;
                                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation10, z3, $this$null.getLayoutDirection()));
                                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation10, z3, $this$null.getLayoutDirection()));
                                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation10, $this$null.getLayoutDirection()));
                                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                    return measureResult;
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            final Orientation orientation11 = orientation2;
                            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider10 = lazyGridStaggeredGridSlotsProvider;
                            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation11);
                                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider10.mo864invoke0kLqBqw($this$null, constraints);
                                    boolean isVertical = orientation11 == Orientation.Vertical;
                                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation11, z3, $this$null.getLayoutDirection()));
                                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation11, z3, $this$null.getLayoutDirection()));
                                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation11, $this$null.getLayoutDirection()));
                                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                    return measureResult;
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function6 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function6;
                    }
                    if ((100663296 & $changed) == 67108864) {
                    }
                    invalid$iv = z111 | z14 | $composer.changed(graphicsContext);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                        final Orientation orientation12 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider11 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation12);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider11.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation12 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation12, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation12, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation12, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        final Orientation orientation13 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider12 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation13);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider12.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation13 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation13, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation13, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation13, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function7 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function7;
                }
                if (($changed & 24576) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z112 = z18 | z5;
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                }
                if ((196608 & $changed) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z113 = z112 | z6;
                if (((3670016 & $changed) ^ 1572864) <= 1048576) {
                }
                if (($changed & 1572864) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z114 = z113 | z7;
                if (((234881024 & $changed) ^ 100663296) > 67108864) {
                    lazyGridStaggeredGridSlotsProvider = slots;
                } else {
                    lazyGridStaggeredGridSlotsProvider = slots;
                    if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                    }
                    invalid$iv = z114 | z14 | $composer.changed(graphicsContext);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                        final Orientation orientation14 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider13 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation14);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider13.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation14 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation14, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation14, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation14, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        final Orientation orientation15 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider14 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation15);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider14.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation15 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation15, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation15, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation15, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function8 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function8;
                }
                if ((100663296 & $changed) == 67108864) {
                }
                invalid$iv = z114 | z14 | $composer.changed(graphicsContext);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                    final Orientation orientation16 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider15 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation16);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider15.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation16 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation16, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation16, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation16, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final Orientation orientation17 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider16 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation17);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider16.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation17 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation17, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation17, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation17, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function9 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function9;
            }
            if (($changed & 384) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z20 = z8 | z2;
            if ((($changed & 7168) ^ 3072) > 2048) {
                z3 = reverseLayout;
            } else {
                z3 = reverseLayout;
                if (!$composer.changed(z3)) {
                    z4 = true;
                }
                boolean z115 = z20 | z4;
                if (((57344 & $changed) ^ 24576) > 16384) {
                    orientation2 = orientation;
                } else {
                    orientation2 = orientation;
                    if (!$composer.changed(orientation2)) {
                        z5 = true;
                    }
                    boolean z116 = z115 | z5;
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                    }
                    if ((196608 & $changed) == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z117 = z116 | z6;
                    if (((3670016 & $changed) ^ 1572864) <= 1048576) {
                    }
                    if (($changed & 1572864) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z118 = z117 | z7;
                    if (((234881024 & $changed) ^ 100663296) > 67108864) {
                        lazyGridStaggeredGridSlotsProvider = slots;
                    } else {
                        lazyGridStaggeredGridSlotsProvider = slots;
                        if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                        }
                        invalid$iv = z118 | z14 | $composer.changed(graphicsContext);
                        value$iv = $composer.rememberedValue();
                        if (!invalid$iv) {
                            final Orientation orientation18 = orientation2;
                            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider17 = lazyGridStaggeredGridSlotsProvider;
                            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation18);
                                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider17.mo864invoke0kLqBqw($this$null, constraints);
                                    boolean isVertical = orientation18 == Orientation.Vertical;
                                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation18, z3, $this$null.getLayoutDirection()));
                                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation18, z3, $this$null.getLayoutDirection()));
                                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation18, $this$null.getLayoutDirection()));
                                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                    return measureResult;
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            final Orientation orientation19 = orientation2;
                            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider18 = lazyGridStaggeredGridSlotsProvider;
                            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation19);
                                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider18.mo864invoke0kLqBqw($this$null, constraints);
                                    boolean isVertical = orientation19 == Orientation.Vertical;
                                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation19, z3, $this$null.getLayoutDirection()));
                                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation19, z3, $this$null.getLayoutDirection()));
                                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation19, $this$null.getLayoutDirection()));
                                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                    return measureResult;
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function10 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function10;
                    }
                    if ((100663296 & $changed) == 67108864) {
                    }
                    invalid$iv = z118 | z14 | $composer.changed(graphicsContext);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                        final Orientation orientation110 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider19 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation110);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider19.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation110 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation110, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation110, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation110, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        final Orientation orientation111 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider110 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation111);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider110.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation111 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation111, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation111, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation111, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function11 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function11;
                }
                if (($changed & 24576) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z119 = z115 | z5;
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                }
                if ((196608 & $changed) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z1110 = z119 | z6;
                if (((3670016 & $changed) ^ 1572864) <= 1048576) {
                }
                if (($changed & 1572864) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z1111 = z1110 | z7;
                if (((234881024 & $changed) ^ 100663296) > 67108864) {
                    lazyGridStaggeredGridSlotsProvider = slots;
                } else {
                    lazyGridStaggeredGridSlotsProvider = slots;
                    if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                    }
                    invalid$iv = z1111 | z14 | $composer.changed(graphicsContext);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                        final Orientation orientation112 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider111 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation112);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider111.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation112 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation112, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation112, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation112, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        final Orientation orientation113 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider112 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation113);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider112.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation113 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation113, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation113, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation113, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function12 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function12;
                }
                if ((100663296 & $changed) == 67108864) {
                }
                invalid$iv = z1111 | z14 | $composer.changed(graphicsContext);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                    final Orientation orientation114 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider113 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation114);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider113.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation114 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation114, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation114, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation114, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final Orientation orientation115 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider114 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation115);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider114.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation115 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation115, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation115, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation115, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function13 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function13;
            }
            if (($changed & 3072) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z1112 = z20 | z4;
            if (((57344 & $changed) ^ 24576) > 16384) {
                orientation2 = orientation;
            } else {
                orientation2 = orientation;
                if (!$composer.changed(orientation2)) {
                    z5 = true;
                }
                boolean z1113 = z1112 | z5;
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                }
                if ((196608 & $changed) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z1114 = z1113 | z6;
                if (((3670016 & $changed) ^ 1572864) <= 1048576) {
                }
                if (($changed & 1572864) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z1115 = z1114 | z7;
                if (((234881024 & $changed) ^ 100663296) > 67108864) {
                    lazyGridStaggeredGridSlotsProvider = slots;
                } else {
                    lazyGridStaggeredGridSlotsProvider = slots;
                    if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                    }
                    invalid$iv = z1115 | z14 | $composer.changed(graphicsContext);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                        final Orientation orientation116 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider115 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation116);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider115.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation116 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation116, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation116, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation116, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        final Orientation orientation117 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider116 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation117);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider116.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation117 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation117, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation117, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation117, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function14 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function14;
                }
                if ((100663296 & $changed) == 67108864) {
                }
                invalid$iv = z1115 | z14 | $composer.changed(graphicsContext);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                    final Orientation orientation118 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider117 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation118);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider117.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation118 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation118, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation118, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation118, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final Orientation orientation119 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider118 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation119);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider118.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation119 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation119, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation119, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation119, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function15 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function15;
            }
            if (($changed & 24576) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z1116 = z1112 | z5;
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
            }
            if ((196608 & $changed) == 131072) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z1117 = z1116 | z6;
            if (((3670016 & $changed) ^ 1572864) <= 1048576) {
            }
            if (($changed & 1572864) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z1118 = z1117 | z7;
            if (((234881024 & $changed) ^ 100663296) > 67108864) {
                lazyGridStaggeredGridSlotsProvider = slots;
            } else {
                lazyGridStaggeredGridSlotsProvider = slots;
                if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                }
                invalid$iv = z1118 | z14 | $composer.changed(graphicsContext);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                    final Orientation orientation1110 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider119 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1110);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider119.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation1110 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1110, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1110, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1110, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final Orientation orientation1111 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1110 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1111);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1110.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation1111 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1111, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1111, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1111, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function16 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function16;
            }
            if ((100663296 & $changed) == 67108864) {
            }
            invalid$iv = z1118 | z14 | $composer.changed(graphicsContext);
            value$iv = $composer.rememberedValue();
            if (!invalid$iv) {
                final Orientation orientation1112 = orientation2;
                final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1111 = lazyGridStaggeredGridSlotsProvider;
                value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                        return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                        ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                        CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1112);
                        LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1111.mo864invoke0kLqBqw($this$null, constraints);
                        boolean isVertical = orientation1112 == Orientation.Vertical;
                        LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                        int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1112, z3, $this$null.getLayoutDirection()));
                        int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1112, z3, $this$null.getLayoutDirection()));
                        int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1112, $this$null.getLayoutDirection()));
                        int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                        int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                        long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                        float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                        float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                        float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                        int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                        LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                        return measureResult;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                final Orientation orientation1113 = orientation2;
                final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1112 = lazyGridStaggeredGridSlotsProvider;
                value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                        return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                        ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                        CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1113);
                        LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1112.mo864invoke0kLqBqw($this$null, constraints);
                        boolean isVertical = orientation1113 == Orientation.Vertical;
                        LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                        int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1113, z3, $this$null.getLayoutDirection()));
                        int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1113, z3, $this$null.getLayoutDirection()));
                        int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1113, $this$null.getLayoutDirection()));
                        int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                        int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                        long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                        float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                        float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                        float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                        int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                        LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                        return measureResult;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function17 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function17;
        }
        if (($changed & 48) == 32) {
            z = true;
        } else {
            z = false;
        }
        boolean z21 = zChanged | z;
        if ((($changed & 896) ^ 384) > 256) {
            paddingValues = contentPadding;
        } else {
            paddingValues = contentPadding;
            if (!$composer.changed(paddingValues)) {
                z2 = true;
            }
            boolean z22 = z21 | z2;
            if ((($changed & 7168) ^ 3072) > 2048) {
                z3 = reverseLayout;
            } else {
                z3 = reverseLayout;
                if (!$composer.changed(z3)) {
                    z4 = true;
                }
                boolean z1119 = z22 | z4;
                if (((57344 & $changed) ^ 24576) > 16384) {
                    orientation2 = orientation;
                } else {
                    orientation2 = orientation;
                    if (!$composer.changed(orientation2)) {
                        z5 = true;
                    }
                    boolean z11110 = z1119 | z5;
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                    }
                    if ((196608 & $changed) == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z11111 = z11110 | z6;
                    if (((3670016 & $changed) ^ 1572864) <= 1048576) {
                    }
                    if (($changed & 1572864) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z11112 = z11111 | z7;
                    if (((234881024 & $changed) ^ 100663296) > 67108864) {
                        lazyGridStaggeredGridSlotsProvider = slots;
                    } else {
                        lazyGridStaggeredGridSlotsProvider = slots;
                        if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                        }
                        invalid$iv = z11112 | z14 | $composer.changed(graphicsContext);
                        value$iv = $composer.rememberedValue();
                        if (!invalid$iv) {
                            final Orientation orientation1114 = orientation2;
                            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1113 = lazyGridStaggeredGridSlotsProvider;
                            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1114);
                                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1113.mo864invoke0kLqBqw($this$null, constraints);
                                    boolean isVertical = orientation1114 == Orientation.Vertical;
                                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1114, z3, $this$null.getLayoutDirection()));
                                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1114, z3, $this$null.getLayoutDirection()));
                                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1114, $this$null.getLayoutDirection()));
                                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                    return measureResult;
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            final Orientation orientation1115 = orientation2;
                            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1114 = lazyGridStaggeredGridSlotsProvider;
                            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1115);
                                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1114.mo864invoke0kLqBqw($this$null, constraints);
                                    boolean isVertical = orientation1115 == Orientation.Vertical;
                                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1115, z3, $this$null.getLayoutDirection()));
                                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1115, z3, $this$null.getLayoutDirection()));
                                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1115, $this$null.getLayoutDirection()));
                                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                    return measureResult;
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function18 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function18;
                    }
                    if ((100663296 & $changed) == 67108864) {
                    }
                    invalid$iv = z11112 | z14 | $composer.changed(graphicsContext);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                        final Orientation orientation1116 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1115 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1116);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1115.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation1116 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1116, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1116, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1116, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        final Orientation orientation1117 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1116 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1117);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1116.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation1117 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1117, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1117, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1117, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function19 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function19;
                }
                if (($changed & 24576) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z11113 = z1119 | z5;
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                }
                if ((196608 & $changed) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z11114 = z11113 | z6;
                if (((3670016 & $changed) ^ 1572864) <= 1048576) {
                }
                if (($changed & 1572864) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z11115 = z11114 | z7;
                if (((234881024 & $changed) ^ 100663296) > 67108864) {
                    lazyGridStaggeredGridSlotsProvider = slots;
                } else {
                    lazyGridStaggeredGridSlotsProvider = slots;
                    if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                    }
                    invalid$iv = z11115 | z14 | $composer.changed(graphicsContext);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                        final Orientation orientation1118 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1117 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1118);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1117.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation1118 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1118, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1118, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1118, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        final Orientation orientation1119 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1118 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1119);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1118.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation1119 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1119, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1119, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1119, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function110 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function110;
                }
                if ((100663296 & $changed) == 67108864) {
                }
                invalid$iv = z11115 | z14 | $composer.changed(graphicsContext);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                    final Orientation orientation11110 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1119 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation11110);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1119.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation11110 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation11110, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation11110, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation11110, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final Orientation orientation11111 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider11110 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation11111);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider11110.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation11111 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation11111, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation11111, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation11111, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function111 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function111;
            }
            if (($changed & 3072) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z11116 = z22 | z4;
            if (((57344 & $changed) ^ 24576) > 16384) {
                orientation2 = orientation;
            } else {
                orientation2 = orientation;
                if (!$composer.changed(orientation2)) {
                    z5 = true;
                }
                boolean z11117 = z11116 | z5;
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                }
                if ((196608 & $changed) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z11118 = z11117 | z6;
                if (((3670016 & $changed) ^ 1572864) <= 1048576) {
                }
                if (($changed & 1572864) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z11119 = z11118 | z7;
                if (((234881024 & $changed) ^ 100663296) > 67108864) {
                    lazyGridStaggeredGridSlotsProvider = slots;
                } else {
                    lazyGridStaggeredGridSlotsProvider = slots;
                    if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                    }
                    invalid$iv = z11119 | z14 | $composer.changed(graphicsContext);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                        final Orientation orientation11112 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider11111 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation11112);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider11111.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation11112 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation11112, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation11112, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation11112, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        final Orientation orientation11113 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider11112 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation11113);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider11112.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation11113 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation11113, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation11113, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation11113, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function112 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function112;
                }
                if ((100663296 & $changed) == 67108864) {
                }
                invalid$iv = z11119 | z14 | $composer.changed(graphicsContext);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                    final Orientation orientation11114 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider11113 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation11114);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider11113.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation11114 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation11114, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation11114, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation11114, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final Orientation orientation11115 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider11114 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation11115);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider11114.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation11115 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation11115, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation11115, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation11115, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function113 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function113;
            }
            if (($changed & 24576) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z111110 = z11116 | z5;
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
            }
            if ((196608 & $changed) == 131072) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z111111 = z111110 | z6;
            if (((3670016 & $changed) ^ 1572864) <= 1048576) {
            }
            if (($changed & 1572864) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z111112 = z111111 | z7;
            if (((234881024 & $changed) ^ 100663296) > 67108864) {
                lazyGridStaggeredGridSlotsProvider = slots;
            } else {
                lazyGridStaggeredGridSlotsProvider = slots;
                if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                }
                invalid$iv = z111112 | z14 | $composer.changed(graphicsContext);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                    final Orientation orientation11116 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider11115 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation11116);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider11115.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation11116 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation11116, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation11116, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation11116, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final Orientation orientation11117 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider11116 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation11117);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider11116.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation11117 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation11117, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation11117, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation11117, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function114 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function114;
            }
            if ((100663296 & $changed) == 67108864) {
            }
            invalid$iv = z111112 | z14 | $composer.changed(graphicsContext);
            value$iv = $composer.rememberedValue();
            if (!invalid$iv) {
                final Orientation orientation11118 = orientation2;
                final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider11117 = lazyGridStaggeredGridSlotsProvider;
                value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                        return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                        ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                        CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation11118);
                        LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider11117.mo864invoke0kLqBqw($this$null, constraints);
                        boolean isVertical = orientation11118 == Orientation.Vertical;
                        LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                        int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation11118, z3, $this$null.getLayoutDirection()));
                        int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation11118, z3, $this$null.getLayoutDirection()));
                        int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation11118, $this$null.getLayoutDirection()));
                        int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                        int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                        long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                        float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                        float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                        float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                        int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                        LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                        return measureResult;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                final Orientation orientation11119 = orientation2;
                final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider11118 = lazyGridStaggeredGridSlotsProvider;
                value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                        return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                        ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                        CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation11119);
                        LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider11118.mo864invoke0kLqBqw($this$null, constraints);
                        boolean isVertical = orientation11119 == Orientation.Vertical;
                        LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                        int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation11119, z3, $this$null.getLayoutDirection()));
                        int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation11119, z3, $this$null.getLayoutDirection()));
                        int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation11119, $this$null.getLayoutDirection()));
                        int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                        int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                        long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                        float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                        float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                        float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                        int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                        LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                        return measureResult;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function115 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function115;
        }
        if (($changed & 384) == 256) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z23 = z21 | z2;
        if ((($changed & 7168) ^ 3072) > 2048) {
            z3 = reverseLayout;
        } else {
            z3 = reverseLayout;
            if (!$composer.changed(z3)) {
                z4 = true;
            }
            boolean z111113 = z23 | z4;
            if (((57344 & $changed) ^ 24576) > 16384) {
                orientation2 = orientation;
            } else {
                orientation2 = orientation;
                if (!$composer.changed(orientation2)) {
                    z5 = true;
                }
                boolean z111114 = z111113 | z5;
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                }
                if ((196608 & $changed) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z111115 = z111114 | z6;
                if (((3670016 & $changed) ^ 1572864) <= 1048576) {
                }
                if (($changed & 1572864) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z111116 = z111115 | z7;
                if (((234881024 & $changed) ^ 100663296) > 67108864) {
                    lazyGridStaggeredGridSlotsProvider = slots;
                } else {
                    lazyGridStaggeredGridSlotsProvider = slots;
                    if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                    }
                    invalid$iv = z111116 | z14 | $composer.changed(graphicsContext);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                        final Orientation orientation111110 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider11119 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation111110);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider11119.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation111110 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation111110, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation111110, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation111110, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        final Orientation orientation111111 = orientation2;
                        final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider111110 = lazyGridStaggeredGridSlotsProvider;
                        value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                                return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                                ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                                CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation111111);
                                LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider111110.mo864invoke0kLqBqw($this$null, constraints);
                                boolean isVertical = orientation111111 == Orientation.Vertical;
                                LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                                int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation111111, z3, $this$null.getLayoutDirection()));
                                int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation111111, z3, $this$null.getLayoutDirection()));
                                int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation111111, $this$null.getLayoutDirection()));
                                int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                                int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                                long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                                float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                                int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                                PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                                float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                                float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                                int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                                LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                                LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                                return measureResult;
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function116 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function116;
                }
                if ((100663296 & $changed) == 67108864) {
                }
                invalid$iv = z111116 | z14 | $composer.changed(graphicsContext);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                    final Orientation orientation111112 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider111111 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation111112);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider111111.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation111112 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation111112, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation111112, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation111112, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final Orientation orientation111113 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider111112 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation111113);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider111112.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation111113 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation111113, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation111113, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation111113, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function117 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function117;
            }
            if (($changed & 24576) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z111117 = z111113 | z5;
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
            }
            if ((196608 & $changed) == 131072) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z111118 = z111117 | z6;
            if (((3670016 & $changed) ^ 1572864) <= 1048576) {
            }
            if (($changed & 1572864) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z111119 = z111118 | z7;
            if (((234881024 & $changed) ^ 100663296) > 67108864) {
                lazyGridStaggeredGridSlotsProvider = slots;
            } else {
                lazyGridStaggeredGridSlotsProvider = slots;
                if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                }
                invalid$iv = z111119 | z14 | $composer.changed(graphicsContext);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                    final Orientation orientation111114 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider111113 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation111114);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider111113.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation111114 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation111114, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation111114, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation111114, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final Orientation orientation111115 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider111114 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation111115);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider111114.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation111115 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation111115, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation111115, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation111115, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function118 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function118;
            }
            if ((100663296 & $changed) == 67108864) {
            }
            invalid$iv = z111119 | z14 | $composer.changed(graphicsContext);
            value$iv = $composer.rememberedValue();
            if (!invalid$iv) {
                final Orientation orientation111116 = orientation2;
                final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider111115 = lazyGridStaggeredGridSlotsProvider;
                value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                        return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                        ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                        CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation111116);
                        LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider111115.mo864invoke0kLqBqw($this$null, constraints);
                        boolean isVertical = orientation111116 == Orientation.Vertical;
                        LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                        int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation111116, z3, $this$null.getLayoutDirection()));
                        int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation111116, z3, $this$null.getLayoutDirection()));
                        int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation111116, $this$null.getLayoutDirection()));
                        int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                        int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                        long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                        float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                        float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                        float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                        int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                        LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                        return measureResult;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                final Orientation orientation111117 = orientation2;
                final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider111116 = lazyGridStaggeredGridSlotsProvider;
                value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                        return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                        ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                        CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation111117);
                        LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider111116.mo864invoke0kLqBqw($this$null, constraints);
                        boolean isVertical = orientation111117 == Orientation.Vertical;
                        LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                        int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation111117, z3, $this$null.getLayoutDirection()));
                        int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation111117, z3, $this$null.getLayoutDirection()));
                        int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation111117, $this$null.getLayoutDirection()));
                        int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                        int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                        long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                        float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                        float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                        float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                        int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                        LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                        return measureResult;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function119 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function119;
        }
        if (($changed & 3072) == 2048) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean z1111110 = z23 | z4;
        if (((57344 & $changed) ^ 24576) > 16384) {
            orientation2 = orientation;
        } else {
            orientation2 = orientation;
            if (!$composer.changed(orientation2)) {
                z5 = true;
            }
            boolean z1111111 = z1111110 | z5;
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
            }
            if ((196608 & $changed) == 131072) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z1111112 = z1111111 | z6;
            if (((3670016 & $changed) ^ 1572864) <= 1048576) {
            }
            if (($changed & 1572864) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z1111113 = z1111112 | z7;
            if (((234881024 & $changed) ^ 100663296) > 67108864) {
                lazyGridStaggeredGridSlotsProvider = slots;
            } else {
                lazyGridStaggeredGridSlotsProvider = slots;
                if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
                }
                invalid$iv = z1111113 | z14 | $composer.changed(graphicsContext);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                    final Orientation orientation111118 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider111117 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation111118);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider111117.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation111118 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation111118, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation111118, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation111118, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    final Orientation orientation111119 = orientation2;
                    final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider111118 = lazyGridStaggeredGridSlotsProvider;
                    value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                            return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                            ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                            CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation111119);
                            LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider111118.mo864invoke0kLqBqw($this$null, constraints);
                            boolean isVertical = orientation111119 == Orientation.Vertical;
                            LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                            int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation111119, z3, $this$null.getLayoutDirection()));
                            int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation111119, z3, $this$null.getLayoutDirection()));
                            int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation111119, $this$null.getLayoutDirection()));
                            int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                            int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                            long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                            float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                            int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                            PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                            float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                            float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                            int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                            LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                            LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                            return measureResult;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function1110 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function1110;
            }
            if ((100663296 & $changed) == 67108864) {
            }
            invalid$iv = z1111113 | z14 | $composer.changed(graphicsContext);
            value$iv = $composer.rememberedValue();
            if (!invalid$iv) {
                final Orientation orientation1111110 = orientation2;
                final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider111119 = lazyGridStaggeredGridSlotsProvider;
                value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                        return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                        ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                        CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1111110);
                        LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider111119.mo864invoke0kLqBqw($this$null, constraints);
                        boolean isVertical = orientation1111110 == Orientation.Vertical;
                        LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                        int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1111110, z3, $this$null.getLayoutDirection()));
                        int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1111110, z3, $this$null.getLayoutDirection()));
                        int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1111110, $this$null.getLayoutDirection()));
                        int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                        int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                        long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                        float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                        float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                        float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                        int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                        LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                        return measureResult;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                final Orientation orientation1111111 = orientation2;
                final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1111110 = lazyGridStaggeredGridSlotsProvider;
                value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                        return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                        ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                        CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1111111);
                        LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1111110.mo864invoke0kLqBqw($this$null, constraints);
                        boolean isVertical = orientation1111111 == Orientation.Vertical;
                        LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                        int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1111111, z3, $this$null.getLayoutDirection()));
                        int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1111111, z3, $this$null.getLayoutDirection()));
                        int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1111111, $this$null.getLayoutDirection()));
                        int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                        int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                        long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                        float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                        float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                        float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                        int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                        LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                        return measureResult;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function1111 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function1111;
        }
        if (($changed & 24576) == 16384) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z1111114 = z1111110 | z5;
        if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
        }
        if ((196608 & $changed) == 131072) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z1111115 = z1111114 | z6;
        if (((3670016 & $changed) ^ 1572864) <= 1048576) {
        }
        if (($changed & 1572864) == 1048576) {
            z7 = true;
        } else {
            z7 = false;
        }
        boolean z1111116 = z1111115 | z7;
        if (((234881024 & $changed) ^ 100663296) > 67108864) {
            lazyGridStaggeredGridSlotsProvider = slots;
        } else {
            lazyGridStaggeredGridSlotsProvider = slots;
            if (!$composer.changed(lazyGridStaggeredGridSlotsProvider)) {
            }
            invalid$iv = z1111116 | z14 | $composer.changed(graphicsContext);
            value$iv = $composer.rememberedValue();
            if (!invalid$iv) {
                final Orientation orientation1111112 = orientation2;
                final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1111111 = lazyGridStaggeredGridSlotsProvider;
                value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                        return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                        ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                        CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1111112);
                        LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1111111.mo864invoke0kLqBqw($this$null, constraints);
                        boolean isVertical = orientation1111112 == Orientation.Vertical;
                        LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                        int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1111112, z3, $this$null.getLayoutDirection()));
                        int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1111112, z3, $this$null.getLayoutDirection()));
                        int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1111112, $this$null.getLayoutDirection()));
                        int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                        int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                        long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                        float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                        float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                        float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                        int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                        LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                        return measureResult;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                final Orientation orientation1111113 = orientation2;
                final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1111112 = lazyGridStaggeredGridSlotsProvider;
                value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                        return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                        ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                        CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1111113);
                        LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1111112.mo864invoke0kLqBqw($this$null, constraints);
                        boolean isVertical = orientation1111113 == Orientation.Vertical;
                        LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                        int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1111113, z3, $this$null.getLayoutDirection()));
                        int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1111113, z3, $this$null.getLayoutDirection()));
                        int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1111113, $this$null.getLayoutDirection()));
                        int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                        int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                        long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                        float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                        int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                        PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                        float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                        float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                        int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                        LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                        return measureResult;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function1112 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function1112;
        }
        if ((100663296 & $changed) == 67108864) {
        }
        invalid$iv = z1111116 | z14 | $composer.changed(graphicsContext);
        value$iv = $composer.rememberedValue();
        if (!invalid$iv) {
            final Orientation orientation1111114 = orientation2;
            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1111113 = lazyGridStaggeredGridSlotsProvider;
            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                }

                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1111114);
                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1111113.mo864invoke0kLqBqw($this$null, constraints);
                    boolean isVertical = orientation1111114 == Orientation.Vertical;
                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1111114, z3, $this$null.getLayoutDirection()));
                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1111114, z3, $this$null.getLayoutDirection()));
                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1111114, $this$null.getLayoutDirection()));
                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                    return measureResult;
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            final Orientation orientation1111115 = orientation2;
            final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider1111114 = lazyGridStaggeredGridSlotsProvider;
            value$iv = new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                    return m883invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                }

                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final LazyStaggeredGridMeasureResult m883invoke0kLqBqw(LazyLayoutMeasureScope $this$null, long constraints) {
                    ObservableScopeInvalidator.m844attachToScopeimpl(state.m888getMeasurementScopeInvalidatorzYiylxw$foundation_release());
                    CheckScrollableContainerConstraintsKt.m253checkScrollableContainerConstraintsK40F9xA(constraints, orientation1111115);
                    LazyStaggeredGridSlots resolvedSlots = lazyGridStaggeredGridSlotsProvider1111114.mo864invoke0kLqBqw($this$null, constraints);
                    boolean isVertical = orientation1111115 == Orientation.Vertical;
                    LazyStaggeredGridItemProvider itemProvider = function1.invoke();
                    int beforeContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation1111115, z3, $this$null.getLayoutDirection()));
                    int afterContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation1111115, z3, $this$null.getLayoutDirection()));
                    int startContentPadding = $this$null.mo356roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation1111115, $this$null.getLayoutDirection()));
                    int maxMainAxisSize = isVertical ? Constraints.m6574getMaxHeightimpl(constraints) : Constraints.m6575getMaxWidthimpl(constraints);
                    int mainAxisAvailableSize = (maxMainAxisSize - beforeContentPadding) - afterContentPadding;
                    long contentOffset = isVertical ? IntOffsetKt.IntOffset(startContentPadding, beforeContentPadding) : IntOffsetKt.IntOffset(beforeContentPadding, startContentPadding);
                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u240 = paddingValues;
                    float arg0$iv = PaddingKt.calculateStartPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                    float other$iv = PaddingKt.calculateEndPadding($this$invoke_0kLqBqw_u24lambda_u240, $this$null.getLayoutDirection());
                    int horizontalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv + other$iv));
                    PaddingValues $this$invoke_0kLqBqw_u24lambda_u241 = paddingValues;
                    float arg0$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getTop();
                    float other$iv2 = $this$invoke_0kLqBqw_u24lambda_u241.getBottom();
                    int verticalPadding = $this$null.mo356roundToPx0680j_4(Dp.m6622constructorimpl(arg0$iv2 + other$iv2));
                    LazyStaggeredGridMeasureResult measureResult = LazyStaggeredGridMeasureKt.m881measureStaggeredGridXtK8cYQ($this$null, state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(itemProvider, state.getPinnedItems(), state.getBeyondBoundsInfo()), itemProvider, resolvedSlots, Constraints.m6565copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m6577getMinWidthimpl(constraints) : ConstraintsKt.m6592constrainWidthK40F9xA(constraints, horizontalPadding), (11 & 2) != 0 ? Constraints.m6575getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m6576getMinHeightimpl(constraints) : ConstraintsKt.m6591constrainHeightK40F9xA(constraints, verticalPadding), (11 & 8) != 0 ? Constraints.m6574getMaxHeightimpl(constraints) : 0), isVertical, z3, contentOffset, mainAxisAvailableSize, $this$null.mo356roundToPx0680j_4(mainAxisSpacing), beforeContentPadding, afterContentPadding, coroutineScope, graphicsContext);
                    LazyStaggeredGridState.applyMeasureResult$foundation_release$default(state, measureResult, false, 2, null);
                    return measureResult;
                }
            };
            $composer.updateRememberedValue(value$iv);
        }
        Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function1113 = (Function2) value$iv;
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return function1113;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float startPadding(PaddingValues $this$startPadding, Orientation orientation, LayoutDirection layoutDirection) {
        switch (WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()]) {
            case 1:
                return PaddingKt.calculateStartPadding($this$startPadding, layoutDirection);
            case 2:
                return $this$startPadding.getTop();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float beforePadding(PaddingValues $this$beforePadding, Orientation orientation, boolean reverseLayout, LayoutDirection layoutDirection) {
        switch (WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()]) {
            case 1:
                return reverseLayout ? $this$beforePadding.getBottom() : $this$beforePadding.getTop();
            case 2:
                if (reverseLayout) {
                    return PaddingKt.calculateEndPadding($this$beforePadding, layoutDirection);
                }
                return PaddingKt.calculateStartPadding($this$beforePadding, layoutDirection);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float afterPadding(PaddingValues $this$afterPadding, Orientation orientation, boolean reverseLayout, LayoutDirection layoutDirection) {
        switch (WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()]) {
            case 1:
                return reverseLayout ? $this$afterPadding.getTop() : $this$afterPadding.getBottom();
            case 2:
                if (reverseLayout) {
                    return PaddingKt.calculateStartPadding($this$afterPadding, layoutDirection);
                }
                return PaddingKt.calculateEndPadding($this$afterPadding, layoutDirection);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
