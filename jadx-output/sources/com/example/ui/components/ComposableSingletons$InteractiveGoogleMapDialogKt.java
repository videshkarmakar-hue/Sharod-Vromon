package com.example.ui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.DirectionsKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.MyLocationKt;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InteractiveGoogleMapDialog.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$InteractiveGoogleMapDialogKt {
    public static final ComposableSingletons$InteractiveGoogleMapDialogKt INSTANCE = new ComposableSingletons$InteractiveGoogleMapDialogKt();
    private static Function2<Composer, Integer, Unit> lambda$503780811 = ComposableLambdaKt.composableLambdaInstance(503780811, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$InteractiveGoogleMapDialogKt.lambda_503780811$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-153505420, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f90lambda$153505420 = ComposableLambdaKt.composableLambdaInstance(-153505420, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$InteractiveGoogleMapDialogKt.lambda__153505420$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2008520317 = ComposableLambdaKt.composableLambdaInstance(2008520317, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$InteractiveGoogleMapDialogKt.lambda_2008520317$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1311628112 = ComposableLambdaKt.composableLambdaInstance(1311628112, false, new Function3() { // from class: com.example.ui.components.ComposableSingletons$InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$InteractiveGoogleMapDialogKt.lambda_1311628112$lambda$3((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$963139986 = ComposableLambdaKt.composableLambdaInstance(963139986, false, new Function3() { // from class: com.example.ui.components.ComposableSingletons$InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$InteractiveGoogleMapDialogKt.lambda_963139986$lambda$4((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-153505420$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6978getLambda$153505420$app() {
        return f90lambda$153505420;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1311628112$app() {
        return lambda$1311628112;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2008520317$app() {
        return lambda$2008520317;
    }

    public final Function2<Composer, Integer, Unit> getLambda$503780811$app() {
        return lambda$503780811;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$963139986$app() {
        return lambda$963139986;
    }

    static final Unit lambda_503780811$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C312@13711L315:InteractiveGoogleMapDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(503780811, $changed, -1, "com.example.ui.components.ComposableSingletons$InteractiveGoogleMapDialogKt.lambda$503780811.<anonymous> (InteractiveGoogleMapDialog.kt:312)");
            }
            IconKt.m2150Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(20)), ColorKt.getTextPrimary(), $composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__153505420$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C365@16556L326:InteractiveGoogleMapDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-153505420, $changed, -1, "com.example.ui.components.ComposableSingletons$InteractiveGoogleMapDialogKt.lambda$-153505420.<anonymous> (InteractiveGoogleMapDialog.kt:365)");
            }
            IconKt.m2150Iconww6aTOc(MyLocationKt.getMyLocation(Icons.Filled.INSTANCE), "Center on my location", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(20)), androidx.compose.ui.graphics.ColorKt.Color(4279181351L), $composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_2008520317$lambda$2(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C774@33121L249:InteractiveGoogleMapDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2008520317, $changed, -1, "com.example.ui.components.ComposableSingletons$InteractiveGoogleMapDialogKt.lambda$2008520317.<anonymous> (InteractiveGoogleMapDialog.kt:774)");
            }
            IconKt.m2150Iconww6aTOc(CloseKt.getClose(Icons.Filled.INSTANCE), "Close preview", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getTextSecondary(), $composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1311628112$lambda$3(RowScope OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C852@36441L191,857@36653L39,858@36713L173:InteractiveGoogleMapDialog.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1311628112, $changed, -1, "com.example.ui.components.ComposableSingletons$InteractiveGoogleMapDialogKt.lambda$1311628112.<anonymous> (InteractiveGoogleMapDialog.kt:852)");
            }
            IconKt.m2150Iconww6aTOc(InfoKt.getInfo(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer, 6);
            TextKt.m2693Text4IGK_g("View Details", (Modifier) null, 0L, TextUnitKt.getSp(12.5d), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_963139986$lambda$4(RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C876@37391L197,881@37609L39,882@37669L169:InteractiveGoogleMapDialog.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(963139986, $changed, -1, "com.example.ui.components.ComposableSingletons$InteractiveGoogleMapDialogKt.lambda$963139986.<anonymous> (InteractiveGoogleMapDialog.kt:876)");
            }
            IconKt.m2150Iconww6aTOc(DirectionsKt.getDirections(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer, 6);
            TextKt.m2693Text4IGK_g("Directions", (Modifier) null, 0L, TextUnitKt.getSp(12.5d), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
