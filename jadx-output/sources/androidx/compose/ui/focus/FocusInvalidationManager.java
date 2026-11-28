package androidx.compose.ui.focus;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.NodeKind;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: FocusInvalidationManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000eJ%\u0010\u0013\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0015*\b\u0012\u0004\u0012\u0002H\u00150\t2\u0006\u0010\u0014\u001a\u0002H\u0015H\u0002¢\u0006\u0002\u0010\u0016R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/focus/FocusInvalidationManager;", "", "onRequestApplyChangesListener", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "invalidateOwnerFocusState", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "focusEventNodes", "Landroidx/collection/MutableScatterSet;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "focusPropertiesNodes", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "focusTargetNodes", "Landroidx/compose/ui/focus/FocusTargetNode;", "focusTargetsWithInvalidatedFocusEvents", "hasPendingInvalidation", "", "invalidateNodes", "scheduleInvalidation", "node", ExifInterface.GPS_DIRECTION_TRUE, "(Landroidx/collection/MutableScatterSet;Ljava/lang/Object;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FocusInvalidationManager {
    public static final int $stable = 8;
    private final Function0<Unit> invalidateOwnerFocusState;
    private final Function1<Function0<Unit>, Unit> onRequestApplyChangesListener;
    private final MutableScatterSet<FocusTargetNode> focusTargetNodes = ScatterSetKt.mutableScatterSetOf();
    private final MutableScatterSet<FocusEventModifierNode> focusEventNodes = ScatterSetKt.mutableScatterSetOf();
    private final MutableScatterSet<FocusPropertiesModifierNode> focusPropertiesNodes = ScatterSetKt.mutableScatterSetOf();
    private final MutableScatterSet<FocusTargetNode> focusTargetsWithInvalidatedFocusEvents = ScatterSetKt.mutableScatterSetOf();

    /* JADX WARN: Multi-variable type inference failed */
    public FocusInvalidationManager(Function1<? super Function0<Unit>, Unit> function1, Function0<Unit> function0) {
        this.onRequestApplyChangesListener = function1;
        this.invalidateOwnerFocusState = function0;
    }

    public final void scheduleInvalidation(FocusTargetNode node) {
        scheduleInvalidation(this.focusTargetNodes, node);
    }

    public final void scheduleInvalidation(FocusEventModifierNode node) {
        scheduleInvalidation(this.focusEventNodes, node);
    }

    public final void scheduleInvalidation(FocusPropertiesModifierNode node) {
        scheduleInvalidation(this.focusPropertiesNodes, node);
    }

    public final boolean hasPendingInvalidation() {
        return this.focusTargetNodes.isNotEmpty() || this.focusPropertiesNodes.isNotEmpty() || this.focusEventNodes.isNotEmpty();
    }

    private final <T> void scheduleInvalidation(MutableScatterSet<T> mutableScatterSet, T t) {
        if (mutableScatterSet.add(t) && this.focusTargetNodes.get_size() + this.focusEventNodes.get_size() + this.focusPropertiesNodes.get_size() == 1) {
            this.onRequestApplyChangesListener.invoke(new AnonymousClass1(this));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.focus.FocusInvalidationManager$scheduleInvalidation$1, reason: invalid class name */
    /* JADX INFO: compiled from: FocusInvalidationManager.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass1(Object obj) {
            super(0, obj, FocusInvalidationManager.class, "invalidateNodes", "invalidateNodes()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((FocusInvalidationManager) this.receiver).invalidateNodes();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateNodes() {
        char c;
        long j;
        ScatterSet this_$iv;
        int $i$f$forEach;
        ScatterSet this_$iv2;
        int $i$f$forEach2;
        int j$iv$iv;
        Object[] k$iv;
        ScatterSet this_$iv$iv;
        int $i$f$forEachIndex;
        int j$iv$iv2;
        Object[] k$iv2;
        ScatterSet this_$iv$iv2;
        int $i$f$forEachIndex2;
        FocusStateImpl focusState;
        FocusStateImpl focusState2;
        Modifier.Node child$iv$iv;
        Modifier.Node branch$iv$iv;
        Modifier.Node node;
        int $i$f$forEachIndex3;
        Modifier.Node node2;
        ScatterSet this_$iv3;
        int $i$f$forEach3;
        Object[] k$iv3;
        ScatterSet this_$iv4;
        int $i$f$forEach4;
        Object[] k$iv4;
        Modifier.Node branch$iv$iv2;
        Modifier.Node node3;
        ScatterSet this_$iv5;
        int $i$f$forEach5;
        Object[] k$iv5;
        int $i$f$forEach6;
        MutableVector mutableVector;
        ScatterSet this_$iv6 = this.focusPropertiesNodes;
        int $i$f$forEach7 = 0;
        Object[] k$iv6 = this_$iv6.elements;
        long[] m$iv$iv = this_$iv6.metadata;
        int lastIndex$iv$iv = m$iv$iv.length - 2;
        int i$iv$iv = 0;
        char c2 = 7;
        if (0 <= lastIndex$iv$iv) {
            while (true) {
                long slot$iv$iv = m$iv$iv[i$iv$iv];
                j = 255;
                if ((((~slot$iv$iv) << c2) & slot$iv$iv & (-9187201950435737472L)) != -9187201950435737472L) {
                    int bitCount$iv$iv = 8 - ((~(i$iv$iv - lastIndex$iv$iv)) >>> 31);
                    int j$iv$iv3 = 0;
                    while (j$iv$iv3 < bitCount$iv$iv) {
                        long value$iv$iv$iv = slot$iv$iv & 255;
                        if (value$iv$iv$iv < 128) {
                            int index$iv$iv = (i$iv$iv << 3) + j$iv$iv3;
                            DelegatableNode it = (FocusPropertiesModifierNode) k$iv6[index$iv$iv];
                            if (it.getNode().getIsAttached()) {
                                DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv = it;
                                int iM5722constructorimpl = NodeKind.m5722constructorimpl(1024);
                                Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv.getNode();
                                MutableVector mutableVector2 = null;
                                Modifier.Node nodePop = $this$dispatchForKind_u2d6rFNWt0$iv$iv;
                                while (nodePop != null) {
                                    if (nodePop instanceof FocusTargetNode) {
                                        FocusTargetNode focusTarget = (FocusTargetNode) nodePop;
                                        this_$iv5 = this_$iv6;
                                        this.focusTargetNodes.add(focusTarget);
                                        $i$f$forEach5 = $i$f$forEach7;
                                        k$iv5 = k$iv6;
                                    } else {
                                        this_$iv5 = this_$iv6;
                                        Modifier.Node this_$iv$iv$iv = nodePop;
                                        if (((this_$iv$iv$iv.getKindSet() & iM5722constructorimpl) != 0) && (nodePop instanceof DelegatingNode)) {
                                            int count$iv$iv = 0;
                                            DelegatingNode this_$iv$iv$iv2 = (DelegatingNode) nodePop;
                                            Modifier.Node node$iv$iv$iv = this_$iv$iv$iv2.getDelegate();
                                            while (node$iv$iv$iv != null) {
                                                Modifier.Node next$iv$iv = node$iv$iv$iv;
                                                if ((next$iv$iv.getKindSet() & iM5722constructorimpl) != 0) {
                                                    count$iv$iv++;
                                                    $i$f$forEach6 = $i$f$forEach7;
                                                    if (count$iv$iv == 1) {
                                                        nodePop = next$iv$iv;
                                                        k$iv6 = k$iv6;
                                                    } else {
                                                        if (mutableVector2 == null) {
                                                            Object[] k$iv7 = new Modifier.Node[16];
                                                            mutableVector = new MutableVector(k$iv7, 0);
                                                        } else {
                                                            mutableVector = mutableVector2;
                                                        }
                                                        Modifier.Node theNode$iv$iv = nodePop;
                                                        if (theNode$iv$iv != null) {
                                                            if (mutableVector != null) {
                                                                Boolean.valueOf(mutableVector.add(theNode$iv$iv));
                                                            }
                                                            nodePop = null;
                                                        }
                                                        if (mutableVector != null) {
                                                            Boolean.valueOf(mutableVector.add(next$iv$iv));
                                                        }
                                                        mutableVector2 = mutableVector;
                                                        count$iv$iv = count$iv$iv;
                                                    }
                                                } else {
                                                    $i$f$forEach6 = $i$f$forEach7;
                                                    k$iv6 = k$iv6;
                                                }
                                                node$iv$iv$iv = node$iv$iv$iv.getChild();
                                                $i$f$forEach7 = $i$f$forEach6;
                                                k$iv6 = k$iv6;
                                            }
                                            $i$f$forEach5 = $i$f$forEach7;
                                            k$iv5 = k$iv6;
                                            if (count$iv$iv == 1) {
                                                this_$iv6 = this_$iv5;
                                                $i$f$forEach7 = $i$f$forEach5;
                                                k$iv6 = k$iv5;
                                            }
                                        } else {
                                            $i$f$forEach5 = $i$f$forEach7;
                                            k$iv5 = k$iv6;
                                        }
                                    }
                                    nodePop = DelegatableNodeKt.pop(mutableVector2);
                                    this_$iv6 = this_$iv5;
                                    $i$f$forEach7 = $i$f$forEach5;
                                    k$iv6 = k$iv5;
                                }
                                this_$iv4 = this_$iv6;
                                $i$f$forEach4 = $i$f$forEach7;
                                k$iv4 = k$iv6;
                                if (!$this$visitSelfAndChildren_u2d6rFNWt0$iv.getNode().getIsAttached()) {
                                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                                }
                                MutableVector branches$iv$iv = new MutableVector(new Modifier.Node[16], 0);
                                Modifier.Node child$iv$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv.getNode().getChild();
                                if (child$iv$iv2 == null) {
                                    DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, $this$visitSelfAndChildren_u2d6rFNWt0$iv.getNode());
                                } else {
                                    branches$iv$iv.add(child$iv$iv2);
                                }
                                while (branches$iv$iv.isNotEmpty()) {
                                    MutableVector this_$iv$iv$iv3 = branches$iv$iv;
                                    Modifier.Node branch$iv$iv3 = (Modifier.Node) branches$iv$iv.removeAt(this_$iv$iv$iv3.getSize() - 1);
                                    if ((branch$iv$iv3.getAggregateChildKindSet() & iM5722constructorimpl) == 0) {
                                        DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, branch$iv$iv3);
                                    } else {
                                        for (Modifier.Node node$iv$iv = branch$iv$iv3; node$iv$iv != null; node$iv$iv = node$iv$iv.getChild()) {
                                            if ((node$iv$iv.getKindSet() & iM5722constructorimpl) != 0) {
                                                Modifier.Node it$iv = node$iv$iv;
                                                MutableVector mutableVector3 = null;
                                                MutableVector branches$iv$iv2 = branches$iv$iv;
                                                Modifier.Node nodePop2 = it$iv;
                                                while (nodePop2 != null) {
                                                    child$iv$iv2 = child$iv$iv2;
                                                    if (nodePop2 instanceof FocusTargetNode) {
                                                        FocusTargetNode focusTarget2 = (FocusTargetNode) nodePop2;
                                                        branch$iv$iv2 = branch$iv$iv3;
                                                        this.focusTargetNodes.add(focusTarget2);
                                                    } else {
                                                        branch$iv$iv2 = branch$iv$iv3;
                                                        Modifier.Node this_$iv$iv$iv4 = nodePop2;
                                                        if (((this_$iv$iv$iv4.getKindSet() & iM5722constructorimpl) != 0) && (nodePop2 instanceof DelegatingNode)) {
                                                            int count$iv$iv2 = 0;
                                                            DelegatingNode this_$iv$iv$iv5 = (DelegatingNode) nodePop2;
                                                            Modifier.Node node$iv$iv$iv2 = this_$iv$iv$iv5.getDelegate();
                                                            while (node$iv$iv$iv2 != null) {
                                                                Modifier.Node next$iv$iv2 = node$iv$iv$iv2;
                                                                if ((next$iv$iv2.getKindSet() & iM5722constructorimpl) != 0) {
                                                                    count$iv$iv2++;
                                                                    Modifier.Node node4 = nodePop2;
                                                                    if (count$iv$iv2 == 1) {
                                                                        this_$iv$iv$iv5 = this_$iv$iv$iv5;
                                                                        node3 = next$iv$iv2;
                                                                    } else {
                                                                        MutableVector mutableVector4 = mutableVector3 == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector3;
                                                                        if (node4 != null) {
                                                                            if (mutableVector4 != null) {
                                                                                Boolean.valueOf(mutableVector4.add(node4));
                                                                            }
                                                                            node3 = null;
                                                                        } else {
                                                                            node3 = node4;
                                                                        }
                                                                        if (mutableVector4 != null) {
                                                                            Boolean.valueOf(mutableVector4.add(next$iv$iv2));
                                                                        }
                                                                        mutableVector3 = mutableVector4;
                                                                        count$iv$iv2 = count$iv$iv2;
                                                                    }
                                                                } else {
                                                                    this_$iv$iv$iv5 = this_$iv$iv$iv5;
                                                                    node3 = nodePop2;
                                                                }
                                                                node$iv$iv$iv2 = node$iv$iv$iv2.getChild();
                                                                nodePop2 = node3;
                                                                this_$iv$iv$iv5 = this_$iv$iv$iv5;
                                                            }
                                                            Modifier.Node node5 = nodePop2;
                                                            if (count$iv$iv2 == 1) {
                                                                branch$iv$iv3 = branch$iv$iv2;
                                                                nodePop2 = node5;
                                                            }
                                                        }
                                                    }
                                                    nodePop2 = DelegatableNodeKt.pop(mutableVector3);
                                                    branch$iv$iv3 = branch$iv$iv2;
                                                }
                                                branches$iv$iv = branches$iv$iv2;
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                this_$iv4 = this_$iv6;
                                $i$f$forEach4 = $i$f$forEach7;
                                k$iv4 = k$iv6;
                            }
                        } else {
                            this_$iv4 = this_$iv6;
                            $i$f$forEach4 = $i$f$forEach7;
                            k$iv4 = k$iv6;
                        }
                        slot$iv$iv >>= 8;
                        j$iv$iv3++;
                        c2 = c2;
                        this_$iv6 = this_$iv4;
                        $i$f$forEach7 = $i$f$forEach4;
                        k$iv6 = k$iv4;
                    }
                    this_$iv3 = this_$iv6;
                    $i$f$forEach3 = $i$f$forEach7;
                    k$iv3 = k$iv6;
                    c = c2;
                    if (bitCount$iv$iv != 8) {
                        break;
                    }
                } else {
                    this_$iv3 = this_$iv6;
                    $i$f$forEach3 = $i$f$forEach7;
                    k$iv3 = k$iv6;
                    c = c2;
                }
                if (i$iv$iv == lastIndex$iv$iv) {
                    break;
                }
                i$iv$iv++;
                c2 = c;
                this_$iv6 = this_$iv3;
                $i$f$forEach7 = $i$f$forEach3;
                k$iv6 = k$iv3;
            }
        } else {
            c = 7;
            j = 255;
        }
        this.focusPropertiesNodes.clear();
        ScatterSet this_$iv7 = this.focusEventNodes;
        int $i$f$forEach8 = 0;
        Object[] k$iv8 = this_$iv7.elements;
        ScatterSet this_$iv$iv3 = this_$iv7;
        int $i$f$forEachIndex4 = 0;
        long[] m$iv$iv2 = this_$iv$iv3.metadata;
        int lastIndex$iv$iv2 = m$iv$iv2.length - 2;
        int i$iv$iv2 = 0;
        if (0 <= lastIndex$iv$iv2) {
            while (true) {
                long slot$iv$iv2 = m$iv$iv2[i$iv$iv2];
                ScatterSet this_$iv8 = this_$iv7;
                int $i$f$forEach9 = $i$f$forEach8;
                if ((((~slot$iv$iv2) << c) & slot$iv$iv2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int bitCount$iv$iv2 = 8 - ((~(i$iv$iv2 - lastIndex$iv$iv2)) >>> 31);
                    int j$iv$iv4 = 0;
                    while (j$iv$iv4 < bitCount$iv$iv2) {
                        long value$iv$iv$iv2 = slot$iv$iv2 & j;
                        if (value$iv$iv$iv2 < 128) {
                            int index$iv$iv2 = (i$iv$iv2 << 3) + j$iv$iv4;
                            j$iv$iv2 = j$iv$iv4;
                            FocusEventModifierNode focusEventNode = (FocusEventModifierNode) k$iv8[index$iv$iv2];
                            if (focusEventNode.getNode().getIsAttached()) {
                                k$iv2 = k$iv8;
                                boolean aggregatedNode = false;
                                FocusTargetNode focusTargetNode = null;
                                FocusEventModifierNode $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = focusEventNode;
                                int iM5722constructorimpl2 = NodeKind.m5722constructorimpl(1024);
                                Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2.getNode();
                                MutableVector mutableVector5 = null;
                                boolean requiresUpdate = true;
                                Modifier.Node nodePop3 = $this$dispatchForKind_u2d6rFNWt0$iv$iv2;
                                while (nodePop3 != null) {
                                    this_$iv$iv3 = this_$iv$iv3;
                                    if (nodePop3 instanceof FocusTargetNode) {
                                        FocusTargetNode it2 = (FocusTargetNode) nodePop3;
                                        if (focusTargetNode != null) {
                                            aggregatedNode = true;
                                        }
                                        focusTargetNode = it2;
                                        $i$f$forEachIndex3 = $i$f$forEachIndex4;
                                        if (this.focusTargetNodes.contains(it2)) {
                                            requiresUpdate = false;
                                            this.focusTargetsWithInvalidatedFocusEvents.add(it2);
                                        }
                                    } else {
                                        $i$f$forEachIndex3 = $i$f$forEachIndex4;
                                        Modifier.Node this_$iv$iv$iv6 = nodePop3;
                                        if (((this_$iv$iv$iv6.getKindSet() & iM5722constructorimpl2) != 0) && (nodePop3 instanceof DelegatingNode)) {
                                            int count$iv$iv3 = 0;
                                            DelegatingNode this_$iv$iv$iv7 = (DelegatingNode) nodePop3;
                                            Modifier.Node node$iv$iv$iv3 = this_$iv$iv$iv7.getDelegate();
                                            while (node$iv$iv$iv3 != null) {
                                                Modifier.Node next$iv$iv3 = node$iv$iv$iv3;
                                                if ((next$iv$iv3.getKindSet() & iM5722constructorimpl2) != 0) {
                                                    count$iv$iv3++;
                                                    Modifier.Node node6 = nodePop3;
                                                    if (count$iv$iv3 == 1) {
                                                        this_$iv$iv$iv7 = this_$iv$iv$iv7;
                                                        node2 = next$iv$iv3;
                                                    } else {
                                                        MutableVector mutableVector6 = mutableVector5 == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector5;
                                                        if (node6 != null) {
                                                            if (mutableVector6 != null) {
                                                                Boolean.valueOf(mutableVector6.add(node6));
                                                            }
                                                            node2 = null;
                                                        } else {
                                                            node2 = node6;
                                                        }
                                                        if (mutableVector6 != null) {
                                                            Boolean.valueOf(mutableVector6.add(next$iv$iv3));
                                                        }
                                                        mutableVector5 = mutableVector6;
                                                        count$iv$iv3 = count$iv$iv3;
                                                    }
                                                } else {
                                                    this_$iv$iv$iv7 = this_$iv$iv$iv7;
                                                    node2 = nodePop3;
                                                }
                                                node$iv$iv$iv3 = node$iv$iv$iv3.getChild();
                                                nodePop3 = node2;
                                                this_$iv$iv$iv7 = this_$iv$iv$iv7;
                                            }
                                            Modifier.Node node7 = nodePop3;
                                            if (count$iv$iv3 == 1) {
                                                $i$f$forEachIndex4 = $i$f$forEachIndex3;
                                                nodePop3 = node7;
                                            }
                                        }
                                    }
                                    nodePop3 = DelegatableNodeKt.pop(mutableVector5);
                                    $i$f$forEachIndex4 = $i$f$forEachIndex3;
                                }
                                this_$iv$iv2 = this_$iv$iv3;
                                $i$f$forEachIndex2 = $i$f$forEachIndex4;
                                if (!$this$visitSelfAndChildren_u2d6rFNWt0$iv2.getNode().getIsAttached()) {
                                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                                }
                                MutableVector branches$iv$iv3 = new MutableVector(new Modifier.Node[16], 0);
                                Modifier.Node child$iv$iv3 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2.getNode().getChild();
                                if (child$iv$iv3 == null) {
                                    DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv3, $this$visitSelfAndChildren_u2d6rFNWt0$iv2.getNode());
                                } else {
                                    branches$iv$iv3.add(child$iv$iv3);
                                }
                                while (branches$iv$iv3.isNotEmpty()) {
                                    MutableVector this_$iv$iv$iv8 = branches$iv$iv3;
                                    Modifier.Node branch$iv$iv4 = (Modifier.Node) branches$iv$iv3.removeAt(this_$iv$iv$iv8.getSize() - 1);
                                    if ((branch$iv$iv4.getAggregateChildKindSet() & iM5722constructorimpl2) == 0) {
                                        DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv3, branch$iv$iv4);
                                        child$iv$iv = child$iv$iv3;
                                    } else {
                                        Modifier.Node node$iv$iv2 = branch$iv$iv4;
                                        while (true) {
                                            if (node$iv$iv2 == null) {
                                                child$iv$iv = child$iv$iv3;
                                            } else {
                                                if ((node$iv$iv2.getKindSet() & iM5722constructorimpl2) != 0) {
                                                    Modifier.Node it$iv2 = node$iv$iv2;
                                                    MutableVector mutableVector7 = null;
                                                    Modifier.Node child$iv$iv4 = child$iv$iv3;
                                                    Modifier.Node child$iv$iv5 = it$iv2;
                                                    while (child$iv$iv5 != null) {
                                                        branches$iv$iv3 = branches$iv$iv3;
                                                        if (child$iv$iv5 instanceof FocusTargetNode) {
                                                            FocusTargetNode it3 = (FocusTargetNode) child$iv$iv5;
                                                            if (focusTargetNode != null) {
                                                                aggregatedNode = true;
                                                            }
                                                            focusTargetNode = it3;
                                                            branch$iv$iv = branch$iv$iv4;
                                                            if (this.focusTargetNodes.contains(it3)) {
                                                                requiresUpdate = false;
                                                                this.focusTargetsWithInvalidatedFocusEvents.add(it3);
                                                            }
                                                        } else {
                                                            branch$iv$iv = branch$iv$iv4;
                                                            Modifier.Node this_$iv$iv$iv9 = child$iv$iv5;
                                                            if (((this_$iv$iv$iv9.getKindSet() & iM5722constructorimpl2) != 0) && (child$iv$iv5 instanceof DelegatingNode)) {
                                                                int count$iv$iv4 = 0;
                                                                DelegatingNode this_$iv$iv$iv10 = (DelegatingNode) child$iv$iv5;
                                                                Modifier.Node node$iv$iv$iv4 = this_$iv$iv$iv10.getDelegate();
                                                                while (node$iv$iv$iv4 != null) {
                                                                    Modifier.Node next$iv$iv4 = node$iv$iv$iv4;
                                                                    if ((next$iv$iv4.getKindSet() & iM5722constructorimpl2) != 0) {
                                                                        count$iv$iv4++;
                                                                        node = child$iv$iv5;
                                                                        if (count$iv$iv4 == 1) {
                                                                            node = next$iv$iv4;
                                                                            this_$iv$iv$iv10 = this_$iv$iv$iv10;
                                                                        } else {
                                                                            MutableVector mutableVector8 = mutableVector7 == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector7;
                                                                            if (node != null) {
                                                                                if (mutableVector8 != null) {
                                                                                    Boolean.valueOf(mutableVector8.add(node));
                                                                                }
                                                                                node = null;
                                                                            }
                                                                            if (mutableVector8 != null) {
                                                                                Boolean.valueOf(mutableVector8.add(next$iv$iv4));
                                                                            }
                                                                            mutableVector7 = mutableVector8;
                                                                            count$iv$iv4 = count$iv$iv4;
                                                                        }
                                                                    } else {
                                                                        node = child$iv$iv5;
                                                                        this_$iv$iv$iv10 = this_$iv$iv$iv10;
                                                                    }
                                                                    node$iv$iv$iv4 = node$iv$iv$iv4.getChild();
                                                                    child$iv$iv5 = node;
                                                                    this_$iv$iv$iv10 = this_$iv$iv$iv10;
                                                                }
                                                                Modifier.Node node8 = child$iv$iv5;
                                                                if (count$iv$iv4 == 1) {
                                                                    branch$iv$iv4 = branch$iv$iv;
                                                                    child$iv$iv5 = node8;
                                                                }
                                                            }
                                                        }
                                                        child$iv$iv5 = DelegatableNodeKt.pop(mutableVector7);
                                                        branch$iv$iv4 = branch$iv$iv;
                                                    }
                                                    child$iv$iv3 = child$iv$iv4;
                                                    break;
                                                }
                                                node$iv$iv2 = node$iv$iv2.getChild();
                                                child$iv$iv3 = child$iv$iv3;
                                            }
                                        }
                                    }
                                    child$iv$iv3 = child$iv$iv;
                                    branches$iv$iv3 = branches$iv$iv3;
                                }
                                if (requiresUpdate) {
                                    if (aggregatedNode) {
                                        focusState2 = FocusEventModifierNodeKt.getFocusState(focusEventNode);
                                    } else {
                                        if (focusTargetNode == null || (focusState = focusTargetNode.getFocusState()) == null) {
                                            focusState = FocusStateImpl.Inactive;
                                        }
                                        focusState2 = focusState;
                                    }
                                    focusEventNode.onFocusEvent(focusState2);
                                }
                            } else {
                                k$iv2 = k$iv8;
                                focusEventNode.onFocusEvent(FocusStateImpl.Inactive);
                                this_$iv$iv2 = this_$iv$iv3;
                                $i$f$forEachIndex2 = $i$f$forEachIndex4;
                            }
                        } else {
                            j$iv$iv2 = j$iv$iv4;
                            k$iv2 = k$iv8;
                            this_$iv$iv2 = this_$iv$iv3;
                            $i$f$forEachIndex2 = $i$f$forEachIndex4;
                        }
                        slot$iv$iv2 >>= 8;
                        j$iv$iv4 = j$iv$iv2 + 1;
                        k$iv8 = k$iv2;
                        this_$iv$iv3 = this_$iv$iv2;
                        $i$f$forEachIndex4 = $i$f$forEachIndex2;
                    }
                    k$iv = k$iv8;
                    this_$iv$iv = this_$iv$iv3;
                    $i$f$forEachIndex = $i$f$forEachIndex4;
                    if (bitCount$iv$iv2 != 8) {
                        break;
                    }
                } else {
                    k$iv = k$iv8;
                    this_$iv$iv = this_$iv$iv3;
                    $i$f$forEachIndex = $i$f$forEachIndex4;
                }
                if (i$iv$iv2 == lastIndex$iv$iv2) {
                    break;
                }
                i$iv$iv2++;
                this_$iv7 = this_$iv8;
                $i$f$forEach8 = $i$f$forEach9;
                k$iv8 = k$iv;
                this_$iv$iv3 = this_$iv$iv;
                $i$f$forEachIndex4 = $i$f$forEachIndex;
            }
        }
        this.focusEventNodes.clear();
        ScatterSet this_$iv9 = this.focusTargetNodes;
        int $i$f$forEach10 = 0;
        Object[] k$iv9 = this_$iv9.elements;
        long[] m$iv$iv3 = this_$iv9.metadata;
        int lastIndex$iv$iv3 = m$iv$iv3.length - 2;
        int i$iv$iv3 = 0;
        if (0 <= lastIndex$iv$iv3) {
            while (true) {
                long slot$iv$iv3 = m$iv$iv3[i$iv$iv3];
                Object[] k$iv10 = k$iv9;
                if ((((~slot$iv$iv3) << c) & slot$iv$iv3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int bitCount$iv$iv3 = 8 - ((~(i$iv$iv3 - lastIndex$iv$iv3)) >>> 31);
                    int j$iv$iv5 = 0;
                    while (j$iv$iv5 < bitCount$iv$iv3) {
                        long value$iv$iv$iv3 = slot$iv$iv3 & j;
                        if (value$iv$iv$iv3 < 128) {
                            int index$iv$iv3 = (i$iv$iv3 << 3) + j$iv$iv5;
                            this_$iv2 = this_$iv9;
                            FocusTargetNode it4 = (FocusTargetNode) k$iv10[index$iv$iv3];
                            if (it4.getIsAttached()) {
                                $i$f$forEach2 = $i$f$forEach10;
                                FocusStateImpl preInvalidationState = it4.getFocusState();
                                it4.invalidateFocus$ui_release();
                                j$iv$iv = j$iv$iv5;
                                if (preInvalidationState != it4.getFocusState() || this.focusTargetsWithInvalidatedFocusEvents.contains(it4)) {
                                    FocusEventModifierNodeKt.refreshFocusEventNodes(it4);
                                }
                            } else {
                                $i$f$forEach2 = $i$f$forEach10;
                                j$iv$iv = j$iv$iv5;
                            }
                        } else {
                            this_$iv2 = this_$iv9;
                            $i$f$forEach2 = $i$f$forEach10;
                            j$iv$iv = j$iv$iv5;
                        }
                        slot$iv$iv3 >>= 8;
                        j$iv$iv5 = j$iv$iv + 1;
                        this_$iv9 = this_$iv2;
                        $i$f$forEach10 = $i$f$forEach2;
                    }
                    this_$iv = this_$iv9;
                    $i$f$forEach = $i$f$forEach10;
                    if (bitCount$iv$iv3 != 8) {
                        break;
                    }
                } else {
                    this_$iv = this_$iv9;
                    $i$f$forEach = $i$f$forEach10;
                }
                if (i$iv$iv3 == lastIndex$iv$iv3) {
                    break;
                }
                i$iv$iv3++;
                k$iv9 = k$iv10;
                this_$iv9 = this_$iv;
                $i$f$forEach10 = $i$f$forEach;
            }
        }
        this.focusTargetNodes.clear();
        this.focusTargetsWithInvalidatedFocusEvents.clear();
        this.invalidateOwnerFocusState.invoke();
        boolean value$iv = this.focusPropertiesNodes.isEmpty();
        if (!value$iv) {
            InlineClassHelperKt.throwIllegalStateException("Unprocessed FocusProperties nodes");
        }
        boolean value$iv2 = this.focusEventNodes.isEmpty();
        if (!value$iv2) {
            InlineClassHelperKt.throwIllegalStateException("Unprocessed FocusEvent nodes");
        }
        boolean value$iv3 = this.focusTargetNodes.isEmpty();
        if (value$iv3) {
            return;
        }
        InlineClassHelperKt.throwIllegalStateException("Unprocessed FocusTarget nodes");
    }
}
