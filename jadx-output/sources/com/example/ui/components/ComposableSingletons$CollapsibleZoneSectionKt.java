package com.example.ui.components;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.LocationOnKt;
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

/* JADX INFO: compiled from: CollapsibleZoneSection.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$CollapsibleZoneSectionKt {
    public static final ComposableSingletons$CollapsibleZoneSectionKt INSTANCE = new ComposableSingletons$CollapsibleZoneSectionKt();
    private static Function2<Composer, Integer, Unit> lambda$1980880561 = ComposableLambdaKt.composableLambdaInstance(1980880561, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$CollapsibleZoneSectionKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CollapsibleZoneSectionKt.lambda_1980880561$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1980880561$app() {
        return lambda$1980880561;
    }

    static final Unit lambda_1980880561$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C215@9039L265:CollapsibleZoneSection.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1980880561, $changed, -1, "com.example.ui.components.ComposableSingletons$CollapsibleZoneSectionKt.lambda$1980880561.<anonymous> (CollapsibleZoneSection.kt:215)");
            }
            IconKt.m2150Iconww6aTOc(LocationOnKt.getLocationOn(Icons.Filled.INSTANCE), "Explore zone on map", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangePrimary(), $composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
