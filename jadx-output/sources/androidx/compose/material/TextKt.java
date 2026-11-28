package androidx.compose.material;

import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.InlineTextContent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.TextUnit;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Text.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u000b\u001aæ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001aÜ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001aÆ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020*2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001aÒ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020*2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\u0016\b\u0002\u0010,\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0006\u0018\u00010-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00106\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00067"}, d2 = {"LocalTextStyle", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/text/TextStyle;", "getLocalTextStyle", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "ProvideTextStyle", "", "value", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Text", "text", "Landroidx/compose/ui/text/AnnotatedString;", "modifier", "Landroidx/compose/ui/Modifier;", "color", "Landroidx/compose/ui/graphics/Color;", "fontSize", "Landroidx/compose/ui/unit/TextUnit;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "letterSpacing", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "lineHeight", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "inlineContent", "", "", "Landroidx/compose/foundation/text/InlineTextContent;", "onTextLayout", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "style", "Text-IbK3jfQ", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "Text--4IGK_g", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "Text-fLXpl1I", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "material_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextKt {
    private static final ProvidableCompositionLocal<TextStyle> LocalTextStyle = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0<TextStyle>() { // from class: androidx.compose.material.TextKt$LocalTextStyle$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextStyle invoke() {
            return TypographyKt.getDefaultTextStyle();
        }
    });

    /* JADX WARN: Code duplicated, block: B:283:0x054b  */
    /* JADX INFO: renamed from: Text--4IGK_g, reason: not valid java name */
    public static final void m1719Text4IGK_g(final String text, Modifier modifier, long color, long fontSize, FontStyle fontStyle, FontWeight fontWeight, FontFamily fontFamily, long letterSpacing, TextDecoration textDecoration, TextAlign textAlign, long lineHeight, int overflow, boolean softWrap, int maxLines, int minLines, Function1<? super TextLayoutResult, Unit> function1, TextStyle style, Composer $composer, final int $changed, final int $changed1, final int i) {
        String str;
        Modifier.Companion modifier2;
        long color2;
        long fontSize2;
        final FontStyle fontStyle2;
        FontWeight fontWeight2;
        FontFamily fontFamily2;
        int $dirty;
        int $dirty1;
        int $dirty2;
        TextDecoration textDecoration2;
        int $dirty3;
        TextAlign textAlign2;
        long lineHeight2;
        long lineHeight3;
        long fontSize3;
        Function1<? super TextLayoutResult, Unit> function2;
        int minLines2;
        FontStyle fontStyle3;
        int maxLines2;
        boolean softWrap2;
        FontWeight fontWeight3;
        FontFamily fontFamily3;
        int $dirty4;
        TextStyle style2;
        final long overrideColorOrUnspecified;
        Composer $composer2;
        Composer $composer3;
        final Modifier modifier3;
        final long letterSpacing2;
        final TextDecoration textDecoration3;
        final long lineHeight4;
        final int minLines3;
        final long fontSize4;
        final int overflow2;
        final Function1<? super TextLayoutResult, Unit> function3;
        final boolean softWrap3;
        final TextAlign textAlign3;
        final int maxLines3;
        final long color3;
        final FontWeight fontWeight4;
        final FontFamily fontFamily4;
        final TextStyle style3;
        Composer $composer4 = $composer.startRestartGroup(1028090691);
        ComposerKt.sourceInformation($composer4, "C(Text)P(14,9,0:c#ui.graphics.Color,2:c#ui.unit.TextUnit,3:c#ui.text.font.FontStyle,4!1,5:c#ui.unit.TextUnit,16,15:c#ui.text.style.TextAlign,6:c#ui.unit.TextUnit,11:c#ui.text.style.TextOverflow,12)109@5711L7,128@6923L7,129@6977L7,156@7800L30,138@7204L632:Text.kt#jmzs0o");
        int $dirty5 = $changed;
        int $dirty6 = $changed1;
        if ((i & 1) != 0) {
            $dirty5 |= 6;
            str = text;
        } else if (($changed & 6) == 0) {
            str = text;
            $dirty5 |= $composer4.changed(str) ? 4 : 2;
        } else {
            str = text;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty5 |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty5 |= $composer4.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty5 |= 384;
            color2 = color;
        } else if (($changed & 384) == 0) {
            color2 = color;
            $dirty5 |= $composer4.changed(color2) ? 256 : 128;
        } else {
            color2 = color;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty5 |= 3072;
            fontSize2 = fontSize;
        } else if (($changed & 3072) == 0) {
            fontSize2 = fontSize;
            $dirty5 |= $composer4.changed(fontSize2) ? 2048 : 1024;
        } else {
            fontSize2 = fontSize;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty5 |= 24576;
            fontStyle2 = fontStyle;
        } else if (($changed & 24576) == 0) {
            fontStyle2 = fontStyle;
            $dirty5 |= $composer4.changed(fontStyle2) ? 16384 : 8192;
        } else {
            fontStyle2 = fontStyle;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            fontWeight2 = fontWeight;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            fontWeight2 = fontWeight;
            $dirty5 |= $composer4.changed(fontWeight2) ? 131072 : 65536;
        } else {
            fontWeight2 = fontWeight;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty5 |= 1572864;
            fontFamily2 = fontFamily;
        } else if (($changed & 1572864) == 0) {
            fontFamily2 = fontFamily;
            $dirty5 |= $composer4.changed(fontFamily2) ? 1048576 : 524288;
        } else {
            fontFamily2 = fontFamily;
        }
        int $dirty7 = i & 128;
        if ($dirty7 != 0) {
            $dirty = $dirty5 | 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty = $dirty5 | ($composer4.changed(letterSpacing) ? 8388608 : 4194304);
        } else {
            $dirty = $dirty5;
        }
        int $dirty8 = i & 256;
        if ($dirty8 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer4.changed(textDecoration) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int $dirty9 = i & 512;
        if ($dirty9 != 0) {
            $dirty |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty |= $composer4.changed(textAlign) ? 536870912 : 268435456;
        }
        int $dirty10 = $dirty;
        int $dirty11 = i & 1024;
        if ($dirty11 != 0) {
            $dirty6 |= 6;
        } else {
            int $dirty12 = $changed1 & 6;
            if ($dirty12 == 0) {
                $dirty6 |= $composer4.changed(lineHeight) ? 4 : 2;
            }
        }
        int $dirty13 = i & 2048;
        if ($dirty13 != 0) {
            $dirty6 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty6 |= $composer4.changed(overflow) ? 32 : 16;
        }
        int $dirty14 = $dirty6;
        int i8 = i & 4096;
        if (i8 != 0) {
            $dirty1 = $dirty14 | 384;
        } else {
            int $dirty15 = $dirty14;
            int $dirty16 = $changed1 & 384;
            if ($dirty16 == 0) {
                $dirty15 |= $composer4.changed(softWrap) ? 256 : 128;
            }
            $dirty1 = $dirty15;
        }
        int i9 = i & 8192;
        if (i9 != 0) {
            $dirty2 = $dirty1 | 3072;
        } else {
            int $dirty17 = $dirty1;
            int $dirty18 = $changed1 & 3072;
            if ($dirty18 == 0) {
                $dirty2 = $dirty17 | ($composer4.changed(maxLines) ? 2048 : 1024);
            } else {
                $dirty2 = $dirty17;
            }
        }
        int i10 = i & 16384;
        if (i10 != 0) {
            $dirty2 |= 24576;
        } else if (($changed1 & 24576) == 0) {
            $dirty2 |= $composer4.changed(minLines) ? 16384 : 8192;
        }
        int i11 = i & 32768;
        if (i11 != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty2 |= $composer4.changedInstance(function1) ? 131072 : 65536;
        }
        if (($changed1 & 1572864) == 0) {
            $dirty2 |= ((i & 65536) == 0 && $composer4.changed(style)) ? 1048576 : 524288;
        }
        if (($dirty10 & 306783379) == 306783378 && (599187 & $dirty2) == 599186 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            textAlign3 = textAlign;
            overflow2 = overflow;
            softWrap3 = softWrap;
            maxLines3 = maxLines;
            minLines3 = minLines;
            function3 = function1;
            style3 = style;
            $composer3 = $composer4;
            color3 = color2;
            fontSize4 = fontSize2;
            modifier3 = modifier2;
            fontWeight4 = fontWeight2;
            fontFamily4 = fontFamily2;
            letterSpacing2 = letterSpacing;
            textDecoration3 = textDecoration;
            lineHeight4 = lineHeight;
        } else {
            $composer4.startDefaults();
            if (($changed & 1) == 0 || $composer4.getDefaultsInvalid()) {
                if (i2 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i3 != 0) {
                    color2 = Color.INSTANCE.m4195getUnspecified0d7_KjU();
                }
                if (i4 != 0) {
                    fontSize2 = TextUnit.INSTANCE.m6826getUnspecifiedXSAIIZE();
                }
                if (i5 != 0) {
                    fontStyle2 = null;
                }
                FontWeight fontWeight5 = i6 != 0 ? null : fontWeight2;
                FontFamily fontFamily5 = i7 != 0 ? null : fontFamily2;
                long letterSpacing3 = $dirty7 != 0 ? TextUnit.INSTANCE.m6826getUnspecifiedXSAIIZE() : letterSpacing;
                TextDecoration textDecoration4 = $dirty8 != 0 ? null : textDecoration;
                TextAlign textAlign4 = $dirty9 != 0 ? null : textAlign;
                long lineHeight5 = $dirty11 != 0 ? TextUnit.INSTANCE.m6826getUnspecifiedXSAIIZE() : lineHeight;
                int overflow3 = $dirty13 != 0 ? TextOverflow.INSTANCE.m6538getClipgIe3tQ8() : overflow;
                boolean softWrap4 = i8 != 0 ? true : softWrap;
                int maxLines4 = i9 != 0 ? Integer.MAX_VALUE : maxLines;
                int minLines4 = i10 != 0 ? 1 : minLines;
                Function1<? super TextLayoutResult, Unit> function4 = i11 != 0 ? null : function1;
                if ((i & 65536) != 0) {
                    ProvidableCompositionLocal<TextStyle> providableCompositionLocal = LocalTextStyle;
                    int $dirty19 = $dirty2;
                    ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer4.consume(providableCompositionLocal);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    textDecoration2 = textDecoration4;
                    lineHeight2 = lineHeight5;
                    lineHeight3 = letterSpacing3;
                    fontSize3 = fontSize2;
                    function2 = function4;
                    minLines2 = minLines4;
                    fontStyle3 = fontStyle2;
                    maxLines2 = maxLines4;
                    softWrap2 = softWrap4;
                    fontWeight3 = fontWeight5;
                    fontFamily3 = fontFamily5;
                    style2 = (TextStyle) objConsume;
                    $dirty4 = $dirty19 & (-3670017);
                    $dirty3 = overflow3;
                    textAlign2 = textAlign4;
                } else {
                    int $dirty20 = $dirty2;
                    textDecoration2 = textDecoration4;
                    $dirty3 = overflow3;
                    textAlign2 = textAlign4;
                    lineHeight2 = lineHeight5;
                    lineHeight3 = letterSpacing3;
                    fontSize3 = fontSize2;
                    function2 = function4;
                    minLines2 = minLines4;
                    fontStyle3 = fontStyle2;
                    maxLines2 = maxLines4;
                    softWrap2 = softWrap4;
                    fontWeight3 = fontWeight5;
                    fontFamily3 = fontFamily5;
                    $dirty4 = $dirty20;
                    style2 = style;
                }
            } else {
                $composer4.skipToGroupEnd();
                if ((i & 65536) != 0) {
                    $dirty2 &= -3670017;
                }
                lineHeight3 = letterSpacing;
                textDecoration2 = textDecoration;
                textAlign2 = textAlign;
                lineHeight2 = lineHeight;
                softWrap2 = softWrap;
                style2 = style;
                fontStyle3 = fontStyle2;
                fontSize3 = fontSize2;
                fontWeight3 = fontWeight2;
                fontFamily3 = fontFamily2;
                maxLines2 = maxLines;
                minLines2 = minLines;
                function2 = function1;
                $dirty4 = $dirty2;
                $dirty3 = overflow;
            }
            $composer4.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1028090691, $dirty10, $dirty4, "androidx.compose.material.Text (Text.kt:110)");
            }
            ProvidableCompositionLocal<Color> localContentColor = ContentColorKt.getLocalContentColor();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer4.consume(localContentColor);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            long localContentColor2 = ((Color) objConsume2).m4169unboximpl();
            ProvidableCompositionLocal<Float> localContentAlpha = ContentAlphaKt.getLocalContentAlpha();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer4.consume(localContentAlpha);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            float localContentAlpha2 = ((Number) objConsume3).floatValue();
            long $this$isSpecified$iv = color2;
            if ($this$isSpecified$iv != 16) {
                overrideColorOrUnspecified = color2;
            } else {
                long $this$isSpecified$iv2 = style2.m6118getColor0d7_KjU();
                overrideColorOrUnspecified = $this$isSpecified$iv2 != 16 ? style2.m6118getColor0d7_KjU() : Color.m4157copywmQWz5c(localContentColor2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(localContentColor2) : localContentAlpha2, (14 & 2) != 0 ? Color.m4165getRedimpl(localContentColor2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(localContentColor2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(localContentColor2) : 0.0f);
            }
            int $dirty21 = $dirty4;
            TextStyle textStyleM6108mergedA7vx0o$default = TextStyle.m6108mergedA7vx0o$default(style2, 0L, fontSize3, fontWeight3, fontStyle3, null, fontFamily3, null, lineHeight3, null, null, null, 0L, textDecoration2, null, null, textAlign2 != 0 ? textAlign2.getValue() : TextAlign.INSTANCE.m6495getUnspecifiede0LSkKk(), 0, lineHeight2, null, null, 0, 0, null, null, 16609105, null);
            ComposerKt.sourceInformationMarkerStart($composer4, 1041441905, "CC(remember):Text.kt#9igjgp");
            boolean invalid$iv = $composer4.changed(overrideColorOrUnspecified);
            ColorProducer value$iv = $composer4.rememberedValue();
            if (invalid$iv) {
                $composer2 = $composer4;
            } else {
                $composer2 = $composer4;
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Composer $composer5 = $composer2;
                int overflow4 = $dirty3;
                boolean softWrap5 = softWrap2;
                int maxLines5 = maxLines2;
                int minLines5 = minLines2;
                Function1<? super TextLayoutResult, Unit> function5 = function2;
                BasicTextKt.m965BasicTextVhcvRP8(str, modifier2, textStyleM6108mergedA7vx0o$default, function5, overflow4, softWrap5, maxLines5, minLines5, (ColorProducer) value$iv, $composer5, ($dirty10 & 14) | ($dirty10 & 112) | (($dirty21 >> 6) & 7168) | (($dirty21 << 9) & 57344) | (($dirty21 << 9) & 458752) | (($dirty21 << 9) & 3670016) | (($dirty21 << 9) & 29360128), 0);
                $composer3 = $composer5;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                fontStyle2 = fontStyle3;
                letterSpacing2 = lineHeight3;
                textDecoration3 = textDecoration2;
                lineHeight4 = lineHeight2;
                minLines3 = minLines5;
                fontSize4 = fontSize3;
                overflow2 = overflow4;
                function3 = function5;
                softWrap3 = softWrap5;
                TextStyle textStyle = style2;
                textAlign3 = textAlign2;
                FontWeight fontWeight6 = fontWeight3;
                maxLines3 = maxLines5;
                color3 = color2;
                fontWeight4 = fontWeight6;
                fontFamily4 = fontFamily3;
                style3 = textStyle;
            }
            value$iv = new ColorProducer() { // from class: androidx.compose.material.TextKt$Text$1$1
                @Override // androidx.compose.ui.graphics.ColorProducer
                /* JADX INFO: renamed from: invoke-0d7_KjU */
                public final long mo1519invoke0d7_KjU() {
                    return overrideColorOrUnspecified;
                }
            };
            $composer4.updateRememberedValue(value$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Composer $composer6 = $composer2;
            int overflow5 = $dirty3;
            boolean softWrap6 = softWrap2;
            int maxLines6 = maxLines2;
            int minLines6 = minLines2;
            Function1<? super TextLayoutResult, Unit> function6 = function2;
            BasicTextKt.m965BasicTextVhcvRP8(str, modifier2, textStyleM6108mergedA7vx0o$default, function6, overflow5, softWrap6, maxLines6, minLines6, (ColorProducer) value$iv, $composer6, ($dirty10 & 14) | ($dirty10 & 112) | (($dirty21 >> 6) & 7168) | (($dirty21 << 9) & 57344) | (($dirty21 << 9) & 458752) | (($dirty21 << 9) & 3670016) | (($dirty21 << 9) & 29360128), 0);
            $composer3 = $composer6;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
            fontStyle2 = fontStyle3;
            letterSpacing2 = lineHeight3;
            textDecoration3 = textDecoration2;
            lineHeight4 = lineHeight2;
            minLines3 = minLines6;
            fontSize4 = fontSize3;
            overflow2 = overflow5;
            function3 = function6;
            softWrap3 = softWrap6;
            TextStyle textStyle2 = style2;
            textAlign3 = textAlign2;
            FontWeight fontWeight7 = fontWeight3;
            maxLines3 = maxLines6;
            color3 = color2;
            fontWeight4 = fontWeight7;
            fontFamily4 = fontFamily3;
            style3 = textStyle2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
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
                    TextKt.m1719Text4IGK_g(text, modifier3, color3, fontSize4, fontStyle2, fontWeight4, fontFamily4, letterSpacing2, textDecoration3, textAlign3, lineHeight4, overflow2, softWrap3, maxLines3, minLines3, function3, style3, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i);
                }
            });
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: PrepareForCodeGen
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 int
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.instructions.args.RegisterArg.sameCodeVar(RegisterArg.java:193)
        	at jadx.core.dex.visitors.PrepareForCodeGen.modifyArith(PrepareForCodeGen.java:242)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:88)
        */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    /* JADX INFO: renamed from: Text-fLXpl1I, reason: not valid java name */
    public static final /* synthetic */ void m1721TextfLXpl1I(final java.lang.String r43, androidx.compose.ui.Modifier r44, long r45, long r47, androidx.compose.ui.text.font.FontStyle r49, androidx.compose.ui.text.font.FontWeight r50, androidx.compose.ui.text.font.FontFamily r51, long r52, androidx.compose.ui.text.style.TextDecoration r54, androidx.compose.ui.text.style.TextAlign r55, long r56, int r58, boolean r59, int r60, kotlin.jvm.functions.Function1 r61, androidx.compose.ui.text.TextStyle r62, androidx.compose.runtime.Composer r63, final int r64, final int r65, final int r66) {
        /*
            Method dump skipped, instruction units count: 1112
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TextKt.m1721TextfLXpl1I(java.lang.String, androidx.compose.ui.Modifier, long, long, androidx.compose.ui.text.font.FontStyle, androidx.compose.ui.text.font.FontWeight, androidx.compose.ui.text.font.FontFamily, long, androidx.compose.ui.text.style.TextDecoration, androidx.compose.ui.text.style.TextAlign, long, int, boolean, int, kotlin.jvm.functions.Function1, androidx.compose.ui.text.TextStyle, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:295:0x05b9  */
    /* JADX INFO: renamed from: Text-IbK3jfQ, reason: not valid java name */
    public static final void m1720TextIbK3jfQ(final AnnotatedString text, Modifier modifier, long color, long fontSize, FontStyle fontStyle, FontWeight fontWeight, FontFamily fontFamily, long letterSpacing, TextDecoration textDecoration, TextAlign textAlign, long lineHeight, int overflow, boolean softWrap, int maxLines, int minLines, Map<String, InlineTextContent> map, Function1<? super TextLayoutResult, Unit> function1, TextStyle style, Composer $composer, final int $changed, final int $changed1, final int i) {
        AnnotatedString annotatedString;
        Modifier modifier2;
        long color2;
        long fontSize2;
        final FontStyle fontStyle2;
        FontWeight fontWeight2;
        FontFamily fontFamily2;
        int $dirty;
        int $dirty1;
        int $dirty2;
        TextDecoration textDecoration2;
        TextAlign textAlign2;
        int overflow2;
        boolean softWrap2;
        long lineHeight2;
        long letterSpacing2;
        TextStyle style2;
        long fontSize3;
        Map<String, InlineTextContent> map2;
        Function1<? super TextLayoutResult, Unit> function2;
        FontStyle fontStyle3;
        FontFamily fontFamily3;
        int minLines2;
        int minLines3;
        FontWeight fontWeight3;
        int $dirty3;
        int $dirty4;
        final long overrideColorOrUnspecified;
        Composer $composer2;
        final Modifier modifier3;
        final TextStyle style3;
        final long letterSpacing3;
        final TextDecoration textDecoration3;
        final long lineHeight3;
        final TextAlign textAlign3;
        final int minLines4;
        final Function1<? super TextLayoutResult, Unit> function3;
        final int overflow3;
        final boolean softWrap3;
        final Map<String, InlineTextContent> map3;
        final long fontSize4;
        final int maxLines2;
        final long color3;
        final FontWeight fontWeight4;
        final FontFamily fontFamily4;
        Composer $composer3 = $composer.startRestartGroup(744129681);
        ComposerKt.sourceInformation($composer3, "C(Text)P(15,10,0:c#ui.graphics.Color,2:c#ui.unit.TextUnit,3:c#ui.text.font.FontStyle,4!1,6:c#ui.unit.TextUnit,17,16:c#ui.text.style.TextAlign,7:c#ui.unit.TextUnit,12:c#ui.text.style.TextOverflow,13,8,9)280@13469L7,299@14681L7,300@14735L7,328@15590L30,309@14955L671:Text.kt#jmzs0o");
        int $dirty5 = $changed;
        int $dirty6 = $changed1;
        if ((i & 1) != 0) {
            $dirty5 |= 6;
            annotatedString = text;
        } else if (($changed & 6) == 0) {
            annotatedString = text;
            $dirty5 |= $composer3.changed(annotatedString) ? 4 : 2;
        } else {
            annotatedString = text;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty5 |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty5 |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty5 |= 384;
            color2 = color;
        } else if (($changed & 384) == 0) {
            color2 = color;
            $dirty5 |= $composer3.changed(color2) ? 256 : 128;
        } else {
            color2 = color;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty5 |= 3072;
            fontSize2 = fontSize;
        } else if (($changed & 3072) == 0) {
            fontSize2 = fontSize;
            $dirty5 |= $composer3.changed(fontSize2) ? 2048 : 1024;
        } else {
            fontSize2 = fontSize;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty5 |= 24576;
            fontStyle2 = fontStyle;
        } else if (($changed & 24576) == 0) {
            fontStyle2 = fontStyle;
            $dirty5 |= $composer3.changed(fontStyle2) ? 16384 : 8192;
        } else {
            fontStyle2 = fontStyle;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            fontWeight2 = fontWeight;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            fontWeight2 = fontWeight;
            $dirty5 |= $composer3.changed(fontWeight2) ? 131072 : 65536;
        } else {
            fontWeight2 = fontWeight;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty5 |= 1572864;
            fontFamily2 = fontFamily;
        } else if (($changed & 1572864) == 0) {
            fontFamily2 = fontFamily;
            $dirty5 |= $composer3.changed(fontFamily2) ? 1048576 : 524288;
        } else {
            fontFamily2 = fontFamily;
        }
        int $dirty7 = i & 128;
        if ($dirty7 != 0) {
            $dirty = $dirty5 | 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty = $dirty5 | ($composer3.changed(letterSpacing) ? 8388608 : 4194304);
        } else {
            $dirty = $dirty5;
        }
        int $dirty8 = i & 256;
        if ($dirty8 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changed(textDecoration) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int $dirty9 = i & 512;
        if ($dirty9 != 0) {
            $dirty |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty |= $composer3.changed(textAlign) ? 536870912 : 268435456;
        }
        int $dirty10 = $dirty;
        int $dirty11 = i & 1024;
        if ($dirty11 != 0) {
            $dirty6 |= 6;
        } else {
            int $dirty12 = $changed1 & 6;
            if ($dirty12 == 0) {
                $dirty6 |= $composer3.changed(lineHeight) ? 4 : 2;
            }
        }
        int $dirty13 = i & 2048;
        if ($dirty13 != 0) {
            $dirty6 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty6 |= $composer3.changed(overflow) ? 32 : 16;
        }
        int $dirty14 = $dirty6;
        int i8 = i & 4096;
        if (i8 != 0) {
            $dirty1 = $dirty14 | 384;
        } else {
            int $dirty15 = $dirty14;
            int $dirty16 = $changed1 & 384;
            if ($dirty16 == 0) {
                $dirty15 |= $composer3.changed(softWrap) ? 256 : 128;
            }
            $dirty1 = $dirty15;
        }
        int i9 = i & 8192;
        if (i9 != 0) {
            $dirty2 = $dirty1 | 3072;
        } else {
            int $dirty17 = $dirty1;
            int $dirty18 = $changed1 & 3072;
            if ($dirty18 == 0) {
                $dirty2 = $dirty17 | ($composer3.changed(maxLines) ? 2048 : 1024);
            } else {
                $dirty2 = $dirty17;
            }
        }
        int i10 = i & 16384;
        if (i10 != 0) {
            $dirty2 |= 24576;
        } else if (($changed1 & 24576) == 0) {
            $dirty2 |= $composer3.changed(minLines) ? 16384 : 8192;
        }
        int i11 = i & 32768;
        if (i11 != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty2 |= $composer3.changedInstance(map) ? 131072 : 65536;
        }
        int i12 = i & 65536;
        if (i12 != 0) {
            $dirty2 |= 1572864;
        } else if (($changed1 & 1572864) == 0) {
            $dirty2 |= $composer3.changedInstance(function1) ? 1048576 : 524288;
        }
        if (($changed1 & 12582912) == 0) {
            $dirty2 |= ((i & 131072) == 0 && $composer3.changed(style)) ? 8388608 : 4194304;
        }
        if (($dirty10 & 306783379) == 306783378 && (4793491 & $dirty2) == 4793490 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            textAlign3 = textAlign;
            overflow3 = overflow;
            softWrap3 = softWrap;
            maxLines2 = maxLines;
            minLines4 = minLines;
            map3 = map;
            function3 = function1;
            style3 = style;
            $dirty4 = $dirty10;
            $composer2 = $composer3;
            color3 = color2;
            fontSize4 = fontSize2;
            modifier3 = modifier2;
            fontWeight4 = fontWeight2;
            fontFamily4 = fontFamily2;
            letterSpacing3 = letterSpacing;
            textDecoration3 = textDecoration;
            lineHeight3 = lineHeight;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                if (i2 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i3 != 0) {
                    color2 = Color.INSTANCE.m4195getUnspecified0d7_KjU();
                }
                if (i4 != 0) {
                    fontSize2 = TextUnit.INSTANCE.m6826getUnspecifiedXSAIIZE();
                }
                if (i5 != 0) {
                    fontStyle2 = null;
                }
                if (i6 != 0) {
                    fontWeight2 = null;
                }
                if (i7 != 0) {
                    fontFamily2 = null;
                }
                long letterSpacing4 = $dirty7 != 0 ? TextUnit.INSTANCE.m6826getUnspecifiedXSAIIZE() : letterSpacing;
                TextDecoration textDecoration4 = $dirty8 != 0 ? null : textDecoration;
                TextAlign textAlign4 = $dirty9 != 0 ? null : textAlign;
                long lineHeight4 = $dirty11 != 0 ? TextUnit.INSTANCE.m6826getUnspecifiedXSAIIZE() : lineHeight;
                int overflow4 = $dirty13 != 0 ? TextOverflow.INSTANCE.m6538getClipgIe3tQ8() : overflow;
                boolean softWrap4 = i8 != 0 ? true : softWrap;
                int maxLines3 = i9 != 0 ? Integer.MAX_VALUE : maxLines;
                int minLines5 = i10 != 0 ? 1 : minLines;
                Map<String, InlineTextContent> mapEmptyMap = i11 != 0 ? MapsKt.emptyMap() : map;
                TextKt$Text$5 textKt$Text$5 = i12 != 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.material.TextKt$Text$5
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                        invoke2(textLayoutResult);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(TextLayoutResult it) {
                    }
                } : function1;
                if ((i & 131072) != 0) {
                    long letterSpacing5 = letterSpacing4;
                    ProvidableCompositionLocal<TextStyle> providableCompositionLocal = LocalTextStyle;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer3.consume(providableCompositionLocal);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextStyle style4 = (TextStyle) objConsume;
                    int i13 = $dirty2 & (-29360129);
                    textDecoration2 = textDecoration4;
                    softWrap2 = softWrap4;
                    lineHeight2 = lineHeight4;
                    letterSpacing2 = letterSpacing5;
                    style2 = style4;
                    textAlign2 = textAlign4;
                    FontWeight fontWeight5 = fontWeight2;
                    $dirty3 = i13;
                    overflow2 = overflow4;
                    fontSize3 = fontSize2;
                    map2 = mapEmptyMap;
                    function2 = textKt$Text$5;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    minLines2 = minLines5;
                    minLines3 = maxLines3;
                    fontWeight3 = fontWeight5;
                } else {
                    long letterSpacing6 = letterSpacing4;
                    int $dirty19 = $dirty2;
                    textDecoration2 = textDecoration4;
                    textAlign2 = textAlign4;
                    overflow2 = overflow4;
                    softWrap2 = softWrap4;
                    lineHeight2 = lineHeight4;
                    letterSpacing2 = letterSpacing6;
                    style2 = style;
                    fontSize3 = fontSize2;
                    map2 = mapEmptyMap;
                    function2 = textKt$Text$5;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    minLines2 = minLines5;
                    minLines3 = maxLines3;
                    fontWeight3 = fontWeight2;
                    $dirty3 = $dirty19;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 131072) != 0) {
                    int i14 = (-29360129) & $dirty2;
                    letterSpacing2 = letterSpacing;
                    textDecoration2 = textDecoration;
                    lineHeight2 = lineHeight;
                    overflow2 = overflow;
                    softWrap2 = softWrap;
                    minLines3 = maxLines;
                    style2 = style;
                    fontStyle3 = fontStyle2;
                    fontSize3 = fontSize2;
                    fontWeight3 = fontWeight2;
                    fontFamily3 = fontFamily2;
                    minLines2 = minLines;
                    map2 = map;
                    function2 = function1;
                    $dirty3 = i14;
                    textAlign2 = textAlign;
                } else {
                    letterSpacing2 = letterSpacing;
                    textDecoration2 = textDecoration;
                    textAlign2 = textAlign;
                    lineHeight2 = lineHeight;
                    overflow2 = overflow;
                    minLines3 = maxLines;
                    style2 = style;
                    fontStyle3 = fontStyle2;
                    fontSize3 = fontSize2;
                    fontWeight3 = fontWeight2;
                    fontFamily3 = fontFamily2;
                    minLines2 = minLines;
                    map2 = map;
                    function2 = function1;
                    $dirty3 = $dirty2;
                    softWrap2 = softWrap;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(744129681, $dirty10, $dirty3, "androidx.compose.material.Text (Text.kt:281)");
            }
            ProvidableCompositionLocal<Color> localContentColor = ContentColorKt.getLocalContentColor();
            $dirty4 = $dirty10;
            int overflow5 = overflow2;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localContentColor);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            long localContentColor2 = ((Color) objConsume2).m4169unboximpl();
            ProvidableCompositionLocal<Float> localContentAlpha = ContentAlphaKt.getLocalContentAlpha();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(localContentAlpha);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            float localContentAlpha2 = ((Number) objConsume3).floatValue();
            long $this$isSpecified$iv = color2;
            if ($this$isSpecified$iv != 16) {
                overrideColorOrUnspecified = color2;
            } else {
                long $this$isSpecified$iv2 = style2.m6118getColor0d7_KjU();
                overrideColorOrUnspecified = $this$isSpecified$iv2 != 16 ? style2.m6118getColor0d7_KjU() : Color.m4157copywmQWz5c(localContentColor2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(localContentColor2) : localContentAlpha2, (14 & 2) != 0 ? Color.m4165getRedimpl(localContentColor2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(localContentColor2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(localContentColor2) : 0.0f);
            }
            int $dirty20 = $dirty3;
            TextStyle textStyleM6108mergedA7vx0o$default = TextStyle.m6108mergedA7vx0o$default(style2, 0L, fontSize3, fontWeight3, fontStyle3, null, fontFamily3, null, letterSpacing2, null, null, null, 0L, textDecoration2, null, null, textAlign2 != 0 ? textAlign2.getValue() : TextAlign.INSTANCE.m6495getUnspecifiede0LSkKk(), 0, lineHeight2, null, null, 0, 0, null, null, 16609105, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1041691185, "CC(remember):Text.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(overrideColorOrUnspecified);
            ColorProducer value$iv = $composer3.rememberedValue();
            if (invalid$iv) {
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                boolean softWrap5 = softWrap2;
                int maxLines4 = minLines3;
                int minLines6 = minLines2;
                Map<String, InlineTextContent> map4 = map2;
                Function1<? super TextLayoutResult, Unit> function4 = function2;
                BasicTextKt.m963BasicTextRWo7tUw(annotatedString, modifier2, textStyleM6108mergedA7vx0o$default, function4, overflow5, softWrap5, maxLines4, minLines6, map4, (ColorProducer) value$iv, $composer2, ($dirty4 & 14) | ($dirty4 & 112) | (($dirty20 >> 9) & 7168) | (($dirty20 << 9) & 57344) | (($dirty20 << 9) & 458752) | (($dirty20 << 9) & 3670016) | (($dirty20 << 9) & 29360128) | (($dirty20 << 9) & 234881024), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                style3 = style2;
                fontStyle2 = fontStyle3;
                letterSpacing3 = letterSpacing2;
                textDecoration3 = textDecoration2;
                lineHeight3 = lineHeight2;
                textAlign3 = textAlign2;
                minLines4 = minLines6;
                FontFamily fontFamily5 = fontFamily3;
                function3 = function4;
                long j = fontSize3;
                overflow3 = overflow5;
                softWrap3 = softWrap5;
                map3 = map4;
                fontSize4 = j;
                FontWeight fontWeight6 = fontWeight3;
                maxLines2 = maxLines4;
                color3 = color2;
                fontWeight4 = fontWeight6;
                fontFamily4 = fontFamily5;
            }
            value$iv = new ColorProducer() { // from class: androidx.compose.material.TextKt$Text$6$1
                @Override // androidx.compose.ui.graphics.ColorProducer
                /* JADX INFO: renamed from: invoke-0d7_KjU */
                public final long mo1519invoke0d7_KjU() {
                    return overrideColorOrUnspecified;
                }
            };
            $composer3.updateRememberedValue(value$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean softWrap6 = softWrap2;
            int maxLines5 = minLines3;
            int minLines7 = minLines2;
            Map<String, InlineTextContent> map5 = map2;
            Function1<? super TextLayoutResult, Unit> function5 = function2;
            BasicTextKt.m963BasicTextRWo7tUw(annotatedString, modifier2, textStyleM6108mergedA7vx0o$default, function5, overflow5, softWrap6, maxLines5, minLines7, map5, (ColorProducer) value$iv, $composer2, ($dirty4 & 14) | ($dirty4 & 112) | (($dirty20 >> 9) & 7168) | (($dirty20 << 9) & 57344) | (($dirty20 << 9) & 458752) | (($dirty20 << 9) & 3670016) | (($dirty20 << 9) & 29360128) | (($dirty20 << 9) & 234881024), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
            style3 = style2;
            fontStyle2 = fontStyle3;
            letterSpacing3 = letterSpacing2;
            textDecoration3 = textDecoration2;
            lineHeight3 = lineHeight2;
            textAlign3 = textAlign2;
            minLines4 = minLines7;
            FontFamily fontFamily6 = fontFamily3;
            function3 = function5;
            long j2 = fontSize3;
            overflow3 = overflow5;
            softWrap3 = softWrap6;
            map3 = map5;
            fontSize4 = j2;
            FontWeight fontWeight7 = fontWeight3;
            maxLines2 = maxLines5;
            color3 = color2;
            fontWeight4 = fontWeight7;
            fontFamily4 = fontFamily6;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$7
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

                public final void invoke(Composer composer, int i15) {
                    TextKt.m1720TextIbK3jfQ(text, modifier3, color3, fontSize4, fontStyle2, fontWeight4, fontFamily4, letterSpacing3, textDecoration3, textAlign3, lineHeight3, overflow3, softWrap3, maxLines2, minLines4, map3, function3, style3, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i);
                }
            });
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: PrepareForCodeGen
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 int
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.instructions.args.RegisterArg.sameCodeVar(RegisterArg.java:193)
        	at jadx.core.dex.visitors.PrepareForCodeGen.modifyArith(PrepareForCodeGen.java:242)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:88)
        */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    /* JADX INFO: renamed from: Text--4IGK_g, reason: not valid java name */
    public static final /* synthetic */ void m1718Text4IGK_g(final androidx.compose.ui.text.AnnotatedString r43, androidx.compose.ui.Modifier r44, long r45, long r47, androidx.compose.ui.text.font.FontStyle r49, androidx.compose.ui.text.font.FontWeight r50, androidx.compose.ui.text.font.FontFamily r51, long r52, androidx.compose.ui.text.style.TextDecoration r54, androidx.compose.ui.text.style.TextAlign r55, long r56, int r58, boolean r59, int r60, java.util.Map r61, kotlin.jvm.functions.Function1 r62, androidx.compose.ui.text.TextStyle r63, androidx.compose.runtime.Composer r64, final int r65, final int r66, final int r67) {
        /*
            Method dump skipped, instruction units count: 1172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TextKt.m1718Text4IGK_g(androidx.compose.ui.text.AnnotatedString, androidx.compose.ui.Modifier, long, long, androidx.compose.ui.text.font.FontStyle, androidx.compose.ui.text.font.FontWeight, androidx.compose.ui.text.font.FontFamily, long, androidx.compose.ui.text.style.TextDecoration, androidx.compose.ui.text.style.TextAlign, long, int, boolean, int, java.util.Map, kotlin.jvm.functions.Function1, androidx.compose.ui.text.TextStyle, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final ProvidableCompositionLocal<TextStyle> getLocalTextStyle() {
        return LocalTextStyle;
    }

    public static final void ProvideTextStyle(final TextStyle value, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1772272796);
        ComposerKt.sourceInformation($composer2, "C(ProvideTextStyle)P(1)397@17792L7,398@17817L80:Text.kt#jmzs0o");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(value) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1772272796, $dirty, -1, "androidx.compose.material.ProvideTextStyle (Text.kt:396)");
            }
            ProvidableCompositionLocal<TextStyle> providableCompositionLocal = LocalTextStyle;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(providableCompositionLocal);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextStyle mergedStyle = ((TextStyle) objConsume).merge(value);
            CompositionLocalKt.CompositionLocalProvider(LocalTextStyle.provides(mergedStyle), function2, $composer2, ProvidedValue.$stable | ($dirty & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextKt.ProvideTextStyle.1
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

                public final void invoke(Composer composer, int i) {
                    TextKt.ProvideTextStyle(value, function2, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }
}
