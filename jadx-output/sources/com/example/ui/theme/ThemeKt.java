package com.example.ui.theme;

import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\tH\u0007¢\u0006\u0002\u0010\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"DarkColorScheme", "Landroidx/compose/material3/ColorScheme;", "LightColorScheme", "SharadiyarBhromonTheme", "", "darkTheme", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ThemeKt {
    private static final ColorScheme DarkColorScheme = ColorSchemeKt.m1932darkColorSchemeCXl9yA$default(androidx.compose.ui.graphics.ColorKt.Color(4294925854L), Color.INSTANCE.m4196getWhite0d7_KjU(), androidx.compose.ui.graphics.ColorKt.Color(4281078793L), androidx.compose.ui.graphics.ColorKt.Color(4294942062L), 0, androidx.compose.ui.graphics.ColorKt.Color(4294933053L), androidx.compose.ui.graphics.ColorKt.Color(4280158208L), androidx.compose.ui.graphics.ColorKt.Color(4280556566L), androidx.compose.ui.graphics.ColorKt.Color(4294947722L), ColorKt.getFestiveGold(), androidx.compose.ui.graphics.ColorKt.Color(4280686592L), 0, 0, ColorKt.getEmeraldDepthDark(), ColorKt.getTextPrimary(), ColorKt.getDarkSurface(), ColorKt.getTextPrimary(), ColorKt.getDarkSurfaceElevated(), ColorKt.getTextSecondary(), 0, 0, 0, 0, 0, 0, 0, ColorKt.getGlassBorderPrimary(), ColorKt.getGlassBorderSecondary(), 0, 0, 0, 0, 0, 0, 0, 0, -201844720, 15, null);
    private static final ColorScheme LightColorScheme = ColorSchemeKt.m1936lightColorSchemeCXl9yA$default(androidx.compose.ui.graphics.ColorKt.Color(4293548044L), Color.INSTANCE.m4196getWhite0d7_KjU(), androidx.compose.ui.graphics.ColorKt.Color(4294962645L), androidx.compose.ui.graphics.ColorKt.Color(4286328082L), 0, androidx.compose.ui.graphics.ColorKt.Color(4290920716L), Color.INSTANCE.m4196getWhite0d7_KjU(), androidx.compose.ui.graphics.ColorKt.Color(4294178038L), androidx.compose.ui.graphics.ColorKt.Color(4279310375L), androidx.compose.ui.graphics.ColorKt.Color(4292441862L), Color.INSTANCE.m4196getWhite0d7_KjU(), 0, 0, androidx.compose.ui.graphics.ColorKt.Color(4294375674L), androidx.compose.ui.graphics.ColorKt.Color(4278782734L), androidx.compose.ui.graphics.ColorKt.Color(4076863487L), androidx.compose.ui.graphics.ColorKt.Color(4278782734L), androidx.compose.ui.graphics.ColorKt.Color(4293652468L), androidx.compose.ui.graphics.ColorKt.Color(4283127139L), 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.graphics.ColorKt.Color(671681294), androidx.compose.ui.graphics.ColorKt.Color(336136974), 0, 0, 0, 0, 0, 0, 0, 0, -201844720, 15, null);

    static final Unit SharadiyarBhromonTheme$lambda$0(boolean z, Function2 function2, int i, int i2, Composer composer, int i3) {
        SharadiyarBhromonTheme(z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void SharadiyarBhromonTheme(final boolean darkTheme, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        final Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-683918806);
        ComposerKt.sourceInformation($composer2, "C(SharadiyarBhromonTheme)P(1)59@2243L84:Theme.kt#75kw8w");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(darkTheme) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function2 = content;
        } else {
            if (i2 != 0) {
                darkTheme = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-683918806, $dirty, -1, "com.example.ui.theme.SharadiyarBhromonTheme (Theme.kt:56)");
            }
            ColorKt.setAppDarkTheme(darkTheme);
            ColorScheme colorScheme = darkTheme ? DarkColorScheme : LightColorScheme;
            function2 = content;
            MaterialThemeKt.MaterialTheme(colorScheme, null, TypeKt.getTypography(), function2, $composer2, (($dirty << 6) & 7168) | 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.theme.ThemeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.SharadiyarBhromonTheme$lambda$0(darkTheme, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
