package androidx.compose.material;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JP\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u00102\b\b\u0002\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%J×\u0001\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020\u00190*¢\u0006\u0002\b+2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0015\b\u0002\u0010/\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00100\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u00103\u001a\u0002042\u0013\b\u0002\u00105\u001a\r\u0012\u0004\u0012\u00020\u00190*¢\u0006\u0002\b+H\u0007¢\u0006\u0002\u00106Já\u0001\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020\u00190*¢\u0006\u0002\b+2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0015\b\u0002\u0010/\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00100\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\b\b\u0002\u0010!\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u00103\u001a\u0002042\u0013\b\u0002\u00105\u001a\r\u0012\u0004\u0012\u00020\u00190*¢\u0006\u0002\b+H\u0007¢\u0006\u0002\u00107JÂ\u0001\u00108\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020\u00190*¢\u0006\u0002\b+2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0015\b\u0002\u0010/\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00100\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u00103\u001a\u000204H\u0007¢\u0006\u0002\u00109JÌ\u0001\u00108\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020\u00190*¢\u0006\u0002\b+2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0015\b\u0002\u0010/\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00100\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\b\b\u0002\u0010!\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u00103\u001a\u000204H\u0007¢\u0006\u0002\u0010:Jä\u0001\u0010;\u001a\u00020 2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=2\b\b\u0002\u0010A\u001a\u00020=2\b\b\u0002\u0010B\u001a\u00020=2\b\b\u0002\u0010C\u001a\u00020=2\b\b\u0002\u0010D\u001a\u00020=2\b\b\u0002\u0010E\u001a\u00020=2\b\b\u0002\u0010F\u001a\u00020=2\b\b\u0002\u0010G\u001a\u00020=2\b\b\u0002\u0010H\u001a\u00020=2\b\b\u0002\u0010I\u001a\u00020=2\b\b\u0002\u0010J\u001a\u00020=2\b\b\u0002\u0010K\u001a\u00020=2\b\b\u0002\u0010L\u001a\u00020=2\b\b\u0002\u0010M\u001a\u00020=2\b\b\u0002\u0010N\u001a\u00020=2\b\b\u0002\u0010O\u001a\u00020=2\b\b\u0002\u0010P\u001a\u00020=2\b\b\u0002\u0010Q\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\bR\u0010SJ:\u0010T\u001a\u0002042\b\b\u0002\u0010U\u001a\u00020\u00062\b\b\u0002\u0010V\u001a\u00020\u00062\b\b\u0002\u0010W\u001a\u00020\u00062\b\b\u0002\u0010X\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\bY\u0010ZJä\u0001\u0010[\u001a\u00020 2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=2\b\b\u0002\u0010A\u001a\u00020=2\b\b\u0002\u0010\\\u001a\u00020=2\b\b\u0002\u0010]\u001a\u00020=2\b\b\u0002\u0010^\u001a\u00020=2\b\b\u0002\u0010_\u001a\u00020=2\b\b\u0002\u0010F\u001a\u00020=2\b\b\u0002\u0010G\u001a\u00020=2\b\b\u0002\u0010H\u001a\u00020=2\b\b\u0002\u0010I\u001a\u00020=2\b\b\u0002\u0010J\u001a\u00020=2\b\b\u0002\u0010K\u001a\u00020=2\b\b\u0002\u0010L\u001a\u00020=2\b\b\u0002\u0010M\u001a\u00020=2\b\b\u0002\u0010N\u001a\u00020=2\b\b\u0002\u0010O\u001a\u00020=2\b\b\u0002\u0010P\u001a\u00020=2\b\b\u0002\u0010Q\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\b`\u0010SJ:\u0010a\u001a\u0002042\b\b\u0002\u0010U\u001a\u00020\u00062\b\b\u0002\u0010W\u001a\u00020\u00062\b\b\u0002\u0010V\u001a\u00020\u00062\b\b\u0002\u0010X\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\bb\u0010ZJ:\u0010c\u001a\u0002042\b\b\u0002\u0010U\u001a\u00020\u00062\b\b\u0002\u0010V\u001a\u00020\u00062\b\b\u0002\u0010W\u001a\u00020\u00062\b\b\u0002\u0010X\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\bd\u0010ZJJ\u0010e\u001a\u00020f*\u00020f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010g\u001a\u00020\u00062\b\b\u0002\u0010h\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\bi\u0010jR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u000b\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\f\u0010\bR\u0019\u0010\r\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0015\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0016\u0010\bR\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006k"}, d2 = {"Landroidx/compose/material/TextFieldDefaults;", "", "()V", "BackgroundOpacity", "", "FocusedBorderThickness", "Landroidx/compose/ui/unit/Dp;", "getFocusedBorderThickness-D9Ej5fM", "()F", "F", "IconOpacity", "MinHeight", "getMinHeight-D9Ej5fM", "MinWidth", "getMinWidth-D9Ej5fM", "OutlinedTextFieldShape", "Landroidx/compose/ui/graphics/Shape;", "getOutlinedTextFieldShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "TextFieldShape", "getTextFieldShape", "UnfocusedBorderThickness", "getUnfocusedBorderThickness-D9Ej5fM", "UnfocusedIndicatorLineOpacity", "BorderBox", "", "enabled", "", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "colors", "Landroidx/compose/material/TextFieldColors;", "shape", "focusedBorderThickness", "unfocusedBorderThickness", "BorderBox-nbWgWpA", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "OutlinedTextFieldDecorationBox", "value", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "singleLine", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "label", "placeholder", "leadingIcon", "trailingIcon", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", OutlinedTextFieldKt.BorderId, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "TextFieldDecorationBox", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;III)V", "outlinedTextFieldColors", "textColor", "Landroidx/compose/ui/graphics/Color;", "disabledTextColor", "backgroundColor", "cursorColor", "errorCursorColor", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "outlinedTextFieldColors-dx8h9Zs", "(JJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIII)Landroidx/compose/material/TextFieldColors;", "outlinedTextFieldPadding", "start", "top", "end", "bottom", "outlinedTextFieldPadding-a9UjIt4", "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "textFieldColors", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "textFieldColors-dx8h9Zs", "textFieldWithLabelPadding", "textFieldWithLabelPadding-a9UjIt4", "textFieldWithoutLabelPadding", "textFieldWithoutLabelPadding-a9UjIt4", "indicatorLine", "Landroidx/compose/ui/Modifier;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "indicatorLine-gv0btCI", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material/TextFieldColors;FF)Landroidx/compose/ui/Modifier;", "material_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldDefaults {
    public static final int $stable = 0;
    public static final float BackgroundOpacity = 0.12f;
    public static final float IconOpacity = 0.54f;
    public static final float UnfocusedIndicatorLineOpacity = 0.42f;
    public static final TextFieldDefaults INSTANCE = new TextFieldDefaults();
    private static final float MinHeight = Dp.m6622constructorimpl(56);
    private static final float MinWidth = Dp.m6622constructorimpl(280);
    private static final float UnfocusedBorderThickness = Dp.m6622constructorimpl(1);
    private static final float FocusedBorderThickness = Dp.m6622constructorimpl(2);

    private TextFieldDefaults() {
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m1698getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m1699getMinWidthD9Ej5fM() {
        return MinWidth;
    }

    public final Shape getTextFieldShape(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, -1117199624, "C233@8406L6:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1117199624, $changed, -1, "androidx.compose.material.TextFieldDefaults.<get-TextFieldShape> (TextFieldDefaults.kt:233)");
        }
        CornerBasedShape cornerBasedShapeCopy$default = CornerBasedShape.copy$default(MaterialTheme.INSTANCE.getShapes($composer, 6).getSmall(), null, null, CornerSizeKt.getZeroCornerSize(), CornerSizeKt.getZeroCornerSize(), 3, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return cornerBasedShapeCopy$default;
    }

    public final Shape getOutlinedTextFieldShape(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 1899109048, "C242@8708L6:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1899109048, $changed, -1, "androidx.compose.material.TextFieldDefaults.<get-OutlinedTextFieldShape> (TextFieldDefaults.kt:242)");
        }
        CornerBasedShape small = MaterialTheme.INSTANCE.getShapes($composer, 6).getSmall();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return small;
    }

    /* JADX INFO: renamed from: getUnfocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m1700getUnfocusedBorderThicknessD9Ej5fM() {
        return UnfocusedBorderThickness;
    }

    /* JADX INFO: renamed from: getFocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m1697getFocusedBorderThicknessD9Ej5fM() {
        return FocusedBorderThickness;
    }

    /* JADX INFO: renamed from: indicatorLine-gv0btCI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1692indicatorLinegv0btCI$default(TextFieldDefaults textFieldDefaults, Modifier modifier, boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, float f, float f2, int i, Object obj) {
        float f3;
        float f4;
        if ((i & 16) == 0) {
            f3 = f;
        } else {
            f3 = FocusedBorderThickness;
        }
        if ((i & 32) == 0) {
            f4 = f2;
        } else {
            f4 = UnfocusedBorderThickness;
        }
        return textFieldDefaults.m1701indicatorLinegv0btCI(modifier, z, z2, interactionSource, textFieldColors, f3, f4);
    }

    /* JADX INFO: renamed from: indicatorLine-gv0btCI, reason: not valid java name */
    public final Modifier m1701indicatorLinegv0btCI(Modifier $this$indicatorLine_u2dgv0btCI, final boolean enabled, final boolean isError, final InteractionSource interactionSource, final TextFieldColors colors, final float focusedIndicatorLineThickness, final float unfocusedIndicatorLineThickness) {
        return ComposedModifierKt.composed($this$indicatorLine_u2dgv0btCI, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$indicatorLine-gv0btCI$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                invoke2(inspectorInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(InspectorInfo $this$null) {
                $this$null.setName("indicatorLine");
                $this$null.getProperties().set("enabled", Boolean.valueOf(enabled));
                $this$null.getProperties().set("isError", Boolean.valueOf(isError));
                $this$null.getProperties().set("interactionSource", interactionSource);
                $this$null.getProperties().set("colors", colors);
                $this$null.getProperties().set("focusedIndicatorLineThickness", Dp.m6620boximpl(focusedIndicatorLineThickness));
                $this$null.getProperties().set("unfocusedIndicatorLineThickness", Dp.m6620boximpl(unfocusedIndicatorLineThickness));
            }
        } : InspectableValueKt.getNoInspectorInfo(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.material.TextFieldDefaults$indicatorLine$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
                return invoke(modifier, composer, num.intValue());
            }

            public final Modifier invoke(Modifier $this$composed, Composer $composer, int $changed) {
                $composer.startReplaceGroup(1398930845);
                ComposerKt.sourceInformation($composer, "C299@11110L217:TextFieldDefaults.kt#jmzs0o");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1398930845, $changed, -1, "androidx.compose.material.TextFieldDefaults.indicatorLine.<anonymous> (TextFieldDefaults.kt:299)");
                }
                State stroke = TextFieldDefaultsKt.m1708animateBorderStrokeAsStateNuRrP5Q(enabled, isError, interactionSource, colors, focusedIndicatorLineThickness, unfocusedIndicatorLineThickness, $composer, 0);
                Modifier modifierDrawIndicatorLine = TextFieldKt.drawIndicatorLine(Modifier.INSTANCE, (BorderStroke) stroke.getValue());
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return modifierDrawIndicatorLine;
            }
        });
    }

    /* JADX INFO: renamed from: BorderBox-nbWgWpA, reason: not valid java name */
    public final void m1696BorderBoxnbWgWpA(final boolean enabled, final boolean isError, final InteractionSource interactionSource, final TextFieldColors colors, Shape shape, float focusedBorderThickness, float unfocusedBorderThickness, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean z2;
        InteractionSource interactionSource2;
        TextFieldColors textFieldColors;
        Shape shape2;
        float focusedBorderThickness2;
        float f;
        float focusedBorderThickness3;
        float unfocusedBorderThickness2;
        Composer $composer2;
        final float focusedBorderThickness4;
        final float unfocusedBorderThickness3;
        final Shape shape3;
        Composer $composer3 = $composer.startRestartGroup(943754022);
        ComposerKt.sourceInformation($composer3, "C(BorderBox)P(1,4,3!1,5,2:c#ui.unit.Dp,6:c#ui.unit.Dp)332@12464L22,336@12648L203,344@12860L47:TextFieldDefaults.kt#jmzs0o");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
            z = enabled;
        } else if (($changed & 6) == 0) {
            z = enabled;
            $dirty |= $composer3.changed(z) ? 4 : 2;
        } else {
            z = enabled;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
            z2 = isError;
        } else if (($changed & 48) == 0) {
            z2 = isError;
            $dirty |= $composer3.changed(z2) ? 32 : 16;
        } else {
            z2 = isError;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
            interactionSource2 = interactionSource;
        } else if (($changed & 384) == 0) {
            interactionSource2 = interactionSource;
            $dirty |= $composer3.changed(interactionSource2) ? 256 : 128;
        } else {
            interactionSource2 = interactionSource;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
            textFieldColors = colors;
        } else if (($changed & 3072) == 0) {
            textFieldColors = colors;
            $dirty |= $composer3.changed(textFieldColors) ? 2048 : 1024;
        } else {
            textFieldColors = colors;
        }
        if (($changed & 24576) == 0) {
            if ((i & 16) == 0) {
                shape2 = shape;
                int i2 = $composer3.changed(shape2) ? 16384 : 8192;
                $dirty |= i2;
            } else {
                shape2 = shape;
            }
            $dirty |= i2;
        } else {
            shape2 = shape;
        }
        if ((196608 & $changed) == 0) {
            if ((i & 32) == 0) {
                focusedBorderThickness2 = focusedBorderThickness;
                int i3 = $composer3.changed(focusedBorderThickness2) ? 131072 : 65536;
                $dirty |= i3;
            } else {
                focusedBorderThickness2 = focusedBorderThickness;
            }
            $dirty |= i3;
        } else {
            focusedBorderThickness2 = focusedBorderThickness;
        }
        if ((1572864 & $changed) == 0) {
            if ((i & 64) == 0) {
                f = unfocusedBorderThickness;
                int i4 = $composer3.changed(f) ? 1048576 : 524288;
                $dirty |= i4;
            } else {
                f = unfocusedBorderThickness;
            }
            $dirty |= i4;
        } else {
            f = unfocusedBorderThickness;
        }
        if ((i & 128) != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changed(this) ? 8388608 : 4194304;
        }
        if ((4793491 & $dirty) == 4793490 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            unfocusedBorderThickness3 = f;
            focusedBorderThickness4 = focusedBorderThickness2;
            shape3 = shape2;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                if ((i & 16) != 0) {
                    shape2 = getOutlinedTextFieldShape($composer3, ($dirty >> 21) & 14);
                    $dirty &= -57345;
                }
                if ((i & 32) != 0) {
                    focusedBorderThickness2 = FocusedBorderThickness;
                    $dirty &= -458753;
                }
                if ((i & 64) != 0) {
                    $dirty &= -3670017;
                    focusedBorderThickness3 = focusedBorderThickness2;
                    unfocusedBorderThickness2 = UnfocusedBorderThickness;
                } else {
                    focusedBorderThickness3 = focusedBorderThickness2;
                    unfocusedBorderThickness2 = f;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 16) != 0) {
                    $dirty &= -57345;
                }
                if ((i & 32) != 0) {
                    $dirty &= -458753;
                }
                if ((i & 64) != 0) {
                    $dirty &= -3670017;
                    focusedBorderThickness3 = focusedBorderThickness2;
                    unfocusedBorderThickness2 = f;
                } else {
                    focusedBorderThickness3 = focusedBorderThickness2;
                    unfocusedBorderThickness2 = f;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(943754022, $dirty, -1, "androidx.compose.material.TextFieldDefaults.BorderBox (TextFieldDefaults.kt:335)");
            }
            State borderStroke = TextFieldDefaultsKt.m1708animateBorderStrokeAsStateNuRrP5Q(z, z2, interactionSource2, textFieldColors, focusedBorderThickness3, unfocusedBorderThickness2, $composer3, ($dirty & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty >> 3) & 57344) | (458752 & ($dirty >> 3)));
            $composer2 = $composer3;
            BoxKt.Box(BorderKt.border(Modifier.INSTANCE, (BorderStroke) borderStroke.getValue(), shape2), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            focusedBorderThickness4 = focusedBorderThickness3;
            unfocusedBorderThickness3 = unfocusedBorderThickness2;
            shape3 = shape2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$BorderBox$1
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
                    this.$tmp0_rcvr.m1696BorderBoxnbWgWpA(enabled, isError, interactionSource, colors, shape3, focusedBorderThickness4, unfocusedBorderThickness3, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX INFO: renamed from: textFieldWithLabelPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m1694textFieldWithLabelPaddinga9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 2) != 0) {
            f2 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 4) != 0) {
            f3 = TextFieldKt.getFirstBaselineOffset();
        }
        if ((i & 8) != 0) {
            f4 = TextFieldKt.getTextFieldBottomPadding();
        }
        return textFieldDefaults.m1705textFieldWithLabelPaddinga9UjIt4(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: textFieldWithLabelPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m1705textFieldWithLabelPaddinga9UjIt4(float start, float end, float top, float bottom) {
        return PaddingKt.m666PaddingValuesa9UjIt4(start, top, end, bottom);
    }

    /* JADX INFO: renamed from: textFieldWithoutLabelPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m1695textFieldWithoutLabelPaddinga9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 2) != 0) {
            f2 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 4) != 0) {
            f3 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 8) != 0) {
            f4 = TextFieldImplKt.getTextFieldPadding();
        }
        return textFieldDefaults.m1706textFieldWithoutLabelPaddinga9UjIt4(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: textFieldWithoutLabelPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m1706textFieldWithoutLabelPaddinga9UjIt4(float start, float top, float end, float bottom) {
        return PaddingKt.m666PaddingValuesa9UjIt4(start, top, end, bottom);
    }

    /* JADX INFO: renamed from: outlinedTextFieldPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m1693outlinedTextFieldPaddinga9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 2) != 0) {
            f2 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 4) != 0) {
            f3 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 8) != 0) {
            f4 = TextFieldImplKt.getTextFieldPadding();
        }
        return textFieldDefaults.m1703outlinedTextFieldPaddinga9UjIt4(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: outlinedTextFieldPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m1703outlinedTextFieldPaddinga9UjIt4(float start, float top, float end, float bottom) {
        return PaddingKt.m666PaddingValuesa9UjIt4(start, top, end, bottom);
    }

    /* JADX INFO: renamed from: textFieldColors-dx8h9Zs, reason: not valid java name */
    public final TextFieldColors m1704textFieldColorsdx8h9Zs(long textColor, long disabledTextColor, long backgroundColor, long cursorColor, long errorCursorColor, long focusedIndicatorColor, long unfocusedIndicatorColor, long disabledIndicatorColor, long errorIndicatorColor, long leadingIconColor, long disabledLeadingIconColor, long errorLeadingIconColor, long trailingIconColor, long disabledTrailingIconColor, long errorTrailingIconColor, long focusedLabelColor, long unfocusedLabelColor, long disabledLabelColor, long errorLabelColor, long placeholderColor, long disabledPlaceholderColor, Composer $composer, int $changed, int $changed1, int $changed2, int i) {
        long textColor2;
        long backgroundColor2;
        long focusedIndicatorColor2;
        long unfocusedIndicatorColor2;
        long unfocusedIndicatorColor3;
        long disabledIndicatorColor2;
        long leadingIconColor2;
        long leadingIconColor3;
        long leadingIconColor4;
        long trailingIconColor2;
        long trailingIconColor3;
        long trailingIconColor4;
        long focusedLabelColor2;
        long unfocusedLabelColor2;
        long unfocusedLabelColor3;
        long unfocusedLabelColor4;
        long placeholderColor2;
        long disabledPlaceholderColor2;
        ComposerKt.sourceInformationMarkerStart($composer, 231892599, "C(textFieldColors)P(17:c#ui.graphics.Color,6:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color,8:c#ui.graphics.Color,13:c#ui.graphics.Color,19:c#ui.graphics.Color,2:c#ui.graphics.Color,9:c#ui.graphics.Color,15:c#ui.graphics.Color,4:c#ui.graphics.Color,11:c#ui.graphics.Color,18:c#ui.graphics.Color,7:c#ui.graphics.Color,12:c#ui.graphics.Color,14:c#ui.graphics.Color,20:c#ui.graphics.Color,3:c#ui.graphics.Color,10:c#ui.graphics.Color,16:c#ui.graphics.Color,5:c#ui.graphics.Color)395@14784L7,395@14815L7,396@14888L8,397@14946L6,398@15039L6,399@15103L6,401@15182L6,401@15223L4,403@15297L6,404@15449L8,405@15511L6,407@15585L6,408@15714L8,411@15843L6,412@15974L8,413@16039L6,415@16114L6,415@16155L4,416@16213L6,416@16248L6,417@16331L8,418@16389L6,419@16451L6,419@16486L6,420@16572L8:TextFieldDefaults.kt#jmzs0o");
        if ((i & 1) != 0) {
            ProvidableCompositionLocal<Color> localContentColor = ContentColorKt.getLocalContentColor();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localContentColor);
            ComposerKt.sourceInformationMarkerEnd($composer);
            long jM4169unboximpl = ((Color) objConsume).m4169unboximpl();
            ProvidableCompositionLocal<Float> localContentAlpha = ContentAlphaKt.getLocalContentAlpha();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer.consume(localContentAlpha);
            ComposerKt.sourceInformationMarkerEnd($composer);
            textColor2 = Color.m4157copywmQWz5c(jM4169unboximpl, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM4169unboximpl) : ((Number) objConsume2).floatValue(), (14 & 2) != 0 ? Color.m4165getRedimpl(jM4169unboximpl) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM4169unboximpl) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM4169unboximpl) : 0.0f);
        } else {
            textColor2 = textColor;
        }
        long disabledTextColor2 = (i & 2) != 0 ? Color.m4157copywmQWz5c(textColor2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textColor2) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(textColor2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textColor2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textColor2) : 0.0f) : disabledTextColor;
        if ((i & 4) != 0) {
            long jM1475getOnSurface0d7_KjU = MaterialTheme.INSTANCE.getColors($composer, 6).m1475getOnSurface0d7_KjU();
            backgroundColor2 = Color.m4157copywmQWz5c(jM1475getOnSurface0d7_KjU, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1475getOnSurface0d7_KjU) : 0.12f, (14 & 2) != 0 ? Color.m4165getRedimpl(jM1475getOnSurface0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1475getOnSurface0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1475getOnSurface0d7_KjU) : 0.0f);
        } else {
            backgroundColor2 = backgroundColor;
        }
        long cursorColor2 = (i & 8) != 0 ? MaterialTheme.INSTANCE.getColors($composer, 6).m1476getPrimary0d7_KjU() : cursorColor;
        long errorCursorColor2 = (i & 16) != 0 ? MaterialTheme.INSTANCE.getColors($composer, 6).m1470getError0d7_KjU() : errorCursorColor;
        if ((i & 32) != 0) {
            long jM1476getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors($composer, 6).m1476getPrimary0d7_KjU();
            focusedIndicatorColor2 = Color.m4157copywmQWz5c(jM1476getPrimary0d7_KjU, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1476getPrimary0d7_KjU) : ContentAlpha.INSTANCE.getHigh($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(jM1476getPrimary0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1476getPrimary0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1476getPrimary0d7_KjU) : 0.0f);
        } else {
            focusedIndicatorColor2 = focusedIndicatorColor;
        }
        if ((i & 64) != 0) {
            long jM1475getOnSurface0d7_KjU2 = MaterialTheme.INSTANCE.getColors($composer, 6).m1475getOnSurface0d7_KjU();
            unfocusedIndicatorColor2 = Color.m4157copywmQWz5c(jM1475getOnSurface0d7_KjU2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1475getOnSurface0d7_KjU2) : 0.42f, (14 & 2) != 0 ? Color.m4165getRedimpl(jM1475getOnSurface0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1475getOnSurface0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1475getOnSurface0d7_KjU2) : 0.0f);
        } else {
            unfocusedIndicatorColor2 = unfocusedIndicatorColor;
        }
        if ((i & 128) != 0) {
            long unfocusedIndicatorColor4 = unfocusedIndicatorColor2;
            unfocusedIndicatorColor3 = unfocusedIndicatorColor4;
            disabledIndicatorColor2 = Color.m4157copywmQWz5c(unfocusedIndicatorColor4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(unfocusedIndicatorColor4) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(unfocusedIndicatorColor4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(unfocusedIndicatorColor4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(unfocusedIndicatorColor4) : 0.0f);
        } else {
            unfocusedIndicatorColor3 = unfocusedIndicatorColor2;
            disabledIndicatorColor2 = disabledIndicatorColor;
        }
        long errorIndicatorColor2 = (i & 256) != 0 ? MaterialTheme.INSTANCE.getColors($composer, 6).m1470getError0d7_KjU() : errorIndicatorColor;
        if ((i & 512) != 0) {
            long jM1475getOnSurface0d7_KjU3 = MaterialTheme.INSTANCE.getColors($composer, 6).m1475getOnSurface0d7_KjU();
            leadingIconColor2 = Color.m4157copywmQWz5c(jM1475getOnSurface0d7_KjU3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1475getOnSurface0d7_KjU3) : 0.54f, (14 & 2) != 0 ? Color.m4165getRedimpl(jM1475getOnSurface0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1475getOnSurface0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1475getOnSurface0d7_KjU3) : 0.0f);
        } else {
            leadingIconColor2 = leadingIconColor;
        }
        if ((i & 1024) != 0) {
            long leadingIconColor5 = leadingIconColor2;
            leadingIconColor4 = Color.m4157copywmQWz5c(leadingIconColor5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(leadingIconColor5) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(leadingIconColor5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(leadingIconColor5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(leadingIconColor5) : 0.0f);
            leadingIconColor3 = leadingIconColor5;
        } else {
            leadingIconColor3 = leadingIconColor2;
            leadingIconColor4 = disabledLeadingIconColor;
        }
        long errorLeadingIconColor2 = (i & 2048) != 0 ? leadingIconColor3 : errorLeadingIconColor;
        if ((i & 4096) != 0) {
            long jM1475getOnSurface0d7_KjU4 = MaterialTheme.INSTANCE.getColors($composer, 6).m1475getOnSurface0d7_KjU();
            trailingIconColor2 = Color.m4157copywmQWz5c(jM1475getOnSurface0d7_KjU4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1475getOnSurface0d7_KjU4) : 0.54f, (14 & 2) != 0 ? Color.m4165getRedimpl(jM1475getOnSurface0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1475getOnSurface0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1475getOnSurface0d7_KjU4) : 0.0f);
        } else {
            trailingIconColor2 = trailingIconColor;
        }
        if ((i & 8192) != 0) {
            long trailingIconColor5 = trailingIconColor2;
            trailingIconColor4 = Color.m4157copywmQWz5c(trailingIconColor5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(trailingIconColor5) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(trailingIconColor5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(trailingIconColor5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(trailingIconColor5) : 0.0f);
            trailingIconColor3 = trailingIconColor5;
        } else {
            trailingIconColor3 = trailingIconColor2;
            trailingIconColor4 = disabledTrailingIconColor;
        }
        long errorTrailingIconColor2 = (i & 16384) != 0 ? MaterialTheme.INSTANCE.getColors($composer, 6).m1470getError0d7_KjU() : errorTrailingIconColor;
        if ((32768 & i) != 0) {
            long jM1476getPrimary0d7_KjU2 = MaterialTheme.INSTANCE.getColors($composer, 6).m1476getPrimary0d7_KjU();
            focusedLabelColor2 = Color.m4157copywmQWz5c(jM1476getPrimary0d7_KjU2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1476getPrimary0d7_KjU2) : ContentAlpha.INSTANCE.getHigh($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(jM1476getPrimary0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1476getPrimary0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1476getPrimary0d7_KjU2) : 0.0f);
        } else {
            focusedLabelColor2 = focusedLabelColor;
        }
        if ((65536 & i) != 0) {
            long jM1475getOnSurface0d7_KjU5 = MaterialTheme.INSTANCE.getColors($composer, 6).m1475getOnSurface0d7_KjU();
            unfocusedLabelColor2 = Color.m4157copywmQWz5c(jM1475getOnSurface0d7_KjU5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1475getOnSurface0d7_KjU5) : ContentAlpha.INSTANCE.getMedium($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(jM1475getOnSurface0d7_KjU5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1475getOnSurface0d7_KjU5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1475getOnSurface0d7_KjU5) : 0.0f);
        } else {
            unfocusedLabelColor2 = unfocusedLabelColor;
        }
        if ((131072 & i) != 0) {
            long unfocusedLabelColor5 = unfocusedLabelColor2;
            unfocusedLabelColor4 = Color.m4157copywmQWz5c(unfocusedLabelColor5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(unfocusedLabelColor5) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(unfocusedLabelColor5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(unfocusedLabelColor5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(unfocusedLabelColor5) : 0.0f);
            unfocusedLabelColor3 = unfocusedLabelColor5;
        } else {
            unfocusedLabelColor3 = unfocusedLabelColor2;
            unfocusedLabelColor4 = disabledLabelColor;
        }
        long errorLabelColor2 = (262144 & i) != 0 ? MaterialTheme.INSTANCE.getColors($composer, 6).m1470getError0d7_KjU() : errorLabelColor;
        if ((524288 & i) != 0) {
            long jM1475getOnSurface0d7_KjU6 = MaterialTheme.INSTANCE.getColors($composer, 6).m1475getOnSurface0d7_KjU();
            placeholderColor2 = Color.m4157copywmQWz5c(jM1475getOnSurface0d7_KjU6, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1475getOnSurface0d7_KjU6) : ContentAlpha.INSTANCE.getMedium($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(jM1475getOnSurface0d7_KjU6) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1475getOnSurface0d7_KjU6) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1475getOnSurface0d7_KjU6) : 0.0f);
        } else {
            placeholderColor2 = placeholderColor;
        }
        if ((i & 1048576) != 0) {
            long placeholderColor3 = placeholderColor2;
            disabledPlaceholderColor2 = Color.m4157copywmQWz5c(placeholderColor3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(placeholderColor3) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(placeholderColor3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(placeholderColor3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(placeholderColor3) : 0.0f);
        } else {
            disabledPlaceholderColor2 = disabledPlaceholderColor;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(231892599, $changed, $changed1, "androidx.compose.material.TextFieldDefaults.textFieldColors (TextFieldDefaults.kt:422)");
        }
        long unfocusedIndicatorColor5 = unfocusedIndicatorColor3;
        long unfocusedIndicatorColor6 = errorIndicatorColor2;
        DefaultTextFieldColors defaultTextFieldColors = new DefaultTextFieldColors(textColor2, disabledTextColor2, cursorColor2, errorCursorColor2, focusedIndicatorColor2, unfocusedIndicatorColor5, unfocusedIndicatorColor6, disabledIndicatorColor2, leadingIconColor3, leadingIconColor4, errorLeadingIconColor2, trailingIconColor3, trailingIconColor4, errorTrailingIconColor2, backgroundColor2, focusedLabelColor2, unfocusedLabelColor3, unfocusedLabelColor4, errorLabelColor2, placeholderColor2, disabledPlaceholderColor2, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return defaultTextFieldColors;
    }

    /* JADX INFO: renamed from: outlinedTextFieldColors-dx8h9Zs, reason: not valid java name */
    public final TextFieldColors m1702outlinedTextFieldColorsdx8h9Zs(long textColor, long disabledTextColor, long backgroundColor, long cursorColor, long errorCursorColor, long focusedBorderColor, long unfocusedBorderColor, long disabledBorderColor, long errorBorderColor, long leadingIconColor, long disabledLeadingIconColor, long errorLeadingIconColor, long trailingIconColor, long disabledTrailingIconColor, long errorTrailingIconColor, long focusedLabelColor, long unfocusedLabelColor, long disabledLabelColor, long errorLabelColor, long placeholderColor, long disabledPlaceholderColor, Composer $composer, int $changed, int $changed1, int $changed2, int i) {
        long textColor2;
        long focusedBorderColor2;
        long unfocusedBorderColor2;
        long unfocusedBorderColor3;
        long disabledBorderColor2;
        long leadingIconColor2;
        long leadingIconColor3;
        long leadingIconColor4;
        long trailingIconColor2;
        long trailingIconColor3;
        long trailingIconColor4;
        long focusedLabelColor2;
        long unfocusedLabelColor2;
        long unfocusedLabelColor3;
        long unfocusedLabelColor4;
        long placeholderColor2;
        long disabledPlaceholderColor2;
        ComposerKt.sourceInformationMarkerStart($composer, 1762667317, "C(outlinedTextFieldColors)P(17:c#ui.graphics.Color,6:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color,9:c#ui.graphics.Color,13:c#ui.graphics.Color,19:c#ui.graphics.Color,2:c#ui.graphics.Color,8:c#ui.graphics.Color,15:c#ui.graphics.Color,4:c#ui.graphics.Color,11:c#ui.graphics.Color,18:c#ui.graphics.Color,7:c#ui.graphics.Color,12:c#ui.graphics.Color,14:c#ui.graphics.Color,20:c#ui.graphics.Color,3:c#ui.graphics.Color,10:c#ui.graphics.Color,16:c#ui.graphics.Color,5:c#ui.graphics.Color)453@18100L7,453@18131L7,454@18204L8,456@18310L6,457@18374L6,459@18450L6,459@18491L4,461@18562L6,461@18605L8,462@18700L8,463@18759L6,465@18833L6,466@18962L8,469@19091L6,470@19222L8,471@19287L6,473@19362L6,473@19403L4,474@19461L6,474@19496L6,475@19579L8,476@19637L6,477@19699L6,477@19734L6,478@19820L8:TextFieldDefaults.kt#jmzs0o");
        if ((i & 1) != 0) {
            ProvidableCompositionLocal<Color> localContentColor = ContentColorKt.getLocalContentColor();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localContentColor);
            ComposerKt.sourceInformationMarkerEnd($composer);
            long jM4169unboximpl = ((Color) objConsume).m4169unboximpl();
            ProvidableCompositionLocal<Float> localContentAlpha = ContentAlphaKt.getLocalContentAlpha();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer.consume(localContentAlpha);
            ComposerKt.sourceInformationMarkerEnd($composer);
            textColor2 = Color.m4157copywmQWz5c(jM4169unboximpl, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM4169unboximpl) : ((Number) objConsume2).floatValue(), (14 & 2) != 0 ? Color.m4165getRedimpl(jM4169unboximpl) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM4169unboximpl) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM4169unboximpl) : 0.0f);
        } else {
            textColor2 = textColor;
        }
        long disabledTextColor2 = (i & 2) != 0 ? Color.m4157copywmQWz5c(textColor2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textColor2) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(textColor2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textColor2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textColor2) : 0.0f) : disabledTextColor;
        long backgroundColor2 = (i & 4) != 0 ? Color.INSTANCE.m4194getTransparent0d7_KjU() : backgroundColor;
        long cursorColor2 = (i & 8) != 0 ? MaterialTheme.INSTANCE.getColors($composer, 6).m1476getPrimary0d7_KjU() : cursorColor;
        long errorCursorColor2 = (i & 16) != 0 ? MaterialTheme.INSTANCE.getColors($composer, 6).m1470getError0d7_KjU() : errorCursorColor;
        if ((i & 32) != 0) {
            long jM1476getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors($composer, 6).m1476getPrimary0d7_KjU();
            focusedBorderColor2 = Color.m4157copywmQWz5c(jM1476getPrimary0d7_KjU, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1476getPrimary0d7_KjU) : ContentAlpha.INSTANCE.getHigh($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(jM1476getPrimary0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1476getPrimary0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1476getPrimary0d7_KjU) : 0.0f);
        } else {
            focusedBorderColor2 = focusedBorderColor;
        }
        if ((i & 64) != 0) {
            long jM1475getOnSurface0d7_KjU = MaterialTheme.INSTANCE.getColors($composer, 6).m1475getOnSurface0d7_KjU();
            unfocusedBorderColor2 = Color.m4157copywmQWz5c(jM1475getOnSurface0d7_KjU, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1475getOnSurface0d7_KjU) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(jM1475getOnSurface0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1475getOnSurface0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1475getOnSurface0d7_KjU) : 0.0f);
        } else {
            unfocusedBorderColor2 = unfocusedBorderColor;
        }
        if ((i & 128) != 0) {
            long unfocusedBorderColor4 = unfocusedBorderColor2;
            unfocusedBorderColor3 = unfocusedBorderColor4;
            disabledBorderColor2 = Color.m4157copywmQWz5c(unfocusedBorderColor4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(unfocusedBorderColor4) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(unfocusedBorderColor4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(unfocusedBorderColor4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(unfocusedBorderColor4) : 0.0f);
        } else {
            unfocusedBorderColor3 = unfocusedBorderColor2;
            disabledBorderColor2 = disabledBorderColor;
        }
        long errorBorderColor2 = (i & 256) != 0 ? MaterialTheme.INSTANCE.getColors($composer, 6).m1470getError0d7_KjU() : errorBorderColor;
        if ((i & 512) != 0) {
            long jM1475getOnSurface0d7_KjU2 = MaterialTheme.INSTANCE.getColors($composer, 6).m1475getOnSurface0d7_KjU();
            leadingIconColor2 = Color.m4157copywmQWz5c(jM1475getOnSurface0d7_KjU2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1475getOnSurface0d7_KjU2) : 0.54f, (14 & 2) != 0 ? Color.m4165getRedimpl(jM1475getOnSurface0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1475getOnSurface0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1475getOnSurface0d7_KjU2) : 0.0f);
        } else {
            leadingIconColor2 = leadingIconColor;
        }
        if ((i & 1024) != 0) {
            long leadingIconColor5 = leadingIconColor2;
            leadingIconColor4 = Color.m4157copywmQWz5c(leadingIconColor5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(leadingIconColor5) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(leadingIconColor5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(leadingIconColor5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(leadingIconColor5) : 0.0f);
            leadingIconColor3 = leadingIconColor5;
        } else {
            leadingIconColor3 = leadingIconColor2;
            leadingIconColor4 = disabledLeadingIconColor;
        }
        long errorLeadingIconColor2 = (i & 2048) != 0 ? leadingIconColor3 : errorLeadingIconColor;
        if ((i & 4096) != 0) {
            long jM1475getOnSurface0d7_KjU3 = MaterialTheme.INSTANCE.getColors($composer, 6).m1475getOnSurface0d7_KjU();
            trailingIconColor2 = Color.m4157copywmQWz5c(jM1475getOnSurface0d7_KjU3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1475getOnSurface0d7_KjU3) : 0.54f, (14 & 2) != 0 ? Color.m4165getRedimpl(jM1475getOnSurface0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1475getOnSurface0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1475getOnSurface0d7_KjU3) : 0.0f);
        } else {
            trailingIconColor2 = trailingIconColor;
        }
        if ((i & 8192) != 0) {
            long trailingIconColor5 = trailingIconColor2;
            trailingIconColor4 = Color.m4157copywmQWz5c(trailingIconColor5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(trailingIconColor5) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(trailingIconColor5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(trailingIconColor5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(trailingIconColor5) : 0.0f);
            trailingIconColor3 = trailingIconColor5;
        } else {
            trailingIconColor3 = trailingIconColor2;
            trailingIconColor4 = disabledTrailingIconColor;
        }
        long errorTrailingIconColor2 = (i & 16384) != 0 ? MaterialTheme.INSTANCE.getColors($composer, 6).m1470getError0d7_KjU() : errorTrailingIconColor;
        if ((32768 & i) != 0) {
            long jM1476getPrimary0d7_KjU2 = MaterialTheme.INSTANCE.getColors($composer, 6).m1476getPrimary0d7_KjU();
            focusedLabelColor2 = Color.m4157copywmQWz5c(jM1476getPrimary0d7_KjU2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1476getPrimary0d7_KjU2) : ContentAlpha.INSTANCE.getHigh($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(jM1476getPrimary0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1476getPrimary0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1476getPrimary0d7_KjU2) : 0.0f);
        } else {
            focusedLabelColor2 = focusedLabelColor;
        }
        if ((65536 & i) != 0) {
            long jM1475getOnSurface0d7_KjU4 = MaterialTheme.INSTANCE.getColors($composer, 6).m1475getOnSurface0d7_KjU();
            unfocusedLabelColor2 = Color.m4157copywmQWz5c(jM1475getOnSurface0d7_KjU4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1475getOnSurface0d7_KjU4) : ContentAlpha.INSTANCE.getMedium($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(jM1475getOnSurface0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1475getOnSurface0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1475getOnSurface0d7_KjU4) : 0.0f);
        } else {
            unfocusedLabelColor2 = unfocusedLabelColor;
        }
        if ((131072 & i) != 0) {
            long unfocusedLabelColor5 = unfocusedLabelColor2;
            unfocusedLabelColor4 = Color.m4157copywmQWz5c(unfocusedLabelColor5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(unfocusedLabelColor5) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(unfocusedLabelColor5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(unfocusedLabelColor5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(unfocusedLabelColor5) : 0.0f);
            unfocusedLabelColor3 = unfocusedLabelColor5;
        } else {
            unfocusedLabelColor3 = unfocusedLabelColor2;
            unfocusedLabelColor4 = disabledLabelColor;
        }
        long errorLabelColor2 = (262144 & i) != 0 ? MaterialTheme.INSTANCE.getColors($composer, 6).m1470getError0d7_KjU() : errorLabelColor;
        if ((524288 & i) != 0) {
            long jM1475getOnSurface0d7_KjU5 = MaterialTheme.INSTANCE.getColors($composer, 6).m1475getOnSurface0d7_KjU();
            placeholderColor2 = Color.m4157copywmQWz5c(jM1475getOnSurface0d7_KjU5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(jM1475getOnSurface0d7_KjU5) : ContentAlpha.INSTANCE.getMedium($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(jM1475getOnSurface0d7_KjU5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(jM1475getOnSurface0d7_KjU5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(jM1475getOnSurface0d7_KjU5) : 0.0f);
        } else {
            placeholderColor2 = placeholderColor;
        }
        if ((i & 1048576) != 0) {
            long placeholderColor3 = placeholderColor2;
            disabledPlaceholderColor2 = Color.m4157copywmQWz5c(placeholderColor3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(placeholderColor3) : ContentAlpha.INSTANCE.getDisabled($composer, 6), (14 & 2) != 0 ? Color.m4165getRedimpl(placeholderColor3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(placeholderColor3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(placeholderColor3) : 0.0f);
        } else {
            disabledPlaceholderColor2 = disabledPlaceholderColor;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1762667317, $changed, $changed1, "androidx.compose.material.TextFieldDefaults.outlinedTextFieldColors (TextFieldDefaults.kt:480)");
        }
        long unfocusedBorderColor5 = unfocusedBorderColor3;
        long unfocusedBorderColor6 = errorBorderColor2;
        DefaultTextFieldColors defaultTextFieldColors = new DefaultTextFieldColors(textColor2, disabledTextColor2, cursorColor2, errorCursorColor2, focusedBorderColor2, unfocusedBorderColor5, unfocusedBorderColor6, disabledBorderColor2, leadingIconColor3, leadingIconColor4, errorLeadingIconColor2, trailingIconColor3, trailingIconColor4, errorTrailingIconColor2, backgroundColor2, focusedLabelColor2, unfocusedLabelColor3, unfocusedLabelColor4, errorLabelColor2, placeholderColor2, disabledPlaceholderColor2, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return defaultTextFieldColors;
    }

    public final void TextFieldDecorationBox(final String value, final Function2<? super Composer, ? super Integer, Unit> function2, final boolean enabled, final boolean singleLine, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean isError, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, Shape shape, TextFieldColors colors, PaddingValues contentPadding, Composer $composer, final int $changed, final int $changed1, int i) {
        boolean z;
        Function2<? super Composer, ? super Integer, Unit> function7;
        Shape shape2;
        Composer $composer2;
        int $dirty;
        TextFieldColors colors2;
        PaddingValues contentPadding2;
        boolean isError2;
        TextFieldColors colors3;
        int $dirty1;
        final Function2<? super Composer, ? super Integer, Unit> function8;
        final Function2<? super Composer, ? super Integer, Unit> function9;
        final Function2<? super Composer, ? super Integer, Unit> function10;
        final Function2<? super Composer, ? super Integer, Unit> function11;
        Shape shape3;
        int $dirty2;
        final boolean isError3;
        final PaddingValues contentPadding3;
        final Shape shape4;
        final TextFieldColors colors4;
        int i2 = i;
        Composer $composer3 = $composer.startRestartGroup(-1391531252);
        ComposerKt.sourceInformation($composer3, "C(TextFieldDecorationBox)P(12,3,2,10,13,4,5,6,8,7,11,9)573@25758L14,574@25808L17,582@26042L624:TextFieldDefaults.kt#jmzs0o");
        int $dirty3 = $changed;
        int $dirty4 = $changed1;
        if ((i2 & 1) != 0) {
            $dirty3 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty3 |= $composer3.changed(value) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            $dirty3 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty3 |= $composer3.changedInstance(function2) ? 32 : 16;
        }
        int i3 = 128;
        if ((i2 & 4) != 0) {
            $dirty3 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty3 |= $composer3.changed(enabled) ? 256 : 128;
        }
        int i4 = 1024;
        if ((i2 & 8) != 0) {
            $dirty3 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty3 |= $composer3.changed(singleLine) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            $dirty3 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty3 |= $composer3.changed(visualTransformation) ? 16384 : 8192;
        }
        if ((i2 & 32) != 0) {
            $dirty3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty3 |= $composer3.changed(interactionSource) ? 131072 : 65536;
        }
        int i5 = i2 & 64;
        if (i5 != 0) {
            $dirty3 |= 1572864;
            z = isError;
        } else if (($changed & 1572864) == 0) {
            z = isError;
            $dirty3 |= $composer3.changed(z) ? 1048576 : 524288;
        } else {
            z = isError;
        }
        int i6 = i2 & 128;
        if (i6 != 0) {
            $dirty3 |= 12582912;
            function7 = function3;
        } else if (($changed & 12582912) == 0) {
            function7 = function3;
            $dirty3 |= $composer3.changedInstance(function7) ? 8388608 : 4194304;
        } else {
            function7 = function3;
        }
        int i7 = i2 & 256;
        if (i7 != 0) {
            $dirty3 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty3 |= $composer3.changedInstance(function4) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i8 = i2 & 512;
        if (i8 != 0) {
            $dirty3 |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty3 |= $composer3.changedInstance(function5) ? 536870912 : 268435456;
        }
        int i9 = i2 & 1024;
        if (i9 != 0) {
            $dirty4 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty4 |= $composer3.changedInstance(function6) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty4 |= ((i2 & 2048) == 0 && $composer3.changed(shape)) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            if ((i2 & 4096) == 0 && $composer3.changed(colors)) {
                i3 = 256;
            }
            $dirty4 |= i3;
        }
        if (($changed1 & 3072) == 0) {
            if ((i2 & 8192) == 0 && $composer3.changed(contentPadding)) {
                i4 = 2048;
            }
            $dirty4 |= i4;
        }
        if ((i2 & 16384) != 0) {
            $dirty4 |= 24576;
        } else if (($changed1 & 24576) == 0) {
            $dirty4 |= $composer3.changed(this) ? 16384 : 8192;
        }
        if ((306783379 & $dirty3) == 306783378 && ($dirty4 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function10 = function5;
            function11 = function6;
            colors4 = colors;
            contentPadding3 = contentPadding;
            $composer2 = $composer3;
            $dirty2 = $dirty3;
            isError3 = z;
            function8 = function7;
            function9 = function4;
            shape4 = shape;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                boolean isError4 = i5 != 0 ? false : z;
                Function2<? super Composer, ? super Integer, Unit> function12 = i6 != 0 ? null : function7;
                Function2<? super Composer, ? super Integer, Unit> function13 = i7 != 0 ? null : function4;
                Function2<? super Composer, ? super Integer, Unit> function14 = i8 != 0 ? null : function5;
                Function2<? super Composer, ? super Integer, Unit> function15 = i9 != 0 ? null : function6;
                if ((i2 & 2048) != 0) {
                    Shape shape5 = getTextFieldShape($composer3, ($dirty4 >> 12) & 14);
                    $dirty4 &= -113;
                    shape2 = shape5;
                } else {
                    shape2 = shape;
                }
                if ((i2 & 4096) != 0) {
                    $dirty = $dirty3;
                    colors2 = m1704textFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer3, 0, 0, ($dirty4 >> 9) & 112, 2097151);
                    $composer2 = $composer3;
                    $dirty4 &= -897;
                } else {
                    $composer2 = $composer3;
                    $dirty = $dirty3;
                    colors2 = colors;
                }
                i2 = i;
                if ((i2 & 8192) != 0) {
                    isError2 = isError4;
                    contentPadding2 = function12 == null ? m1695textFieldWithoutLabelPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : m1694textFieldWithLabelPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    $dirty1 = $dirty4 & (-7169);
                    colors3 = colors2;
                    function8 = function12;
                    function9 = function13;
                    function10 = function14;
                    function11 = function15;
                    shape3 = shape2;
                } else {
                    contentPadding2 = contentPadding;
                    isError2 = isError4;
                    colors3 = colors2;
                    $dirty1 = $dirty4;
                    function8 = function12;
                    function9 = function13;
                    function10 = function14;
                    function11 = function15;
                    shape3 = shape2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i2 & 2048) != 0) {
                    $dirty4 &= -113;
                }
                if ((i2 & 4096) != 0) {
                    $dirty4 &= -897;
                }
                if ((i2 & 8192) != 0) {
                    $dirty1 = $dirty4 & (-7169);
                    function10 = function5;
                    function11 = function6;
                    shape3 = shape;
                    colors3 = colors;
                    contentPadding2 = contentPadding;
                    $composer2 = $composer3;
                    $dirty = $dirty3;
                    isError2 = z;
                    function8 = function7;
                    function9 = function4;
                } else {
                    function10 = function5;
                    function11 = function6;
                    shape3 = shape;
                    colors3 = colors;
                    contentPadding2 = contentPadding;
                    $composer2 = $composer3;
                    $dirty = $dirty3;
                    $dirty1 = $dirty4;
                    isError2 = z;
                    function8 = function7;
                    function9 = function4;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                $dirty2 = $dirty;
                ComposerKt.traceEventStart(-1391531252, $dirty2, $dirty1, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
            } else {
                $dirty2 = $dirty;
            }
            TextFieldImplKt.CommonDecorationBox(TextFieldType.Filled, value, function2, visualTransformation, function8, function9, function10, function11, singleLine, enabled, isError2, interactionSource, contentPadding2, shape3, colors3, null, $composer2, (($dirty2 << 3) & 112) | 6 | (($dirty2 << 3) & 896) | (($dirty2 >> 3) & 7168) | (($dirty2 >> 9) & 57344) | (($dirty2 >> 9) & 458752) | (($dirty2 >> 9) & 3670016) | (($dirty1 << 21) & 29360128) | (($dirty2 << 15) & 234881024) | (($dirty2 << 21) & 1879048192), (($dirty2 >> 18) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (($dirty2 >> 12) & 112) | (($dirty1 >> 3) & 896) | (($dirty1 << 6) & 7168) | (($dirty1 << 6) & 57344));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            isError3 = isError2;
            contentPadding3 = contentPadding2;
            shape4 = shape3;
            colors4 = colors3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final int i10 = i2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox.1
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

                public final void invoke(Composer composer, int i11) {
                    TextFieldDefaults.this.TextFieldDecorationBox(value, function2, enabled, singleLine, visualTransformation, interactionSource, isError3, function8, function9, function10, function11, shape4, colors4, contentPadding3, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i10);
                }
            });
        }
    }

    public final void OutlinedTextFieldDecorationBox(final String value, final Function2<? super Composer, ? super Integer, Unit> function2, final boolean enabled, final boolean singleLine, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean isError, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, Shape shape, TextFieldColors colors, PaddingValues contentPadding, Function2<? super Composer, ? super Integer, Unit> function7, Composer $composer, final int $changed, final int $changed1, int i) {
        boolean z;
        Function2<? super Composer, ? super Integer, Unit> function8;
        Shape shape2;
        int i2;
        Composer $composer2;
        int $dirty;
        TextFieldColors colors2;
        PaddingValues contentPadding2;
        Function2<? super Composer, ? super Integer, Unit> function2RememberComposableLambda;
        PaddingValues contentPadding3;
        TextFieldColors colors3;
        Shape shape3;
        int $dirty1;
        boolean isError2;
        final Function2<? super Composer, ? super Integer, Unit> function9;
        final Function2<? super Composer, ? super Integer, Unit> function10;
        final Function2<? super Composer, ? super Integer, Unit> function11;
        final Function2<? super Composer, ? super Integer, Unit> function12;
        int $dirty2;
        Composer $composer3;
        final boolean isError3;
        final PaddingValues contentPadding4;
        final Shape shape4;
        final TextFieldColors colors4;
        final Function2<? super Composer, ? super Integer, Unit> function13;
        int i3 = i;
        Composer $composer4 = $composer.startRestartGroup(-920823490);
        ComposerKt.sourceInformation($composer4, "C(OutlinedTextFieldDecorationBox)P(13,4,3,11,14,5,6,7,9,8,12,10,1,2)669@31256L22,670@31314L25,672@31450L85,676@31552L628:TextFieldDefaults.kt#jmzs0o");
        int $dirty3 = $changed;
        int $dirty4 = $changed1;
        if ((i3 & 1) != 0) {
            $dirty3 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty3 |= $composer4.changed(value) ? 4 : 2;
        }
        if ((i3 & 2) != 0) {
            $dirty3 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty3 |= $composer4.changedInstance(function2) ? 32 : 16;
        }
        int i4 = 128;
        if ((i3 & 4) != 0) {
            $dirty3 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty3 |= $composer4.changed(enabled) ? 256 : 128;
        }
        int i5 = 1024;
        if ((i3 & 8) != 0) {
            $dirty3 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty3 |= $composer4.changed(singleLine) ? 2048 : 1024;
        }
        if ((i3 & 16) != 0) {
            $dirty3 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty3 |= $composer4.changed(visualTransformation) ? 16384 : 8192;
        }
        if ((i3 & 32) != 0) {
            $dirty3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty3 |= $composer4.changed(interactionSource) ? 131072 : 65536;
        }
        int i6 = i3 & 64;
        if (i6 != 0) {
            $dirty3 |= 1572864;
            z = isError;
        } else if (($changed & 1572864) == 0) {
            z = isError;
            $dirty3 |= $composer4.changed(z) ? 1048576 : 524288;
        } else {
            z = isError;
        }
        int i7 = i3 & 128;
        if (i7 != 0) {
            $dirty3 |= 12582912;
            function8 = function3;
        } else if (($changed & 12582912) == 0) {
            function8 = function3;
            $dirty3 |= $composer4.changedInstance(function8) ? 8388608 : 4194304;
        } else {
            function8 = function3;
        }
        int i8 = i3 & 256;
        if (i8 != 0) {
            $dirty3 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty3 |= $composer4.changedInstance(function4) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i9 = i3 & 512;
        if (i9 != 0) {
            $dirty3 |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty3 |= $composer4.changedInstance(function5) ? 536870912 : 268435456;
        }
        int i10 = i3 & 1024;
        if (i10 != 0) {
            $dirty4 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty4 |= $composer4.changedInstance(function6) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty4 |= ((i3 & 2048) == 0 && $composer4.changed(shape)) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            if ((i3 & 4096) == 0 && $composer4.changed(colors)) {
                i4 = 256;
            }
            $dirty4 |= i4;
        }
        if (($changed1 & 3072) == 0) {
            if ((i3 & 8192) == 0 && $composer4.changed(contentPadding)) {
                i5 = 2048;
            }
            $dirty4 |= i5;
        }
        int i11 = i3 & 16384;
        if (i11 != 0) {
            $dirty4 |= 24576;
        } else if (($changed1 & 24576) == 0) {
            $dirty4 |= $composer4.changedInstance(function7) ? 16384 : 8192;
        }
        if ((i3 & 32768) != 0) {
            $dirty4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty4 |= $composer4.changed(this) ? 131072 : 65536;
        }
        if (($dirty3 & 306783379) == 306783378 && (74899 & $dirty4) == 74898 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            function11 = function5;
            function12 = function6;
            colors4 = colors;
            contentPadding4 = contentPadding;
            function13 = function7;
            $composer3 = $composer4;
            $dirty2 = $dirty3;
            isError3 = z;
            function9 = function8;
            function10 = function4;
            shape4 = shape;
        } else {
            $composer4.startDefaults();
            if (($changed & 1) == 0 || $composer4.getDefaultsInvalid()) {
                boolean isError4 = i6 != 0 ? false : z;
                Function2<? super Composer, ? super Integer, Unit> function14 = i7 != 0 ? null : function8;
                Function2<? super Composer, ? super Integer, Unit> function15 = i8 != 0 ? null : function4;
                Function2<? super Composer, ? super Integer, Unit> function16 = i9 != 0 ? null : function5;
                Function2<? super Composer, ? super Integer, Unit> function17 = i10 != 0 ? null : function6;
                if ((i3 & 2048) != 0) {
                    Shape shape5 = getOutlinedTextFieldShape($composer4, ($dirty4 >> 15) & 14);
                    $dirty4 &= -113;
                    shape2 = shape5;
                } else {
                    shape2 = shape;
                }
                if ((i3 & 4096) != 0) {
                    i2 = i11;
                    $dirty = $dirty3;
                    colors2 = m1702outlinedTextFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer4, 0, 0, ($dirty4 >> 12) & 112, 2097151);
                    $composer2 = $composer4;
                    $dirty4 &= -897;
                } else {
                    i2 = i11;
                    $composer2 = $composer4;
                    $dirty = $dirty3;
                    colors2 = colors;
                }
                i3 = i;
                if ((i3 & 8192) != 0) {
                    contentPadding2 = m1693outlinedTextFieldPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    $dirty4 &= -7169;
                } else {
                    contentPadding2 = contentPadding;
                }
                if (i2 != 0) {
                    final boolean isError5 = isError4;
                    final TextFieldColors colors5 = colors2;
                    final Shape shape6 = shape2;
                    contentPadding3 = contentPadding2;
                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer5, int $changed2) {
                            ComposerKt.sourceInformation($composer5, "C673@31464L61:TextFieldDefaults.kt#jmzs0o");
                            if (($changed2 & 3) == 2 && $composer5.getSkipping()) {
                                $composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2147252344, $changed2, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                            }
                            TextFieldDefaults.INSTANCE.m1696BorderBoxnbWgWpA(enabled, isError5, interactionSource, colors5, shape6, 0.0f, 0.0f, $composer5, 12582912, 96);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54);
                    colors3 = colors5;
                    shape3 = shape6;
                    $dirty1 = $dirty4;
                    isError2 = isError5;
                    function9 = function14;
                    function10 = function15;
                    function11 = function16;
                    function12 = function17;
                } else {
                    boolean isError6 = isError4;
                    function2RememberComposableLambda = function7;
                    contentPadding3 = contentPadding2;
                    colors3 = colors2;
                    shape3 = shape2;
                    $dirty1 = $dirty4;
                    isError2 = isError6;
                    function9 = function14;
                    function10 = function15;
                    function11 = function16;
                    function12 = function17;
                }
            } else {
                $composer4.skipToGroupEnd();
                if ((i3 & 2048) != 0) {
                    $dirty4 &= -113;
                }
                if ((i3 & 4096) != 0) {
                    $dirty4 &= -897;
                }
                if ((i3 & 8192) != 0) {
                    $dirty1 = $dirty4 & (-7169);
                    function11 = function5;
                    function12 = function6;
                    shape3 = shape;
                    colors3 = colors;
                    contentPadding3 = contentPadding;
                    function2RememberComposableLambda = function7;
                    $composer2 = $composer4;
                    $dirty = $dirty3;
                    isError2 = z;
                    function9 = function8;
                    function10 = function4;
                } else {
                    function11 = function5;
                    function12 = function6;
                    shape3 = shape;
                    colors3 = colors;
                    contentPadding3 = contentPadding;
                    function2RememberComposableLambda = function7;
                    $composer2 = $composer4;
                    $dirty = $dirty3;
                    $dirty1 = $dirty4;
                    isError2 = z;
                    function9 = function8;
                    function10 = function4;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                $dirty2 = $dirty;
                ComposerKt.traceEventStart(-920823490, $dirty2, $dirty1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
            } else {
                $dirty2 = $dirty;
            }
            Composer $composer5 = $composer2;
            TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, value, function2, visualTransformation, function9, function10, function11, function12, singleLine, enabled, isError2, interactionSource, contentPadding3, shape3, colors3, function2RememberComposableLambda, $composer5, (($dirty2 << 3) & 112) | 6 | (($dirty2 << 3) & 896) | (($dirty2 >> 3) & 7168) | (($dirty2 >> 9) & 57344) | (($dirty2 >> 9) & 458752) | (3670016 & ($dirty2 >> 9)) | (($dirty1 << 21) & 29360128) | (($dirty2 << 15) & 234881024) | (($dirty2 << 21) & 1879048192), (($dirty2 >> 18) & 14) | (($dirty2 >> 12) & 112) | (($dirty1 >> 3) & 896) | (($dirty1 << 6) & 7168) | (($dirty1 << 6) & 57344) | (458752 & ($dirty1 << 3)));
            $composer3 = $composer5;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            isError3 = isError2;
            contentPadding4 = contentPadding3;
            shape4 = shape3;
            colors4 = colors3;
            function13 = function2RememberComposableLambda;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final int i12 = i3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.2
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

                public final void invoke(Composer composer, int i13) {
                    TextFieldDefaults.this.OutlinedTextFieldDecorationBox(value, function2, enabled, singleLine, visualTransformation, interactionSource, isError3, function9, function10, function11, function12, shape4, colors4, contentPadding4, function13, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i12);
                }
            });
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9841. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with `shape` parameter.")
    public final /* synthetic */ void TextFieldDecorationBox(java.lang.String r58, kotlin.jvm.functions.Function2 r59, boolean r60, boolean r61, androidx.compose.ui.text.input.VisualTransformation r62, androidx.compose.foundation.interaction.InteractionSource r63, boolean r64, kotlin.jvm.functions.Function2 r65, kotlin.jvm.functions.Function2 r66, kotlin.jvm.functions.Function2 r67, kotlin.jvm.functions.Function2 r68, androidx.compose.material.TextFieldColors r69, androidx.compose.foundation.layout.PaddingValues r70, androidx.compose.runtime.Composer r71, int r72, int r73, int r74) {
        /*
            Method dump skipped, instruction units count: 984
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox(java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.interaction.InteractionSource, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.material.TextFieldColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.compose.material.TextFieldDefaults] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.material.TextFieldDefaults] */
    /* JADX WARN: Type inference failed for: r58v0, types: [androidx.compose.material.TextFieldDefaults, java.lang.Object] */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with `shape` parameter.")
    public final /* synthetic */ void OutlinedTextFieldDecorationBox(final String str, final Function2 function2, final boolean z, final boolean z2, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean z3, Function2 function3, Function2 function4, Function2 function5, Function2 function6, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2 function7, Composer composer, final int i, final int i2, final int i3) {
        final boolean z4;
        Function2 function8;
        int i4;
        int i5;
        int i6;
        final TextFieldColors textFieldColors2;
        int i7;
        ?? r0;
        PaddingValues paddingValuesM1693outlinedTextFieldPaddinga9UjIt4$default;
        final boolean z5;
        final InteractionSource interactionSource2;
        final Function2 function2RememberComposableLambda;
        final PaddingValues paddingValues2;
        final TextFieldColors textFieldColors3;
        Function2 function9;
        Function2 function10;
        Function2 function11;
        Function2 function12;
        ?? r1;
        ?? r2;
        int i8;
        Composer composer2;
        final Function2 function13;
        final Function2 function14;
        final Function2 function15;
        final Function2 function16;
        final boolean z6;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1280721485);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(OutlinedTextFieldDecorationBox)P(12,4,3,10,13,5,6,7,9,8,11,1,2)756@34416L25,758@34552L78,773@35068L22,761@34639L549:TextFieldDefaults.kt#jmzs0o");
        int i9 = i;
        int i10 = i2;
        if ((i3 & 1) != 0) {
            i9 |= 6;
        } else if ((i & 6) == 0) {
            i9 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i3 & 2) != 0) {
            i9 |= 48;
        } else if ((i & 48) == 0) {
            i9 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i9 |= 384;
        } else if ((i & 384) == 0) {
            i9 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i9 |= 3072;
        } else if ((i & 3072) == 0) {
            i9 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i3 & 16) != 0) {
            i9 |= 24576;
        } else if ((i & 24576) == 0) {
            i9 |= composerStartRestartGroup.changed(visualTransformation) ? 16384 : 8192;
        }
        if ((i3 & 32) != 0) {
            i9 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i9 |= composerStartRestartGroup.changed(interactionSource) ? 131072 : 65536;
        }
        int i11 = i3 & 64;
        if (i11 != 0) {
            i9 |= 1572864;
            z4 = z3;
        } else if ((i & 1572864) == 0) {
            z4 = z3;
            i9 |= composerStartRestartGroup.changed(z4) ? 1048576 : 524288;
        } else {
            z4 = z3;
        }
        int i12 = i3 & 128;
        if (i12 != 0) {
            i9 |= 12582912;
            function8 = function3;
        } else if ((i & 12582912) == 0) {
            function8 = function3;
            i9 |= composerStartRestartGroup.changedInstance(function8) ? 8388608 : 4194304;
        } else {
            function8 = function3;
        }
        int i13 = i3 & 256;
        if (i13 != 0) {
            i9 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i9 |= composerStartRestartGroup.changedInstance(function4) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i14 = i3 & 512;
        if (i14 != 0) {
            i9 |= 805306368;
        } else if ((i & 805306368) == 0) {
            i9 |= composerStartRestartGroup.changedInstance(function5) ? 536870912 : 268435456;
        }
        int i15 = i3 & 1024;
        if (i15 != 0) {
            i10 |= 6;
        } else if ((i2 & 6) == 0) {
            i10 |= composerStartRestartGroup.changedInstance(function6) ? 4 : 2;
        }
        if ((i2 & 48) == 0) {
            i10 |= ((i3 & 2048) == 0 && composerStartRestartGroup.changed(textFieldColors)) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i10 |= ((i3 & 4096) == 0 && composerStartRestartGroup.changed(paddingValues)) ? 256 : 128;
        }
        int i16 = i3 & 8192;
        if (i16 != 0) {
            i10 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i10 |= composerStartRestartGroup.changedInstance(function7) ? 2048 : 1024;
        }
        if ((i3 & 16384) != 0) {
            i10 |= 24576;
        } else if ((i2 & 24576) == 0) {
            i10 |= composerStartRestartGroup.changed((Object) this) ? 16384 : 8192;
        }
        int i17 = i10;
        if ((306783379 & i9) == 306783378 && (i17 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            function15 = function4;
            function14 = function5;
            textFieldColors3 = textFieldColors;
            paddingValues2 = paddingValues;
            composer2 = composerStartRestartGroup;
            z6 = z4;
            function16 = function8;
            function13 = function6;
            function2RememberComposableLambda = function7;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                z4 = i11 != 0 ? false : z4;
                Function2 function17 = i12 != 0 ? null : function8;
                Function2 function18 = i13 != 0 ? null : function4;
                Function2 function19 = i14 != 0 ? null : function5;
                Function2 function20 = i15 != 0 ? null : function6;
                if ((i3 & 2048) != 0) {
                    i4 = i16;
                    i6 = i9;
                    i5 = i3;
                    TextFieldColors textFieldColorsM1702outlinedTextFieldColorsdx8h9Zs = m1702outlinedTextFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 0, 0, (i17 >> 9) & 112, 2097151);
                    composerStartRestartGroup = composerStartRestartGroup;
                    i7 = i17 & (-113);
                    textFieldColors2 = textFieldColorsM1702outlinedTextFieldColorsdx8h9Zs;
                } else {
                    i4 = i16;
                    i5 = i3;
                    i6 = i9;
                    textFieldColors2 = textFieldColors;
                    i7 = i17;
                }
                if ((i5 & 4096) != 0) {
                    r1 = this;
                    paddingValuesM1693outlinedTextFieldPaddinga9UjIt4$default = m1693outlinedTextFieldPaddinga9UjIt4$default(r1, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i7 &= -897;
                } else {
                    r0 = this;
                    paddingValuesM1693outlinedTextFieldPaddinga9UjIt4$default = paddingValues;
                }
                if (i4 != 0) {
                    r0 = r1;
                    z5 = z;
                    interactionSource2 = interactionSource;
                    paddingValues2 = paddingValuesM1693outlinedTextFieldPaddinga9UjIt4$default;
                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer, int $changed) {
                            ComposerKt.sourceInformation($composer, "C759@34566L54:TextFieldDefaults.kt#jmzs0o");
                            if (($changed & 3) == 2 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1261916269, $changed, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                            }
                            TextFieldDefaults.INSTANCE.m1696BorderBoxnbWgWpA(z5, z4, interactionSource2, textFieldColors2, null, 0.0f, 0.0f, $composer, 12582912, 112);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    textFieldColors3 = textFieldColors2;
                    i17 = i7;
                    function9 = function17;
                    function10 = function18;
                    function11 = function19;
                    function12 = function20;
                    r2 = r0;
                } else {
                    r0 = r1;
                    z5 = z;
                    interactionSource2 = interactionSource;
                    function2RememberComposableLambda = function7;
                    paddingValues2 = paddingValuesM1693outlinedTextFieldPaddinga9UjIt4$default;
                    textFieldColors3 = textFieldColors2;
                    i17 = i7;
                    function9 = function17;
                    function10 = function18;
                    function11 = function19;
                    function12 = function20;
                    r2 = r0;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i3 & 2048) != 0) {
                    i17 &= -113;
                }
                if ((i3 & 4096) != 0) {
                    z5 = z;
                    interactionSource2 = interactionSource;
                    function10 = function4;
                    function11 = function5;
                    function12 = function6;
                    textFieldColors3 = textFieldColors;
                    paddingValues2 = paddingValues;
                    i17 &= -897;
                    i6 = i9;
                    function9 = function8;
                    r2 = this;
                    function2RememberComposableLambda = function7;
                } else {
                    r2 = this;
                    z5 = z;
                    interactionSource2 = interactionSource;
                    function10 = function4;
                    function11 = function5;
                    function12 = function6;
                    textFieldColors3 = textFieldColors;
                    paddingValues2 = paddingValues;
                    i6 = i9;
                    function9 = function8;
                    function2RememberComposableLambda = function7;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                i8 = i6;
                ComposerKt.traceEventStart(-1280721485, i8, i17, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
            } else {
                i8 = i6;
            }
            Composer composer3 = composerStartRestartGroup;
            boolean z7 = z4;
            OutlinedTextFieldDecorationBox(str, function2, z5, z2, visualTransformation, interactionSource2, z7, function9, function10, function11, function12, r2.getOutlinedTextFieldShape(composerStartRestartGroup, (i17 >> 12) & 14), textFieldColors3, paddingValues2, function2RememberComposableLambda, composer3, (i8 & 896) | (i8 & 14) | (i8 & 112) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8) | (234881024 & i8) | (1879048192 & i8), (i17 & 14) | ((i17 << 3) & 896) | ((i17 << 3) & 7168) | ((i17 << 3) & 57344) | ((i17 << 3) & 458752), 0);
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function13 = function12;
            function14 = function11;
            function15 = function10;
            function16 = function9;
            z6 = z7;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                    invoke(composer4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer4, int i18) {
                    TextFieldDefaults.this.OutlinedTextFieldDecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z6, function16, function15, function14, function13, textFieldColors3, paddingValues2, function2RememberComposableLambda, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                }
            });
        }
    }
}
