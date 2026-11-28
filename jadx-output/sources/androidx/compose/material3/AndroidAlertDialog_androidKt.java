package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.window.DialogProperties;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidAlertDialog.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aß\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"AlertDialog", "", "onDismissRequest", "Lkotlin/Function0;", "confirmButton", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "dismissButton", "icon", "title", "text", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "iconContentColor", "titleContentColor", "textContentColor", "tonalElevation", "Landroidx/compose/ui/unit/Dp;", "properties", "Landroidx/compose/ui/window/DialogProperties;", "AlertDialog-Oix01E0", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJJJFLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;III)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidAlertDialog_androidKt {
    /* JADX INFO: renamed from: AlertDialog-Oix01E0, reason: not valid java name */
    public static final void m1762AlertDialogOix01E0(final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, Shape shape, long containerColor, long iconContentColor, long titleContentColor, long textContentColor, float tonalElevation, DialogProperties properties, Composer $composer, final int $changed, final int $changed1, final int i) {
        Modifier modifier2;
        Function2<? super Composer, ? super Integer, Unit> function7;
        Function2<? super Composer, ? super Integer, Unit> function8;
        Function2<? super Composer, ? super Integer, Unit> function9;
        Function2<? super Composer, ? super Integer, Unit> function10;
        Shape shape2;
        int $dirty;
        int $dirty1;
        int $dirty2;
        long textContentColor2;
        int $dirty3;
        int $dirty4;
        long containerColor2;
        long iconContentColor2;
        long titleContentColor2;
        long textContentColor3;
        Function2<? super Composer, ? super Integer, Unit> function11;
        Function2<? super Composer, ? super Integer, Unit> function12;
        Function2<? super Composer, ? super Integer, Unit> function13;
        Function2<? super Composer, ? super Integer, Unit> function14;
        Shape shape3;
        long containerColor3;
        long iconContentColor3;
        long titleContentColor3;
        DialogProperties properties2;
        Modifier modifier3;
        float tonalElevation2;
        int $dirty5;
        Composer $composer2;
        final Modifier modifier4;
        final Function2<? super Composer, ? super Integer, Unit> function15;
        final Function2<? super Composer, ? super Integer, Unit> function16;
        final Function2<? super Composer, ? super Integer, Unit> function17;
        final Function2<? super Composer, ? super Integer, Unit> function18;
        final Shape shape4;
        final long containerColor4;
        final long iconContentColor4;
        final long titleContentColor4;
        final long textContentColor4;
        final float tonalElevation3;
        final DialogProperties properties3;
        int $dirty6;
        Composer $composer3 = $composer.startRestartGroup(-2081346864);
        ComposerKt.sourceInformation($composer3, "C(AlertDialog)P(6!1,5,2,3,11,9,8,1:c#ui.graphics.Color,4:c#ui.graphics.Color,12:c#ui.graphics.Color,10:c#ui.graphics.Color,13:c#ui.unit.Dp)62@4918L5,62@4973L14,62@5039L16,62@5108L17,62@5177L16,46@1648L513:AndroidAlertDialog.android.kt#uh7d8r");
        int $dirty7 = $changed;
        if ((i & 1) != 0) {
            $dirty7 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty7 |= $composer3.changedInstance(function0) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty7 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty7 |= $composer3.changedInstance(function2) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty7 |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty7 |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty7 |= 3072;
            function7 = function3;
        } else if (($changed & 3072) == 0) {
            function7 = function3;
            $dirty7 |= $composer3.changedInstance(function7) ? 2048 : 1024;
        } else {
            function7 = function3;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty7 |= 24576;
            function8 = function4;
        } else if (($changed & 24576) == 0) {
            function8 = function4;
            $dirty7 |= $composer3.changedInstance(function8) ? 16384 : 8192;
        } else {
            function8 = function4;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty7 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function9 = function5;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            function9 = function5;
            $dirty7 |= $composer3.changedInstance(function9) ? 131072 : 65536;
        } else {
            function9 = function5;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty7 |= 1572864;
            function10 = function6;
        } else if (($changed & 1572864) == 0) {
            function10 = function6;
            $dirty7 |= $composer3.changedInstance(function10) ? 1048576 : 524288;
        } else {
            function10 = function6;
        }
        if (($changed & 12582912) == 0) {
            if ((i & 128) == 0) {
                shape2 = shape;
                int i7 = $composer3.changed(shape2) ? 8388608 : 4194304;
                $dirty7 |= i7;
            } else {
                shape2 = shape;
            }
            $dirty7 |= i7;
        } else {
            shape2 = shape;
        }
        if (($changed & 100663296) == 0) {
            if ((i & 256) == 0) {
                $dirty6 = $dirty7;
                $dirty1 = $changed1;
                int i8 = $composer3.changed(containerColor) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                $dirty = $dirty6 | i8;
            } else {
                $dirty6 = $dirty7;
                $dirty1 = $changed1;
            }
            $dirty = $dirty6 | i8;
        } else {
            $dirty = $dirty7;
            $dirty1 = $changed1;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= ((i & 512) == 0 && $composer3.changed(iconContentColor)) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty2 = $dirty1 | (((i & 1024) == 0 && $composer3.changed(titleContentColor)) ? 4 : 2);
        } else {
            $dirty2 = $dirty1;
        }
        int $dirty8 = $changed1 & 48;
        if ($dirty8 == 0) {
            if ((i & 2048) == 0) {
                textContentColor2 = textContentColor;
                int i9 = $composer3.changed(textContentColor2) ? 32 : 16;
                $dirty2 |= i9;
            } else {
                textContentColor2 = textContentColor;
            }
            $dirty2 |= i9;
        } else {
            textContentColor2 = textContentColor;
        }
        int i10 = i & 4096;
        if (i10 != 0) {
            $dirty3 = $dirty2 | 384;
        } else {
            int $dirty9 = $dirty2;
            int $dirty10 = $changed1 & 384;
            if ($dirty10 == 0) {
                $dirty9 |= $composer3.changed(tonalElevation) ? 256 : 128;
            }
            $dirty3 = $dirty9;
        }
        int i11 = i & 8192;
        if (i11 != 0) {
            $dirty4 = $dirty3 | 3072;
        } else {
            int $dirty11 = $dirty3;
            int $dirty12 = $changed1 & 3072;
            if ($dirty12 == 0) {
                $dirty4 = $dirty11 | ($composer3.changed(properties) ? 2048 : 1024);
            } else {
                $dirty4 = $dirty11;
            }
        }
        if (($dirty & 306783379) == 306783378 && ($dirty4 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            tonalElevation3 = tonalElevation;
            properties3 = properties;
            $composer2 = $composer3;
            modifier4 = modifier2;
            function15 = function7;
            function18 = function10;
            shape4 = shape2;
            containerColor4 = containerColor;
            titleContentColor4 = titleContentColor;
            textContentColor4 = textContentColor2;
            function16 = function8;
            function17 = function9;
            iconContentColor4 = iconContentColor;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier.Companion modifier5 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                Function2<? super Composer, ? super Integer, Unit> function19 = i3 != 0 ? null : function7;
                if (i4 != 0) {
                    function8 = null;
                }
                if (i5 != 0) {
                    function9 = null;
                }
                if (i6 != 0) {
                    function10 = null;
                }
                if ((i & 128) != 0) {
                    $dirty &= -29360129;
                    shape2 = AlertDialogDefaults.INSTANCE.getShape($composer3, 6);
                }
                if ((i & 256) != 0) {
                    containerColor2 = AlertDialogDefaults.INSTANCE.getContainerColor($composer3, 6);
                    $dirty &= -234881025;
                } else {
                    containerColor2 = containerColor;
                }
                if ((i & 512) != 0) {
                    iconContentColor2 = AlertDialogDefaults.INSTANCE.getIconContentColor($composer3, 6);
                    $dirty &= -1879048193;
                } else {
                    iconContentColor2 = iconContentColor;
                }
                if ((i & 1024) != 0) {
                    titleContentColor2 = AlertDialogDefaults.INSTANCE.getTitleContentColor($composer3, 6);
                    $dirty4 &= -15;
                } else {
                    titleContentColor2 = titleContentColor;
                }
                if ((i & 2048) != 0) {
                    textContentColor2 = AlertDialogDefaults.INSTANCE.getTextContentColor($composer3, 6);
                    $dirty4 &= -113;
                }
                float tonalElevation4 = i10 != 0 ? AlertDialogDefaults.INSTANCE.m1756getTonalElevationD9Ej5fM() : tonalElevation;
                if (i11 != 0) {
                    properties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    function13 = function9;
                    containerColor3 = containerColor2;
                    tonalElevation2 = tonalElevation4;
                    textContentColor3 = textContentColor2;
                    function11 = function19;
                    function12 = function8;
                    function14 = function10;
                    shape3 = shape2;
                    iconContentColor3 = iconContentColor2;
                    titleContentColor3 = titleContentColor2;
                    modifier3 = modifier5;
                    $dirty5 = $dirty;
                } else {
                    textContentColor3 = textContentColor2;
                    function11 = function19;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    shape3 = shape2;
                    containerColor3 = containerColor2;
                    iconContentColor3 = iconContentColor2;
                    titleContentColor3 = titleContentColor2;
                    properties2 = properties;
                    modifier3 = modifier5;
                    tonalElevation2 = tonalElevation4;
                    $dirty5 = $dirty;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 128) != 0) {
                    $dirty &= -29360129;
                }
                if ((i & 256) != 0) {
                    $dirty &= -234881025;
                }
                if ((i & 512) != 0) {
                    $dirty &= -1879048193;
                }
                if ((i & 1024) != 0) {
                    $dirty4 &= -15;
                }
                if ((i & 2048) != 0) {
                    $dirty4 &= -113;
                }
                titleContentColor3 = titleContentColor;
                tonalElevation2 = tonalElevation;
                properties2 = properties;
                textContentColor3 = textContentColor2;
                modifier3 = modifier2;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                shape3 = shape2;
                $dirty5 = $dirty;
                containerColor3 = containerColor;
                iconContentColor3 = iconContentColor;
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2081346864, $dirty5, $dirty4, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
            }
            $composer2 = $composer3;
            AlertDialogKt.m1759AlertDialogImplwrnwzgE(function0, function2, modifier3, function11, function12, function13, function14, shape3, containerColor3, iconContentColor3, titleContentColor3, textContentColor3, tonalElevation2, properties2, $composer2, ($dirty5 & 14) | ($dirty5 & 112) | ($dirty5 & 896) | ($dirty5 & 7168) | (57344 & $dirty5) | (458752 & $dirty5) | (3670016 & $dirty5) | (29360128 & $dirty5) | (234881024 & $dirty5) | (1879048192 & $dirty5), ($dirty4 & 14) | ($dirty4 & 112) | ($dirty4 & 896) | ($dirty4 & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
            function15 = function11;
            function16 = function12;
            function17 = function13;
            function18 = function14;
            shape4 = shape3;
            containerColor4 = containerColor3;
            iconContentColor4 = iconContentColor3;
            titleContentColor4 = titleContentColor3;
            textContentColor4 = textContentColor3;
            tonalElevation3 = tonalElevation2;
            properties3 = properties2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidAlertDialog_androidKt$AlertDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i12) {
                    AndroidAlertDialog_androidKt.m1762AlertDialogOix01E0(function0, function2, modifier4, function15, function16, function17, function18, shape4, containerColor4, iconContentColor4, titleContentColor4, textContentColor4, tonalElevation3, properties3, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i);
                }
            });
        }
    }
}
