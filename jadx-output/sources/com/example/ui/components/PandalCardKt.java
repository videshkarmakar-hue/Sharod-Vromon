package com.example.ui.components;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.RestaurantKt;
import androidx.compose.material.icons.filled.StarKt;
import androidx.compose.material.icons.filled.WcKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.example.data.PandalItem;
import com.example.utils.IntentUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: PandalCard.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\u001a\u008b\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002"}, d2 = {"PandalCard", "", "pandal", "Lcom/example/data/PandalItem;", "isVisited", "", "isInItinerary", "isSelected", "onToggleVisited", "Lkotlin/Function0;", "onToggleItinerary", "onSelect", "onOpenDetail", "onDismiss", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/data/PandalItem;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "isPressed", "pressScale", "", "cardBackground", "Landroidx/compose/ui/graphics/Color;"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PandalCardKt {
    static final Unit PandalCard$lambda$49(PandalItem pandalItem, boolean z, boolean z2, boolean z3, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Modifier modifier, int i, int i2, Composer composer, int i3) {
        PandalCard(pandalItem, z, z2, z3, function0, function1, function2, function3, function4, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:225:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:226:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:237:0x0640  */
    /* JADX WARN: Code duplicated, block: B:238:0x0642  */
    /* JADX WARN: Code duplicated, block: B:241:0x0652  */
    /* JADX WARN: Code duplicated, block: B:242:0x0654  */
    /* JADX WARN: Code duplicated, block: B:253:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:254:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:256:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:257:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:260:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:261:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:264:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:265:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:276:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:279:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:280:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:291:0x0900  */
    /* JADX WARN: Code duplicated, block: B:294:0x090c  */
    /* JADX WARN: Code duplicated, block: B:295:0x0912  */
    /* JADX WARN: Code duplicated, block: B:306:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:307:0x09cb  */
    /* JADX WARN: Code duplicated, block: B:310:0x09e6  */
    /* JADX WARN: Code duplicated, block: B:311:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:314:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:315:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:326:0x0acf  */
    /* JADX WARN: Code duplicated, block: B:329:0x0adb  */
    /* JADX WARN: Code duplicated, block: B:330:0x0ae1  */
    /* JADX WARN: Code duplicated, block: B:341:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:343:0x0b94  */
    /* JADX WARN: Code duplicated, block: B:344:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:346:0x0bc9  */
    /* JADX WARN: Code duplicated, block: B:349:0x0c7e  */
    /* JADX WARN: Code duplicated, block: B:352:0x0c8a  */
    /* JADX WARN: Code duplicated, block: B:353:0x0c90  */
    /* JADX WARN: Code duplicated, block: B:364:0x0d4a  */
    /* JADX WARN: Code duplicated, block: B:365:0x0d4f  */
    /* JADX WARN: Code duplicated, block: B:368:0x0e47  */
    /* JADX WARN: Code duplicated, block: B:371:0x0e53  */
    /* JADX WARN: Code duplicated, block: B:372:0x0e59  */
    /* JADX WARN: Code duplicated, block: B:383:0x0f6c  */
    /* JADX WARN: Code duplicated, block: B:385:0x1065  */
    /* JADX WARN: Code duplicated, block: B:388:0x1071  */
    /* JADX WARN: Code duplicated, block: B:389:0x1077  */
    /* JADX WARN: Code duplicated, block: B:399:0x11a6  */
    /* JADX WARN: Code duplicated, block: B:402:0x11bd  */
    /* JADX WARN: Code duplicated, block: B:404:0x11f6  */
    /* JADX WARN: Code duplicated, block: B:405:0x11fa  */
    /* JADX WARN: Code duplicated, block: B:408:0x121a  */
    /* JADX WARN: Code duplicated, block: B:409:0x121e  */
    /* JADX WARN: Code duplicated, block: B:412:0x12a4  */
    /* JADX WARN: Code duplicated, block: B:415:0x12b0  */
    /* JADX WARN: Code duplicated, block: B:416:0x12b6  */
    /* JADX WARN: Code duplicated, block: B:427:0x13c0  */
    /* JADX WARN: Code duplicated, block: B:430:0x13cc  */
    /* JADX WARN: Code duplicated, block: B:431:0x13d2  */
    /* JADX WARN: Code duplicated, block: B:442:0x147a  */
    /* JADX WARN: Code duplicated, block: B:443:0x1480  */
    /* JADX WARN: Code duplicated, block: B:446:0x14d6  */
    /* JADX WARN: Code duplicated, block: B:447:0x14dc  */
    /* JADX WARN: Code duplicated, block: B:449:0x1581  */
    /* JADX WARN: Code duplicated, block: B:452:0x158c  */
    /* JADX WARN: Code duplicated, block: B:453:0x161d  */
    /* JADX WARN: Code duplicated, block: B:456:0x1643  */
    /* JADX WARN: Code duplicated, block: B:458:0x167c  */
    /* JADX WARN: Code duplicated, block: B:459:0x1680  */
    /* JADX WARN: Code duplicated, block: B:462:0x16a0  */
    /* JADX WARN: Code duplicated, block: B:463:0x16a4  */
    /* JADX WARN: Code duplicated, block: B:466:0x1725  */
    /* JADX WARN: Code duplicated, block: B:469:0x1731  */
    /* JADX WARN: Code duplicated, block: B:470:0x1737  */
    /* JADX WARN: Code duplicated, block: B:480:0x185c  */
    /* JADX WARN: Code duplicated, block: B:483:0x18ed  */
    /* JADX WARN: Code duplicated, block: B:486:0x18f9  */
    /* JADX WARN: Code duplicated, block: B:487:0x18ff  */
    /* JADX WARN: Code duplicated, block: B:490:0x1932  */
    /* JADX WARN: Code duplicated, block: B:493:0x1945  */
    /* JADX WARN: Code duplicated, block: B:494:0x1948  */
    /* JADX WARN: Code duplicated, block: B:498:0x19fd  */
    /* JADX WARN: Code duplicated, block: B:499:0x19ff  */
    /* JADX WARN: Code duplicated, block: B:502:0x1a0a  */
    /* JADX WARN: Code duplicated, block: B:506:0x1a1b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:510:0x1ad2  */
    /* JADX WARN: Code duplicated, block: B:513:0x1ade  */
    /* JADX WARN: Code duplicated, block: B:514:0x1ae4  */
    /* JADX WARN: Code duplicated, block: B:517:0x1b17  */
    /* JADX WARN: Code duplicated, block: B:521:0x1b2d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:525:0x1bef  */
    /* JADX WARN: Code duplicated, block: B:528:0x1bfb  */
    /* JADX WARN: Code duplicated, block: B:529:0x1c01  */
    /* JADX WARN: Code duplicated, block: B:532:0x1c34  */
    /* JADX WARN: Code duplicated, block: B:536:0x1c4a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:540:0x1de0  */
    /* JADX WARN: Code duplicated, block: B:541:0x1de2  */
    /* JADX WARN: Code duplicated, block: B:544:0x1ded  */
    /* JADX WARN: Code duplicated, block: B:548:0x1dfa  */
    /* JADX WARN: Code duplicated, block: B:551:0x1ea4  */
    /* JADX WARN: Code duplicated, block: B:554:0x1eb0  */
    /* JADX WARN: Code duplicated, block: B:555:0x1eb6  */
    /* JADX WARN: Code duplicated, block: B:558:0x1ee9  */
    /* JADX WARN: Code duplicated, block: B:561:0x1efc  */
    /* JADX WARN: Code duplicated, block: B:562:0x1eff  */
    /* JADX WARN: Code duplicated, block: B:566:0x1fc2  */
    /* JADX WARN: Code duplicated, block: B:569:0x1fce  */
    /* JADX WARN: Code duplicated, block: B:570:0x1fd4  */
    /* JADX WARN: Code duplicated, block: B:573:0x2007  */
    /* JADX WARN: Code duplicated, block: B:577:0x201d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:581:0x2207  */
    /* JADX WARN: Code duplicated, block: B:584:0x2213  */
    /* JADX WARN: Code duplicated, block: B:585:0x2219  */
    /* JADX WARN: Code duplicated, block: B:588:0x224a  */
    /* JADX WARN: Code duplicated, block: B:592:0x2260 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:596:0x22c6  */
    /* JADX WARN: Code duplicated, block: B:597:0x22c8  */
    /* JADX WARN: Code duplicated, block: B:600:0x22d8  */
    /* JADX WARN: Code duplicated, block: B:603:0x22e3  */
    /* JADX WARN: Code duplicated, block: B:604:0x22e6  */
    /* JADX WARN: Code duplicated, block: B:608:0x238a  */
    /* JADX WARN: Code duplicated, block: B:609:0x238d  */
    /* JADX WARN: Code duplicated, block: B:612:0x239a  */
    /* JADX WARN: Code duplicated, block: B:616:0x23a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:620:0x244a  */
    public static final void PandalCard(PandalItem pandal, final boolean isVisited, boolean isInItinerary, boolean isSelected, final Function0<Unit> onToggleVisited, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Modifier modifier, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean z2;
        Function0<Unit> function4;
        int $dirty;
        int $dirty2;
        Function0<Unit> function5;
        Function0<Unit> function6;
        final Function0<Unit> function7;
        Object compositionScopedCoroutineScopeCanceller;
        Object objMutableInteractionSource;
        long autoCardMatte;
        Composer $composer2;
        long cardBorder;
        Object obj;
        final Animatable revealTranslationY;
        final Function0<Unit> function8;
        Animatable swipeOffsetX;
        boolean z3;
        boolean zChangedInstance;
        CoroutineScope coroutineScope;
        final View view;
        Object obj2;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objRememberedValue;
        float fM6622constructorimpl;
        long autoControlBorder;
        boolean z7;
        boolean z8;
        boolean z9;
        Object obj3;
        final Function0<Unit> function9;
        boolean isSelected2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function10;
        Composer composerM3652constructorimpl;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function11;
        Composer composerM3652constructorimpl2;
        long autoControlMatte;
        long autoControlBorder2;
        boolean z10;
        boolean z11;
        Object obj4;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function12;
        Composer composerM3652constructorimpl3;
        Composer composer;
        int currentCompositeKeyHash4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function13;
        Composer composerM3652constructorimpl4;
        long textPrimary;
        int currentCompositeKeyHash5;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function14;
        Composer composerM3652constructorimpl5;
        int currentCompositeKeyHash6;
        Function0<ComposeUiNode> constructor6;
        Function0<ComposeUiNode> function15;
        Composer composerM3652constructorimpl6;
        int i2;
        boolean z12;
        boolean z13;
        Object obj5;
        final PandalItem pandalItem;
        int currentCompositeKeyHash7;
        Function0<ComposeUiNode> constructor7;
        Function0<ComposeUiNode> function16;
        Composer composerM3652constructorimpl7;
        int currentCompositeKeyHash8;
        Function0<ComposeUiNode> constructor8;
        Function0<ComposeUiNode> function17;
        Composer composerM3652constructorimpl8;
        boolean z14;
        boolean z15;
        Object obj6;
        int currentCompositeKeyHash9;
        Function0<ComposeUiNode> constructor9;
        Function0<ComposeUiNode> function18;
        Composer composerM3652constructorimpl9;
        int i3;
        int currentCompositeKeyHash10;
        Function0<ComposeUiNode> constructor10;
        Function0<ComposeUiNode> function19;
        Composer composerM3652constructorimpl10;
        int currentCompositeKeyHash11;
        Function0<ComposeUiNode> constructor11;
        Function0<ComposeUiNode> function20;
        Composer composerM3652constructorimpl11;
        boolean z16;
        boolean z17;
        Object objRememberedValue2;
        Composer composer2;
        boolean z18;
        boolean z19;
        Object obj7;
        final boolean isInItinerary2;
        final Function0<Unit> function21;
        final Function0<Unit> function22;
        final boolean isSelected3;
        final Function0<Unit> function23;
        final Modifier modifier2;
        final Function0<Unit> function24;
        int i4;
        int i5;
        int currentCompositeKeyHash12;
        Function0<ComposeUiNode> constructor12;
        Function0<ComposeUiNode> function25;
        Composer composerM3652constructorimpl12;
        int i6;
        int i7;
        int currentCompositeKeyHash13;
        Function0<ComposeUiNode> constructor13;
        Function0<ComposeUiNode> function26;
        Composer composerM3652constructorimpl13;
        int currentCompositeKeyHash14;
        Function0<ComposeUiNode> constructor14;
        Function0<ComposeUiNode> function27;
        Composer composerM3652constructorimpl14;
        long j;
        long j2;
        int currentCompositeKeyHash15;
        Function0<ComposeUiNode> constructor15;
        Function0<ComposeUiNode> function28;
        Composer composerM3652constructorimpl15;
        long jM4196getWhite0d7_KjU;
        Object obj8;
        Object obj9;
        Object obj10;
        Intrinsics.checkNotNullParameter(pandal, "pandal");
        Intrinsics.checkNotNullParameter(onToggleVisited, "onToggleVisited");
        Composer $composer3 = $composer.startRestartGroup(223964717);
        ComposerKt.sourceInformation($composer3, "C(PandalCard)P(9,2!2,8,7,6,5,4)95@4254L2,96@4285L2,97@4320L2,101@4430L7,102@4463L7,103@4502L7,104@4535L24,105@4583L27,109@4760L39,110@4839L25,111@4919L227,121@5244L27,122@5301L28,124@5356L414,124@5335L435,145@5961L475,169@6822L49,170@6899L372,180@7309L1852,218@9186L1151,251@10687L112,166@6741L16558:PandalCard.kt#qonjpd");
        int $dirty3 = $changed;
        if (($changed & 6) == 0) {
            $dirty3 |= $composer3.changed(pandal) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty3 |= $composer3.changed(isVisited) ? 32 : 16;
        }
        int i8 = i & 4;
        if (i8 != 0) {
            $dirty3 |= 384;
            z = isInItinerary;
        } else if (($changed & 384) == 0) {
            z = isInItinerary;
            $dirty3 |= $composer3.changed(z) ? 256 : 128;
        } else {
            z = isInItinerary;
        }
        int i9 = i & 8;
        if (i9 != 0) {
            $dirty3 |= 3072;
            z2 = isSelected;
        } else if (($changed & 3072) == 0) {
            z2 = isSelected;
            $dirty3 |= $composer3.changed(z2) ? 2048 : 1024;
        } else {
            z2 = isSelected;
        }
        if (($changed & 24576) == 0) {
            $dirty3 |= $composer3.changedInstance(onToggleVisited) ? 16384 : 8192;
        }
        int i10 = i & 64;
        if (i10 != 0) {
            $dirty3 |= 1572864;
            function4 = function1;
        } else if ((1572864 & $changed) == 0) {
            function4 = function1;
            $dirty3 |= $composer3.changedInstance(function4) ? 1048576 : 524288;
        } else {
            function4 = function1;
        }
        int i11 = i & 128;
        if (i11 != 0) {
            $dirty3 |= 12582912;
        } else if ((12582912 & $changed) == 0) {
            $dirty3 |= $composer3.changedInstance(function2) ? 8388608 : 4194304;
        }
        int i12 = i & 256;
        if (i12 != 0) {
            $dirty = $dirty3 | 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty = $dirty3 | ($composer3.changedInstance(function3) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432);
        } else {
            $dirty = $dirty3;
        }
        int $dirty4 = i & 512;
        if ($dirty4 != 0) {
            $dirty4 = $dirty4;
            $dirty2 = $dirty | 805306368;
        } else {
            if (($changed & 805306368) == 0) {
                $dirty |= $composer3.changed(modifier) ? 536870912 : 268435456;
            }
            $dirty2 = $dirty;
        }
        if (($dirty2 & 306717843) == 306717842 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function21 = function0;
            function23 = function2;
            modifier2 = modifier;
            $composer2 = $composer3;
            pandalItem = pandal;
            isInItinerary2 = z;
            isSelected3 = z2;
            function22 = function4;
            function24 = function3;
        } else {
            boolean isInItinerary3 = i8 != 0 ? false : z;
            final boolean isSelected4 = i9 != 0 ? false : z2;
            if ((i & 32) != 0) {
                ComposerKt.sourceInformationMarkerStart($composer3, 481735087, "CC(remember):PandalCard.kt#9igjgp");
                Object objRememberedValue3 = $composer3.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    obj10 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(obj10);
                } else {
                    obj10 = objRememberedValue3;
                }
                function5 = (Function0) obj10;
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                function5 = function0;
            }
            if (i10 != 0) {
                ComposerKt.sourceInformationMarkerStart($composer3, 481736079, "CC(remember):PandalCard.kt#9igjgp");
                Object objRememberedValue4 = $composer3.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    obj9 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(obj9);
                } else {
                    obj9 = objRememberedValue4;
                }
                function6 = (Function0) obj9;
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                function6 = function4;
            }
            if (i11 != 0) {
                ComposerKt.sourceInformationMarkerStart($composer3, 481737199, "CC(remember):PandalCard.kt#9igjgp");
                Object objRememberedValue5 = $composer3.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    obj8 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(obj8);
                } else {
                    obj8 = objRememberedValue5;
                }
                function7 = (Function0) obj8;
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                function7 = function2;
            }
            Function0<Unit> function29 = i12 != 0 ? null : function3;
            Modifier.Companion modifier3 = $dirty4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(223964717, $dirty2, -1, "com.example.ui.components.PandalCard (PandalCard.kt:100)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            Function0<Unit> function30 = function29;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            View view2 = (View) objConsume2;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density density = (Density) objConsume3;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue6 = $composer3.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3));
                $composer3.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            } else {
                compositionScopedCoroutineScopeCanceller = objRememberedValue6;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) compositionScopedCoroutineScopeCanceller).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 481745640, "CC(remember):PandalCard.kt#9igjgp");
            Object objRememberedValue7 = $composer3.rememberedValue();
            int $dirty5 = $dirty2;
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                $composer3.updateRememberedValue(objRememberedValue7);
            }
            final Animatable swipeOffsetX2 = (Animatable) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            float swipeThresholdPx = density.mo362toPx0680j_4(Dp.m6622constructorimpl(95));
            ComposerKt.sourceInformationMarkerStart($composer3, 481751316, "CC(remember):PandalCard.kt#9igjgp");
            Object objRememberedValue8 = $composer3.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objMutableInteractionSource = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(objMutableInteractionSource);
            } else {
                objMutableInteractionSource = objRememberedValue8;
            }
            MutableInteractionSource interactionSource = (MutableInteractionSource) objMutableInteractionSource;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(PandalCard$lambda$9(PressInteractionKt.collectIsPressedAsState(interactionSource, $composer3, 6)) ? 0.965f : 1.0f, AnimationSpecKt.spring$default(0.75f, 500.0f, null, 4, null), 0.0f, "pandal_card_press_scale", null, $composer3, 3120, 20);
            ComposerKt.sourceInformationMarkerStart($composer3, 481766792, "CC(remember):PandalCard.kt#9igjgp");
            Object objRememberedValue9 = $composer3.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                $composer3.updateRememberedValue(objRememberedValue9);
            }
            final Animatable revealAlpha = (Animatable) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 481768617, "CC(remember):PandalCard.kt#9igjgp");
            Object objRememberedValue10 = $composer3.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = AnimatableKt.Animatable$default(16.0f, 0.0f, 2, null);
                $composer3.updateRememberedValue(objRememberedValue10);
            }
            Animatable revealTranslationY2 = (Animatable) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 481770763, "CC(remember):PandalCard.kt#9igjgp");
            boolean zChangedInstance2 = $composer3.changedInstance(revealAlpha) | $composer3.changedInstance(revealTranslationY2);
            PandalCardKt$PandalCard$4$1 pandalCardKt$PandalCard$4$1RememberedValue = $composer3.rememberedValue();
            if (zChangedInstance2 || pandalCardKt$PandalCard$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                pandalCardKt$PandalCard$4$1RememberedValue = new PandalCardKt$PandalCard$4$1(revealAlpha, revealTranslationY2, null);
                $composer3.updateRememberedValue(pandalCardKt$PandalCard$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) pandalCardKt$PandalCard$4$1RememberedValue, $composer3, 6);
            if (isSelected4) {
                autoCardMatte = ColorKt.Color(com.example.ui.theme.ColorKt.isAppDarkTheme() ? 4280818710L : 4294965229L);
            } else if (isVisited) {
                autoCardMatte = ColorKt.Color(com.example.ui.theme.ColorKt.isAppDarkTheme() ? 4279970338L : 4293457385L);
            } else if (isInItinerary3 != 0) {
                autoCardMatte = ColorKt.Color(com.example.ui.theme.ColorKt.isAppDarkTheme() ? 4280687640L : 4294964192L);
            } else {
                autoCardMatte = com.example.ui.theme.ColorKt.isAppDarkTheme() ? com.example.ui.theme.ColorKt.getAutoCardMatte() : ColorKt.Color(4294967295L);
            }
            State<Color> stateM104animateColorAsStateeuL9pac = SingleValueAnimationKt.m104animateColorAsStateeuL9pac(autoCardMatte, AnimationSpecKt.tween$default(150, 0, null, 6, null), "pandal_card_bg", null, $composer3, 432, 8);
            $composer2 = $composer3;
            if (isSelected4) {
                cardBorder = com.example.ui.theme.ColorKt.getEmberOrangeBright();
            } else if (isVisited) {
                cardBorder = com.example.ui.theme.ColorKt.getVisitedGreen();
            } else {
                cardBorder = isInItinerary3 != 0 ? com.example.ui.theme.ColorKt.getEmberOrangePrimary() : com.example.ui.theme.ColorKt.getAutoControlBorder();
            }
            RoundedCornerShape cardShape = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16));
            final boolean isHighlighted = isVisited || isInItinerary3 || isSelected4;
            long cardBorder2 = cardBorder;
            Function0<Unit> function31 = function6;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 481817310, "CC(remember):PandalCard.kt#9igjgp");
            boolean zChangedInstance3 = $composer2.changedInstance(swipeOffsetX2);
            Object objRememberedValue11 = $composer2.rememberedValue();
            if (zChangedInstance3 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj11) {
                        return PandalCardKt.PandalCard$lambda$16$lambda$15(swipeOffsetX2, (Density) obj11);
                    }
                };
                $composer2.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue11;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierOffset = OffsetKt.offset(modifierFillMaxWidth$default, (Function1) obj);
            ComposerKt.sourceInformationMarkerStart($composer2, 481820097, "CC(remember):PandalCard.kt#9igjgp");
            boolean zChangedInstance4 = ((234881024 & $dirty5) == 67108864) | $composer2.changedInstance(revealAlpha) | $composer2.changedInstance(swipeOffsetX2) | $composer2.changedInstance(revealTranslationY2) | $composer2.changed(stateAnimateFloatAsState);
            Object objRememberedValue12 = $composer2.rememberedValue();
            if (zChangedInstance4) {
                revealTranslationY = revealTranslationY2;
            } else {
                revealTranslationY = revealTranslationY2;
                if (objRememberedValue12 != Composer.INSTANCE.getEmpty()) {
                    function8 = function30;
                    swipeOffsetX = swipeOffsetX2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierOffset, (Function1) objRememberedValue12);
                ComposerKt.sourceInformationMarkerStart($composer2, 481834697, "CC(remember):PandalCard.kt#9igjgp");
                if ((234881024 & $dirty5) == 67108864) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zChangedInstance = z3 | $composer2.changedInstance(swipeOffsetX) | $composer2.changed(swipeThresholdPx) | $composer2.changedInstance(coroutineScope2) | $composer2.changedInstance(view2);
                Animatable swipeOffsetX3 = swipeOffsetX;
                Object objRememberedValue13 = $composer2.rememberedValue();
                if (!zChangedInstance || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    PandalCardKt$PandalCard$7$1 pandalCardKt$PandalCard$7$1 = new PandalCardKt$PandalCard$7$1(function8, swipeOffsetX3, swipeThresholdPx, coroutineScope2, view2, null);
                    coroutineScope = coroutineScope2;
                    view = view2;
                    obj2 = pandalCardKt$PandalCard$7$1;
                    $composer2.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue13;
                    view = view2;
                    coroutineScope = coroutineScope2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierGraphicsLayer, function8, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) obj2);
                ComposerKt.sourceInformationMarkerStart($composer2, 481894060, "CC(remember):PandalCard.kt#9igjgp");
                if (($dirty5 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zChanged = z4 | $composer2.changed(isHighlighted);
                if (($dirty5 & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zChanged | z5;
                objRememberedValue = $composer2.rememberedValue();
                if (!z6 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj11) {
                            return PandalCardKt.PandalCard$lambda$21$lambda$20(isSelected4, isHighlighted, isVisited, (DrawScope) obj11);
                        }
                    };
                    $composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierM225backgroundbw27NRU$default = BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(AnimationModifierKt.animateContentSize$default(DrawModifierKt.drawBehind(modifierPointerInput, (Function1) objRememberedValue), null, null, 3, null), cardShape), PandalCard$lambda$14(stateM104animateColorAsStateeuL9pac), null, 2, null);
                if (isSelected4) {
                    fM6622constructorimpl = Dp.m6622constructorimpl((float) 1.6d);
                } else {
                    fM6622constructorimpl = Dp.m6622constructorimpl(1);
                }
                if (isHighlighted) {
                    autoControlBorder = cardBorder2;
                } else {
                    autoControlBorder = com.example.ui.theme.ColorKt.getAutoControlBorder();
                }
                Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default, fM6622constructorimpl, autoControlBorder, cardShape);
                ComposerKt.sourceInformationMarkerStart($composer2, 481941053, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance5 = $composer2.changedInstance(view);
                if ((3670016 & $dirty5) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z20 = zChangedInstance5 | z7;
                if ((29360128 & $dirty5) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z20 | z8;
                Object objRememberedValue14 = $composer2.rememberedValue();
                if (!z9 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    function9 = function31;
                    obj3 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$23$lambda$22(function9, function7, view);
                        }
                    };
                    $composer2.updateRememberedValue(obj3);
                } else {
                    obj3 = objRememberedValue14;
                    function9 = function31;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Function0<Unit> function32 = function9;
                Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m671paddingVpY3zN4(ClickableKt.m255clickableO2vRcR0(modifierM236borderxT4_qwU, interactionSource, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) obj3), Dp.m6622constructorimpl(14), Dp.m6622constructorimpl(12)), "pandal_card_" + pandal.getId());
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                isSelected2 = isSelected4;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
                Function0<Unit> function33 = function7;
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifierTestTag);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i13 = ((((0 << 3) & 112) << 6) & 896) | 6;
                Modifier modifier4 = modifier3;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function10 = constructor;
                    $composer2.createNode(function10);
                } else {
                    function10 = constructor;
                    $composer2.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = (i13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i15 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1742980277, "C259@10924L12369:PandalCard.kt#qonjpd");
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                Function0<Unit> function34 = function8;
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer2, modifierFillMaxWidth$default2);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i16 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function11 = constructor2;
                    $composer2.createNode(function11);
                } else {
                    function11 = constructor2;
                    $composer2.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = (i16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i18 = ((438 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 93583868, "C271@11509L112,265@11183L938,288@12135L40,291@12219L9194,481@21427L39,484@21529L1754:PandalCard.kt#qonjpd");
                Modifier modifierClip = ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape());
                if (isVisited) {
                    autoControlMatte = com.example.ui.theme.ColorKt.getVisitedGreen();
                } else {
                    autoControlMatte = com.example.ui.theme.ColorKt.getAutoControlMatte();
                }
                Modifier modifierM225backgroundbw27NRU$default2 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip, autoControlMatte, null, 2, null);
                float fM6622constructorimpl2 = Dp.m6622constructorimpl(1);
                if (isVisited) {
                    autoControlBorder2 = com.example.ui.theme.ColorKt.getVisitedGreen();
                } else {
                    autoControlBorder2 = com.example.ui.theme.ColorKt.getAutoControlBorder();
                }
                Modifier modifierM236borderxT4_qwU2 = BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default2, fM6622constructorimpl2, autoControlBorder2, RoundedCornerShapeKt.getCircleShape());
                ComposerKt.sourceInformationMarkerStart($composer2, 695753939, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance6 = $composer2.changedInstance(view);
                if ((57344 & $dirty5) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zChangedInstance6 | z10;
                Object objRememberedValue15 = $composer2.rememberedValue();
                if (!z11 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    obj4 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$25$lambda$24(onToggleVisited, view);
                        }
                    };
                    $composer2.updateRememberedValue(obj4);
                } else {
                    obj4 = objRememberedValue15;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierTestTag2 = TestTagKt.testTag(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU2, false, null, null, (Function0) obj4, 7, null), "toggle_visited_" + pandal.getId());
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer2, modifierTestTag2);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i19 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function12 = constructor3;
                    $composer2.createNode(function12);
                } else {
                    function12 = constructor3;
                    $composer2.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i20 = (i19 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i21 = ((48 >> 6) & 112) | 6;
                composer = $composer2;
                ComposerKt.sourceInformationMarkerStart(composer, 1379249170, "C:PandalCard.kt#qonjpd");
                if (isVisited) {
                    composer.startReplaceGroup(1379263584);
                    ComposerKt.sourceInformation(composer, "279@11804L285");
                    ImageVector check = CheckKt.getCheck(Icons.INSTANCE.getDefault());
                    if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                        jM4196getWhite0d7_KjU = ColorKt.Color(4279181351L);
                    } else {
                        jM4196getWhite0d7_KjU = Color.INSTANCE.m4196getWhite0d7_KjU();
                    }
                    IconKt.m2150Iconww6aTOc(check, "Visited", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), jM4196getWhite0d7_KjU, composer, 432, 0);
                    composer = composer;
                } else {
                    composer.startReplaceGroup(1367564773);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(12)), $composer2, 6);
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer2, modifierWeight$default);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i22 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function13 = constructor4;
                    $composer2.createNode(function13);
                } else {
                    function13 = constructor4;
                    $composer2.useNode();
                }
                composerM3652constructorimpl4 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i23 = (i22 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i24 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1034463718, "C297@12415L10,295@12327L334,304@12679L40,306@12737L3931,406@17679L40,409@17816L3583:PandalCard.kt#qonjpd");
                String name = pandal.getName();
                TextStyle titleMedium = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleMedium();
                FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                long sp = TextUnitKt.getSp(15);
                if (isVisited) {
                    textPrimary = com.example.ui.theme.ColorKt.getTextSecondary();
                } else {
                    textPrimary = com.example.ui.theme.ColorKt.getTextPrimary();
                }
                TextKt.m2693Text4IGK_g(name, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(titleMedium, textPrimary, sp, semiBold, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 0, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(2)), $composer2, 6);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap5 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer2, modifierFillMaxWidth$default3);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i25 = ((((390 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function14 = constructor5;
                    $composer2.createNode(function14);
                } else {
                    function14 = constructor5;
                    $composer2.useNode();
                }
                composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i26 = (i25 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i27 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1036656313, "C312@13001L10,310@12905L331:PandalCard.kt#qonjpd");
                TextKt.m2693Text4IGK_g(pandal.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 0, 0, 65534);
                if (isSelected2) {
                    $composer2.startReplaceGroup(1036938009);
                    ComposerKt.sourceInformation($composer2, "320@13300L39,321@13364L912");
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer2, 6);
                    Modifier modifierClip2 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6)));
                    long emberOrangeBright = com.example.ui.theme.ColorKt.getEmberOrangeBright();
                    Modifier modifierM225backgroundbw27NRU$default3 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip2, Color.m4157copywmQWz5c(emberOrangeBright, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright) : 0.22f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright) : 0.0f), null, 2, null);
                    float fM6622constructorimpl3 = Dp.m6622constructorimpl(1);
                    long emberOrangeBright2 = com.example.ui.theme.ColorKt.getEmberOrangeBright();
                    Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default3, fM6622constructorimpl3, Color.m4157copywmQWz5c(emberOrangeBright2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright2) : 0.65f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright2) : 0.0f), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6))), Dp.m6622constructorimpl(6), Dp.m6622constructorimpl(2));
                    ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash15 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN4);
                    constructor15 = ComposeUiNode.INSTANCE.getConstructor();
                    int i28 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function28 = constructor15;
                        $composer2.createNode(function28);
                    } else {
                        function28 = constructor15;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl15 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl15, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl15, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl15.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl15.rememberedValue(), Integer.valueOf(currentCompositeKeyHash15))) {
                        composerM3652constructorimpl15.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash15));
                        composerM3652constructorimpl15.apply(Integer.valueOf(currentCompositeKeyHash15), setCompositeKeyHash6);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl15, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i29 = (i28 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i30 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 656202977, "C330@13918L10,328@13808L442:PandalCard.kt#qonjpd");
                    TextKt.m2693Text4IGK_g("FOCUSED", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(9), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), $composer2, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    $composer2.startReplaceGroup(1023737465);
                }
                $composer2.endReplaceGroup();
                if (pandal.isHighlyRated()) {
                    $composer2.startReplaceGroup(1038025520);
                    ComposerKt.sourceInformation($composer2, "341@14372L39,342@14436L1689");
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer2, 6);
                    Modifier modifierClip3 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6)));
                    if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                        i6 = 872396547;
                    } else {
                        i6 = 618231558;
                    }
                    Modifier modifierM225backgroundbw27NRU$default4 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip3, ColorKt.Color(i6), null, 2, null);
                    float fM6622constructorimpl4 = Dp.m6622constructorimpl(1);
                    if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                        i7 = 1728034563;
                    } else {
                        i7 = 1087993606;
                    }
                    Modifier modifierM671paddingVpY3zN5 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default4, fM6622constructorimpl4, ColorKt.Color(i7), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6))), Dp.m6622constructorimpl(6), Dp.m6622constructorimpl(2));
                    ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash13 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap7 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN5);
                    constructor13 = ComposeUiNode.INSTANCE.getConstructor();
                    int i31 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function26 = constructor13;
                        $composer2.createNode(function26);
                    } else {
                        function26 = constructor13;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl13 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl13, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl13, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl13.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl13.rememberedValue(), Integer.valueOf(currentCompositeKeyHash13))) {
                        composerM3652constructorimpl13.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash13));
                        composerM3652constructorimpl13.apply(Integer.valueOf(currentCompositeKeyHash13), setCompositeKeyHash7);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl13, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i32 = (i31 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    int i33 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1148016619, "C353@15068L1031:PandalCard.kt#qonjpd");
                    Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier5 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash14 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap8 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier($composer2, modifier5);
                    constructor14 = ComposeUiNode.INSTANCE.getConstructor();
                    int i34 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function27 = constructor14;
                        $composer2.createNode(function27);
                    } else {
                        function27 = constructor14;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl14 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl14, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl14, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl14.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl14.rememberedValue(), Integer.valueOf(currentCompositeKeyHash14))) {
                        composerM3652constructorimpl14.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash14));
                        composerM3652constructorimpl14.apply(Integer.valueOf(currentCompositeKeyHash14), setCompositeKeyHash8);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl14, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    int i35 = (i34 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i36 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -376770621, "C354@15154L352,360@15539L39,363@15732L10,361@15611L458:PandalCard.kt#qonjpd");
                    ImageVector star = StarKt.getStar(Icons.Filled.INSTANCE);
                    if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                        j = 4294948611L;
                    } else {
                        j = 4290796032L;
                    }
                    IconKt.m2150Iconww6aTOc(star, "Must Visit", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), ColorKt.Color(j), $composer2, 432, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), $composer2, 6);
                    TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall();
                    if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                        j2 = 4294948611L;
                    } else {
                        j2 = 4290007817L;
                    }
                    TextKt.m2693Text4IGK_g("Must Visit", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall, ColorKt.Color(j2), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    $composer2.startReplaceGroup(1023737465);
                }
                $composer2.endReplaceGroup();
                if (isVisited) {
                    $composer2.startReplaceGroup(1039807431);
                    ComposerKt.sourceInformation($composer2, "374@16210L39,377@16378L10,375@16274L354");
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer2, 6);
                    TextKt.m2693Text4IGK_g("• Visited", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getVisitedGreen(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                } else {
                    $composer2.startReplaceGroup(1023737465);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (pandal.getHighlight() != null) {
                    $composer2.startReplaceGroup(1038565668);
                    ComposerKt.sourceInformation($composer2, "387@16738L40,388@16799L844");
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                    Modifier modifierClip4 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6)));
                    if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                        i4 = 651785990;
                    } else {
                        i4 = 549476864;
                    }
                    Modifier modifierM225backgroundbw27NRU$default5 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip4, ColorKt.Color(i4), null, 2, null);
                    float fM6622constructorimpl5 = Dp.m6622constructorimpl(1);
                    if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                        i5 = 869889798;
                    } else {
                        i5 = 817912320;
                    }
                    Modifier modifierM671paddingVpY3zN6 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default5, fM6622constructorimpl5, ColorKt.Color(i5), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6))), Dp.m6622constructorimpl(7), Dp.m6622constructorimpl(2));
                    ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash12 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap9 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN6);
                    constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                    int i37 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function25 = constructor12;
                        $composer2.createNode(function25);
                    } else {
                        function25 = constructor12;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl12 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl12, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl12.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl12.rememberedValue(), Integer.valueOf(currentCompositeKeyHash12))) {
                        composerM3652constructorimpl12.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash12));
                        composerM3652constructorimpl12.apply(Integer.valueOf(currentCompositeKeyHash12), setCompositeKeyHash9);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl12, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i38 = (i37 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i39 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1545157327, "C397@17370L10,395@17261L360:PandalCard.kt#qonjpd");
                    TextKt.m2693Text4IGK_g(pandal.getHighlight(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getFestiveGold(), TextUnitKt.getSp(10.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 0, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    $composer2.startReplaceGroup(1021953109);
                }
                $composer2.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer2, 6);
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal horizontalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier6 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_4, centerVertically4, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap10 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier($composer2, modifier6);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i40 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function15 = constructor6;
                    $composer2.createNode(function15);
                } else {
                    function15 = constructor6;
                    $composer2.useNode();
                }
                composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl6.getInserting()) {
                    i2 = 432;
                } else {
                    i2 = 432;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i41 = (i40 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    int i42 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1963638788, "C419@18333L200,414@18040L1635,452@20034L204,447@19741L1640:PandalCard.kt#qonjpd");
                    Modifier modifierM236borderxT4_qwU3 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8)));
                    ComposerKt.sourceInformationMarkerStart($composer2, 478991418, "CC(remember):PandalCard.kt#9igjgp");
                    boolean zChangedInstance7 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                    if (($dirty5 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zChangedInstance7 | z12;
                    Object objRememberedValue16 = $composer2.rememberedValue();
                    if (!z13 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        pandalItem = pandal;
                        obj5 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$33$lambda$32(context, pandalItem, view);
                            }
                        };
                        $composer2.updateRememberedValue(obj5);
                    } else {
                        obj5 = objRememberedValue16;
                        pandalItem = pandal;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Modifier modifierTestTag3 = TestTagKt.testTag(PaddingKt.m671paddingVpY3zN4(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU3, false, null, null, (Function0) obj5, 7, null), Dp.m6622constructorimpl(7), Dp.m6622constructorimpl((float) 3.5d)), "card_toilet_" + pandalItem.getId());
                    Alignment center2 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap11 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier($composer2, modifierTestTag3);
                    constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                    int i43 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function16 = constructor7;
                        $composer2.createNode(function16);
                    } else {
                        function16 = constructor7;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl7 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                        composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                        composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash11);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    int i44 = (i43 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    int i45 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1038521007, "C427@18783L870:PandalCard.kt#qonjpd");
                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier7 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically5, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier($composer2, modifier7);
                    constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    int i46 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function17 = constructor8;
                        $composer2.createNode(function17);
                    } else {
                        function17 = constructor8;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl8 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                        composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                        composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash12);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    int i47 = (i46 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    int i48 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2099835681, "C428@18865L284,434@19178L39,437@19356L10,435@19246L381:PandalCard.kt#qonjpd");
                    IconKt.m2150Iconww6aTOc(WcKt.getWc(Icons.Filled.INSTANCE), "Toilets", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getEmberOrangeBright(), $composer2, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                    TextKt.m2693Text4IGK_g("Toilets", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Modifier modifierM236borderxT4_qwU4 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8)));
                    ComposerKt.sourceInformationMarkerStart($composer2, 479045854, "CC(remember):PandalCard.kt#9igjgp");
                    boolean zChangedInstance8 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                    if (($dirty5 & 14) == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zChangedInstance8 | z14;
                    Object objRememberedValue17 = $composer2.rememberedValue();
                    if (!z15 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                        obj6 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$37$lambda$36(context, pandalItem, view);
                            }
                        };
                        $composer2.updateRememberedValue(obj6);
                    } else {
                        obj6 = objRememberedValue17;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Modifier modifierTestTag4 = TestTagKt.testTag(PaddingKt.m671paddingVpY3zN4(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU4, false, null, null, (Function0) obj6, 7, null), Dp.m6622constructorimpl(7), Dp.m6622constructorimpl((float) 3.5d)), "card_food_" + pandalItem.getId());
                    Alignment center3 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap13 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier($composer2, modifierTestTag4);
                    constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                    int i49 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function18 = constructor9;
                        $composer2.createNode(function18);
                    } else {
                        function18 = constructor9;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl9 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl9.getInserting()) {
                        i3 = 48;
                    } else {
                        i3 = 48;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                        int i50 = (i49 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                        int i51 = ((i3 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -147727771, "C460@20486L873:PandalCard.kt#qonjpd");
                        Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Modifier modifier8 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically6, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap14 = $composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier($composer2, modifier8);
                        constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                        int i52 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function19 = constructor10;
                            $composer2.createNode(function19);
                        } else {
                            function19 = constructor10;
                            $composer2.useNode();
                        }
                        composerM3652constructorimpl10 = Updater.m3652constructorimpl($composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl10.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl10.rememberedValue(), Integer.valueOf(currentCompositeKeyHash10))) {
                            composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                            composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash14);
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                        int i53 = (i52 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                        int i54 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 745412405, "C461@20568L290,467@20887L39,470@21062L10,468@20955L378:PandalCard.kt#qonjpd");
                        IconKt.m2150Iconww6aTOc(RestaurantKt.getRestaurant(Icons.Filled.INSTANCE), "Restaurants", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getFestiveGold(), $composer2, 432, 0);
                        SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                        TextKt.m2693Text4IGK_g("Food", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), r1, 6);
                        Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
                        ComposerKt.sourceInformationMarkerStart(r1, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Modifier modifier9 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(end, centerVertically7, r1, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
                        CompositionLocalMap currentCompositionLocalMap15 = r1.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(r1, modifier9);
                        constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                        int i55 = ((((432 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(r1.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        r1.startReusableNode();
                        if (r1.getInserting()) {
                            function20 = constructor11;
                            r1.createNode(function20);
                        } else {
                            function20 = constructor11;
                            r1.useNode();
                        }
                        composerM3652constructorimpl11 = Updater.m3652constructorimpl(r1);
                        Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl11.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl11.rememberedValue(), Integer.valueOf(currentCompositeKeyHash11))) {
                            composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                            composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash15);
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                        int i56 = (i55 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(r1, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                        int i57 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(r1, -2010675604, "C490@21783L147,489@21741L824,511@22657L153,510@22615L654:PandalCard.kt#qonjpd");
                        ComposerKt.sourceInformationMarkerStart(r1, -1727428526, "CC(remember):PandalCard.kt#9igjgp");
                        boolean zChangedInstance9 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                        if (($dirty5 & 14) == 4) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        z17 = zChangedInstance9 | z16;
                        objRememberedValue2 = r1.rememberedValue();
                        if (z17) {
                            composer2 = r1;
                        } else {
                            composer2 = r1;
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                            Composer composer3 = composer2;
                            ComposerKt.sourceInformationMarkerStart(composer3, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                            boolean zChangedInstance10 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                            if (($dirty5 & 14) == 4) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            z19 = zChangedInstance10 | z18;
                            Object objRememberedValue18 = composer3.rememberedValue();
                            if (!z19 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                                obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                                    }
                                };
                                composer3.updateRememberedValue(obj7);
                            } else {
                                obj7 = objRememberedValue18;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(r1);
                            r1.endNode();
                            ComposerKt.sourceInformationMarkerEnd(r1);
                            ComposerKt.sourceInformationMarkerEnd(r1);
                            ComposerKt.sourceInformationMarkerEnd(r1);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            isInItinerary2 = isInItinerary3;
                            function21 = function5;
                            function22 = function32;
                            isSelected3 = isSelected2;
                            function23 = function33;
                            modifier2 = modifier4;
                            function24 = function34;
                        }
                        objRememberedValue2 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$43$lambda$42(context, pandalItem, view);
                            }
                        };
                        r1.updateRememberedValue(objRememberedValue2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        Composer composer4 = composer2;
                        ComposerKt.sourceInformationMarkerStart(composer4, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                        boolean zChangedInstance11 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                        if (($dirty5 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z19 = zChangedInstance11 | z18;
                        Object objRememberedValue19 = composer4.rememberedValue();
                        if (z19) {
                        }
                        obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                            }
                        };
                        composer4.updateRememberedValue(obj7);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        r1.endNode();
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        isInItinerary2 = isInItinerary3;
                        function21 = function5;
                        function22 = function32;
                        isSelected3 = isSelected2;
                        function23 = function33;
                        modifier2 = modifier4;
                        function24 = function34;
                    }
                    composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                    composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash13);
                    Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    int i58 = (i49 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    int i59 = ((i3 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -147727771, "C460@20486L873:PandalCard.kt#qonjpd");
                    Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier10 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically8, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap16 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier($composer2, modifier10);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int i510 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function19 = constructor10;
                        $composer2.createNode(function19);
                    } else {
                        function19 = constructor10;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl10 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl10.getInserting()) {
                    }
                    composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                    composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash16);
                    Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                    int i511 = (i510 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                    int i512 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 745412405, "C461@20568L290,467@20887L39,470@21062L10,468@20955L378:PandalCard.kt#qonjpd");
                    IconKt.m2150Iconww6aTOc(RestaurantKt.getRestaurant(Icons.Filled.INSTANCE), "Restaurants", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getFestiveGold(), $composer2, 432, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                    TextKt.m2693Text4IGK_g("Food", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), r1, 6);
                    Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.Horizontal end2 = Arrangement.INSTANCE.getEnd();
                    ComposerKt.sourceInformationMarkerStart(r1, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier11 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(end2, centerVertically9, r1, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
                    CompositionLocalMap currentCompositionLocalMap17 = r1.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(r1, modifier11);
                    constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                    int i513 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(r1.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    r1.startReusableNode();
                    if (r1.getInserting()) {
                        function20 = constructor11;
                        r1.createNode(function20);
                    } else {
                        function20 = constructor11;
                        r1.useNode();
                    }
                    composerM3652constructorimpl11 = Updater.m3652constructorimpl(r1);
                    Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyRowMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl11.getInserting()) {
                    }
                    composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                    composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash17);
                    Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                    int i514 = (i513 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(r1, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                    int i515 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(r1, -2010675604, "C490@21783L147,489@21741L824,511@22657L153,510@22615L654:PandalCard.kt#qonjpd");
                    ComposerKt.sourceInformationMarkerStart(r1, -1727428526, "CC(remember):PandalCard.kt#9igjgp");
                    boolean zChangedInstance12 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                    if (($dirty5 & 14) == 4) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = zChangedInstance12 | z16;
                    objRememberedValue2 = r1.rememberedValue();
                    if (z17) {
                        composer2 = r1;
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        Composer composer5 = composer2;
                        ComposerKt.sourceInformationMarkerStart(composer5, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                        boolean zChangedInstance13 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                        if (($dirty5 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z19 = zChangedInstance13 | z18;
                        Object objRememberedValue110 = composer5.rememberedValue();
                        if (z19) {
                        }
                        obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                            }
                        };
                        composer5.updateRememberedValue(obj7);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        r1.endNode();
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        isInItinerary2 = isInItinerary3;
                        function21 = function5;
                        function22 = function32;
                        isSelected3 = isSelected2;
                        function23 = function33;
                        modifier2 = modifier4;
                        function24 = function34;
                    } else {
                        composer2 = r1;
                    }
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$43$lambda$42(context, pandalItem, view);
                        }
                    };
                    r1.updateRememberedValue(objRememberedValue2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    Composer composer6 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer6, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                    boolean zChangedInstance14 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                    if (($dirty5 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = zChangedInstance14 | z18;
                    Object objRememberedValue111 = composer6.rememberedValue();
                    if (z19) {
                    }
                    obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                        }
                    };
                    composer6.updateRememberedValue(obj7);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    r1.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    isInItinerary2 = isInItinerary3;
                    function21 = function5;
                    function22 = function32;
                    isSelected3 = isSelected2;
                    function23 = function33;
                    modifier2 = modifier4;
                    function24 = function34;
                }
                composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash10);
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                int i410 = (i40 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                int i411 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1963638788, "C419@18333L200,414@18040L1635,452@20034L204,447@19741L1640:PandalCard.kt#qonjpd");
                Modifier modifierM236borderxT4_qwU5 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8)));
                ComposerKt.sourceInformationMarkerStart($composer2, 478991418, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance15 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                if (($dirty5 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zChangedInstance15 | z12;
                Object objRememberedValue112 = $composer2.rememberedValue();
                if (z13) {
                }
                pandalItem = pandal;
                obj5 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$33$lambda$32(context, pandalItem, view);
                    }
                };
                $composer2.updateRememberedValue(obj5);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierTestTag5 = TestTagKt.testTag(PaddingKt.m671paddingVpY3zN4(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU5, false, null, null, (Function0) obj5, 7, null), Dp.m6622constructorimpl(7), Dp.m6622constructorimpl((float) 3.5d)), "card_toilet_" + pandalItem.getId());
                Alignment center4 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap18 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier($composer2, modifierTestTag5);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int i412 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function16 = constructor7;
                    $composer2.createNode(function16);
                } else {
                    function16 = constructor7;
                    $composer2.useNode();
                }
                composerM3652constructorimpl7 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl7.getInserting()) {
                }
                composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash18);
                Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                int i413 = (i412 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                int i414 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1038521007, "C427@18783L870:PandalCard.kt#qonjpd");
                Alignment.Vertical centerVertically10 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier12 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically10, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap19 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier($composer2, modifier12);
                constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i415 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function17 = constructor8;
                    $composer2.createNode(function17);
                } else {
                    function17 = constructor8;
                    $composer2.useNode();
                }
                composerM3652constructorimpl8 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl8.getInserting()) {
                }
                composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash19);
                Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                int i416 = (i415 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                int i417 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2099835681, "C428@18865L284,434@19178L39,437@19356L10,435@19246L381:PandalCard.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(WcKt.getWc(Icons.Filled.INSTANCE), "Toilets", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getEmberOrangeBright(), $composer2, 3504, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                TextKt.m2693Text4IGK_g("Toilets", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierM236borderxT4_qwU6 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8)));
                ComposerKt.sourceInformationMarkerStart($composer2, 479045854, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance16 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                if (($dirty5 & 14) == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChangedInstance16 | z14;
                Object objRememberedValue113 = $composer2.rememberedValue();
                if (z15) {
                    obj6 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$37$lambda$36(context, pandalItem, view);
                        }
                    };
                    $composer2.updateRememberedValue(obj6);
                } else {
                    obj6 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$37$lambda$36(context, pandalItem, view);
                        }
                    };
                    $composer2.updateRememberedValue(obj6);
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierTestTag6 = TestTagKt.testTag(PaddingKt.m671paddingVpY3zN4(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU6, false, null, null, (Function0) obj6, 7, null), Dp.m6622constructorimpl(7), Dp.m6622constructorimpl((float) 3.5d)), "card_food_" + pandalItem.getId());
                Alignment center5 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap110 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier($composer2, modifierTestTag6);
                constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int i418 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function18 = constructor9;
                    $composer2.createNode(function18);
                } else {
                    function18 = constructor9;
                    $composer2.useNode();
                }
                composerM3652constructorimpl9 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl9.getInserting()) {
                    i3 = 48;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                    int i516 = (i418 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                    int i517 = ((i3 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -147727771, "C460@20486L873:PandalCard.kt#qonjpd");
                    Alignment.Vertical centerVertically11 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier13 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically11, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap111 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier($composer2, modifier13);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int i518 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function19 = constructor10;
                        $composer2.createNode(function19);
                    } else {
                        function19 = constructor10;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl10 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl10.getInserting()) {
                    }
                    composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                    composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash111);
                    Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i519 = (i518 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                    int i5110 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 745412405, "C461@20568L290,467@20887L39,470@21062L10,468@20955L378:PandalCard.kt#qonjpd");
                    IconKt.m2150Iconww6aTOc(RestaurantKt.getRestaurant(Icons.Filled.INSTANCE), "Restaurants", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getFestiveGold(), $composer2, 432, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                    TextKt.m2693Text4IGK_g("Food", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), r1, 6);
                    Alignment.Vertical centerVertically12 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.Horizontal end3 = Arrangement.INSTANCE.getEnd();
                    ComposerKt.sourceInformationMarkerStart(r1, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier14 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(end3, centerVertically12, r1, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
                    CompositionLocalMap currentCompositionLocalMap112 = r1.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(r1, modifier14);
                    constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                    int i5111 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(r1.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    r1.startReusableNode();
                    if (r1.getInserting()) {
                        function20 = constructor11;
                        r1.createNode(function20);
                    } else {
                        function20 = constructor11;
                        r1.useNode();
                    }
                    composerM3652constructorimpl11 = Updater.m3652constructorimpl(r1);
                    Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyRowMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl11.getInserting()) {
                    }
                    composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                    composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash112);
                    Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5112 = (i5111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(r1, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                    int i5113 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(r1, -2010675604, "C490@21783L147,489@21741L824,511@22657L153,510@22615L654:PandalCard.kt#qonjpd");
                    ComposerKt.sourceInformationMarkerStart(r1, -1727428526, "CC(remember):PandalCard.kt#9igjgp");
                    boolean zChangedInstance17 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                    if (($dirty5 & 14) == 4) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = zChangedInstance17 | z16;
                    objRememberedValue2 = r1.rememberedValue();
                    if (z17) {
                        composer2 = r1;
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        Composer composer7 = composer2;
                        ComposerKt.sourceInformationMarkerStart(composer7, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                        boolean zChangedInstance18 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                        if (($dirty5 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z19 = zChangedInstance18 | z18;
                        Object objRememberedValue114 = composer7.rememberedValue();
                        if (z19) {
                        }
                        obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                            }
                        };
                        composer7.updateRememberedValue(obj7);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer7, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        r1.endNode();
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        isInItinerary2 = isInItinerary3;
                        function21 = function5;
                        function22 = function32;
                        isSelected3 = isSelected2;
                        function23 = function33;
                        modifier2 = modifier4;
                        function24 = function34;
                    } else {
                        composer2 = r1;
                    }
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$43$lambda$42(context, pandalItem, view);
                        }
                    };
                    r1.updateRememberedValue(objRememberedValue2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    Composer composer8 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer8, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                    boolean zChangedInstance19 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                    if (($dirty5 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = zChangedInstance19 | z18;
                    Object objRememberedValue115 = composer8.rememberedValue();
                    if (z19) {
                    }
                    obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                        }
                    };
                    composer8.updateRememberedValue(obj7);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer8, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    r1.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    isInItinerary2 = isInItinerary3;
                    function21 = function5;
                    function22 = function32;
                    isSelected3 = isSelected2;
                    function23 = function33;
                    modifier2 = modifier4;
                    function24 = function34;
                } else {
                    i3 = 48;
                }
                composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash110);
                Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                int i5114 = (i418 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                int i5115 = ((i3 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -147727771, "C460@20486L873:PandalCard.kt#qonjpd");
                Alignment.Vertical centerVertically13 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier15 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy13 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically13, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap113 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier($composer2, modifier15);
                constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int i5116 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function19 = constructor10;
                    $composer2.createNode(function19);
                } else {
                    function19 = constructor10;
                    $composer2.useNode();
                }
                composerM3652constructorimpl10 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl10.getInserting()) {
                }
                composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash113);
                Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                int i5117 = (i5116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                int i5118 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 745412405, "C461@20568L290,467@20887L39,470@21062L10,468@20955L378:PandalCard.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(RestaurantKt.getRestaurant(Icons.Filled.INSTANCE), "Restaurants", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getFestiveGold(), $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                TextKt.m2693Text4IGK_g("Food", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), r1, 6);
                Alignment.Vertical centerVertically14 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal end4 = Arrangement.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart(r1, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier16 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy14 = RowKt.rowMeasurePolicy(end4, centerVertically14, r1, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
                CompositionLocalMap currentCompositionLocalMap114 = r1.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(r1, modifier16);
                constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                int i5119 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(r1.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                r1.startReusableNode();
                if (r1.getInserting()) {
                    function20 = constructor11;
                    r1.createNode(function20);
                } else {
                    function20 = constructor11;
                    r1.useNode();
                }
                composerM3652constructorimpl11 = Updater.m3652constructorimpl(r1);
                Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyRowMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl11.getInserting()) {
                }
                composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash114);
                Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                int i51110 = (i5119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(r1, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
                int i51111 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(r1, -2010675604, "C490@21783L147,489@21741L824,511@22657L153,510@22615L654:PandalCard.kt#qonjpd");
                ComposerKt.sourceInformationMarkerStart(r1, -1727428526, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance110 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                if (($dirty5 & 14) == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = zChangedInstance110 | z16;
                objRememberedValue2 = r1.rememberedValue();
                if (z17) {
                    composer2 = r1;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    Composer composer9 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer9, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                    boolean zChangedInstance111 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                    if (($dirty5 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = zChangedInstance111 | z18;
                    Object objRememberedValue116 = composer9.rememberedValue();
                    if (z19) {
                    }
                    obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                        }
                    };
                    composer9.updateRememberedValue(obj7);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer9, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    r1.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    isInItinerary2 = isInItinerary3;
                    function21 = function5;
                    function22 = function32;
                    isSelected3 = isSelected2;
                    function23 = function33;
                    modifier2 = modifier4;
                    function24 = function34;
                } else {
                    composer2 = r1;
                }
                objRememberedValue2 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$43$lambda$42(context, pandalItem, view);
                    }
                };
                r1.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                Composer composer10 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer10, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance112 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                if (($dirty5 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                z19 = zChangedInstance112 | z18;
                Object objRememberedValue117 = composer10.rememberedValue();
                if (z19) {
                }
                obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                    }
                };
                composer10.updateRememberedValue(obj7);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer10, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ComposerKt.sourceInformationMarkerEnd(r1);
                r1.endNode();
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                isInItinerary2 = isInItinerary3;
                function21 = function5;
                function22 = function32;
                isSelected3 = isSelected2;
                function23 = function33;
                modifier2 = modifier4;
                function24 = function34;
            }
            function8 = function30;
            swipeOffsetX = swipeOffsetX2;
            objRememberedValue12 = new Function1() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj11) {
                    return PandalCardKt.PandalCard$lambda$18$lambda$17(function8, revealAlpha, swipeOffsetX2, revealTranslationY, stateAnimateFloatAsState, (GraphicsLayerScope) obj11);
                }
            };
            $composer2.updateRememberedValue(objRememberedValue12);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(modifierOffset, (Function1) objRememberedValue12);
            ComposerKt.sourceInformationMarkerStart($composer2, 481834697, "CC(remember):PandalCard.kt#9igjgp");
            if ((234881024 & $dirty5) == 67108864) {
                z3 = true;
            } else {
                z3 = false;
            }
            zChangedInstance = z3 | $composer2.changedInstance(swipeOffsetX) | $composer2.changed(swipeThresholdPx) | $composer2.changedInstance(coroutineScope2) | $composer2.changedInstance(view2);
            Animatable swipeOffsetX4 = swipeOffsetX;
            Object objRememberedValue118 = $composer2.rememberedValue();
            if (zChangedInstance) {
            }
            PandalCardKt$PandalCard$7$1 pandalCardKt$PandalCard$7$2 = new PandalCardKt$PandalCard$7$1(function8, swipeOffsetX4, swipeThresholdPx, coroutineScope2, view2, null);
            coroutineScope = coroutineScope2;
            view = view2;
            obj2 = pandalCardKt$PandalCard$7$2;
            $composer2.updateRememberedValue(obj2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierGraphicsLayer2, function8, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) obj2);
            ComposerKt.sourceInformationMarkerStart($composer2, 481894060, "CC(remember):PandalCard.kt#9igjgp");
            if (($dirty5 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zChanged2 = z4 | $composer2.changed(isHighlighted);
            if (($dirty5 & 112) == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = zChanged2 | z5;
            objRememberedValue = $composer2.rememberedValue();
            if (!z6) {
            }
            objRememberedValue = new Function1() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj11) {
                    return PandalCardKt.PandalCard$lambda$21$lambda$20(isSelected4, isHighlighted, isVisited, (DrawScope) obj11);
                }
            };
            $composer2.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierM225backgroundbw27NRU$default6 = BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(AnimationModifierKt.animateContentSize$default(DrawModifierKt.drawBehind(modifierPointerInput2, (Function1) objRememberedValue), null, null, 3, null), cardShape), PandalCard$lambda$14(stateM104animateColorAsStateeuL9pac), null, 2, null);
            if (isSelected4) {
                fM6622constructorimpl = Dp.m6622constructorimpl((float) 1.6d);
            } else {
                fM6622constructorimpl = Dp.m6622constructorimpl(1);
            }
            if (isHighlighted) {
                autoControlBorder = cardBorder2;
            } else {
                autoControlBorder = com.example.ui.theme.ColorKt.getAutoControlBorder();
            }
            Modifier modifierM236borderxT4_qwU7 = BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default6, fM6622constructorimpl, autoControlBorder, cardShape);
            ComposerKt.sourceInformationMarkerStart($composer2, 481941053, "CC(remember):PandalCard.kt#9igjgp");
            boolean zChangedInstance20 = $composer2.changedInstance(view);
            if ((3670016 & $dirty5) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z21 = zChangedInstance20 | z7;
            if ((29360128 & $dirty5) == 8388608) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z21 | z8;
            Object objRememberedValue119 = $composer2.rememberedValue();
            if (z9) {
            }
            function9 = function31;
            obj3 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PandalCardKt.PandalCard$lambda$23$lambda$22(function9, function7, view);
                }
            };
            $composer2.updateRememberedValue(obj3);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Function0<Unit> function35 = function9;
            Modifier modifierTestTag7 = TestTagKt.testTag(PaddingKt.m671paddingVpY3zN4(ClickableKt.m255clickableO2vRcR0(modifierM236borderxT4_qwU7, interactionSource, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) obj3), Dp.m6622constructorimpl(14), Dp.m6622constructorimpl(12)), "pandal_card_" + pandal.getId());
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            isSelected2 = isSelected4;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap20 = $composer2.getCurrentCompositionLocalMap();
            Function0<Unit> function36 = function7;
            Modifier modifierMaterializeModifier20 = ComposedModifierKt.materializeModifier($composer2, modifierTestTag7);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i110 = ((((0 << 3) & 112) << 6) & 896) | 6;
            Modifier modifier17 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function10 = constructor;
                $composer2.createNode(function10);
            } else {
                function10 = constructor;
                $composer2.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap20, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash20 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash20);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier20, ComposeUiNode.INSTANCE.getSetModifier());
            int i111 = (i110 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
            int i112 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1742980277, "C259@10924L12369:PandalCard.kt#qonjpd");
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically15 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            Function0<Unit> function37 = function8;
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy15 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically15, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap21 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier21 = ComposedModifierKt.materializeModifier($composer2, modifierFillMaxWidth$default4);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i113 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function11 = constructor2;
                $composer2.createNode(function11);
            } else {
                function11 = constructor2;
                $composer2.useNode();
            }
            composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap21, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash21 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash21);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier21, ComposeUiNode.INSTANCE.getSetModifier());
            int i114 = (i113 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i115 = ((438 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 93583868, "C271@11509L112,265@11183L938,288@12135L40,291@12219L9194,481@21427L39,484@21529L1754:PandalCard.kt#qonjpd");
            Modifier modifierClip5 = ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape());
            if (isVisited) {
                autoControlMatte = com.example.ui.theme.ColorKt.getVisitedGreen();
            } else {
                autoControlMatte = com.example.ui.theme.ColorKt.getAutoControlMatte();
            }
            Modifier modifierM225backgroundbw27NRU$default7 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip5, autoControlMatte, null, 2, null);
            float fM6622constructorimpl6 = Dp.m6622constructorimpl(1);
            if (isVisited) {
                autoControlBorder2 = com.example.ui.theme.ColorKt.getVisitedGreen();
            } else {
                autoControlBorder2 = com.example.ui.theme.ColorKt.getAutoControlBorder();
            }
            Modifier modifierM236borderxT4_qwU8 = BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default7, fM6622constructorimpl6, autoControlBorder2, RoundedCornerShapeKt.getCircleShape());
            ComposerKt.sourceInformationMarkerStart($composer2, 695753939, "CC(remember):PandalCard.kt#9igjgp");
            boolean zChangedInstance21 = $composer2.changedInstance(view);
            if ((57344 & $dirty5) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zChangedInstance21 | z10;
            Object objRememberedValue120 = $composer2.rememberedValue();
            if (z11) {
            }
            obj4 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$25$lambda$24(onToggleVisited, view);
                }
            };
            $composer2.updateRememberedValue(obj4);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierTestTag8 = TestTagKt.testTag(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU8, false, null, null, (Function0) obj4, 7, null), "toggle_visited_" + pandal.getId());
            Alignment center6 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(center6, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap22 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier22 = ComposedModifierKt.materializeModifier($composer2, modifierTestTag8);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i116 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function12 = constructor3;
                $composer2.createNode(function12);
            } else {
                function12 = constructor3;
                $composer2.useNode();
            }
            composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash22 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl3.getInserting()) {
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash22);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
            int i210 = (i116 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
            int i211 = ((48 >> 6) & 112) | 6;
            composer = $composer2;
            ComposerKt.sourceInformationMarkerStart(composer, 1379249170, "C:PandalCard.kt#qonjpd");
            if (isVisited) {
                composer.startReplaceGroup(1379263584);
                ComposerKt.sourceInformation(composer, "279@11804L285");
                ImageVector check2 = CheckKt.getCheck(Icons.INSTANCE.getDefault());
                if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                    jM4196getWhite0d7_KjU = ColorKt.Color(4279181351L);
                } else {
                    jM4196getWhite0d7_KjU = Color.INSTANCE.m4196getWhite0d7_KjU();
                }
                IconKt.m2150Iconww6aTOc(check2, "Visited", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), jM4196getWhite0d7_KjU, composer, 432, 0);
                composer = composer;
            } else {
                composer.startReplaceGroup(1367564773);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(12)), $composer2, 6);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap23 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier23 = ComposedModifierKt.materializeModifier($composer2, modifierWeight$default2);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i212 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function13 = constructor4;
                $composer2.createNode(function13);
            } else {
                function13 = constructor4;
                $composer2.useNode();
            }
            composerM3652constructorimpl4 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap23, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash23 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl4.getInserting()) {
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash23);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier23, ComposeUiNode.INSTANCE.getSetModifier());
            int i213 = (i212 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i214 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1034463718, "C297@12415L10,295@12327L334,304@12679L40,306@12737L3931,406@17679L40,409@17816L3583:PandalCard.kt#qonjpd");
            String name2 = pandal.getName();
            TextStyle titleMedium2 = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleMedium();
            FontWeight semiBold2 = FontWeight.INSTANCE.getSemiBold();
            long sp2 = TextUnitKt.getSp(15);
            if (isVisited) {
                textPrimary = com.example.ui.theme.ColorKt.getTextSecondary();
            } else {
                textPrimary = com.example.ui.theme.ColorKt.getTextPrimary();
            }
            TextKt.m2693Text4IGK_g(name2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(titleMedium2, textPrimary, sp2, semiBold2, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 0, 0, 65534);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(2)), $composer2, 6);
            Alignment.Vertical centerVertically16 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy16 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically16, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap24 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier24 = ComposedModifierKt.materializeModifier($composer2, modifierFillMaxWidth$default5);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i215 = ((((390 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function14 = constructor5;
                $composer2.createNode(function14);
            } else {
                function14 = constructor5;
                $composer2.useNode();
            }
            composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap24, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash24 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl5.getInserting()) {
            }
            composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
            composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash24);
            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier24, ComposeUiNode.INSTANCE.getSetModifier());
            int i216 = (i215 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
            int i217 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1036656313, "C312@13001L10,310@12905L331:PandalCard.kt#qonjpd");
            TextKt.m2693Text4IGK_g(pandal.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 0, 0, 65534);
            if (isSelected2) {
                $composer2.startReplaceGroup(1036938009);
                ComposerKt.sourceInformation($composer2, "320@13300L39,321@13364L912");
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer2, 6);
                Modifier modifierClip6 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6)));
                long emberOrangeBright3 = com.example.ui.theme.ColorKt.getEmberOrangeBright();
                Modifier modifierM225backgroundbw27NRU$default8 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip6, Color.m4157copywmQWz5c(emberOrangeBright3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright3) : 0.22f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright3) : 0.0f), null, 2, null);
                float fM6622constructorimpl7 = Dp.m6622constructorimpl(1);
                long emberOrangeBright4 = com.example.ui.theme.ColorKt.getEmberOrangeBright();
                Modifier modifierM671paddingVpY3zN7 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default8, fM6622constructorimpl7, Color.m4157copywmQWz5c(emberOrangeBright4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright4) : 0.65f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright4) : 0.0f), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6))), Dp.m6622constructorimpl(6), Dp.m6622constructorimpl(2));
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash15 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap25 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier25 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN7);
                constructor15 = ComposeUiNode.INSTANCE.getConstructor();
                int i218 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function28 = constructor15;
                    $composer2.createNode(function28);
                } else {
                    function28 = constructor15;
                    $composer2.useNode();
                }
                composerM3652constructorimpl15 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl15, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl15, currentCompositionLocalMap25, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash25 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl15.getInserting()) {
                }
                composerM3652constructorimpl15.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash15));
                composerM3652constructorimpl15.apply(Integer.valueOf(currentCompositeKeyHash15), setCompositeKeyHash25);
                Updater.m3659setimpl(composerM3652constructorimpl15, modifierMaterializeModifier25, ComposeUiNode.INSTANCE.getSetModifier());
                int i219 = (i218 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                int i310 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 656202977, "C330@13918L10,328@13808L442:PandalCard.kt#qonjpd");
                TextKt.m2693Text4IGK_g("FOCUSED", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(9), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), $composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                $composer2.startReplaceGroup(1023737465);
            }
            $composer2.endReplaceGroup();
            if (pandal.isHighlyRated()) {
                $composer2.startReplaceGroup(1038025520);
                ComposerKt.sourceInformation($composer2, "341@14372L39,342@14436L1689");
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer2, 6);
                Modifier modifierClip7 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6)));
                if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                    i6 = 872396547;
                } else {
                    i6 = 618231558;
                }
                Modifier modifierM225backgroundbw27NRU$default9 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip7, ColorKt.Color(i6), null, 2, null);
                float fM6622constructorimpl8 = Dp.m6622constructorimpl(1);
                if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                    i7 = 1728034563;
                } else {
                    i7 = 1087993606;
                }
                Modifier modifierM671paddingVpY3zN8 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default9, fM6622constructorimpl8, ColorKt.Color(i7), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6))), Dp.m6622constructorimpl(6), Dp.m6622constructorimpl(2));
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash13 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap26 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier26 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN8);
                constructor13 = ComposeUiNode.INSTANCE.getConstructor();
                int i311 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function26 = constructor13;
                    $composer2.createNode(function26);
                } else {
                    function26 = constructor13;
                    $composer2.useNode();
                }
                composerM3652constructorimpl13 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl13, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl13, currentCompositionLocalMap26, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash26 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl13.getInserting()) {
                }
                composerM3652constructorimpl13.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash13));
                composerM3652constructorimpl13.apply(Integer.valueOf(currentCompositeKeyHash13), setCompositeKeyHash26);
                Updater.m3659setimpl(composerM3652constructorimpl13, modifierMaterializeModifier26, ComposeUiNode.INSTANCE.getSetModifier());
                int i312 = (i311 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                int i313 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1148016619, "C353@15068L1031:PandalCard.kt#qonjpd");
                Alignment.Vertical centerVertically17 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier18 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy17 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically17, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash14 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap27 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier27 = ComposedModifierKt.materializeModifier($composer2, modifier18);
                constructor14 = ComposeUiNode.INSTANCE.getConstructor();
                int i314 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function27 = constructor14;
                    $composer2.createNode(function27);
                } else {
                    function27 = constructor14;
                    $composer2.useNode();
                }
                composerM3652constructorimpl14 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl14, measurePolicyRowMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl14, currentCompositionLocalMap27, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash27 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl14.getInserting()) {
                }
                composerM3652constructorimpl14.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash14));
                composerM3652constructorimpl14.apply(Integer.valueOf(currentCompositeKeyHash14), setCompositeKeyHash27);
                Updater.m3659setimpl(composerM3652constructorimpl14, modifierMaterializeModifier27, ComposeUiNode.INSTANCE.getSetModifier());
                int i315 = (i314 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance16 = RowScopeInstance.INSTANCE;
                int i316 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -376770621, "C354@15154L352,360@15539L39,363@15732L10,361@15611L458:PandalCard.kt#qonjpd");
                ImageVector star2 = StarKt.getStar(Icons.Filled.INSTANCE);
                if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                    j = 4294948611L;
                } else {
                    j = 4290796032L;
                }
                IconKt.m2150Iconww6aTOc(star2, "Must Visit", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), ColorKt.Color(j), $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), $composer2, 6);
                TextStyle labelSmall2 = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall();
                if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                    j2 = 4294948611L;
                } else {
                    j2 = 4290007817L;
                }
                TextKt.m2693Text4IGK_g("Must Visit", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall2, ColorKt.Color(j2), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                $composer2.startReplaceGroup(1023737465);
            }
            $composer2.endReplaceGroup();
            if (isVisited) {
                $composer2.startReplaceGroup(1039807431);
                ComposerKt.sourceInformation($composer2, "374@16210L39,377@16378L10,375@16274L354");
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer2, 6);
                TextKt.m2693Text4IGK_g("• Visited", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getVisitedGreen(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
            } else {
                $composer2.startReplaceGroup(1023737465);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (pandal.getHighlight() != null) {
                $composer2.startReplaceGroup(1038565668);
                ComposerKt.sourceInformation($composer2, "387@16738L40,388@16799L844");
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                Modifier modifierClip8 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6)));
                if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                    i4 = 651785990;
                } else {
                    i4 = 549476864;
                }
                Modifier modifierM225backgroundbw27NRU$default10 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip8, ColorKt.Color(i4), null, 2, null);
                float fM6622constructorimpl9 = Dp.m6622constructorimpl(1);
                if (com.example.ui.theme.ColorKt.isAppDarkTheme()) {
                    i5 = 869889798;
                } else {
                    i5 = 817912320;
                }
                Modifier modifierM671paddingVpY3zN9 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default10, fM6622constructorimpl9, ColorKt.Color(i5), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6))), Dp.m6622constructorimpl(7), Dp.m6622constructorimpl(2));
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash12 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap28 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier28 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN9);
                constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                int i317 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function25 = constructor12;
                    $composer2.createNode(function25);
                } else {
                    function25 = constructor12;
                    $composer2.useNode();
                }
                composerM3652constructorimpl12 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl12, currentCompositionLocalMap28, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash28 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl12.getInserting()) {
                }
                composerM3652constructorimpl12.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash12));
                composerM3652constructorimpl12.apply(Integer.valueOf(currentCompositeKeyHash12), setCompositeKeyHash28);
                Updater.m3659setimpl(composerM3652constructorimpl12, modifierMaterializeModifier28, ComposeUiNode.INSTANCE.getSetModifier());
                int i318 = (i317 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
                int i319 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1545157327, "C397@17370L10,395@17261L360:PandalCard.kt#qonjpd");
                TextKt.m2693Text4IGK_g(pandal.getHighlight(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getFestiveGold(), TextUnitKt.getSp(10.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                $composer2.startReplaceGroup(1021953109);
            }
            $composer2.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer2, 6);
            Alignment.Vertical centerVertically18 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal horizontalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier19 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy18 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_5, centerVertically18, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap115 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier($composer2, modifier19);
            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int i419 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function15 = constructor6;
                $composer2.createNode(function15);
            } else {
                function15 = constructor6;
                $composer2.useNode();
            }
            composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyRowMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl6.getInserting()) {
                i2 = 432;
                if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                int i4110 = (i419 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance17 = RowScopeInstance.INSTANCE;
                int i4111 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1963638788, "C419@18333L200,414@18040L1635,452@20034L204,447@19741L1640:PandalCard.kt#qonjpd");
                Modifier modifierM236borderxT4_qwU9 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8)));
                ComposerKt.sourceInformationMarkerStart($composer2, 478991418, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance113 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                if (($dirty5 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zChangedInstance113 | z12;
                Object objRememberedValue1110 = $composer2.rememberedValue();
                if (z13) {
                }
                pandalItem = pandal;
                obj5 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$33$lambda$32(context, pandalItem, view);
                    }
                };
                $composer2.updateRememberedValue(obj5);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierTestTag9 = TestTagKt.testTag(PaddingKt.m671paddingVpY3zN4(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU9, false, null, null, (Function0) obj5, 7, null), Dp.m6622constructorimpl(7), Dp.m6622constructorimpl((float) 3.5d)), "card_toilet_" + pandalItem.getId());
                Alignment center7 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(center7, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap116 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier($composer2, modifierTestTag9);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int i4112 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function16 = constructor7;
                    $composer2.createNode(function16);
                } else {
                    function16 = constructor7;
                    $composer2.useNode();
                }
                composerM3652constructorimpl7 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl7.getInserting()) {
                }
                composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash116);
                Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                int i4113 = (i4112 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.INSTANCE;
                int i4114 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1038521007, "C427@18783L870:PandalCard.kt#qonjpd");
                Alignment.Vertical centerVertically19 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier110 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy19 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically19, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap117 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier($composer2, modifier110);
                constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i4115 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function17 = constructor8;
                    $composer2.createNode(function17);
                } else {
                    function17 = constructor8;
                    $composer2.useNode();
                }
                composerM3652constructorimpl8 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl8.getInserting()) {
                }
                composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash117);
                Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                int i4116 = (i4115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance18 = RowScopeInstance.INSTANCE;
                int i4117 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2099835681, "C428@18865L284,434@19178L39,437@19356L10,435@19246L381:PandalCard.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(WcKt.getWc(Icons.Filled.INSTANCE), "Toilets", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getEmberOrangeBright(), $composer2, 3504, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                TextKt.m2693Text4IGK_g("Toilets", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierM236borderxT4_qwU10 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8)));
                ComposerKt.sourceInformationMarkerStart($composer2, 479045854, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance114 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                if (($dirty5 & 14) == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChangedInstance114 | z14;
                Object objRememberedValue1111 = $composer2.rememberedValue();
                if (z15) {
                    obj6 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$37$lambda$36(context, pandalItem, view);
                        }
                    };
                    $composer2.updateRememberedValue(obj6);
                } else {
                    obj6 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$37$lambda$36(context, pandalItem, view);
                        }
                    };
                    $composer2.updateRememberedValue(obj6);
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierTestTag10 = TestTagKt.testTag(PaddingKt.m671paddingVpY3zN4(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU10, false, null, null, (Function0) obj6, 7, null), Dp.m6622constructorimpl(7), Dp.m6622constructorimpl((float) 3.5d)), "card_food_" + pandalItem.getId());
                Alignment center8 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(center8, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap118 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier($composer2, modifierTestTag10);
                constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int i4118 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function18 = constructor9;
                    $composer2.createNode(function18);
                } else {
                    function18 = constructor9;
                    $composer2.useNode();
                }
                composerM3652constructorimpl9 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl9.getInserting()) {
                    i3 = 48;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                    int i51112 = (i4118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.INSTANCE;
                    int i51113 = ((i3 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -147727771, "C460@20486L873:PandalCard.kt#qonjpd");
                    Alignment.Vertical centerVertically110 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier111 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy110 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically110, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap119 = $composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier($composer2, modifier111);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int i51114 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function19 = constructor10;
                        $composer2.createNode(function19);
                    } else {
                        function19 = constructor10;
                        $composer2.useNode();
                    }
                    composerM3652constructorimpl10 = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl10.getInserting()) {
                    }
                    composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                    composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash119);
                    Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                    int i51115 = (i51114 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance19 = RowScopeInstance.INSTANCE;
                    int i51116 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 745412405, "C461@20568L290,467@20887L39,470@21062L10,468@20955L378:PandalCard.kt#qonjpd");
                    IconKt.m2150Iconww6aTOc(RestaurantKt.getRestaurant(Icons.Filled.INSTANCE), "Restaurants", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getFestiveGold(), $composer2, 432, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                    TextKt.m2693Text4IGK_g("Food", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), r1, 6);
                    Alignment.Vertical centerVertically111 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.Horizontal end5 = Arrangement.INSTANCE.getEnd();
                    ComposerKt.sourceInformationMarkerStart(r1, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier112 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy111 = RowKt.rowMeasurePolicy(end5, centerVertically111, r1, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
                    CompositionLocalMap currentCompositionLocalMap1110 = r1.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(r1, modifier112);
                    constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                    int i51117 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(r1.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    r1.startReusableNode();
                    if (r1.getInserting()) {
                        function20 = constructor11;
                        r1.createNode(function20);
                    } else {
                        function20 = constructor11;
                        r1.useNode();
                    }
                    composerM3652constructorimpl11 = Updater.m3652constructorimpl(r1);
                    Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyRowMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl11.getInserting()) {
                    }
                    composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                    composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash1110);
                    Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                    int i51118 = (i51117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(r1, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance110 = RowScopeInstance.INSTANCE;
                    int i51119 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(r1, -2010675604, "C490@21783L147,489@21741L824,511@22657L153,510@22615L654:PandalCard.kt#qonjpd");
                    ComposerKt.sourceInformationMarkerStart(r1, -1727428526, "CC(remember):PandalCard.kt#9igjgp");
                    boolean zChangedInstance115 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                    if (($dirty5 & 14) == 4) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = zChangedInstance115 | z16;
                    objRememberedValue2 = r1.rememberedValue();
                    if (z17) {
                        composer2 = r1;
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        Composer composer11 = composer2;
                        ComposerKt.sourceInformationMarkerStart(composer11, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                        boolean zChangedInstance116 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                        if (($dirty5 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z19 = zChangedInstance116 | z18;
                        Object objRememberedValue1112 = composer11.rememberedValue();
                        if (z19) {
                        }
                        obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                            }
                        };
                        composer11.updateRememberedValue(obj7);
                        ComposerKt.sourceInformationMarkerEnd(composer11);
                        IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer11, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        ComposerKt.sourceInformationMarkerEnd(composer11);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        r1.endNode();
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd(r1);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        isInItinerary2 = isInItinerary3;
                        function21 = function5;
                        function22 = function35;
                        isSelected3 = isSelected2;
                        function23 = function36;
                        modifier2 = modifier17;
                        function24 = function37;
                    } else {
                        composer2 = r1;
                    }
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$43$lambda$42(context, pandalItem, view);
                        }
                    };
                    r1.updateRememberedValue(objRememberedValue2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    Composer composer12 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer12, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                    boolean zChangedInstance117 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                    if (($dirty5 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = zChangedInstance117 | z18;
                    Object objRememberedValue1113 = composer12.rememberedValue();
                    if (z19) {
                    }
                    obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                        }
                    };
                    composer12.updateRememberedValue(obj7);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer12, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    r1.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    isInItinerary2 = isInItinerary3;
                    function21 = function5;
                    function22 = function35;
                    isSelected3 = isSelected2;
                    function23 = function36;
                    modifier2 = modifier17;
                    function24 = function37;
                } else {
                    i3 = 48;
                }
                composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash118);
                Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                int i511110 = (i4118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.INSTANCE;
                int i511111 = ((i3 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -147727771, "C460@20486L873:PandalCard.kt#qonjpd");
                Alignment.Vertical centerVertically112 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier113 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy112 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically112, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1111 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier($composer2, modifier113);
                constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int i511112 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function19 = constructor10;
                    $composer2.createNode(function19);
                } else {
                    function19 = constructor10;
                    $composer2.useNode();
                }
                composerM3652constructorimpl10 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl10.getInserting()) {
                }
                composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash1111);
                Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
                int i511113 = (i511112 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance111 = RowScopeInstance.INSTANCE;
                int i511114 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 745412405, "C461@20568L290,467@20887L39,470@21062L10,468@20955L378:PandalCard.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(RestaurantKt.getRestaurant(Icons.Filled.INSTANCE), "Restaurants", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getFestiveGold(), $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                TextKt.m2693Text4IGK_g("Food", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), r1, 6);
                Alignment.Vertical centerVertically113 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal end6 = Arrangement.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart(r1, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier114 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy113 = RowKt.rowMeasurePolicy(end6, centerVertically113, r1, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
                CompositionLocalMap currentCompositionLocalMap1112 = r1.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(r1, modifier114);
                constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                int i511115 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(r1.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                r1.startReusableNode();
                if (r1.getInserting()) {
                    function20 = constructor11;
                    r1.createNode(function20);
                } else {
                    function20 = constructor11;
                    r1.useNode();
                }
                composerM3652constructorimpl11 = Updater.m3652constructorimpl(r1);
                Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyRowMeasurePolicy113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl11.getInserting()) {
                }
                composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash1112);
                Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
                int i511116 = (i511115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(r1, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance112 = RowScopeInstance.INSTANCE;
                int i511117 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(r1, -2010675604, "C490@21783L147,489@21741L824,511@22657L153,510@22615L654:PandalCard.kt#qonjpd");
                ComposerKt.sourceInformationMarkerStart(r1, -1727428526, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance118 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                if (($dirty5 & 14) == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = zChangedInstance118 | z16;
                objRememberedValue2 = r1.rememberedValue();
                if (z17) {
                    composer2 = r1;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    Composer composer13 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer13, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                    boolean zChangedInstance119 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                    if (($dirty5 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = zChangedInstance119 | z18;
                    Object objRememberedValue1114 = composer13.rememberedValue();
                    if (z19) {
                    }
                    obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                        }
                    };
                    composer13.updateRememberedValue(obj7);
                    ComposerKt.sourceInformationMarkerEnd(composer13);
                    IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer13, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer13);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    r1.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    isInItinerary2 = isInItinerary3;
                    function21 = function5;
                    function22 = function35;
                    isSelected3 = isSelected2;
                    function23 = function36;
                    modifier2 = modifier17;
                    function24 = function37;
                } else {
                    composer2 = r1;
                }
                objRememberedValue2 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$43$lambda$42(context, pandalItem, view);
                    }
                };
                r1.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                Composer composer14 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer14, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance1110 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                if (($dirty5 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                z19 = zChangedInstance1110 | z18;
                Object objRememberedValue1115 = composer14.rememberedValue();
                if (z19) {
                }
                obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                    }
                };
                composer14.updateRememberedValue(obj7);
                ComposerKt.sourceInformationMarkerEnd(composer14);
                IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer14, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                ComposerKt.sourceInformationMarkerEnd(composer14);
                ComposerKt.sourceInformationMarkerEnd(r1);
                r1.endNode();
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                isInItinerary2 = isInItinerary3;
                function21 = function5;
                function22 = function35;
                isSelected3 = isSelected2;
                function23 = function36;
                modifier2 = modifier17;
                function24 = function37;
            } else {
                i2 = 432;
            }
            composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
            composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash115);
            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
            int i4119 = (i419 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance113 = RowScopeInstance.INSTANCE;
            int i41110 = ((i2 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1963638788, "C419@18333L200,414@18040L1635,452@20034L204,447@19741L1640:PandalCard.kt#qonjpd");
            Modifier modifierM236borderxT4_qwU11 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8)));
            ComposerKt.sourceInformationMarkerStart($composer2, 478991418, "CC(remember):PandalCard.kt#9igjgp");
            boolean zChangedInstance1111 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
            if (($dirty5 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = zChangedInstance1111 | z12;
            Object objRememberedValue1116 = $composer2.rememberedValue();
            if (z13) {
            }
            pandalItem = pandal;
            obj5 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$33$lambda$32(context, pandalItem, view);
                }
            };
            $composer2.updateRememberedValue(obj5);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierTestTag11 = TestTagKt.testTag(PaddingKt.m671paddingVpY3zN4(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU11, false, null, null, (Function0) obj5, 7, null), Dp.m6622constructorimpl(7), Dp.m6622constructorimpl((float) 3.5d)), "card_toilet_" + pandalItem.getId());
            Alignment center9 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy17 = BoxKt.maybeCachedBoxMeasurePolicy(center9, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap1113 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier($composer2, modifierTestTag11);
            constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int i41111 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function16 = constructor7;
                $composer2.createNode(function16);
            } else {
                function16 = constructor7;
                $composer2.useNode();
            }
            composerM3652constructorimpl7 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl7.getInserting()) {
            }
            composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
            composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash1113);
            Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
            int i41112 = (i41111 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.INSTANCE;
            int i41113 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1038521007, "C427@18783L870:PandalCard.kt#qonjpd");
            Alignment.Vertical centerVertically114 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier115 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy114 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically114, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap1114 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier($composer2, modifier115);
            constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            int i41114 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function17 = constructor8;
                $composer2.createNode(function17);
            } else {
                function17 = constructor8;
                $composer2.useNode();
            }
            composerM3652constructorimpl8 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl8.getInserting()) {
            }
            composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
            composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash1114);
            Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier1114, ComposeUiNode.INSTANCE.getSetModifier());
            int i41115 = (i41114 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance114 = RowScopeInstance.INSTANCE;
            int i41116 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2099835681, "C428@18865L284,434@19178L39,437@19356L10,435@19246L381:PandalCard.kt#qonjpd");
            IconKt.m2150Iconww6aTOc(WcKt.getWc(Icons.Filled.INSTANCE), "Toilets", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getEmberOrangeBright(), $composer2, 3504, 0);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
            TextKt.m2693Text4IGK_g("Toilets", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierM236borderxT4_qwU12 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8)));
            ComposerKt.sourceInformationMarkerStart($composer2, 479045854, "CC(remember):PandalCard.kt#9igjgp");
            boolean zChangedInstance1112 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
            if (($dirty5 & 14) == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zChangedInstance1112 | z14;
            Object objRememberedValue1117 = $composer2.rememberedValue();
            if (z15) {
                obj6 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$37$lambda$36(context, pandalItem, view);
                    }
                };
                $composer2.updateRememberedValue(obj6);
            } else {
                obj6 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$37$lambda$36(context, pandalItem, view);
                    }
                };
                $composer2.updateRememberedValue(obj6);
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierTestTag12 = TestTagKt.testTag(PaddingKt.m671paddingVpY3zN4(ClickableKt.m258clickableXHw0xAI$default(modifierM236borderxT4_qwU12, false, null, null, (Function0) obj6, 7, null), Dp.m6622constructorimpl(7), Dp.m6622constructorimpl((float) 3.5d)), "card_food_" + pandalItem.getId());
            Alignment center10 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy18 = BoxKt.maybeCachedBoxMeasurePolicy(center10, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap1115 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier($composer2, modifierTestTag12);
            constructor9 = ComposeUiNode.INSTANCE.getConstructor();
            int i41117 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function18 = constructor9;
                $composer2.createNode(function18);
            } else {
                function18 = constructor9;
                $composer2.useNode();
            }
            composerM3652constructorimpl9 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl9.getInserting()) {
                i3 = 48;
                if (!Intrinsics.areEqual(composerM3652constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
                int i511118 = (i41117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance111 = BoxScopeInstance.INSTANCE;
                int i511119 = ((i3 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -147727771, "C460@20486L873:PandalCard.kt#qonjpd");
                Alignment.Vertical centerVertically115 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier116 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy115 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically115, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1116 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1116 = ComposedModifierKt.materializeModifier($composer2, modifier116);
                constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int i5111110 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function19 = constructor10;
                    $composer2.createNode(function19);
                } else {
                    function19 = constructor10;
                    $composer2.useNode();
                }
                composerM3652constructorimpl10 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl10.getInserting()) {
                }
                composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash1116);
                Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier1116, ComposeUiNode.INSTANCE.getSetModifier());
                int i5111111 = (i5111110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance115 = RowScopeInstance.INSTANCE;
                int i5111112 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 745412405, "C461@20568L290,467@20887L39,470@21062L10,468@20955L378:PandalCard.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(RestaurantKt.getRestaurant(Icons.Filled.INSTANCE), "Restaurants", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getFestiveGold(), $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                TextKt.m2693Text4IGK_g("Food", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), r1, 6);
                Alignment.Vertical centerVertically116 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal end7 = Arrangement.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart(r1, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier117 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy116 = RowKt.rowMeasurePolicy(end7, centerVertically116, r1, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
                CompositionLocalMap currentCompositionLocalMap1117 = r1.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1117 = ComposedModifierKt.materializeModifier(r1, modifier117);
                constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                int i5111113 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(r1.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                r1.startReusableNode();
                if (r1.getInserting()) {
                    function20 = constructor11;
                    r1.createNode(function20);
                } else {
                    function20 = constructor11;
                    r1.useNode();
                }
                composerM3652constructorimpl11 = Updater.m3652constructorimpl(r1);
                Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyRowMeasurePolicy116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl11.getInserting()) {
                }
                composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash1117);
                Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier1117, ComposeUiNode.INSTANCE.getSetModifier());
                int i5111114 = (i5111113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(r1, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance116 = RowScopeInstance.INSTANCE;
                int i5111115 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(r1, -2010675604, "C490@21783L147,489@21741L824,511@22657L153,510@22615L654:PandalCard.kt#qonjpd");
                ComposerKt.sourceInformationMarkerStart(r1, -1727428526, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance1113 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                if (($dirty5 & 14) == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = zChangedInstance1113 | z16;
                objRememberedValue2 = r1.rememberedValue();
                if (z17) {
                    composer2 = r1;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    Composer composer15 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer15, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                    boolean zChangedInstance1114 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                    if (($dirty5 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = zChangedInstance1114 | z18;
                    Object objRememberedValue1118 = composer15.rememberedValue();
                    if (z19) {
                    }
                    obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                        }
                    };
                    composer15.updateRememberedValue(obj7);
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer15, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    r1.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd(r1);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    isInItinerary2 = isInItinerary3;
                    function21 = function5;
                    function22 = function35;
                    isSelected3 = isSelected2;
                    function23 = function36;
                    modifier2 = modifier17;
                    function24 = function37;
                } else {
                    composer2 = r1;
                }
                objRememberedValue2 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$43$lambda$42(context, pandalItem, view);
                    }
                };
                r1.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                Composer composer16 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer16, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance1115 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                if (($dirty5 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                z19 = zChangedInstance1115 | z18;
                Object objRememberedValue1119 = composer16.rememberedValue();
                if (z19) {
                }
                obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                    }
                };
                composer16.updateRememberedValue(obj7);
                ComposerKt.sourceInformationMarkerEnd(composer16);
                IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer16, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                ComposerKt.sourceInformationMarkerEnd(composer16);
                ComposerKt.sourceInformationMarkerEnd(r1);
                r1.endNode();
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                isInItinerary2 = isInItinerary3;
                function21 = function5;
                function22 = function35;
                isSelected3 = isSelected2;
                function23 = function36;
                modifier2 = modifier17;
                function24 = function37;
            } else {
                i3 = 48;
            }
            composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
            composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash1115);
            Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
            int i5111116 = (i41117 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance112 = BoxScopeInstance.INSTANCE;
            int i5111117 = ((i3 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -147727771, "C460@20486L873:PandalCard.kt#qonjpd");
            Alignment.Vertical centerVertically117 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier118 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy117 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically117, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap1118 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1118 = ComposedModifierKt.materializeModifier($composer2, modifier118);
            constructor10 = ComposeUiNode.INSTANCE.getConstructor();
            int i5111118 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function19 = constructor10;
                $composer2.createNode(function19);
            } else {
                function19 = constructor10;
                $composer2.useNode();
            }
            composerM3652constructorimpl10 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl10.getInserting()) {
            }
            composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
            composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash1118);
            Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier1118, ComposeUiNode.INSTANCE.getSetModifier());
            int i5111119 = (i5111118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance117 = RowScopeInstance.INSTANCE;
            int i51111110 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 745412405, "C461@20568L290,467@20887L39,470@21062L10,468@20955L378:PandalCard.kt#qonjpd");
            IconKt.m2150Iconww6aTOc(RestaurantKt.getRestaurant(Icons.Filled.INSTANCE), "Restaurants", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(11)), com.example.ui.theme.ColorKt.getFestiveGold(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
            TextKt.m2693Text4IGK_g("Food", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), com.example.ui.theme.ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), r1, 6);
            Alignment.Vertical centerVertically118 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal end8 = Arrangement.INSTANCE.getEnd();
            ComposerKt.sourceInformationMarkerStart(r1, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier119 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy118 = RowKt.rowMeasurePolicy(end8, centerVertically118, r1, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
            CompositionLocalMap currentCompositionLocalMap1119 = r1.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1119 = ComposedModifierKt.materializeModifier(r1, modifier119);
            constructor11 = ComposeUiNode.INSTANCE.getConstructor();
            int i51111111 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(r1.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            r1.startReusableNode();
            if (r1.getInserting()) {
                function20 = constructor11;
                r1.createNode(function20);
            } else {
                function20 = constructor11;
                r1.useNode();
            }
            composerM3652constructorimpl11 = Updater.m3652constructorimpl(r1);
            Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyRowMeasurePolicy118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl11.getInserting()) {
            }
            composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
            composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash1119);
            Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier1119, ComposeUiNode.INSTANCE.getSetModifier());
            int i51111112 = (i51111111 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(r1, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance118 = RowScopeInstance.INSTANCE;
            int i51111113 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(r1, -2010675604, "C490@21783L147,489@21741L824,511@22657L153,510@22615L654:PandalCard.kt#qonjpd");
            ComposerKt.sourceInformationMarkerStart(r1, -1727428526, "CC(remember):PandalCard.kt#9igjgp");
            boolean zChangedInstance1116 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
            if (($dirty5 & 14) == 4) {
                z16 = true;
            } else {
                z16 = false;
            }
            z17 = zChangedInstance1116 | z16;
            objRememberedValue2 = r1.rememberedValue();
            if (z17) {
                composer2 = r1;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                Composer composer17 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer17, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
                boolean zChangedInstance1117 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
                if (($dirty5 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                z19 = zChangedInstance1117 | z18;
                Object objRememberedValue11110 = composer17.rememberedValue();
                if (z19) {
                }
                obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                    }
                };
                composer17.updateRememberedValue(obj7);
                ComposerKt.sourceInformationMarkerEnd(composer17);
                IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer17, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                ComposerKt.sourceInformationMarkerEnd(composer17);
                ComposerKt.sourceInformationMarkerEnd(r1);
                r1.endNode();
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd(r1);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                isInItinerary2 = isInItinerary3;
                function21 = function5;
                function22 = function35;
                isSelected3 = isSelected2;
                function23 = function36;
                modifier2 = modifier17;
                function24 = function37;
            } else {
                composer2 = r1;
            }
            objRememberedValue2 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$43$lambda$42(context, pandalItem, view);
                }
            };
            r1.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), com.example.ui.theme.ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), com.example.ui.theme.ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6980getLambda$504105822$app(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            Composer composer18 = composer2;
            ComposerKt.sourceInformationMarkerStart(composer18, -1727400552, "CC(remember):PandalCard.kt#9igjgp");
            boolean zChangedInstance1118 = $composer2.changedInstance(view) | $composer2.changedInstance(context);
            if (($dirty5 & 14) == 4) {
                z18 = true;
            } else {
                z18 = false;
            }
            z19 = zChangedInstance1118 | z18;
            Object objRememberedValue11111 = composer18.rememberedValue();
            if (z19) {
            }
            obj7 = new Function0() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PandalCardKt.PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(context, pandalItem, view);
                }
            };
            composer18.updateRememberedValue(obj7);
            ComposerKt.sourceInformationMarkerEnd(composer18);
            IconButtonKt.IconButton((Function0) obj7, TestTagKt.testTag(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), "share_button_" + pandalItem.getId()), false, null, null, ComposableSingletons$PandalCardKt.INSTANCE.m6979getLambda$287541813$app(), composer18, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            ComposerKt.sourceInformationMarkerEnd(composer18);
            ComposerKt.sourceInformationMarkerEnd(r1);
            r1.endNode();
            ComposerKt.sourceInformationMarkerEnd(r1);
            ComposerKt.sourceInformationMarkerEnd(r1);
            ComposerKt.sourceInformationMarkerEnd(r1);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            isInItinerary2 = isInItinerary3;
            function21 = function5;
            function22 = function35;
            isSelected3 = isSelected2;
            function23 = function36;
            modifier2 = modifier17;
            function24 = function37;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final PandalItem pandalItem2 = pandalItem;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.PandalCardKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj11, Object obj12) {
                    return PandalCardKt.PandalCard$lambda$49(pandalItem2, isVisited, isInItinerary2, isSelected3, onToggleVisited, function21, function22, function23, function24, modifier2, $changed, i, (Composer) obj11, ((Integer) obj12).intValue());
                }
            });
        }
    }

    private static final boolean PandalCard$lambda$9(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final float PandalCard$lambda$10(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PandalCard$performTactileHaptic(View view) {
        try {
            view.performHapticFeedback(0);
        } catch (Exception e) {
        }
    }

    private static final long PandalCard$lambda$14(State<Color> state) {
        return ((Color) state.getValue()).m4169unboximpl();
    }

    static final IntOffset PandalCard$lambda$16$lambda$15(Animatable $swipeOffsetX, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m6741boximpl(IntOffsetKt.IntOffset(MathKt.roundToInt(((Number) $swipeOffsetX.getValue()).floatValue()), 0));
    }

    static final Unit PandalCard$lambda$18$lambda$17(Function0 $onDismiss, Animatable $revealAlpha, Animatable $swipeOffsetX, Animatable $revealTranslationY, State $pressScale$delegate, GraphicsLayerScope graphicsLayer) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        if ($onDismiss != null) {
            fFloatValue = ((Number) $revealAlpha.getValue()).floatValue() * RangesKt.coerceIn(1.0f - (Math.abs(((Number) $swipeOffsetX.getValue()).floatValue()) / 320.0f), 0.1f, 1.0f);
        } else {
            fFloatValue = ((Number) $revealAlpha.getValue()).floatValue();
        }
        graphicsLayer.setAlpha(fFloatValue);
        graphicsLayer.setTranslationY(((Number) $revealTranslationY.getValue()).floatValue());
        graphicsLayer.setScaleX(PandalCard$lambda$10($pressScale$delegate));
        graphicsLayer.setScaleY(PandalCard$lambda$10($pressScale$delegate));
        return Unit.INSTANCE;
    }

    static final Unit PandalCard$lambda$21$lambda$20(boolean $isSelected, boolean $isHighlighted, boolean $isVisited, DrawScope drawBehind) {
        long emberOrangeGlowHalo;
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        if ($isSelected) {
            Brush.Companion companion = Brush.INSTANCE;
            long emberOrangeBright = com.example.ui.theme.ColorKt.getEmberOrangeBright();
            DrawScope.m4689drawCircleV9BoPsw$default(drawBehind, companion.m4122radialGradientP_VxKs((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m4149boximpl(Color.m4157copywmQWz5c(emberOrangeBright, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright) : 0.28f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright) : 0.0f)), Color.m4149boximpl(Color.INSTANCE.m4194getTransparent0d7_KjU())}), (8 & 2) != 0 ? Offset.INSTANCE.m3933getUnspecifiedF1C5BW0() : drawBehind.mo4708getCenterF1C5BW0(), (8 & 4) != 0 ? Float.POSITIVE_INFINITY : Size.m3985getMaxDimensionimpl(drawBehind.mo4709getSizeNHjbRc()) * 0.85f, (8 & 8) != 0 ? TileMode.INSTANCE.m4531getClamp3opZhB0() : 0), 0.0f, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        } else if ($isHighlighted) {
            if ($isVisited) {
                long visitedGreen = com.example.ui.theme.ColorKt.getVisitedGreen();
                emberOrangeGlowHalo = Color.m4157copywmQWz5c(visitedGreen, (14 & 1) != 0 ? Color.m4161getAlphaimpl(visitedGreen) : 0.18f, (14 & 2) != 0 ? Color.m4165getRedimpl(visitedGreen) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(visitedGreen) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(visitedGreen) : 0.0f);
            } else {
                emberOrangeGlowHalo = com.example.ui.theme.ColorKt.getEmberOrangeGlowHalo();
            }
            long glowColor = emberOrangeGlowHalo;
            DrawScope.m4689drawCircleV9BoPsw$default(drawBehind, Brush.INSTANCE.m4122radialGradientP_VxKs((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m4149boximpl(glowColor), Color.m4149boximpl(Color.INSTANCE.m4194getTransparent0d7_KjU())}), (8 & 2) != 0 ? Offset.INSTANCE.m3933getUnspecifiedF1C5BW0() : drawBehind.mo4708getCenterF1C5BW0(), (8 & 4) != 0 ? Float.POSITIVE_INFINITY : Size.m3985getMaxDimensionimpl(drawBehind.mo4709getSizeNHjbRc()) * 0.75f, (8 & 8) != 0 ? TileMode.INSTANCE.m4531getClamp3opZhB0() : 0), 0.0f, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        } else {
            DrawScope.m4705drawRoundRectuAw5IA$default(drawBehind, com.example.ui.theme.ColorKt.getEmberOrangeGlowSoft(), 0L, 0L, CornerRadiusKt.CornerRadius(drawBehind.mo362toPx0680j_4(Dp.m6622constructorimpl(16)), drawBehind.mo362toPx0680j_4(Dp.m6622constructorimpl(16))), null, 0.0f, null, 0, 246, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit PandalCard$lambda$23$lambda$22(Function0 $onSelect, Function0 $onOpenDetail, View $view) {
        PandalCard$performTactileHaptic($view);
        $onSelect.invoke();
        $onOpenDetail.invoke();
        return Unit.INSTANCE;
    }

    static final Unit PandalCard$lambda$48$lambda$47$lambda$25$lambda$24(Function0 $onToggleVisited, View $view) {
        PandalCard$performTactileHaptic($view);
        $onToggleVisited.invoke();
        return Unit.INSTANCE;
    }

    static final Unit PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$33$lambda$32(Context $context, PandalItem $pandal, View $view) {
        PandalCard$performTactileHaptic($view);
        IntentUtils.INSTANCE.openNearbyToilets($context, $pandal.getName() + ", " + $pandal.getZone() + ", Kolkata");
        return Unit.INSTANCE;
    }

    static final Unit PandalCard$lambda$48$lambda$47$lambda$41$lambda$40$lambda$37$lambda$36(Context $context, PandalItem $pandal, View $view) {
        PandalCard$performTactileHaptic($view);
        IntentUtils.INSTANCE.openNearbyRestaurants($context, $pandal.getName() + ", " + $pandal.getZone() + ", Kolkata");
        return Unit.INSTANCE;
    }

    static final Unit PandalCard$lambda$48$lambda$47$lambda$46$lambda$43$lambda$42(Context $context, PandalItem $pandal, View $view) {
        PandalCard$performTactileHaptic($view);
        IntentUtils.INSTANCE.openGoogleMaps($context, $pandal.getMapQuery());
        return Unit.INSTANCE;
    }

    static final Unit PandalCard$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(Context $context, PandalItem $pandal, View $view) {
        PandalCard$performTactileHaptic($view);
        IntentUtils.INSTANCE.sharePandal($context, $pandal.getName(), $pandal.getZone());
        return Unit.INSTANCE;
    }
}
