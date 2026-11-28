package androidx.compose.foundation.layout;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.profileinstaller.ProfileVerifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: ContextualFlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0084\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r21\u0010\u000e\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0002\u0010\u0016\u001a\u0084\u0001\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u001921\u0010\u000e\u001a-\u0012\u0004\u0012\u00020\u001a\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0002\u0010\u001b\u001a¥\u0001\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010#\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00010%¢\u0006\u0002\b\u00140$2;\u0010&\u001a7\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110'¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0014H\u0001¢\u0006\u0002\u0010)\u001a¥\u0001\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010#\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00010%¢\u0006\u0002\b\u00140$2;\u0010&\u001a7\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110'¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0014H\u0001¢\u0006\u0002\u0010+¨\u0006,"}, d2 = {"ContextualFlowColumn", "", "itemCount", "", "modifier", "Landroidx/compose/ui/Modifier;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "maxItemsInEachColumn", "maxLines", "overflow", "Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "content", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/ContextualFlowColumnScope;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "index", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/ContextualFlowColumnOverflow;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "ContextualFlowRow", "maxItemsInEachRow", "Landroidx/compose/foundation/layout/ContextualFlowRowOverflow;", "Landroidx/compose/foundation/layout/ContextualFlowRowScope;", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/ContextualFlowRowOverflow;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "contextualColumnMeasureHelper", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "maxItemsInMainAxis", "overflowState", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "overflowComposables", "", "Lkotlin/Function0;", "getComposable", "Landroidx/compose/foundation/layout/FlowLineInfo;", "info", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;ILjava/util/List;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "contextualRowMeasurementHelper", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;ILjava/util/List;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContextualFlowLayoutKt {
    /* JADX WARN: Code duplicated, block: B:138:0x023d  */
    public static final void ContextualFlowRow(final int i, Modifier modifier, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, int i2, int i3, ContextualFlowRowOverflow contextualFlowRowOverflow, final Function4<? super ContextualFlowRowScope, ? super Integer, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i4, final int i5) {
        Modifier modifier2;
        Arrangement.Horizontal start;
        Arrangement.Vertical top;
        int i6;
        int i7;
        int i8;
        ContextualFlowRowOverflow clip;
        Object objCreateOverflowState$foundation_layout_release;
        int i9;
        Object obj;
        final Arrangement.Horizontal horizontal2;
        final int i10;
        final ContextualFlowRowOverflow contextualFlowRowOverflow2;
        final Modifier modifier3;
        final int i11;
        final Arrangement.Vertical vertical2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-341770689);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ContextualFlowRow)P(2,5,1,7,3,4,6)74@3434L65,77@3545L193,90@3961L267,82@3763L465,99@4233L90:ContextualFlowLayout.kt#2w3rfo");
        int i12 = i4;
        if ((i5 & 1) != 0) {
            i12 |= 6;
        } else if ((i4 & 6) == 0) {
            i12 |= composerStartRestartGroup.changed(i) ? 4 : 2;
        }
        int i13 = i5 & 2;
        if (i13 != 0) {
            i12 |= 48;
            modifier2 = modifier;
        } else if ((i4 & 48) == 0) {
            modifier2 = modifier;
            i12 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i14 = i5 & 4;
        if (i14 != 0) {
            i12 |= 384;
            start = horizontal;
        } else if ((i4 & 384) == 0) {
            start = horizontal;
            i12 |= composerStartRestartGroup.changed(start) ? 256 : 128;
        } else {
            start = horizontal;
        }
        int i15 = i5 & 8;
        if (i15 != 0) {
            i12 |= 3072;
            top = vertical;
        } else if ((i4 & 3072) == 0) {
            top = vertical;
            i12 |= composerStartRestartGroup.changed(top) ? 2048 : 1024;
        } else {
            top = vertical;
        }
        int i16 = i5 & 16;
        if (i16 != 0) {
            i12 |= 24576;
            i6 = i2;
        } else if ((i4 & 24576) == 0) {
            i6 = i2;
            i12 |= composerStartRestartGroup.changed(i6) ? 16384 : 8192;
        } else {
            i6 = i2;
        }
        int i17 = i5 & 32;
        if (i17 != 0) {
            i12 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i12 |= composerStartRestartGroup.changed(i3) ? 131072 : 65536;
        }
        int i18 = i5 & 64;
        if (i18 != 0) {
            i12 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            i12 |= composerStartRestartGroup.changed(contextualFlowRowOverflow) ? 1048576 : 524288;
        }
        if ((i5 & 128) != 0) {
            i12 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            i12 |= composerStartRestartGroup.changedInstance(function4) ? 8388608 : 4194304;
        }
        int i19 = i12;
        if ((4793491 & i19) != 4793490 || !composerStartRestartGroup.getSkipping()) {
            if (i13 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i14 != 0) {
                start = Arrangement.INSTANCE.getStart();
            }
            if (i15 != 0) {
                top = Arrangement.INSTANCE.getTop();
            }
            if (i16 == 0) {
                i7 = i6;
            } else {
                i7 = Integer.MAX_VALUE;
            }
            if (i17 == 0) {
                i8 = i3;
            } else {
                i8 = Integer.MAX_VALUE;
            }
            if (i18 == 0) {
                clip = contextualFlowRowOverflow;
            } else {
                clip = ContextualFlowRowOverflow.INSTANCE.getClip();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-341770689, i19, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1235053714, "CC(remember):ContextualFlowLayout.kt#9igjgp");
            boolean z = (i19 & 3670016) == 1048576;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objCreateOverflowState$foundation_layout_release = clip.createOverflowState$foundation_layout_release();
                composerStartRestartGroup.updateRememberedValue(objCreateOverflowState$foundation_layout_release);
            } else {
                objCreateOverflowState$foundation_layout_release = objRememberedValue;
            }
            FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) objCreateOverflowState$foundation_layout_release;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1235057394, "CC(remember):ContextualFlowLayout.kt#9igjgp");
            boolean z2 = (i19 & 3670016) == 1048576;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!z2) {
                i9 = i19;
                if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                    obj = objRememberedValue2;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Composer composer3 = composerStartRestartGroup;
                SubcomposeLayoutKt.SubcomposeLayout(modifier2, contextualRowMeasurementHelper(start, top, i7, i8, flowLayoutOverflowState, i, (List) obj, ComposableLambdaKt.rememberComposableLambda(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, FlowLineInfo flowLineInfo, Composer composer4, Integer num2) {
                        invoke(num.intValue(), flowLineInfo, composer4, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int index, FlowLineInfo info, Composer $composer, int $changed) {
                        ComposerKt.sourceInformation($composer, "C97@4208L14:ContextualFlowLayout.kt#2w3rfo");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-8464804, $changed, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                        }
                        ContextualFlowRowScopeImpl scope = new ContextualFlowRowScopeImpl(info.getLineIndex(), info.getPositionInLine(), info.getMaxMainAxisSize(), info.getMaxCrossAxisSize(), null);
                        function4.invoke(scope, Integer.valueOf(index), $composer, Integer.valueOf(($changed << 3) & 112));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i9 >> 6) & 14) | 12582912 | ((i9 >> 6) & 112) | ((i9 >> 6) & 896) | ((i9 >> 6) & 7168) | ((i9 << 15) & 458752)), composer3, (i9 >> 3) & 14, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                horizontal2 = start;
                i10 = i8;
                contextualFlowRowOverflow2 = clip;
                modifier3 = modifier2;
                i11 = i7;
                vertical2 = top;
                composer2 = composer3;
            } else {
                i9 = i19;
            }
            ArrayList arrayList = new ArrayList();
            clip.addOverflowComposables$foundation_layout_release(flowLayoutOverflowState, arrayList);
            composerStartRestartGroup.updateRememberedValue(arrayList);
            obj = arrayList;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Composer composer4 = composerStartRestartGroup;
            SubcomposeLayoutKt.SubcomposeLayout(modifier2, contextualRowMeasurementHelper(start, top, i7, i8, flowLayoutOverflowState, i, (List) obj, ComposableLambdaKt.rememberComposableLambda(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, FlowLineInfo flowLineInfo, Composer composer5, Integer num2) {
                    invoke(num.intValue(), flowLineInfo, composer5, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int index, FlowLineInfo info, Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "C97@4208L14:ContextualFlowLayout.kt#2w3rfo");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-8464804, $changed, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                    }
                    ContextualFlowRowScopeImpl scope = new ContextualFlowRowScopeImpl(info.getLineIndex(), info.getPositionInLine(), info.getMaxMainAxisSize(), info.getMaxCrossAxisSize(), null);
                    function4.invoke(scope, Integer.valueOf(index), $composer, Integer.valueOf(($changed << 3) & 112));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i9 >> 6) & 14) | 12582912 | ((i9 >> 6) & 112) | ((i9 >> 6) & 896) | ((i9 >> 6) & 7168) | ((i9 << 15) & 458752)), composer4, (i9 >> 3) & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            horizontal2 = start;
            i10 = i8;
            contextualFlowRowOverflow2 = clip;
            modifier3 = modifier2;
            i11 = i7;
            vertical2 = top;
            composer2 = composer4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            i10 = i3;
            i9 = i19;
            composer2 = composerStartRestartGroup;
            modifier3 = modifier2;
            horizontal2 = start;
            i11 = i6;
            contextualFlowRowOverflow2 = contextualFlowRowOverflow;
            vertical2 = top;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt.ContextualFlowRow.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                    invoke(composer5, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer5, int i20) {
                    ContextualFlowLayoutKt.ContextualFlowRow(i, modifier3, horizontal2, vertical2, i11, i10, contextualFlowRowOverflow2, function4, composer5, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), i5);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x023d  */
    public static final void ContextualFlowColumn(final int i, Modifier modifier, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, int i2, int i3, ContextualFlowColumnOverflow contextualFlowColumnOverflow, final Function4<? super ContextualFlowColumnScope, ? super Integer, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i4, final int i5) {
        Modifier modifier2;
        Arrangement.Vertical top;
        Arrangement.Horizontal start;
        int i6;
        int i7;
        int i8;
        ContextualFlowColumnOverflow clip;
        Object objCreateOverflowState$foundation_layout_release;
        int i9;
        Object obj;
        final Arrangement.Vertical vertical2;
        final int i10;
        final ContextualFlowColumnOverflow contextualFlowColumnOverflow2;
        final Modifier modifier3;
        final int i11;
        final Arrangement.Horizontal horizontal2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-588476895);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ContextualFlowColumn)P(2,5,7,1,3,4,6)149@6671L65,152@6782L193,165@7201L270,157@7000L471,175@7477L90:ContextualFlowLayout.kt#2w3rfo");
        int i12 = i4;
        if ((i5 & 1) != 0) {
            i12 |= 6;
        } else if ((i4 & 6) == 0) {
            i12 |= composerStartRestartGroup.changed(i) ? 4 : 2;
        }
        int i13 = i5 & 2;
        if (i13 != 0) {
            i12 |= 48;
            modifier2 = modifier;
        } else if ((i4 & 48) == 0) {
            modifier2 = modifier;
            i12 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i14 = i5 & 4;
        if (i14 != 0) {
            i12 |= 384;
            top = vertical;
        } else if ((i4 & 384) == 0) {
            top = vertical;
            i12 |= composerStartRestartGroup.changed(top) ? 256 : 128;
        } else {
            top = vertical;
        }
        int i15 = i5 & 8;
        if (i15 != 0) {
            i12 |= 3072;
            start = horizontal;
        } else if ((i4 & 3072) == 0) {
            start = horizontal;
            i12 |= composerStartRestartGroup.changed(start) ? 2048 : 1024;
        } else {
            start = horizontal;
        }
        int i16 = i5 & 16;
        if (i16 != 0) {
            i12 |= 24576;
            i6 = i2;
        } else if ((i4 & 24576) == 0) {
            i6 = i2;
            i12 |= composerStartRestartGroup.changed(i6) ? 16384 : 8192;
        } else {
            i6 = i2;
        }
        int i17 = i5 & 32;
        if (i17 != 0) {
            i12 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i12 |= composerStartRestartGroup.changed(i3) ? 131072 : 65536;
        }
        int i18 = i5 & 64;
        if (i18 != 0) {
            i12 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            i12 |= composerStartRestartGroup.changed(contextualFlowColumnOverflow) ? 1048576 : 524288;
        }
        if ((i5 & 128) != 0) {
            i12 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            i12 |= composerStartRestartGroup.changedInstance(function4) ? 8388608 : 4194304;
        }
        int i19 = i12;
        if ((4793491 & i19) != 4793490 || !composerStartRestartGroup.getSkipping()) {
            if (i13 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i14 != 0) {
                top = Arrangement.INSTANCE.getTop();
            }
            if (i15 != 0) {
                start = Arrangement.INSTANCE.getStart();
            }
            if (i16 == 0) {
                i7 = i6;
            } else {
                i7 = Integer.MAX_VALUE;
            }
            if (i17 == 0) {
                i8 = i3;
            } else {
                i8 = Integer.MAX_VALUE;
            }
            if (i18 == 0) {
                clip = contextualFlowColumnOverflow;
            } else {
                clip = ContextualFlowColumnOverflow.INSTANCE.getClip();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-588476895, i19, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1055927072, "CC(remember):ContextualFlowLayout.kt#9igjgp");
            boolean z = (i19 & 3670016) == 1048576;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objCreateOverflowState$foundation_layout_release = clip.createOverflowState$foundation_layout_release();
                composerStartRestartGroup.updateRememberedValue(objCreateOverflowState$foundation_layout_release);
            } else {
                objCreateOverflowState$foundation_layout_release = objRememberedValue;
            }
            FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) objCreateOverflowState$foundation_layout_release;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1055923392, "CC(remember):ContextualFlowLayout.kt#9igjgp");
            boolean z2 = (i19 & 3670016) == 1048576;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!z2) {
                i9 = i19;
                if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                    obj = objRememberedValue2;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Composer composer3 = composerStartRestartGroup;
                SubcomposeLayoutKt.SubcomposeLayout(modifier2, contextualColumnMeasureHelper(top, start, i7, i8, flowLayoutOverflowState, i, (List) obj, ComposableLambdaKt.rememberComposableLambda(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, FlowLineInfo flowLineInfo, Composer composer4, Integer num2) {
                        invoke(num.intValue(), flowLineInfo, composer4, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int index, FlowLineInfo info, Composer $composer, int $changed) {
                        ComposerKt.sourceInformation($composer, "C172@7451L14:ContextualFlowLayout.kt#2w3rfo");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(302435318, $changed, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                        }
                        ContextualFlowColumnScopeImpl scope = new ContextualFlowColumnScopeImpl(info.getLineIndex(), info.getPositionInLine(), info.getMaxCrossAxisSize(), info.getMaxMainAxisSize(), null);
                        function4.invoke(scope, Integer.valueOf(index), $composer, Integer.valueOf(($changed << 3) & 112));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i9 >> 6) & 14) | 12582912 | ((i9 >> 6) & 112) | ((i9 >> 6) & 896) | ((i9 >> 6) & 7168) | ((i9 << 15) & 458752)), composer3, (i9 >> 3) & 14, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                vertical2 = top;
                i10 = i8;
                contextualFlowColumnOverflow2 = clip;
                modifier3 = modifier2;
                i11 = i7;
                horizontal2 = start;
                composer2 = composer3;
            } else {
                i9 = i19;
            }
            ArrayList arrayList = new ArrayList();
            clip.addOverflowComposables$foundation_layout_release(flowLayoutOverflowState, arrayList);
            composerStartRestartGroup.updateRememberedValue(arrayList);
            obj = arrayList;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Composer composer4 = composerStartRestartGroup;
            SubcomposeLayoutKt.SubcomposeLayout(modifier2, contextualColumnMeasureHelper(top, start, i7, i8, flowLayoutOverflowState, i, (List) obj, ComposableLambdaKt.rememberComposableLambda(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, FlowLineInfo flowLineInfo, Composer composer5, Integer num2) {
                    invoke(num.intValue(), flowLineInfo, composer5, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int index, FlowLineInfo info, Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "C172@7451L14:ContextualFlowLayout.kt#2w3rfo");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(302435318, $changed, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                    }
                    ContextualFlowColumnScopeImpl scope = new ContextualFlowColumnScopeImpl(info.getLineIndex(), info.getPositionInLine(), info.getMaxCrossAxisSize(), info.getMaxMainAxisSize(), null);
                    function4.invoke(scope, Integer.valueOf(index), $composer, Integer.valueOf(($changed << 3) & 112));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i9 >> 6) & 14) | 12582912 | ((i9 >> 6) & 112) | ((i9 >> 6) & 896) | ((i9 >> 6) & 7168) | ((i9 << 15) & 458752)), composer4, (i9 >> 3) & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            vertical2 = top;
            i10 = i8;
            contextualFlowColumnOverflow2 = clip;
            modifier3 = modifier2;
            i11 = i7;
            horizontal2 = start;
            composer2 = composer4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            i10 = i3;
            i9 = i19;
            composer2 = composerStartRestartGroup;
            modifier3 = modifier2;
            vertical2 = top;
            i11 = i6;
            contextualFlowColumnOverflow2 = contextualFlowColumnOverflow;
            horizontal2 = start;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt.ContextualFlowColumn.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                    invoke(composer5, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer5, int i20) {
                    ContextualFlowLayoutKt.ContextualFlowColumn(i, modifier3, vertical2, horizontal2, i11, i10, contextualFlowColumnOverflow2, function4, composer5, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), i5);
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
    /* JADX WARN: Code duplicated, block: B:33:0x006e A[PHI: r15
  0x006e: PHI (r15v3 int) = (r15v1 int), (r15v4 int) binds: [B:32:0x006c, B:28:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[PHI: r14
  0x0089: PHI (r14v3 int) = (r14v1 int), (r14v4 int) binds: [B:42:0x0087, B:38:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ad A[PHI: r13
  0x00ad: PHI (r13v3 int) = (r13v1 int), (r13v4 int) binds: [B:52:0x00ab, B:48:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x0125  */
    public static final Function2<SubcomposeMeasureScope, Constraints, MeasureResult> contextualRowMeasurementHelper(Arrangement.Horizontal horizontalArrangement, Arrangement.Vertical verticalArrangement, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflowState, int itemCount, List<? extends Function2<? super Composer, ? super Integer, Unit>> list, Function4<? super Integer, ? super FlowLineInfo, ? super Composer, ? super Integer, Unit> function4, Composer $composer, int $changed) {
        Arrangement.Horizontal horizontal;
        boolean z;
        Arrangement.Vertical vertical;
        boolean z2;
        int i;
        boolean z3;
        int i2;
        boolean z4;
        int i3;
        boolean z5;
        boolean z6;
        boolean invalid$iv;
        Object value$iv;
        ComposerKt.sourceInformationMarkerStart($composer, -43351224, "C(contextualRowMeasurementHelper)P(1,7,3,4,6,2,5)343@13891L847:ContextualFlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-43351224, $changed, -1, "androidx.compose.foundation.layout.contextualRowMeasurementHelper (ContextualFlowLayout.kt:342)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, 1138967354, "CC(remember):ContextualFlowLayout.kt#9igjgp");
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
                boolean z7 = z | z2;
                if ((($changed & 896) ^ 384) > 256) {
                    i = maxItemsInMainAxis;
                    if (!$composer.changed(i)) {
                        z3 = true;
                    }
                    boolean z8 = z7 | z3;
                    if ((($changed & 7168) ^ 3072) > 2048) {
                        i2 = maxLines;
                        if (!$composer.changed(i2)) {
                            z4 = true;
                        }
                        boolean zChanged = z8 | z4 | $composer.changed(overflowState);
                        if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                            i3 = itemCount;
                            if (!$composer.changed(i3)) {
                                z5 = true;
                            }
                            boolean z9 = zChanged | z5;
                            if (((29360128 & $changed) ^ 12582912) > 8388608 || !$composer.changed(function4)) {
                                z6 = (12582912 & $changed) == 8388608;
                            }
                            invalid$iv = z9 | z6;
                            value$iv = $composer.rememberedValue();
                            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                                $composer.updateRememberedValue(value$iv);
                            }
                            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function2 = (Function2) value$iv;
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            return function2;
                        }
                        i3 = itemCount;
                        if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        boolean z10 = zChanged | z5;
                        if (((29360128 & $changed) ^ 12582912) > 8388608) {
                        }
                        if ((12582912 & $changed) == 8388608) {
                        }
                        invalid$iv = z10 | z6;
                        value$iv = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function3 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function3;
                    }
                    i2 = maxLines;
                    if (($changed & 3072) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean zChanged2 = z8 | z4 | $composer.changed(overflowState);
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        i3 = itemCount;
                        if (!$composer.changed(i3)) {
                            z5 = true;
                        }
                        boolean z11 = zChanged2 | z5;
                        if (((29360128 & $changed) ^ 12582912) > 8388608) {
                        }
                        if ((12582912 & $changed) == 8388608) {
                        }
                        invalid$iv = z11 | z6;
                        value$iv = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function5 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function5;
                    }
                    i3 = itemCount;
                    if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z12 = zChanged2 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z12 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function6 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function6;
                }
                i = maxItemsInMainAxis;
                if (($changed & 384) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z13 = z7 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                        z4 = true;
                    }
                    boolean zChanged3 = z13 | z4 | $composer.changed(overflowState);
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        i3 = itemCount;
                        if (!$composer.changed(i3)) {
                            z5 = true;
                        }
                        boolean z14 = zChanged3 | z5;
                        if (((29360128 & $changed) ^ 12582912) > 8388608) {
                        }
                        if ((12582912 & $changed) == 8388608) {
                        }
                        invalid$iv = z14 | z6;
                        value$iv = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function7 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function7;
                    }
                    i3 = itemCount;
                    if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z15 = zChanged3 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z15 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function8 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function8;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zChanged4 = z13 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z16 = zChanged4 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z16 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function9 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function9;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z17 = zChanged4 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z17 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function10 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function10;
            }
            vertical = verticalArrangement;
            if (($changed & 48) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z18 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                    z3 = true;
                }
                boolean z19 = z18 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                        z4 = true;
                    }
                    boolean zChanged5 = z19 | z4 | $composer.changed(overflowState);
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        i3 = itemCount;
                        if (!$composer.changed(i3)) {
                            z5 = true;
                        }
                        boolean z110 = zChanged5 | z5;
                        if (((29360128 & $changed) ^ 12582912) > 8388608) {
                        }
                        if ((12582912 & $changed) == 8388608) {
                        }
                        invalid$iv = z110 | z6;
                        value$iv = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function11 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function11;
                    }
                    i3 = itemCount;
                    if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z111 = zChanged5 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z111 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function12 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function12;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zChanged6 = z19 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z112 = zChanged6 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z112 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function13 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function13;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z113 = zChanged6 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z113 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function14 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function14;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z114 = z18 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                    z4 = true;
                }
                boolean zChanged7 = z114 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z115 = zChanged7 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z115 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function15 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function15;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z116 = zChanged7 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z116 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function16 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function16;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zChanged8 = z114 | z4 | $composer.changed(overflowState);
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                i3 = itemCount;
                if (!$composer.changed(i3)) {
                    z5 = true;
                }
                boolean z117 = zChanged8 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z117 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function17 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function17;
            }
            i3 = itemCount;
            if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z118 = zChanged8 | z5;
            if (((29360128 & $changed) ^ 12582912) > 8388608) {
            }
            if ((12582912 & $changed) == 8388608) {
            }
            invalid$iv = z118 | z6;
            value$iv = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            }
            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function18 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function18;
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
            boolean z119 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                    z3 = true;
                }
                boolean z1110 = z119 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                        z4 = true;
                    }
                    boolean zChanged9 = z1110 | z4 | $composer.changed(overflowState);
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        i3 = itemCount;
                        if (!$composer.changed(i3)) {
                            z5 = true;
                        }
                        boolean z1111 = zChanged9 | z5;
                        if (((29360128 & $changed) ^ 12582912) > 8388608) {
                        }
                        if ((12582912 & $changed) == 8388608) {
                        }
                        invalid$iv = z1111 | z6;
                        value$iv = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function19 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function19;
                    }
                    i3 = itemCount;
                    if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z1112 = zChanged9 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z1112 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function110 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function110;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zChanged10 = z1110 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z1113 = zChanged10 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z1113 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function111 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function111;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z1114 = zChanged10 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z1114 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function112 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function112;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z1115 = z119 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                    z4 = true;
                }
                boolean zChanged11 = z1115 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z1116 = zChanged11 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z1116 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function113 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function113;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z1117 = zChanged11 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z1117 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function114 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function114;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zChanged12 = z1115 | z4 | $composer.changed(overflowState);
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                i3 = itemCount;
                if (!$composer.changed(i3)) {
                    z5 = true;
                }
                boolean z1118 = zChanged12 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z1118 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function115 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function115;
            }
            i3 = itemCount;
            if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z1119 = zChanged12 | z5;
            if (((29360128 & $changed) ^ 12582912) > 8388608) {
            }
            if ((12582912 & $changed) == 8388608) {
            }
            invalid$iv = z1119 | z6;
            value$iv = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            }
            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function116 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function116;
        }
        vertical = verticalArrangement;
        if (($changed & 48) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z1120 = z | z2;
        if ((($changed & 896) ^ 384) > 256) {
            i = maxItemsInMainAxis;
            if (!$composer.changed(i)) {
                z3 = true;
            }
            boolean z11110 = z1120 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                    z4 = true;
                }
                boolean zChanged13 = z11110 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z11111 = zChanged13 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z11111 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function117 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function117;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z11112 = zChanged13 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z11112 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function118 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function118;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zChanged14 = z11110 | z4 | $composer.changed(overflowState);
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                i3 = itemCount;
                if (!$composer.changed(i3)) {
                    z5 = true;
                }
                boolean z11113 = zChanged14 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z11113 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function119 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function119;
            }
            i3 = itemCount;
            if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z11114 = zChanged14 | z5;
            if (((29360128 & $changed) ^ 12582912) > 8388608) {
            }
            if ((12582912 & $changed) == 8388608) {
            }
            invalid$iv = z11114 | z6;
            value$iv = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            }
            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function1110 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function1110;
        }
        i = maxItemsInMainAxis;
        if (($changed & 384) == 256) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z11115 = z1120 | z3;
        if ((($changed & 7168) ^ 3072) > 2048) {
            i2 = maxLines;
            if (!$composer.changed(i2)) {
                z4 = true;
            }
            boolean zChanged15 = z11115 | z4 | $composer.changed(overflowState);
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                i3 = itemCount;
                if (!$composer.changed(i3)) {
                    z5 = true;
                }
                boolean z11116 = zChanged15 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z11116 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function1111 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function1111;
            }
            i3 = itemCount;
            if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z11117 = zChanged15 | z5;
            if (((29360128 & $changed) ^ 12582912) > 8388608) {
            }
            if ((12582912 & $changed) == 8388608) {
            }
            invalid$iv = z11117 | z6;
            value$iv = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            }
            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function1112 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function1112;
        }
        i2 = maxLines;
        if (($changed & 3072) == 2048) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean zChanged16 = z11115 | z4 | $composer.changed(overflowState);
        if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
            i3 = itemCount;
            if (!$composer.changed(i3)) {
                z5 = true;
            }
            boolean z11118 = zChanged16 | z5;
            if (((29360128 & $changed) ^ 12582912) > 8388608) {
            }
            if ((12582912 & $changed) == 8388608) {
            }
            invalid$iv = z11118 | z6;
            value$iv = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            }
            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function1113 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function1113;
        }
        i3 = itemCount;
        if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z11119 = zChanged16 | z5;
        if (((29360128 & $changed) ^ 12582912) > 8388608) {
        }
        if ((12582912 & $changed) == 8388608) {
        }
        invalid$iv = z11119 | z6;
        value$iv = $composer.rememberedValue();
        if (invalid$iv) {
            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), vertical.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
            $composer.updateRememberedValue(value$iv);
        }
        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function1114 = (Function2) value$iv;
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return function1114;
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
    /* JADX WARN: Code duplicated, block: B:33:0x006e A[PHI: r15
  0x006e: PHI (r15v3 int) = (r15v1 int), (r15v4 int) binds: [B:32:0x006c, B:28:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[PHI: r14
  0x0089: PHI (r14v3 int) = (r14v1 int), (r14v4 int) binds: [B:42:0x0087, B:38:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ad A[PHI: r13
  0x00ad: PHI (r13v3 int) = (r13v1 int), (r13v4 int) binds: [B:52:0x00ab, B:48:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x0125  */
    public static final Function2<SubcomposeMeasureScope, Constraints, MeasureResult> contextualColumnMeasureHelper(Arrangement.Vertical verticalArrangement, Arrangement.Horizontal horizontalArrangement, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflowState, int itemCount, List<? extends Function2<? super Composer, ? super Integer, Unit>> list, Function4<? super Integer, ? super FlowLineInfo, ? super Composer, ? super Integer, Unit> function4, Composer $composer, int $changed) {
        Arrangement.Vertical vertical;
        boolean z;
        Arrangement.Horizontal horizontal;
        boolean z2;
        int i;
        boolean z3;
        int i2;
        boolean z4;
        int i3;
        boolean z5;
        boolean z6;
        boolean invalid$iv;
        Object value$iv;
        ComposerKt.sourceInformationMarkerStart($composer, 1009762916, "C(contextualColumnMeasureHelper)P(7,1,3,4,6,2,5)383@15228L850:ContextualFlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1009762916, $changed, -1, "androidx.compose.foundation.layout.contextualColumnMeasureHelper (ContextualFlowLayout.kt:382)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, -1978242771, "CC(remember):ContextualFlowLayout.kt#9igjgp");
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
                boolean z7 = z | z2;
                if ((($changed & 896) ^ 384) > 256) {
                    i = maxItemsInMainAxis;
                    if (!$composer.changed(i)) {
                        z3 = true;
                    }
                    boolean z8 = z7 | z3;
                    if ((($changed & 7168) ^ 3072) > 2048) {
                        i2 = maxLines;
                        if (!$composer.changed(i2)) {
                            z4 = true;
                        }
                        boolean zChanged = z8 | z4 | $composer.changed(overflowState);
                        if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                            i3 = itemCount;
                            if (!$composer.changed(i3)) {
                                z5 = true;
                            }
                            boolean z9 = zChanged | z5;
                            if (((29360128 & $changed) ^ 12582912) > 8388608 || !$composer.changed(function4)) {
                                z6 = (12582912 & $changed) == 8388608;
                            }
                            invalid$iv = z9 | z6;
                            value$iv = $composer.rememberedValue();
                            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                                $composer.updateRememberedValue(value$iv);
                            }
                            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function2 = (Function2) value$iv;
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            return function2;
                        }
                        i3 = itemCount;
                        if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        boolean z10 = zChanged | z5;
                        if (((29360128 & $changed) ^ 12582912) > 8388608) {
                        }
                        if ((12582912 & $changed) == 8388608) {
                        }
                        invalid$iv = z10 | z6;
                        value$iv = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function3 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function3;
                    }
                    i2 = maxLines;
                    if (($changed & 3072) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean zChanged2 = z8 | z4 | $composer.changed(overflowState);
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        i3 = itemCount;
                        if (!$composer.changed(i3)) {
                            z5 = true;
                        }
                        boolean z11 = zChanged2 | z5;
                        if (((29360128 & $changed) ^ 12582912) > 8388608) {
                        }
                        if ((12582912 & $changed) == 8388608) {
                        }
                        invalid$iv = z11 | z6;
                        value$iv = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function5 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function5;
                    }
                    i3 = itemCount;
                    if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z12 = zChanged2 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z12 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function6 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function6;
                }
                i = maxItemsInMainAxis;
                if (($changed & 384) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z13 = z7 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                        z4 = true;
                    }
                    boolean zChanged3 = z13 | z4 | $composer.changed(overflowState);
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        i3 = itemCount;
                        if (!$composer.changed(i3)) {
                            z5 = true;
                        }
                        boolean z14 = zChanged3 | z5;
                        if (((29360128 & $changed) ^ 12582912) > 8388608) {
                        }
                        if ((12582912 & $changed) == 8388608) {
                        }
                        invalid$iv = z14 | z6;
                        value$iv = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function7 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function7;
                    }
                    i3 = itemCount;
                    if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z15 = zChanged3 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z15 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function8 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function8;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zChanged4 = z13 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z16 = zChanged4 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z16 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function9 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function9;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z17 = zChanged4 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z17 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function10 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function10;
            }
            horizontal = horizontalArrangement;
            if (($changed & 48) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z18 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                    z3 = true;
                }
                boolean z19 = z18 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                        z4 = true;
                    }
                    boolean zChanged5 = z19 | z4 | $composer.changed(overflowState);
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        i3 = itemCount;
                        if (!$composer.changed(i3)) {
                            z5 = true;
                        }
                        boolean z110 = zChanged5 | z5;
                        if (((29360128 & $changed) ^ 12582912) > 8388608) {
                        }
                        if ((12582912 & $changed) == 8388608) {
                        }
                        invalid$iv = z110 | z6;
                        value$iv = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function11 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function11;
                    }
                    i3 = itemCount;
                    if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z111 = zChanged5 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z111 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function12 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function12;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zChanged6 = z19 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z112 = zChanged6 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z112 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function13 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function13;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z113 = zChanged6 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z113 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function14 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function14;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z114 = z18 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                    z4 = true;
                }
                boolean zChanged7 = z114 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z115 = zChanged7 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z115 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function15 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function15;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z116 = zChanged7 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z116 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function16 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function16;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zChanged8 = z114 | z4 | $composer.changed(overflowState);
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                i3 = itemCount;
                if (!$composer.changed(i3)) {
                    z5 = true;
                }
                boolean z117 = zChanged8 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z117 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function17 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function17;
            }
            i3 = itemCount;
            if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z118 = zChanged8 | z5;
            if (((29360128 & $changed) ^ 12582912) > 8388608) {
            }
            if ((12582912 & $changed) == 8388608) {
            }
            invalid$iv = z118 | z6;
            value$iv = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            }
            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function18 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function18;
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
            boolean z119 = z | z2;
            if ((($changed & 896) ^ 384) > 256) {
                i = maxItemsInMainAxis;
                if (!$composer.changed(i)) {
                    z3 = true;
                }
                boolean z1110 = z119 | z3;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    i2 = maxLines;
                    if (!$composer.changed(i2)) {
                        z4 = true;
                    }
                    boolean zChanged9 = z1110 | z4 | $composer.changed(overflowState);
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        i3 = itemCount;
                        if (!$composer.changed(i3)) {
                            z5 = true;
                        }
                        boolean z1111 = zChanged9 | z5;
                        if (((29360128 & $changed) ^ 12582912) > 8388608) {
                        }
                        if ((12582912 & $changed) == 8388608) {
                        }
                        invalid$iv = z1111 | z6;
                        value$iv = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                            $composer.updateRememberedValue(value$iv);
                        }
                        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function19 = (Function2) value$iv;
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        return function19;
                    }
                    i3 = itemCount;
                    if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z1112 = zChanged9 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z1112 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function110 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function110;
                }
                i2 = maxLines;
                if (($changed & 3072) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zChanged10 = z1110 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z1113 = zChanged10 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z1113 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function111 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function111;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z1114 = zChanged10 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z1114 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function112 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function112;
            }
            i = maxItemsInMainAxis;
            if (($changed & 384) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z1115 = z119 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                    z4 = true;
                }
                boolean zChanged11 = z1115 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z1116 = zChanged11 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z1116 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function113 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function113;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z1117 = zChanged11 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z1117 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function114 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function114;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zChanged12 = z1115 | z4 | $composer.changed(overflowState);
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                i3 = itemCount;
                if (!$composer.changed(i3)) {
                    z5 = true;
                }
                boolean z1118 = zChanged12 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z1118 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function115 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function115;
            }
            i3 = itemCount;
            if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z1119 = zChanged12 | z5;
            if (((29360128 & $changed) ^ 12582912) > 8388608) {
            }
            if ((12582912 & $changed) == 8388608) {
            }
            invalid$iv = z1119 | z6;
            value$iv = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            }
            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function116 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function116;
        }
        horizontal = horizontalArrangement;
        if (($changed & 48) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z1120 = z | z2;
        if ((($changed & 896) ^ 384) > 256) {
            i = maxItemsInMainAxis;
            if (!$composer.changed(i)) {
                z3 = true;
            }
            boolean z11110 = z1120 | z3;
            if ((($changed & 7168) ^ 3072) > 2048) {
                i2 = maxLines;
                if (!$composer.changed(i2)) {
                    z4 = true;
                }
                boolean zChanged13 = z11110 | z4 | $composer.changed(overflowState);
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    i3 = itemCount;
                    if (!$composer.changed(i3)) {
                        z5 = true;
                    }
                    boolean z11111 = zChanged13 | z5;
                    if (((29360128 & $changed) ^ 12582912) > 8388608) {
                    }
                    if ((12582912 & $changed) == 8388608) {
                    }
                    invalid$iv = z11111 | z6;
                    value$iv = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function117 = (Function2) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    return function117;
                }
                i3 = itemCount;
                if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z11112 = zChanged13 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z11112 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function118 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function118;
            }
            i2 = maxLines;
            if (($changed & 3072) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zChanged14 = z11110 | z4 | $composer.changed(overflowState);
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                i3 = itemCount;
                if (!$composer.changed(i3)) {
                    z5 = true;
                }
                boolean z11113 = zChanged14 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z11113 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function119 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function119;
            }
            i3 = itemCount;
            if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z11114 = zChanged14 | z5;
            if (((29360128 & $changed) ^ 12582912) > 8388608) {
            }
            if ((12582912 & $changed) == 8388608) {
            }
            invalid$iv = z11114 | z6;
            value$iv = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            }
            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function1110 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function1110;
        }
        i = maxItemsInMainAxis;
        if (($changed & 384) == 256) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z11115 = z1120 | z3;
        if ((($changed & 7168) ^ 3072) > 2048) {
            i2 = maxLines;
            if (!$composer.changed(i2)) {
                z4 = true;
            }
            boolean zChanged15 = z11115 | z4 | $composer.changed(overflowState);
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                i3 = itemCount;
                if (!$composer.changed(i3)) {
                    z5 = true;
                }
                boolean z11116 = zChanged15 | z5;
                if (((29360128 & $changed) ^ 12582912) > 8388608) {
                }
                if ((12582912 & $changed) == 8388608) {
                }
                invalid$iv = z11116 | z6;
                value$iv = $composer.rememberedValue();
                if (invalid$iv) {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                    $composer.updateRememberedValue(value$iv);
                }
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function1111 = (Function2) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                return function1111;
            }
            i3 = itemCount;
            if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z11117 = zChanged15 | z5;
            if (((29360128 & $changed) ^ 12582912) > 8388608) {
            }
            if ((12582912 & $changed) == 8388608) {
            }
            invalid$iv = z11117 | z6;
            value$iv = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            }
            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function1112 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function1112;
        }
        i2 = maxLines;
        if (($changed & 3072) == 2048) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean zChanged16 = z11115 | z4 | $composer.changed(overflowState);
        if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
            i3 = itemCount;
            if (!$composer.changed(i3)) {
                z5 = true;
            }
            boolean z11118 = zChanged16 | z5;
            if (((29360128 & $changed) ^ 12582912) > 8388608) {
            }
            if ((12582912 & $changed) == 8388608) {
            }
            invalid$iv = z11118 | z6;
            value$iv = $composer.rememberedValue();
            if (invalid$iv) {
                value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
                $composer.updateRememberedValue(value$iv);
            }
            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function1113 = (Function2) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            return function1113;
        }
        i3 = itemCount;
        if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z11119 = zChanged16 | z5;
        if (((29360128 & $changed) ^ 12582912) > 8388608) {
        }
        if ((12582912 & $changed) == 8388608) {
        }
        invalid$iv = z11119 | z6;
        value$iv = $composer.rememberedValue();
        if (invalid$iv) {
            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), horizontal.getSpacing(), i3, i2, i, overflowState, list, function4, null).getMeasurePolicy();
            $composer.updateRememberedValue(value$iv);
        }
        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function1114 = (Function2) value$iv;
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return function1114;
    }
}
