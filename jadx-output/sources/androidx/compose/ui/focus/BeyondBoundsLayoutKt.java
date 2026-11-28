package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeKind;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BeyondBoundsLayout.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0019\u0010\u0005\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0006¢\u0006\u0002\b\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, d2 = {"searchBeyondBounds", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/compose/ui/focus/FocusTargetNode;", "direction", "Landroidx/compose/ui/focus/FocusDirection;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "Lkotlin/ExtensionFunctionType;", "searchBeyondBounds--OM-vw8", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BeyondBoundsLayoutKt {
    /* JADX INFO: renamed from: searchBeyondBounds--OM-vw8, reason: not valid java name */
    public static final <T> T m3826searchBeyondBoundsOMvw8(FocusTargetNode focusTargetNode, int i, Function1<? super BeyondBoundsLayout.BeyondBoundsScope, ? extends T> function1) {
        T t;
        Modifier.Node node;
        int iM5473getBeforehoxUOeE;
        FocusTargetNode focusTargetNode2;
        int i2;
        int i3;
        FocusTargetNode focusTargetNode3;
        Modifier.Node node2;
        NodeChain nodes;
        FocusTargetNode focusTargetNode4;
        int i4;
        int i5;
        FocusTargetNode focusTargetNode5;
        int i6;
        int i7;
        FocusTargetNode focusTargetNode6;
        int i8;
        FocusTargetNode focusTargetNode7 = focusTargetNode;
        int iM5722constructorimpl = NodeKind.m5722constructorimpl(1024);
        int i9 = 0;
        FocusTargetNode focusTargetNode8 = focusTargetNode7;
        if (!focusTargetNode8.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Modifier.Node parent = focusTargetNode8.getNode().getParent();
        LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNode8);
        loop0: while (true) {
            if (layoutNodeRequireLayoutNode == null) {
                t = null;
                node = null;
                break;
            }
            if ((layoutNodeRequireLayoutNode.getNodes().getHead().getAggregateChildKindSet() & iM5722constructorimpl) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM5722constructorimpl) != 0) {
                        MutableVector mutableVector = null;
                        Modifier.Node nodePop = parent;
                        t = null;
                        while (nodePop != null) {
                            focusTargetNode7 = focusTargetNode7;
                            if (nodePop instanceof FocusTargetNode) {
                                node = nodePop;
                                break loop0;
                            }
                            if (((nodePop.getKindSet() & iM5722constructorimpl) != 0 ? 1 : 0) == 0 || !(nodePop instanceof DelegatingNode)) {
                                i6 = iM5722constructorimpl;
                                i7 = i9;
                                focusTargetNode6 = focusTargetNode8;
                                nodePop = DelegatableNodeKt.pop(mutableVector);
                                iM5722constructorimpl = i6;
                                i9 = i7;
                                focusTargetNode8 = focusTargetNode6;
                            } else {
                                int i10 = 0;
                                Modifier.Node delegate = ((DelegatingNode) nodePop).getDelegate();
                                while (delegate != null) {
                                    Modifier.Node node3 = delegate;
                                    if ((node3.getKindSet() & iM5722constructorimpl) != 0) {
                                        i10++;
                                        i8 = iM5722constructorimpl;
                                        if (i10 == 1) {
                                            nodePop = node3;
                                            i9 = i9;
                                            focusTargetNode8 = focusTargetNode8;
                                        } else {
                                            MutableVector mutableVector2 = mutableVector == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector;
                                            Modifier.Node node4 = nodePop;
                                            if (node4 != null) {
                                                if (mutableVector2 != null) {
                                                    mutableVector2.add(node4);
                                                }
                                                nodePop = null;
                                            }
                                            if (mutableVector2 != null) {
                                                mutableVector2.add(node3);
                                            }
                                            mutableVector = mutableVector2;
                                            i10 = i10;
                                        }
                                    } else {
                                        i8 = iM5722constructorimpl;
                                        i9 = i9;
                                        focusTargetNode8 = focusTargetNode8;
                                    }
                                    delegate = delegate.getChild();
                                    iM5722constructorimpl = i8;
                                    i9 = i9;
                                    focusTargetNode8 = focusTargetNode8;
                                }
                                i6 = iM5722constructorimpl;
                                i7 = i9;
                                focusTargetNode6 = focusTargetNode8;
                                if (i10 == 1) {
                                    iM5722constructorimpl = i6;
                                    i9 = i7;
                                    focusTargetNode8 = focusTargetNode6;
                                } else {
                                    nodePop = DelegatableNodeKt.pop(mutableVector);
                                    iM5722constructorimpl = i6;
                                    i9 = i7;
                                    focusTargetNode8 = focusTargetNode6;
                                }
                            }
                        }
                        focusTargetNode4 = focusTargetNode7;
                        i4 = iM5722constructorimpl;
                        i5 = i9;
                        focusTargetNode5 = focusTargetNode8;
                    } else {
                        focusTargetNode4 = focusTargetNode7;
                        i4 = iM5722constructorimpl;
                        i5 = i9;
                        focusTargetNode5 = focusTargetNode8;
                    }
                    parent = parent.getParent();
                    focusTargetNode7 = focusTargetNode4;
                    iM5722constructorimpl = i4;
                    i9 = i5;
                    focusTargetNode8 = focusTargetNode5;
                }
                focusTargetNode2 = focusTargetNode7;
                i2 = iM5722constructorimpl;
                i3 = i9;
                focusTargetNode3 = focusTargetNode8;
                node2 = null;
            } else {
                focusTargetNode2 = focusTargetNode7;
                i2 = iM5722constructorimpl;
                i3 = i9;
                focusTargetNode3 = focusTargetNode8;
                node2 = null;
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            parent = (layoutNodeRequireLayoutNode == null || (nodes = layoutNodeRequireLayoutNode.getNodes()) == null) ? node2 : nodes.getTail();
            focusTargetNode7 = focusTargetNode2;
            iM5722constructorimpl = i2;
            i9 = i3;
            focusTargetNode8 = focusTargetNode3;
        }
        FocusTargetNode focusTargetNode9 = (FocusTargetNode) node;
        if (focusTargetNode9 != null && Intrinsics.areEqual(focusTargetNode9.getBeyondBoundsLayoutParent(), focusTargetNode.getBeyondBoundsLayoutParent())) {
            return t;
        }
        BeyondBoundsLayout beyondBoundsLayoutParent = focusTargetNode.getBeyondBoundsLayoutParent();
        if (beyondBoundsLayoutParent == null) {
            return t;
        }
        if (FocusDirection.m3830equalsimpl0(i, FocusDirection.INSTANCE.m3843getUpdhqQ8s())) {
            iM5473getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5471getAbovehoxUOeE();
        } else if (FocusDirection.m3830equalsimpl0(i, FocusDirection.INSTANCE.m3836getDowndhqQ8s())) {
            iM5473getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5474getBelowhoxUOeE();
        } else if (FocusDirection.m3830equalsimpl0(i, FocusDirection.INSTANCE.m3839getLeftdhqQ8s())) {
            iM5473getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5475getLefthoxUOeE();
        } else if (FocusDirection.m3830equalsimpl0(i, FocusDirection.INSTANCE.m3842getRightdhqQ8s())) {
            iM5473getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5476getRighthoxUOeE();
        } else if (FocusDirection.m3830equalsimpl0(i, FocusDirection.INSTANCE.m3840getNextdhqQ8s())) {
            iM5473getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5472getAfterhoxUOeE();
        } else {
            if (!FocusDirection.m3830equalsimpl0(i, FocusDirection.INSTANCE.m3841getPreviousdhqQ8s())) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout".toString());
            }
            iM5473getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5473getBeforehoxUOeE();
        }
        return (T) beyondBoundsLayoutParent.mo823layouto7g1Pn8(iM5473getBeforehoxUOeE, function1);
    }
}
