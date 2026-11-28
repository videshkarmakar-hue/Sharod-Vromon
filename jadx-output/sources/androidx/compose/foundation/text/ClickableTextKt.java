package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ClickableText.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008c\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001av\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001e\u0010\u0017\u001a\u00020\f*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"ClickableText", "", "text", "Landroidx/compose/ui/text/AnnotatedString;", "onHover", "Lkotlin/Function1;", "", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Landroidx/compose/ui/text/TextStyle;", "softWrap", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "maxLines", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "onClick", "ClickableText-03UYbkw", "(Landroidx/compose/ui/text/AnnotatedString;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ClickableText-4YKlhWE", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "containsWithinBounds", "Landroidx/compose/ui/text/MultiParagraph;", "positionOffset", "Landroidx/compose/ui/geometry/Offset;", "containsWithinBounds-Uv8p0NA", "(Landroidx/compose/ui/text/MultiParagraph;J)Z", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ClickableTextKt {
    /* JADX WARN: Code duplicated, block: B:141:0x0260  */
    @Deprecated(message = "Use Text or BasicText and pass an AnnotatedString that contains a LinkAnnotation")
    /* JADX INFO: renamed from: ClickableText-4YKlhWE, reason: not valid java name */
    public static final void m970ClickableText4YKlhWE(final AnnotatedString text, Modifier modifier, TextStyle style, boolean softWrap, int overflow, int maxLines, Function1<? super TextLayoutResult, Unit> function1, final Function1<? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        AnnotatedString annotatedString;
        Modifier modifier2;
        TextStyle style2;
        boolean softWrap2;
        int overflow2;
        int i2;
        int maxLines2;
        final ClickableTextKt$ClickableText$1 clickableTextKt$ClickableText$1;
        Composer $composer2;
        Object value$iv;
        final Function1<? super TextLayoutResult, Unit> function3;
        final TextStyle style3;
        final boolean softWrap3;
        final int maxLines3;
        Composer $composer3 = $composer.startRestartGroup(-246609449);
        ComposerKt.sourceInformation($composer3, "C(ClickableText)P(7,1,6,5,4:c#ui.text.style.TextOverflow!1,3)84@3976L52,85@4085L184,100@4490L76,93@4275L297:ClickableText.kt#423gt5");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
            annotatedString = text;
        } else if (($changed & 6) == 0) {
            annotatedString = text;
            $dirty |= $composer3.changed(annotatedString) ? 4 : 2;
        } else {
            annotatedString = text;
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
            style2 = style;
        } else if (($changed & 384) == 0) {
            style2 = style;
            $dirty |= $composer3.changed(style2) ? 256 : 128;
        } else {
            style2 = style;
        }
        int i5 = i & 8;
        if (i5 != 0) {
            $dirty |= 3072;
            softWrap2 = softWrap;
        } else if (($changed & 3072) == 0) {
            softWrap2 = softWrap;
            $dirty |= $composer3.changed(softWrap2) ? 2048 : 1024;
        } else {
            softWrap2 = softWrap;
        }
        int i6 = i & 16;
        if (i6 != 0) {
            $dirty |= 24576;
            overflow2 = overflow;
        } else if (($changed & 24576) == 0) {
            overflow2 = overflow;
            $dirty |= $composer3.changed(overflow2) ? 16384 : 8192;
        } else {
            overflow2 = overflow;
        }
        int i7 = i & 32;
        if (i7 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i2 = maxLines;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i2 = maxLines;
            $dirty |= $composer3.changed(i2) ? 131072 : 65536;
        } else {
            i2 = maxLines;
        }
        int i8 = i & 64;
        if (i8 != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 1048576 : 524288;
        }
        if ((i & 128) != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 8388608 : 4194304;
        }
        if (($dirty & 4793491) != 4793490 || !$composer3.getSkipping()) {
            if (i3 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i4 != 0) {
                style2 = TextStyle.INSTANCE.getDefault();
            }
            if (i5 != 0) {
                softWrap2 = true;
            }
            if (i6 != 0) {
                overflow2 = TextOverflow.INSTANCE.m6538getClipgIe3tQ8();
            }
            if (i7 == 0) {
                maxLines2 = i2;
            } else {
                maxLines2 = Integer.MAX_VALUE;
            }
            if (i8 == 0) {
                clickableTextKt$ClickableText$1 = function1;
            } else {
                clickableTextKt$ClickableText$1 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                        invoke2(textLayoutResult);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(TextLayoutResult it) {
                    }
                };
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-246609449, $dirty, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1498074812, "CC(remember):ClickableText.kt#9igjgp");
            int maxLines4 = maxLines2;
            Object value$iv2 = $composer3.rememberedValue();
            TextStyle style4 = style2;
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            }
            final MutableState layoutResult = (MutableState) value$iv2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1498078432, "CC(remember):ClickableText.kt#9igjgp");
            boolean invalid$iv = (29360128 & $dirty) == 8388608;
            ClickableTextKt$ClickableText$pressIndicator$1$1 value$iv3 = $composer3.rememberedValue();
            if (invalid$iv || value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new ClickableTextKt$ClickableText$pressIndicator$1$1(layoutResult, function2, null);
                $composer3.updateRememberedValue(value$iv3);
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier pressIndicator = SuspendingPointerInputFilterKt.pointerInput(companion, function2, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv3);
            Modifier modifierThen = modifier2.then(pressIndicator);
            ComposerKt.sourceInformationMarkerStart($composer3, 1498091284, "CC(remember):ClickableText.kt#9igjgp");
            boolean invalid$iv2 = ($dirty & 3670016) == 1048576;
            Object it$iv = $composer3.rememberedValue();
            if (!invalid$iv2) {
                $composer2 = $composer3;
                if (it$iv != Composer.INSTANCE.getEmpty()) {
                    value$iv = it$iv;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                boolean softWrap4 = softWrap2;
                BasicTextKt.m963BasicTextRWo7tUw(annotatedString, modifierThen, style4, (Function1) value$iv, overflow2, softWrap4, maxLines4, 0, null, null, $composer2, ($dirty & 14) | ($dirty & 896) | (57344 & $dirty) | (458752 & ($dirty << 6)) | (($dirty << 3) & 3670016), 896);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = clickableTextKt$ClickableText$1;
                style3 = style4;
                softWrap3 = softWrap4;
                maxLines3 = maxLines4;
            } else {
                $composer2 = $composer3;
            }
            value$iv = (Function1) new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                    invoke2(textLayoutResult);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TextLayoutResult it) {
                    layoutResult.setValue(it);
                    clickableTextKt$ClickableText$1.invoke(it);
                }
            };
            $composer3.updateRememberedValue(value$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean softWrap5 = softWrap2;
            BasicTextKt.m963BasicTextRWo7tUw(annotatedString, modifierThen, style4, (Function1) value$iv, overflow2, softWrap5, maxLines4, 0, null, null, $composer2, ($dirty & 14) | ($dirty & 896) | (57344 & $dirty) | (458752 & ($dirty << 6)) | (($dirty << 3) & 3670016), 896);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = clickableTextKt$ClickableText$1;
            style3 = style4;
            softWrap3 = softWrap5;
            maxLines3 = maxLines4;
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            maxLines3 = i2;
            style3 = style2;
            softWrap3 = softWrap2;
            function3 = function1;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier3 = modifier2;
            final int overflow3 = overflow2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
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

                public final void invoke(Composer composer, int i9) {
                    ClickableTextKt.m970ClickableText4YKlhWE(text, modifier3, style3, softWrap3, overflow3, maxLines3, function3, function2, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02af  */
    /* JADX WARN: Code duplicated, block: B:149:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:160:0x0317  */
    @Deprecated(message = "Use Text or BasicText and pass an AnnotatedString that contains a LinkAnnotation")
    /* JADX INFO: renamed from: ClickableText-03UYbkw, reason: not valid java name */
    public static final void m969ClickableText03UYbkw(final AnnotatedString text, Function1<? super Integer, Unit> function1, Modifier modifier, TextStyle style, boolean softWrap, int overflow, int maxLines, Function1<? super TextLayoutResult, Unit> function2, Function1<? super Integer, Unit> function3, Composer $composer, final int $changed, final int i) {
        AnnotatedString annotatedString;
        Modifier modifier2;
        TextStyle style2;
        boolean softWrap2;
        final int overflow2;
        int maxLines2;
        int overflow3;
        final ClickableTextKt$ClickableText$4 clickableTextKt$ClickableText$4;
        Object value$iv;
        Object value$iv$iv;
        CoroutineScope coroutineScope;
        Function1<? super Integer, Unit> function4;
        Function1<? super Integer, Unit> function5;
        boolean invalid$iv;
        Object value$iv2;
        int maxLines3;
        Composer $composer2;
        final Function1<? super TextLayoutResult, Unit> function6;
        final TextStyle style3;
        final boolean softWrap3;
        Composer $composer3 = $composer.startRestartGroup(1020774372);
        ComposerKt.sourceInformation($composer3, "C(ClickableText)P(8,3,1,7,6,5:c#ui.text.style.TextOverflow!1,4)163@7538L52,164@7616L24,171@7916L413,193@8556L76,186@8335L303:ClickableText.kt#423gt5");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
            annotatedString = text;
        } else if (($changed & 6) == 0) {
            annotatedString = text;
            $dirty |= $composer3.changed(annotatedString) ? 4 : 2;
        } else {
            annotatedString = text;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            style2 = style;
        } else if (($changed & 3072) == 0) {
            style2 = style;
            $dirty |= $composer3.changed(style2) ? 2048 : 1024;
        } else {
            style2 = style;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= 24576;
            softWrap2 = softWrap;
        } else if (($changed & 24576) == 0) {
            softWrap2 = softWrap;
            $dirty |= $composer3.changed(softWrap2) ? 16384 : 8192;
        } else {
            softWrap2 = softWrap;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            overflow2 = overflow;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            overflow2 = overflow;
            $dirty |= $composer3.changed(overflow2) ? 131072 : 65536;
        } else {
            overflow2 = overflow;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty |= 1572864;
            maxLines2 = maxLines;
        } else if (($changed & 1572864) == 0) {
            maxLines2 = maxLines;
            $dirty |= $composer3.changed(maxLines2) ? 1048576 : 524288;
        } else {
            maxLines2 = maxLines;
        }
        int $dirty2 = i & 128;
        if ($dirty2 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 8388608 : 4194304;
        }
        if ((i & 256) != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int $dirty3 = $dirty;
        if ((38347923 & $dirty3) != 38347922 || !$composer3.getSkipping()) {
            if (i2 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i3 != 0) {
                style2 = TextStyle.INSTANCE.getDefault();
            }
            if (i4 != 0) {
                softWrap2 = true;
            }
            if (i5 == 0) {
                overflow3 = overflow2;
            } else {
                overflow3 = TextOverflow.INSTANCE.m6538getClipgIe3tQ8();
            }
            if (i6 != 0) {
                maxLines2 = Integer.MAX_VALUE;
            }
            if ($dirty2 == 0) {
                clickableTextKt$ClickableText$4 = function2;
            } else {
                clickableTextKt$ClickableText$4 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                        invoke2(textLayoutResult);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(TextLayoutResult it) {
                    }
                };
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1020774372, $dirty3, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1498188796, "CC(remember):ClickableText.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final MutableState layoutResult = (MutableState) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, -954363344, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            int maxLines4 = maxLines2;
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3));
                $composer3.updateRememberedValue(value$iv$iv);
            } else {
                value$iv$iv = it$iv$iv;
            }
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            CoroutineScope coroutineScope2 = wrapper$iv.getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1498201253, "CC(remember):ClickableText.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(coroutineScope2) | (($dirty3 & 112) == 32) | (($dirty3 & 234881024) == 67108864);
            Object value$iv3 = $composer3.rememberedValue();
            if (!invalid$iv2) {
                coroutineScope = coroutineScope2;
                if (value$iv3 != Composer.INSTANCE.getEmpty()) {
                    function5 = function3;
                    function4 = function1;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Modifier pointerInputModifier = SuspendingPointerInputFilterKt.pointerInput(companion, function5, function4, (Function2) value$iv3);
                TextStyle style4 = style2;
                Modifier modifierThen = modifier2.then(pointerInputModifier);
                ComposerKt.sourceInformationMarkerStart($composer3, 1498221396, "CC(remember):ClickableText.kt#9igjgp");
                if (($dirty3 & 29360128) == 8388608) {
                    invalid$iv = true;
                } else {
                    invalid$iv = false;
                }
                Object it$iv2 = $composer3.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = (Function1) new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                            invoke2(textLayoutResult);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(TextLayoutResult it) {
                            layoutResult.setValue(it);
                            clickableTextKt$ClickableText$4.invoke(it);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean softWrap4 = softWrap2;
                maxLines3 = maxLines4;
                $composer2 = $composer3;
                BasicTextKt.m963BasicTextRWo7tUw(annotatedString, modifierThen, style4, (Function1) value$iv2, overflow3, softWrap4, maxLines3, 0, null, null, $composer2, ($dirty3 & 14) | (($dirty3 >> 3) & 896) | (($dirty3 >> 3) & 57344) | (458752 & ($dirty3 << 3)) | ($dirty3 & 3670016), 896);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = clickableTextKt$ClickableText$4;
                style3 = style4;
                overflow2 = overflow3;
                softWrap3 = softWrap4;
            } else {
                coroutineScope = coroutineScope2;
            }
            function4 = function1;
            function5 = function3;
            Object value$iv4 = (Function2) new ClickableTextKt$ClickableText$pointerInputModifier$1$1(coroutineScope, function1, layoutResult, function3, null);
            value$iv3 = value$iv4;
            $composer3.updateRememberedValue(value$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier pointerInputModifier2 = SuspendingPointerInputFilterKt.pointerInput(companion, function5, function4, (Function2) value$iv3);
            TextStyle style5 = style2;
            Modifier modifierThen2 = modifier2.then(pointerInputModifier2);
            ComposerKt.sourceInformationMarkerStart($composer3, 1498221396, "CC(remember):ClickableText.kt#9igjgp");
            if (($dirty3 & 29360128) == 8388608) {
                invalid$iv = true;
            } else {
                invalid$iv = false;
            }
            Object it$iv3 = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            value$iv2 = (Function1) new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                    invoke2(textLayoutResult);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TextLayoutResult it) {
                    layoutResult.setValue(it);
                    clickableTextKt$ClickableText$4.invoke(it);
                }
            };
            $composer3.updateRememberedValue(value$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean softWrap5 = softWrap2;
            maxLines3 = maxLines4;
            $composer2 = $composer3;
            BasicTextKt.m963BasicTextRWo7tUw(annotatedString, modifierThen2, style5, (Function1) value$iv2, overflow3, softWrap5, maxLines3, 0, null, null, $composer2, ($dirty3 & 14) | (($dirty3 >> 3) & 896) | (($dirty3 >> 3) & 57344) | (458752 & ($dirty3 << 3)) | ($dirty3 & 3670016), 896);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = clickableTextKt$ClickableText$4;
            style3 = style5;
            overflow2 = overflow3;
            softWrap3 = softWrap5;
        } else {
            $composer3.skipToGroupEnd();
            function6 = function2;
            $composer2 = $composer3;
            maxLines3 = maxLines2;
            function5 = function3;
            style3 = style2;
            softWrap3 = softWrap2;
            function4 = function1;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super Integer, Unit> function7 = function4;
            final Function1<? super Integer, Unit> function8 = function5;
            final Modifier modifier3 = modifier2;
            final int maxLines5 = maxLines3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$6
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

                public final void invoke(Composer composer, int i7) {
                    ClickableTextKt.m969ClickableText03UYbkw(text, function7, modifier3, style3, softWrap3, overflow2, maxLines5, function6, function8, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer ClickableText_03UYbkw$getOffset(MutableState<TextLayoutResult> mutableState, long positionOffset) {
        MultiParagraph it;
        TextLayoutResult value = mutableState.getValue();
        if (value == null || (it = value.getMultiParagraph()) == null) {
            return null;
        }
        if (!m971containsWithinBoundsUv8p0NA(it, positionOffset)) {
            it = null;
        }
        if (it != null) {
            return Integer.valueOf(it.m5954getOffsetForPositionk4lQ0M(positionOffset));
        }
        return null;
    }

    /* JADX INFO: renamed from: containsWithinBounds-Uv8p0NA, reason: not valid java name */
    private static final boolean m971containsWithinBoundsUv8p0NA(MultiParagraph $this$containsWithinBounds_u2dUv8p0NA, long positionOffset) {
        float x = Offset.m3918getXimpl(positionOffset);
        float y = Offset.m3919getYimpl(positionOffset);
        return x > 0.0f && y >= 0.0f && x <= $this$containsWithinBounds_u2dUv8p0NA.getWidth() && y <= $this$containsWithinBounds_u2dUv8p0NA.getHeight();
    }
}
