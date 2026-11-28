package com.example.ui.components;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ScaleKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GlassCard.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\u001a{\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002"}, d2 = {"GlassCard", "", "modifier", "Landroidx/compose/ui/Modifier;", "shape", "Landroidx/compose/ui/graphics/Shape;", "borderWidth", "Landroidx/compose/ui/unit/Dp;", "borderColor", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "glowEffect", "", "onClick", "Lkotlin/Function0;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "GlassCard-EixfLxg", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;FJJZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "app", "isPressed", "scale", ""}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class GlassCardKt {
    static final Unit GlassCard_EixfLxg$lambda$3(Modifier modifier, Shape shape, float f, long j, long j2, boolean z, Function0 function0, Function3 function3, int i, int i2, Composer composer, int i3) {
        m6993GlassCardEixfLxg(modifier, shape, f, j, j2, z, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlassCard-EixfLxg, reason: not valid java name */
    public static final void m6993GlassCardEixfLxg(Modifier modifier, Shape shape, float borderWidth, long borderColor, long backgroundColor, boolean glowEffect, Function0<Unit> function0, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Shape shape2;
        float borderWidth2;
        long borderColor2;
        long j;
        int $dirty;
        long backgroundColor2;
        boolean glowEffect2;
        Function0<Unit> function1;
        Object objMutableInteractionSource;
        Composer $composer2;
        Function0<Unit> function2;
        Modifier.Companion clickModifier;
        Modifier.Companion borderModifier;
        final float borderWidth3;
        final long backgroundColor3;
        final Function0<Unit> function3;
        final Modifier modifier3;
        final Shape shape3;
        final boolean glowEffect3;
        final long borderColor3;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer3 = $composer.startRestartGroup(1535169073);
        ComposerKt.sourceInformation($composer3, "C(GlassCard)P(5,7,2:c#ui.unit.Dp,1:c#ui.graphics.Color,0:c#ui.graphics.Color,4,6)39@1464L39,40@1543L25,41@1586L187,61@2142L231:GlassCard.kt#qonjpd");
        int $dirty2 = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty2 |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer3.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if (($changed & 48) == 0) {
            if ((i & 2) == 0) {
                shape2 = shape;
                int i3 = $composer3.changed(shape2) ? 32 : 16;
                $dirty2 |= i3;
            } else {
                shape2 = shape;
            }
            $dirty2 |= i3;
        } else {
            shape2 = shape;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty2 |= 384;
            borderWidth2 = borderWidth;
        } else if (($changed & 384) == 0) {
            borderWidth2 = borderWidth;
            $dirty2 |= $composer3.changed(borderWidth2) ? 256 : 128;
        } else {
            borderWidth2 = borderWidth;
        }
        int i5 = i & 8;
        if (i5 != 0) {
            $dirty2 |= 3072;
            borderColor2 = borderColor;
        } else if (($changed & 3072) == 0) {
            borderColor2 = borderColor;
            $dirty2 |= $composer3.changed(borderColor2) ? 2048 : 1024;
        } else {
            borderColor2 = borderColor;
        }
        int i6 = i & 16;
        if (i6 != 0) {
            $dirty2 |= 24576;
            j = backgroundColor;
        } else if (($changed & 24576) == 0) {
            j = backgroundColor;
            $dirty2 |= $composer3.changed(j) ? 16384 : 8192;
        } else {
            j = backgroundColor;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changedInstance(content) ? 8388608 : 4194304;
        }
        int $dirty3 = $dirty2;
        if (($dirty2 & 4727955) == 4727954 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            glowEffect3 = glowEffect;
            function3 = function0;
            $composer2 = $composer3;
            modifier3 = modifier2;
            shape3 = shape2;
            borderWidth3 = borderWidth2;
            backgroundColor3 = j;
            borderColor3 = borderColor2;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) != 0 && !$composer3.getDefaultsInvalid()) {
                $composer3.skipToGroupEnd();
                if ((i & 2) != 0) {
                    $dirty = $dirty3 & (-113);
                    glowEffect2 = glowEffect;
                    function1 = function0;
                    backgroundColor2 = j;
                } else {
                    glowEffect2 = glowEffect;
                    function1 = function0;
                    $dirty = $dirty3;
                    backgroundColor2 = j;
                }
            } else {
                if (i2 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i & 2) == 0) {
                    $dirty = $dirty3;
                } else {
                    $dirty = $dirty3 & (-113);
                    shape2 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18));
                }
                if (i4 != 0) {
                    borderWidth2 = Dp.m6622constructorimpl(1);
                }
                if (i5 != 0) {
                    borderColor2 = ColorKt.getAutoControlBorder();
                }
                if (i6 == 0) {
                    backgroundColor2 = j;
                } else {
                    backgroundColor2 = ColorKt.getAutoCardMatte();
                }
                if ((i & 32) == 0) {
                    glowEffect2 = glowEffect;
                } else {
                    glowEffect2 = false;
                }
                if (i7 == 0) {
                    function1 = function0;
                } else {
                    function1 = null;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1535169073, $dirty, -1, "com.example.ui.components.GlassCard (GlassCard.kt:38)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 2123708472, "CC(remember):GlassCard.kt#9igjgp");
            boolean glowEffect4 = glowEffect2;
            Object objRememberedValue = $composer3.rememberedValue();
            int $dirty4 = $dirty;
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableInteractionSource = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(objMutableInteractionSource);
            } else {
                objMutableInteractionSource = objRememberedValue;
            }
            MutableInteractionSource interactionSource = (MutableInteractionSource) objMutableInteractionSource;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState((!GlassCard_EixfLxg$lambda$1(PressInteractionKt.collectIsPressedAsState(interactionSource, $composer3, 6)) || function1 == null) ? 1.0f : 0.985f, AnimationSpecKt.tween$default(100, 0, null, 6, null), 0.0f, "glass_press_scale", null, $composer2, 3120, 20);
            if (function1 != null) {
                Function0<Unit> function4 = function1;
                clickModifier = ClickableKt.m255clickableO2vRcR0(Modifier.INSTANCE, interactionSource, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function4);
                function2 = function4;
            } else {
                function2 = function1;
                clickModifier = Modifier.INSTANCE;
            }
            if (Dp.m6621compareTo0680j_4(borderWidth2, Dp.m6622constructorimpl(0)) > 0) {
                borderModifier = BorderKt.m236borderxT4_qwU(Modifier.INSTANCE, borderWidth2, borderColor2, shape2);
            } else {
                borderModifier = Modifier.INSTANCE;
            }
            Modifier modifierThen = BackgroundKt.m224backgroundbw27NRU(ClipKt.clip(ScaleKt.scale(modifier2, GlassCard_EixfLxg$lambda$2(stateAnimateFloatAsState)), shape2), backgroundColor2, shape2).then(borderModifier).then(clickModifier);
            int i8 = ($dirty4 >> 12) & 7168;
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            int i9 = (i8 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifierThen);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier4 = modifier2;
            int i10 = ((i9 << 6) & 896) | 6;
            Shape shape4 = shape2;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
                $composer2.useNode();
            }
            Composer composerM3652constructorimpl = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            content.invoke(BoxScopeInstance.INSTANCE, $composer2, Integer.valueOf(((i8 >> 6) & 112) | 6));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            borderWidth3 = borderWidth2;
            backgroundColor3 = backgroundColor2;
            function3 = function2;
            modifier3 = modifier4;
            shape3 = shape4;
            glowEffect3 = glowEffect4;
            borderColor3 = borderColor2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.GlassCardKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GlassCardKt.GlassCard_EixfLxg$lambda$3(modifier3, shape3, borderWidth3, borderColor3, backgroundColor3, glowEffect3, function3, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean GlassCard_EixfLxg$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final float GlassCard_EixfLxg$lambda$2(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }
}
