package androidx.compose.foundation.text;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.OutputTransformation;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.CodepointTransformation;
import androidx.compose.foundation.text.input.internal.SingleLineCodepointTransformation;
import androidx.compose.foundation.text.input.internal.TextFieldCoreModifier;
import androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier;
import androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BasicTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÛ\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u001728\b\u0002\u0010\u0018\u001a2\u0012\u0004\u0012\u00020\u001a\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0019¢\u0006\u0002\b 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010(\u001a\u00020)H\u0007¢\u0006\u0002\u0010*\u001añ\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u001728\b\u0002\u0010\u0018\u001a2\u0012\u0004\u0012\u00020\u001a\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0019¢\u0006\u0002\b 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020$2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010-\u001a\u00020\fH\u0001¢\u0006\u0002\u0010.\u001aâ\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u0002002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\f2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u00108\u001a\u0002092\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$23\b\u0002\u0010:\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b;¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u000602¢\u0006\u0002\b;H\u0007¢\u0006\u0002\u0010=\u001aî\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u0002002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\f2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u0010>\u001a\u0002072\b\b\u0002\u00108\u001a\u0002092\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020$23\b\u0002\u0010:\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b;¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u000602¢\u0006\u0002\b;H\u0007¢\u0006\u0002\u0010?\u001aâ\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u00020@2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\f2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u00108\u001a\u0002092\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$23\b\u0002\u0010:\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b;¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u000602¢\u0006\u0002\b;H\u0007¢\u0006\u0002\u0010A\u001aî\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u00020@2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\f2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u0010>\u001a\u0002072\b\b\u0002\u00108\u001a\u0002092\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020$23\b\u0002\u0010:\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b;¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u000602¢\u0006\u0002\b;H\u0007¢\u0006\u0002\u0010B\u001a\u0015\u0010C\u001a\u00020\u00062\u0006\u0010D\u001a\u00020EH\u0001¢\u0006\u0002\u0010F\u001a\u0015\u0010G\u001a\u00020\u00062\u0006\u0010D\u001a\u00020EH\u0001¢\u0006\u0002\u0010F\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004¨\u0006H²\u0006\n\u0010I\u001a\u00020JX\u008a\u0084\u0002²\u0006\n\u0010K\u001a\u00020JX\u008a\u0084\u0002²\u0006\n\u0010L\u001a\u00020JX\u008a\u0084\u0002²\u0006\n\u0010M\u001a\u000200X\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020@X\u008a\u008e\u0002"}, d2 = {"DefaultTextFieldDecorator", "Landroidx/compose/foundation/text/input/TextFieldDecorator;", "MinTouchTargetSizeForHandles", "Landroidx/compose/ui/unit/DpSize;", "J", "BasicTextField", "", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "inputTransformation", "Landroidx/compose/foundation/text/input/InputTransformation;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "lineLimits", "Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "onTextLayout", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "getResult", "Lkotlin/ExtensionFunctionType;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "outputTransformation", "Landroidx/compose/foundation/text/input/OutputTransformation;", "decorator", "scrollState", "Landroidx/compose/foundation/ScrollState;", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Landroidx/compose/foundation/text/input/TextFieldLineLimits;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/OutputTransformation;Landroidx/compose/foundation/text/input/TextFieldDecorator;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/Composer;III)V", "codepointTransformation", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "isPassword", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Landroidx/compose/foundation/text/input/TextFieldLineLimits;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/internal/CodepointTransformation;Landroidx/compose/foundation/text/input/OutputTransformation;Landroidx/compose/foundation/text/input/TextFieldDecorator;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/runtime/Composer;III)V", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "decorationBox", "Landroidx/compose/runtime/Composable;", "innerTextField", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "minLines", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "TextFieldCursorHandle", "selectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/runtime/Composer;I)V", "TextFieldSelectionHandles", "foundation_release", "cursorHandleState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "startHandleState", "endHandleState", "textFieldValueState", "lastTextValue"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BasicTextFieldKt {
    private static final TextFieldDecorator DefaultTextFieldDecorator = BasicTextFieldKt$DefaultTextFieldDecorator$1.INSTANCE;
    private static final long MinTouchTargetSizeForHandles = DpKt.m6644DpSizeYgX7TsA(Dp.m6622constructorimpl(40), Dp.m6622constructorimpl(40));

    public static final void BasicTextField(final TextFieldState state, Modifier modifier, boolean enabled, boolean readOnly, InputTransformation inputTransformation, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActionHandler onKeyboardAction, TextFieldLineLimits lineLimits, Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function2, MutableInteractionSource interactionSource, Brush cursorBrush, OutputTransformation outputTransformation, TextFieldDecorator decorator, ScrollState scrollState, Composer $composer, final int $changed, final int $changed1, final int i) {
        Modifier modifier2;
        boolean z;
        boolean z2;
        InputTransformation inputTransformation2;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        int i2;
        int i3;
        InputTransformation inputTransformation3;
        MutableInteractionSource interactionSource2;
        OutputTransformation outputTransformation2;
        boolean readOnly2;
        ScrollState scrollState2;
        int $dirty1;
        Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function3;
        TextFieldDecorator decorator2;
        Brush cursorBrush2;
        boolean enabled2;
        KeyboardActionHandler onKeyboardAction2;
        TextStyle textStyle3;
        TextFieldLineLimits lineLimits2;
        KeyboardOptions keyboardOptions3;
        Composer $composer2;
        final Modifier modifier3;
        final boolean enabled3;
        final boolean readOnly3;
        final InputTransformation inputTransformation4;
        final TextStyle textStyle4;
        final KeyboardOptions keyboardOptions4;
        final KeyboardActionHandler onKeyboardAction3;
        final TextFieldLineLimits lineLimits3;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function4;
        final MutableInteractionSource interactionSource3;
        final Brush cursorBrush3;
        final OutputTransformation outputTransformation3;
        final TextFieldDecorator decorator3;
        final ScrollState scrollState3;
        Composer $composer3 = $composer.startRestartGroup(469439921);
        ComposerKt.sourceInformation($composer3, "C(BasicTextField)P(13,7,2,11,3,14,5,8,6,9,4!1,10)184@10988L21,188@11134L610:BasicTextField.kt#423gt5");
        int $dirty = $changed;
        int $dirty2 = $changed1;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(state) ? 4 : 2;
        }
        int i4 = i & 2;
        if (i4 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i5 = i & 4;
        if (i5 != 0) {
            $dirty |= 384;
            z = enabled;
        } else if (($changed & 384) == 0) {
            z = enabled;
            $dirty |= $composer3.changed(z) ? 256 : 128;
        } else {
            z = enabled;
        }
        int i6 = i & 8;
        if (i6 != 0) {
            $dirty |= 3072;
            z2 = readOnly;
        } else if (($changed & 3072) == 0) {
            z2 = readOnly;
            $dirty |= $composer3.changed(z2) ? 2048 : 1024;
        } else {
            z2 = readOnly;
        }
        int i7 = i & 16;
        int i8 = 8192;
        if (i7 != 0) {
            $dirty |= 24576;
            inputTransformation2 = inputTransformation;
        } else if (($changed & 24576) == 0) {
            inputTransformation2 = inputTransformation;
            $dirty |= $composer3.changed(inputTransformation2) ? 16384 : 8192;
        } else {
            inputTransformation2 = inputTransformation;
        }
        int i9 = i & 32;
        if (i9 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            textStyle2 = textStyle;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            textStyle2 = textStyle;
            $dirty |= $composer3.changed(textStyle2) ? 131072 : 65536;
        } else {
            textStyle2 = textStyle;
        }
        int i10 = i & 64;
        if (i10 != 0) {
            $dirty |= 1572864;
            keyboardOptions2 = keyboardOptions;
        } else if (($changed & 1572864) == 0) {
            keyboardOptions2 = keyboardOptions;
            $dirty |= $composer3.changed(keyboardOptions2) ? 1048576 : 524288;
        } else {
            keyboardOptions2 = keyboardOptions;
        }
        int i11 = i & 128;
        if (i11 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changed(onKeyboardAction) ? 8388608 : 4194304;
        }
        int i12 = i & 256;
        if (i12 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changed(lineLimits) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i13 = i & 512;
        if (i13 != 0) {
            $dirty |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 536870912 : 268435456;
        }
        int i14 = i & 1024;
        if (i14 != 0) {
            $dirty2 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty2 |= $composer3.changed(interactionSource) ? 4 : 2;
        }
        int i15 = i & 2048;
        if (i15 != 0) {
            $dirty2 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty2 |= $composer3.changed(cursorBrush) ? 32 : 16;
        }
        int i16 = i & 4096;
        if (i16 != 0) {
            $dirty2 |= 384;
            i2 = i16;
        } else {
            i2 = i16;
            if (($changed1 & 384) == 0) {
                $dirty2 |= $composer3.changed(outputTransformation) ? 256 : 128;
            }
        }
        int i17 = i & 8192;
        if (i17 != 0) {
            $dirty2 |= 3072;
            i3 = i17;
        } else {
            i3 = i17;
            if (($changed1 & 3072) == 0) {
                $dirty2 |= ($changed1 & 4096) == 0 ? $composer3.changed(decorator) : $composer3.changedInstance(decorator) ? 2048 : 1024;
            }
        }
        if (($changed1 & 24576) == 0) {
            if ((i & 16384) == 0 && $composer3.changed(scrollState)) {
                i8 = 16384;
            }
            $dirty2 |= i8;
        }
        if (($dirty & 306783379) == 306783378 && ($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            onKeyboardAction3 = onKeyboardAction;
            interactionSource3 = interactionSource;
            scrollState3 = scrollState;
            $composer2 = $composer3;
            enabled3 = z;
            inputTransformation4 = inputTransformation2;
            textStyle4 = textStyle2;
            modifier3 = modifier2;
            lineLimits3 = lineLimits;
            cursorBrush3 = cursorBrush;
            outputTransformation3 = outputTransformation;
            decorator3 = decorator;
            keyboardOptions4 = keyboardOptions2;
            readOnly3 = z2;
            function4 = function2;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                if (i4 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                boolean enabled4 = i5 != 0 ? true : z;
                boolean readOnly4 = i6 != 0 ? false : z2;
                inputTransformation3 = i7 != 0 ? null : inputTransformation2;
                if (i9 != 0) {
                    textStyle2 = TextStyle.INSTANCE.getDefault();
                }
                if (i10 != 0) {
                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                }
                KeyboardActionHandler onKeyboardAction4 = i11 != 0 ? null : onKeyboardAction;
                TextFieldLineLimits lineLimits4 = i12 != 0 ? TextFieldLineLimits.INSTANCE.getDefault() : lineLimits;
                Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function5 = i13 != 0 ? null : function2;
                interactionSource2 = i14 != 0 ? null : interactionSource;
                SolidColor cursorBrush4 = i15 != 0 ? BasicTextFieldDefaults.INSTANCE.getCursorBrush() : cursorBrush;
                outputTransformation2 = i2 != 0 ? null : outputTransformation;
                TextFieldDecorator decorator4 = i3 != 0 ? null : decorator;
                boolean enabled5 = enabled4;
                if ((i & 16384) != 0) {
                    boolean readOnly5 = readOnly4;
                    $dirty1 = (-57345) & $dirty2;
                    enabled2 = enabled5;
                    readOnly2 = readOnly5;
                    scrollState2 = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
                    function3 = function5;
                    decorator2 = decorator4;
                    cursorBrush2 = cursorBrush4;
                    onKeyboardAction2 = onKeyboardAction4;
                    textStyle3 = textStyle2;
                    lineLimits2 = lineLimits4;
                    keyboardOptions3 = keyboardOptions2;
                } else {
                    readOnly2 = readOnly4;
                    scrollState2 = scrollState;
                    $dirty1 = $dirty2;
                    function3 = function5;
                    decorator2 = decorator4;
                    cursorBrush2 = cursorBrush4;
                    enabled2 = enabled5;
                    onKeyboardAction2 = onKeyboardAction4;
                    textStyle3 = textStyle2;
                    lineLimits2 = lineLimits4;
                    keyboardOptions3 = keyboardOptions2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 16384) != 0) {
                    interactionSource2 = interactionSource;
                    cursorBrush2 = cursorBrush;
                    outputTransformation2 = outputTransformation;
                    decorator2 = decorator;
                    scrollState2 = scrollState;
                    $dirty1 = (-57345) & $dirty2;
                    keyboardOptions3 = keyboardOptions2;
                    enabled2 = z;
                    readOnly2 = z2;
                    inputTransformation3 = inputTransformation2;
                    textStyle3 = textStyle2;
                    onKeyboardAction2 = onKeyboardAction;
                    lineLimits2 = lineLimits;
                    function3 = function2;
                } else {
                    function3 = function2;
                    interactionSource2 = interactionSource;
                    cursorBrush2 = cursorBrush;
                    outputTransformation2 = outputTransformation;
                    decorator2 = decorator;
                    scrollState2 = scrollState;
                    keyboardOptions3 = keyboardOptions2;
                    $dirty1 = $dirty2;
                    enabled2 = z;
                    readOnly2 = z2;
                    inputTransformation3 = inputTransformation2;
                    textStyle3 = textStyle2;
                    onKeyboardAction2 = onKeyboardAction;
                    lineLimits2 = lineLimits;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(469439921, $dirty, $dirty1, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:187)");
            }
            $composer2 = $composer3;
            Modifier modifier4 = modifier2;
            Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function6 = function3;
            BasicTextField(state, modifier4, enabled2, readOnly2, inputTransformation3, textStyle3, keyboardOptions3, onKeyboardAction2, lineLimits2, function6, interactionSource2, cursorBrush2, null, outputTransformation2, decorator2, scrollState2, false, $composer2, ($dirty & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (57344 & $dirty) | (458752 & $dirty) | (3670016 & $dirty) | (29360128 & $dirty) | (234881024 & $dirty) | (1879048192 & $dirty), ($dirty1 & 14) | 384 | ($dirty1 & 112) | (($dirty1 << 3) & 7168) | (($dirty1 << 3) & 57344) | (($dirty1 << 3) & 458752), 65536);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            enabled3 = enabled2;
            readOnly3 = readOnly2;
            inputTransformation4 = inputTransformation3;
            textStyle4 = textStyle3;
            keyboardOptions4 = keyboardOptions3;
            onKeyboardAction3 = onKeyboardAction2;
            lineLimits3 = lineLimits2;
            function4 = function6;
            interactionSource3 = interactionSource2;
            cursorBrush3 = cursorBrush2;
            outputTransformation3 = outputTransformation2;
            decorator3 = decorator2;
            scrollState3 = scrollState2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.1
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

                public final void invoke(Composer composer, int i18) {
                    BasicTextFieldKt.BasicTextField(state, modifier3, enabled3, readOnly3, inputTransformation4, textStyle4, keyboardOptions4, onKeyboardAction3, lineLimits3, function4, interactionSource3, cursorBrush3, outputTransformation3, decorator3, scrollState3, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:300:0x0505  */
    /* JADX WARN: Code duplicated, block: B:312:0x054f  */
    /* JADX WARN: Code duplicated, block: B:316:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:317:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:320:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:321:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:324:0x0603  */
    /* JADX WARN: Code duplicated, block: B:325:0x0605  */
    /* JADX WARN: Code duplicated, block: B:328:0x060f  */
    /* JADX WARN: Code duplicated, block: B:329:0x0611  */
    /* JADX WARN: Code duplicated, block: B:332:0x061f  */
    /* JADX WARN: Code duplicated, block: B:335:0x062a  */
    /* JADX WARN: Code duplicated, block: B:336:0x0634  */
    /* JADX WARN: Code duplicated, block: B:340:0x0683  */
    /* JADX WARN: Code duplicated, block: B:344:0x0690  */
    /* JADX WARN: Code duplicated, block: B:347:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:350:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:353:0x0780  */
    /* JADX WARN: Code duplicated, block: B:356:0x078c  */
    /* JADX WARN: Code duplicated, block: B:357:0x0792  */
    /* JADX WARN: Code duplicated, block: B:360:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:363:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:364:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:368:0x086a  */
    public static final void BasicTextField(final TextFieldState state, Modifier modifier, boolean enabled, boolean readOnly, InputTransformation inputTransformation, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActionHandler onKeyboardAction, TextFieldLineLimits lineLimits, Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function2, MutableInteractionSource interactionSource, Brush cursorBrush, CodepointTransformation codepointTransformation, OutputTransformation outputTransformation, TextFieldDecorator decorator, ScrollState scrollState, boolean isPassword, Composer $composer, final int $changed, final int $changed1, final int i) {
        Modifier modifier2;
        boolean enabled2;
        boolean z;
        InputTransformation inputTransformation2;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        int i2;
        int i3;
        int i4;
        KeyboardOptions keyboardOptions3;
        KeyboardActionHandler onKeyboardAction2;
        TextFieldLineLimits lineLimits2;
        MutableInteractionSource interactionSource2;
        CodepointTransformation codepointTransformation2;
        ScrollState scrollState2;
        final boolean readOnly2;
        final TextStyle textStyle3;
        boolean enabled3;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function3;
        final ScrollState scrollState3;
        OutputTransformation outputTransformation2;
        final Brush cursorBrush2;
        final TextFieldDecorator decorator2;
        int $dirty1;
        boolean z2;
        MutableInteractionSource mutableInteractionSource;
        KeyboardActionHandler onKeyboardAction3;
        SingleLineCodepointTransformation singleLineCodepointTransformation;
        final TransformedTextFieldState transformedState;
        boolean invalid$iv;
        Object value$iv;
        boolean invalid$iv2;
        boolean z3;
        Object value$iv2;
        Density density;
        TextFieldSelectionState textFieldSelectionState;
        int $dirty2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean invalid$iv3;
        final Density density2;
        Object it$iv;
        TextFieldSelectionState textFieldSelectionState2;
        final TransformedTextFieldState transformedState2;
        final TextFieldSelectionState textFieldSelectionState3;
        Density density3;
        Object value$iv3;
        boolean invalid$iv4;
        Object value$iv4;
        KeyboardActionHandler onKeyboardAction4;
        final boolean enabled4;
        boolean z8;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        KeyboardActionHandler onKeyboardAction5;
        Composer $composer2;
        final KeyboardOptions keyboardOptions4;
        final KeyboardActionHandler onKeyboardAction6;
        final boolean enabled5;
        final Modifier modifier3;
        final InputTransformation inputTransformation3;
        final CodepointTransformation codepointTransformation3;
        final MutableInteractionSource interactionSource3;
        final OutputTransformation outputTransformation3;
        final boolean isPassword2;
        final TextFieldDecorator decorator3;
        final TextFieldLineLimits lineLimits3;
        final TextStyle textStyle4;
        final Brush cursorBrush3;
        final boolean readOnly3;
        final ScrollState scrollState4;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function4;
        Object value$iv5;
        Composer $composer3 = $composer.startRestartGroup(965149429);
        ComposerKt.sourceInformation($composer3, "C(BasicTextField)P(15,9,3,13,4,16,7,10,8,11,5,1!1,12!1,14)234@12943L21,239@13149L7,240@13204L7,241@13249L7,247@13619L25,248@13693L25,251@13806L797,271@14801L48,273@14885L357,284@15295L7,285@15359L7,286@15413L7,287@15436L520,287@15425L531,303@16004L83,303@15962L125,342@17504L3096:BasicTextField.kt#423gt5");
        int $dirty = $changed;
        int $dirty3 = $changed1;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(state) ? 4 : 2;
        }
        int i5 = i & 2;
        if (i5 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i6 = i & 4;
        if (i6 != 0) {
            $dirty |= 384;
            enabled2 = enabled;
        } else if (($changed & 384) == 0) {
            enabled2 = enabled;
            $dirty |= $composer3.changed(enabled2) ? 256 : 128;
        } else {
            enabled2 = enabled;
        }
        int i7 = i & 8;
        if (i7 != 0) {
            $dirty |= 3072;
            z = readOnly;
        } else if (($changed & 3072) == 0) {
            z = readOnly;
            $dirty |= $composer3.changed(z) ? 2048 : 1024;
        } else {
            z = readOnly;
        }
        int i8 = i & 16;
        if (i8 != 0) {
            $dirty |= 24576;
            inputTransformation2 = inputTransformation;
        } else if (($changed & 24576) == 0) {
            inputTransformation2 = inputTransformation;
            $dirty |= $composer3.changed(inputTransformation2) ? 16384 : 8192;
        } else {
            inputTransformation2 = inputTransformation;
        }
        int i9 = i & 32;
        if (i9 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            textStyle2 = textStyle;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            textStyle2 = textStyle;
            $dirty |= $composer3.changed(textStyle2) ? 131072 : 65536;
        } else {
            textStyle2 = textStyle;
        }
        int i10 = i & 64;
        if (i10 != 0) {
            $dirty |= 1572864;
            keyboardOptions2 = keyboardOptions;
        } else if (($changed & 1572864) == 0) {
            keyboardOptions2 = keyboardOptions;
            $dirty |= $composer3.changed(keyboardOptions2) ? 1048576 : 524288;
        } else {
            keyboardOptions2 = keyboardOptions;
        }
        int i11 = i & 128;
        if (i11 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changed(onKeyboardAction) ? 8388608 : 4194304;
        }
        int i12 = i & 256;
        if (i12 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changed(lineLimits) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i13 = i & 512;
        if (i13 != 0) {
            $dirty |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 536870912 : 268435456;
        }
        int i14 = i & 1024;
        if (i14 != 0) {
            $dirty3 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty3 |= $composer3.changed(interactionSource) ? 4 : 2;
        }
        int i15 = i & 2048;
        if (i15 != 0) {
            $dirty3 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty3 |= $composer3.changed(cursorBrush) ? 32 : 16;
        }
        int i16 = i & 4096;
        if (i16 != 0) {
            $dirty3 |= 384;
            i2 = i16;
        } else {
            i2 = i16;
            if (($changed1 & 384) == 0) {
                $dirty3 |= $composer3.changed(codepointTransformation) ? 256 : 128;
            }
        }
        int i17 = i & 8192;
        if (i17 != 0) {
            $dirty3 |= 3072;
            i3 = i17;
        } else {
            i3 = i17;
            if (($changed1 & 3072) == 0) {
                $dirty3 |= $composer3.changed(outputTransformation) ? 2048 : 1024;
            }
        }
        int i18 = i & 16384;
        if (i18 != 0) {
            $dirty3 |= 24576;
            i4 = i18;
        } else {
            i4 = i18;
            if (($changed1 & 24576) == 0) {
                $dirty3 |= ($changed1 & 32768) == 0 ? $composer3.changed(decorator) : $composer3.changedInstance(decorator) ? 16384 : 8192;
            }
        }
        if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty3 |= ((i & 32768) == 0 && $composer3.changed(scrollState)) ? 131072 : 65536;
        }
        int i19 = i & 65536;
        if (i19 != 0) {
            $dirty3 |= 1572864;
        } else if (($changed1 & 1572864) == 0) {
            $dirty3 |= $composer3.changed(isPassword) ? 1048576 : 524288;
        }
        if (($dirty & 306783379) == 306783378 && (599187 & $dirty3) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            onKeyboardAction6 = onKeyboardAction;
            outputTransformation3 = outputTransformation;
            scrollState4 = scrollState;
            isPassword2 = isPassword;
            $composer2 = $composer3;
            keyboardOptions4 = keyboardOptions2;
            readOnly3 = z;
            textStyle4 = textStyle2;
            enabled5 = enabled2;
            modifier3 = modifier2;
            inputTransformation3 = inputTransformation2;
            lineLimits3 = lineLimits;
            function4 = function2;
            interactionSource3 = interactionSource;
            cursorBrush3 = cursorBrush;
            codepointTransformation3 = codepointTransformation;
            decorator3 = decorator;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                if (i5 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    enabled2 = true;
                }
                boolean readOnly4 = i7 != 0 ? false : z;
                if (i8 != 0) {
                    inputTransformation2 = null;
                }
                if (i9 != 0) {
                    textStyle2 = TextStyle.INSTANCE.getDefault();
                }
                keyboardOptions3 = i10 != 0 ? KeyboardOptions.INSTANCE.getDefault() : keyboardOptions2;
                onKeyboardAction2 = i11 != 0 ? null : onKeyboardAction;
                lineLimits2 = i12 != 0 ? TextFieldLineLimits.INSTANCE.getDefault() : lineLimits;
                Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function5 = i13 != 0 ? null : function2;
                interactionSource2 = i14 != 0 ? null : interactionSource;
                SolidColor cursorBrush4 = i15 != 0 ? BasicTextFieldDefaults.INSTANCE.getCursorBrush() : cursorBrush;
                codepointTransformation2 = i2 != 0 ? null : codepointTransformation;
                OutputTransformation outputTransformation4 = i3 != 0 ? null : outputTransformation;
                TextFieldDecorator decorator4 = i4 != 0 ? null : decorator;
                if ((i & 32768) != 0) {
                    scrollState2 = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
                    $dirty3 &= -458753;
                } else {
                    scrollState2 = scrollState;
                }
                if (i19 != 0) {
                    readOnly2 = readOnly4;
                    textStyle3 = textStyle2;
                    enabled3 = enabled2;
                    function3 = function5;
                    scrollState3 = scrollState2;
                    cursorBrush2 = cursorBrush4;
                    decorator2 = decorator4;
                    $dirty1 = $dirty3;
                    z2 = false;
                    outputTransformation2 = outputTransformation4;
                } else {
                    readOnly2 = readOnly4;
                    textStyle3 = textStyle2;
                    enabled3 = enabled2;
                    function3 = function5;
                    scrollState3 = scrollState2;
                    outputTransformation2 = outputTransformation4;
                    cursorBrush2 = cursorBrush4;
                    decorator2 = decorator4;
                    $dirty1 = $dirty3;
                    z2 = isPassword;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 32768) != 0) {
                    $dirty3 &= -458753;
                }
                function3 = function2;
                interactionSource2 = interactionSource;
                cursorBrush2 = cursorBrush;
                codepointTransformation2 = codepointTransformation;
                outputTransformation2 = outputTransformation;
                decorator2 = decorator;
                scrollState3 = scrollState;
                keyboardOptions3 = keyboardOptions2;
                readOnly2 = z;
                textStyle3 = textStyle2;
                enabled3 = enabled2;
                onKeyboardAction2 = onKeyboardAction;
                lineLimits2 = lineLimits;
                $dirty1 = $dirty3;
                z2 = isPassword;
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(965149429, $dirty, $dirty1, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:238)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density density4 = (Density) objConsume;
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localLayoutDirection);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            LayoutDirection layoutDirection = (LayoutDirection) objConsume2;
            ProvidableCompositionLocal<WindowInfo> localWindowInfo = CompositionLocalsKt.getLocalWindowInfo();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(localWindowInfo);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            WindowInfo windowInfo = (WindowInfo) objConsume3;
            final boolean singleLine = Intrinsics.areEqual(lineLimits2, TextFieldLineLimits.SingleLine.INSTANCE);
            if (interactionSource2 == null) {
                $composer3.startReplaceGroup(96938805);
                ComposerKt.sourceInformation($composer3, "245@13454L39");
                ComposerKt.sourceInformationMarkerStart($composer3, -1243798931, "CC(remember):BasicTextField.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv2;
                }
                mutableInteractionSource = (MutableInteractionSource) value$iv5;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-1243799582);
                $composer3.endReplaceGroup();
                mutableInteractionSource = interactionSource2;
            }
            MutableInteractionSource interactionSource4 = mutableInteractionSource;
            final Orientation orientation = singleLine ? Orientation.Horizontal : Orientation.Vertical;
            KeyboardOptions keyboardOptions5 = keyboardOptions3;
            final boolean isFocused = FocusInteractionKt.collectIsFocusedAsState(interactionSource4, $composer3, 0).getValue().booleanValue();
            final boolean isDragHovered = HoverInteractionKt.collectIsHoveredAsState(interactionSource4, $composer3, 0).getValue().booleanValue();
            final boolean isWindowFocused = windowInfo.isWindowFocused();
            ComposerKt.sourceInformationMarkerStart($composer3, -1243786909, "CC(remember):BasicTextField.kt#9igjgp");
            boolean invalid$iv5 = (($dirty & 14) == 4) | (($dirty1 & 896) == 256) | (($dirty1 & 7168) == 2048);
            Object value$iv6 = $composer3.rememberedValue();
            if (invalid$iv5) {
                onKeyboardAction3 = onKeyboardAction2;
            } else {
                onKeyboardAction3 = onKeyboardAction2;
                if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                }
                transformedState = (TransformedTextFieldState) value$iv6;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerStart($composer3, -1243755818, "CC(remember):BasicTextField.kt#9igjgp");
                invalid$iv = $composer3.changed(transformedState);
                OutputTransformation outputTransformation5 = outputTransformation2;
                Object it$iv3 = $composer3.rememberedValue();
                if (!invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv = new TextLayoutState();
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv3;
                }
                final TextLayoutState textLayoutState = (TextLayoutState) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerStart($composer3, -1243752821, "CC(remember):BasicTextField.kt#9igjgp");
                invalid$iv2 = $composer3.changed(transformedState);
                Object it$iv4 = $composer3.rememberedValue();
                if (!invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    if (isFocused || !isWindowFocused) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    value$iv2 = new TextFieldSelectionState(transformedState, textLayoutState, density4, enabled3, readOnly2, z3, z2);
                    density = density4;
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    density = density4;
                    value$iv2 = it$iv4;
                }
                textFieldSelectionState = (TextFieldSelectionState) value$iv2;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume4 = $composer3.consume(localHapticFeedback);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                final HapticFeedback currentHapticFeedback = (HapticFeedback) objConsume4;
                ProvidableCompositionLocal<ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
                final TextFieldLineLimits lineLimits4 = lineLimits2;
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume5 = $composer3.consume(localClipboardManager);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                final ClipboardManager currentClipboardManager = (ClipboardManager) objConsume5;
                ProvidableCompositionLocal<TextToolbar> localTextToolbar = CompositionLocalsKt.getLocalTextToolbar();
                $dirty2 = $dirty1;
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume6 = $composer3.consume(localTextToolbar);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                final TextToolbar currentTextToolbar = (TextToolbar) objConsume6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1243735026, "CC(remember):BasicTextField.kt#9igjgp");
                boolean zChanged = $composer3.changed(transformedState);
                if ((57344 & $dirty) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zChangedInstance = zChanged | z4 | $composer3.changedInstance(textFieldSelectionState) | $composer3.changedInstance(currentHapticFeedback) | $composer3.changedInstance(currentClipboardManager) | $composer3.changedInstance(currentTextToolbar) | $composer3.changed(density);
                if (($dirty & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z9 = zChangedInstance | z5;
                if (($dirty & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z10 = z9 | z6;
                if (($dirty2 & 3670016) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                invalid$iv3 = z10 | z7;
                density2 = density;
                it$iv = $composer3.rememberedValue();
                if (invalid$iv3) {
                    textFieldSelectionState2 = textFieldSelectionState;
                } else {
                    textFieldSelectionState2 = textFieldSelectionState;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = it$iv;
                        transformedState2 = transformedState;
                        textFieldSelectionState3 = textFieldSelectionState2;
                        density3 = density2;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    EffectsKt.SideEffect((Function0) value$iv3, $composer3, 0);
                    ComposerKt.sourceInformationMarkerStart($composer3, -1243717287, "CC(remember):BasicTextField.kt#9igjgp");
                    invalid$iv4 = $composer3.changedInstance(textFieldSelectionState3);
                    Object it$iv5 = $composer3.rememberedValue();
                    if (!invalid$iv4 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                                final TextFieldSelectionState textFieldSelectionState4 = textFieldSelectionState3;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        textFieldSelectionState4.dispose();
                                    }
                                };
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv5;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    EffectsKt.DisposableEffect(textFieldSelectionState3, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv4, $composer3, 0);
                    onKeyboardAction4 = onKeyboardAction3;
                    final TextFieldSelectionState textFieldSelectionState4 = textFieldSelectionState3;
                    enabled4 = enabled3;
                    Modifier modifierFocusable = FocusableKt.focusable(modifier2.then(new TextFieldDecoratorModifier(transformedState2, textLayoutState, textFieldSelectionState4, inputTransformation2, enabled4, readOnly2, keyboardOptions5, onKeyboardAction4, singleLine, interactionSource4)), enabled4, interactionSource4);
                    ScrollState scrollState5 = scrollState3;
                    if (enabled4 || textFieldSelectionState4.getDirectDragGestureInitiator() != TextFieldSelectionState.InputType.None) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    Modifier decorationModifiers = PointerIconKt.pointerHoverIcon$default(ScrollableKt.scrollable(modifierFocusable, scrollState5, orientation, (16 & 4) != 0 ? true : z8, (16 & 8) != 0 ? false : ScrollableDefaults.INSTANCE.reverseDirection(layoutDirection, orientation, false), (16 & 16) != 0 ? null : null, (16 & 32) != 0 ? null : interactionSource4), TextPointerIcon_androidKt.getTextPointerIcon(), false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, true);
                    int $changed$iv$iv = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, decorationModifiers);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function0 = constructor;
                        $composer3.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m3652constructorimpl($composer3);
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        onKeyboardAction5 = onKeyboardAction4;
                    } else {
                        onKeyboardAction5 = onKeyboardAction4;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        }
                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i20 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i21 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1236622543, "C343@17621L2973,343@17571L3023:BasicTextField.kt#423gt5");
                        $composer2 = $composer3;
                        ContextMenu_androidKt.ContextMenuArea(textFieldSelectionState4, enabled4, ComposableLambdaKt.rememberComposableLambda(-673241599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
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

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C345@17737L2847,345@17726L2858:BasicTextField.kt#423gt5");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-673241599, $changed2, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous> (BasicTextField.kt:344)");
                                    }
                                    TextFieldDecorator nonNullDecorator = decorator2;
                                    if (nonNullDecorator == null) {
                                        nonNullDecorator = BasicTextFieldKt.DefaultTextFieldDecorator;
                                    }
                                    final TextFieldLineLimits textFieldLineLimits = lineLimits4;
                                    final TextLayoutState textLayoutState2 = textLayoutState;
                                    final TextStyle textStyle5 = textStyle3;
                                    final boolean z11 = isFocused;
                                    final boolean z12 = isWindowFocused;
                                    final boolean z13 = isDragHovered;
                                    final TransformedTextFieldState transformedTextFieldState = transformedState2;
                                    final TextFieldSelectionState textFieldSelectionState5 = textFieldSelectionState4;
                                    final Brush brush = cursorBrush2;
                                    final boolean z14 = enabled4;
                                    final boolean z15 = readOnly2;
                                    final ScrollState scrollState6 = scrollState3;
                                    final Orientation orientation2 = orientation;
                                    final boolean z16 = singleLine;
                                    final Function2<Density, Function0<TextLayoutResult>, Unit> function6 = function3;
                                    nonNullDecorator.Decoration(ComposableLambdaKt.rememberComposableLambda(1969169726, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1.1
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

                                        public final void invoke(Composer $composer5, int $changed3) {
                                            int minLines;
                                            int maxLines;
                                            Function0<ComposeUiNode> function1;
                                            ComposerKt.sourceInformation($composer5, "C356@18098L2472:BasicTextField.kt#423gt5");
                                            if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1969169726, $changed3, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous>.<anonymous> (BasicTextField.kt:346)");
                                                }
                                                if (textFieldLineLimits instanceof TextFieldLineLimits.MultiLine) {
                                                    minLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMinHeightInLines();
                                                    maxLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMaxHeightInLines();
                                                } else {
                                                    minLines = 1;
                                                    maxLines = 1;
                                                }
                                                Modifier modifierClipToBounds = ClipKt.clipToBounds(TextFieldSizeKt.textFieldMinSize(HeightInLinesModifierKt.heightInLines(SizeKt.m703heightInVpY3zN4$default(Modifier.INSTANCE, textLayoutState2.m1199getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), textStyle5, minLines, maxLines), textStyle5));
                                                boolean z17 = z11 && z12;
                                                boolean z18 = z13;
                                                TextLayoutState textLayoutState3 = textLayoutState2;
                                                TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                                                TextFieldSelectionState textFieldSelectionState6 = textFieldSelectionState5;
                                                boolean z19 = false;
                                                Brush brush2 = brush;
                                                if (z14 && !z15) {
                                                    z19 = true;
                                                }
                                                Modifier modifierThen = modifierClipToBounds.then(new TextFieldCoreModifier(z17, z18, textLayoutState3, transformedTextFieldState2, textFieldSelectionState6, brush2, z19, scrollState6, orientation2));
                                                TextLayoutState textLayoutState4 = textLayoutState2;
                                                TransformedTextFieldState transformedTextFieldState3 = transformedTextFieldState;
                                                TextStyle textStyle6 = textStyle5;
                                                boolean z20 = z16;
                                                Function2<Density, Function0<TextLayoutResult>, Unit> function7 = function6;
                                                boolean z21 = z14;
                                                boolean z22 = z11;
                                                boolean z23 = z12;
                                                TextFieldSelectionState textFieldSelectionState7 = textFieldSelectionState5;
                                                boolean z24 = z15;
                                                ComposerKt.sourceInformationMarkerStart($composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                                                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, true);
                                                int $changed$iv$iv2 = (384 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                                CompositionLocalMap localMap$iv$iv2 = $composer5.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer5, modifierThen);
                                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                                if (!($composer5.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer5.startReusableNode();
                                                if ($composer5.getInserting()) {
                                                    function1 = constructor2;
                                                    $composer5.createNode(function1);
                                                } else {
                                                    function1 = constructor2;
                                                    $composer5.useNode();
                                                }
                                                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3652constructorimpl($composer5);
                                                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                                }
                                                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i22 = ($changed$iv$iv$iv2 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                                int i23 = ((384 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer5, -1326300454, "C381@19361L648:BasicTextField.kt#423gt5");
                                                BoxKt.Box(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, textLayoutState4.getBringIntoViewRequester()).then(new TextFieldTextLayoutModifier(textLayoutState4, transformedTextFieldState3, textStyle6, z20, function7)), $composer5, 0);
                                                if (z21 && z22 && z23 && textFieldSelectionState7.isInTouchMode()) {
                                                    $composer5.startReplaceGroup(-1325530694);
                                                    ComposerKt.sourceInformation($composer5, "398@20188L121");
                                                    BasicTextFieldKt.TextFieldSelectionHandles(textFieldSelectionState7, $composer5, 0);
                                                    if (!z24) {
                                                        $composer5.startReplaceGroup(-1325351669);
                                                        ComposerKt.sourceInformation($composer5, "402@20379L125");
                                                        BasicTextFieldKt.TextFieldCursorHandle(textFieldSelectionState7, $composer5, 0);
                                                        $composer5.endReplaceGroup();
                                                    } else {
                                                        $composer5.startReplaceGroup(-1325177728);
                                                        $composer5.endReplaceGroup();
                                                    }
                                                    $composer5.endReplaceGroup();
                                                } else {
                                                    $composer5.startReplaceGroup(-1325155904);
                                                    $composer5.endReplaceGroup();
                                                }
                                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                                $composer5.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer5.skipToGroupEnd();
                                        }
                                    }, $composer4, 54), $composer4, 6);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, (($dirty >> 3) & 112) | 384);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        keyboardOptions4 = keyboardOptions5;
                        onKeyboardAction6 = onKeyboardAction5;
                        enabled5 = enabled4;
                        modifier3 = modifier2;
                        inputTransformation3 = inputTransformation2;
                        codepointTransformation3 = codepointTransformation2;
                        interactionSource3 = interactionSource2;
                        outputTransformation3 = outputTransformation5;
                        isPassword2 = z2;
                        decorator3 = decorator2;
                        lineLimits3 = lineLimits4;
                        textStyle4 = textStyle3;
                        cursorBrush3 = cursorBrush2;
                        readOnly3 = readOnly2;
                        scrollState4 = scrollState3;
                        function4 = function3;
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i22 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    int i23 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1236622543, "C343@17621L2973,343@17571L3023:BasicTextField.kt#423gt5");
                    $composer2 = $composer3;
                    ContextMenu_androidKt.ContextMenuArea(textFieldSelectionState4, enabled4, ComposableLambdaKt.rememberComposableLambda(-673241599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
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

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C345@17737L2847,345@17726L2858:BasicTextField.kt#423gt5");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-673241599, $changed2, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous> (BasicTextField.kt:344)");
                                }
                                TextFieldDecorator nonNullDecorator = decorator2;
                                if (nonNullDecorator == null) {
                                    nonNullDecorator = BasicTextFieldKt.DefaultTextFieldDecorator;
                                }
                                final TextFieldLineLimits textFieldLineLimits = lineLimits4;
                                final TextLayoutState textLayoutState2 = textLayoutState;
                                final TextStyle textStyle5 = textStyle3;
                                final boolean z11 = isFocused;
                                final boolean z12 = isWindowFocused;
                                final boolean z13 = isDragHovered;
                                final TransformedTextFieldState transformedTextFieldState = transformedState2;
                                final TextFieldSelectionState textFieldSelectionState5 = textFieldSelectionState4;
                                final Brush brush = cursorBrush2;
                                final boolean z14 = enabled4;
                                final boolean z15 = readOnly2;
                                final ScrollState scrollState6 = scrollState3;
                                final Orientation orientation2 = orientation;
                                final boolean z16 = singleLine;
                                final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function6 = function3;
                                nonNullDecorator.Decoration(ComposableLambdaKt.rememberComposableLambda(1969169726, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1.1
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

                                    public final void invoke(Composer $composer5, int $changed3) {
                                        int minLines;
                                        int maxLines;
                                        Function0<ComposeUiNode> function1;
                                        ComposerKt.sourceInformation($composer5, "C356@18098L2472:BasicTextField.kt#423gt5");
                                        if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1969169726, $changed3, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous>.<anonymous> (BasicTextField.kt:346)");
                                            }
                                            if (textFieldLineLimits instanceof TextFieldLineLimits.MultiLine) {
                                                minLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMinHeightInLines();
                                                maxLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMaxHeightInLines();
                                            } else {
                                                minLines = 1;
                                                maxLines = 1;
                                            }
                                            Modifier modifierClipToBounds = ClipKt.clipToBounds(TextFieldSizeKt.textFieldMinSize(HeightInLinesModifierKt.heightInLines(SizeKt.m703heightInVpY3zN4$default(Modifier.INSTANCE, textLayoutState2.m1199getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), textStyle5, minLines, maxLines), textStyle5));
                                            boolean z17 = z11 && z12;
                                            boolean z18 = z13;
                                            TextLayoutState textLayoutState3 = textLayoutState2;
                                            TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                                            TextFieldSelectionState textFieldSelectionState6 = textFieldSelectionState5;
                                            boolean z19 = false;
                                            Brush brush2 = brush;
                                            if (z14 && !z15) {
                                                z19 = true;
                                            }
                                            Modifier modifierThen = modifierClipToBounds.then(new TextFieldCoreModifier(z17, z18, textLayoutState3, transformedTextFieldState2, textFieldSelectionState6, brush2, z19, scrollState6, orientation2));
                                            TextLayoutState textLayoutState4 = textLayoutState2;
                                            TransformedTextFieldState transformedTextFieldState3 = transformedTextFieldState;
                                            TextStyle textStyle6 = textStyle5;
                                            boolean z20 = z16;
                                            Function2<Density, Function0<TextLayoutResult>, Unit> function7 = function6;
                                            boolean z21 = z14;
                                            boolean z22 = z11;
                                            boolean z23 = z12;
                                            TextFieldSelectionState textFieldSelectionState7 = textFieldSelectionState5;
                                            boolean z24 = z15;
                                            ComposerKt.sourceInformationMarkerStart($composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                                            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, true);
                                            int $changed$iv$iv2 = (384 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                            CompositionLocalMap localMap$iv$iv2 = $composer5.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer5, modifierThen);
                                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                            if (!($composer5.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer5.startReusableNode();
                                            if ($composer5.getInserting()) {
                                                function1 = constructor2;
                                                $composer5.createNode(function1);
                                            } else {
                                                function1 = constructor2;
                                                $composer5.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3652constructorimpl($composer5);
                                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                            }
                                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i24 = ($changed$iv$iv$iv2 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                                            int i25 = ((384 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -1326300454, "C381@19361L648:BasicTextField.kt#423gt5");
                                            BoxKt.Box(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, textLayoutState4.getBringIntoViewRequester()).then(new TextFieldTextLayoutModifier(textLayoutState4, transformedTextFieldState3, textStyle6, z20, function7)), $composer5, 0);
                                            if (z21 && z22 && z23 && textFieldSelectionState7.isInTouchMode()) {
                                                $composer5.startReplaceGroup(-1325530694);
                                                ComposerKt.sourceInformation($composer5, "398@20188L121");
                                                BasicTextFieldKt.TextFieldSelectionHandles(textFieldSelectionState7, $composer5, 0);
                                                if (!z24) {
                                                    $composer5.startReplaceGroup(-1325351669);
                                                    ComposerKt.sourceInformation($composer5, "402@20379L125");
                                                    BasicTextFieldKt.TextFieldCursorHandle(textFieldSelectionState7, $composer5, 0);
                                                    $composer5.endReplaceGroup();
                                                } else {
                                                    $composer5.startReplaceGroup(-1325177728);
                                                    $composer5.endReplaceGroup();
                                                }
                                                $composer5.endReplaceGroup();
                                            } else {
                                                $composer5.startReplaceGroup(-1325155904);
                                                $composer5.endReplaceGroup();
                                            }
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            $composer5.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer5.skipToGroupEnd();
                                    }
                                }, $composer4, 54), $composer4, 6);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, (($dirty >> 3) & 112) | 384);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    keyboardOptions4 = keyboardOptions5;
                    onKeyboardAction6 = onKeyboardAction5;
                    enabled5 = enabled4;
                    modifier3 = modifier2;
                    inputTransformation3 = inputTransformation2;
                    codepointTransformation3 = codepointTransformation2;
                    interactionSource3 = interactionSource2;
                    outputTransformation3 = outputTransformation5;
                    isPassword2 = z2;
                    decorator3 = decorator2;
                    lineLimits3 = lineLimits4;
                    textStyle4 = textStyle3;
                    cursorBrush3 = cursorBrush2;
                    readOnly3 = readOnly2;
                    scrollState4 = scrollState3;
                    function4 = function3;
                }
                final InputTransformation inputTransformation4 = inputTransformation2;
                final boolean isPassword3 = z2;
                final TextFieldSelectionState textFieldSelectionState5 = textFieldSelectionState2;
                final boolean enabled6 = enabled3;
                final boolean readOnly5 = readOnly2;
                Object obj = new Function0<Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        transformedState.update(inputTransformation4);
                        textFieldSelectionState5.update(currentHapticFeedback, currentClipboardManager, currentTextToolbar, density2, enabled6, readOnly5, isPassword3);
                    }
                };
                transformedState2 = transformedState;
                textFieldSelectionState3 = textFieldSelectionState5;
                density3 = density2;
                value$iv3 = (Function0) obj;
                $composer3.updateRememberedValue(value$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                EffectsKt.SideEffect((Function0) value$iv3, $composer3, 0);
                ComposerKt.sourceInformationMarkerStart($composer3, -1243717287, "CC(remember):BasicTextField.kt#9igjgp");
                invalid$iv4 = $composer3.changedInstance(textFieldSelectionState3);
                Object it$iv6 = $composer3.rememberedValue();
                if (invalid$iv4) {
                    value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                            final TextFieldSelectionState textFieldSelectionState6 = textFieldSelectionState3;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    textFieldSelectionState6.dispose();
                                }
                            };
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                            final TextFieldSelectionState textFieldSelectionState6 = textFieldSelectionState3;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    textFieldSelectionState6.dispose();
                                }
                            };
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                EffectsKt.DisposableEffect(textFieldSelectionState3, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv4, $composer3, 0);
                onKeyboardAction4 = onKeyboardAction3;
                final TextFieldSelectionState textFieldSelectionState6 = textFieldSelectionState3;
                enabled4 = enabled3;
                Modifier modifierFocusable2 = FocusableKt.focusable(modifier2.then(new TextFieldDecoratorModifier(transformedState2, textLayoutState, textFieldSelectionState6, inputTransformation2, enabled4, readOnly2, keyboardOptions5, onKeyboardAction4, singleLine, interactionSource4)), enabled4, interactionSource4);
                ScrollState scrollState6 = scrollState3;
                if (enabled4) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                Modifier decorationModifiers2 = PointerIconKt.pointerHoverIcon$default(ScrollableKt.scrollable(modifierFocusable2, scrollState6, orientation, (16 & 4) != 0 ? true : z8, (16 & 8) != 0 ? false : ScrollableDefaults.INSTANCE.reverseDirection(layoutDirection, orientation, false), (16 & 16) != 0 ? null : null, (16 & 32) != 0 ? null : interactionSource4), TextPointerIcon_androidKt.getTextPointerIcon(), false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, true);
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, decorationModifiers2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function0 = constructor;
                    $composer3.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3652constructorimpl($composer3);
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    onKeyboardAction5 = onKeyboardAction4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i24 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i25 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1236622543, "C343@17621L2973,343@17571L3023:BasicTextField.kt#423gt5");
                    $composer2 = $composer3;
                    ContextMenu_androidKt.ContextMenuArea(textFieldSelectionState6, enabled4, ComposableLambdaKt.rememberComposableLambda(-673241599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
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

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C345@17737L2847,345@17726L2858:BasicTextField.kt#423gt5");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-673241599, $changed2, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous> (BasicTextField.kt:344)");
                                }
                                TextFieldDecorator nonNullDecorator = decorator2;
                                if (nonNullDecorator == null) {
                                    nonNullDecorator = BasicTextFieldKt.DefaultTextFieldDecorator;
                                }
                                final TextFieldLineLimits textFieldLineLimits = lineLimits4;
                                final TextLayoutState textLayoutState2 = textLayoutState;
                                final TextStyle textStyle5 = textStyle3;
                                final boolean z11 = isFocused;
                                final boolean z12 = isWindowFocused;
                                final boolean z13 = isDragHovered;
                                final TransformedTextFieldState transformedTextFieldState = transformedState2;
                                final TextFieldSelectionState textFieldSelectionState7 = textFieldSelectionState6;
                                final Brush brush = cursorBrush2;
                                final boolean z14 = enabled4;
                                final boolean z15 = readOnly2;
                                final ScrollState scrollState7 = scrollState3;
                                final Orientation orientation2 = orientation;
                                final boolean z16 = singleLine;
                                final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function6 = function3;
                                nonNullDecorator.Decoration(ComposableLambdaKt.rememberComposableLambda(1969169726, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1.1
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

                                    public final void invoke(Composer $composer5, int $changed3) {
                                        int minLines;
                                        int maxLines;
                                        Function0<ComposeUiNode> function1;
                                        ComposerKt.sourceInformation($composer5, "C356@18098L2472:BasicTextField.kt#423gt5");
                                        if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1969169726, $changed3, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous>.<anonymous> (BasicTextField.kt:346)");
                                            }
                                            if (textFieldLineLimits instanceof TextFieldLineLimits.MultiLine) {
                                                minLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMinHeightInLines();
                                                maxLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMaxHeightInLines();
                                            } else {
                                                minLines = 1;
                                                maxLines = 1;
                                            }
                                            Modifier modifierClipToBounds = ClipKt.clipToBounds(TextFieldSizeKt.textFieldMinSize(HeightInLinesModifierKt.heightInLines(SizeKt.m703heightInVpY3zN4$default(Modifier.INSTANCE, textLayoutState2.m1199getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), textStyle5, minLines, maxLines), textStyle5));
                                            boolean z17 = z11 && z12;
                                            boolean z18 = z13;
                                            TextLayoutState textLayoutState3 = textLayoutState2;
                                            TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                                            TextFieldSelectionState textFieldSelectionState8 = textFieldSelectionState7;
                                            boolean z19 = false;
                                            Brush brush2 = brush;
                                            if (z14 && !z15) {
                                                z19 = true;
                                            }
                                            Modifier modifierThen = modifierClipToBounds.then(new TextFieldCoreModifier(z17, z18, textLayoutState3, transformedTextFieldState2, textFieldSelectionState8, brush2, z19, scrollState7, orientation2));
                                            TextLayoutState textLayoutState4 = textLayoutState2;
                                            TransformedTextFieldState transformedTextFieldState3 = transformedTextFieldState;
                                            TextStyle textStyle6 = textStyle5;
                                            boolean z20 = z16;
                                            Function2<Density, Function0<TextLayoutResult>, Unit> function7 = function6;
                                            boolean z21 = z14;
                                            boolean z22 = z11;
                                            boolean z23 = z12;
                                            TextFieldSelectionState textFieldSelectionState9 = textFieldSelectionState7;
                                            boolean z24 = z15;
                                            ComposerKt.sourceInformationMarkerStart($composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
                                            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, true);
                                            int $changed$iv$iv3 = (384 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                            CompositionLocalMap localMap$iv$iv3 = $composer5.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer5, modifierThen);
                                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                            if (!($composer5.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer5.startReusableNode();
                                            if ($composer5.getInserting()) {
                                                function1 = constructor2;
                                                $composer5.createNode(function1);
                                            } else {
                                                function1 = constructor2;
                                                $composer5.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3652constructorimpl($composer5);
                                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                                            }
                                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i26 = ($changed$iv$iv$iv3 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                                            int i27 = ((384 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -1326300454, "C381@19361L648:BasicTextField.kt#423gt5");
                                            BoxKt.Box(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, textLayoutState4.getBringIntoViewRequester()).then(new TextFieldTextLayoutModifier(textLayoutState4, transformedTextFieldState3, textStyle6, z20, function7)), $composer5, 0);
                                            if (z21 && z22 && z23 && textFieldSelectionState9.isInTouchMode()) {
                                                $composer5.startReplaceGroup(-1325530694);
                                                ComposerKt.sourceInformation($composer5, "398@20188L121");
                                                BasicTextFieldKt.TextFieldSelectionHandles(textFieldSelectionState9, $composer5, 0);
                                                if (!z24) {
                                                    $composer5.startReplaceGroup(-1325351669);
                                                    ComposerKt.sourceInformation($composer5, "402@20379L125");
                                                    BasicTextFieldKt.TextFieldCursorHandle(textFieldSelectionState9, $composer5, 0);
                                                    $composer5.endReplaceGroup();
                                                } else {
                                                    $composer5.startReplaceGroup(-1325177728);
                                                    $composer5.endReplaceGroup();
                                                }
                                                $composer5.endReplaceGroup();
                                            } else {
                                                $composer5.startReplaceGroup(-1325155904);
                                                $composer5.endReplaceGroup();
                                            }
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            $composer5.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer5.skipToGroupEnd();
                                    }
                                }, $composer4, 54), $composer4, 6);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, (($dirty >> 3) & 112) | 384);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    keyboardOptions4 = keyboardOptions5;
                    onKeyboardAction6 = onKeyboardAction5;
                    enabled5 = enabled4;
                    modifier3 = modifier2;
                    inputTransformation3 = inputTransformation2;
                    codepointTransformation3 = codepointTransformation2;
                    interactionSource3 = interactionSource2;
                    outputTransformation3 = outputTransformation5;
                    isPassword2 = z2;
                    decorator3 = decorator2;
                    lineLimits3 = lineLimits4;
                    textStyle4 = textStyle3;
                    cursorBrush3 = cursorBrush2;
                    readOnly3 = readOnly2;
                    scrollState4 = scrollState3;
                    function4 = function3;
                } else {
                    onKeyboardAction5 = onKeyboardAction4;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i26 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                int i27 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1236622543, "C343@17621L2973,343@17571L3023:BasicTextField.kt#423gt5");
                $composer2 = $composer3;
                ContextMenu_androidKt.ContextMenuArea(textFieldSelectionState6, enabled4, ComposableLambdaKt.rememberComposableLambda(-673241599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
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

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C345@17737L2847,345@17726L2858:BasicTextField.kt#423gt5");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-673241599, $changed2, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous> (BasicTextField.kt:344)");
                            }
                            TextFieldDecorator nonNullDecorator = decorator2;
                            if (nonNullDecorator == null) {
                                nonNullDecorator = BasicTextFieldKt.DefaultTextFieldDecorator;
                            }
                            final TextFieldLineLimits textFieldLineLimits = lineLimits4;
                            final TextLayoutState textLayoutState2 = textLayoutState;
                            final TextStyle textStyle5 = textStyle3;
                            final boolean z11 = isFocused;
                            final boolean z12 = isWindowFocused;
                            final boolean z13 = isDragHovered;
                            final TransformedTextFieldState transformedTextFieldState = transformedState2;
                            final TextFieldSelectionState textFieldSelectionState7 = textFieldSelectionState6;
                            final Brush brush = cursorBrush2;
                            final boolean z14 = enabled4;
                            final boolean z15 = readOnly2;
                            final ScrollState scrollState7 = scrollState3;
                            final Orientation orientation2 = orientation;
                            final boolean z16 = singleLine;
                            final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function6 = function3;
                            nonNullDecorator.Decoration(ComposableLambdaKt.rememberComposableLambda(1969169726, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1.1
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

                                public final void invoke(Composer $composer5, int $changed3) {
                                    int minLines;
                                    int maxLines;
                                    Function0<ComposeUiNode> function1;
                                    ComposerKt.sourceInformation($composer5, "C356@18098L2472:BasicTextField.kt#423gt5");
                                    if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1969169726, $changed3, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous>.<anonymous> (BasicTextField.kt:346)");
                                        }
                                        if (textFieldLineLimits instanceof TextFieldLineLimits.MultiLine) {
                                            minLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMinHeightInLines();
                                            maxLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMaxHeightInLines();
                                        } else {
                                            minLines = 1;
                                            maxLines = 1;
                                        }
                                        Modifier modifierClipToBounds = ClipKt.clipToBounds(TextFieldSizeKt.textFieldMinSize(HeightInLinesModifierKt.heightInLines(SizeKt.m703heightInVpY3zN4$default(Modifier.INSTANCE, textLayoutState2.m1199getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), textStyle5, minLines, maxLines), textStyle5));
                                        boolean z17 = z11 && z12;
                                        boolean z18 = z13;
                                        TextLayoutState textLayoutState3 = textLayoutState2;
                                        TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                                        TextFieldSelectionState textFieldSelectionState8 = textFieldSelectionState7;
                                        boolean z19 = false;
                                        Brush brush2 = brush;
                                        if (z14 && !z15) {
                                            z19 = true;
                                        }
                                        Modifier modifierThen = modifierClipToBounds.then(new TextFieldCoreModifier(z17, z18, textLayoutState3, transformedTextFieldState2, textFieldSelectionState8, brush2, z19, scrollState7, orientation2));
                                        TextLayoutState textLayoutState4 = textLayoutState2;
                                        TransformedTextFieldState transformedTextFieldState3 = transformedTextFieldState;
                                        TextStyle textStyle6 = textStyle5;
                                        boolean z20 = z16;
                                        Function2<Density, Function0<TextLayoutResult>, Unit> function7 = function6;
                                        boolean z21 = z14;
                                        boolean z22 = z11;
                                        boolean z23 = z12;
                                        TextFieldSelectionState textFieldSelectionState9 = textFieldSelectionState7;
                                        boolean z24 = z15;
                                        ComposerKt.sourceInformationMarkerStart($composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                        Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
                                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, true);
                                        int $changed$iv$iv3 = (384 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                        CompositionLocalMap localMap$iv$iv3 = $composer5.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer5, modifierThen);
                                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                        if (!($composer5.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer5.startReusableNode();
                                        if ($composer5.getInserting()) {
                                            function1 = constructor2;
                                            $composer5.createNode(function1);
                                        } else {
                                            function1 = constructor2;
                                            $composer5.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3652constructorimpl($composer5);
                                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                                        }
                                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i28 = ($changed$iv$iv$iv3 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                                        int i29 = ((384 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -1326300454, "C381@19361L648:BasicTextField.kt#423gt5");
                                        BoxKt.Box(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, textLayoutState4.getBringIntoViewRequester()).then(new TextFieldTextLayoutModifier(textLayoutState4, transformedTextFieldState3, textStyle6, z20, function7)), $composer5, 0);
                                        if (z21 && z22 && z23 && textFieldSelectionState9.isInTouchMode()) {
                                            $composer5.startReplaceGroup(-1325530694);
                                            ComposerKt.sourceInformation($composer5, "398@20188L121");
                                            BasicTextFieldKt.TextFieldSelectionHandles(textFieldSelectionState9, $composer5, 0);
                                            if (!z24) {
                                                $composer5.startReplaceGroup(-1325351669);
                                                ComposerKt.sourceInformation($composer5, "402@20379L125");
                                                BasicTextFieldKt.TextFieldCursorHandle(textFieldSelectionState9, $composer5, 0);
                                                $composer5.endReplaceGroup();
                                            } else {
                                                $composer5.startReplaceGroup(-1325177728);
                                                $composer5.endReplaceGroup();
                                            }
                                            $composer5.endReplaceGroup();
                                        } else {
                                            $composer5.startReplaceGroup(-1325155904);
                                            $composer5.endReplaceGroup();
                                        }
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        $composer5.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), $composer4, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, (($dirty >> 3) & 112) | 384);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                keyboardOptions4 = keyboardOptions5;
                onKeyboardAction6 = onKeyboardAction5;
                enabled5 = enabled4;
                modifier3 = modifier2;
                inputTransformation3 = inputTransformation2;
                codepointTransformation3 = codepointTransformation2;
                interactionSource3 = interactionSource2;
                outputTransformation3 = outputTransformation5;
                isPassword2 = z2;
                decorator3 = decorator2;
                lineLimits3 = lineLimits4;
                textStyle4 = textStyle3;
                cursorBrush3 = cursorBrush2;
                readOnly3 = readOnly2;
                scrollState4 = scrollState3;
                function4 = function3;
            }
            if (codepointTransformation2 == null) {
                SingleLineCodepointTransformation singleLineCodepointTransformation2 = SingleLineCodepointTransformation.INSTANCE;
                if (!singleLine) {
                    singleLineCodepointTransformation2 = null;
                }
                singleLineCodepointTransformation = singleLineCodepointTransformation2;
            } else {
                singleLineCodepointTransformation = codepointTransformation2;
            }
            CodepointTransformation appliedCodepointTransformation = singleLineCodepointTransformation;
            value$iv6 = new TransformedTextFieldState(state, inputTransformation2, appliedCodepointTransformation, outputTransformation2);
            $composer3.updateRememberedValue(value$iv6);
            transformedState = (TransformedTextFieldState) value$iv6;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -1243755818, "CC(remember):BasicTextField.kt#9igjgp");
            invalid$iv = $composer3.changed(transformedState);
            OutputTransformation outputTransformation6 = outputTransformation2;
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv) {
                value$iv = new TextLayoutState();
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = new TextLayoutState();
                $composer3.updateRememberedValue(value$iv);
            }
            final TextLayoutState textLayoutState2 = (TextLayoutState) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -1243752821, "CC(remember):BasicTextField.kt#9igjgp");
            invalid$iv2 = $composer3.changed(transformedState);
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv2) {
            }
            if (isFocused) {
                z3 = false;
            } else {
                z3 = false;
            }
            value$iv2 = new TextFieldSelectionState(transformedState, textLayoutState2, density4, enabled3, readOnly2, z3, z2);
            density = density4;
            $composer3.updateRememberedValue(value$iv2);
            textFieldSelectionState = (TextFieldSelectionState) value$iv2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback2 = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume7 = $composer3.consume(localHapticFeedback2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final HapticFeedback currentHapticFeedback2 = (HapticFeedback) objConsume7;
            ProvidableCompositionLocal<ClipboardManager> localClipboardManager2 = CompositionLocalsKt.getLocalClipboardManager();
            final TextFieldLineLimits lineLimits5 = lineLimits2;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume8 = $composer3.consume(localClipboardManager2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final ClipboardManager currentClipboardManager2 = (ClipboardManager) objConsume8;
            ProvidableCompositionLocal<TextToolbar> localTextToolbar2 = CompositionLocalsKt.getLocalTextToolbar();
            $dirty2 = $dirty1;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume9 = $composer3.consume(localTextToolbar2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final TextToolbar currentTextToolbar2 = (TextToolbar) objConsume9;
            ComposerKt.sourceInformationMarkerStart($composer3, -1243735026, "CC(remember):BasicTextField.kt#9igjgp");
            boolean zChanged2 = $composer3.changed(transformedState);
            if ((57344 & $dirty) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zChangedInstance2 = zChanged2 | z4 | $composer3.changedInstance(textFieldSelectionState) | $composer3.changedInstance(currentHapticFeedback2) | $composer3.changedInstance(currentClipboardManager2) | $composer3.changedInstance(currentTextToolbar2) | $composer3.changed(density);
            if (($dirty & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z11 = zChangedInstance2 | z5;
            if (($dirty & 7168) == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z12 = z11 | z6;
            if (($dirty2 & 3670016) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            invalid$iv3 = z12 | z7;
            density2 = density;
            it$iv = $composer3.rememberedValue();
            if (invalid$iv3) {
                textFieldSelectionState2 = textFieldSelectionState;
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = it$iv;
                    transformedState2 = transformedState;
                    textFieldSelectionState3 = textFieldSelectionState2;
                    density3 = density2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                EffectsKt.SideEffect((Function0) value$iv3, $composer3, 0);
                ComposerKt.sourceInformationMarkerStart($composer3, -1243717287, "CC(remember):BasicTextField.kt#9igjgp");
                invalid$iv4 = $composer3.changedInstance(textFieldSelectionState3);
                Object it$iv9 = $composer3.rememberedValue();
                if (invalid$iv4) {
                    value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                            final TextFieldSelectionState textFieldSelectionState7 = textFieldSelectionState3;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    textFieldSelectionState7.dispose();
                                }
                            };
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                            final TextFieldSelectionState textFieldSelectionState7 = textFieldSelectionState3;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    textFieldSelectionState7.dispose();
                                }
                            };
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                EffectsKt.DisposableEffect(textFieldSelectionState3, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv4, $composer3, 0);
                onKeyboardAction4 = onKeyboardAction3;
                final TextFieldSelectionState textFieldSelectionState7 = textFieldSelectionState3;
                enabled4 = enabled3;
                Modifier modifierFocusable3 = FocusableKt.focusable(modifier2.then(new TextFieldDecoratorModifier(transformedState2, textLayoutState2, textFieldSelectionState7, inputTransformation2, enabled4, readOnly2, keyboardOptions5, onKeyboardAction4, singleLine, interactionSource4)), enabled4, interactionSource4);
                ScrollState scrollState7 = scrollState3;
                if (enabled4) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                Modifier decorationModifiers3 = PointerIconKt.pointerHoverIcon$default(ScrollableKt.scrollable(modifierFocusable3, scrollState7, orientation, (16 & 4) != 0 ? true : z8, (16 & 8) != 0 ? false : ScrollableDefaults.INSTANCE.reverseDirection(layoutDirection, orientation, false), (16 & 16) != 0 ? null : null, (16 & 32) != 0 ? null : interactionSource4), TextPointerIcon_androidKt.getTextPointerIcon(), false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, true);
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, decorationModifiers3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function0 = constructor;
                    $composer3.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3652constructorimpl($composer3);
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    onKeyboardAction5 = onKeyboardAction4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i28 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i29 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1236622543, "C343@17621L2973,343@17571L3023:BasicTextField.kt#423gt5");
                    $composer2 = $composer3;
                    ContextMenu_androidKt.ContextMenuArea(textFieldSelectionState7, enabled4, ComposableLambdaKt.rememberComposableLambda(-673241599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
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

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C345@17737L2847,345@17726L2858:BasicTextField.kt#423gt5");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-673241599, $changed2, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous> (BasicTextField.kt:344)");
                                }
                                TextFieldDecorator nonNullDecorator = decorator2;
                                if (nonNullDecorator == null) {
                                    nonNullDecorator = BasicTextFieldKt.DefaultTextFieldDecorator;
                                }
                                final TextFieldLineLimits textFieldLineLimits = lineLimits5;
                                final TextLayoutState textLayoutState3 = textLayoutState2;
                                final TextStyle textStyle5 = textStyle3;
                                final boolean z13 = isFocused;
                                final boolean z14 = isWindowFocused;
                                final boolean z15 = isDragHovered;
                                final TransformedTextFieldState transformedTextFieldState = transformedState2;
                                final TextFieldSelectionState textFieldSelectionState8 = textFieldSelectionState7;
                                final Brush brush = cursorBrush2;
                                final boolean z16 = enabled4;
                                final boolean z17 = readOnly2;
                                final ScrollState scrollState8 = scrollState3;
                                final Orientation orientation2 = orientation;
                                final boolean z18 = singleLine;
                                final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function6 = function3;
                                nonNullDecorator.Decoration(ComposableLambdaKt.rememberComposableLambda(1969169726, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1.1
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

                                    public final void invoke(Composer $composer5, int $changed3) {
                                        int minLines;
                                        int maxLines;
                                        Function0<ComposeUiNode> function1;
                                        ComposerKt.sourceInformation($composer5, "C356@18098L2472:BasicTextField.kt#423gt5");
                                        if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1969169726, $changed3, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous>.<anonymous> (BasicTextField.kt:346)");
                                            }
                                            if (textFieldLineLimits instanceof TextFieldLineLimits.MultiLine) {
                                                minLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMinHeightInLines();
                                                maxLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMaxHeightInLines();
                                            } else {
                                                minLines = 1;
                                                maxLines = 1;
                                            }
                                            Modifier modifierClipToBounds = ClipKt.clipToBounds(TextFieldSizeKt.textFieldMinSize(HeightInLinesModifierKt.heightInLines(SizeKt.m703heightInVpY3zN4$default(Modifier.INSTANCE, textLayoutState3.m1199getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), textStyle5, minLines, maxLines), textStyle5));
                                            boolean z19 = z13 && z14;
                                            boolean z110 = z15;
                                            TextLayoutState textLayoutState4 = textLayoutState3;
                                            TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                                            TextFieldSelectionState textFieldSelectionState9 = textFieldSelectionState8;
                                            boolean z111 = false;
                                            Brush brush2 = brush;
                                            if (z16 && !z17) {
                                                z111 = true;
                                            }
                                            Modifier modifierThen = modifierClipToBounds.then(new TextFieldCoreModifier(z19, z110, textLayoutState4, transformedTextFieldState2, textFieldSelectionState9, brush2, z111, scrollState8, orientation2));
                                            TextLayoutState textLayoutState5 = textLayoutState3;
                                            TransformedTextFieldState transformedTextFieldState3 = transformedTextFieldState;
                                            TextStyle textStyle6 = textStyle5;
                                            boolean z20 = z18;
                                            Function2<Density, Function0<TextLayoutResult>, Unit> function7 = function6;
                                            boolean z21 = z16;
                                            boolean z22 = z13;
                                            boolean z23 = z14;
                                            TextFieldSelectionState textFieldSelectionState10 = textFieldSelectionState8;
                                            boolean z24 = z17;
                                            ComposerKt.sourceInformationMarkerStart($composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                            Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
                                            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, true);
                                            int $changed$iv$iv4 = (384 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                            CompositionLocalMap localMap$iv$iv4 = $composer5.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer5, modifierThen);
                                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                            if (!($composer5.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer5.startReusableNode();
                                            if ($composer5.getInserting()) {
                                                function1 = constructor2;
                                                $composer5.createNode(function1);
                                            } else {
                                                function1 = constructor2;
                                                $composer5.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3652constructorimpl($composer5);
                                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                                            }
                                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i210 = ($changed$iv$iv$iv4 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                                            int i211 = ((384 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -1326300454, "C381@19361L648:BasicTextField.kt#423gt5");
                                            BoxKt.Box(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, textLayoutState5.getBringIntoViewRequester()).then(new TextFieldTextLayoutModifier(textLayoutState5, transformedTextFieldState3, textStyle6, z20, function7)), $composer5, 0);
                                            if (z21 && z22 && z23 && textFieldSelectionState10.isInTouchMode()) {
                                                $composer5.startReplaceGroup(-1325530694);
                                                ComposerKt.sourceInformation($composer5, "398@20188L121");
                                                BasicTextFieldKt.TextFieldSelectionHandles(textFieldSelectionState10, $composer5, 0);
                                                if (!z24) {
                                                    $composer5.startReplaceGroup(-1325351669);
                                                    ComposerKt.sourceInformation($composer5, "402@20379L125");
                                                    BasicTextFieldKt.TextFieldCursorHandle(textFieldSelectionState10, $composer5, 0);
                                                    $composer5.endReplaceGroup();
                                                } else {
                                                    $composer5.startReplaceGroup(-1325177728);
                                                    $composer5.endReplaceGroup();
                                                }
                                                $composer5.endReplaceGroup();
                                            } else {
                                                $composer5.startReplaceGroup(-1325155904);
                                                $composer5.endReplaceGroup();
                                            }
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            $composer5.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer5.skipToGroupEnd();
                                    }
                                }, $composer4, 54), $composer4, 6);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, (($dirty >> 3) & 112) | 384);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    keyboardOptions4 = keyboardOptions5;
                    onKeyboardAction6 = onKeyboardAction5;
                    enabled5 = enabled4;
                    modifier3 = modifier2;
                    inputTransformation3 = inputTransformation2;
                    codepointTransformation3 = codepointTransformation2;
                    interactionSource3 = interactionSource2;
                    outputTransformation3 = outputTransformation6;
                    isPassword2 = z2;
                    decorator3 = decorator2;
                    lineLimits3 = lineLimits5;
                    textStyle4 = textStyle3;
                    cursorBrush3 = cursorBrush2;
                    readOnly3 = readOnly2;
                    scrollState4 = scrollState3;
                    function4 = function3;
                } else {
                    onKeyboardAction5 = onKeyboardAction4;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i210 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                int i211 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1236622543, "C343@17621L2973,343@17571L3023:BasicTextField.kt#423gt5");
                $composer2 = $composer3;
                ContextMenu_androidKt.ContextMenuArea(textFieldSelectionState7, enabled4, ComposableLambdaKt.rememberComposableLambda(-673241599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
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

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C345@17737L2847,345@17726L2858:BasicTextField.kt#423gt5");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-673241599, $changed2, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous> (BasicTextField.kt:344)");
                            }
                            TextFieldDecorator nonNullDecorator = decorator2;
                            if (nonNullDecorator == null) {
                                nonNullDecorator = BasicTextFieldKt.DefaultTextFieldDecorator;
                            }
                            final TextFieldLineLimits textFieldLineLimits = lineLimits5;
                            final TextLayoutState textLayoutState3 = textLayoutState2;
                            final TextStyle textStyle5 = textStyle3;
                            final boolean z13 = isFocused;
                            final boolean z14 = isWindowFocused;
                            final boolean z15 = isDragHovered;
                            final TransformedTextFieldState transformedTextFieldState = transformedState2;
                            final TextFieldSelectionState textFieldSelectionState8 = textFieldSelectionState7;
                            final Brush brush = cursorBrush2;
                            final boolean z16 = enabled4;
                            final boolean z17 = readOnly2;
                            final ScrollState scrollState8 = scrollState3;
                            final Orientation orientation2 = orientation;
                            final boolean z18 = singleLine;
                            final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function6 = function3;
                            nonNullDecorator.Decoration(ComposableLambdaKt.rememberComposableLambda(1969169726, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1.1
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

                                public final void invoke(Composer $composer5, int $changed3) {
                                    int minLines;
                                    int maxLines;
                                    Function0<ComposeUiNode> function1;
                                    ComposerKt.sourceInformation($composer5, "C356@18098L2472:BasicTextField.kt#423gt5");
                                    if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1969169726, $changed3, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous>.<anonymous> (BasicTextField.kt:346)");
                                        }
                                        if (textFieldLineLimits instanceof TextFieldLineLimits.MultiLine) {
                                            minLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMinHeightInLines();
                                            maxLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMaxHeightInLines();
                                        } else {
                                            minLines = 1;
                                            maxLines = 1;
                                        }
                                        Modifier modifierClipToBounds = ClipKt.clipToBounds(TextFieldSizeKt.textFieldMinSize(HeightInLinesModifierKt.heightInLines(SizeKt.m703heightInVpY3zN4$default(Modifier.INSTANCE, textLayoutState3.m1199getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), textStyle5, minLines, maxLines), textStyle5));
                                        boolean z19 = z13 && z14;
                                        boolean z110 = z15;
                                        TextLayoutState textLayoutState4 = textLayoutState3;
                                        TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                                        TextFieldSelectionState textFieldSelectionState9 = textFieldSelectionState8;
                                        boolean z111 = false;
                                        Brush brush2 = brush;
                                        if (z16 && !z17) {
                                            z111 = true;
                                        }
                                        Modifier modifierThen = modifierClipToBounds.then(new TextFieldCoreModifier(z19, z110, textLayoutState4, transformedTextFieldState2, textFieldSelectionState9, brush2, z111, scrollState8, orientation2));
                                        TextLayoutState textLayoutState5 = textLayoutState3;
                                        TransformedTextFieldState transformedTextFieldState3 = transformedTextFieldState;
                                        TextStyle textStyle6 = textStyle5;
                                        boolean z20 = z18;
                                        Function2<Density, Function0<TextLayoutResult>, Unit> function7 = function6;
                                        boolean z21 = z16;
                                        boolean z22 = z13;
                                        boolean z23 = z14;
                                        TextFieldSelectionState textFieldSelectionState10 = textFieldSelectionState8;
                                        boolean z24 = z17;
                                        ComposerKt.sourceInformationMarkerStart($composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                        Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
                                        MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, true);
                                        int $changed$iv$iv4 = (384 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                        CompositionLocalMap localMap$iv$iv4 = $composer5.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer5, modifierThen);
                                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                        if (!($composer5.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer5.startReusableNode();
                                        if ($composer5.getInserting()) {
                                            function1 = constructor2;
                                            $composer5.createNode(function1);
                                        } else {
                                            function1 = constructor2;
                                            $composer5.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3652constructorimpl($composer5);
                                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                                        }
                                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i212 = ($changed$iv$iv$iv4 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                                        int i213 = ((384 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -1326300454, "C381@19361L648:BasicTextField.kt#423gt5");
                                        BoxKt.Box(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, textLayoutState5.getBringIntoViewRequester()).then(new TextFieldTextLayoutModifier(textLayoutState5, transformedTextFieldState3, textStyle6, z20, function7)), $composer5, 0);
                                        if (z21 && z22 && z23 && textFieldSelectionState10.isInTouchMode()) {
                                            $composer5.startReplaceGroup(-1325530694);
                                            ComposerKt.sourceInformation($composer5, "398@20188L121");
                                            BasicTextFieldKt.TextFieldSelectionHandles(textFieldSelectionState10, $composer5, 0);
                                            if (!z24) {
                                                $composer5.startReplaceGroup(-1325351669);
                                                ComposerKt.sourceInformation($composer5, "402@20379L125");
                                                BasicTextFieldKt.TextFieldCursorHandle(textFieldSelectionState10, $composer5, 0);
                                                $composer5.endReplaceGroup();
                                            } else {
                                                $composer5.startReplaceGroup(-1325177728);
                                                $composer5.endReplaceGroup();
                                            }
                                            $composer5.endReplaceGroup();
                                        } else {
                                            $composer5.startReplaceGroup(-1325155904);
                                            $composer5.endReplaceGroup();
                                        }
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        $composer5.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), $composer4, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, (($dirty >> 3) & 112) | 384);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                keyboardOptions4 = keyboardOptions5;
                onKeyboardAction6 = onKeyboardAction5;
                enabled5 = enabled4;
                modifier3 = modifier2;
                inputTransformation3 = inputTransformation2;
                codepointTransformation3 = codepointTransformation2;
                interactionSource3 = interactionSource2;
                outputTransformation3 = outputTransformation6;
                isPassword2 = z2;
                decorator3 = decorator2;
                lineLimits3 = lineLimits5;
                textStyle4 = textStyle3;
                cursorBrush3 = cursorBrush2;
                readOnly3 = readOnly2;
                scrollState4 = scrollState3;
                function4 = function3;
            } else {
                textFieldSelectionState2 = textFieldSelectionState;
            }
            final InputTransformation inputTransformation5 = inputTransformation2;
            final boolean isPassword4 = z2;
            final TextFieldSelectionState textFieldSelectionState8 = textFieldSelectionState2;
            final boolean enabled7 = enabled3;
            final boolean readOnly6 = readOnly2;
            Object obj2 = new Function0<Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    transformedState.update(inputTransformation5);
                    textFieldSelectionState8.update(currentHapticFeedback2, currentClipboardManager2, currentTextToolbar2, density2, enabled7, readOnly6, isPassword4);
                }
            };
            transformedState2 = transformedState;
            textFieldSelectionState3 = textFieldSelectionState8;
            density3 = density2;
            value$iv3 = (Function0) obj2;
            $composer3.updateRememberedValue(value$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.SideEffect((Function0) value$iv3, $composer3, 0);
            ComposerKt.sourceInformationMarkerStart($composer3, -1243717287, "CC(remember):BasicTextField.kt#9igjgp");
            invalid$iv4 = $composer3.changedInstance(textFieldSelectionState3);
            Object it$iv10 = $composer3.rememberedValue();
            if (invalid$iv4) {
                value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                        final TextFieldSelectionState textFieldSelectionState9 = textFieldSelectionState3;
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                textFieldSelectionState9.dispose();
                            }
                        };
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                        final TextFieldSelectionState textFieldSelectionState9 = textFieldSelectionState3;
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                textFieldSelectionState9.dispose();
                            }
                        };
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.DisposableEffect(textFieldSelectionState3, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv4, $composer3, 0);
            onKeyboardAction4 = onKeyboardAction3;
            final TextFieldSelectionState textFieldSelectionState9 = textFieldSelectionState3;
            enabled4 = enabled3;
            Modifier modifierFocusable4 = FocusableKt.focusable(modifier2.then(new TextFieldDecoratorModifier(transformedState2, textLayoutState2, textFieldSelectionState9, inputTransformation2, enabled4, readOnly2, keyboardOptions5, onKeyboardAction4, singleLine, interactionSource4)), enabled4, interactionSource4);
            ScrollState scrollState8 = scrollState3;
            if (enabled4) {
                z8 = false;
            } else {
                z8 = false;
            }
            Modifier decorationModifiers4 = PointerIconKt.pointerHoverIcon$default(ScrollableKt.scrollable(modifierFocusable4, scrollState8, orientation, (16 & 4) != 0 ? true : z8, (16 & 8) != 0 ? false : ScrollableDefaults.INSTANCE.reverseDirection(layoutDirection, orientation, false), (16 & 16) != 0 ? null : null, (16 & 32) != 0 ? null : interactionSource4), TextPointerIcon_androidKt.getTextPointerIcon(), false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, true);
            int $changed$iv$iv4 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, decorationModifiers4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m3652constructorimpl($composer3);
            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                onKeyboardAction5 = onKeyboardAction4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i212 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                int i213 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1236622543, "C343@17621L2973,343@17571L3023:BasicTextField.kt#423gt5");
                $composer2 = $composer3;
                ContextMenu_androidKt.ContextMenuArea(textFieldSelectionState9, enabled4, ComposableLambdaKt.rememberComposableLambda(-673241599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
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

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C345@17737L2847,345@17726L2858:BasicTextField.kt#423gt5");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-673241599, $changed2, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous> (BasicTextField.kt:344)");
                            }
                            TextFieldDecorator nonNullDecorator = decorator2;
                            if (nonNullDecorator == null) {
                                nonNullDecorator = BasicTextFieldKt.DefaultTextFieldDecorator;
                            }
                            final TextFieldLineLimits textFieldLineLimits = lineLimits5;
                            final TextLayoutState textLayoutState3 = textLayoutState2;
                            final TextStyle textStyle5 = textStyle3;
                            final boolean z13 = isFocused;
                            final boolean z14 = isWindowFocused;
                            final boolean z15 = isDragHovered;
                            final TransformedTextFieldState transformedTextFieldState = transformedState2;
                            final TextFieldSelectionState textFieldSelectionState10 = textFieldSelectionState9;
                            final Brush brush = cursorBrush2;
                            final boolean z16 = enabled4;
                            final boolean z17 = readOnly2;
                            final ScrollState scrollState9 = scrollState3;
                            final Orientation orientation2 = orientation;
                            final boolean z18 = singleLine;
                            final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function6 = function3;
                            nonNullDecorator.Decoration(ComposableLambdaKt.rememberComposableLambda(1969169726, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1.1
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

                                public final void invoke(Composer $composer5, int $changed3) {
                                    int minLines;
                                    int maxLines;
                                    Function0<ComposeUiNode> function1;
                                    ComposerKt.sourceInformation($composer5, "C356@18098L2472:BasicTextField.kt#423gt5");
                                    if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1969169726, $changed3, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous>.<anonymous> (BasicTextField.kt:346)");
                                        }
                                        if (textFieldLineLimits instanceof TextFieldLineLimits.MultiLine) {
                                            minLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMinHeightInLines();
                                            maxLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMaxHeightInLines();
                                        } else {
                                            minLines = 1;
                                            maxLines = 1;
                                        }
                                        Modifier modifierClipToBounds = ClipKt.clipToBounds(TextFieldSizeKt.textFieldMinSize(HeightInLinesModifierKt.heightInLines(SizeKt.m703heightInVpY3zN4$default(Modifier.INSTANCE, textLayoutState3.m1199getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), textStyle5, minLines, maxLines), textStyle5));
                                        boolean z19 = z13 && z14;
                                        boolean z110 = z15;
                                        TextLayoutState textLayoutState4 = textLayoutState3;
                                        TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                                        TextFieldSelectionState textFieldSelectionState11 = textFieldSelectionState10;
                                        boolean z111 = false;
                                        Brush brush2 = brush;
                                        if (z16 && !z17) {
                                            z111 = true;
                                        }
                                        Modifier modifierThen = modifierClipToBounds.then(new TextFieldCoreModifier(z19, z110, textLayoutState4, transformedTextFieldState2, textFieldSelectionState11, brush2, z111, scrollState9, orientation2));
                                        TextLayoutState textLayoutState5 = textLayoutState3;
                                        TransformedTextFieldState transformedTextFieldState3 = transformedTextFieldState;
                                        TextStyle textStyle6 = textStyle5;
                                        boolean z20 = z18;
                                        Function2<Density, Function0<TextLayoutResult>, Unit> function7 = function6;
                                        boolean z21 = z16;
                                        boolean z22 = z13;
                                        boolean z23 = z14;
                                        TextFieldSelectionState textFieldSelectionState12 = textFieldSelectionState10;
                                        boolean z24 = z17;
                                        ComposerKt.sourceInformationMarkerStart($composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                        Alignment contentAlignment$iv5 = Alignment.INSTANCE.getTopStart();
                                        MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, true);
                                        int $changed$iv$iv5 = (384 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                        CompositionLocalMap localMap$iv$iv5 = $composer5.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer5, modifierThen);
                                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                        if (!($composer5.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer5.startReusableNode();
                                        if ($composer5.getInserting()) {
                                            function1 = constructor2;
                                            $composer5.createNode(function1);
                                        } else {
                                            function1 = constructor2;
                                            $composer5.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3652constructorimpl($composer5);
                                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                                        }
                                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i214 = ($changed$iv$iv$iv5 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                                        int i215 = ((384 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -1326300454, "C381@19361L648:BasicTextField.kt#423gt5");
                                        BoxKt.Box(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, textLayoutState5.getBringIntoViewRequester()).then(new TextFieldTextLayoutModifier(textLayoutState5, transformedTextFieldState3, textStyle6, z20, function7)), $composer5, 0);
                                        if (z21 && z22 && z23 && textFieldSelectionState12.isInTouchMode()) {
                                            $composer5.startReplaceGroup(-1325530694);
                                            ComposerKt.sourceInformation($composer5, "398@20188L121");
                                            BasicTextFieldKt.TextFieldSelectionHandles(textFieldSelectionState12, $composer5, 0);
                                            if (!z24) {
                                                $composer5.startReplaceGroup(-1325351669);
                                                ComposerKt.sourceInformation($composer5, "402@20379L125");
                                                BasicTextFieldKt.TextFieldCursorHandle(textFieldSelectionState12, $composer5, 0);
                                                $composer5.endReplaceGroup();
                                            } else {
                                                $composer5.startReplaceGroup(-1325177728);
                                                $composer5.endReplaceGroup();
                                            }
                                            $composer5.endReplaceGroup();
                                        } else {
                                            $composer5.startReplaceGroup(-1325155904);
                                            $composer5.endReplaceGroup();
                                        }
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        $composer5.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), $composer4, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, (($dirty >> 3) & 112) | 384);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                keyboardOptions4 = keyboardOptions5;
                onKeyboardAction6 = onKeyboardAction5;
                enabled5 = enabled4;
                modifier3 = modifier2;
                inputTransformation3 = inputTransformation2;
                codepointTransformation3 = codepointTransformation2;
                interactionSource3 = interactionSource2;
                outputTransformation3 = outputTransformation6;
                isPassword2 = z2;
                decorator3 = decorator2;
                lineLimits3 = lineLimits5;
                textStyle4 = textStyle3;
                cursorBrush3 = cursorBrush2;
                readOnly3 = readOnly2;
                scrollState4 = scrollState3;
                function4 = function3;
            } else {
                onKeyboardAction5 = onKeyboardAction4;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i214 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
            int i215 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1236622543, "C343@17621L2973,343@17571L3023:BasicTextField.kt#423gt5");
            $composer2 = $composer3;
            ContextMenu_androidKt.ContextMenuArea(textFieldSelectionState9, enabled4, ComposableLambdaKt.rememberComposableLambda(-673241599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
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

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C345@17737L2847,345@17726L2858:BasicTextField.kt#423gt5");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-673241599, $changed2, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous> (BasicTextField.kt:344)");
                        }
                        TextFieldDecorator nonNullDecorator = decorator2;
                        if (nonNullDecorator == null) {
                            nonNullDecorator = BasicTextFieldKt.DefaultTextFieldDecorator;
                        }
                        final TextFieldLineLimits textFieldLineLimits = lineLimits5;
                        final TextLayoutState textLayoutState3 = textLayoutState2;
                        final TextStyle textStyle5 = textStyle3;
                        final boolean z13 = isFocused;
                        final boolean z14 = isWindowFocused;
                        final boolean z15 = isDragHovered;
                        final TransformedTextFieldState transformedTextFieldState = transformedState2;
                        final TextFieldSelectionState textFieldSelectionState10 = textFieldSelectionState9;
                        final Brush brush = cursorBrush2;
                        final boolean z16 = enabled4;
                        final boolean z17 = readOnly2;
                        final ScrollState scrollState9 = scrollState3;
                        final Orientation orientation2 = orientation;
                        final boolean z18 = singleLine;
                        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function6 = function3;
                        nonNullDecorator.Decoration(ComposableLambdaKt.rememberComposableLambda(1969169726, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1.1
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

                            public final void invoke(Composer $composer5, int $changed3) {
                                int minLines;
                                int maxLines;
                                Function0<ComposeUiNode> function1;
                                ComposerKt.sourceInformation($composer5, "C356@18098L2472:BasicTextField.kt#423gt5");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1969169726, $changed3, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous>.<anonymous> (BasicTextField.kt:346)");
                                    }
                                    if (textFieldLineLimits instanceof TextFieldLineLimits.MultiLine) {
                                        minLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMinHeightInLines();
                                        maxLines = ((TextFieldLineLimits.MultiLine) textFieldLineLimits).getMaxHeightInLines();
                                    } else {
                                        minLines = 1;
                                        maxLines = 1;
                                    }
                                    Modifier modifierClipToBounds = ClipKt.clipToBounds(TextFieldSizeKt.textFieldMinSize(HeightInLinesModifierKt.heightInLines(SizeKt.m703heightInVpY3zN4$default(Modifier.INSTANCE, textLayoutState3.m1199getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), textStyle5, minLines, maxLines), textStyle5));
                                    boolean z19 = z13 && z14;
                                    boolean z110 = z15;
                                    TextLayoutState textLayoutState4 = textLayoutState3;
                                    TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                                    TextFieldSelectionState textFieldSelectionState11 = textFieldSelectionState10;
                                    boolean z111 = false;
                                    Brush brush2 = brush;
                                    if (z16 && !z17) {
                                        z111 = true;
                                    }
                                    Modifier modifierThen = modifierClipToBounds.then(new TextFieldCoreModifier(z19, z110, textLayoutState4, transformedTextFieldState2, textFieldSelectionState11, brush2, z111, scrollState9, orientation2));
                                    TextLayoutState textLayoutState5 = textLayoutState3;
                                    TransformedTextFieldState transformedTextFieldState3 = transformedTextFieldState;
                                    TextStyle textStyle6 = textStyle5;
                                    boolean z20 = z18;
                                    Function2<Density, Function0<TextLayoutResult>, Unit> function7 = function6;
                                    boolean z21 = z16;
                                    boolean z22 = z13;
                                    boolean z23 = z14;
                                    TextFieldSelectionState textFieldSelectionState12 = textFieldSelectionState10;
                                    boolean z24 = z17;
                                    ComposerKt.sourceInformationMarkerStart($composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                    Alignment contentAlignment$iv5 = Alignment.INSTANCE.getTopStart();
                                    MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, true);
                                    int $changed$iv$iv5 = (384 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                    CompositionLocalMap localMap$iv$iv5 = $composer5.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer5, modifierThen);
                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!($composer5.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer5.startReusableNode();
                                    if ($composer5.getInserting()) {
                                        function1 = constructor2;
                                        $composer5.createNode(function1);
                                    } else {
                                        function1 = constructor2;
                                        $composer5.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3652constructorimpl($composer5);
                                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                                    }
                                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i216 = ($changed$iv$iv$iv5 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                                    int i217 = ((384 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -1326300454, "C381@19361L648:BasicTextField.kt#423gt5");
                                    BoxKt.Box(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, textLayoutState5.getBringIntoViewRequester()).then(new TextFieldTextLayoutModifier(textLayoutState5, transformedTextFieldState3, textStyle6, z20, function7)), $composer5, 0);
                                    if (z21 && z22 && z23 && textFieldSelectionState12.isInTouchMode()) {
                                        $composer5.startReplaceGroup(-1325530694);
                                        ComposerKt.sourceInformation($composer5, "398@20188L121");
                                        BasicTextFieldKt.TextFieldSelectionHandles(textFieldSelectionState12, $composer5, 0);
                                        if (!z24) {
                                            $composer5.startReplaceGroup(-1325351669);
                                            ComposerKt.sourceInformation($composer5, "402@20379L125");
                                            BasicTextFieldKt.TextFieldCursorHandle(textFieldSelectionState12, $composer5, 0);
                                            $composer5.endReplaceGroup();
                                        } else {
                                            $composer5.startReplaceGroup(-1325177728);
                                            $composer5.endReplaceGroup();
                                        }
                                        $composer5.endReplaceGroup();
                                    } else {
                                        $composer5.startReplaceGroup(-1325155904);
                                        $composer5.endReplaceGroup();
                                    }
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    $composer5.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, (($dirty >> 3) & 112) | 384);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            keyboardOptions4 = keyboardOptions5;
            onKeyboardAction6 = onKeyboardAction5;
            enabled5 = enabled4;
            modifier3 = modifier2;
            inputTransformation3 = inputTransformation2;
            codepointTransformation3 = codepointTransformation2;
            interactionSource3 = interactionSource2;
            outputTransformation3 = outputTransformation6;
            isPassword2 = z2;
            decorator3 = decorator2;
            lineLimits3 = lineLimits5;
            textStyle4 = textStyle3;
            cursorBrush3 = cursorBrush2;
            readOnly3 = readOnly2;
            scrollState4 = scrollState3;
            function4 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.5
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

                public final void invoke(Composer composer, int i30) {
                    BasicTextFieldKt.BasicTextField(state, modifier3, enabled5, readOnly3, inputTransformation3, textStyle4, keyboardOptions4, onKeyboardAction6, lineLimits3, function4, interactionSource3, cursorBrush3, codepointTransformation3, outputTransformation3, decorator3, scrollState4, isPassword2, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i);
                }
            });
        }
    }

    public static final void TextFieldCursorHandle(final TextFieldSelectionState selectionState, Composer $composer, final int $changed) {
        Object value$iv;
        OffsetProvider value$iv2;
        BasicTextFieldKt$TextFieldCursorHandle$2$1 value$iv3;
        Composer $composer2 = $composer.startRestartGroup(1991581797);
        ComposerKt.sourceInformation($composer2, "C(TextFieldCursorHandle)416@20789L124:BasicTextField.kt#423gt5");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(selectionState) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1991581797, $dirty, -1, "androidx.compose.foundation.text.TextFieldCursorHandle (BasicTextField.kt:414)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, -425876736, "CC(remember):BasicTextField.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt.derivedStateOf(new Function0<TextFieldHandleState>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$cursorHandleState$2$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final TextFieldHandleState invoke() {
                        return selectionState.getCursorHandleState$foundation_release(false);
                    }
                });
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            State cursorHandleState$delegate = (State) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (TextFieldCursorHandle$lambda$9(cursorHandleState$delegate).getVisible()) {
                $composer2.startReplaceGroup(-317108348);
                ComposerKt.sourceInformation($composer2, "423@21002L142,429@21224L87,422@20959L426");
                ComposerKt.sourceInformationMarkerStart($composer2, -425869902, "CC(remember):BasicTextField.kt#9igjgp");
                boolean invalid$iv = $composer2.changedInstance(selectionState);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new OffsetProvider() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$1$1
                        @Override // androidx.compose.foundation.text.selection.OffsetProvider
                        /* JADX INFO: renamed from: provide-F1C5BW0, reason: not valid java name */
                        public final long mo959provideF1C5BW0() {
                            return selectionState.getCursorHandleState$foundation_release(true).m1228getPositionF1C5BW0();
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                OffsetProvider offsetProvider = (OffsetProvider) value$iv2;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -425862853, "CC(remember):BasicTextField.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changedInstance(selectionState);
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new BasicTextFieldKt$TextFieldCursorHandle$2$1(selectionState, null);
                    $composer2.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                AndroidCursorHandle_androidKt.m956CursorHandleUSBMPiE(offsetProvider, SuspendingPointerInputFilterKt.pointerInput(companion, selectionState, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv3), MinTouchTargetSizeForHandles, $composer2, 384, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-316683586);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.TextFieldCursorHandle.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i) {
                    BasicTextFieldKt.TextFieldCursorHandle(selectionState, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    private static final TextFieldHandleState TextFieldCursorHandle$lambda$9(State<TextFieldHandleState> state) {
        Object thisObj$iv = state.getValue();
        return (TextFieldHandleState) thisObj$iv;
    }

    public static final void TextFieldSelectionHandles(final TextFieldSelectionState selectionState, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        OffsetProvider value$iv3;
        BasicTextFieldKt$TextFieldSelectionHandles$4$1 value$iv4;
        OffsetProvider value$iv5;
        BasicTextFieldKt$TextFieldSelectionHandles$2$1 value$iv6;
        Composer $composer2 = $composer.startRestartGroup(2025287684);
        ComposerKt.sourceInformation($composer2, "C(TextFieldSelectionHandles)442@21589L149,465@22467L150:BasicTextField.kt#423gt5");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(selectionState) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2025287684, $dirty2, -1, "androidx.compose.foundation.text.TextFieldSelectionHandles (BasicTextField.kt:440)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, -1983345958, "CC(remember):BasicTextField.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt.derivedStateOf(new Function0<TextFieldHandleState>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$startHandleState$2$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final TextFieldHandleState invoke() {
                        return selectionState.getSelectionHandleState$foundation_release(true, false);
                    }
                });
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            State startHandleState$delegate = (State) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (TextFieldSelectionHandles$lambda$13(startHandleState$delegate).getVisible()) {
                $composer2.startReplaceGroup(-1353986043);
                ComposerKt.sourceInformation($composer2, "449@21829L167,457@22207L86,448@21783L584");
                ComposerKt.sourceInformationMarkerStart($composer2, -1983338260, "CC(remember):BasicTextField.kt#9igjgp");
                boolean invalid$iv = $composer2.changedInstance(selectionState);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = new OffsetProvider() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$1$1
                        @Override // androidx.compose.foundation.text.selection.OffsetProvider
                        /* JADX INFO: renamed from: provide-F1C5BW0 */
                        public final long mo959provideF1C5BW0() {
                            return selectionState.getSelectionHandleState$foundation_release(true, true).m1228getPositionF1C5BW0();
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv2;
                }
                OffsetProvider offsetProvider = (OffsetProvider) value$iv5;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ResolvedTextDirection direction = TextFieldSelectionHandles$lambda$13(startHandleState$delegate).getDirection();
                boolean handlesCrossed = TextFieldSelectionHandles$lambda$13(startHandleState$delegate).getHandlesCrossed();
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1983326245, "CC(remember):BasicTextField.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changedInstance(selectionState);
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv6 = new BasicTextFieldKt$TextFieldSelectionHandles$2$1(selectionState, null);
                    $composer2.updateRememberedValue(value$iv6);
                } else {
                    value$iv6 = it$iv3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                AndroidSelectionHandles_androidKt.m1307SelectionHandlepzduO1o(offsetProvider, true, direction, handlesCrossed, MinTouchTargetSizeForHandles, SuspendingPointerInputFilterKt.pointerInput(companion, selectionState, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv6), $composer2, 24624, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1353409443);
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerStart($composer2, -1983317861, "CC(remember):BasicTextField.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt.derivedStateOf(new Function0<TextFieldHandleState>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$endHandleState$2$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final TextFieldHandleState invoke() {
                        return selectionState.getSelectionHandleState$foundation_release(false, false);
                    }
                });
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv4;
            }
            State endHandleState$delegate = (State) value$iv2;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (TextFieldSelectionHandles$lambda$17(endHandleState$delegate).getVisible()) {
                $composer2.startReplaceGroup(-1353116090);
                ComposerKt.sourceInformation($composer2, "472@22706L168,480@23082L87,471@22660L583");
                ComposerKt.sourceInformationMarkerStart($composer2, -1983310195, "CC(remember):BasicTextField.kt#9igjgp");
                boolean invalid$iv3 = $composer2.changedInstance(selectionState);
                Object it$iv5 = $composer2.rememberedValue();
                if (invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new OffsetProvider() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$3$1
                        @Override // androidx.compose.foundation.text.selection.OffsetProvider
                        /* JADX INFO: renamed from: provide-F1C5BW0 */
                        public final long mo959provideF1C5BW0() {
                            return selectionState.getSelectionHandleState$foundation_release(false, true).m1228getPositionF1C5BW0();
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv5;
                }
                OffsetProvider offsetProvider2 = (OffsetProvider) value$iv3;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ResolvedTextDirection direction2 = TextFieldSelectionHandles$lambda$17(endHandleState$delegate).getDirection();
                boolean handlesCrossed2 = TextFieldSelectionHandles$lambda$17(endHandleState$delegate).getHandlesCrossed();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1983298244, "CC(remember):BasicTextField.kt#9igjgp");
                boolean invalid$iv4 = $composer2.changedInstance(selectionState);
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv4 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new BasicTextFieldKt$TextFieldSelectionHandles$4$1(selectionState, null);
                    $composer2.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv6;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                AndroidSelectionHandles_androidKt.m1307SelectionHandlepzduO1o(offsetProvider2, false, direction2, handlesCrossed2, MinTouchTargetSizeForHandles, SuspendingPointerInputFilterKt.pointerInput(companion2, selectionState, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv4), $composer2, 24624, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1352540451);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.TextFieldSelectionHandles.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i) {
                    BasicTextFieldKt.TextFieldSelectionHandles(selectionState, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    private static final TextFieldHandleState TextFieldSelectionHandles$lambda$13(State<TextFieldHandleState> state) {
        Object thisObj$iv = state.getValue();
        return (TextFieldHandleState) thisObj$iv;
    }

    private static final TextFieldHandleState TextFieldSelectionHandles$lambda$17(State<TextFieldHandleState> state) {
        Object thisObj$iv = state.getValue();
        return (TextFieldHandleState) thisObj$iv;
    }

    /* JADX WARN: Code duplicated, block: B:252:0x042d  */
    /* JADX WARN: Code duplicated, block: B:253:0x042f  */
    /* JADX WARN: Code duplicated, block: B:256:0x043b  */
    /* JADX WARN: Code duplicated, block: B:259:0x0446  */
    /* JADX WARN: Code duplicated, block: B:260:0x044a  */
    /* JADX WARN: Code duplicated, block: B:264:0x046c  */
    /* JADX WARN: Code duplicated, block: B:265:0x046f  */
    /* JADX WARN: Code duplicated, block: B:267:0x0473  */
    /* JADX WARN: Code duplicated, block: B:268:0x0475  */
    /* JADX WARN: Code duplicated, block: B:271:0x048a  */
    /* JADX WARN: Code duplicated, block: B:272:0x048c  */
    /* JADX WARN: Code duplicated, block: B:275:0x049a  */
    /* JADX WARN: Code duplicated, block: B:278:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:279:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:283:0x0518  */
    public static final void BasicTextField(final String value, final Function1<? super String, Unit> function1, Modifier modifier, boolean enabled, boolean readOnly, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean singleLine, int maxLines, int minLines, VisualTransformation visualTransformation, Function1<? super TextLayoutResult, Unit> function2, MutableInteractionSource interactionSource, Brush cursorBrush, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed, final int $changed1, final int i) {
        Modifier modifier2;
        boolean z;
        boolean readOnly2;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        KeyboardActions keyboardActions2;
        int i2;
        int i3;
        int i4;
        int maxLines2;
        KeyboardActions keyboardActions3;
        boolean singleLine2;
        int maxLines3;
        int minLines2;
        TextStyle textStyle3;
        Modifier modifier3;
        VisualTransformation visualTransformation2;
        Function1<? super TextLayoutResult, Unit> function4;
        boolean enabled2;
        boolean readOnly3;
        Brush cursorBrush2;
        KeyboardOptions keyboardOptions3;
        MutableInteractionSource interactionSource2;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3M975getLambda1$foundation_release;
        TextStyle textStyle4;
        boolean invalid$iv;
        Object it$iv;
        TextFieldValue textFieldValue;
        Object value$iv;
        int i5;
        int i6;
        boolean z2;
        boolean invalid$iv2;
        Object value$iv2;
        boolean singleLine3;
        Composer $composer2;
        final Modifier modifier4;
        final TextStyle textStyle5;
        final MutableInteractionSource interactionSource3;
        final Brush cursorBrush3;
        final KeyboardActions keyboardActions4;
        final boolean enabled3;
        final boolean readOnly4;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function5;
        final KeyboardOptions keyboardOptions4;
        final boolean singleLine4;
        final VisualTransformation visualTransformation3;
        final Function1<? super TextLayoutResult, Unit> function6;
        final int maxLines4;
        final int minLines3;
        Composer $composer3 = $composer.startRestartGroup(945255183);
        ComposerKt.sourceInformation($composer3, "C(BasicTextField)P(14,10,8,2,11,13,5,4,12,6,7,15,9,3)614@31167L57,620@31520L216,620@31509L227,629@32057L41,633@32175L373,631@32104L1032:BasicTextField.kt#423gt5");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(value) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        int i7 = i & 4;
        if (i7 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i8 = i & 8;
        if (i8 != 0) {
            $dirty |= 3072;
            z = enabled;
        } else if (($changed & 3072) == 0) {
            z = enabled;
            $dirty |= $composer3.changed(z) ? 2048 : 1024;
        } else {
            z = enabled;
        }
        int i9 = i & 16;
        if (i9 != 0) {
            $dirty |= 24576;
            readOnly2 = readOnly;
        } else if (($changed & 24576) == 0) {
            readOnly2 = readOnly;
            $dirty |= $composer3.changed(readOnly2) ? 16384 : 8192;
        } else {
            readOnly2 = readOnly;
        }
        int i10 = i & 32;
        if (i10 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            textStyle2 = textStyle;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            textStyle2 = textStyle;
            $dirty |= $composer3.changed(textStyle2) ? 131072 : 65536;
        } else {
            textStyle2 = textStyle;
        }
        int i11 = i & 64;
        if (i11 != 0) {
            $dirty |= 1572864;
            keyboardOptions2 = keyboardOptions;
        } else if (($changed & 1572864) == 0) {
            keyboardOptions2 = keyboardOptions;
            $dirty |= $composer3.changed(keyboardOptions2) ? 1048576 : 524288;
        } else {
            keyboardOptions2 = keyboardOptions;
        }
        int i12 = i & 128;
        if (i12 != 0) {
            $dirty |= 12582912;
            keyboardActions2 = keyboardActions;
        } else if (($changed & 12582912) == 0) {
            keyboardActions2 = keyboardActions;
            $dirty |= $composer3.changed(keyboardActions2) ? 8388608 : 4194304;
        } else {
            keyboardActions2 = keyboardActions;
        }
        int i13 = i & 256;
        if (i13 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changed(singleLine) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= ((i & 512) == 0 && $composer3.changed(maxLines)) ? 536870912 : 268435456;
        }
        int i14 = i & 1024;
        if (i14 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changed(minLines) ? 4 : 2;
        }
        int i15 = i & 2048;
        if (i15 != 0) {
            $dirty1 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty1 |= $composer3.changed(visualTransformation) ? 32 : 16;
        }
        int i16 = i & 4096;
        if (i16 != 0) {
            $dirty1 |= 384;
            i2 = i16;
        } else {
            i2 = i16;
            if (($changed1 & 384) == 0) {
                $dirty1 |= $composer3.changedInstance(function2) ? 256 : 128;
            }
        }
        int i17 = i & 8192;
        if (i17 != 0) {
            $dirty1 |= 3072;
            i3 = i17;
        } else {
            i3 = i17;
            if (($changed1 & 3072) == 0) {
                $dirty1 |= $composer3.changed(interactionSource) ? 2048 : 1024;
            }
        }
        int i18 = i & 16384;
        if (i18 != 0) {
            $dirty1 |= 24576;
            i4 = i18;
        } else {
            i4 = i18;
            if (($changed1 & 24576) == 0) {
                $dirty1 |= $composer3.changed(cursorBrush) ? 16384 : 8192;
            }
        }
        int i19 = i & 32768;
        if (i19 != 0) {
            $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty1 |= $composer3.changedInstance(function3) ? 131072 : 65536;
        }
        if (($dirty & 306783379) == 306783378 && (74899 & $dirty1) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            singleLine4 = singleLine;
            function5 = function3;
            $composer2 = $composer3;
            keyboardActions4 = keyboardActions2;
            enabled3 = z;
            keyboardOptions4 = keyboardOptions2;
            readOnly4 = readOnly2;
            textStyle5 = textStyle2;
            modifier4 = modifier2;
            maxLines4 = maxLines;
            minLines3 = minLines;
            visualTransformation3 = visualTransformation;
            function6 = function2;
            interactionSource3 = interactionSource;
            cursorBrush3 = cursorBrush;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                boolean enabled4 = i8 != 0 ? true : z;
                if (i9 != 0) {
                    readOnly2 = false;
                }
                if (i10 != 0) {
                    textStyle2 = TextStyle.INSTANCE.getDefault();
                }
                if (i11 != 0) {
                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                }
                KeyboardActions keyboardActions5 = i12 != 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions2;
                boolean singleLine5 = i13 != 0 ? false : singleLine;
                if ((i & 512) != 0) {
                    maxLines2 = singleLine5 ? 1 : Integer.MAX_VALUE;
                    $dirty &= -1879048193;
                } else {
                    maxLines2 = maxLines;
                }
                int minLines4 = i14 != 0 ? 1 : minLines;
                VisualTransformation visualTransformation4 = i15 != 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                AnonymousClass6 anonymousClass6 = i2 != 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.6
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                        invoke2(textLayoutResult);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(TextLayoutResult it) {
                    }
                } : function2;
                MutableInteractionSource interactionSource4 = i3 != 0 ? null : interactionSource;
                SolidColor cursorBrush4 = i4 != 0 ? new SolidColor(Color.INSTANCE.m4185getBlack0d7_KjU(), null) : cursorBrush;
                if (i19 != 0) {
                    boolean z3 = readOnly2;
                    cursorBrush2 = cursorBrush4;
                    keyboardOptions3 = keyboardOptions2;
                    interactionSource2 = interactionSource4;
                    function3M975getLambda1$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m975getLambda1$foundation_release();
                    singleLine2 = singleLine5;
                    textStyle3 = textStyle2;
                    readOnly3 = z3;
                    keyboardActions3 = keyboardActions5;
                    maxLines3 = maxLines2;
                    minLines2 = minLines4;
                    modifier3 = modifier2;
                    visualTransformation2 = visualTransformation4;
                    function4 = anonymousClass6;
                    enabled2 = enabled4;
                } else {
                    keyboardActions3 = keyboardActions5;
                    singleLine2 = singleLine5;
                    maxLines3 = maxLines2;
                    minLines2 = minLines4;
                    textStyle3 = textStyle2;
                    modifier3 = modifier2;
                    visualTransformation2 = visualTransformation4;
                    function4 = anonymousClass6;
                    enabled2 = enabled4;
                    readOnly3 = readOnly2;
                    cursorBrush2 = cursorBrush4;
                    keyboardOptions3 = keyboardOptions2;
                    interactionSource2 = interactionSource4;
                    function3M975getLambda1$foundation_release = function3;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 512) != 0) {
                    $dirty &= -1879048193;
                }
                singleLine2 = singleLine;
                maxLines3 = maxLines;
                minLines2 = minLines;
                function3M975getLambda1$foundation_release = function3;
                keyboardActions3 = keyboardActions2;
                enabled2 = z;
                keyboardOptions3 = keyboardOptions2;
                textStyle3 = textStyle2;
                modifier3 = modifier2;
                visualTransformation2 = visualTransformation;
                function4 = function2;
                interactionSource2 = interactionSource;
                readOnly3 = readOnly2;
                cursorBrush2 = cursorBrush;
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(945255183, $dirty, $dirty1, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:611)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, -1243232097, "CC(remember):BasicTextField.kt#9igjgp");
            int maxLines5 = maxLines3;
            Object value$iv3 = $composer3.rememberedValue();
            int minLines5 = minLines2;
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(value, 0L, (TextRange) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            }
            final MutableState textFieldValueState$delegate = (MutableState) value$iv3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final TextFieldValue textFieldValue2 = TextFieldValue.m6330copy3r_uNRQ$default(BasicTextField$lambda$21(textFieldValueState$delegate), value, 0L, (TextRange) null, 6, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, -1243220642, "CC(remember):BasicTextField.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(textFieldValue2);
            Modifier modifier5 = modifier3;
            Object value$iv4 = $composer3.rememberedValue();
            if (invalid$iv3) {
                textStyle4 = textStyle3;
            } else {
                textStyle4 = textStyle3;
                if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                EffectsKt.SideEffect((Function0) value$iv4, $composer3, 0);
                ComposerKt.sourceInformationMarkerStart($composer3, -1243203633, "CC(remember):BasicTextField.kt#9igjgp");
                if (($dirty & 14) == 4) {
                    invalid$iv = true;
                } else {
                    invalid$iv = false;
                }
                it$iv = $composer3.rememberedValue();
                if (invalid$iv) {
                    textFieldValue = textFieldValue2;
                } else {
                    textFieldValue = textFieldValue2;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = it$iv;
                    }
                    final MutableState lastTextValue$delegate = (MutableState) value$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ImeOptions imeOptions$foundation_release = keyboardOptions3.toImeOptions$foundation_release(singleLine2);
                    boolean z4 = !singleLine2;
                    if (singleLine2) {
                        i5 = 1;
                    } else {
                        i5 = minLines5;
                    }
                    if (singleLine2) {
                        i6 = 1;
                    } else {
                        i6 = maxLines5;
                    }
                    ComposerKt.sourceInformationMarkerStart($composer3, -1243199525, "CC(remember):BasicTextField.kt#9igjgp");
                    boolean zChanged = $composer3.changed(lastTextValue$delegate);
                    KeyboardOptions keyboardOptions5 = keyboardOptions3;
                    if (($dirty & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv2 = z2 | zChanged;
                    value$iv2 = $composer3.rememberedValue();
                    if (invalid$iv2) {
                        singleLine3 = singleLine2;
                    } else {
                        singleLine3 = singleLine2;
                        if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        TextStyle textStyle6 = textStyle4;
                        $composer2 = $composer3;
                        CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) value$iv2, modifier5, textStyle6, visualTransformation2, function4, interactionSource2, cursorBrush2, z4, i6, i5, imeOptions$foundation_release, keyboardActions3, enabled2, readOnly3, function3M975getLambda1$foundation_release, $composer2, ($dirty & 896) | (($dirty >> 6) & 7168) | (($dirty1 << 9) & 57344) | (($dirty1 << 9) & 458752) | (($dirty1 << 9) & 3670016) | (29360128 & ($dirty1 << 9)), (($dirty >> 15) & 896) | ($dirty & 7168) | (57344 & $dirty) | ($dirty1 & 458752), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier4 = modifier5;
                        textStyle5 = textStyle6;
                        interactionSource3 = interactionSource2;
                        cursorBrush3 = cursorBrush2;
                        keyboardActions4 = keyboardActions3;
                        enabled3 = enabled2;
                        readOnly4 = readOnly3;
                        function5 = function3M975getLambda1$foundation_release;
                        keyboardOptions4 = keyboardOptions5;
                        singleLine4 = singleLine3;
                        visualTransformation3 = visualTransformation2;
                        function6 = function4;
                        maxLines4 = maxLines5;
                        minLines3 = minLines5;
                    }
                    value$iv2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue3) {
                            invoke2(textFieldValue3);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(TextFieldValue newTextFieldValueState) {
                            textFieldValueState$delegate.setValue(newTextFieldValueState);
                            boolean stringChangedSinceLastInvocation = !Intrinsics.areEqual(BasicTextFieldKt.BasicTextField$lambda$25(lastTextValue$delegate), newTextFieldValueState.getText());
                            lastTextValue$delegate.setValue(newTextFieldValueState.getText());
                            if (stringChangedSinceLastInvocation) {
                                function1.invoke(newTextFieldValueState.getText());
                            }
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextStyle textStyle7 = textStyle4;
                    $composer2 = $composer3;
                    CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) value$iv2, modifier5, textStyle7, visualTransformation2, function4, interactionSource2, cursorBrush2, z4, i6, i5, imeOptions$foundation_release, keyboardActions3, enabled2, readOnly3, function3M975getLambda1$foundation_release, $composer2, ($dirty & 896) | (($dirty >> 6) & 7168) | (($dirty1 << 9) & 57344) | (($dirty1 << 9) & 458752) | (($dirty1 << 9) & 3670016) | (29360128 & ($dirty1 << 9)), (($dirty >> 15) & 896) | ($dirty & 7168) | (57344 & $dirty) | ($dirty1 & 458752), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier4 = modifier5;
                    textStyle5 = textStyle7;
                    interactionSource3 = interactionSource2;
                    cursorBrush3 = cursorBrush2;
                    keyboardActions4 = keyboardActions3;
                    enabled3 = enabled2;
                    readOnly4 = readOnly3;
                    function5 = function3M975getLambda1$foundation_release;
                    keyboardOptions4 = keyboardOptions5;
                    singleLine4 = singleLine3;
                    visualTransformation3 = visualTransformation2;
                    function6 = function4;
                    maxLines4 = maxLines5;
                    minLines3 = minLines5;
                }
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(value, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                final MutableState<String> lastTextValue$delegate2 = (MutableState) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ImeOptions imeOptions$foundation_release2 = keyboardOptions3.toImeOptions$foundation_release(singleLine2);
                boolean z5 = !singleLine2;
                if (singleLine2) {
                    i5 = 1;
                } else {
                    i5 = minLines5;
                }
                if (singleLine2) {
                    i6 = 1;
                } else {
                    i6 = maxLines5;
                }
                ComposerKt.sourceInformationMarkerStart($composer3, -1243199525, "CC(remember):BasicTextField.kt#9igjgp");
                boolean zChanged2 = $composer3.changed(lastTextValue$delegate2);
                KeyboardOptions keyboardOptions6 = keyboardOptions3;
                if (($dirty & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv2 = z2 | zChanged2;
                value$iv2 = $composer3.rememberedValue();
                if (invalid$iv2) {
                    singleLine3 = singleLine2;
                    if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextStyle textStyle8 = textStyle4;
                    $composer2 = $composer3;
                    CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) value$iv2, modifier5, textStyle8, visualTransformation2, function4, interactionSource2, cursorBrush2, z5, i6, i5, imeOptions$foundation_release2, keyboardActions3, enabled2, readOnly3, function3M975getLambda1$foundation_release, $composer2, ($dirty & 896) | (($dirty >> 6) & 7168) | (($dirty1 << 9) & 57344) | (($dirty1 << 9) & 458752) | (($dirty1 << 9) & 3670016) | (29360128 & ($dirty1 << 9)), (($dirty >> 15) & 896) | ($dirty & 7168) | (57344 & $dirty) | ($dirty1 & 458752), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier4 = modifier5;
                    textStyle5 = textStyle8;
                    interactionSource3 = interactionSource2;
                    cursorBrush3 = cursorBrush2;
                    keyboardActions4 = keyboardActions3;
                    enabled3 = enabled2;
                    readOnly4 = readOnly3;
                    function5 = function3M975getLambda1$foundation_release;
                    keyboardOptions4 = keyboardOptions6;
                    singleLine4 = singleLine3;
                    visualTransformation3 = visualTransformation2;
                    function6 = function4;
                    maxLines4 = maxLines5;
                    minLines3 = minLines5;
                } else {
                    singleLine3 = singleLine2;
                }
                value$iv2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue3) {
                        invoke2(textFieldValue3);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(TextFieldValue newTextFieldValueState) {
                        textFieldValueState$delegate.setValue(newTextFieldValueState);
                        boolean stringChangedSinceLastInvocation = !Intrinsics.areEqual(BasicTextFieldKt.BasicTextField$lambda$25(lastTextValue$delegate2), newTextFieldValueState.getText());
                        lastTextValue$delegate2.setValue(newTextFieldValueState.getText());
                        if (stringChangedSinceLastInvocation) {
                            function1.invoke(newTextFieldValueState.getText());
                        }
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextStyle textStyle9 = textStyle4;
                $composer2 = $composer3;
                CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) value$iv2, modifier5, textStyle9, visualTransformation2, function4, interactionSource2, cursorBrush2, z5, i6, i5, imeOptions$foundation_release2, keyboardActions3, enabled2, readOnly3, function3M975getLambda1$foundation_release, $composer2, ($dirty & 896) | (($dirty >> 6) & 7168) | (($dirty1 << 9) & 57344) | (($dirty1 << 9) & 458752) | (($dirty1 << 9) & 3670016) | (29360128 & ($dirty1 << 9)), (($dirty >> 15) & 896) | ($dirty & 7168) | (57344 & $dirty) | ($dirty1 & 458752), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier5;
                textStyle5 = textStyle9;
                interactionSource3 = interactionSource2;
                cursorBrush3 = cursorBrush2;
                keyboardActions4 = keyboardActions3;
                enabled3 = enabled2;
                readOnly4 = readOnly3;
                function5 = function3M975getLambda1$foundation_release;
                keyboardOptions4 = keyboardOptions6;
                singleLine4 = singleLine3;
                visualTransformation3 = visualTransformation2;
                function6 = function4;
                maxLines4 = maxLines5;
                minLines3 = minLines5;
            }
            value$iv4 = (Function0) new Function0<Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$7$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    if (TextRange.m6081equalsimpl0(textFieldValue2.getSelection(), BasicTextFieldKt.BasicTextField$lambda$21(textFieldValueState$delegate).getSelection()) && Intrinsics.areEqual(textFieldValue2.getComposition(), BasicTextFieldKt.BasicTextField$lambda$21(textFieldValueState$delegate).getComposition())) {
                        return;
                    }
                    textFieldValueState$delegate.setValue(textFieldValue2);
                }
            };
            $composer3.updateRememberedValue(value$iv4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.SideEffect((Function0) value$iv4, $composer3, 0);
            ComposerKt.sourceInformationMarkerStart($composer3, -1243203633, "CC(remember):BasicTextField.kt#9igjgp");
            if (($dirty & 14) == 4) {
                invalid$iv = true;
            } else {
                invalid$iv = false;
            }
            it$iv = $composer3.rememberedValue();
            if (invalid$iv) {
                textFieldValue = textFieldValue2;
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = it$iv;
                }
                final MutableState<String> lastTextValue$delegate3 = (MutableState) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ImeOptions imeOptions$foundation_release3 = keyboardOptions3.toImeOptions$foundation_release(singleLine2);
                boolean z6 = !singleLine2;
                if (singleLine2) {
                    i5 = 1;
                } else {
                    i5 = minLines5;
                }
                if (singleLine2) {
                    i6 = 1;
                } else {
                    i6 = maxLines5;
                }
                ComposerKt.sourceInformationMarkerStart($composer3, -1243199525, "CC(remember):BasicTextField.kt#9igjgp");
                boolean zChanged3 = $composer3.changed(lastTextValue$delegate3);
                KeyboardOptions keyboardOptions7 = keyboardOptions3;
                if (($dirty & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv2 = z2 | zChanged3;
                value$iv2 = $composer3.rememberedValue();
                if (invalid$iv2) {
                    singleLine3 = singleLine2;
                    if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextStyle textStyle10 = textStyle4;
                    $composer2 = $composer3;
                    CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) value$iv2, modifier5, textStyle10, visualTransformation2, function4, interactionSource2, cursorBrush2, z6, i6, i5, imeOptions$foundation_release3, keyboardActions3, enabled2, readOnly3, function3M975getLambda1$foundation_release, $composer2, ($dirty & 896) | (($dirty >> 6) & 7168) | (($dirty1 << 9) & 57344) | (($dirty1 << 9) & 458752) | (($dirty1 << 9) & 3670016) | (29360128 & ($dirty1 << 9)), (($dirty >> 15) & 896) | ($dirty & 7168) | (57344 & $dirty) | ($dirty1 & 458752), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier4 = modifier5;
                    textStyle5 = textStyle10;
                    interactionSource3 = interactionSource2;
                    cursorBrush3 = cursorBrush2;
                    keyboardActions4 = keyboardActions3;
                    enabled3 = enabled2;
                    readOnly4 = readOnly3;
                    function5 = function3M975getLambda1$foundation_release;
                    keyboardOptions4 = keyboardOptions7;
                    singleLine4 = singleLine3;
                    visualTransformation3 = visualTransformation2;
                    function6 = function4;
                    maxLines4 = maxLines5;
                    minLines3 = minLines5;
                } else {
                    singleLine3 = singleLine2;
                }
                value$iv2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue3) {
                        invoke2(textFieldValue3);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(TextFieldValue newTextFieldValueState) {
                        textFieldValueState$delegate.setValue(newTextFieldValueState);
                        boolean stringChangedSinceLastInvocation = !Intrinsics.areEqual(BasicTextFieldKt.BasicTextField$lambda$25(lastTextValue$delegate3), newTextFieldValueState.getText());
                        lastTextValue$delegate3.setValue(newTextFieldValueState.getText());
                        if (stringChangedSinceLastInvocation) {
                            function1.invoke(newTextFieldValueState.getText());
                        }
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextStyle textStyle11 = textStyle4;
                $composer2 = $composer3;
                CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) value$iv2, modifier5, textStyle11, visualTransformation2, function4, interactionSource2, cursorBrush2, z6, i6, i5, imeOptions$foundation_release3, keyboardActions3, enabled2, readOnly3, function3M975getLambda1$foundation_release, $composer2, ($dirty & 896) | (($dirty >> 6) & 7168) | (($dirty1 << 9) & 57344) | (($dirty1 << 9) & 458752) | (($dirty1 << 9) & 3670016) | (29360128 & ($dirty1 << 9)), (($dirty >> 15) & 896) | ($dirty & 7168) | (57344 & $dirty) | ($dirty1 & 458752), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier5;
                textStyle5 = textStyle11;
                interactionSource3 = interactionSource2;
                cursorBrush3 = cursorBrush2;
                keyboardActions4 = keyboardActions3;
                enabled3 = enabled2;
                readOnly4 = readOnly3;
                function5 = function3M975getLambda1$foundation_release;
                keyboardOptions4 = keyboardOptions7;
                singleLine4 = singleLine3;
                visualTransformation3 = visualTransformation2;
                function6 = function4;
                maxLines4 = maxLines5;
                minLines3 = minLines5;
            } else {
                textFieldValue = textFieldValue2;
            }
            value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(value, null, 2, null);
            $composer3.updateRememberedValue(value$iv);
            final MutableState<String> lastTextValue$delegate4 = (MutableState) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ImeOptions imeOptions$foundation_release4 = keyboardOptions3.toImeOptions$foundation_release(singleLine2);
            boolean z7 = !singleLine2;
            if (singleLine2) {
                i5 = 1;
            } else {
                i5 = minLines5;
            }
            if (singleLine2) {
                i6 = 1;
            } else {
                i6 = maxLines5;
            }
            ComposerKt.sourceInformationMarkerStart($composer3, -1243199525, "CC(remember):BasicTextField.kt#9igjgp");
            boolean zChanged4 = $composer3.changed(lastTextValue$delegate4);
            KeyboardOptions keyboardOptions8 = keyboardOptions3;
            if (($dirty & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv2 = z2 | zChanged4;
            value$iv2 = $composer3.rememberedValue();
            if (invalid$iv2) {
                singleLine3 = singleLine2;
                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextStyle textStyle12 = textStyle4;
                $composer2 = $composer3;
                CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) value$iv2, modifier5, textStyle12, visualTransformation2, function4, interactionSource2, cursorBrush2, z7, i6, i5, imeOptions$foundation_release4, keyboardActions3, enabled2, readOnly3, function3M975getLambda1$foundation_release, $composer2, ($dirty & 896) | (($dirty >> 6) & 7168) | (($dirty1 << 9) & 57344) | (($dirty1 << 9) & 458752) | (($dirty1 << 9) & 3670016) | (29360128 & ($dirty1 << 9)), (($dirty >> 15) & 896) | ($dirty & 7168) | (57344 & $dirty) | ($dirty1 & 458752), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier5;
                textStyle5 = textStyle12;
                interactionSource3 = interactionSource2;
                cursorBrush3 = cursorBrush2;
                keyboardActions4 = keyboardActions3;
                enabled3 = enabled2;
                readOnly4 = readOnly3;
                function5 = function3M975getLambda1$foundation_release;
                keyboardOptions4 = keyboardOptions8;
                singleLine4 = singleLine3;
                visualTransformation3 = visualTransformation2;
                function6 = function4;
                maxLines4 = maxLines5;
                minLines3 = minLines5;
            } else {
                singleLine3 = singleLine2;
            }
            value$iv2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue3) {
                    invoke2(textFieldValue3);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TextFieldValue newTextFieldValueState) {
                    textFieldValueState$delegate.setValue(newTextFieldValueState);
                    boolean stringChangedSinceLastInvocation = !Intrinsics.areEqual(BasicTextFieldKt.BasicTextField$lambda$25(lastTextValue$delegate4), newTextFieldValueState.getText());
                    lastTextValue$delegate4.setValue(newTextFieldValueState.getText());
                    if (stringChangedSinceLastInvocation) {
                        function1.invoke(newTextFieldValueState.getText());
                    }
                }
            };
            $composer3.updateRememberedValue(value$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextStyle textStyle13 = textStyle4;
            $composer2 = $composer3;
            CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) value$iv2, modifier5, textStyle13, visualTransformation2, function4, interactionSource2, cursorBrush2, z7, i6, i5, imeOptions$foundation_release4, keyboardActions3, enabled2, readOnly3, function3M975getLambda1$foundation_release, $composer2, ($dirty & 896) | (($dirty >> 6) & 7168) | (($dirty1 << 9) & 57344) | (($dirty1 << 9) & 458752) | (($dirty1 << 9) & 3670016) | (29360128 & ($dirty1 << 9)), (($dirty >> 15) & 896) | ($dirty & 7168) | (57344 & $dirty) | ($dirty1 & 458752), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier5;
            textStyle5 = textStyle13;
            interactionSource3 = interactionSource2;
            cursorBrush3 = cursorBrush2;
            keyboardActions4 = keyboardActions3;
            enabled3 = enabled2;
            readOnly4 = readOnly3;
            function5 = function3M975getLambda1$foundation_release;
            keyboardOptions4 = keyboardOptions8;
            singleLine4 = singleLine3;
            visualTransformation3 = visualTransformation2;
            function6 = function4;
            maxLines4 = maxLines5;
            minLines3 = minLines5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.9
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

                public final void invoke(Composer composer, int i20) {
                    BasicTextFieldKt.BasicTextField(value, function1, modifier4, enabled3, readOnly4, textStyle5, keyboardOptions4, keyboardActions4, singleLine4, maxLines4, minLines3, visualTransformation3, function6, interactionSource3, cursorBrush3, function5, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue BasicTextField$lambda$21(MutableState<TextFieldValue> mutableState) {
        MutableState<TextFieldValue> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BasicTextField$lambda$25(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:263:0x0433  */
    public static final void BasicTextField(final TextFieldValue value, final Function1<? super TextFieldValue, Unit> function1, Modifier modifier, boolean enabled, boolean readOnly, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean singleLine, int maxLines, int minLines, VisualTransformation visualTransformation, Function1<? super TextLayoutResult, Unit> function2, MutableInteractionSource interactionSource, Brush cursorBrush, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed, final int $changed1, final int i) {
        Modifier modifier2;
        boolean enabled2;
        boolean readOnly2;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        KeyboardActions keyboardActions2;
        int i2;
        int i3;
        int i4;
        int maxLines2;
        VisualTransformation visualTransformation2;
        AnonymousClass10 anonymousClass10;
        int maxLines3;
        MutableInteractionSource interactionSource2;
        int maxLines4;
        boolean singleLine2;
        int minLines2;
        KeyboardOptions keyboardOptions3;
        TextStyle textStyle3;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3M976getLambda2$foundation_release;
        Brush cursorBrush2;
        boolean enabled3;
        Modifier modifier3;
        KeyboardActions keyboardActions3;
        KeyboardOptions keyboardOptions4;
        Composer $composer2;
        final TextStyle textStyle4;
        final KeyboardActions keyboardActions4;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function4;
        final int maxLines5;
        final int minLines3;
        final boolean singleLine3;
        final Modifier modifier4;
        final VisualTransformation visualTransformation3;
        final Brush cursorBrush3;
        final boolean enabled4;
        final KeyboardOptions keyboardOptions5;
        final Function1<? super TextLayoutResult, Unit> function5;
        final boolean readOnly3;
        final MutableInteractionSource interactionSource3;
        Composer $composer3 = $composer.startRestartGroup(1804514146);
        ComposerKt.sourceInformation($composer3, "C(BasicTextField)P(14,10,8,2,11,13,5,4,12,6,7,15,9,3)766@39969L90,764@39907L740:BasicTextField.kt#423gt5");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(value) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        int i5 = i & 4;
        if (i5 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i6 = i & 8;
        if (i6 != 0) {
            $dirty |= 3072;
            enabled2 = enabled;
        } else if (($changed & 3072) == 0) {
            enabled2 = enabled;
            $dirty |= $composer3.changed(enabled2) ? 2048 : 1024;
        } else {
            enabled2 = enabled;
        }
        int i7 = i & 16;
        if (i7 != 0) {
            $dirty |= 24576;
            readOnly2 = readOnly;
        } else if (($changed & 24576) == 0) {
            readOnly2 = readOnly;
            $dirty |= $composer3.changed(readOnly2) ? 16384 : 8192;
        } else {
            readOnly2 = readOnly;
        }
        int i8 = i & 32;
        if (i8 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            textStyle2 = textStyle;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            textStyle2 = textStyle;
            $dirty |= $composer3.changed(textStyle2) ? 131072 : 65536;
        } else {
            textStyle2 = textStyle;
        }
        int i9 = i & 64;
        if (i9 != 0) {
            $dirty |= 1572864;
            keyboardOptions2 = keyboardOptions;
        } else if (($changed & 1572864) == 0) {
            keyboardOptions2 = keyboardOptions;
            $dirty |= $composer3.changed(keyboardOptions2) ? 1048576 : 524288;
        } else {
            keyboardOptions2 = keyboardOptions;
        }
        int i10 = i & 128;
        if (i10 != 0) {
            $dirty |= 12582912;
            keyboardActions2 = keyboardActions;
        } else if (($changed & 12582912) == 0) {
            keyboardActions2 = keyboardActions;
            $dirty |= $composer3.changed(keyboardActions2) ? 8388608 : 4194304;
        } else {
            keyboardActions2 = keyboardActions;
        }
        int i11 = i & 256;
        if (i11 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changed(singleLine) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= ((i & 512) == 0 && $composer3.changed(maxLines)) ? 536870912 : 268435456;
        }
        int i12 = i & 1024;
        if (i12 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changed(minLines) ? 4 : 2;
        }
        int i13 = i & 2048;
        if (i13 != 0) {
            $dirty1 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty1 |= $composer3.changed(visualTransformation) ? 32 : 16;
        }
        int i14 = i & 4096;
        if (i14 != 0) {
            $dirty1 |= 384;
            i2 = i14;
        } else {
            i2 = i14;
            if (($changed1 & 384) == 0) {
                $dirty1 |= $composer3.changedInstance(function2) ? 256 : 128;
            }
        }
        int i15 = i & 8192;
        if (i15 != 0) {
            $dirty1 |= 3072;
            i3 = i15;
        } else {
            i3 = i15;
            if (($changed1 & 3072) == 0) {
                $dirty1 |= $composer3.changed(interactionSource) ? 2048 : 1024;
            }
        }
        int i16 = i & 16384;
        if (i16 != 0) {
            $dirty1 |= 24576;
            i4 = i16;
        } else {
            i4 = i16;
            if (($changed1 & 24576) == 0) {
                $dirty1 |= $composer3.changed(cursorBrush) ? 16384 : 8192;
            }
        }
        int i17 = i & 32768;
        if (i17 != 0) {
            $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty1 |= $composer3.changedInstance(function3) ? 131072 : 65536;
        }
        if (($dirty & 306783379) == 306783378 && (74899 & $dirty1) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            singleLine3 = singleLine;
            minLines3 = minLines;
            function4 = function3;
            $composer2 = $composer3;
            modifier4 = modifier2;
            enabled4 = enabled2;
            keyboardOptions5 = keyboardOptions2;
            textStyle4 = textStyle2;
            maxLines5 = maxLines;
            visualTransformation3 = visualTransformation;
            function5 = function2;
            cursorBrush3 = cursorBrush;
            keyboardActions4 = keyboardActions2;
            readOnly3 = readOnly2;
            interactionSource3 = interactionSource;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier.Companion modifier5 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (i6 != 0) {
                    enabled2 = true;
                }
                if (i7 != 0) {
                    readOnly2 = false;
                }
                if (i8 != 0) {
                    textStyle2 = TextStyle.INSTANCE.getDefault();
                }
                if (i9 != 0) {
                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                }
                if (i10 != 0) {
                    keyboardActions2 = KeyboardActions.INSTANCE.getDefault();
                }
                boolean singleLine4 = i11 != 0 ? false : singleLine;
                if ((i & 512) != 0) {
                    maxLines2 = singleLine4 ? 1 : Integer.MAX_VALUE;
                    $dirty &= -1879048193;
                } else {
                    maxLines2 = maxLines;
                }
                int minLines4 = i12 != 0 ? 1 : minLines;
                visualTransformation2 = i13 != 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                anonymousClass10 = i2 != 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                        invoke2(textLayoutResult);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(TextLayoutResult it) {
                    }
                } : function2;
                MutableInteractionSource interactionSource4 = i3 != 0 ? null : interactionSource;
                SolidColor cursorBrush4 = i4 != 0 ? new SolidColor(Color.INSTANCE.m4185getBlack0d7_KjU(), null) : cursorBrush;
                if (i17 != 0) {
                    TextStyle textStyle5 = textStyle2;
                    function3M976getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m976getLambda2$foundation_release();
                    textStyle3 = textStyle5;
                    int i18 = maxLines2;
                    maxLines3 = $dirty;
                    interactionSource2 = interactionSource4;
                    maxLines4 = i18;
                    singleLine2 = singleLine4;
                    minLines2 = minLines4;
                    keyboardOptions3 = keyboardOptions2;
                    cursorBrush2 = cursorBrush4;
                    enabled3 = enabled2;
                    modifier3 = modifier5;
                    keyboardActions3 = keyboardActions2;
                } else {
                    int i19 = maxLines2;
                    maxLines3 = $dirty;
                    interactionSource2 = interactionSource4;
                    maxLines4 = i19;
                    singleLine2 = singleLine4;
                    minLines2 = minLines4;
                    keyboardOptions3 = keyboardOptions2;
                    textStyle3 = textStyle2;
                    function3M976getLambda2$foundation_release = function3;
                    cursorBrush2 = cursorBrush4;
                    enabled3 = enabled2;
                    modifier3 = modifier5;
                    keyboardActions3 = keyboardActions2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 512) != 0) {
                    $dirty &= -1879048193;
                }
                maxLines4 = maxLines;
                minLines2 = minLines;
                visualTransformation2 = visualTransformation;
                anonymousClass10 = function2;
                cursorBrush2 = cursorBrush;
                modifier3 = modifier2;
                keyboardOptions3 = keyboardOptions2;
                textStyle3 = textStyle2;
                function3M976getLambda2$foundation_release = function3;
                maxLines3 = $dirty;
                enabled3 = enabled2;
                interactionSource2 = interactionSource;
                keyboardActions3 = keyboardActions2;
                singleLine2 = singleLine;
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1804514146, maxLines3, $dirty1, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:763)");
            }
            ImeOptions imeOptions$foundation_release = keyboardOptions3.toImeOptions$foundation_release(singleLine2);
            int $dirty2 = $dirty1;
            boolean z = !singleLine2;
            int $dirty3 = singleLine2 ? 1 : minLines2;
            MutableInteractionSource interactionSource5 = interactionSource2;
            Brush cursorBrush5 = cursorBrush2;
            int i20 = singleLine2 ? 1 : maxLines4;
            TextStyle textStyle6 = textStyle3;
            ComposerKt.sourceInformationMarkerStart($composer3, -1242950400, "CC(remember):BasicTextField.kt#9igjgp");
            boolean invalid$iv = ((maxLines3 & 14) == 4) | ((maxLines3 & 112) == 32);
            Object value$iv = $composer3.rememberedValue();
            if (invalid$iv) {
                keyboardOptions4 = keyboardOptions3;
            } else {
                keyboardOptions4 = keyboardOptions3;
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                int i21 = (maxLines3 & 14) | (maxLines3 & 896) | ((maxLines3 >> 6) & 7168) | (($dirty2 << 9) & 57344) | (($dirty2 << 9) & 458752) | (($dirty2 << 9) & 3670016) | (($dirty2 << 9) & 29360128);
                int i22 = (maxLines3 & 7168) | ((maxLines3 >> 15) & 896) | (57344 & maxLines3) | ($dirty2 & 458752);
                boolean singleLine5 = singleLine2;
                Function1<? super TextLayoutResult, Unit> function6 = anonymousClass10;
                VisualTransformation visualTransformation4 = visualTransformation2;
                Modifier modifier6 = modifier3;
                CoreTextFieldKt.CoreTextField(value, (Function1) value$iv, modifier6, textStyle6, visualTransformation4, function6, interactionSource5, cursorBrush5, z, i20, $dirty3, imeOptions$foundation_release, keyboardActions3, enabled3, readOnly2, function3M976getLambda2$foundation_release, $composer3, i21, i22, 0);
                $composer2 = $composer3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                textStyle4 = textStyle6;
                keyboardActions4 = keyboardActions3;
                function4 = function3M976getLambda2$foundation_release;
                maxLines5 = maxLines4;
                minLines3 = minLines2;
                singleLine3 = singleLine5;
                modifier4 = modifier6;
                visualTransformation3 = visualTransformation4;
                cursorBrush3 = cursorBrush5;
                enabled4 = enabled3;
                keyboardOptions5 = keyboardOptions4;
                function5 = function6;
                readOnly3 = readOnly2;
                interactionSource3 = interactionSource5;
            }
            value$iv = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                    invoke2(textFieldValue);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TextFieldValue it) {
                    if (!Intrinsics.areEqual(value, it)) {
                        function1.invoke(it);
                    }
                }
            };
            $composer3.updateRememberedValue(value$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            int i23 = (maxLines3 & 14) | (maxLines3 & 896) | ((maxLines3 >> 6) & 7168) | (($dirty2 << 9) & 57344) | (($dirty2 << 9) & 458752) | (($dirty2 << 9) & 3670016) | (($dirty2 << 9) & 29360128);
            int i24 = (maxLines3 & 7168) | ((maxLines3 >> 15) & 896) | (57344 & maxLines3) | ($dirty2 & 458752);
            boolean singleLine6 = singleLine2;
            Function1<? super TextLayoutResult, Unit> function7 = anonymousClass10;
            VisualTransformation visualTransformation5 = visualTransformation2;
            Modifier modifier7 = modifier3;
            CoreTextFieldKt.CoreTextField(value, (Function1) value$iv, modifier7, textStyle6, visualTransformation5, function7, interactionSource5, cursorBrush5, z, i20, $dirty3, imeOptions$foundation_release, keyboardActions3, enabled3, readOnly2, function3M976getLambda2$foundation_release, $composer3, i23, i24, 0);
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            textStyle4 = textStyle6;
            keyboardActions4 = keyboardActions3;
            function4 = function3M976getLambda2$foundation_release;
            maxLines5 = maxLines4;
            minLines3 = minLines2;
            singleLine3 = singleLine6;
            modifier4 = modifier7;
            visualTransformation3 = visualTransformation5;
            cursorBrush3 = cursorBrush5;
            enabled4 = enabled3;
            keyboardOptions5 = keyboardOptions4;
            function5 = function7;
            readOnly3 = readOnly2;
            interactionSource3 = interactionSource5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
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

                public final void invoke(Composer composer, int i25) {
                    BasicTextFieldKt.BasicTextField(value, function1, modifier4, enabled4, readOnly3, textStyle4, keyboardOptions5, keyboardActions4, singleLine3, maxLines5, minLines3, visualTransformation3, function5, interactionSource3, cursorBrush3, function4, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i);
                }
            });
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final /* synthetic */ void BasicTextField(final String value, final Function1 onValueChange, Modifier modifier, boolean enabled, boolean readOnly, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean singleLine, int maxLines, VisualTransformation visualTransformation, Function1 onTextLayout, MutableInteractionSource interactionSource, Brush cursorBrush, Function3 decorationBox, Composer $composer, final int $changed, final int $changed1, final int i) {
        String str;
        Modifier modifier2;
        boolean z;
        boolean z2;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        KeyboardActions keyboardActions2;
        int i2;
        int i3;
        int i4;
        MutableInteractionSource interactionSource2;
        Composer $composer2;
        final Modifier modifier3;
        final boolean enabled2;
        final boolean readOnly2;
        final TextStyle textStyle3;
        final KeyboardOptions keyboardOptions3;
        final KeyboardActions keyboardActions3;
        final boolean singleLine2;
        final int maxLines2;
        final VisualTransformation visualTransformation2;
        final Function1 onTextLayout2;
        final MutableInteractionSource interactionSource3;
        final Brush cursorBrush2;
        final Function3 decorationBox2;
        Object value$iv;
        Composer $composer3 = $composer.startRestartGroup(-454732590);
        ComposerKt.sourceInformation($composer3, "C(BasicTextField)P(13,9,7,2,10,12,5,4,11,6,14,8,3)803@41337L39,808@41577L579:BasicTextField.kt#423gt5");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty |= 6;
            str = value;
        } else if (($changed & 6) == 0) {
            str = value;
            $dirty |= $composer3.changed(str) ? 4 : 2;
        } else {
            str = value;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onValueChange) ? 32 : 16;
        }
        int i5 = i & 4;
        if (i5 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i6 = i & 8;
        if (i6 != 0) {
            $dirty |= 3072;
            z = enabled;
        } else if (($changed & 3072) == 0) {
            z = enabled;
            $dirty |= $composer3.changed(z) ? 2048 : 1024;
        } else {
            z = enabled;
        }
        int i7 = i & 16;
        if (i7 != 0) {
            $dirty |= 24576;
            z2 = readOnly;
        } else if (($changed & 24576) == 0) {
            z2 = readOnly;
            $dirty |= $composer3.changed(z2) ? 16384 : 8192;
        } else {
            z2 = readOnly;
        }
        int i8 = i & 32;
        if (i8 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            textStyle2 = textStyle;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            textStyle2 = textStyle;
            $dirty |= $composer3.changed(textStyle2) ? 131072 : 65536;
        } else {
            textStyle2 = textStyle;
        }
        int i9 = i & 64;
        if (i9 != 0) {
            $dirty |= 1572864;
            keyboardOptions2 = keyboardOptions;
        } else if (($changed & 1572864) == 0) {
            keyboardOptions2 = keyboardOptions;
            $dirty |= $composer3.changed(keyboardOptions2) ? 1048576 : 524288;
        } else {
            keyboardOptions2 = keyboardOptions;
        }
        int i10 = i & 128;
        if (i10 != 0) {
            $dirty |= 12582912;
            keyboardActions2 = keyboardActions;
        } else if (($changed & 12582912) == 0) {
            keyboardActions2 = keyboardActions;
            $dirty |= $composer3.changed(keyboardActions2) ? 8388608 : 4194304;
        } else {
            keyboardActions2 = keyboardActions;
        }
        int i11 = i & 256;
        if (i11 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changed(singleLine) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i12 = i & 512;
        if (i12 != 0) {
            $dirty |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty |= $composer3.changed(maxLines) ? 536870912 : 268435456;
        }
        int i13 = i & 1024;
        if (i13 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changed(visualTransformation) ? 4 : 2;
        }
        int i14 = i & 2048;
        if (i14 != 0) {
            $dirty1 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty1 |= $composer3.changedInstance(onTextLayout) ? 32 : 16;
        }
        int i15 = i & 4096;
        if (i15 != 0) {
            $dirty1 |= 384;
            i2 = i15;
        } else {
            i2 = i15;
            if (($changed1 & 384) == 0) {
                $dirty1 |= $composer3.changed(interactionSource) ? 256 : 128;
            }
        }
        int i16 = i & 8192;
        if (i16 != 0) {
            $dirty1 |= 3072;
            i3 = i16;
        } else {
            i3 = i16;
            if (($changed1 & 3072) == 0) {
                $dirty1 |= $composer3.changed(cursorBrush) ? 2048 : 1024;
            }
        }
        int i17 = i & 16384;
        if (i17 != 0) {
            $dirty1 |= 24576;
            i4 = i17;
        } else {
            i4 = i17;
            if (($changed1 & 24576) == 0) {
                $dirty1 |= $composer3.changedInstance(decorationBox) ? 16384 : 8192;
            }
        }
        if (($dirty & 306783379) == 306783378 && ($dirty1 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            Modifier modifier4 = modifier2;
            keyboardActions3 = keyboardActions2;
            modifier3 = modifier4;
            maxLines2 = maxLines;
            interactionSource3 = interactionSource;
            decorationBox2 = decorationBox;
            $composer2 = $composer3;
            enabled2 = z;
            readOnly2 = z2;
            textStyle3 = textStyle2;
            keyboardOptions3 = keyboardOptions2;
            singleLine2 = singleLine;
            visualTransformation2 = visualTransformation;
            onTextLayout2 = onTextLayout;
            cursorBrush2 = cursorBrush;
        } else {
            Modifier.Companion modifier5 = i5 != 0 ? Modifier.INSTANCE : modifier2;
            boolean enabled3 = i6 != 0 ? true : z;
            boolean readOnly3 = i7 != 0 ? false : z2;
            TextStyle textStyle4 = i8 != 0 ? TextStyle.INSTANCE.getDefault() : textStyle2;
            if (i9 != 0) {
                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
            }
            KeyboardActions keyboardActions4 = i10 != 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions2;
            boolean singleLine3 = i11 != 0 ? false : singleLine;
            int maxLines3 = i12 != 0 ? Integer.MAX_VALUE : maxLines;
            VisualTransformation visualTransformation3 = i13 != 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
            Function1 onTextLayout3 = i14 != 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.13
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                    invoke2(textLayoutResult);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TextLayoutResult it) {
                }
            } : onTextLayout;
            if (i2 != 0) {
                ComposerKt.sourceInformationMarkerStart($composer3, -1242906675, "CC(remember):BasicTextField.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                interactionSource2 = (MutableInteractionSource) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                interactionSource2 = interactionSource;
            }
            Brush cursorBrush3 = i3 != 0 ? new SolidColor(Color.INSTANCE.m4185getBlack0d7_KjU(), null) : cursorBrush;
            Function3 decorationBox3 = i4 != 0 ? ComposableSingletons$BasicTextFieldKt.INSTANCE.m977getLambda3$foundation_release() : decorationBox;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-454732590, $dirty, $dirty1, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:807)");
            }
            int i18 = (($dirty1 << 3) & 112) | 6 | (($dirty1 << 3) & 896) | (($dirty1 << 3) & 7168) | (($dirty1 << 3) & 57344) | (458752 & ($dirty1 << 3));
            KeyboardOptions keyboardOptions4 = keyboardOptions2;
            MutableInteractionSource interactionSource4 = interactionSource2;
            $composer2 = $composer3;
            String str2 = str;
            Modifier modifier6 = modifier5;
            boolean enabled4 = enabled3;
            BasicTextField(str2, (Function1<? super String, Unit>) onValueChange, modifier6, enabled4, readOnly3, textStyle4, keyboardOptions4, keyboardActions4, singleLine3, maxLines3, 1, visualTransformation3, (Function1<? super TextLayoutResult, Unit>) onTextLayout3, interactionSource4, cursorBrush3, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) decorationBox3, $composer2, ($dirty & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (57344 & $dirty) | (458752 & $dirty) | (3670016 & $dirty) | (29360128 & $dirty) | (234881024 & $dirty) | (1879048192 & $dirty), i18, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier6;
            enabled2 = enabled4;
            readOnly2 = readOnly3;
            textStyle3 = textStyle4;
            keyboardOptions3 = keyboardOptions4;
            keyboardActions3 = keyboardActions4;
            singleLine2 = singleLine3;
            maxLines2 = maxLines3;
            visualTransformation2 = visualTransformation3;
            onTextLayout2 = onTextLayout3;
            interactionSource3 = interactionSource4;
            cursorBrush2 = cursorBrush3;
            decorationBox2 = decorationBox3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.15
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

                public final void invoke(Composer composer, int i19) {
                    BasicTextFieldKt.BasicTextField(value, onValueChange, modifier3, enabled2, readOnly2, textStyle3, keyboardOptions3, keyboardActions3, singleLine2, maxLines2, visualTransformation2, onTextLayout2, interactionSource3, cursorBrush2, decorationBox2, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i);
                }
            });
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final /* synthetic */ void BasicTextField(final TextFieldValue value, final Function1 onValueChange, Modifier modifier, boolean enabled, boolean readOnly, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean singleLine, int maxLines, VisualTransformation visualTransformation, Function1 onTextLayout, MutableInteractionSource interactionSource, Brush cursorBrush, Function3 decorationBox, Composer $composer, final int $changed, final int $changed1, final int i) {
        TextFieldValue textFieldValue;
        Modifier modifier2;
        boolean z;
        boolean z2;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        KeyboardActions keyboardActions2;
        int i2;
        int i3;
        int i4;
        MutableInteractionSource interactionSource2;
        Composer $composer2;
        final Modifier modifier3;
        final boolean enabled2;
        final boolean readOnly2;
        final TextStyle textStyle3;
        final KeyboardOptions keyboardOptions3;
        final KeyboardActions keyboardActions3;
        final boolean singleLine2;
        final int maxLines2;
        final VisualTransformation visualTransformation2;
        final Function1 onTextLayout2;
        final MutableInteractionSource interactionSource3;
        final Brush cursorBrush2;
        final Function3 decorationBox2;
        Object value$iv;
        Composer $composer3 = $composer.startRestartGroup(-560482651);
        ComposerKt.sourceInformation($composer3, "C(BasicTextField)P(13,9,7,2,10,12,5,4,11,6,14,8,3)843@42862L39,848@43102L579:BasicTextField.kt#423gt5");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty |= 6;
            textFieldValue = value;
        } else if (($changed & 6) == 0) {
            textFieldValue = value;
            $dirty |= $composer3.changed(textFieldValue) ? 4 : 2;
        } else {
            textFieldValue = value;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onValueChange) ? 32 : 16;
        }
        int i5 = i & 4;
        if (i5 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i6 = i & 8;
        if (i6 != 0) {
            $dirty |= 3072;
            z = enabled;
        } else if (($changed & 3072) == 0) {
            z = enabled;
            $dirty |= $composer3.changed(z) ? 2048 : 1024;
        } else {
            z = enabled;
        }
        int i7 = i & 16;
        if (i7 != 0) {
            $dirty |= 24576;
            z2 = readOnly;
        } else if (($changed & 24576) == 0) {
            z2 = readOnly;
            $dirty |= $composer3.changed(z2) ? 16384 : 8192;
        } else {
            z2 = readOnly;
        }
        int i8 = i & 32;
        if (i8 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            textStyle2 = textStyle;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            textStyle2 = textStyle;
            $dirty |= $composer3.changed(textStyle2) ? 131072 : 65536;
        } else {
            textStyle2 = textStyle;
        }
        int i9 = i & 64;
        if (i9 != 0) {
            $dirty |= 1572864;
            keyboardOptions2 = keyboardOptions;
        } else if (($changed & 1572864) == 0) {
            keyboardOptions2 = keyboardOptions;
            $dirty |= $composer3.changed(keyboardOptions2) ? 1048576 : 524288;
        } else {
            keyboardOptions2 = keyboardOptions;
        }
        int i10 = i & 128;
        if (i10 != 0) {
            $dirty |= 12582912;
            keyboardActions2 = keyboardActions;
        } else if (($changed & 12582912) == 0) {
            keyboardActions2 = keyboardActions;
            $dirty |= $composer3.changed(keyboardActions2) ? 8388608 : 4194304;
        } else {
            keyboardActions2 = keyboardActions;
        }
        int i11 = i & 256;
        if (i11 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changed(singleLine) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i12 = i & 512;
        if (i12 != 0) {
            $dirty |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty |= $composer3.changed(maxLines) ? 536870912 : 268435456;
        }
        int i13 = i & 1024;
        if (i13 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changed(visualTransformation) ? 4 : 2;
        }
        int i14 = i & 2048;
        if (i14 != 0) {
            $dirty1 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty1 |= $composer3.changedInstance(onTextLayout) ? 32 : 16;
        }
        int i15 = i & 4096;
        if (i15 != 0) {
            $dirty1 |= 384;
            i2 = i15;
        } else {
            i2 = i15;
            if (($changed1 & 384) == 0) {
                $dirty1 |= $composer3.changed(interactionSource) ? 256 : 128;
            }
        }
        int i16 = i & 8192;
        if (i16 != 0) {
            $dirty1 |= 3072;
            i3 = i16;
        } else {
            i3 = i16;
            if (($changed1 & 3072) == 0) {
                $dirty1 |= $composer3.changed(cursorBrush) ? 2048 : 1024;
            }
        }
        int i17 = i & 16384;
        if (i17 != 0) {
            $dirty1 |= 24576;
            i4 = i17;
        } else {
            i4 = i17;
            if (($changed1 & 24576) == 0) {
                $dirty1 |= $composer3.changedInstance(decorationBox) ? 16384 : 8192;
            }
        }
        if (($dirty & 306783379) == 306783378 && ($dirty1 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            Modifier modifier4 = modifier2;
            keyboardActions3 = keyboardActions2;
            modifier3 = modifier4;
            maxLines2 = maxLines;
            interactionSource3 = interactionSource;
            decorationBox2 = decorationBox;
            $composer2 = $composer3;
            enabled2 = z;
            readOnly2 = z2;
            textStyle3 = textStyle2;
            keyboardOptions3 = keyboardOptions2;
            singleLine2 = singleLine;
            visualTransformation2 = visualTransformation;
            onTextLayout2 = onTextLayout;
            cursorBrush2 = cursorBrush;
        } else {
            Modifier.Companion modifier5 = i5 != 0 ? Modifier.INSTANCE : modifier2;
            boolean enabled3 = i6 != 0 ? true : z;
            boolean readOnly3 = i7 != 0 ? false : z2;
            TextStyle textStyle4 = i8 != 0 ? TextStyle.INSTANCE.getDefault() : textStyle2;
            if (i9 != 0) {
                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
            }
            KeyboardActions keyboardActions4 = i10 != 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions2;
            boolean singleLine3 = i11 != 0 ? false : singleLine;
            int maxLines3 = i12 != 0 ? Integer.MAX_VALUE : maxLines;
            VisualTransformation visualTransformation3 = i13 != 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
            Function1 onTextLayout3 = i14 != 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.16
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                    invoke2(textLayoutResult);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TextLayoutResult it) {
                }
            } : onTextLayout;
            if (i2 != 0) {
                ComposerKt.sourceInformationMarkerStart($composer3, -1242857875, "CC(remember):BasicTextField.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                interactionSource2 = (MutableInteractionSource) value$iv;
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                interactionSource2 = interactionSource;
            }
            Brush cursorBrush3 = i3 != 0 ? new SolidColor(Color.INSTANCE.m4185getBlack0d7_KjU(), null) : cursorBrush;
            Function3 decorationBox3 = i4 != 0 ? ComposableSingletons$BasicTextFieldKt.INSTANCE.m978getLambda4$foundation_release() : decorationBox;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-560482651, $dirty, $dirty1, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:847)");
            }
            int i18 = (($dirty1 << 3) & 112) | 6 | (($dirty1 << 3) & 896) | (($dirty1 << 3) & 7168) | (($dirty1 << 3) & 57344) | (458752 & ($dirty1 << 3));
            KeyboardOptions keyboardOptions4 = keyboardOptions2;
            MutableInteractionSource interactionSource4 = interactionSource2;
            $composer2 = $composer3;
            TextFieldValue textFieldValue2 = textFieldValue;
            Modifier modifier6 = modifier5;
            boolean enabled4 = enabled3;
            BasicTextField(textFieldValue2, (Function1<? super TextFieldValue, Unit>) onValueChange, modifier6, enabled4, readOnly3, textStyle4, keyboardOptions4, keyboardActions4, singleLine3, maxLines3, 1, visualTransformation3, (Function1<? super TextLayoutResult, Unit>) onTextLayout3, interactionSource4, cursorBrush3, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) decorationBox3, $composer2, ($dirty & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (57344 & $dirty) | (458752 & $dirty) | (3670016 & $dirty) | (29360128 & $dirty) | (234881024 & $dirty) | (1879048192 & $dirty), i18, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier6;
            enabled2 = enabled4;
            readOnly2 = readOnly3;
            textStyle3 = textStyle4;
            keyboardOptions3 = keyboardOptions4;
            keyboardActions3 = keyboardActions4;
            singleLine2 = singleLine3;
            maxLines2 = maxLines3;
            visualTransformation2 = visualTransformation3;
            onTextLayout2 = onTextLayout3;
            interactionSource3 = interactionSource4;
            cursorBrush2 = cursorBrush3;
            decorationBox2 = decorationBox3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.18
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

                public final void invoke(Composer composer, int i19) {
                    BasicTextFieldKt.BasicTextField(value, onValueChange, modifier3, enabled2, readOnly2, textStyle3, keyboardOptions3, keyboardActions3, singleLine2, maxLines2, visualTransformation2, onTextLayout2, interactionSource3, cursorBrush2, decorationBox2, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i);
                }
            });
        }
    }
}
