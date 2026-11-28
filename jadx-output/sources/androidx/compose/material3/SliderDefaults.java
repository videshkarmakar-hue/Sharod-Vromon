package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.tokens.SliderTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PointMode;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010!J\u0096\u0001\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u0017\u001a\u00020\r2!\b\u0002\u0010\"\u001a\u001b\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0012\u0018\u00010#¢\u0006\u0002\b&2%\b\u0002\u0010'\u001a\u001f\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00120(¢\u0006\u0002\b&2\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-J3\u0010\u001e\u001a\u00020\u00122\u0006\u0010.\u001a\u00020/2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u00100J3\u0010\u001e\u001a\u00020\u00122\u0006\u00101\u001a\u0002022\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u00103J\u0096\u0001\u0010\u001e\u001a\u00020\u00122\u0006\u00101\u001a\u0002022\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u0017\u001a\u00020\r2!\b\u0002\u0010\"\u001a\u001b\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0012\u0018\u00010#¢\u0006\u0002\b&2%\b\u0002\u0010'\u001a\u001f\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00120(¢\u0006\u0002\b&2\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u00104J\r\u0010\u0017\u001a\u00020\rH\u0007¢\u0006\u0002\u00105Jv\u0010\u0017\u001a\u00020\r2\b\b\u0002\u00106\u001a\u00020)2\b\b\u0002\u00107\u001a\u00020)2\b\b\u0002\u00108\u001a\u00020)2\b\b\u0002\u00109\u001a\u00020)2\b\b\u0002\u0010:\u001a\u00020)2\b\b\u0002\u0010;\u001a\u00020)2\b\b\u0002\u0010<\u001a\u00020)2\b\b\u0002\u0010=\u001a\u00020)2\b\b\u0002\u0010>\u001a\u00020)2\b\b\u0002\u0010?\u001a\u00020)H\u0007ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ2\u0010\"\u001a\u00020\u00122\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020)H\u0002ø\u0001\u0000¢\u0006\u0004\bF\u0010GJÄ\u0001\u0010H\u001a\u00020\u0012*\u00020$2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020L2\u0006\u00109\u001a\u00020)2\u0006\u00107\u001a\u00020)2\u0006\u0010:\u001a\u00020)2\u0006\u00108\u001a\u00020)2\u0006\u0010N\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u001f\u0010\"\u001a\u001b\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0012\u0018\u00010#¢\u0006\u0002\b&2#\u0010'\u001a\u001f\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00120(¢\u0006\u0002\b&2\u0006\u0010Q\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\bR\u0010SJ>\u0010T\u001a\u00020\u0012*\u00020$2\u0006\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u00020U2\u0006\u0010E\u001a\u00020)2\u0006\u0010V\u001a\u00020L2\u0006\u0010W\u001a\u00020LH\u0002ø\u0001\u0000¢\u0006\u0004\bX\u0010YR\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\u00020\r*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Z"}, d2 = {"Landroidx/compose/material3/SliderDefaults;", "", "()V", "TickSize", "Landroidx/compose/ui/unit/Dp;", "getTickSize-D9Ej5fM", "()F", "F", "TrackStopIndicatorSize", "getTrackStopIndicatorSize-D9Ej5fM", "trackPath", "Landroidx/compose/ui/graphics/Path;", "defaultSliderColors", "Landroidx/compose/material3/SliderColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultSliderColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SliderColors;", "Thumb", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "modifier", "Landroidx/compose/ui/Modifier;", "colors", "enabled", "", "thumbSize", "Landroidx/compose/ui/unit/DpSize;", "Thumb-9LiSoMs", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZJLandroidx/compose/runtime/Composer;II)V", "Track", "rangeSliderState", "Landroidx/compose/material3/RangeSliderState;", "(Landroidx/compose/material3/RangeSliderState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "drawStopIndicator", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ExtensionFunctionType;", "drawTick", "Lkotlin/Function3;", "Landroidx/compose/ui/graphics/Color;", "thumbTrackGapSize", "trackInsideCornerSize", "Track-4EFweAY", "(Landroidx/compose/material3/RangeSliderState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SliderColors;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/Composer;II)V", "sliderPositions", "Landroidx/compose/material3/SliderPositions;", "(Landroidx/compose/material3/SliderPositions;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "sliderState", "Landroidx/compose/material3/SliderState;", "(Landroidx/compose/material3/SliderState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/material3/SliderState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SliderColors;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SliderColors;", "thumbColor", "activeTrackColor", "activeTickColor", "inactiveTrackColor", "inactiveTickColor", "disabledThumbColor", "disabledActiveTrackColor", "disabledActiveTickColor", "disabledInactiveTrackColor", "disabledInactiveTickColor", "colors-q0g_0yA", "(JJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SliderColors;", "drawScope", "offset", "size", "color", "drawStopIndicator-x3O1jOs", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFJ)V", "drawTrack", "tickFractions", "", "activeRangeStart", "", "activeRangeEnd", "height", "startThumbWidth", "endThumbWidth", "isRangeSlider", "drawTrack-ngJ0SCU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;[FFFJJJJFFFFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Z)V", "drawTrackPath", "Landroidx/compose/ui/geometry/Size;", "startCornerRadius", "endCornerRadius", "drawTrackPath-Cx2C_VA", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJFF)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SliderDefaults {
    public static final int $stable = 0;
    public static final SliderDefaults INSTANCE = new SliderDefaults();
    private static final float TrackStopIndicatorSize = SliderTokens.INSTANCE.m3498getStopIndicatorSizeD9Ej5fM();
    private static final float TickSize = SliderTokens.INSTANCE.m3498getStopIndicatorSizeD9Ej5fM();
    private static final Path trackPath = AndroidPath_androidKt.Path();

    private SliderDefaults() {
    }

    public final SliderColors colors(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 1376295968, "C(colors)845@36907L11:Slider.kt#uh7d8r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1376295968, $changed, -1, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:845)");
        }
        SliderColors defaultSliderColors$material3_release = getDefaultSliderColors$material3_release(MaterialTheme.INSTANCE.getColorScheme($composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return defaultSliderColors$material3_release;
    }

    /* JADX INFO: renamed from: colors-q0g_0yA, reason: not valid java name */
    public final SliderColors m2495colorsq0g_0yA(long thumbColor, long activeTrackColor, long activeTickColor, long inactiveTrackColor, long inactiveTickColor, long disabledThumbColor, long disabledActiveTrackColor, long disabledActiveTickColor, long disabledInactiveTrackColor, long disabledInactiveTickColor, Composer $composer, int $changed, int $changed1, int i) {
        ComposerKt.sourceInformationMarkerStart($composer, 885588574, "C(colors)P(9:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.graphics.Color,8:c#ui.graphics.Color,7:c#ui.graphics.Color,6:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.Color,5:c#ui.graphics.Color,4:c#ui.graphics.Color)887@39230L11:Slider.kt#uh7d8r");
        long thumbColor2 = (i & 1) != 0 ? Color.INSTANCE.m4195getUnspecified0d7_KjU() : thumbColor;
        long activeTrackColor2 = (i & 2) != 0 ? Color.INSTANCE.m4195getUnspecified0d7_KjU() : activeTrackColor;
        long activeTickColor2 = (i & 4) != 0 ? Color.INSTANCE.m4195getUnspecified0d7_KjU() : activeTickColor;
        long inactiveTrackColor2 = (i & 8) != 0 ? Color.INSTANCE.m4195getUnspecified0d7_KjU() : inactiveTrackColor;
        long inactiveTickColor2 = (i & 16) != 0 ? Color.INSTANCE.m4195getUnspecified0d7_KjU() : inactiveTickColor;
        long disabledThumbColor2 = (i & 32) != 0 ? Color.INSTANCE.m4195getUnspecified0d7_KjU() : disabledThumbColor;
        long disabledActiveTrackColor2 = (i & 64) != 0 ? Color.INSTANCE.m4195getUnspecified0d7_KjU() : disabledActiveTrackColor;
        long disabledActiveTickColor2 = (i & 128) != 0 ? Color.INSTANCE.m4195getUnspecified0d7_KjU() : disabledActiveTickColor;
        long disabledInactiveTrackColor2 = (i & 256) != 0 ? Color.INSTANCE.m4195getUnspecified0d7_KjU() : disabledInactiveTrackColor;
        long disabledInactiveTickColor2 = (i & 512) != 0 ? Color.INSTANCE.m4195getUnspecified0d7_KjU() : disabledInactiveTickColor;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(885588574, $changed, $changed1, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:887)");
        }
        SliderColors sliderColorsM2473copyK518z4 = getDefaultSliderColors$material3_release(MaterialTheme.INSTANCE.getColorScheme($composer, 6)).m2473copyK518z4(thumbColor2, activeTrackColor2, activeTickColor2, inactiveTrackColor2, inactiveTickColor2, disabledThumbColor2, disabledActiveTrackColor2, disabledActiveTickColor2, disabledInactiveTrackColor2, disabledInactiveTickColor2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return sliderColorsM2473copyK518z4;
    }

    public final SliderColors getDefaultSliderColors$material3_release(ColorScheme $this$defaultSliderColors) {
        SliderColors it = $this$defaultSliderColors.getDefaultSliderColorsCached();
        if (it == null) {
            long jFromToken = ColorSchemeKt.fromToken($this$defaultSliderColors, SliderTokens.INSTANCE.getHandleColor());
            long jFromToken2 = ColorSchemeKt.fromToken($this$defaultSliderColors, SliderTokens.INSTANCE.getActiveTrackColor());
            long jFromToken3 = ColorSchemeKt.fromToken($this$defaultSliderColors, SliderTokens.INSTANCE.getInactiveTrackColor());
            long jFromToken4 = ColorSchemeKt.fromToken($this$defaultSliderColors, SliderTokens.INSTANCE.getInactiveTrackColor());
            long jFromToken5 = ColorSchemeKt.fromToken($this$defaultSliderColors, SliderTokens.INSTANCE.getActiveTrackColor());
            long jFromToken6 = ColorSchemeKt.fromToken($this$defaultSliderColors, SliderTokens.INSTANCE.getDisabledHandleColor());
            long jM4204compositeOverOWjLjI = ColorKt.m4204compositeOverOWjLjI(Color.m4157copywmQWz5c(jFromToken6, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jFromToken6) : SliderTokens.INSTANCE.getDisabledHandleOpacity(), (14 & 2) != 0 ? Color.m4165getRedimpl(jFromToken6) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jFromToken6) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jFromToken6) : 0.0f), $this$defaultSliderColors.getSurface());
            long jFromToken7 = ColorSchemeKt.fromToken($this$defaultSliderColors, SliderTokens.INSTANCE.getDisabledActiveTrackColor());
            long jM4157copywmQWz5c = Color.m4157copywmQWz5c(jFromToken7, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jFromToken7) : SliderTokens.INSTANCE.getDisabledActiveTrackOpacity(), (14 & 2) != 0 ? Color.m4165getRedimpl(jFromToken7) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jFromToken7) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jFromToken7) : 0.0f);
            long jFromToken8 = ColorSchemeKt.fromToken($this$defaultSliderColors, SliderTokens.INSTANCE.getDisabledInactiveTrackColor());
            long jM4157copywmQWz5c2 = Color.m4157copywmQWz5c(jFromToken8, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jFromToken8) : SliderTokens.INSTANCE.getDisabledInactiveTrackOpacity(), (14 & 2) != 0 ? Color.m4165getRedimpl(jFromToken8) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jFromToken8) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jFromToken8) : 0.0f);
            long jFromToken9 = ColorSchemeKt.fromToken($this$defaultSliderColors, SliderTokens.INSTANCE.getDisabledInactiveTrackColor());
            long jM4157copywmQWz5c3 = Color.m4157copywmQWz5c(jFromToken9, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jFromToken9) : SliderTokens.INSTANCE.getDisabledInactiveTrackOpacity(), (14 & 2) != 0 ? Color.m4165getRedimpl(jFromToken9) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jFromToken9) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jFromToken9) : 0.0f);
            long jFromToken10 = ColorSchemeKt.fromToken($this$defaultSliderColors, SliderTokens.INSTANCE.getDisabledActiveTrackColor());
            SliderColors it2 = new SliderColors(jFromToken, jFromToken2, jFromToken3, jFromToken4, jFromToken5, jM4204compositeOverOWjLjI, jM4157copywmQWz5c, jM4157copywmQWz5c2, jM4157copywmQWz5c3, Color.m4157copywmQWz5c(jFromToken10, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jFromToken10) : SliderTokens.INSTANCE.getDisabledActiveTrackOpacity(), (14 & 2) != 0 ? Color.m4165getRedimpl(jFromToken10) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jFromToken10) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jFromToken10) : 0.0f), null);
            $this$defaultSliderColors.setDefaultSliderColorsCached$material3_release(it2);
            return it2;
        }
        return it;
    }

    /* JADX INFO: renamed from: Thumb-9LiSoMs, reason: not valid java name */
    public final void m2492Thumb9LiSoMs(final MutableInteractionSource interactionSource, Modifier modifier, SliderColors colors, boolean enabled, long thumbSize, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        SliderColors colors2;
        boolean enabled2;
        long j;
        long thumbSize2;
        Object value$iv;
        SliderDefaults$Thumb$1$1 value$iv2;
        long size;
        final Modifier modifier3;
        final long thumbSize3;
        final SliderColors colors3;
        final boolean enabled3;
        Composer $composer2 = $composer.startRestartGroup(-290277409);
        ComposerKt.sourceInformation($composer2, "C(Thumb)P(2,3!,4:c#ui.unit.DpSize)947@42562L8,951@42678L46,952@42767L658,952@42733L692,975@43824L5,971@43620L220:Slider.kt#uh7d8r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(interactionSource) ? 4 : 2;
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
        if (($changed & 384) == 0) {
            if ((i & 4) == 0) {
                colors2 = colors;
                int i3 = $composer2.changed(colors2) ? 256 : 128;
                $dirty |= i3;
            } else {
                colors2 = colors;
            }
            $dirty |= i3;
        } else {
            colors2 = colors;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            enabled2 = enabled;
        } else if (($changed & 3072) == 0) {
            enabled2 = enabled;
            $dirty |= $composer2.changed(enabled2) ? 2048 : 1024;
        } else {
            enabled2 = enabled;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= 24576;
            j = thumbSize;
        } else if (($changed & 24576) == 0) {
            j = thumbSize;
            $dirty |= $composer2.changed(j) ? 16384 : 8192;
        } else {
            j = thumbSize;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer2.changed(this) ? 131072 : 65536;
        }
        if (($dirty & 74899) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            thumbSize3 = j;
            colors3 = colors2;
            enabled3 = enabled2;
        } else {
            $composer2.startDefaults();
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                if (i2 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i & 4) != 0) {
                    SliderColors colors4 = colors($composer2, ($dirty >> 15) & 14);
                    $dirty &= -897;
                    colors2 = colors4;
                }
                if (i4 != 0) {
                    enabled2 = true;
                }
                thumbSize2 = i5 != 0 ? SliderKt.ThumbSize : j;
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 4) != 0) {
                    $dirty &= -897;
                }
                thumbSize2 = j;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-290277409, $dirty, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:950)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, -1068636116, "CC(remember):Slider.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateListOf();
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            SnapshotStateList interactions = (SnapshotStateList) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, -1068632656, "CC(remember):Slider.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new SliderDefaults$Thumb$1$1(interactionSource, interactions, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.LaunchedEffect(interactionSource, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv2, $composer2, $dirty & 14);
            if (interactions.isEmpty()) {
                size = thumbSize2;
            } else {
                float arg0$iv = DpSize.m6720getWidthD9Ej5fM(thumbSize2);
                size = DpSize.m6713copyDwJknco$default(thumbSize2, Dp.m6622constructorimpl(arg0$iv / 2), 0.0f, 2, null);
            }
            SpacerKt.Spacer(BackgroundKt.m224backgroundbw27NRU(HoverableKt.hoverable$default(SizeKt.m716size6HolHcs(modifier2, size), interactionSource, false, 2, null), colors2.m2484thumbColorvNxB06k$material3_release(enabled2), ShapesKt.getValue(SliderTokens.INSTANCE.getHandleShape(), $composer2, 6)), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
            thumbSize3 = thumbSize2;
            colors3 = colors2;
            enabled3 = enabled2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i6) {
                    this.$tmp2_rcvr.m2492Thumb9LiSoMs(interactionSource, modifier3, colors3, enabled3, thumbSize3, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    @Deprecated(message = "Use version that supports slider state")
    public final void Track(final SliderPositions sliderPositions, Modifier modifier, SliderColors colors, boolean enabled, Composer $composer, final int $changed, final int i) {
        final SliderPositions sliderPositions2;
        Modifier modifier2;
        SliderColors sliderColors;
        boolean z;
        Modifier.Companion modifier3;
        SliderColors colors2;
        boolean enabled2;
        Object value$iv;
        final SliderColors colors3;
        final boolean enabled3;
        final Modifier modifier4;
        Composer $composer2 = $composer.startRestartGroup(-1546713545);
        ComposerKt.sourceInformation($composer2, "C(Track)P(3,2)997@44755L8,1004@45160L1834,1004@45108L1886:Slider.kt#uh7d8r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
            sliderPositions2 = sliderPositions;
        } else if (($changed & 6) == 0) {
            sliderPositions2 = sliderPositions;
            $dirty |= $composer2.changed(sliderPositions2) ? 4 : 2;
        } else {
            sliderPositions2 = sliderPositions;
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
        if (($changed & 384) == 0) {
            if ((i & 4) == 0) {
                sliderColors = colors;
                int i3 = $composer2.changed(sliderColors) ? 256 : 128;
                $dirty |= i3;
            } else {
                sliderColors = colors;
            }
            $dirty |= i3;
        } else {
            sliderColors = colors;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            z = enabled;
        } else if (($changed & 3072) == 0) {
            z = enabled;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = enabled;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(this) ? 16384 : 8192;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier4 = modifier2;
            colors3 = sliderColors;
            enabled3 = z;
        } else {
            $composer2.startDefaults();
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i & 4) != 0) {
                    colors2 = colors($composer2, ($dirty >> 12) & 14);
                    $dirty &= -897;
                } else {
                    colors2 = sliderColors;
                }
                enabled2 = i4 != 0 ? true : z;
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 4) != 0) {
                    $dirty &= -897;
                }
                modifier3 = modifier2;
                colors2 = sliderColors;
                enabled2 = z;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1546713545, $dirty, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:999)");
            }
            final long inactiveTrackColor = colors2.m2486trackColorWaAFU9c$material3_release(enabled2, false);
            final long activeTrackColor = colors2.m2486trackColorWaAFU9c$material3_release(enabled2, true);
            int $dirty2 = $dirty;
            final long inactiveTickColor = colors2.m2485tickColorWaAFU9c$material3_release(enabled2, false);
            final long activeTickColor = colors2.m2485tickColorWaAFU9c$material3_release(enabled2, true);
            Modifier modifierM701height3ABfNKs = SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), SliderKt.getTrackHeight());
            ComposerKt.sourceInformationMarkerStart($composer2, -801023075, "CC(remember):Slider.kt#9igjgp");
            Modifier modifier5 = modifier3;
            boolean invalid$iv = $composer2.changed(inactiveTrackColor) | (($dirty2 & 14) == 4) | $composer2.changed(activeTrackColor) | $composer2.changed(inactiveTickColor) | $composer2.changed(activeTickColor);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                        invoke2(drawScope);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(DrawScope $this$Canvas) {
                        Object answer$iv$iv$iv;
                        boolean isRtl = $this$Canvas.getLayoutDirection() == LayoutDirection.Rtl;
                        long sliderLeft = OffsetKt.Offset(0.0f, Offset.m3919getYimpl($this$Canvas.mo4708getCenterF1C5BW0()));
                        long sliderRight = OffsetKt.Offset(Size.m3987getWidthimpl($this$Canvas.mo4709getSizeNHjbRc()), Offset.m3919getYimpl($this$Canvas.mo4708getCenterF1C5BW0()));
                        long sliderStart = isRtl ? sliderRight : sliderLeft;
                        long sliderEnd = isRtl ? sliderLeft : sliderRight;
                        float tickSize = $this$Canvas.mo362toPx0680j_4(SliderDefaults.INSTANCE.m2496getTickSizeD9Ej5fM());
                        float trackStrokeWidth = $this$Canvas.mo362toPx0680j_4(SliderKt.getTrackHeight());
                        DrawScope.m4695drawLineNGM6Ib0$default($this$Canvas, inactiveTrackColor, sliderStart, sliderEnd, trackStrokeWidth, StrokeCap.INSTANCE.m4512getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                        long sliderValueEnd = OffsetKt.Offset(Offset.m3918getXimpl(sliderStart) + ((Offset.m3918getXimpl(sliderEnd) - Offset.m3918getXimpl(sliderStart)) * sliderPositions2.getActiveRange().getEndInclusive().floatValue()), Offset.m3919getYimpl($this$Canvas.mo4708getCenterF1C5BW0()));
                        long sliderValueStart = OffsetKt.Offset(Offset.m3918getXimpl(sliderStart) + ((Offset.m3918getXimpl(sliderEnd) - Offset.m3918getXimpl(sliderStart)) * sliderPositions2.getActiveRange().getStart().floatValue()), Offset.m3919getYimpl($this$Canvas.mo4708getCenterF1C5BW0()));
                        long sliderStart2 = sliderStart;
                        long sliderEnd2 = sliderEnd;
                        DrawScope.m4695drawLineNGM6Ib0$default($this$Canvas, activeTrackColor, sliderValueStart, sliderValueEnd, trackStrokeWidth, StrokeCap.INSTANCE.m4512getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                        float[] $this$groupBy$iv = sliderPositions2.getTickFractions();
                        SliderPositions sliderPositions3 = sliderPositions2;
                        Map destination$iv$iv = new LinkedHashMap();
                        int length = $this$groupBy$iv.length;
                        for (int i5 = 0; i5 < length; i5++) {
                            float element$iv$iv = $this$groupBy$iv[i5];
                            Boolean boolValueOf = Boolean.valueOf(element$iv$iv > sliderPositions3.getActiveRange().getEndInclusive().floatValue() || element$iv$iv < sliderPositions3.getActiveRange().getStart().floatValue());
                            Object value$iv$iv$iv = destination$iv$iv.get(boolValueOf);
                            if (value$iv$iv$iv == null) {
                                answer$iv$iv$iv = new ArrayList();
                                destination$iv$iv.put(boolValueOf, answer$iv$iv$iv);
                            } else {
                                answer$iv$iv$iv = value$iv$iv$iv;
                            }
                            List list$iv$iv = (List) answer$iv$iv$iv;
                            list$iv$iv.add(Float.valueOf(element$iv$iv));
                        }
                        long j = inactiveTickColor;
                        long j2 = activeTickColor;
                        for (Map.Entry element$iv : destination$iv$iv.entrySet()) {
                            boolean outsideFraction = ((Boolean) element$iv.getKey()).booleanValue();
                            List list = (List) element$iv.getValue();
                            ArrayList target$iv = new ArrayList(list.size());
                            List $this$fastForEach$iv$iv = list;
                            int $i$f$fastForEach = 0;
                            int index$iv$iv = 0;
                            int size = $this$fastForEach$iv$iv.size();
                            while (index$iv$iv < size) {
                                Object item$iv$iv = $this$fastForEach$iv$iv.get(index$iv$iv);
                                long j3 = j;
                                float it = ((Number) item$iv$iv).floatValue();
                                List $this$fastForEach$iv$iv2 = $this$fastForEach$iv$iv;
                                long sliderStart3 = sliderStart2;
                                int index$iv$iv2 = index$iv$iv;
                                long sliderEnd3 = sliderEnd2;
                                target$iv.add(Offset.m3907boximpl(OffsetKt.Offset(Offset.m3918getXimpl(OffsetKt.m3941lerpWko1d7g(sliderStart3, sliderEnd3, it)), Offset.m3919getYimpl($this$Canvas.mo4708getCenterF1C5BW0()))));
                                sliderEnd2 = sliderEnd3;
                                size = size;
                                j = j3;
                                index$iv$iv = index$iv$iv2 + 1;
                                sliderStart2 = sliderStart3;
                                $this$fastForEach$iv$iv = $this$fastForEach$iv$iv2;
                                $i$f$fastForEach = $i$f$fastForEach;
                            }
                            long j4 = j;
                            long j5 = j2;
                            sliderStart2 = sliderStart2;
                            sliderEnd2 = sliderEnd2;
                            DrawScope.m4700drawPointsF8ZwMP8$default($this$Canvas, target$iv, PointMode.INSTANCE.m4464getPointsr_lszbg(), outsideFraction ? j4 : j5, tickSize, StrokeCap.INSTANCE.m4512getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            j2 = j5;
                            j = j4;
                        }
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            CanvasKt.Canvas(modifierM701height3ABfNKs, (Function1) value$iv, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            colors3 = colors2;
            enabled3 = enabled2;
            modifier4 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i5) {
                    SliderDefaults.this.Track(sliderPositions, modifier4, colors3, enabled3, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the overload that takes `drawStopIndicator`, `drawTick`, `thumbTrackGapSize` and `trackInsideCornerSize`, see `LegacySliderSample` on how to restore the previous behavior", replaceWith = @ReplaceWith(expression = "Track(sliderState, modifier, enabled, colors, drawStopIndicator, drawTick, thumbTrackGapSize, trackInsideCornerSize)", imports = {}))
    public final /* synthetic */ void Track(final SliderState sliderState, Modifier modifier, SliderColors colors, boolean enabled, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        SliderColors sliderColors;
        boolean z;
        SliderColors colors2;
        int $dirty;
        Modifier modifier3;
        final SliderColors colors3;
        boolean enabled2;
        final boolean enabled3;
        final Modifier modifier4;
        Composer $composer2 = $composer.startRestartGroup(593554206);
        ComposerKt.sourceInformation($composer2, "C(Track)P(3,2)1079@48295L8,1082@48353L213:Slider.kt#uh7d8r");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(sliderState) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty2 |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if (($changed & 384) == 0) {
            if ((i & 4) == 0) {
                sliderColors = colors;
                int i3 = $composer2.changed(sliderColors) ? 256 : 128;
                $dirty2 |= i3;
            } else {
                sliderColors = colors;
            }
            $dirty2 |= i3;
        } else {
            sliderColors = colors;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty2 |= 3072;
            z = enabled;
        } else if (($changed & 3072) == 0) {
            z = enabled;
            $dirty2 |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = enabled;
        }
        if ((i & 16) != 0) {
            $dirty2 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty2 |= $composer2.changed(this) ? 16384 : 8192;
        }
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier4 = modifier2;
            colors3 = sliderColors;
            enabled3 = z;
        } else {
            $composer2.startDefaults();
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                Modifier.Companion modifier5 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i & 4) != 0) {
                    colors2 = colors($composer2, ($dirty2 >> 12) & 14);
                    $dirty2 &= -897;
                } else {
                    colors2 = sliderColors;
                }
                if (i4 != 0) {
                    $dirty = $dirty2;
                    modifier3 = modifier5;
                    colors3 = colors2;
                    enabled2 = true;
                } else {
                    $dirty = $dirty2;
                    modifier3 = modifier5;
                    colors3 = colors2;
                    enabled2 = z;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 4) != 0) {
                    $dirty2 &= -897;
                }
                $dirty = $dirty2;
                modifier3 = modifier2;
                colors3 = sliderColors;
                enabled2 = z;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(593554206, $dirty, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1081)");
            }
            m2494Track4EFweAY(sliderState, modifier3, enabled2, colors3, (Function2<? super DrawScope, ? super Offset, Unit>) null, (Function3<? super DrawScope, ? super Offset, ? super Color, Unit>) null, SliderKt.ThumbTrackGapSize, SliderKt.TrackInsideCornerSize, $composer2, ($dirty & 14) | 14155776 | ($dirty & 112) | (($dirty >> 3) & 896) | (($dirty << 3) & 7168) | (234881024 & ($dirty << 12)), 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            enabled3 = enabled2;
            modifier4 = modifier3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i5) {
                    SliderDefaults.this.Track(sliderState, modifier4, colors3, enabled3, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0143  */
    /* JADX WARN: Code duplicated, block: B:117:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x016c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0173  */
    /* JADX WARN: Code duplicated, block: B:123:0x0179  */
    /* JADX WARN: Code duplicated, block: B:126:0x0188  */
    /* JADX WARN: Code duplicated, block: B:128:0x0198  */
    /* JADX WARN: Code duplicated, block: B:130:0x019e  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:137:0x01af  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:153:0x0200  */
    /* JADX WARN: Code duplicated, block: B:156:0x020e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0260  */
    /* JADX WARN: Code duplicated, block: B:160:0x0263  */
    /* JADX WARN: Code duplicated, block: B:163:0x0298  */
    /* JADX WARN: Code duplicated, block: B:164:0x029a  */
    /* JADX WARN: Code duplicated, block: B:167:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:168:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:171:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:174:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:175:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:178:0x02cd A[PHI: r16
  0x02cd: PHI (r16v6 kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit>) = 
  (r16v2 kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit>)
  (r16v7 kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit>)
 binds: [B:177:0x02cb, B:174:0x02c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:179:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:182:0x02db  */
    /* JADX WARN: Code duplicated, block: B:183:0x02de  */
    /* JADX WARN: Code duplicated, block: B:186:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:189:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:190:0x0315  */
    /* JADX WARN: Code duplicated, block: B:194:0x0353  */
    /* JADX WARN: Code duplicated, block: B:198:0x0366  */
    /* JADX WARN: Code duplicated, block: B:199:0x037a  */
    /* JADX INFO: renamed from: Track-4EFweAY, reason: not valid java name */
    public final void m2494Track4EFweAY(final SliderState sliderState, Modifier modifier, boolean enabled, SliderColors colors, Function2<? super DrawScope, ? super Offset, Unit> function2, Function3<? super DrawScope, ? super Offset, ? super Color, Unit> function3, float thumbTrackGapSize, float trackInsideCornerSize, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final boolean enabled2;
        final SliderColors colors2;
        Function2<? super DrawScope, ? super Offset, Unit> function4;
        final Function3<? super DrawScope, ? super Offset, ? super Color, Unit> function5;
        float thumbTrackGapSize2;
        float trackInsideCornerSize2;
        int i2;
        float thumbTrackGapSize3;
        SliderColors colors3;
        Modifier modifier3;
        boolean enabled3;
        boolean z;
        boolean invalid$iv;
        Object value$iv;
        float thumbTrackGapSize4;
        float trackInsideCornerSize3;
        Function2<? super DrawScope, ? super Offset, Unit> function6;
        Object objConsume;
        float f;
        boolean z2;
        boolean z3;
        Function2<? super DrawScope, ? super Offset, Unit> function7;
        Function2<? super DrawScope, ? super Offset, Unit> function8;
        boolean z4;
        boolean z5;
        boolean invalid$iv2;
        Object it$iv;
        Composer $this$cache$iv;
        final float thumbTrackGapSize5;
        final Function2<? super DrawScope, ? super Offset, Unit> function9;
        final float trackInsideCornerSize4;
        Object value$iv2;
        Composer $composer2;
        final float thumbTrackGapSize6;
        final boolean enabled4;
        final SliderColors colors4;
        final Modifier modifier4;
        final float trackInsideCornerSize5;
        final Function2<? super DrawScope, ? super Offset, Unit> function10;
        final Function3<? super DrawScope, ? super Offset, ? super Color, Unit> function11;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer $composer3 = $composer.startRestartGroup(49984771);
        ComposerKt.sourceInformation($composer3, "C(Track)P(5,4,3!3,6:c#ui.unit.Dp,7:c#ui.unit.Dp)1114@49756L8,1115@49825L232,1137@50806L7,1138@50862L595,1133@50659L798:Slider.kt#uh7d8r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(sliderState) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            enabled2 = enabled;
        } else if (($changed & 384) == 0) {
            enabled2 = enabled;
            $dirty |= $composer3.changed(enabled2) ? 256 : 128;
        } else {
            enabled2 = enabled;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                colors2 = colors;
                int i5 = $composer3.changed(colors2) ? 2048 : 1024;
                $dirty |= i5;
            } else {
                colors2 = colors;
            }
            $dirty |= i5;
        } else {
            colors2 = colors;
        }
        if (($changed & 24576) == 0) {
            if ((i & 16) == 0) {
                function4 = function2;
                int i6 = $composer3.changedInstance(function4) ? 16384 : 8192;
                $dirty |= i6;
            } else {
                function4 = function2;
            }
            $dirty |= i6;
        } else {
            function4 = function2;
        }
        int i7 = i & 32;
        if (i7 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function5 = function3;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            function5 = function3;
            $dirty |= $composer3.changedInstance(function5) ? 131072 : 65536;
        } else {
            function5 = function3;
        }
        int i8 = i & 64;
        if (i8 != 0) {
            $dirty |= 1572864;
            thumbTrackGapSize2 = thumbTrackGapSize;
        } else if (($changed & 1572864) == 0) {
            thumbTrackGapSize2 = thumbTrackGapSize;
            $dirty |= $composer3.changed(thumbTrackGapSize2) ? 1048576 : 524288;
        } else {
            thumbTrackGapSize2 = thumbTrackGapSize;
        }
        int i9 = i & 128;
        if (i9 != 0) {
            $dirty |= 12582912;
            trackInsideCornerSize2 = trackInsideCornerSize;
        } else if (($changed & 12582912) == 0) {
            trackInsideCornerSize2 = trackInsideCornerSize;
            $dirty |= $composer3.changed(trackInsideCornerSize2) ? 8388608 : 4194304;
        } else {
            trackInsideCornerSize2 = trackInsideCornerSize;
        }
        if ((i & 256) == 0) {
            if (($changed & 100663296) == 0) {
                i2 = $composer3.changed(this) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if ((38347923 & $dirty) == 38347922 || !$composer3.getSkipping()) {
                $composer3.startDefaults();
                if (($changed & 1) != 0 || $composer3.getDefaultsInvalid()) {
                    if (i3 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        enabled2 = true;
                    }
                    if ((i & 8) != 0) {
                        SliderColors colors5 = colors($composer3, ($dirty >> 24) & 14);
                        $dirty &= -7169;
                        colors2 = colors5;
                    }
                    if ((i & 16) != 0) {
                        ComposerKt.sourceInformationMarkerStart($composer3, -800875397, "CC(remember):Slider.kt#9igjgp");
                        boolean z6 = ((($dirty & 7168) ^ 3072) <= 2048 && $composer3.changed(colors2)) || ($dirty & 3072) == 2048;
                        if (($dirty & 896) == 256) {
                            z = true;
                        } else {
                            z = false;
                        }
                        invalid$iv = z6 | z;
                        Object it$iv2 = $composer3.rememberedValue();
                        if (!invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv = (Function2) new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset) {
                                    m2499invokeUv8p0NA(drawScope, offset.getPackedValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                                public final void m2499invokeUv8p0NA(DrawScope $this$null, long it) {
                                    SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, it, SliderDefaults.INSTANCE.m2497getTrackStopIndicatorSizeD9Ej5fM(), colors2.m2486trackColorWaAFU9c$material3_release(enabled2, true));
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv2;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $dirty &= -57345;
                        function4 = (Function2) value$iv;
                    }
                    if (i7 != 0) {
                        function5 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.5
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset, Color color) {
                                m2500invokewPWG1Vc(drawScope, offset.getPackedValue(), color.m4169unboximpl());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke-wPWG1Vc, reason: not valid java name */
                            public final void m2500invokewPWG1Vc(DrawScope $this$null, long offset, long color) {
                                SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, offset, SliderDefaults.INSTANCE.m2496getTickSizeD9Ej5fM(), color);
                            }
                        };
                    }
                    if (i8 != 0) {
                        thumbTrackGapSize2 = SliderKt.ThumbTrackGapSize;
                    }
                    if (i9 != 0) {
                        SliderColors sliderColors = colors2;
                        thumbTrackGapSize3 = thumbTrackGapSize2;
                        colors3 = sliderColors;
                        trackInsideCornerSize2 = SliderKt.TrackInsideCornerSize;
                        modifier3 = modifier2;
                        enabled3 = enabled2;
                    } else {
                        SliderColors sliderColors2 = colors2;
                        thumbTrackGapSize3 = thumbTrackGapSize2;
                        colors3 = sliderColors2;
                        modifier3 = modifier2;
                        enabled3 = enabled2;
                    }
                } else {
                    $composer3.skipToGroupEnd();
                    if ((i & 8) != 0) {
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        SliderColors sliderColors3 = colors2;
                        thumbTrackGapSize3 = thumbTrackGapSize2;
                        colors3 = sliderColors3;
                        $dirty = (-57345) & $dirty;
                        modifier3 = modifier2;
                        enabled3 = enabled2;
                    } else {
                        SliderColors sliderColors4 = colors2;
                        thumbTrackGapSize3 = thumbTrackGapSize2;
                        colors3 = sliderColors4;
                        modifier3 = modifier2;
                        enabled3 = enabled2;
                    }
                }
                $composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(49984771, $dirty, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
                }
                final long inactiveTrackColor = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, false);
                thumbTrackGapSize4 = thumbTrackGapSize3;
                final long activeTrackColor = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, true);
                trackInsideCornerSize3 = trackInsideCornerSize2;
                function6 = function4;
                final long inactiveTickColor = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, false);
                final long activeTickColor = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, true);
                Modifier modifierM701height3ABfNKs = SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), SliderKt.getTrackHeight());
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                Modifier modifier5 = modifier3;
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                objConsume = $composer3.consume(localLayoutDirection);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (objConsume == LayoutDirection.Rtl) {
                    f = 180.0f;
                } else {
                    f = 0.0f;
                }
                Modifier modifierRotate = RotateKt.rotate(modifierM701height3ABfNKs, f);
                ComposerKt.sourceInformationMarkerStart($composer3, -800841850, "CC(remember):Slider.kt#9igjgp");
                boolean zChangedInstance = $composer3.changedInstance(sliderState) | $composer3.changed(inactiveTrackColor) | $composer3.changed(activeTrackColor) | $composer3.changed(inactiveTickColor) | $composer3.changed(activeTickColor);
                if (($dirty & 3670016) == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z7 = zChangedInstance | z2;
                if ((29360128 & $dirty) == 8388608) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z8 = z7 | z3;
                if (((57344 & $dirty) ^ 24576) > 16384) {
                    function7 = function6;
                    if ($composer3.changed(function7)) {
                        function8 = function7;
                    }
                    z4 = true;
                    boolean z9 = z8 | z4;
                    if ((458752 & $dirty) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    invalid$iv2 = z9 | z5;
                    it$iv = $composer3.rememberedValue();
                    if (invalid$iv2) {
                        $this$cache$iv = $composer3;
                    } else {
                        $this$cache$iv = $composer3;
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = it$iv;
                            thumbTrackGapSize5 = thumbTrackGapSize4;
                            function9 = function8;
                            trackInsideCornerSize4 = trackInsideCornerSize3;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer2 = $composer3;
                        CanvasKt.Canvas(modifierRotate, (Function1) value$iv2, $composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        thumbTrackGapSize6 = thumbTrackGapSize5;
                        enabled4 = enabled3;
                        colors4 = colors3;
                        modifier4 = modifier5;
                        trackInsideCornerSize5 = trackInsideCornerSize4;
                        function10 = function9;
                        function11 = function5;
                    }
                    thumbTrackGapSize5 = thumbTrackGapSize4;
                    function9 = function8;
                    trackInsideCornerSize4 = trackInsideCornerSize3;
                    value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                            invoke2(drawScope);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(DrawScope $this$Canvas) {
                            SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), inactiveTrackColor, activeTrackColor, inactiveTickColor, activeTickColor, $this$Canvas.mo358toDpu2uoSUM(sliderState.getTrackHeight$material3_release()), $this$Canvas.mo359toDpu2uoSUM(0), $this$Canvas.mo358toDpu2uoSUM(sliderState.getThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, false);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2 = $composer3;
                    CanvasKt.Canvas(modifierRotate, (Function1) value$iv2, $composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    thumbTrackGapSize6 = thumbTrackGapSize5;
                    enabled4 = enabled3;
                    colors4 = colors3;
                    modifier4 = modifier5;
                    trackInsideCornerSize5 = trackInsideCornerSize4;
                    function10 = function9;
                    function11 = function5;
                } else {
                    function7 = function6;
                }
                function8 = function7;
                if (($dirty & 24576) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z10 = z8 | z4;
                if ((458752 & $dirty) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = z10 | z5;
                it$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                    $this$cache$iv = $composer3;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = it$iv;
                        thumbTrackGapSize5 = thumbTrackGapSize4;
                        function9 = function8;
                        trackInsideCornerSize4 = trackInsideCornerSize3;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2 = $composer3;
                    CanvasKt.Canvas(modifierRotate, (Function1) value$iv2, $composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    thumbTrackGapSize6 = thumbTrackGapSize5;
                    enabled4 = enabled3;
                    colors4 = colors3;
                    modifier4 = modifier5;
                    trackInsideCornerSize5 = trackInsideCornerSize4;
                    function10 = function9;
                    function11 = function5;
                } else {
                    $this$cache$iv = $composer3;
                }
                thumbTrackGapSize5 = thumbTrackGapSize4;
                function9 = function8;
                trackInsideCornerSize4 = trackInsideCornerSize3;
                value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                        invoke2(drawScope);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(DrawScope $this$Canvas) {
                        SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), inactiveTrackColor, activeTrackColor, inactiveTickColor, activeTickColor, $this$Canvas.mo358toDpu2uoSUM(sliderState.getTrackHeight$material3_release()), $this$Canvas.mo359toDpu2uoSUM(0), $this$Canvas.mo358toDpu2uoSUM(sliderState.getThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, false);
                    }
                };
                $this$cache$iv.updateRememberedValue(value$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                CanvasKt.Canvas(modifierRotate, (Function1) value$iv2, $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                thumbTrackGapSize6 = thumbTrackGapSize5;
                enabled4 = enabled3;
                colors4 = colors3;
                modifier4 = modifier5;
                trackInsideCornerSize5 = trackInsideCornerSize4;
                function10 = function9;
                function11 = function5;
            } else {
                $composer3.skipToGroupEnd();
                $composer2 = $composer3;
                modifier4 = modifier2;
                colors4 = colors2;
                thumbTrackGapSize6 = thumbTrackGapSize2;
                enabled4 = enabled2;
                trackInsideCornerSize5 = trackInsideCornerSize2;
                function10 = function4;
                function11 = function5;
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.7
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

                    public final void invoke(Composer composer, int i10) {
                        SliderDefaults.this.m2494Track4EFweAY(sliderState, modifier4, enabled4, colors4, function10, function11, thumbTrackGapSize6, trackInsideCornerSize5, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                    }
                });
            }
        }
        i2 = 100663296;
        $dirty |= i2;
        if ((38347923 & $dirty) == 38347922) {
            $composer3.startDefaults();
            if (($changed & 1) != 0) {
                if (i3 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    enabled2 = true;
                }
                if ((i & 8) != 0) {
                    SliderColors colors6 = colors($composer3, ($dirty >> 24) & 14);
                    $dirty &= -7169;
                    colors2 = colors6;
                }
                if ((i & 16) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer3, -800875397, "CC(remember):Slider.kt#9igjgp");
                    if ((($dirty & 7168) ^ 3072) <= 2048) {
                    }
                    if (($dirty & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv = z6 | z;
                    Object it$iv3 = $composer3.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = (Function2) new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset) {
                            m2499invokeUv8p0NA(drawScope, offset.getPackedValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                        public final void m2499invokeUv8p0NA(DrawScope $this$null, long it) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, it, SliderDefaults.INSTANCE.m2497getTrackStopIndicatorSizeD9Ej5fM(), colors2.m2486trackColorWaAFU9c$material3_release(enabled2, true));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $dirty &= -57345;
                    function4 = (Function2) value$iv;
                }
                if (i7 != 0) {
                    function5 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset, Color color) {
                            m2500invokewPWG1Vc(drawScope, offset.getPackedValue(), color.m4169unboximpl());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-wPWG1Vc, reason: not valid java name */
                        public final void m2500invokewPWG1Vc(DrawScope $this$null, long offset, long color) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, offset, SliderDefaults.INSTANCE.m2496getTickSizeD9Ej5fM(), color);
                        }
                    };
                }
                if (i8 != 0) {
                    thumbTrackGapSize2 = SliderKt.ThumbTrackGapSize;
                }
                if (i9 != 0) {
                    SliderColors sliderColors5 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors5;
                    trackInsideCornerSize2 = SliderKt.TrackInsideCornerSize;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                } else {
                    SliderColors sliderColors6 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors6;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                }
            } else {
                if (i3 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    enabled2 = true;
                }
                if ((i & 8) != 0) {
                    SliderColors colors7 = colors($composer3, ($dirty >> 24) & 14);
                    $dirty &= -7169;
                    colors2 = colors7;
                }
                if ((i & 16) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer3, -800875397, "CC(remember):Slider.kt#9igjgp");
                    if ((($dirty & 7168) ^ 3072) <= 2048) {
                    }
                    if (($dirty & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv = z6 | z;
                    Object it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = (Function2) new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset) {
                            m2499invokeUv8p0NA(drawScope, offset.getPackedValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                        public final void m2499invokeUv8p0NA(DrawScope $this$null, long it) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, it, SliderDefaults.INSTANCE.m2497getTrackStopIndicatorSizeD9Ej5fM(), colors2.m2486trackColorWaAFU9c$material3_release(enabled2, true));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $dirty &= -57345;
                    function4 = (Function2) value$iv;
                }
                if (i7 != 0) {
                    function5 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset, Color color) {
                            m2500invokewPWG1Vc(drawScope, offset.getPackedValue(), color.m4169unboximpl());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-wPWG1Vc, reason: not valid java name */
                        public final void m2500invokewPWG1Vc(DrawScope $this$null, long offset, long color) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, offset, SliderDefaults.INSTANCE.m2496getTickSizeD9Ej5fM(), color);
                        }
                    };
                }
                if (i8 != 0) {
                    thumbTrackGapSize2 = SliderKt.ThumbTrackGapSize;
                }
                if (i9 != 0) {
                    SliderColors sliderColors7 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors7;
                    trackInsideCornerSize2 = SliderKt.TrackInsideCornerSize;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                } else {
                    SliderColors sliderColors8 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors8;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(49984771, $dirty, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
            }
            final long inactiveTrackColor2 = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, false);
            thumbTrackGapSize4 = thumbTrackGapSize3;
            final long activeTrackColor2 = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, true);
            trackInsideCornerSize3 = trackInsideCornerSize2;
            function6 = function4;
            final long inactiveTickColor2 = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, false);
            final long activeTickColor2 = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, true);
            Modifier modifierM701height3ABfNKs2 = SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), SliderKt.getTrackHeight());
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
            Modifier modifier6 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            objConsume = $composer3.consume(localLayoutDirection2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (objConsume == LayoutDirection.Rtl) {
                f = 180.0f;
            } else {
                f = 0.0f;
            }
            Modifier modifierRotate2 = RotateKt.rotate(modifierM701height3ABfNKs2, f);
            ComposerKt.sourceInformationMarkerStart($composer3, -800841850, "CC(remember):Slider.kt#9igjgp");
            boolean zChangedInstance2 = $composer3.changedInstance(sliderState) | $composer3.changed(inactiveTrackColor2) | $composer3.changed(activeTrackColor2) | $composer3.changed(inactiveTickColor2) | $composer3.changed(activeTickColor2);
            if (($dirty & 3670016) == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z11 = zChangedInstance2 | z2;
            if ((29360128 & $dirty) == 8388608) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z12 = z11 | z3;
            if (((57344 & $dirty) ^ 24576) > 16384) {
                function7 = function6;
                if ($composer3.changed(function7)) {
                    function8 = function7;
                }
                z4 = true;
                boolean z13 = z12 | z4;
                if ((458752 & $dirty) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = z13 | z5;
                it$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                    $this$cache$iv = $composer3;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = it$iv;
                        thumbTrackGapSize5 = thumbTrackGapSize4;
                        function9 = function8;
                        trackInsideCornerSize4 = trackInsideCornerSize3;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2 = $composer3;
                    CanvasKt.Canvas(modifierRotate2, (Function1) value$iv2, $composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    thumbTrackGapSize6 = thumbTrackGapSize5;
                    enabled4 = enabled3;
                    colors4 = colors3;
                    modifier4 = modifier6;
                    trackInsideCornerSize5 = trackInsideCornerSize4;
                    function10 = function9;
                    function11 = function5;
                } else {
                    $this$cache$iv = $composer3;
                }
                thumbTrackGapSize5 = thumbTrackGapSize4;
                function9 = function8;
                trackInsideCornerSize4 = trackInsideCornerSize3;
                value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                        invoke2(drawScope);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(DrawScope $this$Canvas) {
                        SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), inactiveTrackColor2, activeTrackColor2, inactiveTickColor2, activeTickColor2, $this$Canvas.mo358toDpu2uoSUM(sliderState.getTrackHeight$material3_release()), $this$Canvas.mo359toDpu2uoSUM(0), $this$Canvas.mo358toDpu2uoSUM(sliderState.getThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, false);
                    }
                };
                $this$cache$iv.updateRememberedValue(value$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                CanvasKt.Canvas(modifierRotate2, (Function1) value$iv2, $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                thumbTrackGapSize6 = thumbTrackGapSize5;
                enabled4 = enabled3;
                colors4 = colors3;
                modifier4 = modifier6;
                trackInsideCornerSize5 = trackInsideCornerSize4;
                function10 = function9;
                function11 = function5;
            } else {
                function7 = function6;
            }
            function8 = function7;
            if (($dirty & 24576) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z14 = z12 | z4;
            if ((458752 & $dirty) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv2 = z14 | z5;
            it$iv = $composer3.rememberedValue();
            if (invalid$iv2) {
                $this$cache$iv = $composer3;
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = it$iv;
                    thumbTrackGapSize5 = thumbTrackGapSize4;
                    function9 = function8;
                    trackInsideCornerSize4 = trackInsideCornerSize3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                CanvasKt.Canvas(modifierRotate2, (Function1) value$iv2, $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                thumbTrackGapSize6 = thumbTrackGapSize5;
                enabled4 = enabled3;
                colors4 = colors3;
                modifier4 = modifier6;
                trackInsideCornerSize5 = trackInsideCornerSize4;
                function10 = function9;
                function11 = function5;
            } else {
                $this$cache$iv = $composer3;
            }
            thumbTrackGapSize5 = thumbTrackGapSize4;
            function9 = function8;
            trackInsideCornerSize4 = trackInsideCornerSize3;
            value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                    invoke2(drawScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DrawScope $this$Canvas) {
                    SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), inactiveTrackColor2, activeTrackColor2, inactiveTickColor2, activeTickColor2, $this$Canvas.mo358toDpu2uoSUM(sliderState.getTrackHeight$material3_release()), $this$Canvas.mo359toDpu2uoSUM(0), $this$Canvas.mo358toDpu2uoSUM(sliderState.getThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, false);
                }
            };
            $this$cache$iv.updateRememberedValue(value$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            CanvasKt.Canvas(modifierRotate2, (Function1) value$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            thumbTrackGapSize6 = thumbTrackGapSize5;
            enabled4 = enabled3;
            colors4 = colors3;
            modifier4 = modifier6;
            trackInsideCornerSize5 = trackInsideCornerSize4;
            function10 = function9;
            function11 = function5;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) != 0) {
                if (i3 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    enabled2 = true;
                }
                if ((i & 8) != 0) {
                    SliderColors colors8 = colors($composer3, ($dirty >> 24) & 14);
                    $dirty &= -7169;
                    colors2 = colors8;
                }
                if ((i & 16) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer3, -800875397, "CC(remember):Slider.kt#9igjgp");
                    if ((($dirty & 7168) ^ 3072) <= 2048) {
                    }
                    if (($dirty & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv = z6 | z;
                    Object it$iv5 = $composer3.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = (Function2) new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset) {
                            m2499invokeUv8p0NA(drawScope, offset.getPackedValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                        public final void m2499invokeUv8p0NA(DrawScope $this$null, long it) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, it, SliderDefaults.INSTANCE.m2497getTrackStopIndicatorSizeD9Ej5fM(), colors2.m2486trackColorWaAFU9c$material3_release(enabled2, true));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $dirty &= -57345;
                    function4 = (Function2) value$iv;
                }
                if (i7 != 0) {
                    function5 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset, Color color) {
                            m2500invokewPWG1Vc(drawScope, offset.getPackedValue(), color.m4169unboximpl());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-wPWG1Vc, reason: not valid java name */
                        public final void m2500invokewPWG1Vc(DrawScope $this$null, long offset, long color) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, offset, SliderDefaults.INSTANCE.m2496getTickSizeD9Ej5fM(), color);
                        }
                    };
                }
                if (i8 != 0) {
                    thumbTrackGapSize2 = SliderKt.ThumbTrackGapSize;
                }
                if (i9 != 0) {
                    SliderColors sliderColors9 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors9;
                    trackInsideCornerSize2 = SliderKt.TrackInsideCornerSize;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                } else {
                    SliderColors sliderColors10 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors10;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                }
            } else {
                if (i3 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    enabled2 = true;
                }
                if ((i & 8) != 0) {
                    SliderColors colors9 = colors($composer3, ($dirty >> 24) & 14);
                    $dirty &= -7169;
                    colors2 = colors9;
                }
                if ((i & 16) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer3, -800875397, "CC(remember):Slider.kt#9igjgp");
                    if ((($dirty & 7168) ^ 3072) <= 2048) {
                    }
                    if (($dirty & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv = z6 | z;
                    Object it$iv6 = $composer3.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = (Function2) new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset) {
                            m2499invokeUv8p0NA(drawScope, offset.getPackedValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                        public final void m2499invokeUv8p0NA(DrawScope $this$null, long it) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, it, SliderDefaults.INSTANCE.m2497getTrackStopIndicatorSizeD9Ej5fM(), colors2.m2486trackColorWaAFU9c$material3_release(enabled2, true));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $dirty &= -57345;
                    function4 = (Function2) value$iv;
                }
                if (i7 != 0) {
                    function5 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset, Color color) {
                            m2500invokewPWG1Vc(drawScope, offset.getPackedValue(), color.m4169unboximpl());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-wPWG1Vc, reason: not valid java name */
                        public final void m2500invokewPWG1Vc(DrawScope $this$null, long offset, long color) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, offset, SliderDefaults.INSTANCE.m2496getTickSizeD9Ej5fM(), color);
                        }
                    };
                }
                if (i8 != 0) {
                    thumbTrackGapSize2 = SliderKt.ThumbTrackGapSize;
                }
                if (i9 != 0) {
                    SliderColors sliderColors11 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors11;
                    trackInsideCornerSize2 = SliderKt.TrackInsideCornerSize;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                } else {
                    SliderColors sliderColors12 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors12;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(49984771, $dirty, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1128)");
            }
            final long inactiveTrackColor3 = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, false);
            thumbTrackGapSize4 = thumbTrackGapSize3;
            final long activeTrackColor3 = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, true);
            trackInsideCornerSize3 = trackInsideCornerSize2;
            function6 = function4;
            final long inactiveTickColor3 = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, false);
            final long activeTickColor3 = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, true);
            Modifier modifierM701height3ABfNKs3 = SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), SliderKt.getTrackHeight());
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection3 = CompositionLocalsKt.getLocalLayoutDirection();
            Modifier modifier7 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            objConsume = $composer3.consume(localLayoutDirection3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (objConsume == LayoutDirection.Rtl) {
                f = 180.0f;
            } else {
                f = 0.0f;
            }
            Modifier modifierRotate3 = RotateKt.rotate(modifierM701height3ABfNKs3, f);
            ComposerKt.sourceInformationMarkerStart($composer3, -800841850, "CC(remember):Slider.kt#9igjgp");
            boolean zChangedInstance3 = $composer3.changedInstance(sliderState) | $composer3.changed(inactiveTrackColor3) | $composer3.changed(activeTrackColor3) | $composer3.changed(inactiveTickColor3) | $composer3.changed(activeTickColor3);
            if (($dirty & 3670016) == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z15 = zChangedInstance3 | z2;
            if ((29360128 & $dirty) == 8388608) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z16 = z15 | z3;
            if (((57344 & $dirty) ^ 24576) > 16384) {
                function7 = function6;
                if ($composer3.changed(function7)) {
                    function8 = function7;
                }
                z4 = true;
                boolean z17 = z16 | z4;
                if ((458752 & $dirty) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = z17 | z5;
                it$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                    $this$cache$iv = $composer3;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = it$iv;
                        thumbTrackGapSize5 = thumbTrackGapSize4;
                        function9 = function8;
                        trackInsideCornerSize4 = trackInsideCornerSize3;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2 = $composer3;
                    CanvasKt.Canvas(modifierRotate3, (Function1) value$iv2, $composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    thumbTrackGapSize6 = thumbTrackGapSize5;
                    enabled4 = enabled3;
                    colors4 = colors3;
                    modifier4 = modifier7;
                    trackInsideCornerSize5 = trackInsideCornerSize4;
                    function10 = function9;
                    function11 = function5;
                } else {
                    $this$cache$iv = $composer3;
                }
                thumbTrackGapSize5 = thumbTrackGapSize4;
                function9 = function8;
                trackInsideCornerSize4 = trackInsideCornerSize3;
                value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                        invoke2(drawScope);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(DrawScope $this$Canvas) {
                        SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), inactiveTrackColor3, activeTrackColor3, inactiveTickColor3, activeTickColor3, $this$Canvas.mo358toDpu2uoSUM(sliderState.getTrackHeight$material3_release()), $this$Canvas.mo359toDpu2uoSUM(0), $this$Canvas.mo358toDpu2uoSUM(sliderState.getThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, false);
                    }
                };
                $this$cache$iv.updateRememberedValue(value$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                CanvasKt.Canvas(modifierRotate3, (Function1) value$iv2, $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                thumbTrackGapSize6 = thumbTrackGapSize5;
                enabled4 = enabled3;
                colors4 = colors3;
                modifier4 = modifier7;
                trackInsideCornerSize5 = trackInsideCornerSize4;
                function10 = function9;
                function11 = function5;
            } else {
                function7 = function6;
            }
            function8 = function7;
            if (($dirty & 24576) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z18 = z16 | z4;
            if ((458752 & $dirty) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv2 = z18 | z5;
            it$iv = $composer3.rememberedValue();
            if (invalid$iv2) {
                $this$cache$iv = $composer3;
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = it$iv;
                    thumbTrackGapSize5 = thumbTrackGapSize4;
                    function9 = function8;
                    trackInsideCornerSize4 = trackInsideCornerSize3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                CanvasKt.Canvas(modifierRotate3, (Function1) value$iv2, $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                thumbTrackGapSize6 = thumbTrackGapSize5;
                enabled4 = enabled3;
                colors4 = colors3;
                modifier4 = modifier7;
                trackInsideCornerSize5 = trackInsideCornerSize4;
                function10 = function9;
                function11 = function5;
            } else {
                $this$cache$iv = $composer3;
            }
            thumbTrackGapSize5 = thumbTrackGapSize4;
            function9 = function8;
            trackInsideCornerSize4 = trackInsideCornerSize3;
            value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                    invoke2(drawScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DrawScope $this$Canvas) {
                    SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), inactiveTrackColor3, activeTrackColor3, inactiveTickColor3, activeTickColor3, $this$Canvas.mo358toDpu2uoSUM(sliderState.getTrackHeight$material3_release()), $this$Canvas.mo359toDpu2uoSUM(0), $this$Canvas.mo358toDpu2uoSUM(sliderState.getThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, false);
                }
            };
            $this$cache$iv.updateRememberedValue(value$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            CanvasKt.Canvas(modifierRotate3, (Function1) value$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            thumbTrackGapSize6 = thumbTrackGapSize5;
            enabled4 = enabled3;
            colors4 = colors3;
            modifier4 = modifier7;
            trackInsideCornerSize5 = trackInsideCornerSize4;
            function10 = function9;
            function11 = function5;
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.7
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

                public final void invoke(Composer composer, int i10) {
                    SliderDefaults.this.m2494Track4EFweAY(sliderState, modifier4, enabled4, colors4, function10, function11, thumbTrackGapSize6, trackInsideCornerSize5, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the overload that takes `drawStopIndicator`, `drawTick`, `thumbTrackGapSize` and `trackInsideCornerSize`, see `LegacyRangeSliderSample` on how to restore the previous behavior", replaceWith = @ReplaceWith(expression = "Track(rangeSliderState, modifier, colors, enabled, drawStopIndicator, drawTick, thumbTrackGapSize, trackInsideCornerSize)", imports = {}))
    public final /* synthetic */ void Track(final RangeSliderState rangeSliderState, Modifier modifier, SliderColors colors, boolean enabled, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        SliderColors sliderColors;
        boolean z;
        SliderColors colors2;
        int $dirty;
        Modifier modifier3;
        final SliderColors colors3;
        boolean enabled2;
        final boolean enabled3;
        final Modifier modifier4;
        Composer $composer2 = $composer.startRestartGroup(-1617869097);
        ComposerKt.sourceInformation($composer2, "C(Track)P(3,2)1187@52807L8,1190@52865L218:Slider.kt#uh7d8r");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(rangeSliderState) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty2 |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if (($changed & 384) == 0) {
            if ((i & 4) == 0) {
                sliderColors = colors;
                int i3 = $composer2.changed(sliderColors) ? 256 : 128;
                $dirty2 |= i3;
            } else {
                sliderColors = colors;
            }
            $dirty2 |= i3;
        } else {
            sliderColors = colors;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty2 |= 3072;
            z = enabled;
        } else if (($changed & 3072) == 0) {
            z = enabled;
            $dirty2 |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = enabled;
        }
        if ((i & 16) != 0) {
            $dirty2 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty2 |= $composer2.changed(this) ? 16384 : 8192;
        }
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier4 = modifier2;
            colors3 = sliderColors;
            enabled3 = z;
        } else {
            $composer2.startDefaults();
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                Modifier.Companion modifier5 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i & 4) != 0) {
                    colors2 = colors($composer2, ($dirty2 >> 12) & 14);
                    $dirty2 &= -897;
                } else {
                    colors2 = sliderColors;
                }
                if (i4 != 0) {
                    $dirty = $dirty2;
                    modifier3 = modifier5;
                    colors3 = colors2;
                    enabled2 = true;
                } else {
                    $dirty = $dirty2;
                    modifier3 = modifier5;
                    colors3 = colors2;
                    enabled2 = z;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 4) != 0) {
                    $dirty2 &= -897;
                }
                $dirty = $dirty2;
                modifier3 = modifier2;
                colors3 = sliderColors;
                enabled2 = z;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1617869097, $dirty, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1189)");
            }
            m2493Track4EFweAY(rangeSliderState, modifier3, enabled2, colors3, (Function2<? super DrawScope, ? super Offset, Unit>) null, (Function3<? super DrawScope, ? super Offset, ? super Color, Unit>) null, SliderKt.ThumbTrackGapSize, SliderKt.TrackInsideCornerSize, $composer2, ($dirty & 14) | 14155776 | ($dirty & 112) | (($dirty >> 3) & 896) | (($dirty << 3) & 7168) | (234881024 & ($dirty << 12)), 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            enabled3 = enabled2;
            modifier4 = modifier3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i5) {
                    SliderDefaults.this.Track(rangeSliderState, modifier4, colors3, enabled3, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0143  */
    /* JADX WARN: Code duplicated, block: B:117:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x016c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0173  */
    /* JADX WARN: Code duplicated, block: B:123:0x0179  */
    /* JADX WARN: Code duplicated, block: B:126:0x0188  */
    /* JADX WARN: Code duplicated, block: B:128:0x0198  */
    /* JADX WARN: Code duplicated, block: B:130:0x019e  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:137:0x01af  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:153:0x0200  */
    /* JADX WARN: Code duplicated, block: B:156:0x020e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0260  */
    /* JADX WARN: Code duplicated, block: B:160:0x0263  */
    /* JADX WARN: Code duplicated, block: B:163:0x0298  */
    /* JADX WARN: Code duplicated, block: B:164:0x029a  */
    /* JADX WARN: Code duplicated, block: B:167:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:168:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:171:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:174:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:175:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:178:0x02cd A[PHI: r16
  0x02cd: PHI (r16v6 kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit>) = 
  (r16v2 kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit>)
  (r16v7 kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit>)
 binds: [B:177:0x02cb, B:174:0x02c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:179:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:182:0x02db  */
    /* JADX WARN: Code duplicated, block: B:183:0x02de  */
    /* JADX WARN: Code duplicated, block: B:186:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:189:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:190:0x0315  */
    /* JADX WARN: Code duplicated, block: B:194:0x0353  */
    /* JADX WARN: Code duplicated, block: B:198:0x0366  */
    /* JADX WARN: Code duplicated, block: B:199:0x037a  */
    /* JADX INFO: renamed from: Track-4EFweAY, reason: not valid java name */
    public final void m2493Track4EFweAY(final RangeSliderState rangeSliderState, Modifier modifier, boolean enabled, SliderColors colors, Function2<? super DrawScope, ? super Offset, Unit> function2, Function3<? super DrawScope, ? super Offset, ? super Color, Unit> function3, float thumbTrackGapSize, float trackInsideCornerSize, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final boolean enabled2;
        final SliderColors colors2;
        Function2<? super DrawScope, ? super Offset, Unit> function4;
        final Function3<? super DrawScope, ? super Offset, ? super Color, Unit> function5;
        float thumbTrackGapSize2;
        float trackInsideCornerSize2;
        int i2;
        float thumbTrackGapSize3;
        SliderColors colors3;
        Modifier modifier3;
        boolean enabled3;
        boolean z;
        boolean invalid$iv;
        Object value$iv;
        float thumbTrackGapSize4;
        float trackInsideCornerSize3;
        Function2<? super DrawScope, ? super Offset, Unit> function6;
        Object objConsume;
        float f;
        boolean z2;
        boolean z3;
        Function2<? super DrawScope, ? super Offset, Unit> function7;
        Function2<? super DrawScope, ? super Offset, Unit> function8;
        boolean z4;
        boolean z5;
        boolean invalid$iv2;
        Object it$iv;
        Composer $this$cache$iv;
        final float thumbTrackGapSize5;
        final Function2<? super DrawScope, ? super Offset, Unit> function9;
        final float trackInsideCornerSize4;
        Object value$iv2;
        Composer $composer2;
        final float thumbTrackGapSize6;
        final boolean enabled4;
        final SliderColors colors4;
        final Modifier modifier4;
        final float trackInsideCornerSize5;
        final Function2<? super DrawScope, ? super Offset, Unit> function10;
        final Function3<? super DrawScope, ? super Offset, ? super Color, Unit> function11;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer $composer3 = $composer.startRestartGroup(-541824132);
        ComposerKt.sourceInformation($composer3, "C(Track)P(5,4,3!3,6:c#ui.unit.Dp,7:c#ui.unit.Dp)1222@54320L8,1223@54389L232,1245@55370L7,1246@55426L706,1241@55223L909:Slider.kt#uh7d8r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(rangeSliderState) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            enabled2 = enabled;
        } else if (($changed & 384) == 0) {
            enabled2 = enabled;
            $dirty |= $composer3.changed(enabled2) ? 256 : 128;
        } else {
            enabled2 = enabled;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                colors2 = colors;
                int i5 = $composer3.changed(colors2) ? 2048 : 1024;
                $dirty |= i5;
            } else {
                colors2 = colors;
            }
            $dirty |= i5;
        } else {
            colors2 = colors;
        }
        if (($changed & 24576) == 0) {
            if ((i & 16) == 0) {
                function4 = function2;
                int i6 = $composer3.changedInstance(function4) ? 16384 : 8192;
                $dirty |= i6;
            } else {
                function4 = function2;
            }
            $dirty |= i6;
        } else {
            function4 = function2;
        }
        int i7 = i & 32;
        if (i7 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function5 = function3;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            function5 = function3;
            $dirty |= $composer3.changedInstance(function5) ? 131072 : 65536;
        } else {
            function5 = function3;
        }
        int i8 = i & 64;
        if (i8 != 0) {
            $dirty |= 1572864;
            thumbTrackGapSize2 = thumbTrackGapSize;
        } else if (($changed & 1572864) == 0) {
            thumbTrackGapSize2 = thumbTrackGapSize;
            $dirty |= $composer3.changed(thumbTrackGapSize2) ? 1048576 : 524288;
        } else {
            thumbTrackGapSize2 = thumbTrackGapSize;
        }
        int i9 = i & 128;
        if (i9 != 0) {
            $dirty |= 12582912;
            trackInsideCornerSize2 = trackInsideCornerSize;
        } else if (($changed & 12582912) == 0) {
            trackInsideCornerSize2 = trackInsideCornerSize;
            $dirty |= $composer3.changed(trackInsideCornerSize2) ? 8388608 : 4194304;
        } else {
            trackInsideCornerSize2 = trackInsideCornerSize;
        }
        if ((i & 256) == 0) {
            if (($changed & 100663296) == 0) {
                i2 = $composer3.changed(this) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if ((38347923 & $dirty) == 38347922 || !$composer3.getSkipping()) {
                $composer3.startDefaults();
                if (($changed & 1) != 0 || $composer3.getDefaultsInvalid()) {
                    if (i3 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        enabled2 = true;
                    }
                    if ((i & 8) != 0) {
                        SliderColors colors5 = colors($composer3, ($dirty >> 24) & 14);
                        $dirty &= -7169;
                        colors2 = colors5;
                    }
                    if ((i & 16) != 0) {
                        ComposerKt.sourceInformationMarkerStart($composer3, -800729349, "CC(remember):Slider.kt#9igjgp");
                        boolean z6 = ((($dirty & 7168) ^ 3072) <= 2048 && $composer3.changed(colors2)) || ($dirty & 3072) == 2048;
                        if (($dirty & 896) == 256) {
                            z = true;
                        } else {
                            z = false;
                        }
                        invalid$iv = z6 | z;
                        Object it$iv2 = $composer3.rememberedValue();
                        if (!invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv = (Function2) new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset) {
                                    m2501invokeUv8p0NA(drawScope, offset.getPackedValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                                public final void m2501invokeUv8p0NA(DrawScope $this$null, long it) {
                                    SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, it, SliderDefaults.INSTANCE.m2497getTrackStopIndicatorSizeD9Ej5fM(), colors2.m2486trackColorWaAFU9c$material3_release(enabled2, true));
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv2;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $dirty &= -57345;
                        function4 = (Function2) value$iv;
                    }
                    if (i7 != 0) {
                        function5 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.10
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset, Color color) {
                                m2498invokewPWG1Vc(drawScope, offset.getPackedValue(), color.m4169unboximpl());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke-wPWG1Vc, reason: not valid java name */
                            public final void m2498invokewPWG1Vc(DrawScope $this$null, long offset, long color) {
                                SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, offset, SliderDefaults.INSTANCE.m2496getTickSizeD9Ej5fM(), color);
                            }
                        };
                    }
                    if (i8 != 0) {
                        thumbTrackGapSize2 = SliderKt.ThumbTrackGapSize;
                    }
                    if (i9 != 0) {
                        SliderColors sliderColors = colors2;
                        thumbTrackGapSize3 = thumbTrackGapSize2;
                        colors3 = sliderColors;
                        trackInsideCornerSize2 = SliderKt.TrackInsideCornerSize;
                        modifier3 = modifier2;
                        enabled3 = enabled2;
                    } else {
                        SliderColors sliderColors2 = colors2;
                        thumbTrackGapSize3 = thumbTrackGapSize2;
                        colors3 = sliderColors2;
                        modifier3 = modifier2;
                        enabled3 = enabled2;
                    }
                } else {
                    $composer3.skipToGroupEnd();
                    if ((i & 8) != 0) {
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        SliderColors sliderColors3 = colors2;
                        thumbTrackGapSize3 = thumbTrackGapSize2;
                        colors3 = sliderColors3;
                        $dirty = (-57345) & $dirty;
                        modifier3 = modifier2;
                        enabled3 = enabled2;
                    } else {
                        SliderColors sliderColors4 = colors2;
                        thumbTrackGapSize3 = thumbTrackGapSize2;
                        colors3 = sliderColors4;
                        modifier3 = modifier2;
                        enabled3 = enabled2;
                    }
                }
                $composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-541824132, $dirty, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
                }
                final long inactiveTrackColor = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, false);
                thumbTrackGapSize4 = thumbTrackGapSize3;
                final long activeTrackColor = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, true);
                trackInsideCornerSize3 = trackInsideCornerSize2;
                function6 = function4;
                final long inactiveTickColor = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, false);
                final long activeTickColor = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, true);
                Modifier modifierM701height3ABfNKs = SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), SliderKt.getTrackHeight());
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                Modifier modifier5 = modifier3;
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                objConsume = $composer3.consume(localLayoutDirection);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (objConsume == LayoutDirection.Rtl) {
                    f = 180.0f;
                } else {
                    f = 0.0f;
                }
                Modifier modifierRotate = RotateKt.rotate(modifierM701height3ABfNKs, f);
                ComposerKt.sourceInformationMarkerStart($composer3, -800695691, "CC(remember):Slider.kt#9igjgp");
                boolean zChangedInstance = $composer3.changedInstance(rangeSliderState) | $composer3.changed(inactiveTrackColor) | $composer3.changed(activeTrackColor) | $composer3.changed(inactiveTickColor) | $composer3.changed(activeTickColor);
                if (($dirty & 3670016) == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z7 = zChangedInstance | z2;
                if ((29360128 & $dirty) == 8388608) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z8 = z7 | z3;
                if (((57344 & $dirty) ^ 24576) > 16384) {
                    function7 = function6;
                    if ($composer3.changed(function7)) {
                        function8 = function7;
                    }
                    z4 = true;
                    boolean z9 = z8 | z4;
                    if ((458752 & $dirty) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    invalid$iv2 = z9 | z5;
                    it$iv = $composer3.rememberedValue();
                    if (invalid$iv2) {
                        $this$cache$iv = $composer3;
                    } else {
                        $this$cache$iv = $composer3;
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = it$iv;
                            thumbTrackGapSize5 = thumbTrackGapSize4;
                            function9 = function8;
                            trackInsideCornerSize4 = trackInsideCornerSize3;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer2 = $composer3;
                        CanvasKt.Canvas(modifierRotate, (Function1) value$iv2, $composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        thumbTrackGapSize6 = thumbTrackGapSize5;
                        enabled4 = enabled3;
                        colors4 = colors3;
                        modifier4 = modifier5;
                        trackInsideCornerSize5 = trackInsideCornerSize4;
                        function10 = function9;
                        function11 = function5;
                    }
                    thumbTrackGapSize5 = thumbTrackGapSize4;
                    function9 = function8;
                    trackInsideCornerSize4 = trackInsideCornerSize3;
                    value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                            invoke2(drawScope);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(DrawScope $this$Canvas) {
                            SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), inactiveTrackColor, activeTrackColor, inactiveTickColor, activeTickColor, $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getTrackHeight$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getStartThumbWidth$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getEndThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, true);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2 = $composer3;
                    CanvasKt.Canvas(modifierRotate, (Function1) value$iv2, $composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    thumbTrackGapSize6 = thumbTrackGapSize5;
                    enabled4 = enabled3;
                    colors4 = colors3;
                    modifier4 = modifier5;
                    trackInsideCornerSize5 = trackInsideCornerSize4;
                    function10 = function9;
                    function11 = function5;
                } else {
                    function7 = function6;
                }
                function8 = function7;
                if (($dirty & 24576) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z10 = z8 | z4;
                if ((458752 & $dirty) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = z10 | z5;
                it$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                    $this$cache$iv = $composer3;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = it$iv;
                        thumbTrackGapSize5 = thumbTrackGapSize4;
                        function9 = function8;
                        trackInsideCornerSize4 = trackInsideCornerSize3;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2 = $composer3;
                    CanvasKt.Canvas(modifierRotate, (Function1) value$iv2, $composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    thumbTrackGapSize6 = thumbTrackGapSize5;
                    enabled4 = enabled3;
                    colors4 = colors3;
                    modifier4 = modifier5;
                    trackInsideCornerSize5 = trackInsideCornerSize4;
                    function10 = function9;
                    function11 = function5;
                } else {
                    $this$cache$iv = $composer3;
                }
                thumbTrackGapSize5 = thumbTrackGapSize4;
                function9 = function8;
                trackInsideCornerSize4 = trackInsideCornerSize3;
                value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                        invoke2(drawScope);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(DrawScope $this$Canvas) {
                        SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), inactiveTrackColor, activeTrackColor, inactiveTickColor, activeTickColor, $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getTrackHeight$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getStartThumbWidth$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getEndThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, true);
                    }
                };
                $this$cache$iv.updateRememberedValue(value$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                CanvasKt.Canvas(modifierRotate, (Function1) value$iv2, $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                thumbTrackGapSize6 = thumbTrackGapSize5;
                enabled4 = enabled3;
                colors4 = colors3;
                modifier4 = modifier5;
                trackInsideCornerSize5 = trackInsideCornerSize4;
                function10 = function9;
                function11 = function5;
            } else {
                $composer3.skipToGroupEnd();
                $composer2 = $composer3;
                modifier4 = modifier2;
                colors4 = colors2;
                thumbTrackGapSize6 = thumbTrackGapSize2;
                enabled4 = enabled2;
                trackInsideCornerSize5 = trackInsideCornerSize2;
                function10 = function4;
                function11 = function5;
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.12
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

                    public final void invoke(Composer composer, int i10) {
                        SliderDefaults.this.m2493Track4EFweAY(rangeSliderState, modifier4, enabled4, colors4, function10, function11, thumbTrackGapSize6, trackInsideCornerSize5, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                    }
                });
            }
        }
        i2 = 100663296;
        $dirty |= i2;
        if ((38347923 & $dirty) == 38347922) {
            $composer3.startDefaults();
            if (($changed & 1) != 0) {
                if (i3 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    enabled2 = true;
                }
                if ((i & 8) != 0) {
                    SliderColors colors6 = colors($composer3, ($dirty >> 24) & 14);
                    $dirty &= -7169;
                    colors2 = colors6;
                }
                if ((i & 16) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer3, -800729349, "CC(remember):Slider.kt#9igjgp");
                    if ((($dirty & 7168) ^ 3072) <= 2048) {
                    }
                    if (($dirty & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv = z6 | z;
                    Object it$iv3 = $composer3.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = (Function2) new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset) {
                            m2501invokeUv8p0NA(drawScope, offset.getPackedValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                        public final void m2501invokeUv8p0NA(DrawScope $this$null, long it) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, it, SliderDefaults.INSTANCE.m2497getTrackStopIndicatorSizeD9Ej5fM(), colors2.m2486trackColorWaAFU9c$material3_release(enabled2, true));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $dirty &= -57345;
                    function4 = (Function2) value$iv;
                }
                if (i7 != 0) {
                    function5 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.10
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset, Color color) {
                            m2498invokewPWG1Vc(drawScope, offset.getPackedValue(), color.m4169unboximpl());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-wPWG1Vc, reason: not valid java name */
                        public final void m2498invokewPWG1Vc(DrawScope $this$null, long offset, long color) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, offset, SliderDefaults.INSTANCE.m2496getTickSizeD9Ej5fM(), color);
                        }
                    };
                }
                if (i8 != 0) {
                    thumbTrackGapSize2 = SliderKt.ThumbTrackGapSize;
                }
                if (i9 != 0) {
                    SliderColors sliderColors5 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors5;
                    trackInsideCornerSize2 = SliderKt.TrackInsideCornerSize;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                } else {
                    SliderColors sliderColors6 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors6;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                }
            } else {
                if (i3 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    enabled2 = true;
                }
                if ((i & 8) != 0) {
                    SliderColors colors7 = colors($composer3, ($dirty >> 24) & 14);
                    $dirty &= -7169;
                    colors2 = colors7;
                }
                if ((i & 16) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer3, -800729349, "CC(remember):Slider.kt#9igjgp");
                    if ((($dirty & 7168) ^ 3072) <= 2048) {
                    }
                    if (($dirty & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv = z6 | z;
                    Object it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = (Function2) new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset) {
                            m2501invokeUv8p0NA(drawScope, offset.getPackedValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                        public final void m2501invokeUv8p0NA(DrawScope $this$null, long it) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, it, SliderDefaults.INSTANCE.m2497getTrackStopIndicatorSizeD9Ej5fM(), colors2.m2486trackColorWaAFU9c$material3_release(enabled2, true));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $dirty &= -57345;
                    function4 = (Function2) value$iv;
                }
                if (i7 != 0) {
                    function5 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.10
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset, Color color) {
                            m2498invokewPWG1Vc(drawScope, offset.getPackedValue(), color.m4169unboximpl());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-wPWG1Vc, reason: not valid java name */
                        public final void m2498invokewPWG1Vc(DrawScope $this$null, long offset, long color) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, offset, SliderDefaults.INSTANCE.m2496getTickSizeD9Ej5fM(), color);
                        }
                    };
                }
                if (i8 != 0) {
                    thumbTrackGapSize2 = SliderKt.ThumbTrackGapSize;
                }
                if (i9 != 0) {
                    SliderColors sliderColors7 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors7;
                    trackInsideCornerSize2 = SliderKt.TrackInsideCornerSize;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                } else {
                    SliderColors sliderColors8 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors8;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-541824132, $dirty, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
            }
            final long inactiveTrackColor2 = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, false);
            thumbTrackGapSize4 = thumbTrackGapSize3;
            final long activeTrackColor2 = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, true);
            trackInsideCornerSize3 = trackInsideCornerSize2;
            function6 = function4;
            final long inactiveTickColor2 = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, false);
            final long activeTickColor2 = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, true);
            Modifier modifierM701height3ABfNKs2 = SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), SliderKt.getTrackHeight());
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
            Modifier modifier6 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            objConsume = $composer3.consume(localLayoutDirection2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (objConsume == LayoutDirection.Rtl) {
                f = 180.0f;
            } else {
                f = 0.0f;
            }
            Modifier modifierRotate2 = RotateKt.rotate(modifierM701height3ABfNKs2, f);
            ComposerKt.sourceInformationMarkerStart($composer3, -800695691, "CC(remember):Slider.kt#9igjgp");
            boolean zChangedInstance2 = $composer3.changedInstance(rangeSliderState) | $composer3.changed(inactiveTrackColor2) | $composer3.changed(activeTrackColor2) | $composer3.changed(inactiveTickColor2) | $composer3.changed(activeTickColor2);
            if (($dirty & 3670016) == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z11 = zChangedInstance2 | z2;
            if ((29360128 & $dirty) == 8388608) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z12 = z11 | z3;
            if (((57344 & $dirty) ^ 24576) > 16384) {
                function7 = function6;
                if ($composer3.changed(function7)) {
                    function8 = function7;
                }
                z4 = true;
                boolean z13 = z12 | z4;
                if ((458752 & $dirty) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = z13 | z5;
                it$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                    $this$cache$iv = $composer3;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = it$iv;
                        thumbTrackGapSize5 = thumbTrackGapSize4;
                        function9 = function8;
                        trackInsideCornerSize4 = trackInsideCornerSize3;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2 = $composer3;
                    CanvasKt.Canvas(modifierRotate2, (Function1) value$iv2, $composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    thumbTrackGapSize6 = thumbTrackGapSize5;
                    enabled4 = enabled3;
                    colors4 = colors3;
                    modifier4 = modifier6;
                    trackInsideCornerSize5 = trackInsideCornerSize4;
                    function10 = function9;
                    function11 = function5;
                } else {
                    $this$cache$iv = $composer3;
                }
                thumbTrackGapSize5 = thumbTrackGapSize4;
                function9 = function8;
                trackInsideCornerSize4 = trackInsideCornerSize3;
                value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                        invoke2(drawScope);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(DrawScope $this$Canvas) {
                        SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), inactiveTrackColor2, activeTrackColor2, inactiveTickColor2, activeTickColor2, $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getTrackHeight$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getStartThumbWidth$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getEndThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, true);
                    }
                };
                $this$cache$iv.updateRememberedValue(value$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                CanvasKt.Canvas(modifierRotate2, (Function1) value$iv2, $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                thumbTrackGapSize6 = thumbTrackGapSize5;
                enabled4 = enabled3;
                colors4 = colors3;
                modifier4 = modifier6;
                trackInsideCornerSize5 = trackInsideCornerSize4;
                function10 = function9;
                function11 = function5;
            } else {
                function7 = function6;
            }
            function8 = function7;
            if (($dirty & 24576) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z14 = z12 | z4;
            if ((458752 & $dirty) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv2 = z14 | z5;
            it$iv = $composer3.rememberedValue();
            if (invalid$iv2) {
                $this$cache$iv = $composer3;
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = it$iv;
                    thumbTrackGapSize5 = thumbTrackGapSize4;
                    function9 = function8;
                    trackInsideCornerSize4 = trackInsideCornerSize3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                CanvasKt.Canvas(modifierRotate2, (Function1) value$iv2, $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                thumbTrackGapSize6 = thumbTrackGapSize5;
                enabled4 = enabled3;
                colors4 = colors3;
                modifier4 = modifier6;
                trackInsideCornerSize5 = trackInsideCornerSize4;
                function10 = function9;
                function11 = function5;
            } else {
                $this$cache$iv = $composer3;
            }
            thumbTrackGapSize5 = thumbTrackGapSize4;
            function9 = function8;
            trackInsideCornerSize4 = trackInsideCornerSize3;
            value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                    invoke2(drawScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DrawScope $this$Canvas) {
                    SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), inactiveTrackColor2, activeTrackColor2, inactiveTickColor2, activeTickColor2, $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getTrackHeight$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getStartThumbWidth$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getEndThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, true);
                }
            };
            $this$cache$iv.updateRememberedValue(value$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            CanvasKt.Canvas(modifierRotate2, (Function1) value$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            thumbTrackGapSize6 = thumbTrackGapSize5;
            enabled4 = enabled3;
            colors4 = colors3;
            modifier4 = modifier6;
            trackInsideCornerSize5 = trackInsideCornerSize4;
            function10 = function9;
            function11 = function5;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) != 0) {
                if (i3 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    enabled2 = true;
                }
                if ((i & 8) != 0) {
                    SliderColors colors8 = colors($composer3, ($dirty >> 24) & 14);
                    $dirty &= -7169;
                    colors2 = colors8;
                }
                if ((i & 16) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer3, -800729349, "CC(remember):Slider.kt#9igjgp");
                    if ((($dirty & 7168) ^ 3072) <= 2048) {
                    }
                    if (($dirty & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv = z6 | z;
                    Object it$iv5 = $composer3.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = (Function2) new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset) {
                            m2501invokeUv8p0NA(drawScope, offset.getPackedValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                        public final void m2501invokeUv8p0NA(DrawScope $this$null, long it) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, it, SliderDefaults.INSTANCE.m2497getTrackStopIndicatorSizeD9Ej5fM(), colors2.m2486trackColorWaAFU9c$material3_release(enabled2, true));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $dirty &= -57345;
                    function4 = (Function2) value$iv;
                }
                if (i7 != 0) {
                    function5 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.10
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset, Color color) {
                            m2498invokewPWG1Vc(drawScope, offset.getPackedValue(), color.m4169unboximpl());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-wPWG1Vc, reason: not valid java name */
                        public final void m2498invokewPWG1Vc(DrawScope $this$null, long offset, long color) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, offset, SliderDefaults.INSTANCE.m2496getTickSizeD9Ej5fM(), color);
                        }
                    };
                }
                if (i8 != 0) {
                    thumbTrackGapSize2 = SliderKt.ThumbTrackGapSize;
                }
                if (i9 != 0) {
                    SliderColors sliderColors9 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors9;
                    trackInsideCornerSize2 = SliderKt.TrackInsideCornerSize;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                } else {
                    SliderColors sliderColors10 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors10;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                }
            } else {
                if (i3 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    enabled2 = true;
                }
                if ((i & 8) != 0) {
                    SliderColors colors9 = colors($composer3, ($dirty >> 24) & 14);
                    $dirty &= -7169;
                    colors2 = colors9;
                }
                if ((i & 16) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer3, -800729349, "CC(remember):Slider.kt#9igjgp");
                    if ((($dirty & 7168) ^ 3072) <= 2048) {
                    }
                    if (($dirty & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv = z6 | z;
                    Object it$iv6 = $composer3.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = (Function2) new Function2<DrawScope, Offset, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$9$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset) {
                            m2501invokeUv8p0NA(drawScope, offset.getPackedValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                        public final void m2501invokeUv8p0NA(DrawScope $this$null, long it) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, it, SliderDefaults.INSTANCE.m2497getTrackStopIndicatorSizeD9Ej5fM(), colors2.m2486trackColorWaAFU9c$material3_release(enabled2, true));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $dirty &= -57345;
                    function4 = (Function2) value$iv;
                }
                if (i7 != 0) {
                    function5 = new Function3<DrawScope, Offset, Color, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.10
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset, Color color) {
                            m2498invokewPWG1Vc(drawScope, offset.getPackedValue(), color.m4169unboximpl());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-wPWG1Vc, reason: not valid java name */
                        public final void m2498invokewPWG1Vc(DrawScope $this$null, long offset, long color) {
                            SliderDefaults.INSTANCE.m2489drawStopIndicatorx3O1jOs($this$null, offset, SliderDefaults.INSTANCE.m2496getTickSizeD9Ej5fM(), color);
                        }
                    };
                }
                if (i8 != 0) {
                    thumbTrackGapSize2 = SliderKt.ThumbTrackGapSize;
                }
                if (i9 != 0) {
                    SliderColors sliderColors11 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors11;
                    trackInsideCornerSize2 = SliderKt.TrackInsideCornerSize;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                } else {
                    SliderColors sliderColors12 = colors2;
                    thumbTrackGapSize3 = thumbTrackGapSize2;
                    colors3 = sliderColors12;
                    modifier3 = modifier2;
                    enabled3 = enabled2;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-541824132, $dirty, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1236)");
            }
            final long inactiveTrackColor3 = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, false);
            thumbTrackGapSize4 = thumbTrackGapSize3;
            final long activeTrackColor3 = colors3.m2486trackColorWaAFU9c$material3_release(enabled3, true);
            trackInsideCornerSize3 = trackInsideCornerSize2;
            function6 = function4;
            final long inactiveTickColor3 = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, false);
            final long activeTickColor3 = colors3.m2485tickColorWaAFU9c$material3_release(enabled3, true);
            Modifier modifierM701height3ABfNKs3 = SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), SliderKt.getTrackHeight());
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection3 = CompositionLocalsKt.getLocalLayoutDirection();
            Modifier modifier7 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            objConsume = $composer3.consume(localLayoutDirection3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (objConsume == LayoutDirection.Rtl) {
                f = 180.0f;
            } else {
                f = 0.0f;
            }
            Modifier modifierRotate3 = RotateKt.rotate(modifierM701height3ABfNKs3, f);
            ComposerKt.sourceInformationMarkerStart($composer3, -800695691, "CC(remember):Slider.kt#9igjgp");
            boolean zChangedInstance3 = $composer3.changedInstance(rangeSliderState) | $composer3.changed(inactiveTrackColor3) | $composer3.changed(activeTrackColor3) | $composer3.changed(inactiveTickColor3) | $composer3.changed(activeTickColor3);
            if (($dirty & 3670016) == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z15 = zChangedInstance3 | z2;
            if ((29360128 & $dirty) == 8388608) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z16 = z15 | z3;
            if (((57344 & $dirty) ^ 24576) > 16384) {
                function7 = function6;
                if ($composer3.changed(function7)) {
                    function8 = function7;
                }
                z4 = true;
                boolean z17 = z16 | z4;
                if ((458752 & $dirty) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = z17 | z5;
                it$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                    $this$cache$iv = $composer3;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = it$iv;
                        thumbTrackGapSize5 = thumbTrackGapSize4;
                        function9 = function8;
                        trackInsideCornerSize4 = trackInsideCornerSize3;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2 = $composer3;
                    CanvasKt.Canvas(modifierRotate3, (Function1) value$iv2, $composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    thumbTrackGapSize6 = thumbTrackGapSize5;
                    enabled4 = enabled3;
                    colors4 = colors3;
                    modifier4 = modifier7;
                    trackInsideCornerSize5 = trackInsideCornerSize4;
                    function10 = function9;
                    function11 = function5;
                } else {
                    $this$cache$iv = $composer3;
                }
                thumbTrackGapSize5 = thumbTrackGapSize4;
                function9 = function8;
                trackInsideCornerSize4 = trackInsideCornerSize3;
                value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                        invoke2(drawScope);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(DrawScope $this$Canvas) {
                        SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), inactiveTrackColor3, activeTrackColor3, inactiveTickColor3, activeTickColor3, $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getTrackHeight$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getStartThumbWidth$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getEndThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, true);
                    }
                };
                $this$cache$iv.updateRememberedValue(value$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                CanvasKt.Canvas(modifierRotate3, (Function1) value$iv2, $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                thumbTrackGapSize6 = thumbTrackGapSize5;
                enabled4 = enabled3;
                colors4 = colors3;
                modifier4 = modifier7;
                trackInsideCornerSize5 = trackInsideCornerSize4;
                function10 = function9;
                function11 = function5;
            } else {
                function7 = function6;
            }
            function8 = function7;
            if (($dirty & 24576) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z18 = z16 | z4;
            if ((458752 & $dirty) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv2 = z18 | z5;
            it$iv = $composer3.rememberedValue();
            if (invalid$iv2) {
                $this$cache$iv = $composer3;
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = it$iv;
                    thumbTrackGapSize5 = thumbTrackGapSize4;
                    function9 = function8;
                    trackInsideCornerSize4 = trackInsideCornerSize3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                CanvasKt.Canvas(modifierRotate3, (Function1) value$iv2, $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                thumbTrackGapSize6 = thumbTrackGapSize5;
                enabled4 = enabled3;
                colors4 = colors3;
                modifier4 = modifier7;
                trackInsideCornerSize5 = trackInsideCornerSize4;
                function10 = function9;
                function11 = function5;
            } else {
                $this$cache$iv = $composer3;
            }
            thumbTrackGapSize5 = thumbTrackGapSize4;
            function9 = function8;
            trackInsideCornerSize4 = trackInsideCornerSize3;
            value$iv2 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$11$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                    invoke2(drawScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DrawScope $this$Canvas) {
                    SliderDefaults.INSTANCE.m2490drawTrackngJ0SCU($this$Canvas, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), inactiveTrackColor3, activeTrackColor3, inactiveTickColor3, activeTickColor3, $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getTrackHeight$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getStartThumbWidth$material3_release()), $this$Canvas.mo358toDpu2uoSUM(rangeSliderState.getEndThumbWidth$material3_release()), thumbTrackGapSize5, trackInsideCornerSize4, function9, function5, true);
                }
            };
            $this$cache$iv.updateRememberedValue(value$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            CanvasKt.Canvas(modifierRotate3, (Function1) value$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            thumbTrackGapSize6 = thumbTrackGapSize5;
            enabled4 = enabled3;
            colors4 = colors3;
            modifier4 = modifier7;
            trackInsideCornerSize5 = trackInsideCornerSize4;
            function10 = function9;
            function11 = function5;
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.12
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

                public final void invoke(Composer composer, int i10) {
                    SliderDefaults.this.m2493Track4EFweAY(rangeSliderState, modifier4, enabled4, colors4, function10, function11, thumbTrackGapSize6, trackInsideCornerSize5, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:56:0x0254  */
    /* JADX INFO: renamed from: drawTrack-ngJ0SCU, reason: not valid java name */
    public final void m2490drawTrackngJ0SCU(DrawScope $this$drawTrack_u2dngJ0SCU, float[] tickFractions, float activeRangeStart, float activeRangeEnd, long inactiveTrackColor, long activeTrackColor, long inactiveTickColor, long activeTickColor, float height, float startThumbWidth, float endThumbWidth, float thumbTrackGapSize, float trackInsideCornerSize, Function2<? super DrawScope, ? super Offset, Unit> function2, Function3<? super DrawScope, ? super Offset, ? super Color, Unit> function3, boolean isRangeSlider) {
        float startGap;
        float endGap;
        float trackStrokeWidth;
        float cornerSize;
        int i;
        int i2;
        long start;
        long sliderStart = OffsetKt.Offset(0.0f, Offset.m3919getYimpl($this$drawTrack_u2dngJ0SCU.mo4708getCenterF1C5BW0()));
        long sliderEnd = OffsetKt.Offset(Size.m3987getWidthimpl($this$drawTrack_u2dngJ0SCU.mo4709getSizeNHjbRc()), Offset.m3919getYimpl($this$drawTrack_u2dngJ0SCU.mo4708getCenterF1C5BW0()));
        float trackStrokeWidth2 = $this$drawTrack_u2dngJ0SCU.mo362toPx0680j_4(height);
        long sliderValueEnd = OffsetKt.Offset(Offset.m3918getXimpl(sliderStart) + ((Offset.m3918getXimpl(sliderEnd) - Offset.m3918getXimpl(sliderStart)) * activeRangeEnd), Offset.m3919getYimpl($this$drawTrack_u2dngJ0SCU.mo4708getCenterF1C5BW0()));
        long sliderValueStart = OffsetKt.Offset(Offset.m3918getXimpl(sliderStart) + ((Offset.m3918getXimpl(sliderEnd) - Offset.m3918getXimpl(sliderStart)) * activeRangeStart), Offset.m3919getYimpl($this$drawTrack_u2dngJ0SCU.mo4708getCenterF1C5BW0()));
        float cornerSize2 = trackStrokeWidth2 / 2.0f;
        float cornerSize3 = $this$drawTrack_u2dngJ0SCU.mo362toPx0680j_4(trackInsideCornerSize);
        if (Dp.m6621compareTo0680j_4(thumbTrackGapSize, Dp.m6622constructorimpl(0)) > 0) {
            float startGap2 = ($this$drawTrack_u2dngJ0SCU.mo362toPx0680j_4(startThumbWidth) / 2.0f) + $this$drawTrack_u2dngJ0SCU.mo362toPx0680j_4(thumbTrackGapSize);
            float endGap2 = ($this$drawTrack_u2dngJ0SCU.mo362toPx0680j_4(endThumbWidth) / 2.0f) + $this$drawTrack_u2dngJ0SCU.mo362toPx0680j_4(thumbTrackGapSize);
            startGap = startGap2;
            endGap = endGap2;
        } else {
            startGap = 0.0f;
            endGap = 0.0f;
        }
        if (!isRangeSlider || Offset.m3918getXimpl(sliderValueStart) <= Offset.m3918getXimpl(sliderStart) + startGap + cornerSize2) {
            trackStrokeWidth = trackStrokeWidth2;
        } else {
            float start2 = Offset.m3918getXimpl(sliderStart);
            float end = Offset.m3918getXimpl(sliderValueStart) - startGap;
            trackStrokeWidth = trackStrokeWidth2;
            m2491drawTrackPathCx2C_VA($this$drawTrack_u2dngJ0SCU, Offset.INSTANCE.m3934getZeroF1C5BW0(), androidx.compose.ui.geometry.SizeKt.Size(end - start2, trackStrokeWidth2), inactiveTrackColor, cornerSize2, cornerSize3);
            if (function2 != null) {
                function2.invoke($this$drawTrack_u2dngJ0SCU, Offset.m3907boximpl(OffsetKt.Offset(start2 + cornerSize2, Offset.m3919getYimpl($this$drawTrack_u2dngJ0SCU.mo4708getCenterF1C5BW0()))));
            }
        }
        if (Offset.m3918getXimpl(sliderValueEnd) >= (Offset.m3918getXimpl(sliderEnd) - endGap) - cornerSize2) {
            cornerSize = cornerSize2;
        } else {
            float start3 = Offset.m3918getXimpl(sliderValueEnd) + endGap;
            float end2 = Offset.m3918getXimpl(sliderEnd);
            m2491drawTrackPathCx2C_VA($this$drawTrack_u2dngJ0SCU, OffsetKt.Offset(start3, 0.0f), androidx.compose.ui.geometry.SizeKt.Size(end2 - start3, trackStrokeWidth), inactiveTrackColor, cornerSize3, cornerSize2);
            cornerSize = cornerSize2;
            if (function2 != null) {
                cornerSize3 = cornerSize3;
                function2.invoke($this$drawTrack_u2dngJ0SCU, Offset.m3907boximpl(OffsetKt.Offset(end2 - cornerSize, Offset.m3919getYimpl($this$drawTrack_u2dngJ0SCU.mo4708getCenterF1C5BW0()))));
            }
        }
        float activeTrackStart = isRangeSlider ? Offset.m3918getXimpl(sliderValueStart) + startGap : 0.0f;
        float activeTrackEnd = Offset.m3918getXimpl(sliderValueEnd) - endGap;
        float startCornerRadius = isRangeSlider ? cornerSize3 : cornerSize;
        if (activeTrackEnd - activeTrackStart > startCornerRadius) {
            m2491drawTrackPathCx2C_VA($this$drawTrack_u2dngJ0SCU, OffsetKt.Offset(activeTrackStart, 0.0f), androidx.compose.ui.geometry.SizeKt.Size(activeTrackEnd - activeTrackStart, trackStrokeWidth), activeTrackColor, startCornerRadius, cornerSize3);
        }
        long start4 = OffsetKt.Offset(Offset.m3918getXimpl(sliderStart) + cornerSize, Offset.m3919getYimpl(sliderStart));
        long end3 = OffsetKt.Offset(Offset.m3918getXimpl(sliderEnd) - cornerSize, Offset.m3919getYimpl(sliderEnd));
        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(Offset.m3918getXimpl(sliderValueStart) - startGap, Offset.m3918getXimpl(sliderValueStart) + startGap);
        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo2 = RangesKt.rangeTo(Offset.m3918getXimpl(sliderValueEnd) - endGap, Offset.m3918getXimpl(sliderValueEnd) + endGap);
        int index$iv = 0;
        int length = tickFractions.length;
        int index = 0;
        while (index < length) {
            float item$iv = tickFractions[index];
            int index$iv2 = index$iv + 1;
            boolean outsideFraction = true;
            if (function2 == null) {
                i = index;
                i2 = length;
            } else {
                if (isRangeSlider && index$iv == 0) {
                    i = index;
                    i2 = length;
                } else {
                    i = index;
                    i2 = length;
                    int index2 = index$iv;
                    if (index2 == tickFractions.length - 1) {
                    }
                    index = i + 1;
                    index$iv = index$iv2;
                    closedFloatingPointRangeRangeTo = closedFloatingPointRangeRangeTo;
                    length = i2;
                    start4 = start;
                }
                start = start4;
                index = i + 1;
                index$iv = index$iv2;
                closedFloatingPointRangeRangeTo = closedFloatingPointRangeRangeTo;
                length = i2;
                start4 = start;
            }
            if (item$iv <= activeRangeEnd && item$iv >= activeRangeStart) {
                outsideFraction = false;
            }
            start = start4;
            long center = OffsetKt.Offset(Offset.m3918getXimpl(OffsetKt.m3941lerpWko1d7g(start4, end3, item$iv)), Offset.m3919getYimpl($this$drawTrack_u2dngJ0SCU.mo4708getCenterF1C5BW0()));
            if (!isRangeSlider || !closedFloatingPointRangeRangeTo.contains(Float.valueOf(Offset.m3918getXimpl(center)))) {
                if (!closedFloatingPointRangeRangeTo2.contains(Float.valueOf(Offset.m3918getXimpl(center)))) {
                    function3.invoke($this$drawTrack_u2dngJ0SCU, Offset.m3907boximpl(center), Color.m4149boximpl(outsideFraction ? inactiveTickColor : activeTickColor));
                }
            }
            index = i + 1;
            index$iv = index$iv2;
            closedFloatingPointRangeRangeTo = closedFloatingPointRangeRangeTo;
            length = i2;
            start4 = start;
        }
    }

    /* JADX INFO: renamed from: drawTrackPath-Cx2C_VA, reason: not valid java name */
    private final void m2491drawTrackPathCx2C_VA(DrawScope $this$drawTrackPath_u2dCx2C_VA, long offset, long size, long color, float startCornerRadius, float endCornerRadius) {
        long startCorner = CornerRadiusKt.CornerRadius(startCornerRadius, startCornerRadius);
        long endCorner = CornerRadiusKt.CornerRadius(endCornerRadius, endCornerRadius);
        RoundRect track = RoundRectKt.m3970RoundRectZAM2FJo(RectKt.m3958Recttz77jQw(OffsetKt.Offset(Offset.m3918getXimpl(offset), 0.0f), androidx.compose.ui.geometry.SizeKt.Size(Size.m3987getWidthimpl(size), Size.m3984getHeightimpl(size))), startCorner, endCorner, endCorner, startCorner);
        Path.addRoundRect$default(trackPath, track, null, 2, null);
        DrawScope.m4699drawPathLG529CI$default($this$drawTrackPath_u2dCx2C_VA, trackPath, color, 0.0f, null, null, 0, 60, null);
        trackPath.rewind();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawStopIndicator-x3O1jOs, reason: not valid java name */
    public final void m2489drawStopIndicatorx3O1jOs(DrawScope drawScope, long offset, float size, long color) {
        DrawScope.m4690drawCircleVaOC9Bg$default(drawScope, color, drawScope.mo362toPx0680j_4(size) / 2.0f, offset, 0.0f, null, null, 0, 120, null);
    }

    /* JADX INFO: renamed from: getTrackStopIndicatorSize-D9Ej5fM, reason: not valid java name */
    public final float m2497getTrackStopIndicatorSizeD9Ej5fM() {
        return TrackStopIndicatorSize;
    }

    /* JADX INFO: renamed from: getTickSize-D9Ej5fM, reason: not valid java name */
    public final float m2496getTickSizeD9Ej5fM() {
        return TickSize;
    }
}
