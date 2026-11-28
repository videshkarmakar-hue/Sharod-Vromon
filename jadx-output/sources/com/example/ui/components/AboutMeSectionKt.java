package com.example.ui.components;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material.icons.filled.CameraAltKt;
import androidx.compose.material.icons.filled.LanguageKt;
import androidx.compose.material.icons.filled.MusicNoteKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material.icons.filled.ThumbUpKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.RippleKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import coil.compose.SingletonAsyncImageKt;
import coil.request.ImageRequest;
import com.example.R;
import com.example.data.DeveloperConfig;
import com.example.ui.theme.ColorKt;
import com.example.utils.IntentUtils;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AboutMeSection.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\b\u001a#\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010\u000e\u001a%\u0010\u000f\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"AboutMeSection", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SectionHeader", "title", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ConnectRow", "item", "Lcom/example/ui/components/SocialLinkItem;", "onClick", "Lkotlin/Function0;", "(Lcom/example/ui/components/SocialLinkItem;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GlassGlowFooter", "onAboutClick", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AboutMeSectionKt {
    static final Unit AboutMeSection$lambda$17(Modifier modifier, int i, int i2, Composer composer, int i3) {
        AboutMeSection(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ConnectRow$lambda$26(SocialLinkItem socialLinkItem, Function0 function0, int i, Composer composer, int i2) {
        ConnectRow(socialLinkItem, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GlassGlowFooter$lambda$34(Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        GlassGlowFooter(function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SectionHeader$lambda$18(String str, int i, Composer composer, int i2) {
        SectionHeader(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0ba2  */
    /* JADX WARN: Code duplicated, block: B:109:0x0bae  */
    /* JADX WARN: Code duplicated, block: B:110:0x0bb4  */
    /* JADX WARN: Code duplicated, block: B:121:0x0cf1  */
    /* JADX WARN: Code duplicated, block: B:124:0x0cfd  */
    /* JADX WARN: Code duplicated, block: B:125:0x0d03  */
    /* JADX WARN: Code duplicated, block: B:136:0x1082  */
    /* JADX WARN: Code duplicated, block: B:139:0x108e  */
    /* JADX WARN: Code duplicated, block: B:140:0x1094  */
    /* JADX WARN: Code duplicated, block: B:151:0x1201  */
    /* JADX WARN: Code duplicated, block: B:154:0x120d  */
    /* JADX WARN: Code duplicated, block: B:155:0x1213  */
    /* JADX WARN: Code duplicated, block: B:166:0x1459  */
    /* JADX WARN: Code duplicated, block: B:169:0x1465  */
    /* JADX WARN: Code duplicated, block: B:170:0x146b  */
    /* JADX WARN: Code duplicated, block: B:181:0x163b  */
    /* JADX WARN: Code duplicated, block: B:184:0x1647  */
    /* JADX WARN: Code duplicated, block: B:185:0x164d  */
    /* JADX WARN: Code duplicated, block: B:196:0x17a5  */
    /* JADX WARN: Code duplicated, block: B:199:0x17b1  */
    /* JADX WARN: Code duplicated, block: B:200:0x17b7  */
    /* JADX WARN: Code duplicated, block: B:212:0x186b  */
    /* JADX WARN: Code duplicated, block: B:214:0x1873  */
    /* JADX WARN: Code duplicated, block: B:217:0x18a3  */
    /* JADX WARN: Code duplicated, block: B:220:0x18ae  */
    /* JADX WARN: Code duplicated, block: B:221:0x18b1  */
    /* JADX WARN: Code duplicated, block: B:225:0x18d3  */
    /* JADX WARN: Code duplicated, block: B:226:0x190e  */
    /* JADX WARN: Code duplicated, block: B:230:0x19ee  */
    /* JADX WARN: Code duplicated, block: B:233:0x19fa  */
    /* JADX WARN: Code duplicated, block: B:234:0x1a00  */
    /* JADX WARN: Code duplicated, block: B:237:0x1a31  */
    /* JADX WARN: Code duplicated, block: B:240:0x1a44  */
    /* JADX WARN: Code duplicated, block: B:241:0x1a47  */
    /* JADX WARN: Code duplicated, block: B:245:0x1c3e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0363  */
    /* JADX WARN: Code duplicated, block: B:49:0x036f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0375  */
    /* JADX WARN: Code duplicated, block: B:61:0x055d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0569  */
    /* JADX WARN: Code duplicated, block: B:65:0x056f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0850  */
    /* JADX WARN: Code duplicated, block: B:79:0x085c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0862  */
    /* JADX WARN: Code duplicated, block: B:91:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:94:0x0a2e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0a34  */
    public static final void AboutMeSection(Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Object objListOf;
        Function0<ComposeUiNode> function0;
        List socialLinks;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer composerM3652constructorimpl;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer composerM3652constructorimpl2;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function3;
        Composer composerM3652constructorimpl3;
        int currentCompositeKeyHash4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function4;
        Composer composerM3652constructorimpl4;
        int currentCompositeKeyHash5;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function5;
        Composer composerM3652constructorimpl5;
        int currentCompositeKeyHash6;
        Function0<ComposeUiNode> constructor6;
        Function0<ComposeUiNode> function6;
        Composer composerM3652constructorimpl6;
        int currentCompositeKeyHash7;
        Function0<ComposeUiNode> constructor7;
        Function0<ComposeUiNode> function7;
        Composer composerM3652constructorimpl7;
        int currentCompositeKeyHash8;
        Function0<ComposeUiNode> constructor8;
        Function0<ComposeUiNode> function8;
        Composer composerM3652constructorimpl8;
        int currentCompositeKeyHash9;
        Function0<ComposeUiNode> constructor9;
        Function0<ComposeUiNode> function9;
        Composer composerM3652constructorimpl9;
        int currentCompositeKeyHash10;
        Function0<ComposeUiNode> constructor10;
        Function0<ComposeUiNode> function10;
        Composer composerM3652constructorimpl10;
        int currentCompositeKeyHash11;
        Modifier modifierMaterializeModifier;
        Function0<ComposeUiNode> constructor11;
        Function0<ComposeUiNode> function11;
        Composer composerM3652constructorimpl11;
        ColumnScope columnScope;
        Composer composer;
        Iterable iterable;
        int i2;
        int i3;
        int currentCompositeKeyHash12;
        Function0<ComposeUiNode> constructor12;
        Function0<ComposeUiNode> function12;
        Composer composerM3652constructorimpl12;
        Composer composer2;
        int i4;
        boolean zChangedInstance;
        Object objRememberedValue;
        Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(-111978486);
        ComposerKt.sourceInformation($composer2, "C(AboutMeSection)76@3105L7,78@3136L1460,118@4602L12227:AboutMeSection.kt#qonjpd");
        int $dirty = $changed;
        int i5 = i & 1;
        if (i5 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier.Companion modifier4 = i5 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-111978486, $dirty, -1, "com.example.ui.components.AboutMeSection (AboutMeSection.kt:75)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer2, -237136962, "CC(remember):AboutMeSection.kt#9igjgp");
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objListOf = CollectionsKt.listOf((Object[]) new SocialLinkItem[]{new SocialLinkItem("Website", "videshkarmakar.carrd.co", DeveloperConfig.WEBSITE_URL, LanguageKt.getLanguage(Icons.Filled.INSTANCE), ColorKt.getEmberOrangeBright(), null), new SocialLinkItem("Spotify", DeveloperConfig.DEVELOPER_NAME, DeveloperConfig.SPOTIFY_URL, MusicNoteKt.getMusicNote(Icons.Filled.INSTANCE), androidx.compose.ui.graphics.ColorKt.Color(4280138068L), null), new SocialLinkItem("Instagram", "@code.red_videsh", DeveloperConfig.INSTAGRAM_URL, CameraAltKt.getCameraAlt(Icons.Filled.INSTANCE), androidx.compose.ui.graphics.ColorKt.Color(4292948076L), null), new SocialLinkItem("YouTube", "@videshkarmakar2000", DeveloperConfig.YOUTUBE_URL, PlayArrowKt.getPlayArrow(Icons.Filled.INSTANCE), androidx.compose.ui.graphics.ColorKt.Color(4294914867L), null), new SocialLinkItem("Facebook", "gfx.videsh", DeveloperConfig.FACEBOOK_URL, ThumbUpKt.getThumbUp(Icons.Filled.INSTANCE), androidx.compose.ui.graphics.ColorKt.Color(4279793650L), null)});
                $composer2.updateRememberedValue(objListOf);
            } else {
                objListOf = objRememberedValue2;
            }
            List socialLinks2 = (List) objListOf;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), "about_me_section"), Dp.m6622constructorimpl(4), Dp.m6622constructorimpl(6));
            Arrangement.Vertical verticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(20));
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash13 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN4);
            Function0<ComposeUiNode> constructor13 = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
            Modifier modifier5 = modifier4;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor13;
                $composer2.createNode(function0);
            } else {
                function0 = constructor13;
                $composer2.useNode();
            }
            Composer composerM3652constructorimpl13 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl13, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl13, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl13.getInserting()) {
                socialLinks = socialLinks2;
            } else {
                socialLinks = socialLinks2;
                if (!Intrinsics.areEqual(composerM3652constructorimpl13.rememberedValue(), Integer.valueOf(currentCompositeKeyHash13))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl13, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1493636654, "C126@4870L3773,222@8683L3280,308@12010L2397,365@14447L1061,396@15558L1265:AboutMeSection.kt#qonjpd");
                Modifier modifierM671paddingVpY3zN5 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), Dp.m6622constructorimpl(18), Dp.m6622constructorimpl(22));
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN5);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i9 = ((((384 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = (i9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i11 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1755615007, "C137@5337L10,135@5261L311,145@5586L41,148@5665L1038,171@6717L41,176@6878L10,174@6797L322,184@7133L41,189@7477L10,187@7233L536,198@7783L41,201@7866L767:AboutMeSection.kt#qonjpd");
                TextKt.m2693Text4IGK_g("ABOUT", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(2), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), $composer2, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), $composer2, 6);
                Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(76)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16)));
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer2, modifierM236borderxT4_qwU);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i12 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash3);
                }
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = (i12 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i14 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1705898717, "C161@6305L41,162@6376L41,156@6007L682:AboutMeSection.kt#qonjpd");
                SingletonAsyncImageKt.m6952AsyncImageVb_qNX0(new ImageRequest.Builder(context).data(DeveloperConfig.APP_ICON_URL).crossfade(true).build(), "Sharodiya Vromon Logo", ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(68)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), PainterResources_androidKt.painterResource(R.drawable.app_logo, $composer2, 0), PainterResources_androidKt.painterResource(R.drawable.app_logo, $composer2, 0), null, null, null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, $composer2, 48, 6, 64480);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), $composer2, 6);
                TextKt.m2693Text4IGK_g(DeveloperConfig.BENGALI_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getHeadlineMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(24), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, TextAlign.INSTANCE.m6489getCentere0LSkKk(), 0, 0L, null, null, null, 0, 0, null, 16744440, null), $composer2, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), $composer2, 6);
                TextKt.m2693Text4IGK_g("Discover, explore, and navigate the best Durga Puja pandals with ease. \"শারদ ভ্রমণ\" is designed to make your Pandal Hopping experience smarter, faster, and more enjoyable.", PaddingKt.m672paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6622constructorimpl(4), 0.0f, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, TextAlign.INSTANCE.m6489getCentere0LSkKk(), 0, TextUnitKt.getSp(19), null, null, null, 0, 0, null, 16613372, null), $composer2, 54, 0, 65532);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), $composer2, 6);
                Modifier modifierM671paddingVpY3zN6 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), Dp.m6622constructorimpl(14), Dp.m6622constructorimpl(6));
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN6);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i15 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor3;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor3;
                    $composer2.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash4);
                }
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i16 = (i15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i17 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1712422708, "C211@8352L10,209@8239L380:AboutMeSection.kt#qonjpd");
                TextKt.m2693Text4IGK_g("Explore  •  Navigate  •  Celebrate", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), $composer2, 6, 0, 65534);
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
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Vertical verticalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_5, Alignment.INSTANCE.getStart(), $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap5 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer2, modifierFillMaxWidth$default);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i18 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function4 = constructor4;
                    $composer2.createNode(function4);
                } else {
                    function4 = constructor4;
                    $composer2.useNode();
                }
                composerM3652constructorimpl4 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash5);
                }
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i19 = (i18 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i20 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1245801794, "C226@8825L32,228@8871L3082:AboutMeSection.kt#qonjpd");
                SectionHeader("CREATOR", $composer2, 6);
                Modifier modifierM671paddingVpY3zN7 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), Dp.m6622constructorimpl(20), Dp.m6622constructorimpl(22));
                Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap6 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN7);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i21 = ((((384 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash6);
                }
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                int i22 = (i21 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i23 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -423182153, "C238@9338L991,260@10347L41,264@10495L10,262@10406L301,271@10725L40,275@10877L10,273@10783L351,283@11152L40,285@11210L250,293@11478L41,297@11671L10,295@11537L402:AboutMeSection.kt#qonjpd");
                Modifier modifierM236borderxT4_qwU2 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(86)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap7 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier($composer2, modifierM236borderxT4_qwU2);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i24 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function6 = constructor6;
                    $composer2.createNode(function6);
                } else {
                    function6 = constructor6;
                    $composer2.useNode();
                }
                composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash7);
                }
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                int i25 = (i24 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                int i26 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -751153433, "C246@9684L627:AboutMeSection.kt#qonjpd");
                SingletonAsyncImageKt.m6953AsyncImagegl8XCv8(new ImageRequest.Builder(context).data(DeveloperConfig.DEVELOPER_IMAGE_URL).crossfade(true).build(), "Videsh Karmakar - Creator", TestTagKt.testTag(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(80)), RoundedCornerShapeKt.getCircleShape()), "creator_profile_image"), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, $composer2, 1572912, 0, 4024);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), $composer2, 6);
                TextKt.m2693Text4IGK_g("Crafted by", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
                TextKt.m2693Text4IGK_g("VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleLarge(), ColorKt.getTextPrimary(), TextUnitKt.getSp(18.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(1.2d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), $composer2, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), $composer2, 6);
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(28)), Dp.m6622constructorimpl(2)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(1))), ColorKt.getEmberOrangePrimary(), null, 2, null), $composer2, 0);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), $composer2, 6);
                TextKt.m2693Text4IGK_g("Creative Developer • Music Producer • Graphics Designer", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, TextAlign.INSTANCE.m6489getCentere0LSkKk(), 0, 0L, null, null, null, 0, 0, null, 16744440, null), $composer2, 6, 0, 65534);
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
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Vertical verticalM550spacedBy0680j_6 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_6, Alignment.INSTANCE.getStart(), $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap8 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier($composer2, modifierFillMaxWidth$default2);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int i27 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function7 = constructor7;
                    $composer2.createNode(function7);
                } else {
                    function7 = constructor7;
                    $composer2.useNode();
                }
                composerM3652constructorimpl7 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                    composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                    composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash8);
                }
                Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                int i28 = (i27 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i29 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 631439728, "C312@12152L39,314@12205L2192:AboutMeSection.kt#qonjpd");
                SectionHeader("ABOUT THIS APP", $composer2, 6);
                Modifier modifierM670padding3ABfNKs = PaddingKt.m670padding3ABfNKs(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), Dp.m6622constructorimpl(18));
                Arrangement.Vertical verticalM550spacedBy0680j_7 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_7, Alignment.INSTANCE.getStart(), $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap9 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier($composer2, modifierM670padding3ABfNKs);
                constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i30 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function8 = constructor8;
                    $composer2.createNode(function8);
                } else {
                    function8 = constructor8;
                    $composer2.useNode();
                }
                composerM3652constructorimpl8 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                    composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                    composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash9);
                }
                Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                int i31 = (i30 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i32 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1454021704, "C325@12852L10,323@12600L471,334@13287L10,332@13089L396,341@13503L40,343@13561L822:AboutMeSection.kt#qonjpd");
                TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium();
                long textPrimary = ColorKt.getTextPrimary();
                TextKt.m2693Text4IGK_g("Discover, explore, and navigate the best Durga Puja pandals with ease. \"শারদ ভ্রমণ\" is designed to make your Pandal Hopping experience smarter, faster, and more enjoyable.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodyMedium, Color.m4157copywmQWz5c(textPrimary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary) : 0.92f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary) : 0.0f), TextUnitKt.getSp(13.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(20), null, null, null, 0, 0, null, 16646140, null), $composer2, 6, 0, 65534);
                TextKt.m2693Text4IGK_g("Find popular pandals, explore nearby attractions, plan your route, and discover new Puja destinations—all in one place.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(19), null, null, null, 0, 0, null, 16646140, null), $composer2, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(2)), $composer2, 6);
                Modifier modifierM671paddingVpY3zN8 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), Dp.m6622constructorimpl(14), Dp.m6622constructorimpl(9));
                Alignment centerStart = Alignment.INSTANCE.getCenterStart();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(centerStart, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap10 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN8);
                constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int i33 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function9 = constructor9;
                    $composer2.createNode(function9);
                } else {
                    function9 = constructor9;
                    $composer2.useNode();
                }
                composerM3652constructorimpl9 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                    composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                    composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash10);
                }
                Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                int i34 = (i33 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                int i35 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1126106999, "C354@14128L10,352@14011L354:AboutMeSection.kt#qonjpd");
                TextKt.m2693Text4IGK_g("Explore • Navigate • Celebrate", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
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
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Vertical verticalM550spacedBy0680j_8 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_8, Alignment.INSTANCE.getStart(), $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap11 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier($composer2, modifierFillMaxWidth$default3);
                constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int i36 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function10 = constructor10;
                    $composer2.createNode(function10);
                } else {
                    function10 = constructor10;
                    $composer2.useNode();
                }
                composerM3652constructorimpl10 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl10.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl10.rememberedValue(), Integer.valueOf(currentCompositeKeyHash10))) {
                    composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                    composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash11);
                }
                Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                int i37 = (i36 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                int i38 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1786300089, "C369@14589L32,371@14635L863:AboutMeSection.kt#qonjpd");
                SectionHeader("CONNECT", $composer2, 6);
                Modifier modifierM236borderxT4_qwU3 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16)));
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap12 = $composer2.getCurrentCompositionLocalMap();
                modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifierM236borderxT4_qwU3);
                constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                int i39 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function11 = constructor11;
                    $composer2.createNode(function11);
                } else {
                    function11 = constructor11;
                    $composer2.useNode();
                }
                composerM3652constructorimpl11 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl11.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl11.rememberedValue(), Integer.valueOf(currentCompositeKeyHash11))) {
                    composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                    composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash12);
                }
                Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i40 = (i39 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                int i41 = ((0 >> 6) & 112) | 6;
                columnScope = ColumnScopeInstance.INSTANCE;
                composer = $composer2;
                ComposerKt.sourceInformationMarkerStart(composer, -963714703, "C:AboutMeSection.kt#qonjpd");
                composer.startReplaceGroup(1215838790);
                ComposerKt.sourceInformation(composer, "*381@15074L42,379@14991L147");
                iterable = socialLinks;
                i2 = 0;
                i3 = 0;
                for (Object obj : iterable) {
                    int i42 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Iterable iterable2 = iterable;
                    final SocialLinkItem socialLinkItem = (SocialLinkItem) obj;
                    i4 = i3;
                    int i43 = i2;
                    ColumnScope columnScope2 = columnScope;
                    ComposerKt.sourceInformationMarkerStart(composer, -1523109140, "CC(remember):AboutMeSection.kt#9igjgp");
                    zChangedInstance = composer.changedInstance(context) | composer.changed(socialLinkItem);
                    Composer composer3 = composer;
                    objRememberedValue = composer3.rememberedValue();
                    if (zChangedInstance) {
                        modifier3 = modifierMaterializeModifier;
                    } else {
                        modifier3 = modifierMaterializeModifier;
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ConnectRow(socialLinkItem, (Function0) objRememberedValue, composer, 0);
                        if (i4 < CollectionsKt.getLastIndex(socialLinks)) {
                            composer.startReplaceGroup(28384049);
                            ComposerKt.sourceInformation(composer, "385@15221L223");
                            Composer composer4 = composer;
                            DividerKt.m2072HorizontalDivider9IZ8Weo(PaddingKt.m672paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6622constructorimpl(16), 0.0f, 2, null), Dp.m6622constructorimpl((float) 0.5d), ColorKt.getAutoControlBorder(), composer4, 438, 0);
                            composer = composer4;
                        } else {
                            composer.startReplaceGroup(13301216);
                        }
                        composer.endReplaceGroup();
                        context = context;
                        i3 = i42;
                        iterable = iterable2;
                        i2 = i43;
                        columnScope = columnScope2;
                        modifierMaterializeModifier = modifier3;
                    }
                    objRememberedValue = new Function0() { // from class: com.example.ui.components.AboutMeSectionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AboutMeSectionKt.AboutMeSection$lambda$16$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(context, socialLinkItem);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ConnectRow(socialLinkItem, (Function0) objRememberedValue, composer, 0);
                    if (i4 < CollectionsKt.getLastIndex(socialLinks)) {
                        composer.startReplaceGroup(28384049);
                        ComposerKt.sourceInformation(composer, "385@15221L223");
                        Composer composer5 = composer;
                        DividerKt.m2072HorizontalDivider9IZ8Weo(PaddingKt.m672paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6622constructorimpl(16), 0.0f, 2, null), Dp.m6622constructorimpl((float) 0.5d), ColorKt.getAutoControlBorder(), composer5, 438, 0);
                        composer = composer5;
                    } else {
                        composer.startReplaceGroup(13301216);
                    }
                    composer.endReplaceGroup();
                    context = context;
                    i3 = i42;
                    iterable = iterable2;
                    i2 = i43;
                    columnScope = columnScope2;
                    modifierMaterializeModifier = modifier3;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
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
                Modifier modifierM672paddingVpY3zN4$default = PaddingKt.m672paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6622constructorimpl(12), 1, null);
                Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.Vertical verticalM550spacedBy0680j_9 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_9, centerHorizontally3, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash12 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap currentCompositionLocalMap13 = $composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier($composer2, modifierM672paddingVpY3zN4$default);
                constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                int i44 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function12 = constructor12;
                    $composer2.createNode(function12);
                } else {
                    function12 = constructor12;
                    $composer2.useNode();
                }
                composerM3652constructorimpl12 = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl(composerM3652constructorimpl12, measurePolicyColumnMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl12, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl12.getInserting()) {
                    composer2 = $composer2;
                } else {
                    composer2 = $composer2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl12.rememberedValue(), Integer.valueOf(currentCompositeKeyHash12))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl12, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    int i45 = (i44 >> 6) & 14;
                    Composer composer6 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer6, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                    int i46 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer6, 90971317, "C405@15910L10,403@15823L297,414@16227L10,412@16134L254,420@16402L40,424@16553L10,422@16456L357:AboutMeSection.kt#qonjpd");
                    TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("Version V5.1.1.0", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall, Color.m4157copywmQWz5c(textSecondary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary) : 0.0f), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer6, 6, 0, 65534);
                    TextStyle labelSmall2 = MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getLabelSmall();
                    long textSecondary2 = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g("© 2026 Videsh Karmakar", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall2, Color.m4157copywmQWz5c(textSecondary2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary2) : 0.55f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary2) : 0.0f), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer6, 6, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer6, 6);
                    TextStyle labelSmall3 = MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getLabelSmall();
                    long emberOrangeBright = ColorKt.getEmberOrangeBright();
                    TextKt.m2693Text4IGK_g(DeveloperConfig.DEVELOPER_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall3, Color.m4157copywmQWz5c(emberOrangeBright, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright) : 0.0f), TextUnitKt.getSp(11), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer6, 6, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier5;
                }
                composerM3652constructorimpl12.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash12));
                composerM3652constructorimpl12.apply(Integer.valueOf(currentCompositeKeyHash12), setCompositeKeyHash13);
                Updater.m3659setimpl(composerM3652constructorimpl12, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                int i47 = (i44 >> 6) & 14;
                Composer composer7 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer7, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                int i48 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer7, 90971317, "C405@15910L10,403@15823L297,414@16227L10,412@16134L254,420@16402L40,424@16553L10,422@16456L357:AboutMeSection.kt#qonjpd");
                TextStyle labelSmall4 = MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getLabelSmall();
                long textSecondary3 = ColorKt.getTextSecondary();
                TextKt.m2693Text4IGK_g("Version V5.1.1.0", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall4, Color.m4157copywmQWz5c(textSecondary3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary3) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary3) : 0.0f), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer7, 6, 0, 65534);
                TextStyle labelSmall5 = MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getLabelSmall();
                long textSecondary4 = ColorKt.getTextSecondary();
                TextKt.m2693Text4IGK_g("© 2026 Videsh Karmakar", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall5, Color.m4157copywmQWz5c(textSecondary4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary4) : 0.55f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary4) : 0.0f), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer7, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer7, 6);
                TextStyle labelSmall6 = MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getLabelSmall();
                long emberOrangeBright2 = ColorKt.getEmberOrangeBright();
                TextKt.m2693Text4IGK_g(DeveloperConfig.DEVELOPER_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall6, Color.m4157copywmQWz5c(emberOrangeBright2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright2) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright2) : 0.0f), TextUnitKt.getSp(11), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer7, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier5;
            }
            composerM3652constructorimpl13.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash13));
            composerM3652constructorimpl13.apply(Integer.valueOf(currentCompositeKeyHash13), setCompositeKeyHash);
            Updater.m3659setimpl(composerM3652constructorimpl13, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i49 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
            int i50 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1493636654, "C126@4870L3773,222@8683L3280,308@12010L2397,365@14447L1061,396@15558L1265:AboutMeSection.kt#qonjpd");
            Modifier modifierM671paddingVpY3zN9 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), Dp.m6622constructorimpl(18), Dp.m6622constructorimpl(22));
            Alignment.Horizontal centerHorizontally4 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy10 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally4, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap14 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN9);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i51 = ((((384 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash14);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
            int i110 = (i51 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
            int i111 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1755615007, "C137@5337L10,135@5261L311,145@5586L41,148@5665L1038,171@6717L41,176@6878L10,174@6797L322,184@7133L41,189@7477L10,187@7233L536,198@7783L41,201@7866L767:AboutMeSection.kt#qonjpd");
            TextKt.m2693Text4IGK_g("ABOUT", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(2), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), $composer2, 6, 0, 65534);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), $composer2, 6);
            Modifier modifierM236borderxT4_qwU4 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(76)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16)));
            Alignment center4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap15 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier($composer2, modifierM236borderxT4_qwU4);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i112 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash15);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
            int i113 = (i112 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
            int i114 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1705898717, "C161@6305L41,162@6376L41,156@6007L682:AboutMeSection.kt#qonjpd");
            SingletonAsyncImageKt.m6952AsyncImageVb_qNX0(new ImageRequest.Builder(context).data(DeveloperConfig.APP_ICON_URL).crossfade(true).build(), "Sharodiya Vromon Logo", ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(68)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), PainterResources_androidKt.painterResource(R.drawable.app_logo, $composer2, 0), PainterResources_androidKt.painterResource(R.drawable.app_logo, $composer2, 0), null, null, null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, $composer2, 48, 6, 64480);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), $composer2, 6);
            TextKt.m2693Text4IGK_g(DeveloperConfig.BENGALI_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getHeadlineMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(24), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, TextAlign.INSTANCE.m6489getCentere0LSkKk(), 0, 0L, null, null, null, 0, 0, null, 16744440, null), $composer2, 6, 0, 65534);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), $composer2, 6);
            TextKt.m2693Text4IGK_g("Discover, explore, and navigate the best Durga Puja pandals with ease. \"শারদ ভ্রমণ\" is designed to make your Pandal Hopping experience smarter, faster, and more enjoyable.", PaddingKt.m672paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6622constructorimpl(4), 0.0f, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, TextAlign.INSTANCE.m6489getCentere0LSkKk(), 0, TextUnitKt.getSp(19), null, null, null, 0, 0, null, 16613372, null), $composer2, 54, 0, 65532);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), $composer2, 6);
            Modifier modifierM671paddingVpY3zN10 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), Dp.m6622constructorimpl(14), Dp.m6622constructorimpl(6));
            Alignment center5 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap16 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN10);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i115 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function3 = constructor3;
                $composer2.createNode(function3);
            } else {
                function3 = constructor3;
                $composer2.useNode();
            }
            composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl3.getInserting()) {
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash16);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
            int i116 = (i115 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
            int i117 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1712422708, "C211@8352L10,209@8239L380:AboutMeSection.kt#qonjpd");
            TextKt.m2693Text4IGK_g("Explore  •  Navigate  •  Celebrate", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), $composer2, 6, 0, 65534);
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
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Vertical verticalM550spacedBy0680j_10 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy11 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_10, Alignment.INSTANCE.getStart(), $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap17 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier($composer2, modifierFillMaxWidth$default4);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i118 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function4 = constructor4;
                $composer2.createNode(function4);
            } else {
                function4 = constructor4;
                $composer2.useNode();
            }
            composerM3652constructorimpl4 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl4.getInserting()) {
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash17);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
            int i119 = (i118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
            int i210 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1245801794, "C226@8825L32,228@8871L3082:AboutMeSection.kt#qonjpd");
            SectionHeader("CREATOR", $composer2, 6);
            Modifier modifierM671paddingVpY3zN11 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), Dp.m6622constructorimpl(20), Dp.m6622constructorimpl(22));
            Alignment.Horizontal centerHorizontally5 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy12 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally5, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap18 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN11);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i211 = ((((384 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyColumnMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl5.getInserting()) {
            }
            composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
            composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash18);
            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
            int i212 = (i211 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
            int i213 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -423182153, "C238@9338L991,260@10347L41,264@10495L10,262@10406L301,271@10725L40,275@10877L10,273@10783L351,283@11152L40,285@11210L250,293@11478L41,297@11671L10,295@11537L402:AboutMeSection.kt#qonjpd");
            Modifier modifierM236borderxT4_qwU5 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(86)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
            Alignment center6 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(center6, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap19 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier($composer2, modifierM236borderxT4_qwU5);
            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int i214 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function6 = constructor6;
                $composer2.createNode(function6);
            } else {
                function6 = constructor6;
                $composer2.useNode();
            }
            composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl6.getInserting()) {
            }
            composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
            composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash19);
            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
            int i215 = (i214 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
            int i216 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -751153433, "C246@9684L627:AboutMeSection.kt#qonjpd");
            SingletonAsyncImageKt.m6953AsyncImagegl8XCv8(new ImageRequest.Builder(context).data(DeveloperConfig.DEVELOPER_IMAGE_URL).crossfade(true).build(), "Videsh Karmakar - Creator", TestTagKt.testTag(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(80)), RoundedCornerShapeKt.getCircleShape()), "creator_profile_image"), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, $composer2, 1572912, 0, 4024);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), $composer2, 6);
            TextKt.m2693Text4IGK_g("Crafted by", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
            TextKt.m2693Text4IGK_g("VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleLarge(), ColorKt.getTextPrimary(), TextUnitKt.getSp(18.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(1.2d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), $composer2, 6, 0, 65534);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), $composer2, 6);
            BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(28)), Dp.m6622constructorimpl(2)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(1))), ColorKt.getEmberOrangePrimary(), null, 2, null), $composer2, 0);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), $composer2, 6);
            TextKt.m2693Text4IGK_g("Creative Developer • Music Producer • Graphics Designer", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, TextAlign.INSTANCE.m6489getCentere0LSkKk(), 0, 0L, null, null, null, 0, 0, null, 16744440, null), $composer2, 6, 0, 65534);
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
            Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Vertical verticalM550spacedBy0680j_11 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy13 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_11, Alignment.INSTANCE.getStart(), $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap20 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier20 = ComposedModifierKt.materializeModifier($composer2, modifierFillMaxWidth$default5);
            constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int i217 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function7 = constructor7;
                $composer2.createNode(function7);
            } else {
                function7 = constructor7;
                $composer2.useNode();
            }
            composerM3652constructorimpl7 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyColumnMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap20, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash20 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl7.getInserting()) {
            }
            composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
            composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash20);
            Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier20, ComposeUiNode.INSTANCE.getSetModifier());
            int i218 = (i217 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
            int i219 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 631439728, "C312@12152L39,314@12205L2192:AboutMeSection.kt#qonjpd");
            SectionHeader("ABOUT THIS APP", $composer2, 6);
            Modifier modifierM670padding3ABfNKs2 = PaddingKt.m670padding3ABfNKs(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), Dp.m6622constructorimpl(18));
            Arrangement.Vertical verticalM550spacedBy0680j_12 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy14 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_12, Alignment.INSTANCE.getStart(), $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap21 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier($composer2, modifierM670padding3ABfNKs2);
            constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            int i310 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function8 = constructor8;
                $composer2.createNode(function8);
            } else {
                function8 = constructor8;
                $composer2.useNode();
            }
            composerM3652constructorimpl8 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyColumnMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap21, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash21 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl8.getInserting()) {
            }
            composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
            composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash21);
            Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
            int i311 = (i310 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
            int i312 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1454021704, "C325@12852L10,323@12600L471,334@13287L10,332@13089L396,341@13503L40,343@13561L822:AboutMeSection.kt#qonjpd");
            TextStyle bodyMedium2 = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium();
            long textPrimary2 = ColorKt.getTextPrimary();
            TextKt.m2693Text4IGK_g("Discover, explore, and navigate the best Durga Puja pandals with ease. \"শারদ ভ্রমণ\" is designed to make your Pandal Hopping experience smarter, faster, and more enjoyable.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodyMedium2, Color.m4157copywmQWz5c(textPrimary2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary2) : 0.92f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary2) : 0.0f), TextUnitKt.getSp(13.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(20), null, null, null, 0, 0, null, 16646140, null), $composer2, 6, 0, 65534);
            TextKt.m2693Text4IGK_g("Find popular pandals, explore nearby attractions, plan your route, and discover new Puja destinations—all in one place.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(13), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(19), null, null, null, 0, 0, null, 16646140, null), $composer2, 6, 0, 65534);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(2)), $composer2, 6);
            Modifier modifierM671paddingVpY3zN12 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), Dp.m6622constructorimpl(14), Dp.m6622constructorimpl(9));
            Alignment centerStart2 = Alignment.INSTANCE.getCenterStart();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(centerStart2, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap110 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN12);
            constructor9 = ComposeUiNode.INSTANCE.getConstructor();
            int i313 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function9 = constructor9;
                $composer2.createNode(function9);
            } else {
                function9 = constructor9;
                $composer2.useNode();
            }
            composerM3652constructorimpl9 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl9.getInserting()) {
            }
            composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
            composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash110);
            Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
            int i314 = (i313 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
            int i315 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1126106999, "C354@14128L10,352@14011L354:AboutMeSection.kt#qonjpd");
            TextKt.m2693Text4IGK_g("Explore • Navigate • Celebrate", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, 6, 0, 65534);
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
            Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Vertical verticalM550spacedBy0680j_13 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy15 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_13, Alignment.INSTANCE.getStart(), $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap111 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier($composer2, modifierFillMaxWidth$default6);
            constructor10 = ComposeUiNode.INSTANCE.getConstructor();
            int i316 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function10 = constructor10;
                $composer2.createNode(function10);
            } else {
                function10 = constructor10;
                $composer2.useNode();
            }
            composerM3652constructorimpl10 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyColumnMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl10.getInserting()) {
            }
            composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
            composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash111);
            Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
            int i317 = (i316 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance16 = ColumnScopeInstance.INSTANCE;
            int i318 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1786300089, "C369@14589L32,371@14635L863:AboutMeSection.kt#qonjpd");
            SectionHeader("CONNECT", $composer2, 6);
            Modifier modifierM236borderxT4_qwU6 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16)));
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy16 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap112 = $composer2.getCurrentCompositionLocalMap();
            modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifierM236borderxT4_qwU6);
            constructor11 = ComposeUiNode.INSTANCE.getConstructor();
            int i319 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function11 = constructor11;
                $composer2.createNode(function11);
            } else {
                function11 = constructor11;
                $composer2.useNode();
            }
            composerM3652constructorimpl11 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyColumnMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl11.getInserting()) {
            }
            composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
            composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash112);
            Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i410 = (i319 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            int i411 = ((0 >> 6) & 112) | 6;
            columnScope = ColumnScopeInstance.INSTANCE;
            composer = $composer2;
            ComposerKt.sourceInformationMarkerStart(composer, -963714703, "C:AboutMeSection.kt#qonjpd");
            composer.startReplaceGroup(1215838790);
            ComposerKt.sourceInformation(composer, "*381@15074L42,379@14991L147");
            iterable = socialLinks;
            i2 = 0;
            i3 = 0;
            while (r93.hasNext()) {
                int i412 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable iterable3 = iterable;
                final SocialLinkItem socialLinkItem2 = (SocialLinkItem) obj;
                i4 = i3;
                int i413 = i2;
                ColumnScope columnScope3 = columnScope;
                ComposerKt.sourceInformationMarkerStart(composer, -1523109140, "CC(remember):AboutMeSection.kt#9igjgp");
                zChangedInstance = composer.changedInstance(context) | composer.changed(socialLinkItem2);
                Composer composer8 = composer;
                objRememberedValue = composer8.rememberedValue();
                if (zChangedInstance) {
                    modifier3 = modifierMaterializeModifier;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ConnectRow(socialLinkItem2, (Function0) objRememberedValue, composer, 0);
                    if (i4 < CollectionsKt.getLastIndex(socialLinks)) {
                        composer.startReplaceGroup(28384049);
                        ComposerKt.sourceInformation(composer, "385@15221L223");
                        Composer composer9 = composer;
                        DividerKt.m2072HorizontalDivider9IZ8Weo(PaddingKt.m672paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6622constructorimpl(16), 0.0f, 2, null), Dp.m6622constructorimpl((float) 0.5d), ColorKt.getAutoControlBorder(), composer9, 438, 0);
                        composer = composer9;
                    } else {
                        composer.startReplaceGroup(13301216);
                    }
                    composer.endReplaceGroup();
                    context = context;
                    i3 = i412;
                    iterable = iterable3;
                    i2 = i413;
                    columnScope = columnScope3;
                    modifierMaterializeModifier = modifier3;
                } else {
                    modifier3 = modifierMaterializeModifier;
                }
                objRememberedValue = new Function0() { // from class: com.example.ui.components.AboutMeSectionKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AboutMeSectionKt.AboutMeSection$lambda$16$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(context, socialLinkItem2);
                    }
                };
                composer8.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ConnectRow(socialLinkItem2, (Function0) objRememberedValue, composer, 0);
                if (i4 < CollectionsKt.getLastIndex(socialLinks)) {
                    composer.startReplaceGroup(28384049);
                    ComposerKt.sourceInformation(composer, "385@15221L223");
                    Composer composer10 = composer;
                    DividerKt.m2072HorizontalDivider9IZ8Weo(PaddingKt.m672paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6622constructorimpl(16), 0.0f, 2, null), Dp.m6622constructorimpl((float) 0.5d), ColorKt.getAutoControlBorder(), composer10, 438, 0);
                    composer = composer10;
                } else {
                    composer.startReplaceGroup(13301216);
                }
                composer.endReplaceGroup();
                context = context;
                i3 = i412;
                iterable = iterable3;
                i2 = i413;
                columnScope = columnScope3;
                modifierMaterializeModifier = modifier3;
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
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
            Modifier modifierM672paddingVpY3zN4$default2 = PaddingKt.m672paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6622constructorimpl(12), 1, null);
            Alignment.Horizontal centerHorizontally6 = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.Vertical verticalM550spacedBy0680j_14 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy17 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_14, centerHorizontally6, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash12 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap113 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier($composer2, modifierM672paddingVpY3zN4$default2);
            constructor12 = ComposeUiNode.INSTANCE.getConstructor();
            int i414 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function12 = constructor12;
                $composer2.createNode(function12);
            } else {
                function12 = constructor12;
                $composer2.useNode();
            }
            composerM3652constructorimpl12 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl12, measurePolicyColumnMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl12, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl12.getInserting()) {
                composer2 = $composer2;
                if (!Intrinsics.areEqual(composerM3652constructorimpl12.rememberedValue(), Integer.valueOf(currentCompositeKeyHash12))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl12, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                int i415 = (i414 >> 6) & 14;
                Composer composer11 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer11, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance17 = ColumnScopeInstance.INSTANCE;
                int i416 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer11, 90971317, "C405@15910L10,403@15823L297,414@16227L10,412@16134L254,420@16402L40,424@16553L10,422@16456L357:AboutMeSection.kt#qonjpd");
                TextStyle labelSmall7 = MaterialTheme.INSTANCE.getTypography(composer11, MaterialTheme.$stable).getLabelSmall();
                long textSecondary5 = ColorKt.getTextSecondary();
                TextKt.m2693Text4IGK_g("Version V5.1.1.0", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall7, Color.m4157copywmQWz5c(textSecondary5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary5) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary5) : 0.0f), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer11, 6, 0, 65534);
                TextStyle labelSmall8 = MaterialTheme.INSTANCE.getTypography(composer11, MaterialTheme.$stable).getLabelSmall();
                long textSecondary6 = ColorKt.getTextSecondary();
                TextKt.m2693Text4IGK_g("© 2026 Videsh Karmakar", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall8, Color.m4157copywmQWz5c(textSecondary6, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary6) : 0.55f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary6) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary6) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary6) : 0.0f), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer11, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer11, 6);
                TextStyle labelSmall9 = MaterialTheme.INSTANCE.getTypography(composer11, MaterialTheme.$stable).getLabelSmall();
                long emberOrangeBright3 = ColorKt.getEmberOrangeBright();
                TextKt.m2693Text4IGK_g(DeveloperConfig.DEVELOPER_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall9, Color.m4157copywmQWz5c(emberOrangeBright3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright3) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright3) : 0.0f), TextUnitKt.getSp(11), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer11, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer11);
                ComposerKt.sourceInformationMarkerEnd(composer11);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier5;
            } else {
                composer2 = $composer2;
            }
            composerM3652constructorimpl12.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash12));
            composerM3652constructorimpl12.apply(Integer.valueOf(currentCompositeKeyHash12), setCompositeKeyHash113);
            Updater.m3659setimpl(composerM3652constructorimpl12, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
            int i417 = (i414 >> 6) & 14;
            Composer composer12 = composer2;
            ComposerKt.sourceInformationMarkerStart(composer12, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance18 = ColumnScopeInstance.INSTANCE;
            int i418 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer12, 90971317, "C405@15910L10,403@15823L297,414@16227L10,412@16134L254,420@16402L40,424@16553L10,422@16456L357:AboutMeSection.kt#qonjpd");
            TextStyle labelSmall10 = MaterialTheme.INSTANCE.getTypography(composer12, MaterialTheme.$stable).getLabelSmall();
            long textSecondary7 = ColorKt.getTextSecondary();
            TextKt.m2693Text4IGK_g("Version V5.1.1.0", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall10, Color.m4157copywmQWz5c(textSecondary7, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary7) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary7) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary7) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary7) : 0.0f), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer12, 6, 0, 65534);
            TextStyle labelSmall11 = MaterialTheme.INSTANCE.getTypography(composer12, MaterialTheme.$stable).getLabelSmall();
            long textSecondary8 = ColorKt.getTextSecondary();
            TextKt.m2693Text4IGK_g("© 2026 Videsh Karmakar", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall11, Color.m4157copywmQWz5c(textSecondary8, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary8) : 0.55f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary8) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary8) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary8) : 0.0f), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer12, 6, 0, 65534);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer12, 6);
            TextStyle labelSmall12 = MaterialTheme.INSTANCE.getTypography(composer12, MaterialTheme.$stable).getLabelSmall();
            long emberOrangeBright4 = ColorKt.getEmberOrangeBright();
            TextKt.m2693Text4IGK_g(DeveloperConfig.DEVELOPER_CREDIT, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall12, Color.m4157copywmQWz5c(emberOrangeBright4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright4) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright4) : 0.0f), TextUnitKt.getSp(11), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer12, 6, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer12);
            ComposerKt.sourceInformationMarkerEnd(composer12);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.AboutMeSectionKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AboutMeSectionKt.AboutMeSection$lambda$17(modifier2, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit AboutMeSection$lambda$16$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(Context $context, SocialLinkItem $item) {
        IntentUtils.INSTANCE.openUrl($context, $item.getUrl());
        return Unit.INSTANCE;
    }

    private static final void SectionHeader(final String title, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-946419858);
        ComposerKt.sourceInformation($composer3, "C(SectionHeader)439@16950L10,437@16892L315:AboutMeSection.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-946419858, $dirty, -1, "com.example.ui.components.SectionHeader (AboutMeSection.kt:436)");
            }
            $composer2 = $composer3;
            TextKt.m2693Text4IGK_g(title, PaddingKt.m674paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6622constructorimpl(4), 0.0f, 0.0f, Dp.m6622constructorimpl(2), 6, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(1.4d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), $composer2, ($dirty & 14) | 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.AboutMeSectionKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AboutMeSectionKt.SectionHeader$lambda$18(title, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:57:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:60:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:61:0x0303  */
    /* JADX WARN: Code duplicated, block: B:64:0x0336  */
    /* JADX WARN: Code duplicated, block: B:67:0x0349  */
    /* JADX WARN: Code duplicated, block: B:68:0x034c  */
    /* JADX WARN: Code duplicated, block: B:72:0x043c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0448  */
    /* JADX WARN: Code duplicated, block: B:76:0x044e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0481  */
    /* JADX WARN: Code duplicated, block: B:83:0x0497 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:90:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:91:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:94:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:97:0x0611  */
    /* JADX WARN: Code duplicated, block: B:98:0x0614  */
    private static final void ConnectRow(final SocialLinkItem item, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object objMutableInteractionSource;
        Object obj;
        Composer $composer2;
        Function0<ComposeUiNode> function1;
        int i;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer composerM3652constructorimpl;
        Composer composer;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function3;
        Composer composerM3652constructorimpl2;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function4;
        Composer composerM3652constructorimpl3;
        Composer composer2;
        Composer $composer3 = $composer.startRestartGroup(-1665358647);
        ComposerKt.sourceInformation($composer3, "C(ConnectRow)454@17329L39,455@17394L7,463@17658L208,457@17407L2475:AboutMeSection.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1665358647, $dirty, -1, "com.example.ui.components.ConnectRow (AboutMeSection.kt:453)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1613145456, "CC(remember):AboutMeSection.kt#9igjgp");
            Object objRememberedValue = $composer3.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableInteractionSource = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(objMutableInteractionSource);
            } else {
                objMutableInteractionSource = objRememberedValue;
            }
            MutableInteractionSource interactionSource = (MutableInteractionSource) objMutableInteractionSource;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final View view = (View) objConsume;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            long emberOrangePrimary = ColorKt.getEmberOrangePrimary();
            IndicationNodeFactory indicationNodeFactoryM2404rippleH2RKhps$default = RippleKt.m2404rippleH2RKhps$default(false, 0.0f, Color.m4157copywmQWz5c(emberOrangePrimary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangePrimary) : 0.15f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangePrimary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangePrimary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangePrimary) : 0.0f), 3, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1613156153, "CC(remember):AboutMeSection.kt#9igjgp");
            boolean zChangedInstance = $composer3.changedInstance(view) | (($dirty & 112) == 32);
            Object objRememberedValue2 = $composer3.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.components.AboutMeSectionKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AboutMeSectionKt.ConnectRow$lambda$21$lambda$20(view, function0);
                    }
                };
                $composer3.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(ClickableKt.m255clickableO2vRcR0(modifierFillMaxWidth$default, interactionSource, indicationNodeFactoryM2404rippleH2RKhps$default, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) obj), Dp.m6622constructorimpl(16), Dp.m6622constructorimpl(14));
            String lowerCase = item.getTitle().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Modifier modifierTestTag = TestTagKt.testTag(modifierM671paddingVpY3zN4, "connect_row_" + lowerCase);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            $composer2 = $composer3;
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer3, modifierTestTag);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor4;
                $composer3.createNode(function1);
            } else {
                function1 = constructor4;
                $composer3.useNode();
            }
            Composer composerM3652constructorimpl4 = Updater.m3652constructorimpl($composer3);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl4.getInserting()) {
                i = 432;
                if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i4 = ((i >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 2007156134, "C475@18132L1501,521@19643L233:AboutMeSection.kt#qonjpd");
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap currentCompositionLocalMap2 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer3, modifierWeight$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i5 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor;
                    $composer3.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl($composer3);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl.getInserting()) {
                    composer = $composer3;
                } else {
                    composer = $composer3;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = (i5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i7 = ((384 >> 6) & 112) | 6;
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1860085411, "C479@18264L544,495@18822L40,497@18876L747:AboutMeSection.kt#qonjpd");
                    Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer3, modifierM236borderxT4_qwU);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i8 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor2;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor2;
                        $composer3.useNode();
                    }
                    composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer3);
                    Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash3);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = (i8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i10 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1026679796, "C487@18578L216:AboutMeSection.kt#qonjpd");
                    IconKt.m2150Iconww6aTOc(item.getIcon(), item.getTitle(), SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), item.m6999getBrandTint0d7_KjU(), $composer3, 384, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), $composer3, 6);
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer3, modifierWeight$default2);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i11 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function4 = constructor3;
                        $composer3.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer3.useNode();
                    }
                    composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer3);
                    Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl3.getInserting()) {
                        composer2 = $composer3;
                    } else {
                        composer2 = $composer3;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i12 = (i11 >> 6) & 14;
                        Composer composer3 = composer2;
                        ComposerKt.sourceInformationMarkerStart(composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i13 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -994939498, "C502@19050L10,500@18963L298,511@19367L10,509@19279L330:AboutMeSection.kt#qonjpd");
                        TextKt.m2693Text4IGK_g(item.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer3, 0, 0, 65534);
                        TextKt.m2693Text4IGK_g(item.getHandle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer3, 0, 3120, 55294);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ImageVector arrowForward = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE);
                        String str = "Open " + item.getTitle();
                        long textSecondary = ColorKt.getTextSecondary();
                        IconKt.m2150Iconww6aTOc(arrowForward, str, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), Color.m4157copywmQWz5c(textSecondary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary) : 0.0f), $composer3, 384, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash4);
                    Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i14 = (i11 >> 6) & 14;
                    Composer composer4 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer4, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i15 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -994939498, "C502@19050L10,500@18963L298,511@19367L10,509@19279L330:AboutMeSection.kt#qonjpd");
                    TextKt.m2693Text4IGK_g(item.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer4, 0, 0, 65534);
                    TextKt.m2693Text4IGK_g(item.getHandle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3120, 55294);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ImageVector arrowForward2 = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE);
                    String str2 = "Open " + item.getTitle();
                    long textSecondary2 = ColorKt.getTextSecondary();
                    IconKt.m2150Iconww6aTOc(arrowForward2, str2, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), Color.m4157copywmQWz5c(textSecondary2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary2) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary2) : 0.0f), $composer3, 384, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i16 = (i5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i17 = ((384 >> 6) & 112) | 6;
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1860085411, "C479@18264L544,495@18822L40,497@18876L747:AboutMeSection.kt#qonjpd");
                Modifier modifierM236borderxT4_qwU2 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap currentCompositionLocalMap5 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer3, modifierM236borderxT4_qwU2);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i18 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function3 = constructor2;
                    $composer3.createNode(function3);
                } else {
                    function3 = constructor2;
                    $composer3.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer3);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting()) {
                }
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash5);
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i19 = (i18 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i110 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1026679796, "C487@18578L216:AboutMeSection.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(item.getIcon(), item.getTitle(), SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), item.m6999getBrandTint0d7_KjU(), $composer3, 384, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), $composer3, 6);
                Modifier modifierWeight$default3 = RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap currentCompositionLocalMap6 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer3, modifierWeight$default3);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i111 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function4 = constructor3;
                    $composer3.createNode(function4);
                } else {
                    function4 = constructor3;
                    $composer3.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer3);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl3.getInserting()) {
                    composer2 = $composer3;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i112 = (i111 >> 6) & 14;
                    Composer composer5 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer5, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer5, -994939498, "C502@19050L10,500@18963L298,511@19367L10,509@19279L330:AboutMeSection.kt#qonjpd");
                    TextKt.m2693Text4IGK_g(item.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer5, 0, 0, 65534);
                    TextKt.m2693Text4IGK_g(item.getHandle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer5, 0, 3120, 55294);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ImageVector arrowForward3 = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE);
                    String str3 = "Open " + item.getTitle();
                    long textSecondary3 = ColorKt.getTextSecondary();
                    IconKt.m2150Iconww6aTOc(arrowForward3, str3, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), Color.m4157copywmQWz5c(textSecondary3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary3) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary3) : 0.0f), $composer3, 384, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2 = $composer3;
                }
                composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash6);
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i114 = (i111 >> 6) & 14;
                Composer composer6 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer6, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i115 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer6, -994939498, "C502@19050L10,500@18963L298,511@19367L10,509@19279L330:AboutMeSection.kt#qonjpd");
                TextKt.m2693Text4IGK_g(item.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer6, 0, 0, 65534);
                TextKt.m2693Text4IGK_g(item.getHandle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer6, 0, 3120, 55294);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ImageVector arrowForward4 = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE);
                String str4 = "Open " + item.getTitle();
                long textSecondary4 = ColorKt.getTextSecondary();
                IconKt.m2150Iconww6aTOc(arrowForward4, str4, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), Color.m4157copywmQWz5c(textSecondary4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary4) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary4) : 0.0f), $composer3, 384, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                i = 432;
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i21 = ((i >> 6) & 112) | 6;
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 2007156134, "C475@18132L1501,521@19643L233:AboutMeSection.kt#qonjpd");
            Modifier modifierWeight$default4 = RowScope.weight$default(rowScope4, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap currentCompositionLocalMap7 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer3, modifierWeight$default4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i22 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor;
                $composer3.createNode(function2);
            } else {
                function2 = constructor;
                $composer3.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl($composer3);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl.getInserting()) {
                composer = $composer3;
                if (!Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                int i116 = (i22 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i117 = ((384 >> 6) & 112) | 6;
                RowScope rowScope5 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1860085411, "C479@18264L544,495@18822L40,497@18876L747:AboutMeSection.kt#qonjpd");
                Modifier modifierM236borderxT4_qwU3 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap currentCompositionLocalMap8 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier($composer3, modifierM236borderxT4_qwU3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i118 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function3 = constructor2;
                    $composer3.createNode(function3);
                } else {
                    function3 = constructor2;
                    $composer3.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer3);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting()) {
                }
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash8);
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                int i119 = (i118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                int i1110 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1026679796, "C487@18578L216:AboutMeSection.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(item.getIcon(), item.getTitle(), SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), item.m6999getBrandTint0d7_KjU(), $composer3, 384, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), $composer3, 6);
                Modifier modifierWeight$default5 = RowScope.weight$default(rowScope5, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap currentCompositionLocalMap9 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier($composer3, modifierWeight$default5);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i1111 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function4 = constructor3;
                    $composer3.createNode(function4);
                } else {
                    function4 = constructor3;
                    $composer3.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer3);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl3.getInserting()) {
                    composer2 = $composer3;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1112 = (i1111 >> 6) & 14;
                    Composer composer7 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer7, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                    int i1113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer7, -994939498, "C502@19050L10,500@18963L298,511@19367L10,509@19279L330:AboutMeSection.kt#qonjpd");
                    TextKt.m2693Text4IGK_g(item.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer7, 0, 0, 65534);
                    TextKt.m2693Text4IGK_g(item.getHandle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer7, 0, 3120, 55294);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ImageVector arrowForward5 = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE);
                    String str5 = "Open " + item.getTitle();
                    long textSecondary5 = ColorKt.getTextSecondary();
                    IconKt.m2150Iconww6aTOc(arrowForward5, str5, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), Color.m4157copywmQWz5c(textSecondary5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary5) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary5) : 0.0f), $composer3, 384, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2 = $composer3;
                }
                composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash9);
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                int i1114 = (i1111 >> 6) & 14;
                Composer composer8 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer8, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i1115 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer8, -994939498, "C502@19050L10,500@18963L298,511@19367L10,509@19279L330:AboutMeSection.kt#qonjpd");
                TextKt.m2693Text4IGK_g(item.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer8, 0, 0, 65534);
                TextKt.m2693Text4IGK_g(item.getHandle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer8, 0, 3120, 55294);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ImageVector arrowForward6 = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE);
                String str6 = "Open " + item.getTitle();
                long textSecondary6 = ColorKt.getTextSecondary();
                IconKt.m2150Iconww6aTOc(arrowForward6, str6, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), Color.m4157copywmQWz5c(textSecondary6, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary6) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary6) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary6) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary6) : 0.0f), $composer3, 384, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer3;
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash7);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            int i1116 = (i22 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i1117 = ((384 >> 6) & 112) | 6;
            RowScope rowScope6 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1860085411, "C479@18264L544,495@18822L40,497@18876L747:AboutMeSection.kt#qonjpd");
            Modifier modifierM236borderxT4_qwU4 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
            Alignment center4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap currentCompositionLocalMap10 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier($composer3, modifierM236borderxT4_qwU4);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i1118 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function3 = constructor2;
                $composer3.createNode(function3);
            } else {
                function3 = constructor2;
                $composer3.useNode();
            }
            composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer3);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash10);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
            int i1119 = (i1118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i11110 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1026679796, "C487@18578L216:AboutMeSection.kt#qonjpd");
            IconKt.m2150Iconww6aTOc(item.getIcon(), item.getTitle(), SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), item.m6999getBrandTint0d7_KjU(), $composer3, 384, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), $composer3, 6);
            Modifier modifierWeight$default6 = RowScope.weight$default(rowScope6, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap currentCompositionLocalMap11 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier($composer3, modifierWeight$default6);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i11111 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function4 = constructor3;
                $composer3.createNode(function4);
            } else {
                function4 = constructor3;
                $composer3.useNode();
            }
            composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer3);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl3.getInserting()) {
                composer2 = $composer3;
                if (!Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                int i11112 = (i11111 >> 6) & 14;
                Composer composer9 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer9, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                int i11113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer9, -994939498, "C502@19050L10,500@18963L298,511@19367L10,509@19279L330:AboutMeSection.kt#qonjpd");
                TextKt.m2693Text4IGK_g(item.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer9, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer9, 0, 0, 65534);
                TextKt.m2693Text4IGK_g(item.getHandle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer9, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer9, 0, 3120, 55294);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ImageVector arrowForward7 = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE);
                String str7 = "Open " + item.getTitle();
                long textSecondary7 = ColorKt.getTextSecondary();
                IconKt.m2150Iconww6aTOc(arrowForward7, str7, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), Color.m4157copywmQWz5c(textSecondary7, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary7) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary7) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary7) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary7) : 0.0f), $composer3, 384, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer2 = $composer3;
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash11);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
            int i11114 = (i11111 >> 6) & 14;
            Composer composer10 = composer2;
            ComposerKt.sourceInformationMarkerStart(composer10, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
            int i11115 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer10, -994939498, "C502@19050L10,500@18963L298,511@19367L10,509@19279L330:AboutMeSection.kt#qonjpd");
            TextKt.m2693Text4IGK_g(item.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer10, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer10, 0, 0, 65534);
            TextKt.m2693Text4IGK_g(item.getHandle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer10, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer10, 0, 3120, 55294);
            ComposerKt.sourceInformationMarkerEnd(composer10);
            ComposerKt.sourceInformationMarkerEnd(composer10);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ImageVector arrowForward8 = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE);
            String str8 = "Open " + item.getTitle();
            long textSecondary8 = ColorKt.getTextSecondary();
            IconKt.m2150Iconww6aTOc(arrowForward8, str8, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), Color.m4157copywmQWz5c(textSecondary8, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary8) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary8) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary8) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary8) : 0.0f), $composer3, 384, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.AboutMeSectionKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AboutMeSectionKt.ConnectRow$lambda$26(item, function0, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit ConnectRow$lambda$21$lambda$20(View $view, Function0 $onClick) {
        try {
            $view.performHapticFeedback(0);
        } catch (Exception e) {
        }
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0818  */
    /* JADX WARN: Code duplicated, block: B:64:0x0331  */
    /* JADX WARN: Code duplicated, block: B:67:0x033d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0343  */
    /* JADX WARN: Code duplicated, block: B:79:0x0453  */
    /* JADX WARN: Code duplicated, block: B:82:0x045f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0465  */
    /* JADX WARN: Code duplicated, block: B:94:0x059b  */
    /* JADX WARN: Code duplicated, block: B:97:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:98:0x05ad  */
    public static final void GlassGlowFooter(final Function0<Unit> onAboutClick, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Object objMutableInteractionSource;
        Object obj;
        Function0<ComposeUiNode> function0;
        Composer composer;
        Composer composer2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer composerM3652constructorimpl;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer composerM3652constructorimpl2;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function3;
        Composer composerM3652constructorimpl3;
        Intrinsics.checkNotNullParameter(onAboutClick, "onAboutClick");
        Composer $composer2 = $composer.startRestartGroup(1892997398);
        ComposerKt.sourceInformation($composer2, "C(GlassGlowFooter)P(1)538@20093L7,539@20126L7,540@20162L39,551@20614L213,542@20207L3128:AboutMeSection.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onAboutClick) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1892997398, $dirty, -1, "com.example.ui.components.GlassGlowFooter (AboutMeSection.kt:537)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final View view = (View) objConsume2;
            ComposerKt.sourceInformationMarkerStart($composer2, -1895627555, "CC(remember):AboutMeSection.kt#9igjgp");
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableInteractionSource = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(objMutableInteractionSource);
            } else {
                objMutableInteractionSource = objRememberedValue;
            }
            MutableInteractionSource interactionSource = (MutableInteractionSource) objMutableInteractionSource;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16)));
            long emberOrangePrimary = ColorKt.getEmberOrangePrimary();
            IndicationNodeFactory indicationNodeFactoryM2404rippleH2RKhps$default = RippleKt.m2404rippleH2RKhps$default(false, 0.0f, Color.m4157copywmQWz5c(emberOrangePrimary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangePrimary) : 0.15f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangePrimary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangePrimary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangePrimary) : 0.0f), 3, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -1895612917, "CC(remember):AboutMeSection.kt#9igjgp");
            boolean zChangedInstance = (($dirty & 14) == 4) | $composer2.changedInstance(view);
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.components.AboutMeSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AboutMeSectionKt.GlassGlowFooter$lambda$29$lambda$28(view, onAboutClick);
                    }
                };
                $composer2.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m671paddingVpY3zN4(ClickableKt.m255clickableO2vRcR0(modifierM236borderxT4_qwU, interactionSource, indicationNodeFactoryM2404rippleH2RKhps$default, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) obj), Dp.m6622constructorimpl(18), Dp.m6622constructorimpl(14)), "footer_credit_videsh");
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier modifier4 = modifier3;
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifierTestTag);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor4;
                $composer2.createNode(function0);
            } else {
                function0 = constructor4;
                $composer2.useNode();
            }
            Composer composerM3652constructorimpl4 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl4.getInserting()) {
                composer = $composer2;
            } else {
                composer = $composer2;
                if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i4 = (i3 >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i5 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1860056225, "C562@21007L2322:AboutMeSection.kt#qonjpd");
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.Vertical verticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier5 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_4, centerHorizontally, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifier5);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i6 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function1 = constructor;
                    composer2.createNode(function1);
                } else {
                    function1 = constructor;
                    composer2.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1780949154, "C566@21164L1839,614@23109L10,612@23017L302:AboutMeSection.kt#qonjpd");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal center2 = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier6 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center2, centerVertically, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifier6);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i9 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function2 = constructor2;
                    composer2.createNode(function2);
                } else {
                    function2 = constructor2;
                    composer2.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash3);
                }
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = (i9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i11 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1892521452, "C570@21324L918,591@22260L39,595@22407L10,593@22317L302,603@22730L10,601@22636L353:AboutMeSection.kt#qonjpd");
                Modifier modifierM236borderxT4_qwU2 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM236borderxT4_qwU2);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i12 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash4);
                }
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = (i12 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i14 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 27353193, "C578@21670L554:AboutMeSection.kt#qonjpd");
                SingletonAsyncImageKt.m6953AsyncImagegl8XCv8(new ImageRequest.Builder(context).data(DeveloperConfig.DEVELOPER_IMAGE_URL).crossfade(true).build(), "Creator Avatar", ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(24)), RoundedCornerShapeKt.getCircleShape()), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composer2, 1572912, 0, 4024);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
                TextKt.m2693Text4IGK_g("Crafted by ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
                TextKt.m2693Text4IGK_g("VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall();
                long textSecondary = ColorKt.getTextSecondary();
                TextKt.m2693Text4IGK_g("শারদ ভ্রমণ • V5.1.1.0", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall, Color.m4157copywmQWz5c(textSecondary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary) : 0.0f), TextUnitKt.getSp(11), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier4;
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i15 = (i3 >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            int i16 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1860056225, "C562@21007L2322:AboutMeSection.kt#qonjpd");
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.Vertical verticalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier7 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_5, centerHorizontally2, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifier7);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i17 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function1 = constructor;
                composer2.createNode(function1);
            } else {
                function1 = constructor;
                composer2.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash5);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i18 = (i17 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i19 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -1780949154, "C566@21164L1839,614@23109L10,612@23017L302:AboutMeSection.kt#qonjpd");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal center4 = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier8 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(center4, centerVertically2, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifier8);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i20 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function2 = constructor2;
                composer2.createNode(function2);
            } else {
                function2 = constructor2;
                composer2.useNode();
            }
            composerM3652constructorimpl2 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash6);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            int i110 = (i20 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i111 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1892521452, "C570@21324L918,591@22260L39,595@22407L10,593@22317L302,603@22730L10,601@22636L353:AboutMeSection.kt#qonjpd");
            Modifier modifierM236borderxT4_qwU3 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
            Alignment center5 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer2, modifierM236borderxT4_qwU3);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i112 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl3.getInserting()) {
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash7);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            int i113 = (i112 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i114 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 27353193, "C578@21670L554:AboutMeSection.kt#qonjpd");
            SingletonAsyncImageKt.m6953AsyncImagegl8XCv8(new ImageRequest.Builder(context).data(DeveloperConfig.DEVELOPER_IMAGE_URL).crossfade(true).build(), "Creator Avatar", ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(24)), RoundedCornerShapeKt.getCircleShape()), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composer2, 1572912, 0, 4024);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
            TextKt.m2693Text4IGK_g("Crafted by ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
            TextKt.m2693Text4IGK_g("VIDESH KARMAKAR", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(1), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            TextStyle labelSmall2 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall();
            long textSecondary2 = ColorKt.getTextSecondary();
            TextKt.m2693Text4IGK_g("শারদ ভ্রমণ • V5.1.1.0", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall2, Color.m4157copywmQWz5c(textSecondary2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary2) : 0.7f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary2) : 0.0f), TextUnitKt.getSp(11), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.AboutMeSectionKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AboutMeSectionKt.GlassGlowFooter$lambda$34(onAboutClick, modifier2, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit GlassGlowFooter$lambda$29$lambda$28(View $view, Function0 $onAboutClick) {
        try {
            $view.performHapticFeedback(0);
        } catch (Exception e) {
        }
        $onAboutClick.invoke();
        return Unit.INSTANCE;
    }
}
