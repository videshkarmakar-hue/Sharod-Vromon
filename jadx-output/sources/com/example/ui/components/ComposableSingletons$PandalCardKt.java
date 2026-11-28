package com.example.ui.components;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.NavigationKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.unit.Dp;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PandalCard.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$PandalCardKt {
    public static final ComposableSingletons$PandalCardKt INSTANCE = new ComposableSingletons$PandalCardKt();

    /* JADX INFO: renamed from: lambda$-504105822, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f92lambda$504105822 = ComposableLambdaKt.composableLambdaInstance(-504105822, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$PandalCardKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PandalCardKt.lambda__504105822$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-287541813, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f91lambda$287541813 = ComposableLambdaKt.composableLambdaInstance(-287541813, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$PandalCardKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PandalCardKt.lambda__287541813$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-287541813$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6979getLambda$287541813$app() {
        return f91lambda$287541813;
    }

    /* JADX INFO: renamed from: getLambda$-504105822$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6980getLambda$504105822$app() {
        return f92lambda$504105822;
    }

    static final Unit lambda__504105822$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C501@22276L271:PandalCard.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-504105822, $changed, -1, "com.example.ui.components.ComposableSingletons$PandalCardKt.lambda$-504105822.<anonymous> (PandalCard.kt:501)");
            }
            IconKt.m2150Iconww6aTOc(NavigationKt.getNavigation(Icons.Filled.INSTANCE), "Directions on Google Maps", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), ColorKt.getEmberOrangePrimary(), $composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__287541813$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C519@22991L260:PandalCard.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-287541813, $changed, -1, "com.example.ui.components.ComposableSingletons$PandalCardKt.lambda$-287541813.<anonymous> (PandalCard.kt:519)");
            }
            ImageVector share = ShareKt.getShare(Icons.Filled.INSTANCE);
            long textSecondary = ColorKt.getTextSecondary();
            IconKt.m2150Iconww6aTOc(share, "Share", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), Color.m4157copywmQWz5c(textSecondary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary) : 0.5f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary) : 0.0f), $composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
