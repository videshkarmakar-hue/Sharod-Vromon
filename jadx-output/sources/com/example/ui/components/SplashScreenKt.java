package com.example.ui.components;

import android.content.Context;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import coil.compose.SingletonAsyncImageKt;
import coil.request.ImageRequest;
import com.example.BuildConfig;
import com.example.R;
import com.example.data.DeveloperConfig;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SplashScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"SplashScreen", "", "onSplashFinished", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SplashScreenKt {
    static final Unit SplashScreen$lambda$9(Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        SplashScreen(function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x057f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0595 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x068e  */
    /* JADX WARN: Code duplicated, block: B:112:0x069a  */
    /* JADX WARN: Code duplicated, block: B:113:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:116:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:119:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:120:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:124:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:127:0x0a65  */
    /* JADX WARN: Code duplicated, block: B:128:0x0a6b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0ab1  */
    /* JADX WARN: Code duplicated, block: B:135:0x0ab4  */
    /* JADX WARN: Code duplicated, block: B:139:0x0c4b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0c57  */
    /* JADX WARN: Code duplicated, block: B:143:0x0c5b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0c89  */
    /* JADX WARN: Code duplicated, block: B:149:0x0c9c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0c9f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0e27  */
    /* JADX WARN: Code duplicated, block: B:64:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:68:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0423  */
    /* JADX WARN: Code duplicated, block: B:82:0x042f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0435  */
    /* JADX WARN: Code duplicated, block: B:86:0x0468  */
    /* JADX WARN: Code duplicated, block: B:89:0x047b  */
    /* JADX WARN: Code duplicated, block: B:90:0x047e  */
    /* JADX WARN: Code duplicated, block: B:94:0x053a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0546  */
    /* JADX WARN: Code duplicated, block: B:98:0x054c  */
    public static final void SplashScreen(Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Object objAnimatable$default;
        SplashScreenKt$SplashScreen$1$1 splashScreenKt$SplashScreen$1$1;
        int $dirty;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer composerM3652constructorimpl;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer composerM3652constructorimpl2;
        Composer composer;
        Composer composer2;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function3;
        Composer composerM3652constructorimpl3;
        int currentCompositeKeyHash4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function4;
        Composer composerM3652constructorimpl4;
        String str;
        int currentCompositeKeyHash5;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function5;
        Composer composerM3652constructorimpl5;
        Composer composer3;
        int currentCompositeKeyHash6;
        Function0<ComposeUiNode> constructor6;
        Composer composerM3652constructorimpl6;
        Composer composer4;
        int i2;
        final Function0<Unit> onSplashFinished = function0;
        Intrinsics.checkNotNullParameter(onSplashFinished, "onSplashFinished");
        Composer $composer2 = $composer.startRestartGroup(-417252136);
        ComposerKt.sourceInformation($composer2, "C(SplashScreen)P(1)65@2717L7,66@2745L27,68@2799L271,68@2778L292,78@3076L7759:SplashScreen.kt#qonjpd");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(onSplashFinished) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty2 |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier.Companion modifier3 = i3 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-417252136, $dirty2, -1, "com.example.ui.components.SplashScreen (SplashScreen.kt:64)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer2, -1547338989, "CC(remember):SplashScreen.kt#9igjgp");
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objAnimatable$default = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                $composer2.updateRememberedValue(objAnimatable$default);
            } else {
                objAnimatable$default = objRememberedValue;
            }
            Animatable alphaAnim = (Animatable) objAnimatable$default;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1547337017, "CC(remember):SplashScreen.kt#9igjgp");
            boolean zChangedInstance = $composer2.changedInstance(alphaAnim) | (($dirty2 & 14) == 4);
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                splashScreenKt$SplashScreen$1$1 = new SplashScreenKt$SplashScreen$1$1(alphaAnim, onSplashFinished, null);
                $composer2.updateRememberedValue(splashScreenKt$SplashScreen$1$1);
            } else {
                splashScreenKt$SplashScreen$1$1 = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) splashScreenKt$SplashScreen$1$1, $composer2, 6);
            Modifier modifierBackground$default = BackgroundKt.background$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), ColorKt.getFadeBlackBrush(), null, 0.0f, 6, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Modifier modifier4 = modifier3;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifierBackground$default);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor7);
            } else {
                $composer2.useNode();
            }
            Composer composerM3652constructorimpl7 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl7.getInserting()) {
                $dirty = $dirty2;
            } else {
                $dirty = $dirty2;
                if (!Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int i6 = ((48 >> 6) & 112) | 6;
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 625993981, "C84@3237L6662,238@9948L881:SplashScreen.kt#qonjpd");
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.Vertical center2 = Arrangement.INSTANCE.getCenter();
                Modifier modifierM672paddingVpY3zN4$default = PaddingKt.m672paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(AlphaKt.alpha(Modifier.INSTANCE, ((Number) alphaAnim.getValue()).floatValue()), 0.0f, 1, null), Dp.m6622constructorimpl(24), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center2, centerHorizontally, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer2, modifierM672paddingVpY3zN4$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i7 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function1 = constructor;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer2.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i9 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 364361433, "C93@3627L5258,208@8899L41,211@9045L844:SplashScreen.kt#qonjpd");
                Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(26))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(26))), Dp.m6622constructorimpl(24), Dp.m6622constructorimpl(32));
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i10 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor2;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer2.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl2.getInserting()) {
                    composer = $composer2;
                } else {
                    composer = $composer2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = (i10 >> 6) & 14;
                    composer2 = composer;
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i12 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -469143413, "C102@4041L4830:SplashScreen.kt#qonjpd");
                    Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                    Arrangement.Vertical center4 = Arrangement.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Modifier modifier5 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(center4, centerHorizontally2, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifier5);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i13 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function3 = constructor3;
                        composer2.createNode(function3);
                    } else {
                        function3 = constructor3;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash4);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i14 = (i13 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i15 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 221358897, "C107@4275L1049,128@5346L41,133@5541L10,131@5444L434,142@5900L40,146@6077L10,144@5962L460,155@6444L41,159@6647L10,157@6507L475,168@7004L41,178@7496L164,182@7713L40,171@7140L1713:SplashScreen.kt#qonjpd");
                    Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(88)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(22))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(22)));
                    Alignment center5 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierM236borderxT4_qwU);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int i16 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function4 = constructor4;
                        composer2.createNode(function4);
                    } else {
                        function4 = constructor4;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl4.getInserting()) {
                        str = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                    } else {
                        str = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                        if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i17 = (i16 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i18 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1023764448, "C120@4960L41,121@5039L41,115@4681L621:SplashScreen.kt#qonjpd");
                        SingletonAsyncImageKt.m6952AsyncImageVb_qNX0(new ImageRequest.Builder(context).data(DeveloperConfig.APP_ICON_URL).crossfade(true).build(), "Sharodiya Vromon Logo", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(68)), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), null, null, null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, composer2, 432, 6, 64480);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(24)), composer2, 6);
                        TextKt.m2693Text4IGK_g(DeveloperConfig.BENGALI_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(32), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), composer2, 6);
                        TextKt.m2693Text4IGK_g("Kolkata Durga Puja Parikrama", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(14.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.3d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), composer2, 6);
                        TextKt.m2693Text4IGK_g("Beautiful pandals.\nSacred culture.\nBetter journeys.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(20), null, null, null, 0, 0, null, 16646136, null), composer2, 6, 0, 65022);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(30)), composer2, 6);
                        String str2 = str;
                        onSplashFinished = function0;
                        Composer composer5 = composer;
                        ButtonKt.Button(onSplashFinished, TestTagKt.testTag(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), Dp.m6622constructorimpl(50)), "splash_get_started_button"), false, RoundedCornerShapeKt.getCircleShape(), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getPillButtonBackground(), ColorKt.getPillButtonText(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12), ButtonDefaults.INSTANCE.m1810buttonElevationR_JCAzs(Dp.m6622constructorimpl(6), 0.0f, 0.0f, 0.0f, 0.0f, composer2, (ButtonDefaults.$stable << 15) | 6, 30), null, null, null, ComposableSingletons$SplashScreenKt.INSTANCE.m6991getLambda$330947648$app(), composer2, ($dirty & 14) | 805306416, 452);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), $composer2, 6);
                        Arrangement.Horizontal horizontalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Modifier modifier6 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_4, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str2);
                        currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap6 = $composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer2, modifier6);
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int i19 = ((((432 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function5 = constructor5;
                            $composer2.createNode(function5);
                        } else {
                            function5 = constructor5;
                            $composer2.useNode();
                        }
                        composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3652constructorimpl5.getInserting()) {
                            composer3 = $composer2;
                        } else {
                            composer3 = $composer2;
                            if (!Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                            }
                            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                            int i20 = (i19 >> 6) & 14;
                            Composer composer6 = composer3;
                            ComposerKt.sourceInformationMarkerStart(composer6, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i21 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer6, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                            BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer6, 0);
                            BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer6, 0);
                            BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer6, 0);
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
                            Modifier modifierM674paddingqDBjuR0$default = PaddingKt.m674paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally3, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str2);
                            currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap7 = $composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default);
                            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                            int i22 = ((((384 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                $composer2.createNode(constructor6);
                            } else {
                                $composer2.useNode();
                            }
                            composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                            Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3652constructorimpl6.getInserting()) {
                                composer4 = $composer2;
                                i2 = 384;
                            } else {
                                composer4 = $composer2;
                                i2 = 384;
                                if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                }
                                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                                int i23 = (i22 >> 6) & 14;
                                Composer composer7 = composer4;
                                ComposerKt.sourceInformationMarkerStart(composer7, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                int i24 = ((i2 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer7, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                                TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getLabelSmall();
                                long emberOrangeBright = ColorKt.getEmberOrangeBright();
                                TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall, Color.m4157copywmQWz5c(emberOrangeBright, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer7, 6, 0, 65534);
                                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer7, 6);
                                TextStyle labelSmall2 = MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getLabelSmall();
                                long textSecondary = ColorKt.getTextSecondary();
                                TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall2, Color.m4157copywmQWz5c(textSecondary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer7, 6, 0, 65534);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                modifier2 = modifier4;
                            }
                            composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                            composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash7);
                            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                            int i25 = (i22 >> 6) & 14;
                            Composer composer8 = composer4;
                            ComposerKt.sourceInformationMarkerStart(composer8, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                            int i26 = ((i2 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer8, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                            TextStyle labelSmall3 = MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getLabelSmall();
                            long emberOrangeBright2 = ColorKt.getEmberOrangeBright();
                            TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall3, Color.m4157copywmQWz5c(emberOrangeBright2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright2) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright2) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer8, 6, 0, 65534);
                            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer8, 6);
                            TextStyle labelSmall4 = MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getLabelSmall();
                            long textSecondary2 = ColorKt.getTextSecondary();
                            TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall4, Color.m4157copywmQWz5c(textSecondary2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary2) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary2) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer8, 6, 0, 65534);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier2 = modifier4;
                        }
                        composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash6);
                        Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i27 = (i19 >> 6) & 14;
                        Composer composer9 = composer3;
                        ComposerKt.sourceInformationMarkerStart(composer9, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        int i28 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer9, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer9, 0);
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer9, 0);
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer9, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        Alignment.Horizontal centerHorizontally4 = Alignment.INSTANCE.getCenterHorizontally();
                        Modifier modifierM674paddingqDBjuR0$default2 = PaddingKt.m674paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                        ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally4, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str2);
                        currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap8 = $composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default2);
                        constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        int i29 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(constructor6);
                        } else {
                            $composer2.useNode();
                        }
                        composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3652constructorimpl6.getInserting()) {
                            composer4 = $composer2;
                            i2 = 384;
                            if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                            }
                            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                            int i210 = (i29 >> 6) & 14;
                            Composer composer10 = composer4;
                            ComposerKt.sourceInformationMarkerStart(composer10, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                            int i211 = ((i2 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer10, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                            TextStyle labelSmall5 = MaterialTheme.INSTANCE.getTypography(composer10, MaterialTheme.$stable).getLabelSmall();
                            long emberOrangeBright3 = ColorKt.getEmberOrangeBright();
                            TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall5, Color.m4157copywmQWz5c(emberOrangeBright3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright3) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright3) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer10, 6, 0, 65534);
                            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer10, 6);
                            TextStyle labelSmall6 = MaterialTheme.INSTANCE.getTypography(composer10, MaterialTheme.$stable).getLabelSmall();
                            long textSecondary3 = ColorKt.getTextSecondary();
                            TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall6, Color.m4157copywmQWz5c(textSecondary3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary3) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary3) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer10, 6, 0, 65534);
                            ComposerKt.sourceInformationMarkerEnd(composer10);
                            ComposerKt.sourceInformationMarkerEnd(composer10);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier2 = modifier4;
                        } else {
                            composer4 = $composer2;
                            i2 = 384;
                        }
                        composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                        composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash8);
                        Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                        int i212 = (i29 >> 6) & 14;
                        Composer composer11 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer11, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                        int i213 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer11, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                        TextStyle labelSmall7 = MaterialTheme.INSTANCE.getTypography(composer11, MaterialTheme.$stable).getLabelSmall();
                        long emberOrangeBright4 = ColorKt.getEmberOrangeBright();
                        TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall7, Color.m4157copywmQWz5c(emberOrangeBright4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright4) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright4) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer11, 6, 0, 65534);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer11, 6);
                        TextStyle labelSmall8 = MaterialTheme.INSTANCE.getTypography(composer11, MaterialTheme.$stable).getLabelSmall();
                        long textSecondary4 = ColorKt.getTextSecondary();
                        TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall8, Color.m4157copywmQWz5c(textSecondary4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary4) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary4) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer11, 6, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer11);
                        ComposerKt.sourceInformationMarkerEnd(composer11);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier4;
                    }
                    composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash5);
                    Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i110 = (i16 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i111 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1023764448, "C120@4960L41,121@5039L41,115@4681L621:SplashScreen.kt#qonjpd");
                    SingletonAsyncImageKt.m6952AsyncImageVb_qNX0(new ImageRequest.Builder(context).data(DeveloperConfig.APP_ICON_URL).crossfade(true).build(), "Sharodiya Vromon Logo", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(68)), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), null, null, null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, composer2, 432, 6, 64480);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(24)), composer2, 6);
                    TextKt.m2693Text4IGK_g(DeveloperConfig.BENGALI_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(32), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), composer2, 6);
                    TextKt.m2693Text4IGK_g("Kolkata Durga Puja Parikrama", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(14.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.3d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), composer2, 6);
                    TextKt.m2693Text4IGK_g("Beautiful pandals.\nSacred culture.\nBetter journeys.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(20), null, null, null, 0, 0, null, 16646136, null), composer2, 6, 0, 65022);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(30)), composer2, 6);
                    String str3 = str;
                    onSplashFinished = function0;
                    Composer composer12 = composer;
                    ButtonKt.Button(onSplashFinished, TestTagKt.testTag(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), Dp.m6622constructorimpl(50)), "splash_get_started_button"), false, RoundedCornerShapeKt.getCircleShape(), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getPillButtonBackground(), ColorKt.getPillButtonText(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12), ButtonDefaults.INSTANCE.m1810buttonElevationR_JCAzs(Dp.m6622constructorimpl(6), 0.0f, 0.0f, 0.0f, 0.0f, composer2, (ButtonDefaults.$stable << 15) | 6, 30), null, null, null, ComposableSingletons$SplashScreenKt.INSTANCE.m6991getLambda$330947648$app(), composer2, ($dirty & 14) | 805306416, 452);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer12.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), $composer2, 6);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier7 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_5, centerVertically2, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str3);
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap9 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier($composer2, modifier7);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int i112 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function5 = constructor5;
                        $composer2.createNode(function5);
                    } else {
                        function5 = constructor5;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl5.getInserting()) {
                        composer3 = $composer2;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        int i214 = (i112 >> 6) & 14;
                        Composer composer13 = composer3;
                        ComposerKt.sourceInformationMarkerStart(composer13, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        int i215 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer13, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer13, 0);
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer13, 0);
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer13, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        Alignment.Horizontal centerHorizontally5 = Alignment.INSTANCE.getCenterHorizontally();
                        Modifier modifierM674paddingqDBjuR0$default3 = PaddingKt.m674paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                        ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally5, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str3);
                        currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap10 = $composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default3);
                        constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        int i216 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(constructor6);
                        } else {
                            $composer2.useNode();
                        }
                        composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3652constructorimpl6.getInserting()) {
                            composer4 = $composer2;
                            i2 = 384;
                            if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                            }
                            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                            int i217 = (i216 >> 6) & 14;
                            Composer composer14 = composer4;
                            ComposerKt.sourceInformationMarkerStart(composer14, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                            int i218 = ((i2 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer14, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                            TextStyle labelSmall9 = MaterialTheme.INSTANCE.getTypography(composer14, MaterialTheme.$stable).getLabelSmall();
                            long emberOrangeBright5 = ColorKt.getEmberOrangeBright();
                            TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall9, Color.m4157copywmQWz5c(emberOrangeBright5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright5) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright5) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer14, 6, 0, 65534);
                            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer14, 6);
                            TextStyle labelSmall10 = MaterialTheme.INSTANCE.getTypography(composer14, MaterialTheme.$stable).getLabelSmall();
                            long textSecondary5 = ColorKt.getTextSecondary();
                            TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall10, Color.m4157copywmQWz5c(textSecondary5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary5) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary5) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer14, 6, 0, 65534);
                            ComposerKt.sourceInformationMarkerEnd(composer14);
                            ComposerKt.sourceInformationMarkerEnd(composer14);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier2 = modifier4;
                        } else {
                            composer4 = $composer2;
                            i2 = 384;
                        }
                        composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                        composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash10);
                        Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                        int i219 = (i216 >> 6) & 14;
                        Composer composer15 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer15, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                        int i2110 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer15, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                        TextStyle labelSmall11 = MaterialTheme.INSTANCE.getTypography(composer15, MaterialTheme.$stable).getLabelSmall();
                        long emberOrangeBright6 = ColorKt.getEmberOrangeBright();
                        TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11, Color.m4157copywmQWz5c(emberOrangeBright6, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright6) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright6) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright6) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright6) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer15, 6, 0, 65534);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer15, 6);
                        TextStyle labelSmall12 = MaterialTheme.INSTANCE.getTypography(composer15, MaterialTheme.$stable).getLabelSmall();
                        long textSecondary6 = ColorKt.getTextSecondary();
                        TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall12, Color.m4157copywmQWz5c(textSecondary6, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary6) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary6) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary6) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary6) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer15, 6, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer15);
                        ComposerKt.sourceInformationMarkerEnd(composer15);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier4;
                    } else {
                        composer3 = $composer2;
                    }
                    composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash9);
                    Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2111 = (i112 >> 6) & 14;
                    Composer composer16 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer16, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    int i2112 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer16, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer16, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer16, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer16, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer16);
                    ComposerKt.sourceInformationMarkerEnd(composer16);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Alignment.Horizontal centerHorizontally6 = Alignment.INSTANCE.getCenterHorizontally();
                    Modifier modifierM674paddingqDBjuR0$default4 = PaddingKt.m674paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally6, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str3);
                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap11 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default4);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int i2113 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(constructor6);
                    } else {
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl6.getInserting()) {
                        composer4 = $composer2;
                        i2 = 384;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                        int i2114 = (i2113 >> 6) & 14;
                        Composer composer17 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer17, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                        int i2115 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer17, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                        TextStyle labelSmall13 = MaterialTheme.INSTANCE.getTypography(composer17, MaterialTheme.$stable).getLabelSmall();
                        long emberOrangeBright7 = ColorKt.getEmberOrangeBright();
                        TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall13, Color.m4157copywmQWz5c(emberOrangeBright7, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright7) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright7) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright7) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright7) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer17, 6, 0, 65534);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer17, 6);
                        TextStyle labelSmall14 = MaterialTheme.INSTANCE.getTypography(composer17, MaterialTheme.$stable).getLabelSmall();
                        long textSecondary7 = ColorKt.getTextSecondary();
                        TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall14, Color.m4157copywmQWz5c(textSecondary7, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary7) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary7) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary7) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary7) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer17, 6, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer17);
                        ComposerKt.sourceInformationMarkerEnd(composer17);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier4;
                    } else {
                        composer4 = $composer2;
                        i2 = 384;
                    }
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash11);
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2116 = (i2113 >> 6) & 14;
                    Composer composer18 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer18, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                    int i2117 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer18, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                    TextStyle labelSmall15 = MaterialTheme.INSTANCE.getTypography(composer18, MaterialTheme.$stable).getLabelSmall();
                    long emberOrangeBright8 = ColorKt.getEmberOrangeBright();
                    TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall15, Color.m4157copywmQWz5c(emberOrangeBright8, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright8) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright8) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright8) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright8) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer18, 6, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer18, 6);
                    TextStyle labelSmall16 = MaterialTheme.INSTANCE.getTypography(composer18, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary8 = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall16, Color.m4157copywmQWz5c(textSecondary8, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary8) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary8) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary8) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary8) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer18, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                }
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash3);
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i113 = (i10 >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                int i114 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -469143413, "C102@4041L4830:SplashScreen.kt#qonjpd");
                Alignment.Horizontal centerHorizontally7 = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.Vertical center6 = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier8 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(center6, centerHorizontally7, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap12 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer2, modifier8);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i115 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function3 = constructor3;
                    composer2.createNode(function3);
                } else {
                    function3 = constructor3;
                    composer2.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting()) {
                }
                composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash12);
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                int i116 = (i115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
                int i117 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 221358897, "C107@4275L1049,128@5346L41,133@5541L10,131@5444L434,142@5900L40,146@6077L10,144@5962L460,155@6444L41,159@6647L10,157@6507L475,168@7004L41,178@7496L164,182@7713L40,171@7140L1713:SplashScreen.kt#qonjpd");
                Modifier modifierM236borderxT4_qwU2 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(88)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(22))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(22)));
                Alignment center7 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center7, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap13 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composer2, modifierM236borderxT4_qwU2);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i118 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function4 = constructor4;
                    composer2.createNode(function4);
                } else {
                    function4 = constructor4;
                    composer2.useNode();
                }
                composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl4.getInserting()) {
                    str = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                    if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    int i119 = (i118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i1110 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1023764448, "C120@4960L41,121@5039L41,115@4681L621:SplashScreen.kt#qonjpd");
                    SingletonAsyncImageKt.m6952AsyncImageVb_qNX0(new ImageRequest.Builder(context).data(DeveloperConfig.APP_ICON_URL).crossfade(true).build(), "Sharodiya Vromon Logo", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(68)), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), null, null, null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, composer2, 432, 6, 64480);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(24)), composer2, 6);
                    TextKt.m2693Text4IGK_g(DeveloperConfig.BENGALI_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(32), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), composer2, 6);
                    TextKt.m2693Text4IGK_g("Kolkata Durga Puja Parikrama", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(14.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.3d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), composer2, 6);
                    TextKt.m2693Text4IGK_g("Beautiful pandals.\nSacred culture.\nBetter journeys.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(20), null, null, null, 0, 0, null, 16646136, null), composer2, 6, 0, 65022);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(30)), composer2, 6);
                    String str4 = str;
                    onSplashFinished = function0;
                    Composer composer19 = composer;
                    ButtonKt.Button(onSplashFinished, TestTagKt.testTag(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), Dp.m6622constructorimpl(50)), "splash_get_started_button"), false, RoundedCornerShapeKt.getCircleShape(), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getPillButtonBackground(), ColorKt.getPillButtonText(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12), ButtonDefaults.INSTANCE.m1810buttonElevationR_JCAzs(Dp.m6622constructorimpl(6), 0.0f, 0.0f, 0.0f, 0.0f, composer2, (ButtonDefaults.$stable << 15) | 6, 30), null, null, null, ComposableSingletons$SplashScreenKt.INSTANCE.m6991getLambda$330947648$app(), composer2, ($dirty & 14) | 805306416, 452);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer19.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer19);
                    ComposerKt.sourceInformationMarkerEnd(composer19);
                    ComposerKt.sourceInformationMarkerEnd(composer19);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), $composer2, 6);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_6 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier9 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_6, centerVertically3, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str4);
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap14 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier($composer2, modifier9);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int i1111 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function5 = constructor5;
                        $composer2.createNode(function5);
                    } else {
                        function5 = constructor5;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl5.getInserting()) {
                        composer3 = $composer2;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                        int i2118 = (i1111 >> 6) & 14;
                        Composer composer110 = composer3;
                        ComposerKt.sourceInformationMarkerStart(composer110, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                        int i2119 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer110, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer110, 0);
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer110, 0);
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer110, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer110);
                        ComposerKt.sourceInformationMarkerEnd(composer110);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        Alignment.Horizontal centerHorizontally8 = Alignment.INSTANCE.getCenterHorizontally();
                        Modifier modifierM674paddingqDBjuR0$default5 = PaddingKt.m674paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                        ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally8, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str4);
                        currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap15 = $composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default5);
                        constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        int i21110 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(constructor6);
                        } else {
                            $composer2.useNode();
                        }
                        composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3652constructorimpl6.getInserting()) {
                            composer4 = $composer2;
                            i2 = 384;
                            if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                            }
                            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                            int i21111 = (i21110 >> 6) & 14;
                            Composer composer111 = composer4;
                            ComposerKt.sourceInformationMarkerStart(composer111, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
                            int i21112 = ((i2 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer111, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                            TextStyle labelSmall17 = MaterialTheme.INSTANCE.getTypography(composer111, MaterialTheme.$stable).getLabelSmall();
                            long emberOrangeBright9 = ColorKt.getEmberOrangeBright();
                            TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall17, Color.m4157copywmQWz5c(emberOrangeBright9, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright9) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright9) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright9) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright9) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer111, 6, 0, 65534);
                            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer111, 6);
                            TextStyle labelSmall18 = MaterialTheme.INSTANCE.getTypography(composer111, MaterialTheme.$stable).getLabelSmall();
                            long textSecondary9 = ColorKt.getTextSecondary();
                            TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall18, Color.m4157copywmQWz5c(textSecondary9, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary9) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary9) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary9) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary9) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer111, 6, 0, 65534);
                            ComposerKt.sourceInformationMarkerEnd(composer111);
                            ComposerKt.sourceInformationMarkerEnd(composer111);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier2 = modifier4;
                        } else {
                            composer4 = $composer2;
                            i2 = 384;
                        }
                        composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                        composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash15);
                        Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                        int i21113 = (i21110 >> 6) & 14;
                        Composer composer112 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer112, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
                        int i21114 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer112, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                        TextStyle labelSmall19 = MaterialTheme.INSTANCE.getTypography(composer112, MaterialTheme.$stable).getLabelSmall();
                        long emberOrangeBright10 = ColorKt.getEmberOrangeBright();
                        TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall19, Color.m4157copywmQWz5c(emberOrangeBright10, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright10) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright10) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright10) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright10) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer112, 6, 0, 65534);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer112, 6);
                        TextStyle labelSmall110 = MaterialTheme.INSTANCE.getTypography(composer112, MaterialTheme.$stable).getLabelSmall();
                        long textSecondary10 = ColorKt.getTextSecondary();
                        TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall110, Color.m4157copywmQWz5c(textSecondary10, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary10) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary10) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary10) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary10) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer112, 6, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer112);
                        ComposerKt.sourceInformationMarkerEnd(composer112);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier4;
                    } else {
                        composer3 = $composer2;
                    }
                    composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash14);
                    Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21115 = (i1111 >> 6) & 14;
                    Composer composer113 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer113, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                    int i21116 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer113, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer113, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer113, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer113, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer113);
                    ComposerKt.sourceInformationMarkerEnd(composer113);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Alignment.Horizontal centerHorizontally9 = Alignment.INSTANCE.getCenterHorizontally();
                    Modifier modifierM674paddingqDBjuR0$default6 = PaddingKt.m674paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally9, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str4);
                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap16 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default6);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int i21117 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(constructor6);
                    } else {
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl6.getInserting()) {
                        composer4 = $composer2;
                        i2 = 384;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                        int i21118 = (i21117 >> 6) & 14;
                        Composer composer114 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer114, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
                        int i21119 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer114, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                        TextStyle labelSmall111 = MaterialTheme.INSTANCE.getTypography(composer114, MaterialTheme.$stable).getLabelSmall();
                        long emberOrangeBright11 = ColorKt.getEmberOrangeBright();
                        TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall111, Color.m4157copywmQWz5c(emberOrangeBright11, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright11) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright11) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright11) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright11) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer114, 6, 0, 65534);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer114, 6);
                        TextStyle labelSmall112 = MaterialTheme.INSTANCE.getTypography(composer114, MaterialTheme.$stable).getLabelSmall();
                        long textSecondary11 = ColorKt.getTextSecondary();
                        TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall112, Color.m4157copywmQWz5c(textSecondary11, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary11) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary11) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary11) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary11) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer114, 6, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer114);
                        ComposerKt.sourceInformationMarkerEnd(composer114);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier4;
                    } else {
                        composer4 = $composer2;
                        i2 = 384;
                    }
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash16);
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211110 = (i21117 >> 6) & 14;
                    Composer composer115 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer115, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
                    int i211111 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer115, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                    TextStyle labelSmall113 = MaterialTheme.INSTANCE.getTypography(composer115, MaterialTheme.$stable).getLabelSmall();
                    long emberOrangeBright12 = ColorKt.getEmberOrangeBright();
                    TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall113, Color.m4157copywmQWz5c(emberOrangeBright12, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright12) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright12) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright12) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright12) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer115, 6, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer115, 6);
                    TextStyle labelSmall114 = MaterialTheme.INSTANCE.getTypography(composer115, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary12 = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall114, Color.m4157copywmQWz5c(textSecondary12, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary12) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary12) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary12) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary12) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer115, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer115);
                    ComposerKt.sourceInformationMarkerEnd(composer115);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                } else {
                    str = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                }
                composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash13);
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                int i1112 = (i118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                int i1113 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1023764448, "C120@4960L41,121@5039L41,115@4681L621:SplashScreen.kt#qonjpd");
                SingletonAsyncImageKt.m6952AsyncImageVb_qNX0(new ImageRequest.Builder(context).data(DeveloperConfig.APP_ICON_URL).crossfade(true).build(), "Sharodiya Vromon Logo", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(68)), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), null, null, null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, composer2, 432, 6, 64480);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(24)), composer2, 6);
                TextKt.m2693Text4IGK_g(DeveloperConfig.BENGALI_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(32), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), composer2, 6);
                TextKt.m2693Text4IGK_g("Kolkata Durga Puja Parikrama", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(14.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.3d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), composer2, 6);
                TextKt.m2693Text4IGK_g("Beautiful pandals.\nSacred culture.\nBetter journeys.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(20), null, null, null, 0, 0, null, 16646136, null), composer2, 6, 0, 65022);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(30)), composer2, 6);
                String str5 = str;
                onSplashFinished = function0;
                Composer composer116 = composer;
                ButtonKt.Button(onSplashFinished, TestTagKt.testTag(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), Dp.m6622constructorimpl(50)), "splash_get_started_button"), false, RoundedCornerShapeKt.getCircleShape(), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getPillButtonBackground(), ColorKt.getPillButtonText(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12), ButtonDefaults.INSTANCE.m1810buttonElevationR_JCAzs(Dp.m6622constructorimpl(6), 0.0f, 0.0f, 0.0f, 0.0f, composer2, (ButtonDefaults.$stable << 15) | 6, 30), null, null, null, ComposableSingletons$SplashScreenKt.INSTANCE.m6991getLambda$330947648$app(), composer2, ($dirty & 14) | 805306416, 452);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer116.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer116);
                ComposerKt.sourceInformationMarkerEnd(composer116);
                ComposerKt.sourceInformationMarkerEnd(composer116);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), $composer2, 6);
                Arrangement.Horizontal horizontalM550spacedBy0680j_7 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier10 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_7, centerVertically4, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str5);
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap17 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier($composer2, modifier10);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i1114 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function5 = constructor5;
                    $composer2.createNode(function5);
                } else {
                    function5 = constructor5;
                    $composer2.useNode();
                }
                composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl5.getInserting()) {
                    composer3 = $composer2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211112 = (i1114 >> 6) & 14;
                    Composer composer117 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer117, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                    int i211113 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer117, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer117, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer117, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer117, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer117);
                    ComposerKt.sourceInformationMarkerEnd(composer117);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Alignment.Horizontal centerHorizontally10 = Alignment.INSTANCE.getCenterHorizontally();
                    Modifier modifierM674paddingqDBjuR0$default7 = PaddingKt.m674paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy10 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally10, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str5);
                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap18 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default7);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int i211114 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(constructor6);
                    } else {
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl6.getInserting()) {
                        composer4 = $composer2;
                        i2 = 384;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                        int i211115 = (i211114 >> 6) & 14;
                        Composer composer118 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer118, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance16 = ColumnScopeInstance.INSTANCE;
                        int i211116 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer118, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                        TextStyle labelSmall115 = MaterialTheme.INSTANCE.getTypography(composer118, MaterialTheme.$stable).getLabelSmall();
                        long emberOrangeBright13 = ColorKt.getEmberOrangeBright();
                        TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall115, Color.m4157copywmQWz5c(emberOrangeBright13, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright13) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright13) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright13) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright13) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer118, 6, 0, 65534);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer118, 6);
                        TextStyle labelSmall116 = MaterialTheme.INSTANCE.getTypography(composer118, MaterialTheme.$stable).getLabelSmall();
                        long textSecondary13 = ColorKt.getTextSecondary();
                        TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall116, Color.m4157copywmQWz5c(textSecondary13, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary13) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary13) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary13) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary13) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer118, 6, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer118);
                        ComposerKt.sourceInformationMarkerEnd(composer118);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier4;
                    } else {
                        composer4 = $composer2;
                        i2 = 384;
                    }
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash18);
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211117 = (i211114 >> 6) & 14;
                    Composer composer119 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer119, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance17 = ColumnScopeInstance.INSTANCE;
                    int i211118 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer119, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                    TextStyle labelSmall117 = MaterialTheme.INSTANCE.getTypography(composer119, MaterialTheme.$stable).getLabelSmall();
                    long emberOrangeBright14 = ColorKt.getEmberOrangeBright();
                    TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall117, Color.m4157copywmQWz5c(emberOrangeBright14, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright14) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright14) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright14) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright14) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer119, 6, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer119, 6);
                    TextStyle labelSmall118 = MaterialTheme.INSTANCE.getTypography(composer119, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary14 = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall118, Color.m4157copywmQWz5c(textSecondary14, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary14) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary14) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary14) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary14) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer119, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer119);
                    ComposerKt.sourceInformationMarkerEnd(composer119);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                } else {
                    composer3 = $composer2;
                }
                composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash17);
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                int i211119 = (i1114 >> 6) & 14;
                Composer composer1110 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer1110, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                int i2111110 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer1110, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer1110, 0);
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer1110, 0);
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer1110, 0);
                ComposerKt.sourceInformationMarkerEnd(composer1110);
                ComposerKt.sourceInformationMarkerEnd(composer1110);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Alignment.Horizontal centerHorizontally11 = Alignment.INSTANCE.getCenterHorizontally();
                Modifier modifierM674paddingqDBjuR0$default8 = PaddingKt.m674paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy11 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally11, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str5);
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap19 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default8);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i2111111 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor6);
                } else {
                    $composer2.useNode();
                }
                composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl6.getInserting()) {
                    composer4 = $composer2;
                    i2 = 384;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2111112 = (i2111111 >> 6) & 14;
                    Composer composer1111 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer1111, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance18 = ColumnScopeInstance.INSTANCE;
                    int i2111113 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer1111, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                    TextStyle labelSmall119 = MaterialTheme.INSTANCE.getTypography(composer1111, MaterialTheme.$stable).getLabelSmall();
                    long emberOrangeBright15 = ColorKt.getEmberOrangeBright();
                    TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall119, Color.m4157copywmQWz5c(emberOrangeBright15, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright15) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright15) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright15) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright15) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer1111, 6, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer1111, 6);
                    TextStyle labelSmall1110 = MaterialTheme.INSTANCE.getTypography(composer1111, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary15 = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1110, Color.m4157copywmQWz5c(textSecondary15, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary15) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary15) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary15) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary15) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer1111, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer1111);
                    ComposerKt.sourceInformationMarkerEnd(composer1111);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                } else {
                    composer4 = $composer2;
                    i2 = 384;
                }
                composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash19);
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                int i2111114 = (i2111111 >> 6) & 14;
                Composer composer1112 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer1112, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance19 = ColumnScopeInstance.INSTANCE;
                int i2111115 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer1112, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                TextStyle labelSmall1111 = MaterialTheme.INSTANCE.getTypography(composer1112, MaterialTheme.$stable).getLabelSmall();
                long emberOrangeBright16 = ColorKt.getEmberOrangeBright();
                TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1111, Color.m4157copywmQWz5c(emberOrangeBright16, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright16) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright16) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright16) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright16) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer1112, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer1112, 6);
                TextStyle labelSmall1112 = MaterialTheme.INSTANCE.getTypography(composer1112, MaterialTheme.$stable).getLabelSmall();
                long textSecondary16 = ColorKt.getTextSecondary();
                TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1112, Color.m4157copywmQWz5c(textSecondary16, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary16) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary16) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary16) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary16) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer1112, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer1112);
                ComposerKt.sourceInformationMarkerEnd(composer1112);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier4;
            }
            composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
            composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash);
            Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i30 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i31 = ((48 >> 6) & 112) | 6;
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 625993981, "C84@3237L6662,238@9948L881:SplashScreen.kt#qonjpd");
            Alignment.Horizontal centerHorizontally12 = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.Vertical center8 = Arrangement.INSTANCE.getCenter();
            Modifier modifierM672paddingVpY3zN4$default2 = PaddingKt.m672paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(AlphaKt.alpha(Modifier.INSTANCE, ((Number) alphaAnim.getValue()).floatValue()), 0.0f, 1, null), Dp.m6622constructorimpl(24), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy12 = ColumnKt.columnMeasurePolicy(center8, centerHorizontally12, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap20 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier20 = ComposedModifierKt.materializeModifier($composer2, modifierM672paddingVpY3zN4$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i32 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
                $composer2.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap20, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash20 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash20);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier20, ComposeUiNode.INSTANCE.getSetModifier());
            int i33 = (i32 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance20 = ColumnScopeInstance.INSTANCE;
            int i34 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 364361433, "C93@3627L5258,208@8899L41,211@9045L844:SplashScreen.kt#qonjpd");
            Modifier modifierM671paddingVpY3zN5 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(26))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(26))), Dp.m6622constructorimpl(24), Dp.m6622constructorimpl(32));
            Alignment center9 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center9, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap21 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier21 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i120 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor2;
                $composer2.createNode(function2);
            } else {
                function2 = constructor2;
                $composer2.useNode();
            }
            composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap21, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash21 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl2.getInserting()) {
                composer = $composer2;
                if (!Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier21, ComposeUiNode.INSTANCE.getSetModifier());
                int i1115 = (i120 >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                int i1116 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -469143413, "C102@4041L4830:SplashScreen.kt#qonjpd");
                Alignment.Horizontal centerHorizontally13 = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.Vertical center10 = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier11 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy13 = ColumnKt.columnMeasurePolicy(center10, centerHorizontally13, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap110 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composer2, modifier11);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i1117 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function3 = constructor3;
                    composer2.createNode(function3);
                } else {
                    function3 = constructor3;
                    composer2.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting()) {
                }
                composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash110);
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                int i1118 = (i1117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance110 = ColumnScopeInstance.INSTANCE;
                int i1119 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 221358897, "C107@4275L1049,128@5346L41,133@5541L10,131@5444L434,142@5900L40,146@6077L10,144@5962L460,155@6444L41,159@6647L10,157@6507L475,168@7004L41,178@7496L164,182@7713L40,171@7140L1713:SplashScreen.kt#qonjpd");
                Modifier modifierM236borderxT4_qwU3 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(88)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(22))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(22)));
                Alignment center11 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center11, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap111 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composer2, modifierM236borderxT4_qwU3);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i1120 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function4 = constructor4;
                    composer2.createNode(function4);
                } else {
                    function4 = constructor4;
                    composer2.useNode();
                }
                composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl4.getInserting()) {
                    str = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                    if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11110 = (i1120 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    int i11111 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1023764448, "C120@4960L41,121@5039L41,115@4681L621:SplashScreen.kt#qonjpd");
                    SingletonAsyncImageKt.m6952AsyncImageVb_qNX0(new ImageRequest.Builder(context).data(DeveloperConfig.APP_ICON_URL).crossfade(true).build(), "Sharodiya Vromon Logo", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(68)), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), null, null, null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, composer2, 432, 6, 64480);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(24)), composer2, 6);
                    TextKt.m2693Text4IGK_g(DeveloperConfig.BENGALI_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(32), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), composer2, 6);
                    TextKt.m2693Text4IGK_g("Kolkata Durga Puja Parikrama", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(14.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.3d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), composer2, 6);
                    TextKt.m2693Text4IGK_g("Beautiful pandals.\nSacred culture.\nBetter journeys.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(20), null, null, null, 0, 0, null, 16646136, null), composer2, 6, 0, 65022);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(30)), composer2, 6);
                    String str6 = str;
                    onSplashFinished = function0;
                    Composer composer1113 = composer;
                    ButtonKt.Button(onSplashFinished, TestTagKt.testTag(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), Dp.m6622constructorimpl(50)), "splash_get_started_button"), false, RoundedCornerShapeKt.getCircleShape(), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getPillButtonBackground(), ColorKt.getPillButtonText(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12), ButtonDefaults.INSTANCE.m1810buttonElevationR_JCAzs(Dp.m6622constructorimpl(6), 0.0f, 0.0f, 0.0f, 0.0f, composer2, (ButtonDefaults.$stable << 15) | 6, 30), null, null, null, ComposableSingletons$SplashScreenKt.INSTANCE.m6991getLambda$330947648$app(), composer2, ($dirty & 14) | 805306416, 452);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer1113.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer1113);
                    ComposerKt.sourceInformationMarkerEnd(composer1113);
                    ComposerKt.sourceInformationMarkerEnd(composer1113);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), $composer2, 6);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_8 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier12 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_8, centerVertically5, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str6);
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier($composer2, modifier12);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int i11112 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function5 = constructor5;
                        $composer2.createNode(function5);
                    } else {
                        function5 = constructor5;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl5.getInserting()) {
                        composer3 = $composer2;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                        int i2111116 = (i11112 >> 6) & 14;
                        Composer composer1114 = composer3;
                        ComposerKt.sourceInformationMarkerStart(composer1114, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                        int i2111117 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer1114, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer1114, 0);
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer1114, 0);
                        BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer1114, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer1114);
                        ComposerKt.sourceInformationMarkerEnd(composer1114);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        Alignment.Horizontal centerHorizontally14 = Alignment.INSTANCE.getCenterHorizontally();
                        Modifier modifierM674paddingqDBjuR0$default9 = PaddingKt.m674paddingqDBjuR0$default(boxScope2.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                        ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy14 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally14, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str6);
                        currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap113 = $composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default9);
                        constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        int i2111118 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(constructor6);
                        } else {
                            $composer2.useNode();
                        }
                        composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3652constructorimpl6.getInserting()) {
                            composer4 = $composer2;
                            i2 = 384;
                            if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                            }
                            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                            int i2111119 = (i2111118 >> 6) & 14;
                            Composer composer1115 = composer4;
                            ComposerKt.sourceInformationMarkerStart(composer1115, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance111 = ColumnScopeInstance.INSTANCE;
                            int i21111110 = ((i2 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer1115, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                            TextStyle labelSmall1113 = MaterialTheme.INSTANCE.getTypography(composer1115, MaterialTheme.$stable).getLabelSmall();
                            long emberOrangeBright17 = ColorKt.getEmberOrangeBright();
                            TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1113, Color.m4157copywmQWz5c(emberOrangeBright17, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright17) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright17) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright17) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright17) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer1115, 6, 0, 65534);
                            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer1115, 6);
                            TextStyle labelSmall1114 = MaterialTheme.INSTANCE.getTypography(composer1115, MaterialTheme.$stable).getLabelSmall();
                            long textSecondary17 = ColorKt.getTextSecondary();
                            TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1114, Color.m4157copywmQWz5c(textSecondary17, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary17) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary17) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary17) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary17) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer1115, 6, 0, 65534);
                            ComposerKt.sourceInformationMarkerEnd(composer1115);
                            ComposerKt.sourceInformationMarkerEnd(composer1115);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier2 = modifier4;
                        } else {
                            composer4 = $composer2;
                            i2 = 384;
                        }
                        composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                        composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash113);
                        Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                        int i21111111 = (i2111118 >> 6) & 14;
                        Composer composer1116 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer1116, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance112 = ColumnScopeInstance.INSTANCE;
                        int i21111112 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer1116, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                        TextStyle labelSmall1115 = MaterialTheme.INSTANCE.getTypography(composer1116, MaterialTheme.$stable).getLabelSmall();
                        long emberOrangeBright18 = ColorKt.getEmberOrangeBright();
                        TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1115, Color.m4157copywmQWz5c(emberOrangeBright18, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright18) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright18) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright18) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright18) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer1116, 6, 0, 65534);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer1116, 6);
                        TextStyle labelSmall1116 = MaterialTheme.INSTANCE.getTypography(composer1116, MaterialTheme.$stable).getLabelSmall();
                        long textSecondary18 = ColorKt.getTextSecondary();
                        TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1116, Color.m4157copywmQWz5c(textSecondary18, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary18) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary18) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary18) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary18) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer1116, 6, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer1116);
                        ComposerKt.sourceInformationMarkerEnd(composer1116);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier4;
                    } else {
                        composer3 = $composer2;
                    }
                    composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash112);
                    Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21111113 = (i11112 >> 6) & 14;
                    Composer composer1117 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer1117, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                    int i21111114 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer1117, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer1117, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer1117, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer1117, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer1117);
                    ComposerKt.sourceInformationMarkerEnd(composer1117);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Alignment.Horizontal centerHorizontally15 = Alignment.INSTANCE.getCenterHorizontally();
                    Modifier modifierM674paddingqDBjuR0$default10 = PaddingKt.m674paddingqDBjuR0$default(boxScope2.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy15 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally15, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str6);
                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap114 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default10);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int i21111115 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(constructor6);
                    } else {
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl6.getInserting()) {
                        composer4 = $composer2;
                        i2 = 384;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                        int i21111116 = (i21111115 >> 6) & 14;
                        Composer composer1118 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer1118, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance113 = ColumnScopeInstance.INSTANCE;
                        int i21111117 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer1118, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                        TextStyle labelSmall1117 = MaterialTheme.INSTANCE.getTypography(composer1118, MaterialTheme.$stable).getLabelSmall();
                        long emberOrangeBright19 = ColorKt.getEmberOrangeBright();
                        TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1117, Color.m4157copywmQWz5c(emberOrangeBright19, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright19) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright19) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright19) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright19) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer1118, 6, 0, 65534);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer1118, 6);
                        TextStyle labelSmall1118 = MaterialTheme.INSTANCE.getTypography(composer1118, MaterialTheme.$stable).getLabelSmall();
                        long textSecondary19 = ColorKt.getTextSecondary();
                        TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1118, Color.m4157copywmQWz5c(textSecondary19, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary19) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary19) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary19) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary19) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer1118, 6, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer1118);
                        ComposerKt.sourceInformationMarkerEnd(composer1118);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier4;
                    } else {
                        composer4 = $composer2;
                        i2 = 384;
                    }
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash114);
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21111118 = (i21111115 >> 6) & 14;
                    Composer composer1119 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer1119, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance114 = ColumnScopeInstance.INSTANCE;
                    int i21111119 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer1119, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                    TextStyle labelSmall1119 = MaterialTheme.INSTANCE.getTypography(composer1119, MaterialTheme.$stable).getLabelSmall();
                    long emberOrangeBright110 = ColorKt.getEmberOrangeBright();
                    TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1119, Color.m4157copywmQWz5c(emberOrangeBright110, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright110) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright110) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright110) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright110) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer1119, 6, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer1119, 6);
                    TextStyle labelSmall11110 = MaterialTheme.INSTANCE.getTypography(composer1119, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary110 = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11110, Color.m4157copywmQWz5c(textSecondary110, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary110) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary110) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary110) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary110) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer1119, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer1119);
                    ComposerKt.sourceInformationMarkerEnd(composer1119);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                } else {
                    str = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                }
                composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash111);
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                int i11113 = (i1120 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                int i11114 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1023764448, "C120@4960L41,121@5039L41,115@4681L621:SplashScreen.kt#qonjpd");
                SingletonAsyncImageKt.m6952AsyncImageVb_qNX0(new ImageRequest.Builder(context).data(DeveloperConfig.APP_ICON_URL).crossfade(true).build(), "Sharodiya Vromon Logo", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(68)), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), null, null, null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, composer2, 432, 6, 64480);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(24)), composer2, 6);
                TextKt.m2693Text4IGK_g(DeveloperConfig.BENGALI_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(32), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), composer2, 6);
                TextKt.m2693Text4IGK_g("Kolkata Durga Puja Parikrama", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(14.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.3d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), composer2, 6);
                TextKt.m2693Text4IGK_g("Beautiful pandals.\nSacred culture.\nBetter journeys.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(20), null, null, null, 0, 0, null, 16646136, null), composer2, 6, 0, 65022);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(30)), composer2, 6);
                String str7 = str;
                onSplashFinished = function0;
                Composer composer11110 = composer;
                ButtonKt.Button(onSplashFinished, TestTagKt.testTag(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), Dp.m6622constructorimpl(50)), "splash_get_started_button"), false, RoundedCornerShapeKt.getCircleShape(), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getPillButtonBackground(), ColorKt.getPillButtonText(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12), ButtonDefaults.INSTANCE.m1810buttonElevationR_JCAzs(Dp.m6622constructorimpl(6), 0.0f, 0.0f, 0.0f, 0.0f, composer2, (ButtonDefaults.$stable << 15) | 6, 30), null, null, null, ComposableSingletons$SplashScreenKt.INSTANCE.m6991getLambda$330947648$app(), composer2, ($dirty & 14) | 805306416, 452);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer11110.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer11110);
                ComposerKt.sourceInformationMarkerEnd(composer11110);
                ComposerKt.sourceInformationMarkerEnd(composer11110);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), $composer2, 6);
                Arrangement.Horizontal horizontalM550spacedBy0680j_9 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier13 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_9, centerVertically6, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str7);
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap115 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier($composer2, modifier13);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i11115 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function5 = constructor5;
                    $composer2.createNode(function5);
                } else {
                    function5 = constructor5;
                    $composer2.useNode();
                }
                composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl5.getInserting()) {
                    composer3 = $composer2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211111110 = (i11115 >> 6) & 14;
                    Composer composer11111 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer11111, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                    int i211111111 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer11111, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer11111, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer11111, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer11111, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer11111);
                    ComposerKt.sourceInformationMarkerEnd(composer11111);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Alignment.Horizontal centerHorizontally16 = Alignment.INSTANCE.getCenterHorizontally();
                    Modifier modifierM674paddingqDBjuR0$default11 = PaddingKt.m674paddingqDBjuR0$default(boxScope2.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy16 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally16, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str7);
                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap116 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default11);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int i211111112 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(constructor6);
                    } else {
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl6.getInserting()) {
                        composer4 = $composer2;
                        i2 = 384;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                        int i211111113 = (i211111112 >> 6) & 14;
                        Composer composer11112 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer11112, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance115 = ColumnScopeInstance.INSTANCE;
                        int i211111114 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer11112, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                        TextStyle labelSmall11111 = MaterialTheme.INSTANCE.getTypography(composer11112, MaterialTheme.$stable).getLabelSmall();
                        long emberOrangeBright111 = ColorKt.getEmberOrangeBright();
                        TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11111, Color.m4157copywmQWz5c(emberOrangeBright111, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright111) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright111) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright111) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright111) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer11112, 6, 0, 65534);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer11112, 6);
                        TextStyle labelSmall11112 = MaterialTheme.INSTANCE.getTypography(composer11112, MaterialTheme.$stable).getLabelSmall();
                        long textSecondary111 = ColorKt.getTextSecondary();
                        TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11112, Color.m4157copywmQWz5c(textSecondary111, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary111) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary111) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary111) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary111) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer11112, 6, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer11112);
                        ComposerKt.sourceInformationMarkerEnd(composer11112);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier4;
                    } else {
                        composer4 = $composer2;
                        i2 = 384;
                    }
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash116);
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211111115 = (i211111112 >> 6) & 14;
                    Composer composer11113 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer11113, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance116 = ColumnScopeInstance.INSTANCE;
                    int i211111116 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer11113, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                    TextStyle labelSmall11113 = MaterialTheme.INSTANCE.getTypography(composer11113, MaterialTheme.$stable).getLabelSmall();
                    long emberOrangeBright112 = ColorKt.getEmberOrangeBright();
                    TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11113, Color.m4157copywmQWz5c(emberOrangeBright112, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright112) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright112) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright112) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright112) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer11113, 6, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer11113, 6);
                    TextStyle labelSmall11114 = MaterialTheme.INSTANCE.getTypography(composer11113, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary112 = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11114, Color.m4157copywmQWz5c(textSecondary112, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary112) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary112) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary112) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary112) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer11113, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer11113);
                    ComposerKt.sourceInformationMarkerEnd(composer11113);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                } else {
                    composer3 = $composer2;
                }
                composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash115);
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                int i211111117 = (i11115 >> 6) & 14;
                Composer composer11114 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer11114, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                int i211111118 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer11114, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer11114, 0);
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer11114, 0);
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer11114, 0);
                ComposerKt.sourceInformationMarkerEnd(composer11114);
                ComposerKt.sourceInformationMarkerEnd(composer11114);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Alignment.Horizontal centerHorizontally17 = Alignment.INSTANCE.getCenterHorizontally();
                Modifier modifierM674paddingqDBjuR0$default12 = PaddingKt.m674paddingqDBjuR0$default(boxScope2.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy17 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally17, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str7);
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap117 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default12);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i211111119 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor6);
                } else {
                    $composer2.useNode();
                }
                composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl6.getInserting()) {
                    composer4 = $composer2;
                    i2 = 384;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2111111110 = (i211111119 >> 6) & 14;
                    Composer composer11115 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer11115, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance117 = ColumnScopeInstance.INSTANCE;
                    int i2111111111 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer11115, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                    TextStyle labelSmall11115 = MaterialTheme.INSTANCE.getTypography(composer11115, MaterialTheme.$stable).getLabelSmall();
                    long emberOrangeBright113 = ColorKt.getEmberOrangeBright();
                    TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11115, Color.m4157copywmQWz5c(emberOrangeBright113, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright113) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright113) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright113) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright113) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer11115, 6, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer11115, 6);
                    TextStyle labelSmall11116 = MaterialTheme.INSTANCE.getTypography(composer11115, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary113 = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11116, Color.m4157copywmQWz5c(textSecondary113, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary113) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary113) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary113) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary113) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer11115, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer11115);
                    ComposerKt.sourceInformationMarkerEnd(composer11115);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                } else {
                    composer4 = $composer2;
                    i2 = 384;
                }
                composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash117);
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                int i2111111112 = (i211111119 >> 6) & 14;
                Composer composer11116 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer11116, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance118 = ColumnScopeInstance.INSTANCE;
                int i2111111113 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer11116, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                TextStyle labelSmall11117 = MaterialTheme.INSTANCE.getTypography(composer11116, MaterialTheme.$stable).getLabelSmall();
                long emberOrangeBright114 = ColorKt.getEmberOrangeBright();
                TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11117, Color.m4157copywmQWz5c(emberOrangeBright114, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright114) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright114) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright114) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright114) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer11116, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer11116, 6);
                TextStyle labelSmall11118 = MaterialTheme.INSTANCE.getTypography(composer11116, MaterialTheme.$stable).getLabelSmall();
                long textSecondary114 = ColorKt.getTextSecondary();
                TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11118, Color.m4157copywmQWz5c(textSecondary114, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary114) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary114) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary114) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary114) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer11116, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer11116);
                ComposerKt.sourceInformationMarkerEnd(composer11116);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier4;
            } else {
                composer = $composer2;
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash21);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier21, ComposeUiNode.INSTANCE.getSetModifier());
            int i11116 = (i120 >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
            int i11117 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -469143413, "C102@4041L4830:SplashScreen.kt#qonjpd");
            Alignment.Horizontal centerHorizontally18 = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.Vertical center12 = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier14 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy18 = ColumnKt.columnMeasurePolicy(center12, centerHorizontally18, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap118 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composer2, modifier14);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i11118 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function3 = constructor3;
                composer2.createNode(function3);
            } else {
                function3 = constructor3;
                composer2.useNode();
            }
            composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl3.getInserting()) {
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash118);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
            int i11119 = (i11118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance119 = ColumnScopeInstance.INSTANCE;
            int i11120 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 221358897, "C107@4275L1049,128@5346L41,133@5541L10,131@5444L434,142@5900L40,146@6077L10,144@5962L460,155@6444L41,159@6647L10,157@6507L475,168@7004L41,178@7496L164,182@7713L40,171@7140L1713:SplashScreen.kt#qonjpd");
            Modifier modifierM236borderxT4_qwU4 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(88)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(22))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(22)));
            Alignment center13 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(center13, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap119 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composer2, modifierM236borderxT4_qwU4);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i1121 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function4 = constructor4;
                composer2.createNode(function4);
            } else {
                function4 = constructor4;
                composer2.useNode();
            }
            composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl4.getInserting()) {
                str = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
                if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                int i111110 = (i1121 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                int i111111 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1023764448, "C120@4960L41,121@5039L41,115@4681L621:SplashScreen.kt#qonjpd");
                SingletonAsyncImageKt.m6952AsyncImageVb_qNX0(new ImageRequest.Builder(context).data(DeveloperConfig.APP_ICON_URL).crossfade(true).build(), "Sharodiya Vromon Logo", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(68)), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), null, null, null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, composer2, 432, 6, 64480);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(24)), composer2, 6);
                TextKt.m2693Text4IGK_g(DeveloperConfig.BENGALI_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(32), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), composer2, 6);
                TextKt.m2693Text4IGK_g("Kolkata Durga Puja Parikrama", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(14.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.3d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), composer2, 6);
                TextKt.m2693Text4IGK_g("Beautiful pandals.\nSacred culture.\nBetter journeys.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(20), null, null, null, 0, 0, null, 16646136, null), composer2, 6, 0, 65022);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(30)), composer2, 6);
                String str8 = str;
                onSplashFinished = function0;
                Composer composer11117 = composer;
                ButtonKt.Button(onSplashFinished, TestTagKt.testTag(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), Dp.m6622constructorimpl(50)), "splash_get_started_button"), false, RoundedCornerShapeKt.getCircleShape(), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getPillButtonBackground(), ColorKt.getPillButtonText(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12), ButtonDefaults.INSTANCE.m1810buttonElevationR_JCAzs(Dp.m6622constructorimpl(6), 0.0f, 0.0f, 0.0f, 0.0f, composer2, (ButtonDefaults.$stable << 15) | 6, 30), null, null, null, ComposableSingletons$SplashScreenKt.INSTANCE.m6991getLambda$330947648$app(), composer2, ($dirty & 14) | 805306416, 452);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer11117.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer11117);
                ComposerKt.sourceInformationMarkerEnd(composer11117);
                ComposerKt.sourceInformationMarkerEnd(composer11117);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), $composer2, 6);
                Arrangement.Horizontal horizontalM550spacedBy0680j_10 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier15 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_10, centerVertically7, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str8);
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1110 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier($composer2, modifier15);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i111112 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function5 = constructor5;
                    $composer2.createNode(function5);
                } else {
                    function5 = constructor5;
                    $composer2.useNode();
                }
                composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl5.getInserting()) {
                    composer3 = $composer2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2111111114 = (i111112 >> 6) & 14;
                    Composer composer11118 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer11118, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                    int i2111111115 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer11118, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer11118, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer11118, 0);
                    BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer11118, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer11118);
                    ComposerKt.sourceInformationMarkerEnd(composer11118);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Alignment.Horizontal centerHorizontally19 = Alignment.INSTANCE.getCenterHorizontally();
                    Modifier modifierM674paddingqDBjuR0$default13 = PaddingKt.m674paddingqDBjuR0$default(boxScope2.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy19 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally19, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str8);
                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap1111 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default13);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int i2111111116 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(constructor6);
                    } else {
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl6.getInserting()) {
                        composer4 = $composer2;
                        i2 = 384;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
                        int i2111111117 = (i2111111116 >> 6) & 14;
                        Composer composer11119 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer11119, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance1110 = ColumnScopeInstance.INSTANCE;
                        int i2111111118 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer11119, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                        TextStyle labelSmall11119 = MaterialTheme.INSTANCE.getTypography(composer11119, MaterialTheme.$stable).getLabelSmall();
                        long emberOrangeBright115 = ColorKt.getEmberOrangeBright();
                        TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11119, Color.m4157copywmQWz5c(emberOrangeBright115, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright115) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright115) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright115) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright115) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer11119, 6, 0, 65534);
                        SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer11119, 6);
                        TextStyle labelSmall111110 = MaterialTheme.INSTANCE.getTypography(composer11119, MaterialTheme.$stable).getLabelSmall();
                        long textSecondary115 = ColorKt.getTextSecondary();
                        TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall111110, Color.m4157copywmQWz5c(textSecondary115, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary115) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary115) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary115) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary115) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer11119, 6, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer11119);
                        ComposerKt.sourceInformationMarkerEnd(composer11119);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier4;
                    } else {
                        composer4 = $composer2;
                        i2 = 384;
                    }
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash1111);
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2111111119 = (i2111111116 >> 6) & 14;
                    Composer composer111110 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer111110, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance1111 = ColumnScopeInstance.INSTANCE;
                    int i21111111110 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer111110, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                    TextStyle labelSmall111111 = MaterialTheme.INSTANCE.getTypography(composer111110, MaterialTheme.$stable).getLabelSmall();
                    long emberOrangeBright116 = ColorKt.getEmberOrangeBright();
                    TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall111111, Color.m4157copywmQWz5c(emberOrangeBright116, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright116) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright116) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright116) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright116) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer111110, 6, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer111110, 6);
                    TextStyle labelSmall111112 = MaterialTheme.INSTANCE.getTypography(composer111110, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary116 = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall111112, Color.m4157copywmQWz5c(textSecondary116, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary116) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary116) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary116) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary116) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer111110, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer111110);
                    ComposerKt.sourceInformationMarkerEnd(composer111110);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                } else {
                    composer3 = $composer2;
                }
                composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash1110);
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                int i21111111111 = (i111112 >> 6) & 14;
                Composer composer111111 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer111111, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
                int i21111111112 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer111111, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer111111, 0);
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer111111, 0);
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer111111, 0);
                ComposerKt.sourceInformationMarkerEnd(composer111111);
                ComposerKt.sourceInformationMarkerEnd(composer111111);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Alignment.Horizontal centerHorizontally110 = Alignment.INSTANCE.getCenterHorizontally();
                Modifier modifierM674paddingqDBjuR0$default14 = PaddingKt.m674paddingqDBjuR0$default(boxScope2.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy110 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally110, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str8);
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1112 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default14);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i21111111113 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor6);
                } else {
                    $composer2.useNode();
                }
                composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl6.getInserting()) {
                    composer4 = $composer2;
                    i2 = 384;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21111111114 = (i21111111113 >> 6) & 14;
                    Composer composer111112 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer111112, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance1112 = ColumnScopeInstance.INSTANCE;
                    int i21111111115 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer111112, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                    TextStyle labelSmall111113 = MaterialTheme.INSTANCE.getTypography(composer111112, MaterialTheme.$stable).getLabelSmall();
                    long emberOrangeBright117 = ColorKt.getEmberOrangeBright();
                    TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall111113, Color.m4157copywmQWz5c(emberOrangeBright117, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright117) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright117) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright117) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright117) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer111112, 6, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer111112, 6);
                    TextStyle labelSmall111114 = MaterialTheme.INSTANCE.getTypography(composer111112, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary117 = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall111114, Color.m4157copywmQWz5c(textSecondary117, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary117) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary117) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary117) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary117) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer111112, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer111112);
                    ComposerKt.sourceInformationMarkerEnd(composer111112);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                } else {
                    composer4 = $composer2;
                    i2 = 384;
                }
                composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash1112);
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
                int i21111111116 = (i21111111113 >> 6) & 14;
                Composer composer111113 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer111113, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance1113 = ColumnScopeInstance.INSTANCE;
                int i21111111117 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer111113, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                TextStyle labelSmall111115 = MaterialTheme.INSTANCE.getTypography(composer111113, MaterialTheme.$stable).getLabelSmall();
                long emberOrangeBright118 = ColorKt.getEmberOrangeBright();
                TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall111115, Color.m4157copywmQWz5c(emberOrangeBright118, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright118) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright118) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright118) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright118) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer111113, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer111113, 6);
                TextStyle labelSmall111116 = MaterialTheme.INSTANCE.getTypography(composer111113, MaterialTheme.$stable).getLabelSmall();
                long textSecondary118 = ColorKt.getTextSecondary();
                TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall111116, Color.m4157copywmQWz5c(textSecondary118, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary118) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary118) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary118) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary118) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer111113, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer111113);
                ComposerKt.sourceInformationMarkerEnd(composer111113);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier4;
            } else {
                str = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh";
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash119);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
            int i111113 = (i1121 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
            int i111114 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1023764448, "C120@4960L41,121@5039L41,115@4681L621:SplashScreen.kt#qonjpd");
            SingletonAsyncImageKt.m6952AsyncImageVb_qNX0(new ImageRequest.Builder(context).data(DeveloperConfig.APP_ICON_URL).crossfade(true).build(), "Sharodiya Vromon Logo", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(68)), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), PainterResources_androidKt.painterResource(R.drawable.app_logo, composer2, 0), null, null, null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, composer2, 432, 6, 64480);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(24)), composer2, 6);
            TextKt.m2693Text4IGK_g(DeveloperConfig.BENGALI_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(32), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), composer2, 6);
            TextKt.m2693Text4IGK_g("Kolkata Durga Puja Parikrama", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(14.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.3d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65022);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), composer2, 6);
            TextKt.m2693Text4IGK_g("Beautiful pandals.\nSacred culture.\nBetter journeys.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(20), null, null, null, 0, 0, null, 16646136, null), composer2, 6, 0, 65022);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(30)), composer2, 6);
            String str9 = str;
            onSplashFinished = function0;
            Composer composer111114 = composer;
            ButtonKt.Button(onSplashFinished, TestTagKt.testTag(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), Dp.m6622constructorimpl(50)), "splash_get_started_button"), false, RoundedCornerShapeKt.getCircleShape(), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getPillButtonBackground(), ColorKt.getPillButtonText(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12), ButtonDefaults.INSTANCE.m1810buttonElevationR_JCAzs(Dp.m6622constructorimpl(6), 0.0f, 0.0f, 0.0f, 0.0f, composer2, (ButtonDefaults.$stable << 15) | 6, 30), null, null, null, ComposableSingletons$SplashScreenKt.INSTANCE.m6991getLambda$330947648$app(), composer2, ($dirty & 14) | 805306416, 452);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer111114.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer111114);
            ComposerKt.sourceInformationMarkerEnd(composer111114);
            ComposerKt.sourceInformationMarkerEnd(composer111114);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), $composer2, 6);
            Arrangement.Horizontal horizontalM550spacedBy0680j_11 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier16 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_11, centerVertically8, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str9);
            currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap1113 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier($composer2, modifier16);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i111115 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function5 = constructor5;
                $composer2.createNode(function5);
            } else {
                function5 = constructor5;
                $composer2.useNode();
            }
            composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl5.getInserting()) {
                composer3 = $composer2;
                if (!Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
                int i21111111118 = (i111115 >> 6) & 14;
                Composer composer111115 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer111115, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
                int i21111111119 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer111115, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer111115, 0);
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer111115, 0);
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer111115, 0);
                ComposerKt.sourceInformationMarkerEnd(composer111115);
                ComposerKt.sourceInformationMarkerEnd(composer111115);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Alignment.Horizontal centerHorizontally111 = Alignment.INSTANCE.getCenterHorizontally();
                Modifier modifierM674paddingqDBjuR0$default15 = PaddingKt.m674paddingqDBjuR0$default(boxScope2.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy111 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally111, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str9);
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1114 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default15);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i211111111110 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor6);
                } else {
                    $composer2.useNode();
                }
                composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl6.getInserting()) {
                    composer4 = $composer2;
                    i2 = 384;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier1114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211111111111 = (i211111111110 >> 6) & 14;
                    Composer composer111116 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer111116, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance1114 = ColumnScopeInstance.INSTANCE;
                    int i211111111112 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer111116, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                    TextStyle labelSmall111117 = MaterialTheme.INSTANCE.getTypography(composer111116, MaterialTheme.$stable).getLabelSmall();
                    long emberOrangeBright119 = ColorKt.getEmberOrangeBright();
                    TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall111117, Color.m4157copywmQWz5c(emberOrangeBright119, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright119) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright119) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright119) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright119) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer111116, 6, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer111116, 6);
                    TextStyle labelSmall111118 = MaterialTheme.INSTANCE.getTypography(composer111116, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary119 = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall111118, Color.m4157copywmQWz5c(textSecondary119, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary119) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary119) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary119) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary119) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer111116, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer111116);
                    ComposerKt.sourceInformationMarkerEnd(composer111116);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                } else {
                    composer4 = $composer2;
                    i2 = 384;
                }
                composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash1114);
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier1114, ComposeUiNode.INSTANCE.getSetModifier());
                int i211111111113 = (i211111111110 >> 6) & 14;
                Composer composer111117 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer111117, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance1115 = ColumnScopeInstance.INSTANCE;
                int i211111111114 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer111117, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                TextStyle labelSmall111119 = MaterialTheme.INSTANCE.getTypography(composer111117, MaterialTheme.$stable).getLabelSmall();
                long emberOrangeBright1110 = ColorKt.getEmberOrangeBright();
                TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall111119, Color.m4157copywmQWz5c(emberOrangeBright1110, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright1110) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright1110) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright1110) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright1110) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer111117, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer111117, 6);
                TextStyle labelSmall1111110 = MaterialTheme.INSTANCE.getTypography(composer111117, MaterialTheme.$stable).getLabelSmall();
                long textSecondary1110 = ColorKt.getTextSecondary();
                TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1111110, Color.m4157copywmQWz5c(textSecondary1110, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary1110) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary1110) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary1110) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary1110) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer111117, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer111117);
                ComposerKt.sourceInformationMarkerEnd(composer111117);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier4;
            } else {
                composer3 = $composer2;
            }
            composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
            composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash1113);
            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
            int i211111111115 = (i111115 >> 6) & 14;
            Composer composer111118 = composer3;
            ComposerKt.sourceInformationMarkerStart(composer111118, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance16 = RowScopeInstance.INSTANCE;
            int i211111111116 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer111118, -1655968075, "C215@9213L236,222@9466L196,228@9679L196:SplashScreen.kt#qonjpd");
            BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangeBright(), null, 2, null), composer111118, 0);
            BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(1442840575), null, 2, null), composer111118, 0);
            BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(872415231), null, 2, null), composer111118, 0);
            ComposerKt.sourceInformationMarkerEnd(composer111118);
            ComposerKt.sourceInformationMarkerEnd(composer111118);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Alignment.Horizontal centerHorizontally112 = Alignment.INSTANCE.getCenterHorizontally();
            Modifier modifierM674paddingqDBjuR0$default16 = PaddingKt.m674paddingqDBjuR0$default(boxScope2.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6622constructorimpl(26), 7, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy112 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally112, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, str9);
            currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap1115 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier($composer2, modifierM674paddingqDBjuR0$default16);
            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int i211111111117 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor6);
            } else {
                $composer2.useNode();
            }
            composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl6.getInserting()) {
                composer4 = $composer2;
                i2 = 384;
                if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
                int i211111111118 = (i211111111117 >> 6) & 14;
                Composer composer111119 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer111119, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance1116 = ColumnScopeInstance.INSTANCE;
                int i211111111119 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer111119, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
                TextStyle labelSmall1111111 = MaterialTheme.INSTANCE.getTypography(composer111119, MaterialTheme.$stable).getLabelSmall();
                long emberOrangeBright1111 = ColorKt.getEmberOrangeBright();
                TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1111111, Color.m4157copywmQWz5c(emberOrangeBright1111, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright1111) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright1111) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright1111) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright1111) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer111119, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer111119, 6);
                TextStyle labelSmall1111112 = MaterialTheme.INSTANCE.getTypography(composer111119, MaterialTheme.$stable).getLabelSmall();
                long textSecondary1111 = ColorKt.getTextSecondary();
                TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1111112, Color.m4157copywmQWz5c(textSecondary1111, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary1111) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary1111) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary1111) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary1111) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer111119, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer111119);
                ComposerKt.sourceInformationMarkerEnd(composer111119);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier4;
            } else {
                composer4 = $composer2;
                i2 = 384;
            }
            composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
            composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash1115);
            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
            int i2111111111110 = (i211111111117 >> 6) & 14;
            Composer composer1111110 = composer4;
            ComposerKt.sourceInformationMarkerStart(composer1111110, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance1117 = ColumnScopeInstance.INSTANCE;
            int i2111111111111 = ((i2 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer1111110, 873918121, "C246@10243L10,244@10164L295,252@10472L40,255@10619L10,253@10525L294:SplashScreen.kt#qonjpd");
            TextStyle labelSmall1111113 = MaterialTheme.INSTANCE.getTypography(composer1111110, MaterialTheme.$stable).getLabelSmall();
            long emberOrangeBright1112 = ColorKt.getEmberOrangeBright();
            TextKt.m2693Text4IGK_g(BuildConfig.VERSION_NAME, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1111113, Color.m4157copywmQWz5c(emberOrangeBright1112, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright1112) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright1112) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright1112) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright1112) : 0.0f), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer1111110, 6, 0, 65534);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), composer1111110, 6);
            TextStyle labelSmall1111114 = MaterialTheme.INSTANCE.getTypography(composer1111110, MaterialTheme.$stable).getLabelSmall();
            long textSecondary1112 = ColorKt.getTextSecondary();
            TextKt.m2693Text4IGK_g("Made by VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall1111114, Color.m4157copywmQWz5c(textSecondary1112, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary1112) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary1112) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary1112) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary1112) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777084, null), composer1111110, 6, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer1111110);
            ComposerKt.sourceInformationMarkerEnd(composer1111110);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.SplashScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SplashScreenKt.SplashScreen$lambda$9(onSplashFinished, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
