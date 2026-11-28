package com.example.ui.screens;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.MapKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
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

/* JADX INFO: compiled from: KolkataThemePandal2026View.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$KolkataThemePandal2026ViewKt {
    public static final ComposableSingletons$KolkataThemePandal2026ViewKt INSTANCE = new ComposableSingletons$KolkataThemePandal2026ViewKt();

    /* JADX INFO: renamed from: lambda$-625106534, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f106lambda$625106534 = ComposableLambdaKt.composableLambdaInstance(-625106534, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$KolkataThemePandal2026ViewKt.lambda__625106534$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-500310376, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f105lambda$500310376 = ComposableLambdaKt.composableLambdaInstance(-500310376, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$KolkataThemePandal2026ViewKt.lambda__500310376$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-500310376$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7001getLambda$500310376$app() {
        return f105lambda$500310376;
    }

    /* JADX INFO: renamed from: getLambda$-625106534$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7002getLambda$625106534$app() {
        return f106lambda$625106534;
    }

    static final Unit lambda__625106534$lambda$0(RowScope OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C427@17614L241,433@17876L39,434@17936L164:KolkataThemePandal2026View.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-625106534, $changed, -1, "com.example.ui.screens.ComposableSingletons$KolkataThemePandal2026ViewKt.lambda$-625106534.<anonymous> (KolkataThemePandal2026View.kt:427)");
            }
            IconKt.m2150Iconww6aTOc(MapKt.getMap(Icons.Filled.INSTANCE), "Map", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), ColorKt.getEmberOrangeBright(), $composer, 3504, 0);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer, 6);
            TextKt.m2693Text4IGK_g("Map", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__500310376$lambda$1(RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C449@18476L214:KolkataThemePandal2026View.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-500310376, $changed, -1, "com.example.ui.screens.ComposableSingletons$KolkataThemePandal2026ViewKt.lambda$-500310376.<anonymous> (KolkataThemePandal2026View.kt:449)");
            }
            TextKt.m2693Text4IGK_g("View Details", (Modifier) null, Color.INSTANCE.m4196getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 200070, 0, 131026);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
