package com.example.ui.theme;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Color.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0003\b\u0089\u0001\"+\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\"\u0013\u0010\r\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000b\"\u0013\u0010\u000f\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000b\"\u0013\u0010\u0011\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0012\u0010\u000b\"\u0013\u0010\u0013\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0014\u0010\u000b\"\u0013\u0010\u0015\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0016\u0010\u000b\"\u0013\u0010\u0017\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0018\u0010\u000b\"\u0013\u0010\u0019\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u001a\u0010\u000b\"\u0013\u0010\u001b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u001c\u0010\u000b\"\u0013\u0010\u001d\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u001e\u0010\u000b\"\u0013\u0010\u001f\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b \u0010\u000b\"\u0013\u0010!\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\"\u0010\u000b\"\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&\"\u0013\u0010'\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b(\u0010\u000b\"\u0013\u0010)\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b*\u0010\u000b\"\u0013\u0010+\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b,\u0010\u000b\"\u0013\u0010-\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b.\u0010\u000b\"\u0013\u0010/\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b0\u0010\u000b\"\u0013\u00101\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b2\u0010\u000b\"\u0013\u00103\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b4\u0010\u000b\"\u0013\u00105\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b6\u0010\u000b\"\u0013\u00107\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b8\u0010\u000b\"\u0013\u00109\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b:\u0010\u000b\"\u0013\u0010;\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b<\u0010\u000b\"\u0013\u0010=\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b>\u0010\u000b\"\u0013\u0010?\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b@\u0010\u000b\"\u0013\u0010A\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\bB\u0010\u000b\"\u0013\u0010C\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\bD\u0010\u000b\"\u0013\u0010E\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\bF\u0010\u000b\"\u0011\u0010G\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\bH\u0010&\"\u0013\u0010I\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\bJ\u0010\u000b\"\u0013\u0010K\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\bL\u0010\u000b\"\u0010\u0010M\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0010\u0010N\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0010\u0010O\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0010\u0010P\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0010\u0010Q\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0010\u0010R\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0010\u0010S\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0010\u0010T\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0010\u0010U\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0010\u0010V\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f\"\u0011\u0010W\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bX\u0010\u000b\"\u0011\u0010Y\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bZ\u0010\u000b\"\u0011\u0010[\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\\\u0010\u000b\"\u0011\u0010]\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b^\u0010\u000b\"\u0011\u0010_\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b`\u0010\u000b\"\u0011\u0010a\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\bb\u0010&\"\u0011\u0010c\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\bd\u0010&\"\u0011\u0010e\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\bf\u0010&\"\u0011\u0010g\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\bh\u0010&\"\u0011\u0010i\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bj\u0010\u000b\"\u0011\u0010k\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bl\u0010\u000b\"\u0011\u0010m\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bn\u0010\u000b\"\u0011\u0010o\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bp\u0010\u000b\"\u0011\u0010q\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\br\u0010\u000b\"\u0011\u0010s\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bt\u0010\u000b\"\u0011\u0010u\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bv\u0010\u000b\"\u0011\u0010w\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bx\u0010\u000b\"\u0011\u0010y\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bz\u0010\u000b\"\u0011\u0010{\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b|\u0010\u000b\"\u0011\u0010}\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b~\u0010\u000b\"\u0012\u0010\u007f\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u000b\"\u0013\u0010\u0081\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\u000b\"\u0013\u0010\u0083\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\u000b\"\u0013\u0010\u0085\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u000b\"\u0013\u0010\u0087\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u000b\"\u0013\u0010\u0089\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u000b\"\u0013\u0010\u008b\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u000b\"\u0013\u0010\u008d\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010\u000b\"\u0013\u0010\u008f\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010\u000b\"\u0013\u0010\u0091\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010\u000b\"\u0013\u0010\u0093\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010\u000b\"\u0013\u0010\u0095\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010\u000b\"\u0013\u0010\u0097\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010\u000b\"\u0013\u0010\u0099\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010\u000b\"\u0013\u0010\u009b\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010\u000b\"\u0015\u0010\u009d\u0001\u001a\u00020\t¢\u0006\u000b\n\u0002\u0010\f\u001a\u0005\b\u009e\u0001\u0010\u000b\"\u0015\u0010\u009f\u0001\u001a\u00020\t¢\u0006\u000b\n\u0002\u0010\f\u001a\u0005\b \u0001\u0010\u000b\"\u0015\u0010¡\u0001\u001a\u00020\t¢\u0006\u000b\n\u0002\u0010\f\u001a\u0005\b¢\u0001\u0010\u000b\"\u0015\u0010£\u0001\u001a\u00020\t¢\u0006\u000b\n\u0002\u0010\f\u001a\u0005\b¤\u0001\u0010\u000b\"\u0015\u0010¥\u0001\u001a\u00020\t¢\u0006\u000b\n\u0002\u0010\f\u001a\u0005\b¦\u0001\u0010\u000b\"\u0015\u0010§\u0001\u001a\u00020\t¢\u0006\u000b\n\u0002\u0010\f\u001a\u0005\b¨\u0001\u0010\u000b\"\u0013\u0010©\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\bª\u0001\u0010\u000b\"\u0013\u0010«\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b¬\u0001\u0010\u000b¨\u0006\u00ad\u0001"}, d2 = {"<set-?>", "", "isAppDarkTheme", "()Z", "setAppDarkTheme", "(Z)V", "isAppDarkTheme$delegate", "Landroidx/compose/runtime/MutableState;", "AutoCarbonBlack", "Landroidx/compose/ui/graphics/Color;", "getAutoCarbonBlack", "()J", "J", "AutoCarbonMid", "getAutoCarbonMid", "AutoCardMatte", "getAutoCardMatte", "AutoCardMatteElevated", "getAutoCardMatteElevated", "AutoControlMatte", "getAutoControlMatte", "AutoControlBorder", "getAutoControlBorder", "EmberOrangePrimary", "getEmberOrangePrimary", "EmberOrangeBright", "getEmberOrangeBright", "EmberOrangeDeep", "getEmberOrangeDeep", "EmberOrangeGlowHalo", "getEmberOrangeGlowHalo", "EmberOrangeGlowSoft", "getEmberOrangeGlowSoft", "EmberOrangeGlowSubtle", "getEmberOrangeGlowSubtle", "EmberGlowButtonBrush", "Landroidx/compose/ui/graphics/Brush;", "getEmberGlowButtonBrush", "()Landroidx/compose/ui/graphics/Brush;", "EmeraldDepthDark", "getEmeraldDepthDark", "EmeraldDepthMid", "getEmeraldDepthMid", "EmeraldDepthLush", "getEmeraldDepthLush", "EmeraldDepthGlow", "getEmeraldDepthGlow", "EmeraldDepthMint", "getEmeraldDepthMint", "EmeraldDepthSoftMint", "getEmeraldDepthSoftMint", "EmeraldDepthSurface", "getEmeraldDepthSurface", "EmeraldDepthSurfaceElevated", "getEmeraldDepthSurfaceElevated", "PillButtonBackground", "getPillButtonBackground", "PillButtonText", "getPillButtonText", "PillButtonSecondaryBg", "getPillButtonSecondaryBg", "PillButtonSecondaryBorder", "getPillButtonSecondaryBorder", "SquircleGlassBg", "getSquircleGlassBg", "SquircleGlassBorder", "getSquircleGlassBorder", "SquircleGlassActiveBg", "getSquircleGlassActiveBg", "SquircleGlassActiveBorder", "getSquircleGlassActiveBorder", "GlassSpecularBorderBrush", "getGlassSpecularBorderBrush", "FloatingDockBg", "getFloatingDockBg", "FloatingDockBorder", "getFloatingDockBorder", "DarkBg", "DarkBgMid", "DarkBgTeal", "DarkSurf", "DarkSurfElevated", "LightBg", "LightBgMid", "LightBgTint", "LightSurf", "LightSurfElevated", "DarkBackground", "getDarkBackground", "DarkBackgroundMid", "getDarkBackgroundMid", "DarkBackgroundTeal", "getDarkBackgroundTeal", "DarkSurface", "getDarkSurface", "DarkSurfaceElevated", "getDarkSurfaceElevated", "FadeBlackBrush", "getFadeBlackBrush", "EmeraldDepthInvertedBrush", "getEmeraldDepthInvertedBrush", "EmeraldDepthCardBrush", "getEmeraldDepthCardBrush", "LiquidGlassCardBrush", "getLiquidGlassCardBrush", "LiquidGlassPrimary", "getLiquidGlassPrimary", "LiquidGlassSecondary", "getLiquidGlassSecondary", "LiquidGlassFloating", "getLiquidGlassFloating", "LiquidGlassPressed", "getLiquidGlassPressed", "LiquidGlassHighlight", "getLiquidGlassHighlight", "TealPrimary", "getTealPrimary", "TealPrimaryVariant", "getTealPrimaryVariant", "TealSecondary", "getTealSecondary", "TealAccent", "getTealAccent", "FestiveGold", "getFestiveGold", "TrainAmber", "getTrainAmber", "GlassBorderPrimary", "getGlassBorderPrimary", "GlassBorderSecondary", "getGlassBorderSecondary", "GlassBorderInteractive", "getGlassBorderInteractive", "GlassBorderInput", "getGlassBorderInput", "GlassBorderInputFocused", "getGlassBorderInputFocused", "GlassBorderButton", "getGlassBorderButton", "GlassBorderControl", "getGlassBorderControl", "TextPrimary", "getTextPrimary", "TextSecondary", "getTextSecondary", "TextTertiary", "getTextTertiary", "VisitedGreen", "getVisitedGreen", "MetroBlue", "getMetroBlue", "MetroOrange", "getMetroOrange", "MetroPurple", "getMetroPurple", "MetroGreen", "getMetroGreen", "LightTealPrimary", "getLightTealPrimary", "LightTealSecondary", "getLightTealSecondary", "LightBackground", "getLightBackground", "LightSurface", "getLightSurface", "LightTextPrimary", "getLightTextPrimary", "LightTextSecondary", "getLightTextSecondary", "BorderSubtle", "getBorderSubtle", "DividerSubtle", "getDividerSubtle", "app"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ColorKt {
    private static final MutableState isAppDarkTheme$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
    private static final long AutoCarbonBlack = androidx.compose.ui.graphics.ColorKt.Color(4279177493L);
    private static final long AutoCarbonMid = androidx.compose.ui.graphics.ColorKt.Color(4279506461L);
    private static final long AutoCardMatte = androidx.compose.ui.graphics.ColorKt.Color(4279835684L);
    private static final long AutoCardMatteElevated = androidx.compose.ui.graphics.ColorKt.Color(4280164909L);
    private static final long AutoControlMatte = androidx.compose.ui.graphics.ColorKt.Color(4280559668L);
    private static final long AutoControlBorder = androidx.compose.ui.graphics.ColorKt.Color(4281218116L);
    private static final long EmberOrangePrimary = androidx.compose.ui.graphics.ColorKt.Color(4294922264L);
    private static final long EmberOrangeBright = androidx.compose.ui.graphics.ColorKt.Color(4294928423L);
    private static final long EmberOrangeDeep = androidx.compose.ui.graphics.ColorKt.Color(4292229888L);
    private static final long EmberOrangeGlowHalo = androidx.compose.ui.graphics.ColorKt.Color(2583646232L);
    private static final long EmberOrangeGlowSoft = androidx.compose.ui.graphics.ColorKt.Color(872370200);
    private static final long EmberOrangeGlowSubtle = androidx.compose.ui.graphics.ColorKt.Color(419385368);
    private static final Brush EmberGlowButtonBrush = Brush.Companion.m4108horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4294927398L)), Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4294917632L))}), 0.0f, 0.0f, 0, 14, (Object) null);
    private static final long EmeraldDepthDark = AutoCarbonBlack;
    private static final long EmeraldDepthMid = AutoCarbonMid;
    private static final long EmeraldDepthLush = AutoCardMatteElevated;
    private static final long EmeraldDepthGlow = EmberOrangePrimary;
    private static final long EmeraldDepthMint = EmberOrangeBright;
    private static final long EmeraldDepthSoftMint = androidx.compose.ui.graphics.ColorKt.Color(4294942062L);
    private static final long EmeraldDepthSurface = AutoCardMatte;
    private static final long EmeraldDepthSurfaceElevated = AutoCardMatteElevated;
    private static final long PillButtonBackground = EmberOrangePrimary;
    private static final long PillButtonText = androidx.compose.ui.graphics.ColorKt.Color(4294967295L);
    private static final long PillButtonSecondaryBg = AutoControlMatte;
    private static final long PillButtonSecondaryBorder = AutoControlBorder;
    private static final long SquircleGlassBg = AutoCardMatte;
    private static final long SquircleGlassBorder = AutoControlBorder;
    private static final long SquircleGlassActiveBg = androidx.compose.ui.graphics.ColorKt.Color(788484120);
    private static final long SquircleGlassActiveBorder = EmberOrangePrimary;
    private static final long FloatingDockBg = androidx.compose.ui.graphics.ColorKt.Color(4279440668L);
    private static final long FloatingDockBorder = androidx.compose.ui.graphics.ColorKt.Color(4280493875L);
    private static final long DarkBg = AutoCarbonBlack;
    private static final long DarkBgMid = AutoCarbonMid;
    private static final long DarkBgTeal = androidx.compose.ui.graphics.ColorKt.Color(4279638049L);
    private static final long DarkSurf = AutoCardMatte;
    private static final long DarkSurfElevated = AutoCardMatteElevated;
    private static final long LightBg = androidx.compose.ui.graphics.ColorKt.Color(4294244089L);
    private static final long LightBgMid = androidx.compose.ui.graphics.ColorKt.Color(4293586933L);
    private static final long LightBgTint = androidx.compose.ui.graphics.ColorKt.Color(4292863469L);
    private static final long LightSurf = androidx.compose.ui.graphics.ColorKt.Color(4294967295L);
    private static final long LightSurfElevated = androidx.compose.ui.graphics.ColorKt.Color(4294507260L);
    private static final long LightTealPrimary = androidx.compose.ui.graphics.ColorKt.Color(4293548044L);
    private static final long LightTealSecondary = androidx.compose.ui.graphics.ColorKt.Color(4290920716L);
    private static final long LightBackground = LightBg;
    private static final long LightSurface = LightSurf;
    private static final long LightTextPrimary = androidx.compose.ui.graphics.ColorKt.Color(4279177493L);
    private static final long LightTextSecondary = androidx.compose.ui.graphics.ColorKt.Color(4283127139L);

    public static final boolean isAppDarkTheme() {
        return ((Boolean) isAppDarkTheme$delegate.getValue()).booleanValue();
    }

    public static final void setAppDarkTheme(boolean z) {
        isAppDarkTheme$delegate.setValue(Boolean.valueOf(z));
    }

    public static final long getAutoCarbonBlack() {
        return AutoCarbonBlack;
    }

    public static final long getAutoCarbonMid() {
        return AutoCarbonMid;
    }

    public static final long getAutoCardMatte() {
        return AutoCardMatte;
    }

    public static final long getAutoCardMatteElevated() {
        return AutoCardMatteElevated;
    }

    public static final long getAutoControlMatte() {
        return AutoControlMatte;
    }

    public static final long getAutoControlBorder() {
        return AutoControlBorder;
    }

    public static final long getEmberOrangePrimary() {
        return EmberOrangePrimary;
    }

    public static final long getEmberOrangeBright() {
        return EmberOrangeBright;
    }

    public static final long getEmberOrangeDeep() {
        return EmberOrangeDeep;
    }

    public static final long getEmberOrangeGlowHalo() {
        return EmberOrangeGlowHalo;
    }

    public static final long getEmberOrangeGlowSoft() {
        return EmberOrangeGlowSoft;
    }

    public static final long getEmberOrangeGlowSubtle() {
        return EmberOrangeGlowSubtle;
    }

    public static final Brush getEmberGlowButtonBrush() {
        return EmberGlowButtonBrush;
    }

    public static final long getEmeraldDepthDark() {
        return EmeraldDepthDark;
    }

    public static final long getEmeraldDepthMid() {
        return EmeraldDepthMid;
    }

    public static final long getEmeraldDepthLush() {
        return EmeraldDepthLush;
    }

    public static final long getEmeraldDepthGlow() {
        return EmeraldDepthGlow;
    }

    public static final long getEmeraldDepthMint() {
        return EmeraldDepthMint;
    }

    public static final long getEmeraldDepthSoftMint() {
        return EmeraldDepthSoftMint;
    }

    public static final long getEmeraldDepthSurface() {
        return EmeraldDepthSurface;
    }

    public static final long getEmeraldDepthSurfaceElevated() {
        return EmeraldDepthSurfaceElevated;
    }

    public static final long getPillButtonBackground() {
        return PillButtonBackground;
    }

    public static final long getPillButtonText() {
        return PillButtonText;
    }

    public static final long getPillButtonSecondaryBg() {
        return PillButtonSecondaryBg;
    }

    public static final long getPillButtonSecondaryBorder() {
        return PillButtonSecondaryBorder;
    }

    public static final long getSquircleGlassBg() {
        return SquircleGlassBg;
    }

    public static final long getSquircleGlassBorder() {
        return SquircleGlassBorder;
    }

    public static final long getSquircleGlassActiveBg() {
        return SquircleGlassActiveBg;
    }

    public static final long getSquircleGlassActiveBorder() {
        return SquircleGlassActiveBorder;
    }

    public static final Brush getGlassSpecularBorderBrush() {
        if (isAppDarkTheme()) {
            return Brush.Companion.m4116verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4281547338L)), Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4280428081L))}), 0.0f, 0.0f, 0, 14, (Object) null);
        }
        return Brush.Companion.m4116verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4292073696L)), Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4293257712L))}), 0.0f, 0.0f, 0, 14, (Object) null);
    }

    public static final long getFloatingDockBg() {
        return FloatingDockBg;
    }

    public static final long getFloatingDockBorder() {
        return FloatingDockBorder;
    }

    public static final long getDarkBackground() {
        return isAppDarkTheme() ? DarkBg : LightBg;
    }

    public static final long getDarkBackgroundMid() {
        return isAppDarkTheme() ? DarkBgMid : LightBgMid;
    }

    public static final long getDarkBackgroundTeal() {
        return isAppDarkTheme() ? DarkBgTeal : LightBgTint;
    }

    public static final long getDarkSurface() {
        return isAppDarkTheme() ? DarkSurf : LightSurf;
    }

    public static final long getDarkSurfaceElevated() {
        return isAppDarkTheme() ? DarkSurfElevated : LightSurfElevated;
    }

    public static final Brush getFadeBlackBrush() {
        return isAppDarkTheme() ? Brush.Companion.m4116verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4279177493L)), Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4279374874L)), Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4279506462L)), Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4279309080L)), Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4279177493L))}), 0.0f, 0.0f, 0, 14, (Object) null) : Brush.Companion.m4116verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4294507003L)), Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4293915382L)), Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4294507003L))}), 0.0f, 0.0f, 0, 14, (Object) null);
    }

    public static final Brush getEmeraldDepthInvertedBrush() {
        return Brush.Companion.m4116verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4149boximpl(AutoCardMatteElevated), Color.m4149boximpl(AutoCardMatte), Color.m4149boximpl(AutoCarbonBlack)}), 0.0f, 0.0f, 0, 14, (Object) null);
    }

    public static final Brush getEmeraldDepthCardBrush() {
        if (isAppDarkTheme()) {
            return Brush.Companion.m4116verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4280098857L)), Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4279835684L))}), 0.0f, 0.0f, 0, 14, (Object) null);
        }
        return Brush.Companion.m4116verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4294967295L)), Color.m4149boximpl(androidx.compose.ui.graphics.ColorKt.Color(4294244089L))}), 0.0f, 0.0f, 0, 14, (Object) null);
    }

    public static final Brush getLiquidGlassCardBrush() {
        return getEmeraldDepthCardBrush();
    }

    public static final long getLiquidGlassPrimary() {
        return isAppDarkTheme() ? AutoCardMatte : androidx.compose.ui.graphics.ColorKt.Color(4294967295L);
    }

    public static final long getLiquidGlassSecondary() {
        return isAppDarkTheme() ? AutoControlMatte : androidx.compose.ui.graphics.ColorKt.Color(4293849846L);
    }

    public static final long getLiquidGlassFloating() {
        return isAppDarkTheme() ? AutoCardMatteElevated : androidx.compose.ui.graphics.ColorKt.Color(4294967295L);
    }

    public static final long getLiquidGlassPressed() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4280954685L : 4293060848L);
    }

    public static final long getLiquidGlassHighlight() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 872370200 : 585783308);
    }

    public static final long getTealPrimary() {
        return isAppDarkTheme() ? EmberOrangePrimary : androidx.compose.ui.graphics.ColorKt.Color(4293548044L);
    }

    public static final long getTealPrimaryVariant() {
        return isAppDarkTheme() ? EmberOrangeDeep : androidx.compose.ui.graphics.ColorKt.Color(4290920716L);
    }

    public static final long getTealSecondary() {
        return isAppDarkTheme() ? EmberOrangeBright : androidx.compose.ui.graphics.ColorKt.Color(4294538006L);
    }

    public static final long getTealAccent() {
        return isAppDarkTheme() ? EmberOrangePrimary : androidx.compose.ui.graphics.ColorKt.Color(4293548044L);
    }

    public static final long getFestiveGold() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4294946874L : 4292441862L);
    }

    public static final long getTrainAmber() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4294937149L : 4293548044L);
    }

    public static final long getGlassBorderPrimary() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4280757047L : 4292271074L);
    }

    public static final long getGlassBorderSecondary() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4280296237L : 4293060332L);
    }

    public static final long getGlassBorderInteractive() {
        return isAppDarkTheme() ? EmberOrangePrimary : androidx.compose.ui.graphics.ColorKt.Color(4293548044L);
    }

    public static final long getGlassBorderInput() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4281020478L : 4291547868L);
    }

    public static final long getGlassBorderInputFocused() {
        return isAppDarkTheme() ? EmberOrangePrimary : androidx.compose.ui.graphics.ColorKt.Color(4293548044L);
    }

    public static final long getGlassBorderButton() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4281547338L : 4290758354L);
    }

    public static final long getGlassBorderControl() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4280888892L : 4291876576L);
    }

    public static final long getTextPrimary() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4294967295L : 4279177493L);
    }

    public static final long getTextSecondary() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4287534500L : 4283127139L);
    }

    public static final long getTextTertiary() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4284113266L : 4285231744L);
    }

    public static final long getVisitedGreen() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4281652121L : 4278556265L);
    }

    public static final long getMetroBlue() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4281908728L : 4278355143L);
    }

    public static final long getMetroOrange() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4294677052L : 4293548044L);
    }

    public static final long getMetroPurple() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4289170426L : 4286331629L);
    }

    public static final long getMetroGreen() {
        return androidx.compose.ui.graphics.ColorKt.Color(isAppDarkTheme() ? 4281652121L : 4278556265L);
    }

    public static final long getLightTealPrimary() {
        return LightTealPrimary;
    }

    public static final long getLightTealSecondary() {
        return LightTealSecondary;
    }

    public static final long getLightBackground() {
        return LightBackground;
    }

    public static final long getLightSurface() {
        return LightSurface;
    }

    public static final long getLightTextPrimary() {
        return LightTextPrimary;
    }

    public static final long getLightTextSecondary() {
        return LightTextSecondary;
    }

    public static final long getBorderSubtle() {
        return getGlassBorderPrimary();
    }

    public static final long getDividerSubtle() {
        return getGlassBorderSecondary();
    }
}
