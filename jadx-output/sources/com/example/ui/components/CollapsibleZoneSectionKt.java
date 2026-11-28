package com.example.ui.components;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.example.data.PandalItem;
import com.example.data.ZoneSection;
import com.example.ui.theme.ColorKt;
import com.example.utils.IntentUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CollapsibleZoneSection.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a×\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00102\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00102\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00102\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u00102\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010\u0019¨\u0006\u001a²\u0006\u0010\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"CollapsibleZoneSection", "", "zone", "Lcom/example/data/ZoneSection;", "isExpanded", "", "visitedIds", "", "", "itineraryIds", "selectedPandalId", "autoScrollTrigger", "", "onToggleExpand", "Lkotlin/Function0;", "onToggleVisited", "Lkotlin/Function1;", "onToggleItinerary", "onSelectPandal", "onOpenDetail", "Lcom/example/data/PandalItem;", "onCenterRequest", "Landroidx/compose/ui/layout/LayoutCoordinates;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/data/ZoneSection;ZLjava/util/Set;Ljava/util/Set;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "app", "dismissedPandalIds", "rotationAngle", "", "cardCoordinates", "hasTriggeredCenter"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CollapsibleZoneSectionKt {
    static final Unit CollapsibleZoneSection$lambda$65(ZoneSection zoneSection, boolean z, Set set, Set set2, String str, long j, Function0 function0, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Modifier modifier, int i, int i2, int i3, Composer composer, int i4) {
        CollapsibleZoneSection(zoneSection, z, set, set2, str, j, function0, function1, function2, function3, function4, function5, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$5$lambda$4(PandalItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:214:0x0561  */
    /* JADX WARN: Code duplicated, block: B:215:0x0563  */
    /* JADX WARN: Code duplicated, block: B:226:0x0620  */
    /* JADX WARN: Code duplicated, block: B:229:0x062c  */
    /* JADX WARN: Code duplicated, block: B:230:0x0632  */
    /* JADX WARN: Code duplicated, block: B:241:0x074c  */
    /* JADX WARN: Code duplicated, block: B:244:0x0758  */
    /* JADX WARN: Code duplicated, block: B:245:0x075e  */
    /* JADX WARN: Code duplicated, block: B:256:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:259:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:260:0x08be  */
    /* JADX WARN: Code duplicated, block: B:271:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:274:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:275:0x0a2c  */
    /* JADX WARN: Code duplicated, block: B:286:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:289:0x0b4a  */
    /* JADX WARN: Code duplicated, block: B:290:0x0b50  */
    /* JADX WARN: Code duplicated, block: B:319:0x0e8b  */
    /* JADX WARN: Code duplicated, block: B:324:0x0ef8  */
    /* JADX WARN: Code duplicated, block: B:327:0x1002  */
    /* JADX WARN: Code duplicated, block: B:330:0x100e  */
    /* JADX WARN: Code duplicated, block: B:331:0x1014  */
    /* JADX WARN: Code duplicated, block: B:350:0x1229  */
    /* JADX WARN: Code duplicated, block: B:353:0x1235  */
    /* JADX WARN: Code duplicated, block: B:354:0x123b  */
    /* JADX WARN: Code duplicated, block: B:365:0x12df  */
    /* JADX WARN: Code duplicated, block: B:366:0x12e2  */
    /* JADX WARN: Code duplicated, block: B:369:0x135b  */
    /* JADX WARN: Code duplicated, block: B:371:0x1431  */
    /* JADX WARN: Code duplicated, block: B:374:0x143d  */
    /* JADX WARN: Code duplicated, block: B:375:0x1443  */
    /* JADX WARN: Code duplicated, block: B:386:0x1551  */
    /* JADX WARN: Code duplicated, block: B:389:0x155d  */
    /* JADX WARN: Code duplicated, block: B:390:0x1563  */
    /* JADX WARN: Code duplicated, block: B:400:0x16f1  */
    /* JADX WARN: Code duplicated, block: B:403:0x178e  */
    /* JADX WARN: Code duplicated, block: B:406:0x179a  */
    /* JADX WARN: Code duplicated, block: B:407:0x17a0  */
    /* JADX WARN: Code duplicated, block: B:426:0x1971  */
    /* JADX WARN: Code duplicated, block: B:429:0x197d  */
    /* JADX WARN: Code duplicated, block: B:430:0x1983  */
    /* JADX WARN: Code duplicated, block: B:441:0x1a91  */
    /* JADX WARN: Code duplicated, block: B:444:0x1a9d  */
    /* JADX WARN: Code duplicated, block: B:445:0x1aa3  */
    /* JADX WARN: Code duplicated, block: B:460:0x1ca0  */
    /* JADX WARN: Code duplicated, block: B:463:0x1d47  */
    /* JADX WARN: Code duplicated, block: B:466:0x1d53  */
    /* JADX WARN: Code duplicated, block: B:467:0x1d59  */
    /* JADX WARN: Code duplicated, block: B:478:0x1e60  */
    /* JADX WARN: Code duplicated, block: B:481:0x1e6c  */
    /* JADX WARN: Code duplicated, block: B:482:0x1e72  */
    /* JADX WARN: Code duplicated, block: B:493:0x20c6  */
    /*  JADX ERROR: JadxRuntimeException in pass: PrepareForCodeGen
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v0 int
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.instructions.args.RegisterArg.sameCodeVar(RegisterArg.java:193)
        	at jadx.core.dex.visitors.PrepareForCodeGen.modifyArith(PrepareForCodeGen.java:242)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:88)
        */
    public static final void CollapsibleZoneSection(final com.example.data.ZoneSection r218, final boolean r219, final java.util.Set<java.lang.String> r220, java.util.Set<java.lang.String> r221, java.lang.String r222, long r223, final kotlin.jvm.functions.Function0<kotlin.Unit> r225, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r226, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r227, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r228, kotlin.jvm.functions.Function1<? super com.example.data.PandalItem, kotlin.Unit> r229, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit> r230, androidx.compose.ui.Modifier r231, androidx.compose.runtime.Composer r232, final int r233, final int r234, final int r235) {
        /*
            Method dump skipped, instruction units count: 8440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CollapsibleZoneSectionKt.CollapsibleZoneSection(com.example.data.ZoneSection, boolean, java.util.Set, java.util.Set, java.lang.String, long, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int, int):void");
    }

    private static final Set<String> CollapsibleZoneSection$lambda$8(MutableState<Set<String>> mutableState) {
        return mutableState.getValue();
    }

    private static final void CollapsibleZoneSection$performTactileHaptic(View view) {
        try {
            view.performHapticFeedback(0);
        } catch (Exception e) {
        }
    }

    private static final float CollapsibleZoneSection$lambda$10(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    static final Unit CollapsibleZoneSection$lambda$64$lambda$13$lambda$12(Function0 $onToggleExpand, View $view) {
        CollapsibleZoneSection$performTactileHaptic($view);
        $onToggleExpand.invoke();
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$64$lambda$23$lambda$22$lambda$20$lambda$19(Context $context, ZoneSection $zone, View $view) {
        CollapsibleZoneSection$performTactileHaptic($view);
        IntentUtils.INSTANCE.openGoogleMaps($context, $zone.getAreaMapQuery());
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$64$lambda$34$lambda$27$lambda$26(Context $context, ZoneSection $zone, View $view) {
        CollapsibleZoneSection$performTactileHaptic($view);
        IntentUtils.INSTANCE.openNearbyToilets($context, $zone.getZoneName() + ", Kolkata");
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$64$lambda$34$lambda$31$lambda$30(Context $context, ZoneSection $zone, View $view) {
        CollapsibleZoneSection$performTactileHaptic($view);
        IntentUtils.INSTANCE.openNearbyRestaurants($context, $zone.getZoneName() + ", Kolkata");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0487  */
    /* JADX WARN: Code duplicated, block: B:102:0x048a  */
    /* JADX WARN: Code duplicated, block: B:106:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:110:0x04c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x0508  */
    /* JADX WARN: Code duplicated, block: B:118:0x051a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0583  */
    /* JADX WARN: Code duplicated, block: B:125:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:128:0x0609  */
    /* JADX WARN: Code duplicated, block: B:129:0x060f  */
    /* JADX WARN: Code duplicated, block: B:144:0x071d  */
    /* JADX WARN: Code duplicated, block: B:147:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:150:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:151:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:161:0x0931  */
    /* JADX WARN: Code duplicated, block: B:164:0x0957  */
    /* JADX WARN: Code duplicated, block: B:173:0x0209 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0192  */
    /* JADX WARN: Code duplicated, block: B:26:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:27:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:39:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:42:0x0206 A[LOOP:2: B:37:0x01e8->B:42:0x0206, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x020f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0211  */
    /* JADX WARN: Code duplicated, block: B:48:0x0219  */
    /* JADX WARN: Code duplicated, block: B:49:0x021e  */
    /* JADX WARN: Code duplicated, block: B:53:0x023d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0277  */
    /* JADX WARN: Code duplicated, block: B:56:0x0287  */
    /* JADX WARN: Code duplicated, block: B:67:0x031b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0326  */
    /* JADX WARN: Code duplicated, block: B:71:0x0340  */
    /* JADX WARN: Code duplicated, block: B:75:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:78:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:79:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:83:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:87:0x0408 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x0440  */
    /* JADX WARN: Code duplicated, block: B:95:0x044c  */
    /* JADX WARN: Code duplicated, block: B:98:0x047c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static final Unit CollapsibleZoneSection$lambda$64$lambda$63(ZoneSection $zone, String $selectedPandalId, final MutableState $dismissedPandalIds$delegate, final boolean $isExpanded, long $autoScrollTrigger, final Function1 $onCenterRequest, Set $visitedIds, Set $itineraryIds, final Function1 $onToggleVisited, final Function1 $onToggleItinerary, final Function1 $onSelectPandal, final Function1 $onOpenDetail, final View $view, AnimatedVisibilityScope AnimatedVisibility, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Composer composer;
        Composer composer2;
        Composer composer3;
        Iterable pandals;
        int i;
        Collection arrayList;
        Composer composer4;
        List<PandalItem> list;
        PandalItem pandalItem;
        String id;
        Composer composer5;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer composerM3652constructorimpl;
        boolean zChangedInstance;
        Object obj;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer composerM3652constructorimpl2;
        Composer composer6;
        Object objRememberedValue;
        Object objMutableStateOf$default;
        MutableState mutableState;
        boolean zChanged;
        Object objRememberedValue2;
        MutableState mutableState2;
        boolean zChanged2;
        Object objRememberedValue3;
        MutableState mutableState3;
        final MutableState mutableState4;
        final MutableState mutableState5;
        Composer composer7;
        boolean zChanged3;
        Object objRememberedValue4;
        CompositionLocalMap compositionLocalMap;
        boolean zChanged4;
        Object objRememberedValue5;
        boolean zChanged5;
        Object objRememberedValue6;
        boolean zChanged6;
        Object objRememberedValue7;
        MutableState mutableState6;
        boolean zChanged7;
        Object obj2;
        boolean zChanged8;
        Object obj3;
        List list2;
        Iterator it;
        boolean z;
        Iterable iterable;
        String str = $selectedPandalId;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C357@14985L4949:CollapsibleZoneSection.kt#qonjpd");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-816929875, $changed, -1, "com.example.ui.components.CollapsibleZoneSection.<anonymous>.<anonymous> (CollapsibleZoneSection.kt:357)");
        }
        Modifier modifierM674paddingqDBjuR0$default = PaddingKt.m674paddingqDBjuR0$default(AnimationModifierKt.animateContentSize$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, 3, null), 0.0f, Dp.m6622constructorimpl(10), 0.0f, 0.0f, 13, null);
        Arrangement.Vertical verticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
        ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
        CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM674paddingqDBjuR0$default);
        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
        int i2 = ((((48 << 3) & 112) << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function0 = constructor3;
            $composer.createNode(function0);
        } else {
            function0 = constructor3;
            $composer.useNode();
        }
        Composer composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer);
        Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (!composerM3652constructorimpl3.getInserting()) {
            composer = $composer;
            if (!Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
            }
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            composer3 = composer2;
            ComposerKt.sourceInformationMarkerStart(composer3, 1857072031, "C:CollapsibleZoneSection.kt#qonjpd");
            pandals = $zone.getPandals();
            i = 0;
            arrayList = new ArrayList();
            for (Object obj4 : pandals) {
                Composer composer8 = composer2;
                Iterable iterable2 = pandals;
                int i5 = i;
                if (!CollapsibleZoneSection$lambda$8($dismissedPandalIds$delegate).contains(((PandalItem) obj4).getId())) {
                    arrayList.add(obj4);
                }
                composer2 = composer8;
                pandals = iterable2;
                i = i5;
            }
            composer4 = composer2;
            list = (List) arrayList;
            if (str != null) {
                list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z = false;
                } else {
                    it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        iterable = list2;
                        if (Intrinsics.areEqual(((PandalItem) it.next()).getId(), str)) {
                            z = true;
                            break;
                        }
                        list2 = iterable;
                    }
                }
                if (z) {
                    id = str;
                } else {
                    pandalItem = (PandalItem) CollectionsKt.firstOrNull(list);
                    if (pandalItem != null) {
                        id = pandalItem.getId();
                    } else {
                        id = null;
                    }
                }
            } else {
                pandalItem = (PandalItem) CollectionsKt.firstOrNull(list);
                if (pandalItem != null) {
                    id = pandalItem.getId();
                } else {
                    id = null;
                }
            }
            composer3.startReplaceGroup(-1325558121);
            ComposerKt.sourceInformation(composer3, "*374@15822L53,375@15922L65,378@16178L596,378@16116L658,396@17082L30,397@17158L32,398@17227L331,406@17599L24,407@17661L107,410@17835L350,391@16796L1411");
            for (final PandalItem pandalItem2 : list) {
                boolean zAreEqual = Intrinsics.areEqual(pandalItem2.getId(), str);
                final boolean zAreEqual2 = Intrinsics.areEqual(pandalItem2.getId(), id);
                ComposerKt.sourceInformationMarkerStart(composer3, -1419267972, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                composer6 = composer3;
                objRememberedValue = composer6.rememberedValue();
                String str2 = id;
                MeasurePolicy measurePolicy = measurePolicyColumnMeasurePolicy;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composer6.updateRememberedValue(objMutableStateOf$default);
                } else {
                    objMutableStateOf$default = objRememberedValue;
                }
                mutableState = (MutableState) objMutableStateOf$default;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerStart(composer3, -1419264760, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                zChanged = composer3.changed($isExpanded) | composer3.changed($autoScrollTrigger);
                Composer composer9 = composer3;
                objRememberedValue2 = composer9.rememberedValue();
                if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composer9.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Boolean boolValueOf = Boolean.valueOf($isExpanded);
                Long lValueOf = Long.valueOf($autoScrollTrigger);
                Boolean boolValueOf2 = Boolean.valueOf(zAreEqual2);
                ComposerKt.sourceInformationMarkerStart(composer3, -1419256037, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                zChanged2 = composer3.changed($isExpanded) | composer3.changed(zAreEqual2) | composer3.changed(mutableState2) | composer3.changed($onCenterRequest);
                Composer composer10 = composer3;
                objRememberedValue3 = composer10.rememberedValue();
                if (zChanged2) {
                    mutableState3 = mutableState2;
                } else {
                    mutableState3 = mutableState2;
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState3;
                        mutableState4 = mutableState;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    EffectsKt.LaunchedEffect(boolValueOf, lValueOf, boolValueOf2, (Function2) objRememberedValue3, composer3, 0);
                    composer7 = composer3;
                    boolean zContains = $visitedIds.contains(r2.getId());
                    boolean zContains2 = $itineraryIds.contains(r2.getId());
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419227675, r7);
                    zChanged3 = composer7.changed($onToggleVisited) | composer7.changed(pandalItem2);
                    objRememberedValue4 = composer7.rememberedValue();
                    if (zChanged3) {
                        compositionLocalMap = currentCompositionLocalMap;
                    } else {
                        compositionLocalMap = currentCompositionLocalMap;
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        }
                        Function0 function3 = (Function0) objRememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1419225241, r7);
                        zChanged4 = composer7.changed($onToggleItinerary) | composer7.changed(pandalItem2);
                        objRememberedValue5 = composer7.rememberedValue();
                        if (!zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$47$lambda$46($onToggleItinerary, pandalItem2);
                                }
                            };
                            composer7.updateRememberedValue(objRememberedValue5);
                        }
                        Function0 function4 = (Function0) objRememberedValue5;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1419222734, r7);
                        zChanged5 = composer7.changed($onSelectPandal) | composer7.changed(pandalItem2) | composer7.changed($onCenterRequest);
                        objRememberedValue6 = composer7.rememberedValue();
                        if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                                }
                            };
                            composer7.updateRememberedValue(objRememberedValue6);
                        }
                        Function0 function5 = (Function0) objRememberedValue6;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1419211137, r7);
                        zChanged6 = composer7.changed($onOpenDetail) | composer7.changed(pandalItem2);
                        objRememberedValue7 = composer7.rememberedValue();
                        if (zChanged6) {
                            mutableState6 = mutableState4;
                        } else {
                            mutableState6 = mutableState4;
                            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            }
                            Function0 function6 = (Function0) objRememberedValue7;
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                            zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                            Object objRememberedValue8 = composer7.rememberedValue();
                            if (!zChanged7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                                    }
                                };
                                composer7.updateRememberedValue(obj2);
                            } else {
                                obj2 = objRememberedValue8;
                            }
                            Function0 function7 = (Function0) obj2;
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            Modifier.Companion companion = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                            zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual2) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                            Object objRememberedValue9 = composer7.rememberedValue();
                            if (!zChanged8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                final MutableState mutableState7 = mutableState6;
                                obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj5) {
                                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual2, $onCenterRequest, mutableState7, mutableState5, (LayoutCoordinates) obj5);
                                    }
                                };
                                composer7.updateRememberedValue(obj3);
                            } else {
                                obj3 = objRememberedValue9;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            PandalCardKt.PandalCard(pandalItem2, zContains, zContains2, zAreEqual, function3, function4, function5, function6, function7, OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) obj3), composer7, 0, 0);
                            str = $selectedPandalId;
                            composer3 = composer7;
                            measurePolicyColumnMeasurePolicy = measurePolicy;
                            composer4 = composer4;
                            id = str2;
                            modifierMaterializeModifier = modifierMaterializeModifier;
                            currentCompositionLocalMap = compositionLocalMap;
                        }
                        objRememberedValue7 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$52$lambda$51($onOpenDetail, pandalItem2);
                            }
                        };
                        composer7.updateRememberedValue(objRememberedValue7);
                        Function0 function8 = (Function0) objRememberedValue7;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                        zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                        Object objRememberedValue10 = composer7.rememberedValue();
                        if (zChanged7) {
                        }
                        obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                            }
                        };
                        composer7.updateRememberedValue(obj2);
                        Function0 function9 = (Function0) obj2;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                        zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual2) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                        Object objRememberedValue11 = composer7.rememberedValue();
                        if (zChanged8) {
                        }
                        final MutableState mutableState8 = mutableState6;
                        obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual2, $onCenterRequest, mutableState8, mutableState5, (LayoutCoordinates) obj5);
                            }
                        };
                        composer7.updateRememberedValue(obj3);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        PandalCardKt.PandalCard(pandalItem2, zContains, zContains2, zAreEqual, function3, function4, function5, function8, function9, OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (Function1) obj3), composer7, 0, 0);
                        str = $selectedPandalId;
                        composer3 = composer7;
                        measurePolicyColumnMeasurePolicy = measurePolicy;
                        composer4 = composer4;
                        id = str2;
                        modifierMaterializeModifier = modifierMaterializeModifier;
                        currentCompositionLocalMap = compositionLocalMap;
                    }
                    objRememberedValue4 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$45$lambda$44($onToggleVisited, pandalItem2);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue4);
                    Function0 function10 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419225241, r7);
                    zChanged4 = composer7.changed($onToggleItinerary) | composer7.changed(pandalItem2);
                    objRememberedValue5 = composer7.rememberedValue();
                    if (!zChanged4) {
                    }
                    objRememberedValue5 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$47$lambda$46($onToggleItinerary, pandalItem2);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue5);
                    Function0 function11 = (Function0) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419222734, r7);
                    zChanged5 = composer7.changed($onSelectPandal) | composer7.changed(pandalItem2) | composer7.changed($onCenterRequest);
                    objRememberedValue6 = composer7.rememberedValue();
                    if (zChanged5) {
                        objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                            }
                        };
                        composer7.updateRememberedValue(objRememberedValue6);
                    } else {
                        objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                            }
                        };
                        composer7.updateRememberedValue(objRememberedValue6);
                    }
                    Function0 function12 = (Function0) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419211137, r7);
                    zChanged6 = composer7.changed($onOpenDetail) | composer7.changed(pandalItem2);
                    objRememberedValue7 = composer7.rememberedValue();
                    if (zChanged6) {
                        mutableState6 = mutableState4;
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        }
                        Function0 function13 = (Function0) objRememberedValue7;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                        zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                        Object objRememberedValue12 = composer7.rememberedValue();
                        if (zChanged7) {
                        }
                        obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                            }
                        };
                        composer7.updateRememberedValue(obj2);
                        Function0 function14 = (Function0) obj2;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                        zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual2) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                        Object objRememberedValue13 = composer7.rememberedValue();
                        if (zChanged8) {
                        }
                        final MutableState mutableState9 = mutableState6;
                        obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual2, $onCenterRequest, mutableState9, mutableState5, (LayoutCoordinates) obj5);
                            }
                        };
                        composer7.updateRememberedValue(obj3);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        PandalCardKt.PandalCard(pandalItem2, zContains, zContains2, zAreEqual, function10, function11, function12, function13, function14, OnGloballyPositionedModifierKt.onGloballyPositioned(companion3, (Function1) obj3), composer7, 0, 0);
                        str = $selectedPandalId;
                        composer3 = composer7;
                        measurePolicyColumnMeasurePolicy = measurePolicy;
                        composer4 = composer4;
                        id = str2;
                        modifierMaterializeModifier = modifierMaterializeModifier;
                        currentCompositionLocalMap = compositionLocalMap;
                    } else {
                        mutableState6 = mutableState4;
                    }
                    objRememberedValue7 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$52$lambda$51($onOpenDetail, pandalItem2);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue7);
                    Function0 function15 = (Function0) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                    zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                    Object objRememberedValue14 = composer7.rememberedValue();
                    if (zChanged7) {
                    }
                    obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                        }
                    };
                    composer7.updateRememberedValue(obj2);
                    Function0 function16 = (Function0) obj2;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                    zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual2) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                    Object objRememberedValue15 = composer7.rememberedValue();
                    if (zChanged8) {
                    }
                    final MutableState mutableState10 = mutableState6;
                    obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual2, $onCenterRequest, mutableState10, mutableState5, (LayoutCoordinates) obj5);
                        }
                    };
                    composer7.updateRememberedValue(obj3);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    PandalCardKt.PandalCard(pandalItem2, zContains, zContains2, zAreEqual, function10, function11, function12, function15, function16, OnGloballyPositionedModifierKt.onGloballyPositioned(companion4, (Function1) obj3), composer7, 0, 0);
                    str = $selectedPandalId;
                    composer3 = composer7;
                    measurePolicyColumnMeasurePolicy = measurePolicy;
                    composer4 = composer4;
                    id = str2;
                    modifierMaterializeModifier = modifierMaterializeModifier;
                    currentCompositionLocalMap = compositionLocalMap;
                }
                mutableState4 = mutableState;
                MutableState mutableState11 = mutableState3;
                CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1 collapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1 = new CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1($isExpanded, zAreEqual2, mutableState11, mutableState4, $onCenterRequest, null);
                mutableState5 = mutableState11;
                $onCenterRequest = $onCenterRequest;
                objRememberedValue3 = collapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;
                composer10.updateRememberedValue(objRememberedValue3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                EffectsKt.LaunchedEffect(boolValueOf, lValueOf, boolValueOf2, (Function2) objRememberedValue3, composer3, 0);
                composer7 = composer3;
                boolean zContains3 = $visitedIds.contains(r2.getId());
                boolean zContains4 = $itineraryIds.contains(r2.getId());
                ComposerKt.sourceInformationMarkerStart(composer7, -1419227675, r7);
                zChanged3 = composer7.changed($onToggleVisited) | composer7.changed(pandalItem2);
                objRememberedValue4 = composer7.rememberedValue();
                if (zChanged3) {
                    compositionLocalMap = currentCompositionLocalMap;
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    }
                    Function0 function17 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419225241, r7);
                    zChanged4 = composer7.changed($onToggleItinerary) | composer7.changed(pandalItem2);
                    objRememberedValue5 = composer7.rememberedValue();
                    if (!zChanged4) {
                    }
                    objRememberedValue5 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$47$lambda$46($onToggleItinerary, pandalItem2);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue5);
                    Function0 function18 = (Function0) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419222734, r7);
                    zChanged5 = composer7.changed($onSelectPandal) | composer7.changed(pandalItem2) | composer7.changed($onCenterRequest);
                    objRememberedValue6 = composer7.rememberedValue();
                    if (zChanged5) {
                        objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                            }
                        };
                        composer7.updateRememberedValue(objRememberedValue6);
                    } else {
                        objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                            }
                        };
                        composer7.updateRememberedValue(objRememberedValue6);
                    }
                    Function0 function19 = (Function0) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419211137, r7);
                    zChanged6 = composer7.changed($onOpenDetail) | composer7.changed(pandalItem2);
                    objRememberedValue7 = composer7.rememberedValue();
                    if (zChanged6) {
                        mutableState6 = mutableState4;
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        }
                        Function0 function110 = (Function0) objRememberedValue7;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                        zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                        Object objRememberedValue16 = composer7.rememberedValue();
                        if (zChanged7) {
                        }
                        obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                            }
                        };
                        composer7.updateRememberedValue(obj2);
                        Function0 function111 = (Function0) obj2;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                        zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual2) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                        Object objRememberedValue17 = composer7.rememberedValue();
                        if (zChanged8) {
                        }
                        final MutableState mutableState12 = mutableState6;
                        obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual2, $onCenterRequest, mutableState12, mutableState5, (LayoutCoordinates) obj5);
                            }
                        };
                        composer7.updateRememberedValue(obj3);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        PandalCardKt.PandalCard(pandalItem2, zContains3, zContains4, zAreEqual, function17, function18, function19, function110, function111, OnGloballyPositionedModifierKt.onGloballyPositioned(companion5, (Function1) obj3), composer7, 0, 0);
                        str = $selectedPandalId;
                        composer3 = composer7;
                        measurePolicyColumnMeasurePolicy = measurePolicy;
                        composer4 = composer4;
                        id = str2;
                        modifierMaterializeModifier = modifierMaterializeModifier;
                        currentCompositionLocalMap = compositionLocalMap;
                    } else {
                        mutableState6 = mutableState4;
                    }
                    objRememberedValue7 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$52$lambda$51($onOpenDetail, pandalItem2);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue7);
                    Function0 function112 = (Function0) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                    zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                    Object objRememberedValue18 = composer7.rememberedValue();
                    if (zChanged7) {
                    }
                    obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                        }
                    };
                    composer7.updateRememberedValue(obj2);
                    Function0 function113 = (Function0) obj2;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                    zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual2) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                    Object objRememberedValue19 = composer7.rememberedValue();
                    if (zChanged8) {
                    }
                    final MutableState mutableState13 = mutableState6;
                    obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual2, $onCenterRequest, mutableState13, mutableState5, (LayoutCoordinates) obj5);
                        }
                    };
                    composer7.updateRememberedValue(obj3);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    PandalCardKt.PandalCard(pandalItem2, zContains3, zContains4, zAreEqual, function17, function18, function19, function112, function113, OnGloballyPositionedModifierKt.onGloballyPositioned(companion6, (Function1) obj3), composer7, 0, 0);
                    str = $selectedPandalId;
                    composer3 = composer7;
                    measurePolicyColumnMeasurePolicy = measurePolicy;
                    composer4 = composer4;
                    id = str2;
                    modifierMaterializeModifier = modifierMaterializeModifier;
                    currentCompositionLocalMap = compositionLocalMap;
                } else {
                    compositionLocalMap = currentCompositionLocalMap;
                }
                objRememberedValue4 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$45$lambda$44($onToggleVisited, pandalItem2);
                    }
                };
                composer7.updateRememberedValue(objRememberedValue4);
                Function0 function114 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419225241, r7);
                zChanged4 = composer7.changed($onToggleItinerary) | composer7.changed(pandalItem2);
                objRememberedValue5 = composer7.rememberedValue();
                if (!zChanged4) {
                }
                objRememberedValue5 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$47$lambda$46($onToggleItinerary, pandalItem2);
                    }
                };
                composer7.updateRememberedValue(objRememberedValue5);
                Function0 function115 = (Function0) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419222734, r7);
                zChanged5 = composer7.changed($onSelectPandal) | composer7.changed(pandalItem2) | composer7.changed($onCenterRequest);
                objRememberedValue6 = composer7.rememberedValue();
                if (zChanged5) {
                    objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue6);
                }
                Function0 function116 = (Function0) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419211137, r7);
                zChanged6 = composer7.changed($onOpenDetail) | composer7.changed(pandalItem2);
                objRememberedValue7 = composer7.rememberedValue();
                if (zChanged6) {
                    mutableState6 = mutableState4;
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    }
                    Function0 function117 = (Function0) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                    zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                    Object objRememberedValue110 = composer7.rememberedValue();
                    if (zChanged7) {
                    }
                    obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                        }
                    };
                    composer7.updateRememberedValue(obj2);
                    Function0 function118 = (Function0) obj2;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                    zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual2) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                    Object objRememberedValue111 = composer7.rememberedValue();
                    if (zChanged8) {
                    }
                    final MutableState mutableState14 = mutableState6;
                    obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual2, $onCenterRequest, mutableState14, mutableState5, (LayoutCoordinates) obj5);
                        }
                    };
                    composer7.updateRememberedValue(obj3);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    PandalCardKt.PandalCard(pandalItem2, zContains3, zContains4, zAreEqual, function114, function115, function116, function117, function118, OnGloballyPositionedModifierKt.onGloballyPositioned(companion7, (Function1) obj3), composer7, 0, 0);
                    str = $selectedPandalId;
                    composer3 = composer7;
                    measurePolicyColumnMeasurePolicy = measurePolicy;
                    composer4 = composer4;
                    id = str2;
                    modifierMaterializeModifier = modifierMaterializeModifier;
                    currentCompositionLocalMap = compositionLocalMap;
                } else {
                    mutableState6 = mutableState4;
                }
                objRememberedValue7 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$52$lambda$51($onOpenDetail, pandalItem2);
                    }
                };
                composer7.updateRememberedValue(objRememberedValue7);
                Function0 function119 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                Object objRememberedValue112 = composer7.rememberedValue();
                if (zChanged7) {
                }
                obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                    }
                };
                composer7.updateRememberedValue(obj2);
                Function0 function1110 = (Function0) obj2;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                Modifier.Companion companion8 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual2) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                Object objRememberedValue113 = composer7.rememberedValue();
                if (zChanged8) {
                }
                final MutableState mutableState15 = mutableState6;
                obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual2, $onCenterRequest, mutableState15, mutableState5, (LayoutCoordinates) obj5);
                    }
                };
                composer7.updateRememberedValue(obj3);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                PandalCardKt.PandalCard(pandalItem2, zContains3, zContains4, zAreEqual, function114, function115, function116, function119, function1110, OnGloballyPositionedModifierKt.onGloballyPositioned(companion8, (Function1) obj3), composer7, 0, 0);
                str = $selectedPandalId;
                composer3 = composer7;
                measurePolicyColumnMeasurePolicy = measurePolicy;
                composer4 = composer4;
                id = str2;
                modifierMaterializeModifier = modifierMaterializeModifier;
                currentCompositionLocalMap = compositionLocalMap;
            }
            composer5 = composer3;
            Composer composer11 = composer4;
            composer5.endReplaceGroup();
            if (CollapsibleZoneSection$lambda$8($dismissedPandalIds$delegate).isEmpty()) {
                composer5.startReplaceGroup(1841801151);
            } else {
                composer5.startReplaceGroup(1860073233);
                ComposerKt.sourceInformation(composer5, "422@18392L1510");
                Modifier modifierM672paddingVpY3zN4$default = PaddingKt.m672paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6622constructorimpl(4), 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer5.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer5, modifierM672paddingVpY3zN4$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i6 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer5.startReusableNode();
                if (composer5.getInserting()) {
                    function1 = constructor;
                    composer5.createNode(function1);
                } else {
                    function1 = constructor;
                    composer5.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl(composer5);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i8 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer5, 1067416175, "C433@18963L162,428@18648L1232:CollapsibleZoneSection.kt#qonjpd");
                Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)));
                ComposerKt.sourceInformationMarkerStart(composer5, 311536454, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                zChangedInstance = composer5.changedInstance($view) | composer5.changed($dismissedPandalIds$delegate);
                Object objRememberedValue20 = composer5.rememberedValue();
                if (!zChangedInstance || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                    obj = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$61$lambda$59$lambda$58($view, $dismissedPandalIds$delegate);
                        }
                    };
                    composer5.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue20;
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU, false, null, null, (Function0) obj, 7, null), Dp.m6622constructorimpl(14), Dp.m6622constructorimpl(7));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal horizontalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composer5, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_4, centerVertically, composer5, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer5.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer5, modifierM671paddingVpY3zN4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i9 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer5.startReusableNode();
                if (composer5.getInserting()) {
                    function2 = constructor2;
                    composer5.createNode(function2);
                } else {
                    function2 = constructor2;
                    composer5.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl(composer5);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash3);
                }
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = (i9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer5, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i11 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer5, -598035227, "C443@19577L10,441@19416L438:CollapsibleZoneSection.kt#qonjpd");
                TextKt.m2693Text4IGK_g(CollapsibleZoneSection$lambda$8($dismissedPandalIds$delegate).size() + " pandal hidden • Tap to show all", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer5, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
            }
            composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer11);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }
        composer = $composer;
        composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
        composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash);
        Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        int i12 = (i2 >> 6) & 14;
        composer2 = composer;
        ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
        int i13 = ((48 >> 6) & 112) | 6;
        composer3 = composer2;
        ComposerKt.sourceInformationMarkerStart(composer3, 1857072031, "C:CollapsibleZoneSection.kt#qonjpd");
        pandals = $zone.getPandals();
        i = 0;
        arrayList = new ArrayList();
        while (r42.hasNext()) {
            Composer composer12 = composer2;
            Iterable iterable3 = pandals;
            int i14 = i;
            if (!CollapsibleZoneSection$lambda$8($dismissedPandalIds$delegate).contains(((PandalItem) obj4).getId())) {
                arrayList.add(obj4);
            }
            composer2 = composer12;
            pandals = iterable3;
            i = i14;
        }
        composer4 = composer2;
        list = (List) arrayList;
        if (str != null) {
            list2 = list;
            if (list2 instanceof Collection) {
                it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    iterable = list2;
                    if (Intrinsics.areEqual(((PandalItem) it.next()).getId(), str)) {
                        z = true;
                        break;
                    }
                    list2 = iterable;
                }
            } else {
                it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    iterable = list2;
                    if (Intrinsics.areEqual(((PandalItem) it.next()).getId(), str)) {
                        z = true;
                        break;
                    }
                    list2 = iterable;
                }
            }
            if (z) {
                id = str;
            } else {
                pandalItem = (PandalItem) CollectionsKt.firstOrNull(list);
                if (pandalItem != null) {
                    id = pandalItem.getId();
                } else {
                    id = null;
                }
            }
        } else {
            pandalItem = (PandalItem) CollectionsKt.firstOrNull(list);
            if (pandalItem != null) {
                id = pandalItem.getId();
            } else {
                id = null;
            }
        }
        composer3.startReplaceGroup(-1325558121);
        ComposerKt.sourceInformation(composer3, "*374@15822L53,375@15922L65,378@16178L596,378@16116L658,396@17082L30,397@17158L32,398@17227L331,406@17599L24,407@17661L107,410@17835L350,391@16796L1411");
        while (r56.hasNext()) {
            boolean zAreEqual3 = Intrinsics.areEqual(pandalItem2.getId(), str);
            final boolean zAreEqual4 = Intrinsics.areEqual(pandalItem2.getId(), id);
            ComposerKt.sourceInformationMarkerStart(composer3, -1419267972, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
            composer6 = composer3;
            objRememberedValue = composer6.rememberedValue();
            String str3 = id;
            MeasurePolicy measurePolicy2 = measurePolicyColumnMeasurePolicy;
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composer6.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue;
            }
            mutableState = (MutableState) objMutableStateOf$default;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerStart(composer3, -1419264760, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
            zChanged = composer3.changed($isExpanded) | composer3.changed($autoScrollTrigger);
            Composer composer13 = composer3;
            objRememberedValue2 = composer13.rememberedValue();
            if (!zChanged) {
            }
            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            composer13.updateRememberedValue(objRememberedValue2);
            mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Boolean boolValueOf3 = Boolean.valueOf($isExpanded);
            Long lValueOf2 = Long.valueOf($autoScrollTrigger);
            Boolean boolValueOf4 = Boolean.valueOf(zAreEqual4);
            ComposerKt.sourceInformationMarkerStart(composer3, -1419256037, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
            zChanged2 = composer3.changed($isExpanded) | composer3.changed(zAreEqual4) | composer3.changed(mutableState2) | composer3.changed($onCenterRequest);
            Composer composer14 = composer3;
            objRememberedValue3 = composer14.rememberedValue();
            if (zChanged2) {
                mutableState3 = mutableState2;
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    mutableState5 = mutableState3;
                    mutableState4 = mutableState;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                EffectsKt.LaunchedEffect(boolValueOf3, lValueOf2, boolValueOf4, (Function2) objRememberedValue3, composer3, 0);
                composer7 = composer3;
                boolean zContains5 = $visitedIds.contains(r2.getId());
                boolean zContains6 = $itineraryIds.contains(r2.getId());
                ComposerKt.sourceInformationMarkerStart(composer7, -1419227675, r7);
                zChanged3 = composer7.changed($onToggleVisited) | composer7.changed(pandalItem2);
                objRememberedValue4 = composer7.rememberedValue();
                if (zChanged3) {
                    compositionLocalMap = currentCompositionLocalMap;
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    }
                    Function0 function1111 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419225241, r7);
                    zChanged4 = composer7.changed($onToggleItinerary) | composer7.changed(pandalItem2);
                    objRememberedValue5 = composer7.rememberedValue();
                    if (!zChanged4) {
                    }
                    objRememberedValue5 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$47$lambda$46($onToggleItinerary, pandalItem2);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue5);
                    Function0 function1112 = (Function0) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419222734, r7);
                    zChanged5 = composer7.changed($onSelectPandal) | composer7.changed(pandalItem2) | composer7.changed($onCenterRequest);
                    objRememberedValue6 = composer7.rememberedValue();
                    if (zChanged5) {
                        objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                            }
                        };
                        composer7.updateRememberedValue(objRememberedValue6);
                    } else {
                        objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                            }
                        };
                        composer7.updateRememberedValue(objRememberedValue6);
                    }
                    Function0 function1113 = (Function0) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419211137, r7);
                    zChanged6 = composer7.changed($onOpenDetail) | composer7.changed(pandalItem2);
                    objRememberedValue7 = composer7.rememberedValue();
                    if (zChanged6) {
                        mutableState6 = mutableState4;
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        }
                        Function0 function1114 = (Function0) objRememberedValue7;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                        zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                        Object objRememberedValue114 = composer7.rememberedValue();
                        if (zChanged7) {
                        }
                        obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                            }
                        };
                        composer7.updateRememberedValue(obj2);
                        Function0 function1115 = (Function0) obj2;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        Modifier.Companion companion9 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                        zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual4) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                        Object objRememberedValue115 = composer7.rememberedValue();
                        if (zChanged8) {
                        }
                        final MutableState mutableState16 = mutableState6;
                        obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual4, $onCenterRequest, mutableState16, mutableState5, (LayoutCoordinates) obj5);
                            }
                        };
                        composer7.updateRememberedValue(obj3);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        PandalCardKt.PandalCard(pandalItem2, zContains5, zContains6, zAreEqual3, function1111, function1112, function1113, function1114, function1115, OnGloballyPositionedModifierKt.onGloballyPositioned(companion9, (Function1) obj3), composer7, 0, 0);
                        str = $selectedPandalId;
                        composer3 = composer7;
                        measurePolicyColumnMeasurePolicy = measurePolicy2;
                        composer4 = composer4;
                        id = str3;
                        modifierMaterializeModifier = modifierMaterializeModifier;
                        currentCompositionLocalMap = compositionLocalMap;
                    } else {
                        mutableState6 = mutableState4;
                    }
                    objRememberedValue7 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$52$lambda$51($onOpenDetail, pandalItem2);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue7);
                    Function0 function1116 = (Function0) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                    zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                    Object objRememberedValue116 = composer7.rememberedValue();
                    if (zChanged7) {
                    }
                    obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                        }
                    };
                    composer7.updateRememberedValue(obj2);
                    Function0 function1117 = (Function0) obj2;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Modifier.Companion companion10 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                    zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual4) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                    Object objRememberedValue117 = composer7.rememberedValue();
                    if (zChanged8) {
                    }
                    final MutableState mutableState17 = mutableState6;
                    obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual4, $onCenterRequest, mutableState17, mutableState5, (LayoutCoordinates) obj5);
                        }
                    };
                    composer7.updateRememberedValue(obj3);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    PandalCardKt.PandalCard(pandalItem2, zContains5, zContains6, zAreEqual3, function1111, function1112, function1113, function1116, function1117, OnGloballyPositionedModifierKt.onGloballyPositioned(companion10, (Function1) obj3), composer7, 0, 0);
                    str = $selectedPandalId;
                    composer3 = composer7;
                    measurePolicyColumnMeasurePolicy = measurePolicy2;
                    composer4 = composer4;
                    id = str3;
                    modifierMaterializeModifier = modifierMaterializeModifier;
                    currentCompositionLocalMap = compositionLocalMap;
                } else {
                    compositionLocalMap = currentCompositionLocalMap;
                }
                objRememberedValue4 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$45$lambda$44($onToggleVisited, pandalItem2);
                    }
                };
                composer7.updateRememberedValue(objRememberedValue4);
                Function0 function1118 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419225241, r7);
                zChanged4 = composer7.changed($onToggleItinerary) | composer7.changed(pandalItem2);
                objRememberedValue5 = composer7.rememberedValue();
                if (!zChanged4) {
                }
                objRememberedValue5 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$47$lambda$46($onToggleItinerary, pandalItem2);
                    }
                };
                composer7.updateRememberedValue(objRememberedValue5);
                Function0 function1119 = (Function0) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419222734, r7);
                zChanged5 = composer7.changed($onSelectPandal) | composer7.changed(pandalItem2) | composer7.changed($onCenterRequest);
                objRememberedValue6 = composer7.rememberedValue();
                if (zChanged5) {
                    objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue6);
                }
                Function0 function11110 = (Function0) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419211137, r7);
                zChanged6 = composer7.changed($onOpenDetail) | composer7.changed(pandalItem2);
                objRememberedValue7 = composer7.rememberedValue();
                if (zChanged6) {
                    mutableState6 = mutableState4;
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    }
                    Function0 function11111 = (Function0) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                    zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                    Object objRememberedValue118 = composer7.rememberedValue();
                    if (zChanged7) {
                    }
                    obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                        }
                    };
                    composer7.updateRememberedValue(obj2);
                    Function0 function11112 = (Function0) obj2;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Modifier.Companion companion11 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                    zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual4) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                    Object objRememberedValue119 = composer7.rememberedValue();
                    if (zChanged8) {
                    }
                    final MutableState mutableState18 = mutableState6;
                    obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual4, $onCenterRequest, mutableState18, mutableState5, (LayoutCoordinates) obj5);
                        }
                    };
                    composer7.updateRememberedValue(obj3);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    PandalCardKt.PandalCard(pandalItem2, zContains5, zContains6, zAreEqual3, function1118, function1119, function11110, function11111, function11112, OnGloballyPositionedModifierKt.onGloballyPositioned(companion11, (Function1) obj3), composer7, 0, 0);
                    str = $selectedPandalId;
                    composer3 = composer7;
                    measurePolicyColumnMeasurePolicy = measurePolicy2;
                    composer4 = composer4;
                    id = str3;
                    modifierMaterializeModifier = modifierMaterializeModifier;
                    currentCompositionLocalMap = compositionLocalMap;
                } else {
                    mutableState6 = mutableState4;
                }
                objRememberedValue7 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$52$lambda$51($onOpenDetail, pandalItem2);
                    }
                };
                composer7.updateRememberedValue(objRememberedValue7);
                Function0 function11113 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                Object objRememberedValue1110 = composer7.rememberedValue();
                if (zChanged7) {
                }
                obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                    }
                };
                composer7.updateRememberedValue(obj2);
                Function0 function11114 = (Function0) obj2;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                Modifier.Companion companion12 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual4) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                Object objRememberedValue1111 = composer7.rememberedValue();
                if (zChanged8) {
                }
                final MutableState mutableState19 = mutableState6;
                obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual4, $onCenterRequest, mutableState19, mutableState5, (LayoutCoordinates) obj5);
                    }
                };
                composer7.updateRememberedValue(obj3);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                PandalCardKt.PandalCard(pandalItem2, zContains5, zContains6, zAreEqual3, function1118, function1119, function11110, function11113, function11114, OnGloballyPositionedModifierKt.onGloballyPositioned(companion12, (Function1) obj3), composer7, 0, 0);
                str = $selectedPandalId;
                composer3 = composer7;
                measurePolicyColumnMeasurePolicy = measurePolicy2;
                composer4 = composer4;
                id = str3;
                modifierMaterializeModifier = modifierMaterializeModifier;
                currentCompositionLocalMap = compositionLocalMap;
            } else {
                mutableState3 = mutableState2;
            }
            mutableState4 = mutableState;
            MutableState mutableState110 = mutableState3;
            CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1 collapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$2 = new CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1($isExpanded, zAreEqual4, mutableState110, mutableState4, $onCenterRequest, null);
            mutableState5 = mutableState110;
            $onCenterRequest = $onCenterRequest;
            objRememberedValue3 = collapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$2;
            composer14.updateRememberedValue(objRememberedValue3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            EffectsKt.LaunchedEffect(boolValueOf3, lValueOf2, boolValueOf4, (Function2) objRememberedValue3, composer3, 0);
            composer7 = composer3;
            boolean zContains7 = $visitedIds.contains(r2.getId());
            boolean zContains8 = $itineraryIds.contains(r2.getId());
            ComposerKt.sourceInformationMarkerStart(composer7, -1419227675, r7);
            zChanged3 = composer7.changed($onToggleVisited) | composer7.changed(pandalItem2);
            objRememberedValue4 = composer7.rememberedValue();
            if (zChanged3) {
                compositionLocalMap = currentCompositionLocalMap;
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                }
                Function0 function11115 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419225241, r7);
                zChanged4 = composer7.changed($onToggleItinerary) | composer7.changed(pandalItem2);
                objRememberedValue5 = composer7.rememberedValue();
                if (!zChanged4) {
                }
                objRememberedValue5 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$47$lambda$46($onToggleItinerary, pandalItem2);
                    }
                };
                composer7.updateRememberedValue(objRememberedValue5);
                Function0 function11116 = (Function0) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419222734, r7);
                zChanged5 = composer7.changed($onSelectPandal) | composer7.changed(pandalItem2) | composer7.changed($onCenterRequest);
                objRememberedValue6 = composer7.rememberedValue();
                if (zChanged5) {
                    objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue6);
                }
                Function0 function11117 = (Function0) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419211137, r7);
                zChanged6 = composer7.changed($onOpenDetail) | composer7.changed(pandalItem2);
                objRememberedValue7 = composer7.rememberedValue();
                if (zChanged6) {
                    mutableState6 = mutableState4;
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    }
                    Function0 function11118 = (Function0) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                    zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                    Object objRememberedValue1112 = composer7.rememberedValue();
                    if (zChanged7) {
                    }
                    obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                        }
                    };
                    composer7.updateRememberedValue(obj2);
                    Function0 function11119 = (Function0) obj2;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    Modifier.Companion companion13 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                    zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual4) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                    Object objRememberedValue1113 = composer7.rememberedValue();
                    if (zChanged8) {
                    }
                    final MutableState mutableState111 = mutableState6;
                    obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual4, $onCenterRequest, mutableState111, mutableState5, (LayoutCoordinates) obj5);
                        }
                    };
                    composer7.updateRememberedValue(obj3);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    PandalCardKt.PandalCard(pandalItem2, zContains7, zContains8, zAreEqual3, function11115, function11116, function11117, function11118, function11119, OnGloballyPositionedModifierKt.onGloballyPositioned(companion13, (Function1) obj3), composer7, 0, 0);
                    str = $selectedPandalId;
                    composer3 = composer7;
                    measurePolicyColumnMeasurePolicy = measurePolicy2;
                    composer4 = composer4;
                    id = str3;
                    modifierMaterializeModifier = modifierMaterializeModifier;
                    currentCompositionLocalMap = compositionLocalMap;
                } else {
                    mutableState6 = mutableState4;
                }
                objRememberedValue7 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$52$lambda$51($onOpenDetail, pandalItem2);
                    }
                };
                composer7.updateRememberedValue(objRememberedValue7);
                Function0 function111110 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                Object objRememberedValue1114 = composer7.rememberedValue();
                if (zChanged7) {
                }
                obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                    }
                };
                composer7.updateRememberedValue(obj2);
                Function0 function111111 = (Function0) obj2;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                Modifier.Companion companion14 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual4) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                Object objRememberedValue1115 = composer7.rememberedValue();
                if (zChanged8) {
                }
                final MutableState mutableState112 = mutableState6;
                obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual4, $onCenterRequest, mutableState112, mutableState5, (LayoutCoordinates) obj5);
                    }
                };
                composer7.updateRememberedValue(obj3);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                PandalCardKt.PandalCard(pandalItem2, zContains7, zContains8, zAreEqual3, function11115, function11116, function11117, function111110, function111111, OnGloballyPositionedModifierKt.onGloballyPositioned(companion14, (Function1) obj3), composer7, 0, 0);
                str = $selectedPandalId;
                composer3 = composer7;
                measurePolicyColumnMeasurePolicy = measurePolicy2;
                composer4 = composer4;
                id = str3;
                modifierMaterializeModifier = modifierMaterializeModifier;
                currentCompositionLocalMap = compositionLocalMap;
            } else {
                compositionLocalMap = currentCompositionLocalMap;
            }
            objRememberedValue4 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$45$lambda$44($onToggleVisited, pandalItem2);
                }
            };
            composer7.updateRememberedValue(objRememberedValue4);
            Function0 function111112 = (Function0) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerStart(composer7, -1419225241, r7);
            zChanged4 = composer7.changed($onToggleItinerary) | composer7.changed(pandalItem2);
            objRememberedValue5 = composer7.rememberedValue();
            if (!zChanged4) {
            }
            objRememberedValue5 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$47$lambda$46($onToggleItinerary, pandalItem2);
                }
            };
            composer7.updateRememberedValue(objRememberedValue5);
            Function0 function111113 = (Function0) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerStart(composer7, -1419222734, r7);
            zChanged5 = composer7.changed($onSelectPandal) | composer7.changed(pandalItem2) | composer7.changed($onCenterRequest);
            objRememberedValue6 = composer7.rememberedValue();
            if (zChanged5) {
                objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                    }
                };
                composer7.updateRememberedValue(objRememberedValue6);
            } else {
                objRememberedValue6 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49($onSelectPandal, pandalItem2, mutableState4, $onCenterRequest);
                    }
                };
                composer7.updateRememberedValue(objRememberedValue6);
            }
            Function0 function111114 = (Function0) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerStart(composer7, -1419211137, r7);
            zChanged6 = composer7.changed($onOpenDetail) | composer7.changed(pandalItem2);
            objRememberedValue7 = composer7.rememberedValue();
            if (zChanged6) {
                mutableState6 = mutableState4;
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                }
                Function0 function111115 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
                zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
                Object objRememberedValue1116 = composer7.rememberedValue();
                if (zChanged7) {
                }
                obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                    }
                };
                composer7.updateRememberedValue(obj2);
                Function0 function111116 = (Function0) obj2;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                Modifier.Companion companion15 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
                zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual4) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
                Object objRememberedValue1117 = composer7.rememberedValue();
                if (zChanged8) {
                }
                final MutableState mutableState113 = mutableState6;
                obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual4, $onCenterRequest, mutableState113, mutableState5, (LayoutCoordinates) obj5);
                    }
                };
                composer7.updateRememberedValue(obj3);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                PandalCardKt.PandalCard(pandalItem2, zContains7, zContains8, zAreEqual3, function111112, function111113, function111114, function111115, function111116, OnGloballyPositionedModifierKt.onGloballyPositioned(companion15, (Function1) obj3), composer7, 0, 0);
                str = $selectedPandalId;
                composer3 = composer7;
                measurePolicyColumnMeasurePolicy = measurePolicy2;
                composer4 = composer4;
                id = str3;
                modifierMaterializeModifier = modifierMaterializeModifier;
                currentCompositionLocalMap = compositionLocalMap;
            } else {
                mutableState6 = mutableState4;
            }
            objRememberedValue7 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$52$lambda$51($onOpenDetail, pandalItem2);
                }
            };
            composer7.updateRememberedValue(objRememberedValue7);
            Function0 function111117 = (Function0) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerStart(composer7, -1419209070, r7);
            zChanged7 = composer7.changed($dismissedPandalIds$delegate) | composer7.changed(pandalItem2);
            Object objRememberedValue1118 = composer7.rememberedValue();
            if (zChanged7) {
            }
            obj2 = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(pandalItem2, $dismissedPandalIds$delegate);
                }
            };
            composer7.updateRememberedValue(obj2);
            Function0 function111118 = (Function0) obj2;
            ComposerKt.sourceInformationMarkerEnd(composer7);
            Modifier.Companion companion16 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer7, -1419203259, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
            zChanged8 = composer7.changed($isExpanded) | composer7.changed(zAreEqual4) | composer7.changed(mutableState5) | composer7.changed($onCenterRequest);
            Object objRememberedValue1119 = composer7.rememberedValue();
            if (zChanged8) {
            }
            final MutableState mutableState114 = mutableState6;
            obj3 = new Function1() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55($isExpanded, zAreEqual4, $onCenterRequest, mutableState114, mutableState5, (LayoutCoordinates) obj5);
                }
            };
            composer7.updateRememberedValue(obj3);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            PandalCardKt.PandalCard(pandalItem2, zContains7, zContains8, zAreEqual3, function111112, function111113, function111114, function111117, function111118, OnGloballyPositionedModifierKt.onGloballyPositioned(companion16, (Function1) obj3), composer7, 0, 0);
            str = $selectedPandalId;
            composer3 = composer7;
            measurePolicyColumnMeasurePolicy = measurePolicy2;
            composer4 = composer4;
            id = str3;
            modifierMaterializeModifier = modifierMaterializeModifier;
            currentCompositionLocalMap = compositionLocalMap;
        }
        composer5 = composer3;
        Composer composer15 = composer4;
        composer5.endReplaceGroup();
        if (CollapsibleZoneSection$lambda$8($dismissedPandalIds$delegate).isEmpty()) {
            composer5.startReplaceGroup(1860073233);
            ComposerKt.sourceInformation(composer5, "422@18392L1510");
            Modifier modifierM672paddingVpY3zN4$default2 = PaddingKt.m672paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6622constructorimpl(4), 1, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer5.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer5, modifierM672paddingVpY3zN4$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i15 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer5.startReusableNode();
            if (composer5.getInserting()) {
                function1 = constructor;
                composer5.createNode(function1);
            } else {
                function1 = constructor;
                composer5.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl(composer5);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash4);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i16 = (i15 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i17 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, 1067416175, "C433@18963L162,428@18648L1232:CollapsibleZoneSection.kt#qonjpd");
            Modifier modifierM236borderxT4_qwU2 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)));
            ComposerKt.sourceInformationMarkerStart(composer5, 311536454, "CC(remember):CollapsibleZoneSection.kt#9igjgp");
            zChangedInstance = composer5.changedInstance($view) | composer5.changed($dismissedPandalIds$delegate);
            Object objRememberedValue21 = composer5.rememberedValue();
            if (zChangedInstance) {
                obj = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$61$lambda$59$lambda$58($view, $dismissedPandalIds$delegate);
                    }
                };
                composer5.updateRememberedValue(obj);
            } else {
                obj = new Function0() { // from class: com.example.ui.components.CollapsibleZoneSectionKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$61$lambda$59$lambda$58($view, $dismissedPandalIds$delegate);
                    }
                };
                composer5.updateRememberedValue(obj);
            }
            ComposerKt.sourceInformationMarkerEnd(composer5);
            Modifier modifierM671paddingVpY3zN5 = PaddingKt.m671paddingVpY3zN4(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU2, false, null, null, (Function0) obj, 7, null), Dp.m6622constructorimpl(14), Dp.m6622constructorimpl(7));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal horizontalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composer5, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_5, centerVertically2, composer5, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer5.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer5, modifierM671paddingVpY3zN5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i18 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer5.startReusableNode();
            if (composer5.getInserting()) {
                function2 = constructor2;
                composer5.createNode(function2);
            } else {
                function2 = constructor2;
                composer5.useNode();
            }
            composerM3652constructorimpl2 = Updater.m3652constructorimpl(composer5);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash5);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = (i18 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer5, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i110 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, -598035227, "C443@19577L10,441@19416L438:CollapsibleZoneSection.kt#qonjpd");
            TextKt.m2693Text4IGK_g(CollapsibleZoneSection$lambda$8($dismissedPandalIds$delegate).size() + " pandal hidden • Tap to show all", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer5, 0, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
        } else {
            composer5.startReplaceGroup(1841801151);
        }
        composer5.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(composer5);
        ComposerKt.sourceInformationMarkerEnd(composer15);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LayoutCoordinates CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38(MutableState<LayoutCoordinates> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$41(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$45$lambda$44(Function1 $onToggleVisited, PandalItem $pandal) {
        $onToggleVisited.invoke($pandal.getId());
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$47$lambda$46(Function1 $onToggleItinerary, PandalItem $pandal) {
        $onToggleItinerary.invoke($pandal.getId());
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$50$lambda$49(Function1 $onSelectPandal, PandalItem $pandal, MutableState $cardCoordinates$delegate, Function1 $onCenterRequest) {
        $onSelectPandal.invoke($pandal.getId());
        LayoutCoordinates layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38 = CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38($cardCoordinates$delegate);
        if (layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38 != null && layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38.isAttached() && $onCenterRequest != null) {
            $onCenterRequest.invoke(layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38);
        }
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$52$lambda$51(Function1 $onOpenDetail, PandalItem $pandal) {
        $onOpenDetail.invoke($pandal);
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$54$lambda$53(PandalItem $pandal, MutableState $dismissedPandalIds$delegate) {
        $dismissedPandalIds$delegate.setValue(SetsKt.plus(CollapsibleZoneSection$lambda$8($dismissedPandalIds$delegate), $pandal.getId()));
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56$lambda$55(boolean $isExpanded, boolean $isTargetCenter, Function1 $onCenterRequest, MutableState $cardCoordinates$delegate, MutableState $hasTriggeredCenter$delegate, LayoutCoordinates coords) {
        Intrinsics.checkNotNullParameter(coords, "coords");
        $cardCoordinates$delegate.setValue(coords);
        if ($isExpanded && $isTargetCenter && !CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$41($hasTriggeredCenter$delegate) && coords.isAttached()) {
            if ($onCenterRequest != null) {
                $onCenterRequest.invoke(coords);
            }
            CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$42($hasTriggeredCenter$delegate, true);
        }
        return Unit.INSTANCE;
    }

    static final Unit CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$61$lambda$59$lambda$58(View $view, MutableState $dismissedPandalIds$delegate) {
        CollapsibleZoneSection$performTactileHaptic($view);
        $dismissedPandalIds$delegate.setValue(SetsKt.emptySet());
        return Unit.INSTANCE;
    }
}
