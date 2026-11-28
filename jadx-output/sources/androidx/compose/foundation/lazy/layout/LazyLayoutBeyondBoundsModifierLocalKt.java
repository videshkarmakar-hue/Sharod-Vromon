package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0002\u001aA\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0001¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"unsupportedDirection", "", "lazyLayoutBeyondBoundsModifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "reverseLayout", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;ZLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutBeyondBoundsModifierLocalKt {
    /* JADX WARN: Code duplicated, block: B:15:0x0053 A[PHI: r7
  0x0053: PHI (r7v3 androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState) = 
  (r7v1 androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState)
  (r7v4 androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState)
 binds: [B:14:0x0051, B:10:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x006d A[PHI: r8
  0x006d: PHI (r8v3 androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo) = 
  (r8v1 androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo)
  (r8v4 androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo)
 binds: [B:24:0x006b, B:20:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[PHI: r9
  0x0088: PHI (r9v3 boolean) = (r9v1 boolean), (r9v4 boolean) binds: [B:34:0x0086, B:30:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5 A[PHI: r10
  0x00a5: PHI (r10v3 androidx.compose.ui.unit.LayoutDirection) = (r10v1 androidx.compose.ui.unit.LayoutDirection), (r10v4 androidx.compose.ui.unit.LayoutDirection) binds: [B:44:0x00a3, B:40:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1 A[PHI: r3
  0x00c1: PHI (r3v26 androidx.compose.foundation.gestures.Orientation) = (r3v24 androidx.compose.foundation.gestures.Orientation), (r3v27 androidx.compose.foundation.gestures.Orientation) binds: [B:54:0x00bf, B:50:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    public static final Modifier lazyLayoutBeyondBoundsModifier(Modifier $this$lazyLayoutBeyondBoundsModifier, LazyLayoutBeyondBoundsState state, LazyLayoutBeyondBoundsInfo beyondBoundsInfo, boolean reverseLayout, LayoutDirection layoutDirection, Orientation orientation, boolean enabled, Composer $composer, int $changed) {
        LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState;
        boolean z;
        LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo;
        boolean z2;
        boolean z3;
        boolean z4;
        LayoutDirection layoutDirection2;
        boolean z5;
        Orientation orientation2;
        boolean invalid$iv;
        Object value$iv;
        Modifier modifierThen;
        ComposerKt.sourceInformationMarkerStart($composer, 1331498025, "C(lazyLayoutBeyondBoundsModifier)P(5!1,4,2,3):LazyLayoutBeyondBoundsModifierLocal.kt#wow0x6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1331498025, $changed, -1, "androidx.compose.foundation.lazy.layout.lazyLayoutBeyondBoundsModifier (LazyLayoutBeyondBoundsModifierLocal.kt:51)");
        }
        if (!enabled) {
            $composer.startReplaceGroup(-1890658823);
            $composer.endReplaceGroup();
            modifierThen = $this$lazyLayoutBeyondBoundsModifier;
        } else {
            $composer.startReplaceGroup(-1890632411);
            ComposerKt.sourceInformation($composer, "54@2427L270");
            ComposerKt.sourceInformationMarkerStart($composer, -753724309, "CC(remember):LazyLayoutBeyondBoundsModifierLocal.kt#9igjgp");
            if ((($changed & 112) ^ 48) > 32) {
                lazyLayoutBeyondBoundsState = state;
                if ($composer.changed(lazyLayoutBeyondBoundsState)) {
                    z = true;
                }
                if ((($changed & 896) ^ 384) > 256) {
                    lazyLayoutBeyondBoundsInfo = beyondBoundsInfo;
                    if (!$composer.changed(lazyLayoutBeyondBoundsInfo)) {
                        z2 = true;
                    }
                    boolean z6 = z | z2;
                    if ((($changed & 7168) ^ 3072) > 2048) {
                        z3 = reverseLayout;
                        if (!$composer.changed(z3)) {
                            z4 = true;
                        }
                        boolean z7 = z6 | z4;
                        if (((57344 & $changed) ^ 24576) > 16384) {
                            layoutDirection2 = layoutDirection;
                            if (!$composer.changed(layoutDirection2)) {
                                z5 = true;
                            }
                            boolean z8 = z7 | z5;
                            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                                orientation2 = orientation;
                                if (!$composer.changed(orientation2)) {
                                }
                                invalid$iv = z8 | z;
                                Object it$iv = $composer.rememberedValue();
                                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                                    $composer.updateRememberedValue(value$iv);
                                } else {
                                    value$iv = it$iv;
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                                $composer.endReplaceGroup();
                            } else {
                                orientation2 = orientation;
                            }
                            boolean z9 = (196608 & $changed) == 131072;
                            invalid$iv = z8 | z9;
                            Object it$iv2 = $composer.rememberedValue();
                            if (!invalid$iv) {
                                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                                $composer.updateRememberedValue(value$iv);
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                            $composer.endReplaceGroup();
                        } else {
                            layoutDirection2 = layoutDirection;
                        }
                        if (($changed & 24576) == 16384) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        boolean z10 = z7 | z5;
                        if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                            orientation2 = orientation;
                            if (!$composer.changed(orientation2)) {
                            }
                            invalid$iv = z10 | z9;
                            Object it$iv3 = $composer.rememberedValue();
                            if (!invalid$iv) {
                                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                                $composer.updateRememberedValue(value$iv);
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                            $composer.endReplaceGroup();
                        } else {
                            orientation2 = orientation;
                        }
                        if ((196608 & $changed) == 131072) {
                        }
                        invalid$iv = z10 | z9;
                        Object it$iv4 = $composer.rememberedValue();
                        if (!invalid$iv) {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                        $composer.endReplaceGroup();
                    } else {
                        z3 = reverseLayout;
                    }
                    if (($changed & 3072) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z11 = z6 | z4;
                    if (((57344 & $changed) ^ 24576) > 16384) {
                        layoutDirection2 = layoutDirection;
                        if (!$composer.changed(layoutDirection2)) {
                            z5 = true;
                        }
                        boolean z12 = z11 | z5;
                        if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                            orientation2 = orientation;
                            if (!$composer.changed(orientation2)) {
                            }
                            invalid$iv = z12 | z9;
                            Object it$iv5 = $composer.rememberedValue();
                            if (!invalid$iv) {
                                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                                $composer.updateRememberedValue(value$iv);
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                            $composer.endReplaceGroup();
                        } else {
                            orientation2 = orientation;
                        }
                        if ((196608 & $changed) == 131072) {
                        }
                        invalid$iv = z12 | z9;
                        Object it$iv6 = $composer.rememberedValue();
                        if (!invalid$iv) {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                        $composer.endReplaceGroup();
                    } else {
                        layoutDirection2 = layoutDirection;
                    }
                    if (($changed & 24576) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z13 = z11 | z5;
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        orientation2 = orientation;
                        if (!$composer.changed(orientation2)) {
                        }
                        invalid$iv = z13 | z9;
                        Object it$iv7 = $composer.rememberedValue();
                        if (!invalid$iv) {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                        $composer.endReplaceGroup();
                    } else {
                        orientation2 = orientation;
                    }
                    if ((196608 & $changed) == 131072) {
                    }
                    invalid$iv = z13 | z9;
                    Object it$iv8 = $composer.rememberedValue();
                    if (!invalid$iv) {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                    $composer.endReplaceGroup();
                } else {
                    lazyLayoutBeyondBoundsInfo = beyondBoundsInfo;
                }
                if (($changed & 384) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z14 = z | z2;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    z3 = reverseLayout;
                    if (!$composer.changed(z3)) {
                        z4 = true;
                    }
                    boolean z15 = z14 | z4;
                    if (((57344 & $changed) ^ 24576) > 16384) {
                        layoutDirection2 = layoutDirection;
                        if (!$composer.changed(layoutDirection2)) {
                            z5 = true;
                        }
                        boolean z16 = z15 | z5;
                        if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                            orientation2 = orientation;
                            if (!$composer.changed(orientation2)) {
                            }
                            invalid$iv = z16 | z9;
                            Object it$iv9 = $composer.rememberedValue();
                            if (!invalid$iv) {
                                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                                $composer.updateRememberedValue(value$iv);
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                            $composer.endReplaceGroup();
                        } else {
                            orientation2 = orientation;
                        }
                        if ((196608 & $changed) == 131072) {
                        }
                        invalid$iv = z16 | z9;
                        Object it$iv10 = $composer.rememberedValue();
                        if (!invalid$iv) {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                        $composer.endReplaceGroup();
                    } else {
                        layoutDirection2 = layoutDirection;
                    }
                    if (($changed & 24576) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z17 = z15 | z5;
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        orientation2 = orientation;
                        if (!$composer.changed(orientation2)) {
                        }
                        invalid$iv = z17 | z9;
                        Object it$iv11 = $composer.rememberedValue();
                        if (!invalid$iv) {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                        $composer.endReplaceGroup();
                    } else {
                        orientation2 = orientation;
                    }
                    if ((196608 & $changed) == 131072) {
                    }
                    invalid$iv = z17 | z9;
                    Object it$iv12 = $composer.rememberedValue();
                    if (!invalid$iv) {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                    $composer.endReplaceGroup();
                } else {
                    z3 = reverseLayout;
                }
                if (($changed & 3072) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z18 = z14 | z4;
                if (((57344 & $changed) ^ 24576) > 16384) {
                    layoutDirection2 = layoutDirection;
                    if (!$composer.changed(layoutDirection2)) {
                        z5 = true;
                    }
                    boolean z19 = z18 | z5;
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        orientation2 = orientation;
                        if (!$composer.changed(orientation2)) {
                        }
                        invalid$iv = z19 | z9;
                        Object it$iv13 = $composer.rememberedValue();
                        if (!invalid$iv) {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                        $composer.endReplaceGroup();
                    } else {
                        orientation2 = orientation;
                    }
                    if ((196608 & $changed) == 131072) {
                    }
                    invalid$iv = z19 | z9;
                    Object it$iv14 = $composer.rememberedValue();
                    if (!invalid$iv) {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                    $composer.endReplaceGroup();
                } else {
                    layoutDirection2 = layoutDirection;
                }
                if (($changed & 24576) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z110 = z18 | z5;
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    orientation2 = orientation;
                    if (!$composer.changed(orientation2)) {
                    }
                    invalid$iv = z110 | z9;
                    Object it$iv15 = $composer.rememberedValue();
                    if (!invalid$iv) {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                    $composer.endReplaceGroup();
                } else {
                    orientation2 = orientation;
                }
                if ((196608 & $changed) == 131072) {
                }
                invalid$iv = z110 | z9;
                Object it$iv16 = $composer.rememberedValue();
                if (!invalid$iv) {
                    value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                    $composer.updateRememberedValue(value$iv);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                $composer.endReplaceGroup();
            } else {
                lazyLayoutBeyondBoundsState = state;
            }
            if (($changed & 48) == 32) {
                z = true;
            } else {
                z = false;
            }
            if ((($changed & 896) ^ 384) > 256) {
                lazyLayoutBeyondBoundsInfo = beyondBoundsInfo;
                if (!$composer.changed(lazyLayoutBeyondBoundsInfo)) {
                    z2 = true;
                }
                boolean z111 = z | z2;
                if ((($changed & 7168) ^ 3072) > 2048) {
                    z3 = reverseLayout;
                    if (!$composer.changed(z3)) {
                        z4 = true;
                    }
                    boolean z112 = z111 | z4;
                    if (((57344 & $changed) ^ 24576) > 16384) {
                        layoutDirection2 = layoutDirection;
                        if (!$composer.changed(layoutDirection2)) {
                            z5 = true;
                        }
                        boolean z113 = z112 | z5;
                        if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                            orientation2 = orientation;
                            if (!$composer.changed(orientation2)) {
                            }
                            invalid$iv = z113 | z9;
                            Object it$iv17 = $composer.rememberedValue();
                            if (!invalid$iv) {
                                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                                $composer.updateRememberedValue(value$iv);
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                            $composer.endReplaceGroup();
                        } else {
                            orientation2 = orientation;
                        }
                        if ((196608 & $changed) == 131072) {
                        }
                        invalid$iv = z113 | z9;
                        Object it$iv18 = $composer.rememberedValue();
                        if (!invalid$iv) {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                        $composer.endReplaceGroup();
                    } else {
                        layoutDirection2 = layoutDirection;
                    }
                    if (($changed & 24576) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z114 = z112 | z5;
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        orientation2 = orientation;
                        if (!$composer.changed(orientation2)) {
                        }
                        invalid$iv = z114 | z9;
                        Object it$iv19 = $composer.rememberedValue();
                        if (!invalid$iv) {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                        $composer.endReplaceGroup();
                    } else {
                        orientation2 = orientation;
                    }
                    if ((196608 & $changed) == 131072) {
                    }
                    invalid$iv = z114 | z9;
                    Object it$iv110 = $composer.rememberedValue();
                    if (!invalid$iv) {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                    $composer.endReplaceGroup();
                } else {
                    z3 = reverseLayout;
                }
                if (($changed & 3072) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z115 = z111 | z4;
                if (((57344 & $changed) ^ 24576) > 16384) {
                    layoutDirection2 = layoutDirection;
                    if (!$composer.changed(layoutDirection2)) {
                        z5 = true;
                    }
                    boolean z116 = z115 | z5;
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        orientation2 = orientation;
                        if (!$composer.changed(orientation2)) {
                        }
                        invalid$iv = z116 | z9;
                        Object it$iv111 = $composer.rememberedValue();
                        if (!invalid$iv) {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                        $composer.endReplaceGroup();
                    } else {
                        orientation2 = orientation;
                    }
                    if ((196608 & $changed) == 131072) {
                    }
                    invalid$iv = z116 | z9;
                    Object it$iv112 = $composer.rememberedValue();
                    if (!invalid$iv) {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                    $composer.endReplaceGroup();
                } else {
                    layoutDirection2 = layoutDirection;
                }
                if (($changed & 24576) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z117 = z115 | z5;
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    orientation2 = orientation;
                    if (!$composer.changed(orientation2)) {
                    }
                    invalid$iv = z117 | z9;
                    Object it$iv113 = $composer.rememberedValue();
                    if (!invalid$iv) {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                    $composer.endReplaceGroup();
                } else {
                    orientation2 = orientation;
                }
                if ((196608 & $changed) == 131072) {
                }
                invalid$iv = z117 | z9;
                Object it$iv114 = $composer.rememberedValue();
                if (!invalid$iv) {
                    value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                    $composer.updateRememberedValue(value$iv);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                $composer.endReplaceGroup();
            } else {
                lazyLayoutBeyondBoundsInfo = beyondBoundsInfo;
            }
            if (($changed & 384) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z118 = z | z2;
            if ((($changed & 7168) ^ 3072) > 2048) {
                z3 = reverseLayout;
                if (!$composer.changed(z3)) {
                    z4 = true;
                }
                boolean z119 = z118 | z4;
                if (((57344 & $changed) ^ 24576) > 16384) {
                    layoutDirection2 = layoutDirection;
                    if (!$composer.changed(layoutDirection2)) {
                        z5 = true;
                    }
                    boolean z1110 = z119 | z5;
                    if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                        orientation2 = orientation;
                        if (!$composer.changed(orientation2)) {
                        }
                        invalid$iv = z1110 | z9;
                        Object it$iv115 = $composer.rememberedValue();
                        if (!invalid$iv) {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                            $composer.updateRememberedValue(value$iv);
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                        $composer.endReplaceGroup();
                    } else {
                        orientation2 = orientation;
                    }
                    if ((196608 & $changed) == 131072) {
                    }
                    invalid$iv = z1110 | z9;
                    Object it$iv116 = $composer.rememberedValue();
                    if (!invalid$iv) {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                    $composer.endReplaceGroup();
                } else {
                    layoutDirection2 = layoutDirection;
                }
                if (($changed & 24576) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z1111 = z119 | z5;
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    orientation2 = orientation;
                    if (!$composer.changed(orientation2)) {
                    }
                    invalid$iv = z1111 | z9;
                    Object it$iv117 = $composer.rememberedValue();
                    if (!invalid$iv) {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                    $composer.endReplaceGroup();
                } else {
                    orientation2 = orientation;
                }
                if ((196608 & $changed) == 131072) {
                }
                invalid$iv = z1111 | z9;
                Object it$iv118 = $composer.rememberedValue();
                if (!invalid$iv) {
                    value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                    $composer.updateRememberedValue(value$iv);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                $composer.endReplaceGroup();
            } else {
                z3 = reverseLayout;
            }
            if (($changed & 3072) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z1112 = z118 | z4;
            if (((57344 & $changed) ^ 24576) > 16384) {
                layoutDirection2 = layoutDirection;
                if (!$composer.changed(layoutDirection2)) {
                    z5 = true;
                }
                boolean z1113 = z1112 | z5;
                if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                    orientation2 = orientation;
                    if (!$composer.changed(orientation2)) {
                    }
                    invalid$iv = z1113 | z9;
                    Object it$iv119 = $composer.rememberedValue();
                    if (!invalid$iv) {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                        $composer.updateRememberedValue(value$iv);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                    $composer.endReplaceGroup();
                } else {
                    orientation2 = orientation;
                }
                if ((196608 & $changed) == 131072) {
                }
                invalid$iv = z1113 | z9;
                Object it$iv1110 = $composer.rememberedValue();
                if (!invalid$iv) {
                    value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                    $composer.updateRememberedValue(value$iv);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                $composer.endReplaceGroup();
            } else {
                layoutDirection2 = layoutDirection;
            }
            if (($changed & 24576) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z1114 = z1112 | z5;
            if (((458752 & $changed) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072) {
                orientation2 = orientation;
                if (!$composer.changed(orientation2)) {
                }
                invalid$iv = z1114 | z9;
                Object it$iv1111 = $composer.rememberedValue();
                if (!invalid$iv) {
                    value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                    $composer.updateRememberedValue(value$iv);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
                $composer.endReplaceGroup();
            } else {
                orientation2 = orientation;
            }
            if ((196608 & $changed) == 131072) {
            }
            invalid$iv = z1114 | z9;
            Object it$iv1112 = $composer.rememberedValue();
            if (!invalid$iv) {
                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z3, layoutDirection2, orientation2);
                $composer.updateRememberedValue(value$iv);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            modifierThen = $this$lazyLayoutBeyondBoundsModifier.then((LazyLayoutBeyondBoundsModifierLocal) value$iv);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return modifierThen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void unsupportedDirection() {
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
    }
}
