package com.example.ui.components;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AboutMeDialog.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$AboutMeDialogKt {
    public static final ComposableSingletons$AboutMeDialogKt INSTANCE = new ComposableSingletons$AboutMeDialogKt();
    private static Function2<Composer, Integer, Unit> lambda$725248458 = ComposableLambdaKt.composableLambdaInstance(725248458, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$AboutMeDialogKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AboutMeDialogKt.lambda_725248458$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$725248458$app() {
        return lambda$725248458;
    }

    static final Unit lambda_725248458$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C244@10977L247:AboutMeDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(725248458, $changed, -1, "com.example.ui.components.ComposableSingletons$AboutMeDialogKt.lambda$725248458.<anonymous> (AboutMeDialog.kt:244)");
            }
            IconKt.m2150Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Close dialog", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), ColorKt.getTextPrimary(), $composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
