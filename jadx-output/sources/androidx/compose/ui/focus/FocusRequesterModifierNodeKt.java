package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.PinnableContainer;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.NodeKind;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: FocusRequesterModifierNode.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0002H\u0000\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0007\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0007¨\u0006\t"}, d2 = {"captureFocus", "", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "freeFocus", "pinFocusedChild", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "requestFocus", "restoreFocusedChild", "saveFocusedChild", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FocusRequesterModifierNodeKt {
    public static final boolean requestFocus(FocusRequesterModifierNode $this$requestFocus) {
        int i;
        DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv;
        int type$iv;
        FocusRequesterModifierNode $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$requestFocus;
        int type$iv2 = NodeKind.m5722constructorimpl(1024);
        int i2 = 0;
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2.getNode();
        MutableVector mutableVector = null;
        Modifier.Node nodePop = $this$dispatchForKind_u2d6rFNWt0$iv$iv;
        while (true) {
            boolean z = false;
            int i3 = 1;
            if (nodePop == null) {
                DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv3 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                int type$iv3 = type$iv2;
                int mask$iv$iv = type$iv3;
                DelegatableNode $this$visitChildren$iv$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv3;
                if (!$this$visitChildren$iv$iv.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                }
                MutableVector branches$iv$iv = new MutableVector(new Modifier.Node[16], 0);
                Modifier.Node child$iv$iv = $this$visitChildren$iv$iv.getNode().getChild();
                if (child$iv$iv == null) {
                    DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, $this$visitChildren$iv$iv.getNode());
                } else {
                    branches$iv$iv.add(child$iv$iv);
                }
                while (branches$iv$iv.isNotEmpty()) {
                    Modifier.Node branch$iv$iv = (Modifier.Node) branches$iv$iv.removeAt(branches$iv$iv.getSize() - 1);
                    if ((branch$iv$iv.getAggregateChildKindSet() & mask$iv$iv) != 0) {
                        Modifier.Node node$iv$iv = branch$iv$iv;
                        while (true) {
                            if (node$iv$iv == null) {
                                z = false;
                                break;
                            }
                            if ((node$iv$iv.getKindSet() & mask$iv$iv) != 0) {
                                Modifier.Node it$iv = node$iv$iv;
                                MutableVector mutableVector2 = null;
                                Modifier.Node this_$iv$iv$iv = it$iv;
                                while (this_$iv$iv$iv != null) {
                                    if (this_$iv$iv$iv instanceof FocusTargetNode) {
                                        FocusTargetNode focusTarget = (FocusTargetNode) this_$iv$iv$iv;
                                        if (focusTarget.fetchFocusProperties$ui_release().getCanFocus()) {
                                            return FocusTransactionsKt.requestFocus(focusTarget);
                                        }
                                        int mask$iv$iv2 = FocusDirection.INSTANCE.m3837getEnterdhqQ8s();
                                        return TwoDimensionalFocusSearchKt.m3879findChildCorrespondingToFocusEnterOMvw8(focusTarget, mask$iv$iv2, new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.focus.FocusRequesterModifierNodeKt$requestFocus$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Boolean invoke(FocusTargetNode it) {
                                                return Boolean.valueOf(FocusTransactionsKt.requestFocus(it));
                                            }
                                        });
                                    }
                                    mask$iv$iv = mask$iv$iv;
                                    $this$visitChildren$iv$iv = $this$visitChildren$iv$iv;
                                    if (((this_$iv$iv$iv.getKindSet() & type$iv3) != 0 ? true : z) && (this_$iv$iv$iv instanceof DelegatingNode)) {
                                        int count$iv$iv = 0;
                                        DelegatingNode this_$iv$iv$iv2 = (DelegatingNode) this_$iv$iv$iv;
                                        Modifier.Node node$iv$iv$iv = this_$iv$iv$iv2.getDelegate();
                                        while (node$iv$iv$iv != null) {
                                            Modifier.Node next$iv$iv = node$iv$iv$iv;
                                            if ((next$iv$iv.getKindSet() & type$iv3) != 0 ? true : z) {
                                                count$iv$iv++;
                                                if (count$iv$iv == 1) {
                                                    this_$iv$iv$iv = next$iv$iv;
                                                    this_$iv$iv$iv2 = this_$iv$iv$iv2;
                                                    i2 = i2;
                                                } else {
                                                    mutableVector2 = mutableVector2 == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector2;
                                                    Modifier.Node theNode$iv$iv = this_$iv$iv$iv;
                                                    if (theNode$iv$iv != null) {
                                                        if (mutableVector2 != null) {
                                                            mutableVector2.add(theNode$iv$iv);
                                                        }
                                                        this_$iv$iv$iv = null;
                                                    }
                                                    if (mutableVector2 != null) {
                                                        mutableVector2.add(next$iv$iv);
                                                    }
                                                    count$iv$iv = count$iv$iv;
                                                }
                                            } else {
                                                this_$iv$iv$iv2 = this_$iv$iv$iv2;
                                                i2 = i2;
                                            }
                                            node$iv$iv$iv = node$iv$iv$iv.getChild();
                                            this_$iv$iv$iv2 = this_$iv$iv$iv2;
                                            i2 = i2;
                                            z = false;
                                        }
                                        i = i2;
                                        if (count$iv$iv == 1) {
                                            i2 = i;
                                            z = false;
                                        } else {
                                            this_$iv$iv$iv = DelegatableNodeKt.pop(mutableVector2);
                                            i2 = i;
                                            z = false;
                                        }
                                    } else {
                                        i = i2;
                                        this_$iv$iv$iv = DelegatableNodeKt.pop(mutableVector2);
                                        i2 = i;
                                        z = false;
                                    }
                                }
                                z = false;
                                break;
                            }
                            node$iv$iv = node$iv$iv.getChild();
                            z = false;
                        }
                    } else {
                        DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, branch$iv$iv);
                    }
                }
                return false;
            }
            if (nodePop instanceof FocusTargetNode) {
                FocusTargetNode focusTarget2 = (FocusTargetNode) nodePop;
                return focusTarget2.fetchFocusProperties$ui_release().getCanFocus() ? FocusTransactionsKt.requestFocus(focusTarget2) : TwoDimensionalFocusSearchKt.m3879findChildCorrespondingToFocusEnterOMvw8(focusTarget2, FocusDirection.INSTANCE.m3837getEnterdhqQ8s(), new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.focus.FocusRequesterModifierNodeKt$requestFocus$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(FocusTargetNode it) {
                        return Boolean.valueOf(FocusTransactionsKt.requestFocus(it));
                    }
                });
            }
            Modifier.Node this_$iv$iv$iv3 = nodePop;
            if (((this_$iv$iv$iv3.getKindSet() & type$iv2) != 0) && (nodePop instanceof DelegatingNode)) {
                int count$iv$iv2 = 0;
                DelegatingNode this_$iv$iv$iv4 = (DelegatingNode) nodePop;
                Modifier.Node node$iv$iv$iv2 = this_$iv$iv$iv4.getDelegate();
                while (node$iv$iv$iv2 != null) {
                    Modifier.Node next$iv$iv2 = node$iv$iv$iv2;
                    if (((next$iv$iv2.getKindSet() & type$iv2) != 0 ? i3 : 0) != 0) {
                        count$iv$iv2++;
                        if (count$iv$iv2 == i3) {
                            nodePop = next$iv$iv2;
                            $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                            type$iv2 = type$iv2;
                        } else {
                            mutableVector = mutableVector == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector;
                            Modifier.Node theNode$iv$iv2 = nodePop;
                            if (theNode$iv$iv2 != null) {
                                if (mutableVector != null) {
                                    mutableVector.add(theNode$iv$iv2);
                                }
                                nodePop = null;
                            }
                            if (mutableVector != null) {
                                mutableVector.add(next$iv$iv2);
                            }
                        }
                    } else {
                        $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                        type$iv2 = type$iv2;
                    }
                    node$iv$iv$iv2 = node$iv$iv$iv2.getChild();
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                    type$iv2 = type$iv2;
                    i3 = 1;
                }
                $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                type$iv = type$iv2;
                if (count$iv$iv2 == 1) {
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
                    type$iv2 = type$iv;
                } else {
                    nodePop = DelegatableNodeKt.pop(mutableVector);
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
                    type$iv2 = type$iv;
                }
            } else {
                $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                type$iv = type$iv2;
                nodePop = DelegatableNodeKt.pop(mutableVector);
                $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
                type$iv2 = type$iv;
            }
        }
    }

    public static final boolean captureFocus(FocusRequesterModifierNode $this$captureFocus) {
        int mask$iv$iv;
        DelegatableNode $this$visitChildren$iv$iv;
        int i;
        DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv;
        int type$iv;
        FocusRequesterModifierNode $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$captureFocus;
        int type$iv2 = NodeKind.m5722constructorimpl(1024);
        int i2 = 0;
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2.getNode();
        MutableVector mutableVector = null;
        Modifier.Node nodePop = $this$dispatchForKind_u2d6rFNWt0$iv$iv;
        while (true) {
            boolean z = false;
            int i3 = 1;
            if (nodePop == null) {
                DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv3 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                int type$iv3 = type$iv2;
                int mask$iv$iv2 = type$iv3;
                DelegatableNode $this$visitChildren$iv$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv3;
                if (!$this$visitChildren$iv$iv2.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                }
                MutableVector branches$iv$iv = new MutableVector(new Modifier.Node[16], 0);
                Modifier.Node child$iv$iv = $this$visitChildren$iv$iv2.getNode().getChild();
                if (child$iv$iv == null) {
                    DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, $this$visitChildren$iv$iv2.getNode());
                } else {
                    branches$iv$iv.add(child$iv$iv);
                }
                while (branches$iv$iv.isNotEmpty()) {
                    Modifier.Node branch$iv$iv = (Modifier.Node) branches$iv$iv.removeAt(branches$iv$iv.getSize() - 1);
                    if ((branch$iv$iv.getAggregateChildKindSet() & mask$iv$iv2) != 0) {
                        Modifier.Node node$iv$iv = branch$iv$iv;
                        while (true) {
                            if (node$iv$iv == null) {
                                mask$iv$iv2 = mask$iv$iv2;
                                z = false;
                                break;
                            }
                            if ((node$iv$iv.getKindSet() & mask$iv$iv2) != 0) {
                                Modifier.Node it$iv = node$iv$iv;
                                MutableVector mutableVector2 = null;
                                Modifier.Node nodePop2 = it$iv;
                                while (nodePop2 != null) {
                                    if (nodePop2 instanceof FocusTargetNode) {
                                        FocusTargetNode it = (FocusTargetNode) nodePop2;
                                        if (FocusTransactionsKt.captureFocus(it)) {
                                            return true;
                                        }
                                        mask$iv$iv = mask$iv$iv2;
                                        $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                        i = i2;
                                    } else {
                                        Modifier.Node this_$iv$iv$iv = nodePop2;
                                        if (((this_$iv$iv$iv.getKindSet() & type$iv3) != 0 ? true : z) && (nodePop2 instanceof DelegatingNode)) {
                                            int count$iv$iv = 0;
                                            DelegatingNode this_$iv$iv$iv2 = (DelegatingNode) nodePop2;
                                            Modifier.Node node$iv$iv$iv = this_$iv$iv$iv2.getDelegate();
                                            while (node$iv$iv$iv != null) {
                                                Modifier.Node next$iv$iv = node$iv$iv$iv;
                                                if ((next$iv$iv.getKindSet() & type$iv3) != 0 ? true : z) {
                                                    count$iv$iv++;
                                                    if (count$iv$iv == 1) {
                                                        nodePop2 = next$iv$iv;
                                                        mask$iv$iv2 = mask$iv$iv2;
                                                        $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                        i2 = i2;
                                                    } else {
                                                        mutableVector2 = mutableVector2 == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector2;
                                                        Modifier.Node theNode$iv$iv = nodePop2;
                                                        if (theNode$iv$iv != null) {
                                                            if (mutableVector2 != null) {
                                                                mutableVector2.add(theNode$iv$iv);
                                                            }
                                                            nodePop2 = null;
                                                        }
                                                        if (mutableVector2 != null) {
                                                            mutableVector2.add(next$iv$iv);
                                                        }
                                                    }
                                                } else {
                                                    mask$iv$iv2 = mask$iv$iv2;
                                                    $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                    i2 = i2;
                                                }
                                                node$iv$iv$iv = node$iv$iv$iv.getChild();
                                                mask$iv$iv2 = mask$iv$iv2;
                                                $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                i2 = i2;
                                                z = false;
                                            }
                                            mask$iv$iv = mask$iv$iv2;
                                            $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                            i = i2;
                                            if (count$iv$iv == 1) {
                                                mask$iv$iv2 = mask$iv$iv;
                                                $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv;
                                                i2 = i;
                                                z = false;
                                            }
                                        } else {
                                            mask$iv$iv = mask$iv$iv2;
                                            $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                            i = i2;
                                        }
                                    }
                                    nodePop2 = DelegatableNodeKt.pop(mutableVector2);
                                    mask$iv$iv2 = mask$iv$iv;
                                    $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv;
                                    i2 = i;
                                    z = false;
                                }
                                mask$iv$iv2 = mask$iv$iv2;
                                z = false;
                                break;
                            }
                            node$iv$iv = node$iv$iv.getChild();
                            mask$iv$iv2 = mask$iv$iv2;
                            z = false;
                        }
                    } else {
                        DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, branch$iv$iv);
                    }
                }
                return false;
            }
            if (nodePop instanceof FocusTargetNode) {
                FocusTargetNode it2 = (FocusTargetNode) nodePop;
                if (FocusTransactionsKt.captureFocus(it2)) {
                    return true;
                }
                $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                type$iv = type$iv2;
            } else {
                Modifier.Node this_$iv$iv$iv3 = nodePop;
                if (((this_$iv$iv$iv3.getKindSet() & type$iv2) != 0) && (nodePop instanceof DelegatingNode)) {
                    int count$iv$iv2 = 0;
                    DelegatingNode this_$iv$iv$iv4 = (DelegatingNode) nodePop;
                    Modifier.Node node$iv$iv$iv2 = this_$iv$iv$iv4.getDelegate();
                    while (node$iv$iv$iv2 != null) {
                        Modifier.Node next$iv$iv2 = node$iv$iv$iv2;
                        if (((next$iv$iv2.getKindSet() & type$iv2) != 0 ? i3 : 0) != 0) {
                            count$iv$iv2++;
                            if (count$iv$iv2 == i3) {
                                nodePop = next$iv$iv2;
                                $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                                type$iv2 = type$iv2;
                            } else {
                                mutableVector = mutableVector == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector;
                                Modifier.Node theNode$iv$iv2 = nodePop;
                                if (theNode$iv$iv2 != null) {
                                    if (mutableVector != null) {
                                        mutableVector.add(theNode$iv$iv2);
                                    }
                                    nodePop = null;
                                }
                                if (mutableVector != null) {
                                    mutableVector.add(next$iv$iv2);
                                }
                            }
                        } else {
                            $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                            type$iv2 = type$iv2;
                        }
                        node$iv$iv$iv2 = node$iv$iv$iv2.getChild();
                        $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                        type$iv2 = type$iv2;
                        i3 = 1;
                    }
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                    type$iv = type$iv2;
                    if (count$iv$iv2 == 1) {
                        $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
                        type$iv2 = type$iv;
                    }
                } else {
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                    type$iv = type$iv2;
                }
            }
            nodePop = DelegatableNodeKt.pop(mutableVector);
            $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
            type$iv2 = type$iv;
        }
    }

    public static final boolean freeFocus(FocusRequesterModifierNode $this$freeFocus) {
        int mask$iv$iv;
        DelegatableNode $this$visitChildren$iv$iv;
        int i;
        DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv;
        int type$iv;
        FocusRequesterModifierNode $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$freeFocus;
        int type$iv2 = NodeKind.m5722constructorimpl(1024);
        int i2 = 0;
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2.getNode();
        MutableVector mutableVector = null;
        Modifier.Node nodePop = $this$dispatchForKind_u2d6rFNWt0$iv$iv;
        while (true) {
            boolean z = false;
            int i3 = 1;
            if (nodePop == null) {
                DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv3 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                int type$iv3 = type$iv2;
                int mask$iv$iv2 = type$iv3;
                DelegatableNode $this$visitChildren$iv$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv3;
                if (!$this$visitChildren$iv$iv2.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                }
                MutableVector branches$iv$iv = new MutableVector(new Modifier.Node[16], 0);
                Modifier.Node child$iv$iv = $this$visitChildren$iv$iv2.getNode().getChild();
                if (child$iv$iv == null) {
                    DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, $this$visitChildren$iv$iv2.getNode());
                } else {
                    branches$iv$iv.add(child$iv$iv);
                }
                while (branches$iv$iv.isNotEmpty()) {
                    Modifier.Node branch$iv$iv = (Modifier.Node) branches$iv$iv.removeAt(branches$iv$iv.getSize() - 1);
                    if ((branch$iv$iv.getAggregateChildKindSet() & mask$iv$iv2) != 0) {
                        Modifier.Node node$iv$iv = branch$iv$iv;
                        while (true) {
                            if (node$iv$iv == null) {
                                mask$iv$iv2 = mask$iv$iv2;
                                z = false;
                                break;
                            }
                            if ((node$iv$iv.getKindSet() & mask$iv$iv2) != 0) {
                                Modifier.Node it$iv = node$iv$iv;
                                MutableVector mutableVector2 = null;
                                Modifier.Node nodePop2 = it$iv;
                                while (nodePop2 != null) {
                                    if (nodePop2 instanceof FocusTargetNode) {
                                        FocusTargetNode it = (FocusTargetNode) nodePop2;
                                        if (FocusTransactionsKt.freeFocus(it)) {
                                            return true;
                                        }
                                        mask$iv$iv = mask$iv$iv2;
                                        $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                        i = i2;
                                    } else {
                                        Modifier.Node this_$iv$iv$iv = nodePop2;
                                        if (((this_$iv$iv$iv.getKindSet() & type$iv3) != 0 ? true : z) && (nodePop2 instanceof DelegatingNode)) {
                                            int count$iv$iv = 0;
                                            DelegatingNode this_$iv$iv$iv2 = (DelegatingNode) nodePop2;
                                            Modifier.Node node$iv$iv$iv = this_$iv$iv$iv2.getDelegate();
                                            while (node$iv$iv$iv != null) {
                                                Modifier.Node next$iv$iv = node$iv$iv$iv;
                                                if ((next$iv$iv.getKindSet() & type$iv3) != 0 ? true : z) {
                                                    count$iv$iv++;
                                                    if (count$iv$iv == 1) {
                                                        nodePop2 = next$iv$iv;
                                                        mask$iv$iv2 = mask$iv$iv2;
                                                        $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                        i2 = i2;
                                                    } else {
                                                        mutableVector2 = mutableVector2 == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector2;
                                                        Modifier.Node theNode$iv$iv = nodePop2;
                                                        if (theNode$iv$iv != null) {
                                                            if (mutableVector2 != null) {
                                                                mutableVector2.add(theNode$iv$iv);
                                                            }
                                                            nodePop2 = null;
                                                        }
                                                        if (mutableVector2 != null) {
                                                            mutableVector2.add(next$iv$iv);
                                                        }
                                                    }
                                                } else {
                                                    mask$iv$iv2 = mask$iv$iv2;
                                                    $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                    i2 = i2;
                                                }
                                                node$iv$iv$iv = node$iv$iv$iv.getChild();
                                                mask$iv$iv2 = mask$iv$iv2;
                                                $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                i2 = i2;
                                                z = false;
                                            }
                                            mask$iv$iv = mask$iv$iv2;
                                            $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                            i = i2;
                                            if (count$iv$iv == 1) {
                                                mask$iv$iv2 = mask$iv$iv;
                                                $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv;
                                                i2 = i;
                                                z = false;
                                            }
                                        } else {
                                            mask$iv$iv = mask$iv$iv2;
                                            $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                            i = i2;
                                        }
                                    }
                                    nodePop2 = DelegatableNodeKt.pop(mutableVector2);
                                    mask$iv$iv2 = mask$iv$iv;
                                    $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv;
                                    i2 = i;
                                    z = false;
                                }
                                mask$iv$iv2 = mask$iv$iv2;
                                z = false;
                                break;
                            }
                            node$iv$iv = node$iv$iv.getChild();
                            mask$iv$iv2 = mask$iv$iv2;
                            z = false;
                        }
                    } else {
                        DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, branch$iv$iv);
                    }
                }
                return false;
            }
            if (nodePop instanceof FocusTargetNode) {
                FocusTargetNode it2 = (FocusTargetNode) nodePop;
                if (FocusTransactionsKt.freeFocus(it2)) {
                    return true;
                }
                $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                type$iv = type$iv2;
            } else {
                Modifier.Node this_$iv$iv$iv3 = nodePop;
                if (((this_$iv$iv$iv3.getKindSet() & type$iv2) != 0) && (nodePop instanceof DelegatingNode)) {
                    int count$iv$iv2 = 0;
                    DelegatingNode this_$iv$iv$iv4 = (DelegatingNode) nodePop;
                    Modifier.Node node$iv$iv$iv2 = this_$iv$iv$iv4.getDelegate();
                    while (node$iv$iv$iv2 != null) {
                        Modifier.Node next$iv$iv2 = node$iv$iv$iv2;
                        if (((next$iv$iv2.getKindSet() & type$iv2) != 0 ? i3 : 0) != 0) {
                            count$iv$iv2++;
                            if (count$iv$iv2 == i3) {
                                nodePop = next$iv$iv2;
                                $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                                type$iv2 = type$iv2;
                            } else {
                                mutableVector = mutableVector == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector;
                                Modifier.Node theNode$iv$iv2 = nodePop;
                                if (theNode$iv$iv2 != null) {
                                    if (mutableVector != null) {
                                        mutableVector.add(theNode$iv$iv2);
                                    }
                                    nodePop = null;
                                }
                                if (mutableVector != null) {
                                    mutableVector.add(next$iv$iv2);
                                }
                            }
                        } else {
                            $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                            type$iv2 = type$iv2;
                        }
                        node$iv$iv$iv2 = node$iv$iv$iv2.getChild();
                        $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                        type$iv2 = type$iv2;
                        i3 = 1;
                    }
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                    type$iv = type$iv2;
                    if (count$iv$iv2 == 1) {
                        $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
                        type$iv2 = type$iv;
                    }
                } else {
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                    type$iv = type$iv2;
                }
            }
            nodePop = DelegatableNodeKt.pop(mutableVector);
            $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
            type$iv2 = type$iv;
        }
    }

    public static final boolean saveFocusedChild(FocusRequesterModifierNode $this$saveFocusedChild) {
        int mask$iv$iv;
        DelegatableNode $this$visitChildren$iv$iv;
        int i;
        DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv;
        int type$iv;
        FocusRequesterModifierNode $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$saveFocusedChild;
        int type$iv2 = NodeKind.m5722constructorimpl(1024);
        int i2 = 0;
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2.getNode();
        MutableVector mutableVector = null;
        Modifier.Node nodePop = $this$dispatchForKind_u2d6rFNWt0$iv$iv;
        while (true) {
            boolean z = false;
            int i3 = 1;
            if (nodePop == null) {
                DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv3 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                int type$iv3 = type$iv2;
                int mask$iv$iv2 = type$iv3;
                DelegatableNode $this$visitChildren$iv$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv3;
                if (!$this$visitChildren$iv$iv2.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                }
                MutableVector branches$iv$iv = new MutableVector(new Modifier.Node[16], 0);
                Modifier.Node child$iv$iv = $this$visitChildren$iv$iv2.getNode().getChild();
                if (child$iv$iv == null) {
                    DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, $this$visitChildren$iv$iv2.getNode());
                } else {
                    branches$iv$iv.add(child$iv$iv);
                }
                while (branches$iv$iv.isNotEmpty()) {
                    Modifier.Node branch$iv$iv = (Modifier.Node) branches$iv$iv.removeAt(branches$iv$iv.getSize() - 1);
                    if ((branch$iv$iv.getAggregateChildKindSet() & mask$iv$iv2) != 0) {
                        Modifier.Node node$iv$iv = branch$iv$iv;
                        while (true) {
                            if (node$iv$iv == null) {
                                mask$iv$iv2 = mask$iv$iv2;
                                z = false;
                                break;
                            }
                            if ((node$iv$iv.getKindSet() & mask$iv$iv2) != 0) {
                                Modifier.Node it$iv = node$iv$iv;
                                MutableVector mutableVector2 = null;
                                Modifier.Node nodePop2 = it$iv;
                                while (nodePop2 != null) {
                                    if (nodePop2 instanceof FocusTargetNode) {
                                        FocusTargetNode it = (FocusTargetNode) nodePop2;
                                        if (FocusRestorerKt.saveFocusedChild(it)) {
                                            return true;
                                        }
                                        mask$iv$iv = mask$iv$iv2;
                                        $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                        i = i2;
                                    } else {
                                        Modifier.Node this_$iv$iv$iv = nodePop2;
                                        if (((this_$iv$iv$iv.getKindSet() & type$iv3) != 0 ? true : z) && (nodePop2 instanceof DelegatingNode)) {
                                            int count$iv$iv = 0;
                                            DelegatingNode this_$iv$iv$iv2 = (DelegatingNode) nodePop2;
                                            Modifier.Node node$iv$iv$iv = this_$iv$iv$iv2.getDelegate();
                                            while (node$iv$iv$iv != null) {
                                                Modifier.Node next$iv$iv = node$iv$iv$iv;
                                                if ((next$iv$iv.getKindSet() & type$iv3) != 0 ? true : z) {
                                                    count$iv$iv++;
                                                    if (count$iv$iv == 1) {
                                                        nodePop2 = next$iv$iv;
                                                        mask$iv$iv2 = mask$iv$iv2;
                                                        $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                        i2 = i2;
                                                    } else {
                                                        mutableVector2 = mutableVector2 == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector2;
                                                        Modifier.Node theNode$iv$iv = nodePop2;
                                                        if (theNode$iv$iv != null) {
                                                            if (mutableVector2 != null) {
                                                                mutableVector2.add(theNode$iv$iv);
                                                            }
                                                            nodePop2 = null;
                                                        }
                                                        if (mutableVector2 != null) {
                                                            mutableVector2.add(next$iv$iv);
                                                        }
                                                    }
                                                } else {
                                                    mask$iv$iv2 = mask$iv$iv2;
                                                    $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                    i2 = i2;
                                                }
                                                node$iv$iv$iv = node$iv$iv$iv.getChild();
                                                mask$iv$iv2 = mask$iv$iv2;
                                                $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                i2 = i2;
                                                z = false;
                                            }
                                            mask$iv$iv = mask$iv$iv2;
                                            $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                            i = i2;
                                            if (count$iv$iv == 1) {
                                                mask$iv$iv2 = mask$iv$iv;
                                                $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv;
                                                i2 = i;
                                                z = false;
                                            }
                                        } else {
                                            mask$iv$iv = mask$iv$iv2;
                                            $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                            i = i2;
                                        }
                                    }
                                    nodePop2 = DelegatableNodeKt.pop(mutableVector2);
                                    mask$iv$iv2 = mask$iv$iv;
                                    $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv;
                                    i2 = i;
                                    z = false;
                                }
                                mask$iv$iv2 = mask$iv$iv2;
                                z = false;
                                break;
                            }
                            node$iv$iv = node$iv$iv.getChild();
                            mask$iv$iv2 = mask$iv$iv2;
                            z = false;
                        }
                    } else {
                        DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, branch$iv$iv);
                    }
                }
                return false;
            }
            if (nodePop instanceof FocusTargetNode) {
                FocusTargetNode it2 = (FocusTargetNode) nodePop;
                if (FocusRestorerKt.saveFocusedChild(it2)) {
                    return true;
                }
                $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                type$iv = type$iv2;
            } else {
                Modifier.Node this_$iv$iv$iv3 = nodePop;
                if (((this_$iv$iv$iv3.getKindSet() & type$iv2) != 0) && (nodePop instanceof DelegatingNode)) {
                    int count$iv$iv2 = 0;
                    DelegatingNode this_$iv$iv$iv4 = (DelegatingNode) nodePop;
                    Modifier.Node node$iv$iv$iv2 = this_$iv$iv$iv4.getDelegate();
                    while (node$iv$iv$iv2 != null) {
                        Modifier.Node next$iv$iv2 = node$iv$iv$iv2;
                        if (((next$iv$iv2.getKindSet() & type$iv2) != 0 ? i3 : 0) != 0) {
                            count$iv$iv2++;
                            if (count$iv$iv2 == i3) {
                                nodePop = next$iv$iv2;
                                $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                                type$iv2 = type$iv2;
                            } else {
                                mutableVector = mutableVector == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector;
                                Modifier.Node theNode$iv$iv2 = nodePop;
                                if (theNode$iv$iv2 != null) {
                                    if (mutableVector != null) {
                                        mutableVector.add(theNode$iv$iv2);
                                    }
                                    nodePop = null;
                                }
                                if (mutableVector != null) {
                                    mutableVector.add(next$iv$iv2);
                                }
                            }
                        } else {
                            $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                            type$iv2 = type$iv2;
                        }
                        node$iv$iv$iv2 = node$iv$iv$iv2.getChild();
                        $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                        type$iv2 = type$iv2;
                        i3 = 1;
                    }
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                    type$iv = type$iv2;
                    if (count$iv$iv2 == 1) {
                        $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
                        type$iv2 = type$iv;
                    }
                } else {
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                    type$iv = type$iv2;
                }
            }
            nodePop = DelegatableNodeKt.pop(mutableVector);
            $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
            type$iv2 = type$iv;
        }
    }

    public static final boolean restoreFocusedChild(FocusRequesterModifierNode $this$restoreFocusedChild) {
        int mask$iv$iv;
        DelegatableNode $this$visitChildren$iv$iv;
        int i;
        DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv;
        int type$iv;
        FocusRequesterModifierNode $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$restoreFocusedChild;
        int type$iv2 = NodeKind.m5722constructorimpl(1024);
        int i2 = 0;
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2.getNode();
        MutableVector mutableVector = null;
        Modifier.Node nodePop = $this$dispatchForKind_u2d6rFNWt0$iv$iv;
        while (true) {
            boolean z = false;
            int i3 = 1;
            if (nodePop == null) {
                DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv3 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                int type$iv3 = type$iv2;
                int mask$iv$iv2 = type$iv3;
                DelegatableNode $this$visitChildren$iv$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv3;
                if (!$this$visitChildren$iv$iv2.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                }
                MutableVector branches$iv$iv = new MutableVector(new Modifier.Node[16], 0);
                Modifier.Node child$iv$iv = $this$visitChildren$iv$iv2.getNode().getChild();
                if (child$iv$iv == null) {
                    DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, $this$visitChildren$iv$iv2.getNode());
                } else {
                    branches$iv$iv.add(child$iv$iv);
                }
                while (branches$iv$iv.isNotEmpty()) {
                    Modifier.Node branch$iv$iv = (Modifier.Node) branches$iv$iv.removeAt(branches$iv$iv.getSize() - 1);
                    if ((branch$iv$iv.getAggregateChildKindSet() & mask$iv$iv2) != 0) {
                        Modifier.Node node$iv$iv = branch$iv$iv;
                        while (true) {
                            if (node$iv$iv == null) {
                                mask$iv$iv2 = mask$iv$iv2;
                                z = false;
                                break;
                            }
                            if ((node$iv$iv.getKindSet() & mask$iv$iv2) != 0) {
                                Modifier.Node it$iv = node$iv$iv;
                                MutableVector mutableVector2 = null;
                                Modifier.Node nodePop2 = it$iv;
                                while (nodePop2 != null) {
                                    if (nodePop2 instanceof FocusTargetNode) {
                                        FocusTargetNode it = (FocusTargetNode) nodePop2;
                                        if (FocusRestorerKt.restoreFocusedChild(it)) {
                                            return true;
                                        }
                                        mask$iv$iv = mask$iv$iv2;
                                        $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                        i = i2;
                                    } else {
                                        Modifier.Node this_$iv$iv$iv = nodePop2;
                                        if (((this_$iv$iv$iv.getKindSet() & type$iv3) != 0 ? true : z) && (nodePop2 instanceof DelegatingNode)) {
                                            int count$iv$iv = 0;
                                            DelegatingNode this_$iv$iv$iv2 = (DelegatingNode) nodePop2;
                                            Modifier.Node node$iv$iv$iv = this_$iv$iv$iv2.getDelegate();
                                            while (node$iv$iv$iv != null) {
                                                Modifier.Node next$iv$iv = node$iv$iv$iv;
                                                if ((next$iv$iv.getKindSet() & type$iv3) != 0 ? true : z) {
                                                    count$iv$iv++;
                                                    if (count$iv$iv == 1) {
                                                        nodePop2 = next$iv$iv;
                                                        mask$iv$iv2 = mask$iv$iv2;
                                                        $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                        i2 = i2;
                                                    } else {
                                                        mutableVector2 = mutableVector2 == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector2;
                                                        Modifier.Node theNode$iv$iv = nodePop2;
                                                        if (theNode$iv$iv != null) {
                                                            if (mutableVector2 != null) {
                                                                mutableVector2.add(theNode$iv$iv);
                                                            }
                                                            nodePop2 = null;
                                                        }
                                                        if (mutableVector2 != null) {
                                                            mutableVector2.add(next$iv$iv);
                                                        }
                                                    }
                                                } else {
                                                    mask$iv$iv2 = mask$iv$iv2;
                                                    $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                    i2 = i2;
                                                }
                                                node$iv$iv$iv = node$iv$iv$iv.getChild();
                                                mask$iv$iv2 = mask$iv$iv2;
                                                $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                i2 = i2;
                                                z = false;
                                            }
                                            mask$iv$iv = mask$iv$iv2;
                                            $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                            i = i2;
                                            if (count$iv$iv == 1) {
                                                mask$iv$iv2 = mask$iv$iv;
                                                $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv;
                                                i2 = i;
                                                z = false;
                                            }
                                        } else {
                                            mask$iv$iv = mask$iv$iv2;
                                            $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                            i = i2;
                                        }
                                    }
                                    nodePop2 = DelegatableNodeKt.pop(mutableVector2);
                                    mask$iv$iv2 = mask$iv$iv;
                                    $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv;
                                    i2 = i;
                                    z = false;
                                }
                                mask$iv$iv2 = mask$iv$iv2;
                                z = false;
                                break;
                            }
                            node$iv$iv = node$iv$iv.getChild();
                            mask$iv$iv2 = mask$iv$iv2;
                            z = false;
                        }
                    } else {
                        DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, branch$iv$iv);
                    }
                }
                return false;
            }
            if (nodePop instanceof FocusTargetNode) {
                FocusTargetNode it2 = (FocusTargetNode) nodePop;
                if (FocusRestorerKt.restoreFocusedChild(it2)) {
                    return true;
                }
                $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                type$iv = type$iv2;
            } else {
                Modifier.Node this_$iv$iv$iv3 = nodePop;
                if (((this_$iv$iv$iv3.getKindSet() & type$iv2) != 0) && (nodePop instanceof DelegatingNode)) {
                    int count$iv$iv2 = 0;
                    DelegatingNode this_$iv$iv$iv4 = (DelegatingNode) nodePop;
                    Modifier.Node node$iv$iv$iv2 = this_$iv$iv$iv4.getDelegate();
                    while (node$iv$iv$iv2 != null) {
                        Modifier.Node next$iv$iv2 = node$iv$iv$iv2;
                        if (((next$iv$iv2.getKindSet() & type$iv2) != 0 ? i3 : 0) != 0) {
                            count$iv$iv2++;
                            if (count$iv$iv2 == i3) {
                                nodePop = next$iv$iv2;
                                $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                                type$iv2 = type$iv2;
                            } else {
                                mutableVector = mutableVector == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector;
                                Modifier.Node theNode$iv$iv2 = nodePop;
                                if (theNode$iv$iv2 != null) {
                                    if (mutableVector != null) {
                                        mutableVector.add(theNode$iv$iv2);
                                    }
                                    nodePop = null;
                                }
                                if (mutableVector != null) {
                                    mutableVector.add(next$iv$iv2);
                                }
                            }
                        } else {
                            $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                            type$iv2 = type$iv2;
                        }
                        node$iv$iv$iv2 = node$iv$iv$iv2.getChild();
                        $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                        type$iv2 = type$iv2;
                        i3 = 1;
                    }
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                    type$iv = type$iv2;
                    if (count$iv$iv2 == 1) {
                        $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
                        type$iv2 = type$iv;
                    }
                } else {
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                    type$iv = type$iv2;
                }
            }
            nodePop = DelegatableNodeKt.pop(mutableVector);
            $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
            type$iv2 = type$iv;
        }
    }

    public static final PinnableContainer.PinnedHandle pinFocusedChild(FocusRequesterModifierNode $this$pinFocusedChild) {
        int mask$iv$iv;
        DelegatableNode $this$visitChildren$iv$iv;
        int i;
        int mask$iv$iv2;
        int mask$iv$iv3;
        MutableVector mutableVector;
        DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv;
        int type$iv;
        FocusRequesterModifierNode $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$pinFocusedChild;
        int type$iv2 = NodeKind.m5722constructorimpl(1024);
        int i2 = 0;
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2.getNode();
        MutableVector mutableVector2 = null;
        Modifier.Node nodePop = $this$dispatchForKind_u2d6rFNWt0$iv$iv;
        while (true) {
            int i3 = 0;
            int i4 = 1;
            if (nodePop == null) {
                DelegatableNode $this$visitSelfAndChildren_u2d6rFNWt0$iv3 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                int type$iv3 = type$iv2;
                int mask$iv$iv4 = type$iv3;
                DelegatableNode $this$visitChildren$iv$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv3;
                if (!$this$visitChildren$iv$iv2.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                }
                MutableVector branches$iv$iv = new MutableVector(new Modifier.Node[16], 0);
                Modifier.Node child$iv$iv = $this$visitChildren$iv$iv2.getNode().getChild();
                if (child$iv$iv == null) {
                    DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, $this$visitChildren$iv$iv2.getNode());
                } else {
                    branches$iv$iv.add(child$iv$iv);
                }
                while (branches$iv$iv.isNotEmpty()) {
                    Modifier.Node branch$iv$iv = (Modifier.Node) branches$iv$iv.removeAt(branches$iv$iv.getSize() - 1);
                    if ((branch$iv$iv.getAggregateChildKindSet() & mask$iv$iv4) != 0) {
                        Modifier.Node node$iv$iv = branch$iv$iv;
                        while (true) {
                            if (node$iv$iv == null) {
                                int mask$iv$iv5 = mask$iv$iv4;
                                int mask$iv$iv6 = i3;
                                i3 = mask$iv$iv6;
                                mask$iv$iv4 = mask$iv$iv5;
                                break;
                            }
                            if ((node$iv$iv.getKindSet() & mask$iv$iv4) != 0) {
                                Modifier.Node it$iv = node$iv$iv;
                                MutableVector mutableVector3 = null;
                                Modifier.Node nodePop2 = it$iv;
                                while (nodePop2 != null) {
                                    if (nodePop2 instanceof FocusTargetNode) {
                                        PinnableContainer.PinnedHandle it = FocusRestorerKt.pinFocusedChild((FocusTargetNode) nodePop2);
                                        if (it != null) {
                                            return it;
                                        }
                                        mask$iv$iv = mask$iv$iv4;
                                        $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                        i = i2;
                                        mask$iv$iv2 = i3;
                                    } else {
                                        Modifier.Node this_$iv$iv$iv = nodePop2;
                                        if (((this_$iv$iv$iv.getKindSet() & type$iv3) != 0 ? 1 : i3) == 0 || !(nodePop2 instanceof DelegatingNode)) {
                                            mask$iv$iv = mask$iv$iv4;
                                            $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                            i = i2;
                                            mask$iv$iv2 = i3;
                                        } else {
                                            int count$iv$iv = 0;
                                            DelegatingNode this_$iv$iv$iv2 = (DelegatingNode) nodePop2;
                                            Modifier.Node node$iv$iv$iv = this_$iv$iv$iv2.getDelegate();
                                            while (node$iv$iv$iv != null) {
                                                Modifier.Node next$iv$iv = node$iv$iv$iv;
                                                if (((next$iv$iv.getKindSet() & type$iv3) != 0 ? 1 : i3) != 0) {
                                                    count$iv$iv++;
                                                    if (count$iv$iv == 1) {
                                                        nodePop2 = next$iv$iv;
                                                        mask$iv$iv4 = mask$iv$iv4;
                                                        $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                        i2 = i2;
                                                        mask$iv$iv3 = 0;
                                                    } else {
                                                        if (mutableVector3 == null) {
                                                            mask$iv$iv3 = 0;
                                                            mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                                        } else {
                                                            mask$iv$iv3 = 0;
                                                            mutableVector = mutableVector3;
                                                        }
                                                        mutableVector3 = mutableVector;
                                                        Modifier.Node theNode$iv$iv = nodePop2;
                                                        if (theNode$iv$iv != null) {
                                                            if (mutableVector3 != null) {
                                                                mutableVector3.add(theNode$iv$iv);
                                                            }
                                                            nodePop2 = null;
                                                        }
                                                        if (mutableVector3 != null) {
                                                            mutableVector3.add(next$iv$iv);
                                                        }
                                                    }
                                                } else {
                                                    mask$iv$iv4 = mask$iv$iv4;
                                                    $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                    i2 = i2;
                                                    mask$iv$iv3 = i3;
                                                }
                                                node$iv$iv$iv = node$iv$iv$iv.getChild();
                                                i3 = mask$iv$iv3;
                                                mask$iv$iv4 = mask$iv$iv4;
                                                $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv2;
                                                i2 = i2;
                                            }
                                            mask$iv$iv = mask$iv$iv4;
                                            $this$visitChildren$iv$iv = $this$visitChildren$iv$iv2;
                                            i = i2;
                                            mask$iv$iv2 = i3;
                                            if (count$iv$iv == 1) {
                                                i3 = mask$iv$iv2;
                                                mask$iv$iv4 = mask$iv$iv;
                                                $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv;
                                                i2 = i;
                                            }
                                        }
                                    }
                                    nodePop2 = DelegatableNodeKt.pop(mutableVector3);
                                    i3 = mask$iv$iv2;
                                    mask$iv$iv4 = mask$iv$iv;
                                    $this$visitChildren$iv$iv2 = $this$visitChildren$iv$iv;
                                    i2 = i;
                                }
                                int mask$iv$iv7 = mask$iv$iv4;
                                int mask$iv$iv8 = i3;
                                i3 = mask$iv$iv8;
                                mask$iv$iv4 = mask$iv$iv7;
                                break;
                            }
                            int mask$iv$iv9 = mask$iv$iv4;
                            int mask$iv$iv10 = i3;
                            node$iv$iv = node$iv$iv.getChild();
                            i3 = mask$iv$iv10;
                            mask$iv$iv4 = mask$iv$iv9;
                        }
                    } else {
                        DelegatableNodeKt.addLayoutNodeChildren(branches$iv$iv, branch$iv$iv);
                    }
                }
                return null;
            }
            if (nodePop instanceof FocusTargetNode) {
                PinnableContainer.PinnedHandle it2 = FocusRestorerKt.pinFocusedChild((FocusTargetNode) nodePop);
                if (it2 != null) {
                    return it2;
                }
                $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                type$iv = type$iv2;
            } else {
                Modifier.Node this_$iv$iv$iv3 = nodePop;
                if (((this_$iv$iv$iv3.getKindSet() & type$iv2) != 0) && (nodePop instanceof DelegatingNode)) {
                    int count$iv$iv2 = 0;
                    DelegatingNode this_$iv$iv$iv4 = (DelegatingNode) nodePop;
                    Modifier.Node node$iv$iv$iv2 = this_$iv$iv$iv4.getDelegate();
                    while (node$iv$iv$iv2 != null) {
                        Modifier.Node next$iv$iv2 = node$iv$iv$iv2;
                        if (((next$iv$iv2.getKindSet() & type$iv2) != 0 ? i4 : 0) != 0) {
                            count$iv$iv2++;
                            if (count$iv$iv2 == i4) {
                                nodePop = next$iv$iv2;
                                $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                                type$iv2 = type$iv2;
                            } else {
                                mutableVector2 = mutableVector2 == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector2;
                                Modifier.Node theNode$iv$iv2 = nodePop;
                                if (theNode$iv$iv2 != null) {
                                    if (mutableVector2 != null) {
                                        mutableVector2.add(theNode$iv$iv2);
                                    }
                                    nodePop = null;
                                }
                                if (mutableVector2 != null) {
                                    mutableVector2.add(next$iv$iv2);
                                }
                            }
                        } else {
                            $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                            type$iv2 = type$iv2;
                        }
                        node$iv$iv$iv2 = node$iv$iv$iv2.getChild();
                        $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                        type$iv2 = type$iv2;
                        i4 = 1;
                    }
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                    type$iv = type$iv2;
                    if (count$iv$iv2 == 1) {
                        $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
                        type$iv2 = type$iv;
                    }
                } else {
                    $this$visitSelfAndChildren_u2d6rFNWt0$iv = $this$visitSelfAndChildren_u2d6rFNWt0$iv2;
                    type$iv = type$iv2;
                }
            }
            nodePop = DelegatableNodeKt.pop(mutableVector2);
            $this$visitSelfAndChildren_u2d6rFNWt0$iv2 = $this$visitSelfAndChildren_u2d6rFNWt0$iv;
            type$iv2 = type$iv;
        }
    }
}
