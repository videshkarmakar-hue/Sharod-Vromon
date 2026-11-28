package com.example.ui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelpImprovementSection.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$HelpImprovementSectionKt {
    public static final ComposableSingletons$HelpImprovementSectionKt INSTANCE = new ComposableSingletons$HelpImprovementSectionKt();

    /* JADX INFO: renamed from: lambda$-1846531331, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f89lambda$1846531331 = ComposableLambdaKt.composableLambdaInstance(-1846531331, false, new Function3() { // from class: com.example.ui.components.ComposableSingletons$HelpImprovementSectionKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HelpImprovementSectionKt.lambda__1846531331$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1325740876, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f88lambda$1325740876 = ComposableLambdaKt.composableLambdaInstance(-1325740876, false, new Function3() { // from class: com.example.ui.components.ComposableSingletons$HelpImprovementSectionKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HelpImprovementSectionKt.lambda__1325740876$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1325740876$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6976getLambda$1325740876$app() {
        return f88lambda$1325740876;
    }

    /* JADX INFO: renamed from: getLambda$-1846531331$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6977getLambda$1846531331$app() {
        return f89lambda$1846531331;
    }

    static final Unit lambda__1846531331$lambda$0(RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C387@16558L192,392@16771L39,393@16831L176:HelpImprovementSection.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1846531331, $changed, -1, "com.example.ui.components.ComposableSingletons$HelpImprovementSectionKt.lambda$-1846531331.<anonymous> (HelpImprovementSection.kt:387)");
            }
            IconKt.m2150Iconww6aTOc(EmailKt.getEmail(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer, 6);
            TextKt.m2693Text4IGK_g("Contact Creator", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1325740876$lambda$1(RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C414@17750L238,420@18009L39,421@18069L171:HelpImprovementSection.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1325740876, $changed, -1, "com.example.ui.components.ComposableSingletons$HelpImprovementSectionKt.lambda$-1325740876.<anonymous> (HelpImprovementSection.kt:414)");
            }
            IconKt.m2150Iconww6aTOc(ShareKt.getShare(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), ColorKt.getTextSecondary(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer, 6);
            TextKt.m2693Text4IGK_g("Share Note", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
