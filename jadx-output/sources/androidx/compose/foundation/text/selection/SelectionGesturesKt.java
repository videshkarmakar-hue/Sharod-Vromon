package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEvent_androidKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.ViewConfiguration;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: SelectionGestures.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u001a\u0012\u0010\f\u001a\u00020\u0004*\u00020\rH\u0082@¢\u0006\u0002\u0010\u000e\u001a*\u0010\u000f\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010\u0016\u001a*\u0010\u0017\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010\u0016\u001a\u001c\u0010\u0018\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0000\u001a\"\u0010\u001d\u001a\u00020\u0010*\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0080@¢\u0006\u0002\u0010\u001f\u001a\"\u0010 \u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010!\u001a\"\u0010\"\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010!\u001a\"\u0010$\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010!\u001a \u0010%\u001a\u00020\u0019*\u00020\u00192\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100'H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u0002\u001a\u00020\u0003*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005¨\u0006("}, d2 = {"STATIC_KEY", "", "isPrecisePointer", "", "Landroidx/compose/ui/input/pointer/PointerEvent;", "(Landroidx/compose/ui/input/pointer/PointerEvent;)Z", "distanceIsTolerable", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "change1", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "change2", "awaitDown", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mouseSelection", "", "observer", "Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "clicksCounter", "Landroidx/compose/foundation/text/selection/ClicksCounter;", "down", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/foundation/text/selection/MouseSelectionObserver;Landroidx/compose/foundation/text/selection/ClicksCounter;Landroidx/compose/ui/input/pointer/PointerEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mouseSelectionBtf2", "selectionGestureInput", "Landroidx/compose/ui/Modifier;", "mouseSelectionObserver", "textDragObserver", "Landroidx/compose/foundation/text/TextDragObserver;", "selectionGesturePointerInputBtf2", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/text/selection/MouseSelectionObserver;Landroidx/compose/foundation/text/TextDragObserver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "touchSelection", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/foundation/text/TextDragObserver;Landroidx/compose/ui/input/pointer/PointerEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "touchSelectionFirstPress", "downEvent", "touchSelectionSubsequentPress", "updateSelectionTouchMode", "updateTouchMode", "Lkotlin/Function1;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelectionGesturesKt {
    private static final int STATIC_KEY = 8675309;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1, reason: invalid class name */
    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0}, l = {425}, m = "awaitDown", n = {"$this$awaitDown"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectionGesturesKt.awaitDown(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 1, 1}, l = {158, 181}, m = "mouseSelection", n = {"$this$mouseSelection", "observer", "$this$mouseSelection", "observer"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C03661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03661(Continuation<? super C03661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectionGesturesKt.mouseSelection(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 1, 1}, l = {351, 377}, m = "mouseSelectionBtf2", n = {"$this$mouseSelectionBtf2", "observer", "$this$mouseSelectionBtf2", "observer"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C03671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03671(Continuation<? super C03671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectionGesturesKt.mouseSelectionBtf2(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 0, 1, 1}, l = {124, 128}, m = "touchSelection", n = {"$this$touchSelection", "observer", "firstDown", "$this$touchSelection", "observer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C03691 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C03691(Continuation<? super C03691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectionGesturesKt.touchSelection(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionFirstPress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 0, 1, 1}, l = {238, 241}, m = "touchSelectionFirstPress", n = {"$this$touchSelectionFirstPress", "observer", "firstDown", "$this$touchSelectionFirstPress", "observer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C03711 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C03711(Continuation<? super C03711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectionGesturesKt.touchSelectionFirstPress(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 0, 0, 0, 1, 1}, l = {276, 315}, m = "touchSelectionSubsequentPress", n = {"$this$touchSelectionSubsequentPress", "observer", "firstDown", "overSlop", "pointerId", "$this$touchSelectionSubsequentPress", "observer"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1"})
    static final class C03721 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C03721(Continuation<? super C03721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectionGesturesKt.touchSelectionSubsequentPress(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1", f = "SelectionGestures.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    static final class C03731 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $updateTouchMode;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C03731(Function1<? super Boolean, Unit> function1, Continuation<? super C03731> continuation) {
            super(2, continuation);
            this.$updateTouchMode = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03731 c03731 = new C03731(this.$updateTouchMode, continuation);
            c03731.L$0 = obj;
            return c03731;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
            return ((C03731) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SelectionGestures.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1$1", f = "SelectionGestures.kt", i = {0}, l = {93}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
        static final class C00611 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Boolean, Unit> $updateTouchMode;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00611(Function1<? super Boolean, Unit> function1, Continuation<? super C00611> continuation) {
                super(2, continuation);
                this.$updateTouchMode = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00611 c00611 = new C00611(this.$updateTouchMode, continuation);
                c00611.L$0 = obj;
                return c00611;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                return ((C00611) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0038 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:11:0x0039  */
            /* JADX WARN: Code duplicated, block: B:14:0x0049  */
            /* JADX WARN: Code duplicated, block: B:15:0x004b  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0039 -> B:12:0x003f). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x004b
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r8.label
                    r2 = 1
                    switch(r1) {
                        case 0: goto L20;
                        case 1: goto L13;
                        default: goto La;
                    }
                La:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L13:
                    r1 = r8
                    java.lang.Object r3 = r1.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r3 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r3
                    kotlin.ResultKt.throwOnFailure(r9)
                    r4 = r3
                    r3 = r1
                    r1 = r0
                    r0 = r9
                    goto L3f
                L20:
                    kotlin.ResultKt.throwOnFailure(r9)
                    r1 = r8
                    java.lang.Object r3 = r1.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r3 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r3
                L28:
                    androidx.compose.ui.input.pointer.PointerEventPass r4 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                    r5 = r1
                    kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                    r1.L$0 = r3
                    r1.label = r2
                    java.lang.Object r4 = r3.awaitPointerEvent(r4, r5)
                    if (r4 != r0) goto L39
                    return r0
                L39:
                    r7 = r0
                    r0 = r9
                    r9 = r4
                    r4 = r3
                    r3 = r1
                    r1 = r7
                L3f:
                    androidx.compose.ui.input.pointer.PointerEvent r9 = (androidx.compose.ui.input.pointer.PointerEvent) r9
                    kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r5 = r3.$updateTouchMode
                    boolean r6 = androidx.compose.foundation.text.selection.SelectionGesturesKt.isPrecisePointer(r9)
                    if (r6 != 0) goto L4b
                    r9 = r2
                    goto L4c
                L4b:
                    r9 = 0
                L4c:
                    java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
                    r5.invoke(r9)
                    r9 = r0
                    r0 = r1
                    r1 = r3
                    r3 = r4
                    goto L28
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGesturesKt.C03731.C00611.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    PointerInputScope $this$pointerInput = (PointerInputScope) this.L$0;
                    this.label = 1;
                    if ($this$pointerInput.awaitPointerEventScope(new C00611(this.$updateTouchMode, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public static final Modifier updateSelectionTouchMode(Modifier $this$updateSelectionTouchMode, Function1<? super Boolean, Unit> function1) {
        return SuspendingPointerInputFilterKt.pointerInput($this$updateSelectionTouchMode, Integer.valueOf(STATIC_KEY), new C03731(function1, null));
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1", f = "SelectionGestures.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    static final class C03681 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MouseSelectionObserver $mouseSelectionObserver;
        final /* synthetic */ TextDragObserver $textDragObserver;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03681(MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver, Continuation<? super C03681> continuation) {
            super(2, continuation);
            this.$mouseSelectionObserver = mouseSelectionObserver;
            this.$textDragObserver = textDragObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03681 c03681 = new C03681(this.$mouseSelectionObserver, this.$textDragObserver, continuation);
            c03681.L$0 = obj;
            return c03681;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
            return ((C03681) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    PointerInputScope $this$pointerInput = (PointerInputScope) this.L$0;
                    ClicksCounter clicksCounter = new ClicksCounter($this$pointerInput.getViewConfiguration());
                    this.label = 1;
                    if (ForEachGestureKt.awaitEachGesture($this$pointerInput, new C00601(this.$mouseSelectionObserver, clicksCounter, this.$textDragObserver, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SelectionGestures.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1", f = "SelectionGestures.kt", i = {0}, l = {105, 111, 113}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
        static final class C00601 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ClicksCounter $clicksCounter;
            final /* synthetic */ MouseSelectionObserver $mouseSelectionObserver;
            final /* synthetic */ TextDragObserver $textDragObserver;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00601(MouseSelectionObserver mouseSelectionObserver, ClicksCounter clicksCounter, TextDragObserver textDragObserver, Continuation<? super C00601> continuation) {
                super(2, continuation);
                this.$mouseSelectionObserver = mouseSelectionObserver;
                this.$clicksCounter = clicksCounter;
                this.$textDragObserver = textDragObserver;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00601 c00601 = new C00601(this.$mouseSelectionObserver, this.$clicksCounter, this.$textDragObserver, continuation);
                c00601.L$0 = obj;
                return c00601;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                return ((C00601) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x0071  */
            /* JADX WARN: Code duplicated, block: B:20:0x0082  */
            /* JADX WARN: Code duplicated, block: B:21:0x0084  */
            /* JADX WARN: Code duplicated, block: B:24:0x008b A[LOOP:0: B:17:0x006f->B:24:0x008b, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:27:0x0093  */
            /* JADX WARN: Code duplicated, block: B:29:0x00a5 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
            /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:36:0x00c1 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
            /* JADX WARN: Code duplicated, block: B:42:0x0088 A[SYNTHETIC] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C00601 c00601;
                Object $result;
                AwaitPointerEventScope $this$awaitEachGesture;
                Object objAwaitDown;
                PointerEvent down;
                C00601 c00602;
                Object $result2;
                List<PointerInputChange> changes;
                int index$iv$iv;
                int size;
                C00601 c00603;
                Object $result3;
                PointerInputChange it;
                boolean z;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                boolean z2 = true;
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        c00601 = this;
                        $result = obj;
                        $this$awaitEachGesture = (AwaitPointerEventScope) c00601.L$0;
                        c00601.L$0 = $this$awaitEachGesture;
                        c00601.label = 1;
                        objAwaitDown = SelectionGesturesKt.awaitDown($this$awaitEachGesture, c00601);
                        if (objAwaitDown == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        down = (PointerEvent) objAwaitDown;
                        if (SelectionGesturesKt.isPrecisePointer(down) && PointerEvent_androidKt.m5331isPrimaryPressedaHzCxE(down.getButtons())) {
                            changes = down.getChanges();
                            size = changes.size();
                            for (index$iv$iv = 0; index$iv$iv < size; index$iv$iv++) {
                                Object it$iv = changes.get(index$iv$iv);
                                it = (PointerInputChange) it$iv;
                                if (it.isConsumed()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (!z) {
                                    z2 = false;
                                    if (z2) {
                                        c00601.L$0 = null;
                                        c00601.label = 2;
                                        if (SelectionGesturesKt.mouseSelection($this$awaitEachGesture, c00601.$mouseSelectionObserver, c00601.$clicksCounter, down, c00601) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        c00603 = c00601;
                                        $result3 = $result;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                            if (z2) {
                                c00601.L$0 = null;
                                c00601.label = 2;
                                if (SelectionGesturesKt.mouseSelection($this$awaitEachGesture, c00601.$mouseSelectionObserver, c00601.$clicksCounter, down, c00601) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                c00603 = c00601;
                                $result3 = $result;
                            }
                            return Unit.INSTANCE;
                        }
                        if (!SelectionGesturesKt.isPrecisePointer(down)) {
                            c00601.L$0 = null;
                            c00601.label = 3;
                            if (SelectionGesturesKt.touchSelection($this$awaitEachGesture, c00601.$textDragObserver, down, c00601) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            c00602 = c00601;
                            $result2 = $result;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        c00601 = this;
                        $result = obj;
                        $this$awaitEachGesture = (AwaitPointerEventScope) c00601.L$0;
                        ResultKt.throwOnFailure($result);
                        objAwaitDown = $result;
                        down = (PointerEvent) objAwaitDown;
                        if (SelectionGesturesKt.isPrecisePointer(down)) {
                            changes = down.getChanges();
                            size = changes.size();
                            while (index$iv$iv < size) {
                                Object it$iv2 = changes.get(index$iv$iv);
                                it = (PointerInputChange) it$iv2;
                                if (it.isConsumed()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    z2 = false;
                                    if (z2) {
                                        c00601.L$0 = null;
                                        c00601.label = 2;
                                        if (SelectionGesturesKt.mouseSelection($this$awaitEachGesture, c00601.$mouseSelectionObserver, c00601.$clicksCounter, down, c00601) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        c00603 = c00601;
                                        $result3 = $result;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                            if (z2) {
                                c00601.L$0 = null;
                                c00601.label = 2;
                                if (SelectionGesturesKt.mouseSelection($this$awaitEachGesture, c00601.$mouseSelectionObserver, c00601.$clicksCounter, down, c00601) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                c00603 = c00601;
                                $result3 = $result;
                            }
                            return Unit.INSTANCE;
                        }
                        if (!SelectionGesturesKt.isPrecisePointer(down)) {
                            c00601.L$0 = null;
                            c00601.label = 3;
                            if (SelectionGesturesKt.touchSelection($this$awaitEachGesture, c00601.$textDragObserver, down, c00601) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            c00602 = c00601;
                            $result2 = $result;
                        }
                        return Unit.INSTANCE;
                    case 2:
                        c00603 = this;
                        $result3 = obj;
                        ResultKt.throwOnFailure($result3);
                        return Unit.INSTANCE;
                    case 3:
                        c00602 = this;
                        $result2 = obj;
                        ResultKt.throwOnFailure($result2);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public static final Modifier selectionGestureInput(Modifier $this$selectionGestureInput, MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver) {
        return SuspendingPointerInputFilterKt.pointerInput($this$selectionGestureInput, mouseSelectionObserver, textDragObserver, new C03681(mouseSelectionObserver, textDragObserver, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1 A[Catch: CancellationException -> 0x00e3, TryCatch #1 {CancellationException -> 0x00e3, blocks: (B:32:0x00a9, B:34:0x00b1, B:36:0x00c2, B:38:0x00d0, B:39:0x00d3, B:40:0x00d8, B:41:0x00dd, B:18:0x004c, B:25:0x0077, B:27:0x007b, B:29:0x0085, B:21:0x0055), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c2 A[Catch: CancellationException -> 0x00e3, TryCatch #1 {CancellationException -> 0x00e3, blocks: (B:32:0x00a9, B:34:0x00b1, B:36:0x00c2, B:38:0x00d0, B:39:0x00d3, B:40:0x00d8, B:41:0x00dd, B:18:0x004c, B:25:0x0077, B:27:0x007b, B:29:0x0085, B:21:0x0055), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0 A[Catch: CancellationException -> 0x00e3, TryCatch #1 {CancellationException -> 0x00e3, blocks: (B:32:0x00a9, B:34:0x00b1, B:36:0x00c2, B:38:0x00d0, B:39:0x00d3, B:40:0x00d8, B:41:0x00dd, B:18:0x004c, B:25:0x0077, B:27:0x007b, B:29:0x0085, B:21:0x0055), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd A[Catch: CancellationException -> 0x00e3, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x00e3, blocks: (B:32:0x00a9, B:34:0x00b1, B:36:0x00c2, B:38:0x00d0, B:39:0x00d3, B:40:0x00d8, B:41:0x00dd, B:18:0x004c, B:25:0x0077, B:27:0x007b, B:29:0x0085, B:21:0x0055), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object touchSelection(AwaitPointerEventScope $this$touchSelection, final TextDragObserver observer, PointerEvent down, Continuation<? super Unit> continuation) {
        C03691 c03691;
        CancellationException c;
        TextDragObserver observer2;
        AwaitPointerEventScope $this$touchSelection2;
        PointerInputChange firstDown;
        Object obj;
        PointerInputChange drag;
        Object objM411dragjO51t88;
        List<PointerInputChange> changes;
        int index$iv;
        int size;
        PointerInputChange it;
        if (continuation instanceof C03691) {
            c03691 = (C03691) continuation;
            if ((c03691.label & Integer.MIN_VALUE) != 0) {
                c03691.label -= Integer.MIN_VALUE;
            } else {
                c03691 = new C03691(continuation);
            }
        } else {
            c03691 = new C03691(continuation);
        }
        Object $result = c03691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c03691.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    PointerInputChange firstDown2 = (PointerInputChange) CollectionsKt.first((List) down.getChanges());
                    long id = firstDown2.getId();
                    c03691.L$0 = $this$touchSelection;
                    c03691.L$1 = observer;
                    c03691.L$2 = firstDown2;
                    c03691.label = 1;
                    Object objM403awaitLongPressOrCancellationrnUCldI = DragGestureDetectorKt.m403awaitLongPressOrCancellationrnUCldI($this$touchSelection, id, c03691);
                    if (objM403awaitLongPressOrCancellationrnUCldI == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$touchSelection2 = $this$touchSelection;
                    firstDown = firstDown2;
                    obj = objM403awaitLongPressOrCancellationrnUCldI;
                    drag = (PointerInputChange) obj;
                    if (drag != null && distanceIsTolerable($this$touchSelection2.getViewConfiguration(), firstDown, drag)) {
                        observer.mo1048onStartk4lQ0M(drag.getPosition());
                        long id2 = drag.getId();
                        Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt.touchSelection.2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                                invoke2(pointerInputChange);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(PointerInputChange it2) {
                                observer.mo1047onDragk4lQ0M(PointerEventKt.positionChange(it2));
                                it2.consume();
                            }
                        };
                        c03691.L$0 = $this$touchSelection2;
                        c03691.L$1 = observer;
                        c03691.L$2 = null;
                        c03691.label = 2;
                        objM411dragjO51t88 = DragGestureDetectorKt.m411dragjO51t88($this$touchSelection2, id2, function1, c03691);
                        if (objM411dragjO51t88 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) objM411dragjO51t88).booleanValue()) {
                            changes = $this$touchSelection2.getCurrentEvent().getChanges();
                            size = changes.size();
                            for (index$iv = 0; index$iv < size; index$iv++) {
                                Object item$iv = changes.get(index$iv);
                                it = (PointerInputChange) item$iv;
                                if (PointerEventKt.changedToUp(it)) {
                                    it.consume();
                                }
                            }
                            observer.onStop();
                        } else {
                            observer.onCancel();
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    firstDown = (PointerInputChange) c03691.L$2;
                    observer = (TextDragObserver) c03691.L$1;
                    $this$touchSelection2 = (AwaitPointerEventScope) c03691.L$0;
                    ResultKt.throwOnFailure($result);
                    obj = $result;
                    drag = (PointerInputChange) obj;
                    if (drag != null) {
                        observer.mo1048onStartk4lQ0M(drag.getPosition());
                        long id3 = drag.getId();
                        Function1<PointerInputChange, Unit> function2 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt.touchSelection.2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                                invoke2(pointerInputChange);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(PointerInputChange it2) {
                                observer.mo1047onDragk4lQ0M(PointerEventKt.positionChange(it2));
                                it2.consume();
                            }
                        };
                        c03691.L$0 = $this$touchSelection2;
                        c03691.L$1 = observer;
                        c03691.L$2 = null;
                        c03691.label = 2;
                        objM411dragjO51t88 = DragGestureDetectorKt.m411dragjO51t88($this$touchSelection2, id3, function2, c03691);
                        if (objM411dragjO51t88 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) objM411dragjO51t88).booleanValue()) {
                            changes = $this$touchSelection2.getCurrentEvent().getChanges();
                            size = changes.size();
                            while (index$iv < size) {
                                Object item$iv2 = changes.get(index$iv);
                                it = (PointerInputChange) item$iv2;
                                if (PointerEventKt.changedToUp(it)) {
                                    it.consume();
                                }
                            }
                            observer.onStop();
                        } else {
                            observer.onCancel();
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    observer2 = (TextDragObserver) c03691.L$1;
                    AwaitPointerEventScope $this$touchSelection3 = (AwaitPointerEventScope) c03691.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        $this$touchSelection2 = $this$touchSelection3;
                        observer = observer2;
                        objM411dragjO51t88 = $result;
                        if (((Boolean) objM411dragjO51t88).booleanValue()) {
                            changes = $this$touchSelection2.getCurrentEvent().getChanges();
                            size = changes.size();
                            while (index$iv < size) {
                                Object item$iv3 = changes.get(index$iv);
                                it = (PointerInputChange) item$iv3;
                                if (PointerEventKt.changedToUp(it)) {
                                    it.consume();
                                }
                            }
                            observer.onStop();
                        } else {
                            observer.onCancel();
                        }
                        return Unit.INSTANCE;
                    } catch (CancellationException e) {
                        c = e;
                        observer2.onCancel();
                        throw c;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e2) {
            c = e2;
            observer2 = observer;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x008d  */
    /* JADX WARN: Code duplicated, block: B:26:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:47:0x0114  */
    /* JADX WARN: Code duplicated, block: B:49:0x0121  */
    /* JADX WARN: Code duplicated, block: B:57:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object mouseSelection(AwaitPointerEventScope $this$mouseSelection, final MouseSelectionObserver observer, ClicksCounter clicksCounter, PointerEvent down, Continuation<? super Unit> continuation) {
        C03661 c03661;
        final SelectionAdjustment selectionAdjustment;
        Object objM411dragjO51t88;
        AwaitPointerEventScope $this$mouseSelection2;
        MouseSelectionObserver observer2;
        Object objM411dragjO51t89;
        AwaitPointerEventScope $this$mouseSelection3;
        MouseSelectionObserver observer3;
        boolean shouldConsumeUp;
        List<PointerInputChange> changes;
        int index$iv;
        int size;
        PointerInputChange it;
        boolean shouldConsumeUp2;
        List<PointerInputChange> changes2;
        int index$iv2;
        int size2;
        PointerInputChange it2;
        if (continuation instanceof C03661) {
            c03661 = (C03661) continuation;
            if ((c03661.label & Integer.MIN_VALUE) != 0) {
                c03661.label -= Integer.MIN_VALUE;
            } else {
                c03661 = new C03661(continuation);
            }
        } else {
            c03661 = new C03661(continuation);
        }
        Object $result = c03661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c03661.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                clicksCounter.update(down);
                PointerInputChange downChange = down.getChanges().get(0);
                if (TextFieldSelectionManager_androidKt.isShiftPressed(down)) {
                    boolean started = observer.mo1257onExtendk4lQ0M(downChange.getPosition());
                    if (started) {
                        long id = downChange.getId();
                        Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$shouldConsumeUp$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                                invoke2(pointerInputChange);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(PointerInputChange it3) {
                                if (observer.mo1258onExtendDragk4lQ0M(it3.getPosition())) {
                                    it3.consume();
                                }
                            }
                        };
                        c03661.L$0 = $this$mouseSelection;
                        c03661.L$1 = observer;
                        c03661.label = 1;
                        objM411dragjO51t89 = DragGestureDetectorKt.m411dragjO51t88($this$mouseSelection, id, function1, c03661);
                        if (objM411dragjO51t89 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$mouseSelection3 = $this$mouseSelection;
                        observer3 = observer;
                        shouldConsumeUp = ((Boolean) objM411dragjO51t89).booleanValue();
                        if (shouldConsumeUp) {
                            changes = $this$mouseSelection3.getCurrentEvent().getChanges();
                            size = changes.size();
                            for (index$iv = 0; index$iv < size; index$iv++) {
                                Object item$iv = changes.get(index$iv);
                                it = (PointerInputChange) item$iv;
                                if (PointerEventKt.changedToUp(it)) {
                                    it.consume();
                                }
                            }
                        }
                        observer3.onDragDone();
                    }
                } else {
                    switch (clicksCounter.getClicks()) {
                        case 1:
                            selectionAdjustment = SelectionAdjustment.INSTANCE.getNone();
                            break;
                        case 2:
                            selectionAdjustment = SelectionAdjustment.INSTANCE.getWord();
                            break;
                        default:
                            selectionAdjustment = SelectionAdjustment.INSTANCE.getParagraph();
                            break;
                    }
                    boolean started2 = observer.mo1259onStart3MmeM6k(downChange.getPosition(), selectionAdjustment);
                    if (started2) {
                        long id2 = downChange.getId();
                        Function1<PointerInputChange, Unit> function2 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$shouldConsumeUp$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                                invoke2(pointerInputChange);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(PointerInputChange it3) {
                                if (observer.mo1256onDrag3MmeM6k(it3.getPosition(), selectionAdjustment)) {
                                    it3.consume();
                                }
                            }
                        };
                        c03661.L$0 = $this$mouseSelection;
                        c03661.L$1 = observer;
                        c03661.label = 2;
                        objM411dragjO51t88 = DragGestureDetectorKt.m411dragjO51t88($this$mouseSelection, id2, function2, c03661);
                        if (objM411dragjO51t88 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$mouseSelection2 = $this$mouseSelection;
                        observer2 = observer;
                        shouldConsumeUp2 = ((Boolean) objM411dragjO51t88).booleanValue();
                        if (shouldConsumeUp2) {
                            changes2 = $this$mouseSelection2.getCurrentEvent().getChanges();
                            size2 = changes2.size();
                            for (index$iv2 = 0; index$iv2 < size2; index$iv2++) {
                                Object item$iv2 = changes2.get(index$iv2);
                                it2 = (PointerInputChange) item$iv2;
                                if (PointerEventKt.changedToUp(it2)) {
                                    it2.consume();
                                }
                            }
                        }
                        observer2.onDragDone();
                    }
                }
                return Unit.INSTANCE;
            case 1:
                observer3 = (MouseSelectionObserver) c03661.L$1;
                $this$mouseSelection3 = (AwaitPointerEventScope) c03661.L$0;
                ResultKt.throwOnFailure($result);
                objM411dragjO51t89 = $result;
                shouldConsumeUp = ((Boolean) objM411dragjO51t89).booleanValue();
                if (shouldConsumeUp) {
                    changes = $this$mouseSelection3.getCurrentEvent().getChanges();
                    size = changes.size();
                    while (index$iv < size) {
                        Object item$iv3 = changes.get(index$iv);
                        it = (PointerInputChange) item$iv3;
                        if (PointerEventKt.changedToUp(it)) {
                            it.consume();
                        }
                    }
                }
                observer3.onDragDone();
                return Unit.INSTANCE;
            case 2:
                observer2 = (MouseSelectionObserver) c03661.L$1;
                $this$mouseSelection2 = (AwaitPointerEventScope) c03661.L$0;
                ResultKt.throwOnFailure($result);
                objM411dragjO51t88 = $result;
                shouldConsumeUp2 = ((Boolean) objM411dragjO51t88).booleanValue();
                if (shouldConsumeUp2) {
                    changes2 = $this$mouseSelection2.getCurrentEvent().getChanges();
                    size2 = changes2.size();
                    while (index$iv2 < size2) {
                        Object item$iv4 = changes2.get(index$iv2);
                        it2 = (PointerInputChange) item$iv4;
                        if (PointerEventKt.changedToUp(it2)) {
                            it2.consume();
                        }
                    }
                }
                observer2.onDragDone();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2, reason: invalid class name */
    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2", f = "SelectionGestures.kt", i = {0}, l = {209, 217, 220, 221}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
    static final class AnonymousClass2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ClicksCounter $clicksCounter;
        final /* synthetic */ MouseSelectionObserver $mouseSelectionObserver;
        final /* synthetic */ TextDragObserver $textDragObserver;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ClicksCounter clicksCounter, MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$clicksCounter = clicksCounter;
            this.$mouseSelectionObserver = mouseSelectionObserver;
            this.$textDragObserver = textDragObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$clicksCounter, this.$mouseSelectionObserver, this.$textDragObserver, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x007f  */
        /* JADX WARN: Code duplicated, block: B:21:0x0091  */
        /* JADX WARN: Code duplicated, block: B:22:0x0093  */
        /* JADX WARN: Code duplicated, block: B:25:0x0098 A[LOOP:0: B:18:0x007d->B:25:0x0098, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:28:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:30:0x00b3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:38:0x00d4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:41:0x00da  */
        /* JADX WARN: Code duplicated, block: B:43:0x00e8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:48:0x009c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x009f A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            Object $result;
            AwaitPointerEventScope $this$awaitEachGesture;
            Object objAwaitDown;
            PointerEvent downEvent;
            boolean isPrecise;
            int clicks;
            TextDragObserver textDragObserver;
            AnonymousClass2 anonymousClass3;
            Object $result2;
            AnonymousClass2 anonymousClass4;
            Object $result3;
            List<PointerInputChange> changes;
            int index$iv$iv;
            int size;
            boolean z;
            AnonymousClass2 anonymousClass5;
            Object $result4;
            PointerInputChange it;
            boolean z2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    anonymousClass2 = this;
                    $result = obj;
                    $this$awaitEachGesture = (AwaitPointerEventScope) anonymousClass2.L$0;
                    anonymousClass2.L$0 = $this$awaitEachGesture;
                    anonymousClass2.label = 1;
                    objAwaitDown = SelectionGesturesKt.awaitDown($this$awaitEachGesture, anonymousClass2);
                    if (objAwaitDown == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    downEvent = (PointerEvent) objAwaitDown;
                    anonymousClass2.$clicksCounter.update(downEvent);
                    isPrecise = SelectionGesturesKt.isPrecisePointer(downEvent);
                    if (isPrecise && PointerEvent_androidKt.m5331isPrimaryPressedaHzCxE(downEvent.getButtons())) {
                        changes = downEvent.getChanges();
                        index$iv$iv = 0;
                        size = changes.size();
                        while (true) {
                            if (index$iv$iv < size) {
                                Object it$iv = changes.get(index$iv$iv);
                                it = (PointerInputChange) it$iv;
                                z = false;
                                if (it.isConsumed()) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (!z2) {
                                    index$iv$iv++;
                                }
                            } else {
                                z = true;
                            }
                        }
                        if (z) {
                            anonymousClass2.L$0 = null;
                            anonymousClass2.label = 2;
                            if (SelectionGesturesKt.mouseSelectionBtf2($this$awaitEachGesture, anonymousClass2.$mouseSelectionObserver, anonymousClass2.$clicksCounter, downEvent, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anonymousClass5 = anonymousClass2;
                            $result4 = $result;
                        }
                        return Unit.INSTANCE;
                    }
                    if (!isPrecise) {
                        clicks = anonymousClass2.$clicksCounter.getClicks();
                        textDragObserver = anonymousClass2.$textDragObserver;
                        if (clicks == 1) {
                            anonymousClass2.L$0 = null;
                            anonymousClass2.label = 3;
                            if (SelectionGesturesKt.touchSelectionFirstPress($this$awaitEachGesture, textDragObserver, downEvent, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anonymousClass4 = anonymousClass2;
                            $result3 = $result;
                        } else {
                            anonymousClass2.L$0 = null;
                            anonymousClass2.label = 4;
                            if (SelectionGesturesKt.touchSelectionSubsequentPress($this$awaitEachGesture, textDragObserver, downEvent, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anonymousClass3 = anonymousClass2;
                            $result2 = $result;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    anonymousClass2 = this;
                    $result = obj;
                    $this$awaitEachGesture = (AwaitPointerEventScope) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objAwaitDown = $result;
                    downEvent = (PointerEvent) objAwaitDown;
                    anonymousClass2.$clicksCounter.update(downEvent);
                    isPrecise = SelectionGesturesKt.isPrecisePointer(downEvent);
                    if (isPrecise) {
                        changes = downEvent.getChanges();
                        index$iv$iv = 0;
                        size = changes.size();
                        while (true) {
                            if (index$iv$iv < size) {
                                Object it$iv2 = changes.get(index$iv$iv);
                                it = (PointerInputChange) it$iv2;
                                z = false;
                                if (it.isConsumed()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2) {
                                    index$iv$iv++;
                                }
                            } else {
                                z = true;
                            }
                        }
                        if (z) {
                            anonymousClass2.L$0 = null;
                            anonymousClass2.label = 2;
                            if (SelectionGesturesKt.mouseSelectionBtf2($this$awaitEachGesture, anonymousClass2.$mouseSelectionObserver, anonymousClass2.$clicksCounter, downEvent, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anonymousClass5 = anonymousClass2;
                            $result4 = $result;
                        }
                        return Unit.INSTANCE;
                    }
                    if (!isPrecise) {
                        clicks = anonymousClass2.$clicksCounter.getClicks();
                        textDragObserver = anonymousClass2.$textDragObserver;
                        if (clicks == 1) {
                            anonymousClass2.L$0 = null;
                            anonymousClass2.label = 3;
                            if (SelectionGesturesKt.touchSelectionFirstPress($this$awaitEachGesture, textDragObserver, downEvent, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anonymousClass4 = anonymousClass2;
                            $result3 = $result;
                        } else {
                            anonymousClass2.L$0 = null;
                            anonymousClass2.label = 4;
                            if (SelectionGesturesKt.touchSelectionSubsequentPress($this$awaitEachGesture, textDragObserver, downEvent, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anonymousClass3 = anonymousClass2;
                            $result2 = $result;
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    anonymousClass5 = this;
                    $result4 = obj;
                    ResultKt.throwOnFailure($result4);
                    return Unit.INSTANCE;
                case 3:
                    anonymousClass4 = this;
                    $result3 = obj;
                    ResultKt.throwOnFailure($result3);
                    return Unit.INSTANCE;
                case 4:
                    anonymousClass3 = this;
                    $result2 = obj;
                    ResultKt.throwOnFailure($result2);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static final Object selectionGesturePointerInputBtf2(PointerInputScope $this$selectionGesturePointerInputBtf2, MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver, Continuation<? super Unit> continuation) {
        ClicksCounter clicksCounter = new ClicksCounter($this$selectionGesturePointerInputBtf2.getViewConfiguration());
        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture($this$selectionGesturePointerInputBtf2, new AnonymousClass2(clicksCounter, mouseSelectionObserver, textDragObserver, null), continuation);
        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00af A[Catch: CancellationException -> 0x00e1, TryCatch #0 {CancellationException -> 0x00e1, blocks: (B:32:0x00a7, B:34:0x00af, B:36:0x00c0, B:38:0x00ce, B:39:0x00d1, B:40:0x00d6, B:41:0x00db, B:18:0x004b, B:25:0x0076, B:27:0x007a, B:29:0x0084, B:21:0x0054), top: B:48:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0 A[Catch: CancellationException -> 0x00e1, TryCatch #0 {CancellationException -> 0x00e1, blocks: (B:32:0x00a7, B:34:0x00af, B:36:0x00c0, B:38:0x00ce, B:39:0x00d1, B:40:0x00d6, B:41:0x00db, B:18:0x004b, B:25:0x0076, B:27:0x007a, B:29:0x0084, B:21:0x0054), top: B:48:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce A[Catch: CancellationException -> 0x00e1, TryCatch #0 {CancellationException -> 0x00e1, blocks: (B:32:0x00a7, B:34:0x00af, B:36:0x00c0, B:38:0x00ce, B:39:0x00d1, B:40:0x00d6, B:41:0x00db, B:18:0x004b, B:25:0x0076, B:27:0x007a, B:29:0x0084, B:21:0x0054), top: B:48:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00db A[Catch: CancellationException -> 0x00e1, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x00e1, blocks: (B:32:0x00a7, B:34:0x00af, B:36:0x00c0, B:38:0x00ce, B:39:0x00d1, B:40:0x00d6, B:41:0x00db, B:18:0x004b, B:25:0x0076, B:27:0x007a, B:29:0x0084, B:21:0x0054), top: B:48:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object touchSelectionFirstPress(AwaitPointerEventScope $this$touchSelectionFirstPress, final TextDragObserver observer, PointerEvent downEvent, Continuation<? super Unit> continuation) {
        C03711 c03711;
        CancellationException c;
        TextDragObserver observer2;
        AwaitPointerEventScope $this$touchSelectionFirstPress2;
        PointerInputChange firstDown;
        Object obj;
        PointerInputChange longPress;
        Object objM411dragjO51t88;
        boolean dragCompletedWithUp;
        List<PointerInputChange> changes;
        int index$iv;
        int size;
        PointerInputChange it;
        if (continuation instanceof C03711) {
            c03711 = (C03711) continuation;
            if ((c03711.label & Integer.MIN_VALUE) != 0) {
                c03711.label -= Integer.MIN_VALUE;
            } else {
                c03711 = new C03711(continuation);
            }
        } else {
            c03711 = new C03711(continuation);
        }
        Object $result = c03711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c03711.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    PointerInputChange firstDown2 = (PointerInputChange) CollectionsKt.first((List) downEvent.getChanges());
                    long id = firstDown2.getId();
                    c03711.L$0 = $this$touchSelectionFirstPress;
                    c03711.L$1 = observer;
                    c03711.L$2 = firstDown2;
                    c03711.label = 1;
                    Object objM403awaitLongPressOrCancellationrnUCldI = DragGestureDetectorKt.m403awaitLongPressOrCancellationrnUCldI($this$touchSelectionFirstPress, id, c03711);
                    if (objM403awaitLongPressOrCancellationrnUCldI == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$touchSelectionFirstPress2 = $this$touchSelectionFirstPress;
                    firstDown = firstDown2;
                    obj = objM403awaitLongPressOrCancellationrnUCldI;
                    longPress = (PointerInputChange) obj;
                    if (longPress != null && distanceIsTolerable($this$touchSelectionFirstPress2.getViewConfiguration(), firstDown, longPress)) {
                        observer.mo1048onStartk4lQ0M(longPress.getPosition());
                        long id2 = longPress.getId();
                        Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionFirstPress$dragCompletedWithUp$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                                invoke2(pointerInputChange);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(PointerInputChange it2) {
                                observer.mo1047onDragk4lQ0M(PointerEventKt.positionChange(it2));
                                it2.consume();
                            }
                        };
                        c03711.L$0 = $this$touchSelectionFirstPress2;
                        c03711.L$1 = observer;
                        c03711.L$2 = null;
                        c03711.label = 2;
                        objM411dragjO51t88 = DragGestureDetectorKt.m411dragjO51t88($this$touchSelectionFirstPress2, id2, function1, c03711);
                        if (objM411dragjO51t88 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        dragCompletedWithUp = ((Boolean) objM411dragjO51t88).booleanValue();
                        if (dragCompletedWithUp) {
                            changes = $this$touchSelectionFirstPress2.getCurrentEvent().getChanges();
                            size = changes.size();
                            for (index$iv = 0; index$iv < size; index$iv++) {
                                Object item$iv = changes.get(index$iv);
                                it = (PointerInputChange) item$iv;
                                if (PointerEventKt.changedToUp(it)) {
                                    it.consume();
                                }
                            }
                            observer.onStop();
                        } else {
                            observer.onCancel();
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    firstDown = (PointerInputChange) c03711.L$2;
                    observer = (TextDragObserver) c03711.L$1;
                    $this$touchSelectionFirstPress2 = (AwaitPointerEventScope) c03711.L$0;
                    ResultKt.throwOnFailure($result);
                    obj = $result;
                    longPress = (PointerInputChange) obj;
                    if (longPress != null) {
                        observer.mo1048onStartk4lQ0M(longPress.getPosition());
                        long id3 = longPress.getId();
                        Function1<PointerInputChange, Unit> function2 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionFirstPress$dragCompletedWithUp$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                                invoke2(pointerInputChange);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(PointerInputChange it2) {
                                observer.mo1047onDragk4lQ0M(PointerEventKt.positionChange(it2));
                                it2.consume();
                            }
                        };
                        c03711.L$0 = $this$touchSelectionFirstPress2;
                        c03711.L$1 = observer;
                        c03711.L$2 = null;
                        c03711.label = 2;
                        objM411dragjO51t88 = DragGestureDetectorKt.m411dragjO51t88($this$touchSelectionFirstPress2, id3, function2, c03711);
                        if (objM411dragjO51t88 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        dragCompletedWithUp = ((Boolean) objM411dragjO51t88).booleanValue();
                        if (dragCompletedWithUp) {
                            changes = $this$touchSelectionFirstPress2.getCurrentEvent().getChanges();
                            size = changes.size();
                            while (index$iv < size) {
                                Object item$iv2 = changes.get(index$iv);
                                it = (PointerInputChange) item$iv2;
                                if (PointerEventKt.changedToUp(it)) {
                                    it.consume();
                                }
                            }
                            observer.onStop();
                        } else {
                            observer.onCancel();
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    observer2 = (TextDragObserver) c03711.L$1;
                    AwaitPointerEventScope $this$touchSelectionFirstPress3 = (AwaitPointerEventScope) c03711.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        $this$touchSelectionFirstPress2 = $this$touchSelectionFirstPress3;
                        observer = observer2;
                        objM411dragjO51t88 = $result;
                        dragCompletedWithUp = ((Boolean) objM411dragjO51t88).booleanValue();
                        if (dragCompletedWithUp) {
                            changes = $this$touchSelectionFirstPress2.getCurrentEvent().getChanges();
                            size = changes.size();
                            while (index$iv < size) {
                                Object item$iv3 = changes.get(index$iv);
                                it = (PointerInputChange) item$iv3;
                                if (PointerEventKt.changedToUp(it)) {
                                    it.consume();
                                }
                            }
                            observer.onStop();
                        } else {
                            observer.onCancel();
                        }
                        return Unit.INSTANCE;
                    } catch (CancellationException e) {
                        c = e;
                        observer2.onCancel();
                        throw c;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e2) {
            c = e2;
            observer2 = observer;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00a7 A[Catch: CancellationException -> 0x003c, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:13:0x0036, B:44:0x00e4, B:46:0x00ec, B:48:0x00fd, B:50:0x010b, B:51:0x010e, B:52:0x0113, B:53:0x0118, B:27:0x00a3, B:29:0x00a7, B:30:0x00a9, B:32:0x00ae, B:34:0x00b1, B:36:0x00bc, B:38:0x00c2, B:40:0x00c6, B:41:0x00cb), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae A[Catch: CancellationException -> 0x003c, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:13:0x0036, B:44:0x00e4, B:46:0x00ec, B:48:0x00fd, B:50:0x010b, B:51:0x010e, B:52:0x0113, B:53:0x0118, B:27:0x00a3, B:29:0x00a7, B:30:0x00a9, B:32:0x00ae, B:34:0x00b1, B:36:0x00bc, B:38:0x00c2, B:40:0x00c6, B:41:0x00cb), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1 A[Catch: CancellationException -> 0x003c, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:13:0x0036, B:44:0x00e4, B:46:0x00ec, B:48:0x00fd, B:50:0x010b, B:51:0x010e, B:52:0x0113, B:53:0x0118, B:27:0x00a3, B:29:0x00a7, B:30:0x00a9, B:32:0x00ae, B:34:0x00b1, B:36:0x00bc, B:38:0x00c2, B:40:0x00c6, B:41:0x00cb), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc A[Catch: CancellationException -> 0x003c, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:13:0x0036, B:44:0x00e4, B:46:0x00ec, B:48:0x00fd, B:50:0x010b, B:51:0x010e, B:52:0x0113, B:53:0x0118, B:27:0x00a3, B:29:0x00a7, B:30:0x00a9, B:32:0x00ae, B:34:0x00b1, B:36:0x00bc, B:38:0x00c2, B:40:0x00c6, B:41:0x00cb), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c2 A[Catch: CancellationException -> 0x003c, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:13:0x0036, B:44:0x00e4, B:46:0x00ec, B:48:0x00fd, B:50:0x010b, B:51:0x010e, B:52:0x0113, B:53:0x0118, B:27:0x00a3, B:29:0x00a7, B:30:0x00a9, B:32:0x00ae, B:34:0x00b1, B:36:0x00bc, B:38:0x00c2, B:40:0x00c6, B:41:0x00cb), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6 A[Catch: CancellationException -> 0x003c, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:13:0x0036, B:44:0x00e4, B:46:0x00ec, B:48:0x00fd, B:50:0x010b, B:51:0x010e, B:52:0x0113, B:53:0x0118, B:27:0x00a3, B:29:0x00a7, B:30:0x00a9, B:32:0x00ae, B:34:0x00b1, B:36:0x00bc, B:38:0x00c2, B:40:0x00c6, B:41:0x00cb), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ec A[Catch: CancellationException -> 0x003c, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:13:0x0036, B:44:0x00e4, B:46:0x00ec, B:48:0x00fd, B:50:0x010b, B:51:0x010e, B:52:0x0113, B:53:0x0118, B:27:0x00a3, B:29:0x00a7, B:30:0x00a9, B:32:0x00ae, B:34:0x00b1, B:36:0x00bc, B:38:0x00c2, B:40:0x00c6, B:41:0x00cb), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd A[Catch: CancellationException -> 0x003c, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:13:0x0036, B:44:0x00e4, B:46:0x00ec, B:48:0x00fd, B:50:0x010b, B:51:0x010e, B:52:0x0113, B:53:0x0118, B:27:0x00a3, B:29:0x00a7, B:30:0x00a9, B:32:0x00ae, B:34:0x00b1, B:36:0x00bc, B:38:0x00c2, B:40:0x00c6, B:41:0x00cb), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x010b A[Catch: CancellationException -> 0x003c, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:13:0x0036, B:44:0x00e4, B:46:0x00ec, B:48:0x00fd, B:50:0x010b, B:51:0x010e, B:52:0x0113, B:53:0x0118, B:27:0x00a3, B:29:0x00a7, B:30:0x00a9, B:32:0x00ae, B:34:0x00b1, B:36:0x00bc, B:38:0x00c2, B:40:0x00c6, B:41:0x00cb), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0118 A[Catch: CancellationException -> 0x003c, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:13:0x0036, B:44:0x00e4, B:46:0x00ec, B:48:0x00fd, B:50:0x010b, B:51:0x010e, B:52:0x0113, B:53:0x0118, B:27:0x00a3, B:29:0x00a7, B:30:0x00a9, B:32:0x00ae, B:34:0x00b1, B:36:0x00bc, B:38:0x00c2, B:40:0x00c6, B:41:0x00cb), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [androidx.compose.ui.input.pointer.AwaitPointerEventScope, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1, types: [androidx.compose.foundation.text.TextDragObserver] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r13v10, types: [androidx.compose.ui.input.pointer.AwaitPointerEventScope] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [androidx.compose.ui.input.pointer.AwaitPointerEventScope, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v9 */
    public static final Object touchSelectionSubsequentPress(AwaitPointerEventScope awaitPointerEventScope, TextDragObserver textDragObserver, PointerEvent pointerEvent, Continuation<? super Unit> continuation) {
        C03721 c03721;
        PointerInputChange pointerInputChange;
        long id;
        Ref.LongRef longRef;
        Object objWithTimeoutOrNull;
        ?? r13;
        final TextDragObserver textDragObserver2;
        DownResolution downResolution;
        Object objM411dragjO51t88;
        ?? r14;
        List<PointerInputChange> changes;
        int i;
        int size;
        PointerInputChange pointerInputChange2;
        if (continuation instanceof C03721) {
            c03721 = (C03721) continuation;
            if ((c03721.label & Integer.MIN_VALUE) != 0) {
                c03721.label -= Integer.MIN_VALUE;
            } else {
                c03721 = new C03721(continuation);
            }
        } else {
            c03721 = new C03721(continuation);
        }
        Object obj = c03721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c03721.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    try {
                        pointerInputChange = (PointerInputChange) CollectionsKt.first((List) pointerEvent.getChanges());
                        id = pointerInputChange.getId();
                        longRef = new Ref.LongRef();
                        longRef.element = Offset.INSTANCE.m3933getUnspecifiedF1C5BW0();
                        long longPressTimeoutMillis = awaitPointerEventScope.getViewConfiguration().getLongPressTimeoutMillis();
                        SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 selectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 = new SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1(id, longRef, null);
                        c03721.L$0 = awaitPointerEventScope;
                        c03721.L$1 = textDragObserver;
                        c03721.L$2 = pointerInputChange;
                        c03721.L$3 = longRef;
                        c03721.J$0 = id;
                        c03721.label = 1;
                        objWithTimeoutOrNull = awaitPointerEventScope.withTimeoutOrNull(longPressTimeoutMillis, selectionGesturesKt$touchSelectionSubsequentPress$downResolution$1, c03721);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r13 = awaitPointerEventScope;
                        textDragObserver2 = textDragObserver;
                        downResolution = (DownResolution) objWithTimeoutOrNull;
                        if (downResolution == null) {
                            downResolution = DownResolution.Timeout;
                        }
                        if (downResolution == DownResolution.Cancel) {
                            return Unit.INSTANCE;
                        }
                        textDragObserver2.mo1048onStartk4lQ0M(pointerInputChange.getPosition());
                        if (downResolution == DownResolution.Up) {
                            textDragObserver2.onStop();
                            return Unit.INSTANCE;
                        }
                        if (downResolution == DownResolution.Drag) {
                            textDragObserver2.mo1047onDragk4lQ0M(longRef.element);
                        }
                        Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$dragCompletedWithUp$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange3) {
                                invoke2(pointerInputChange3);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(PointerInputChange it) {
                                textDragObserver2.mo1047onDragk4lQ0M(PointerEventKt.positionChange(it));
                                it.consume();
                            }
                        };
                        c03721.L$0 = r13;
                        c03721.L$1 = textDragObserver2;
                        c03721.L$2 = null;
                        c03721.L$3 = null;
                        c03721.label = 2;
                        objM411dragjO51t88 = DragGestureDetectorKt.m411dragjO51t88(r13, id, function1, c03721);
                        r14 = r13;
                        if (objM411dragjO51t88 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) objM411dragjO51t88).booleanValue()) {
                            changes = r14.getCurrentEvent().getChanges();
                            size = changes.size();
                            for (i = 0; i < size; i++) {
                                pointerInputChange2 = changes.get(i);
                                if (PointerEventKt.changedToUp(pointerInputChange2)) {
                                    pointerInputChange2.consume();
                                }
                            }
                            textDragObserver2.onStop();
                        } else {
                            textDragObserver2.onCancel();
                        }
                        return Unit.INSTANCE;
                    } catch (CancellationException e) {
                        e = e;
                        awaitPointerEventScope = textDragObserver;
                        awaitPointerEventScope.onCancel();
                        throw e;
                    }
                case 1:
                    long j = c03721.J$0;
                    longRef = (Ref.LongRef) c03721.L$3;
                    pointerInputChange = (PointerInputChange) c03721.L$2;
                    TextDragObserver textDragObserver3 = (TextDragObserver) c03721.L$1;
                    AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) c03721.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objWithTimeoutOrNull = obj;
                        textDragObserver2 = textDragObserver3;
                        r13 = awaitPointerEventScope2;
                        id = j;
                        downResolution = (DownResolution) objWithTimeoutOrNull;
                        if (downResolution == null) {
                            downResolution = DownResolution.Timeout;
                        }
                        if (downResolution == DownResolution.Cancel) {
                            return Unit.INSTANCE;
                        }
                        textDragObserver2.mo1048onStartk4lQ0M(pointerInputChange.getPosition());
                        if (downResolution == DownResolution.Up) {
                            textDragObserver2.onStop();
                            return Unit.INSTANCE;
                        }
                        if (downResolution == DownResolution.Drag) {
                            textDragObserver2.mo1047onDragk4lQ0M(longRef.element);
                        }
                        Function1<PointerInputChange, Unit> function2 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$dragCompletedWithUp$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange3) {
                                invoke2(pointerInputChange3);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(PointerInputChange it) {
                                textDragObserver2.mo1047onDragk4lQ0M(PointerEventKt.positionChange(it));
                                it.consume();
                            }
                        };
                        c03721.L$0 = r13;
                        c03721.L$1 = textDragObserver2;
                        c03721.L$2 = null;
                        c03721.L$3 = null;
                        c03721.label = 2;
                        objM411dragjO51t88 = DragGestureDetectorKt.m411dragjO51t88(r13, id, function2, c03721);
                        r14 = r13;
                        if (objM411dragjO51t88 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) objM411dragjO51t88).booleanValue()) {
                            changes = r14.getCurrentEvent().getChanges();
                            size = changes.size();
                            while (i < size) {
                                pointerInputChange2 = changes.get(i);
                                if (PointerEventKt.changedToUp(pointerInputChange2)) {
                                    pointerInputChange2.consume();
                                }
                            }
                            textDragObserver2.onStop();
                        } else {
                            textDragObserver2.onCancel();
                        }
                        return Unit.INSTANCE;
                    } catch (CancellationException e2) {
                        e = e2;
                        awaitPointerEventScope = textDragObserver3;
                        awaitPointerEventScope.onCancel();
                        throw e;
                    }
                case 2:
                    textDragObserver2 = (TextDragObserver) c03721.L$1;
                    AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) c03721.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM411dragjO51t88 = obj;
                    r14 = awaitPointerEventScope3;
                    if (((Boolean) objM411dragjO51t88).booleanValue()) {
                        changes = r14.getCurrentEvent().getChanges();
                        size = changes.size();
                        while (i < size) {
                            pointerInputChange2 = changes.get(i);
                            if (PointerEventKt.changedToUp(pointerInputChange2)) {
                                pointerInputChange2.consume();
                            }
                        }
                        textDragObserver2.onStop();
                    } else {
                        textDragObserver2.onCancel();
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e3) {
            e = e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0094 A[Catch: all -> 0x004b, TryCatch #2 {all -> 0x004b, blocks: (B:18:0x0046, B:30:0x008c, B:32:0x0094, B:34:0x00a5, B:36:0x00b3), top: B:75:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5 A[Catch: all -> 0x004b, TryCatch #2 {all -> 0x004b, blocks: (B:18:0x0046, B:30:0x008c, B:32:0x0094, B:34:0x00a5, B:36:0x00b3), top: B:75:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b3 A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #2 {all -> 0x004b, blocks: (B:18:0x0046, B:30:0x008c, B:32:0x0094, B:34:0x00a5, B:36:0x00b3), top: B:75:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0117 A[Catch: all -> 0x003b, TryCatch #3 {all -> 0x003b, blocks: (B:13:0x0035, B:55:0x010f, B:57:0x0117, B:59:0x0128, B:61:0x0136), top: B:77:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0128 A[Catch: all -> 0x003b, TryCatch #3 {all -> 0x003b, blocks: (B:13:0x0035, B:55:0x010f, B:57:0x0117, B:59:0x0128, B:61:0x0136), top: B:77:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0136 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #3 {all -> 0x003b, blocks: (B:13:0x0035, B:55:0x010f, B:57:0x0117, B:59:0x0128, B:61:0x0136), top: B:77:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:81:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00b6 A[SYNTHETIC] */
    public static final Object mouseSelectionBtf2(AwaitPointerEventScope $this$mouseSelectionBtf2, final MouseSelectionObserver observer, ClicksCounter clicksCounter, PointerEvent down, Continuation<? super Unit> continuation) throws Throwable {
        C03671 c03671;
        final SelectionAdjustment selectionAdjustment;
        Throwable th;
        MouseSelectionObserver observer2;
        Object objM411dragjO51t88;
        AwaitPointerEventScope $this$mouseSelectionBtf3;
        Throwable th2;
        MouseSelectionObserver observer3;
        Object objM411dragjO51t89;
        AwaitPointerEventScope $this$mouseSelectionBtf4;
        boolean shouldConsumeUp;
        List<PointerInputChange> changes;
        int index$iv;
        int size;
        PointerInputChange it;
        boolean shouldConsumeUp2;
        List<PointerInputChange> changes2;
        int index$iv2;
        int size2;
        PointerInputChange it2;
        if (continuation instanceof C03671) {
            c03671 = (C03671) continuation;
            if ((c03671.label & Integer.MIN_VALUE) != 0) {
                c03671.label -= Integer.MIN_VALUE;
            } else {
                c03671 = new C03671(continuation);
            }
        } else {
            c03671 = new C03671(continuation);
        }
        Object $result = c03671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c03671.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                PointerInputChange downChange = down.getChanges().get(0);
                if (TextFieldSelectionManager_androidKt.isShiftPressed(down)) {
                    boolean started = observer.mo1257onExtendk4lQ0M(downChange.getPosition());
                    if (started) {
                        try {
                            downChange.consume();
                            long id = downChange.getId();
                            Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                                    invoke2(pointerInputChange);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(PointerInputChange it3) {
                                    if (observer.mo1258onExtendDragk4lQ0M(it3.getPosition())) {
                                        it3.consume();
                                    }
                                }
                            };
                            c03671.L$0 = $this$mouseSelectionBtf2;
                            c03671.L$1 = observer;
                            c03671.label = 1;
                            objM411dragjO51t89 = DragGestureDetectorKt.m411dragjO51t88($this$mouseSelectionBtf2, id, function1, c03671);
                            if (objM411dragjO51t89 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$mouseSelectionBtf4 = $this$mouseSelectionBtf2;
                            observer3 = observer;
                            shouldConsumeUp = ((Boolean) objM411dragjO51t89).booleanValue();
                            if (shouldConsumeUp) {
                                changes = $this$mouseSelectionBtf4.getCurrentEvent().getChanges();
                                size = changes.size();
                                for (index$iv = 0; index$iv < size; index$iv++) {
                                    Object item$iv = changes.get(index$iv);
                                    it = (PointerInputChange) item$iv;
                                    if (PointerEventKt.changedToUp(it)) {
                                        it.consume();
                                    }
                                }
                            }
                            observer3.onDragDone();
                        } catch (Throwable th3) {
                            th2 = th3;
                            observer3 = observer;
                            observer3.onDragDone();
                            throw th2;
                        }
                    }
                } else {
                    switch (clicksCounter.getClicks()) {
                        case 1:
                            selectionAdjustment = SelectionAdjustment.INSTANCE.getNone();
                            break;
                        case 2:
                            selectionAdjustment = SelectionAdjustment.INSTANCE.getWord();
                            break;
                        default:
                            selectionAdjustment = SelectionAdjustment.INSTANCE.getParagraph();
                            break;
                    }
                    boolean started2 = observer.mo1259onStart3MmeM6k(downChange.getPosition(), selectionAdjustment);
                    if (started2) {
                        try {
                            downChange.consume();
                            long id2 = downChange.getId();
                            Function1<PointerInputChange, Unit> function2 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                                    invoke2(pointerInputChange);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(PointerInputChange it3) {
                                    if (observer.mo1256onDrag3MmeM6k(it3.getPosition(), selectionAdjustment)) {
                                        it3.consume();
                                    }
                                }
                            };
                            c03671.L$0 = $this$mouseSelectionBtf2;
                            c03671.L$1 = observer;
                            c03671.label = 2;
                            objM411dragjO51t88 = DragGestureDetectorKt.m411dragjO51t88($this$mouseSelectionBtf2, id2, function2, c03671);
                            if (objM411dragjO51t88 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$mouseSelectionBtf3 = $this$mouseSelectionBtf2;
                            observer2 = observer;
                            shouldConsumeUp2 = ((Boolean) objM411dragjO51t88).booleanValue();
                            if (shouldConsumeUp2) {
                                changes2 = $this$mouseSelectionBtf3.getCurrentEvent().getChanges();
                                size2 = changes2.size();
                                for (index$iv2 = 0; index$iv2 < size2; index$iv2++) {
                                    Object item$iv2 = changes2.get(index$iv2);
                                    it2 = (PointerInputChange) item$iv2;
                                    if (PointerEventKt.changedToUp(it2)) {
                                        it2.consume();
                                    }
                                }
                            }
                            observer2.onDragDone();
                        } catch (Throwable th4) {
                            th = th4;
                            observer2 = observer;
                            observer2.onDragDone();
                            throw th;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 1:
                observer3 = (MouseSelectionObserver) c03671.L$1;
                $this$mouseSelectionBtf4 = (AwaitPointerEventScope) c03671.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objM411dragjO51t89 = $result;
                    shouldConsumeUp = ((Boolean) objM411dragjO51t89).booleanValue();
                    if (shouldConsumeUp) {
                        changes = $this$mouseSelectionBtf4.getCurrentEvent().getChanges();
                        size = changes.size();
                        while (index$iv < size) {
                            Object item$iv3 = changes.get(index$iv);
                            it = (PointerInputChange) item$iv3;
                            if (PointerEventKt.changedToUp(it)) {
                                it.consume();
                            }
                        }
                    }
                    observer3.onDragDone();
                    return Unit.INSTANCE;
                } catch (Throwable th5) {
                    th2 = th5;
                    observer3.onDragDone();
                    throw th2;
                }
            case 2:
                observer2 = (MouseSelectionObserver) c03671.L$1;
                $this$mouseSelectionBtf3 = (AwaitPointerEventScope) c03671.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objM411dragjO51t88 = $result;
                    shouldConsumeUp2 = ((Boolean) objM411dragjO51t88).booleanValue();
                    if (shouldConsumeUp2) {
                        changes2 = $this$mouseSelectionBtf3.getCurrentEvent().getChanges();
                        size2 = changes2.size();
                        while (index$iv2 < size2) {
                            Object item$iv4 = changes2.get(index$iv2);
                            it2 = (PointerInputChange) item$iv4;
                            if (PointerEventKt.changedToUp(it2)) {
                                it2.consume();
                            }
                        }
                    }
                    observer2.onDragDone();
                    return Unit.INSTANCE;
                } catch (Throwable th6) {
                    th = th6;
                    observer2.onDragDone();
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x007b A[LOOP:0: B:19:0x0067->B:23:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:18:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object awaitDown(androidx.compose.ui.input.pointer.AwaitPointerEventScope r17, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerEvent> r18) {
        /*
            r0 = r18
            boolean r1 = r0 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt.AnonymousClass1
            if (r1 == 0) goto L16
            r1 = r0
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r1 = (androidx.compose.foundation.text.selection.SelectionGesturesKt.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L16
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            goto L1b
        L16:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r1 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            r1.<init>(r0)
        L1b:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            switch(r3) {
                case 0: goto L3c;
                case 1: goto L30;
                default: goto L27;
            }
        L27:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L30:
            java.lang.Object r3 = r1.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r3 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r3
            kotlin.ResultKt.throwOnFailure(r0)
            r5 = r3
            r3 = r2
            r2 = r1
            r1 = r0
            goto L57
        L3c:
            kotlin.ResultKt.throwOnFailure(r0)
            r3 = r17
        L42:
            androidx.compose.ui.input.pointer.PointerEventPass r5 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            r1.L$0 = r3
            r1.label = r4
            java.lang.Object r5 = r3.awaitPointerEvent(r5, r1)
            if (r5 != r2) goto L4f
            return r2
        L4f:
            r16 = r1
            r1 = r0
            r0 = r5
            r5 = r3
            r3 = r2
            r2 = r16
        L57:
            androidx.compose.ui.input.pointer.PointerEvent r0 = (androidx.compose.ui.input.pointer.PointerEvent) r0
            java.util.List r6 = r0.getChanges()
            r7 = 0
            r8 = 0
            r9 = 0
            int r10 = r6.size()
        L67:
            if (r9 >= r10) goto L7f
            java.lang.Object r11 = r6.get(r9)
            r12 = r11
            r13 = 0
            r14 = r12
            androidx.compose.ui.input.pointer.PointerInputChange r14 = (androidx.compose.ui.input.pointer.PointerInputChange) r14
            r15 = 0
            boolean r14 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDownIgnoreConsumed(r14)
            if (r14 != 0) goto L7b
            r10 = 0
            goto L81
        L7b:
            int r9 = r9 + 1
            goto L67
        L7f:
            r10 = r4
        L81:
            if (r10 == 0) goto L84
            return r0
        L84:
            r0 = r1
            r1 = r2
            r2 = r3
            r3 = r5
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGesturesKt.awaitDown(androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean distanceIsTolerable(ViewConfiguration viewConfiguration, PointerInputChange change1, PointerInputChange change2) {
        float slop = DragGestureDetectorKt.m414pointerSlopE8SPZFQ(viewConfiguration, change1.getType());
        return Offset.m3916getDistanceimpl(Offset.m3922minusMKHz9U(change1.getPosition(), change2.getPosition())) < slop;
    }

    public static final boolean isPrecisePointer(PointerEvent $this$isPrecisePointer) {
        List<PointerInputChange> changes = $this$isPrecisePointer.getChanges();
        int size = changes.size();
        for (int index$iv$iv = 0; index$iv$iv < size; index$iv$iv++) {
            Object item$iv$iv = changes.get(index$iv$iv);
            PointerInputChange it = (PointerInputChange) item$iv$iv;
            if (!PointerType.m5430equalsimpl0(it.getType(), PointerType.INSTANCE.m5435getMouseT8wyACA())) {
                return false;
            }
        }
        return true;
    }
}
