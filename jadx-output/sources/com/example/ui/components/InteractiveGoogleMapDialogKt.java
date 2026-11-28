package com.example.ui.components;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.GpsFixedKt;
import androidx.compose.material.icons.filled.GpsNotFixedKt;
import androidx.compose.material.icons.filled.GpsOffKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.example.data.PandalItem;
import com.example.data.PandalRepository;
import com.example.location.LocationHelper;
import com.example.location.LocationStatus;
import com.example.location.LocationTracker;
import com.example.location.PandalCoordinates;
import com.example.ui.theme.ColorKt;
import com.example.utils.IntentUtils;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InteractiveGoogleMapDialog.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ac\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001aW\u0010\u000e\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010\u001a\u001a=\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010#\u001aI\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010+¨\u0006,²\u0006\f\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010'X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020.X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u000200X\u008a\u008e\u0002²\u0006\f\u00101\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u000200X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u000204X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u000204X\u008a\u0084\u0002²\u0006\u0016\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\tX\u008a\u0084\u0002²\u0006\u0016\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\tX\u008a\u0084\u0002"}, d2 = {"InteractiveGoogleMapDialog", "", "initialPandal", "Lcom/example/data/PandalItem;", "pandals", "", "onRequestLocationPermission", "Lkotlin/Function0;", "onOpenPandalDetail", "Lkotlin/Function1;", "onDismiss", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/data/PandalItem;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "GoogleMapViewContainer", "selectedPandal", "onMapReady", "Lcom/google/android/gms/maps/GoogleMap;", "onMarkerClick", "(Ljava/util/List;Lcom/example/data/PandalItem;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "rememberMapViewWithLifecycle", "Lcom/google/android/gms/maps/MapView;", "context", "Landroid/content/Context;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;Landroidx/compose/runtime/Composer;I)Lcom/google/android/gms/maps/MapView;", "MapStatusBanner", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "title", "", "subtitle", "actionLabel", "onAction", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SelectedPandalMapCard", "pandal", "userLocation", "Landroid/location/Location;", "onOpenDetail", "onOpenExternalDirections", "onClose", "(Lcom/example/data/PandalItem;Landroid/location/Location;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "locationStatus", "Lcom/example/location/LocationStatus;", "isMapReady", "", "googleMapInstance", "isVisible", "dialogScale", "", "dialogAlpha", "currentOnMapReady", "currentOnMarkerClick"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class InteractiveGoogleMapDialogKt {

    /* JADX INFO: compiled from: InteractiveGoogleMapDialog.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit GoogleMapViewContainer$lambda$82(List list, PandalItem pandalItem, Function1 function1, Function1 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        GoogleMapViewContainer(list, pandalItem, function1, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$71(PandalItem pandalItem, List list, Function0 function0, Function1 function1, Function0 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InteractiveGoogleMapDialog(pandalItem, list, function0, function1, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit MapStatusBanner$lambda$95(ImageVector imageVector, String str, String str2, String str3, Function0 function0, int i, Composer composer, int i2) {
        MapStatusBanner(imageVector, str, str2, str3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SelectedPandalMapCard$lambda$110(PandalItem pandalItem, Location location, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        SelectedPandalMapCard(pandalItem, location, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02df  */
    /* JADX WARN: Code duplicated, block: B:123:0x030d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0320  */
    /* JADX WARN: Code duplicated, block: B:127:0x0356  */
    /* JADX WARN: Code duplicated, block: B:128:0x0373  */
    /* JADX WARN: Code duplicated, block: B:131:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:132:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:135:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:136:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:140:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:143:0x0429  */
    /* JADX WARN: Code duplicated, block: B:144:0x042b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0448  */
    /* JADX WARN: Code duplicated, block: B:154:0x04b2  */
    public static final void InteractiveGoogleMapDialog(PandalItem initialPandal, List<PandalItem> list, final Function0<Unit> onRequestLocationPermission, final Function1<? super PandalItem, Unit> onOpenPandalDetail, final Function0<Unit> onDismiss, Modifier modifier, Composer $composer, final int $changed, final int i) {
        PandalItem initialPandal2;
        List<PandalItem> allPandals;
        Modifier modifier2;
        int $dirty;
        PandalItem initialPandal3;
        List<PandalItem> list2;
        Modifier.Companion modifier3;
        Object objMutableStateOf$default;
        Object objMutableStateOf$default2;
        Object objMutableStateOf$default3;
        Object objMutableStateOf$default4;
        Object objMutableStateOf$default5;
        Object locationTracker;
        LocationTracker locationTracker2;
        MutableState googleMapInstance$delegate;
        MutableState googleMapInstance$delegate2;
        final LocationTracker locationTracker3;
        InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1 interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1;
        boolean zChangedInstance;
        Object obj;
        Object objRememberedValue;
        Object objMutableStateOf$default6;
        final MutableState isVisible$delegate;
        Object objRememberedValue2;
        Object compositionScopedCoroutineScopeCanceller;
        final CoroutineScope coroutineScope;
        Object objRememberedValue3;
        InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1 interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1;
        float f;
        boolean z;
        boolean zChangedInstance2;
        Object obj2;
        Composer $composer2;
        final PandalItem initialPandal4;
        final Modifier modifier4;
        final List<PandalItem> list3;
        Intrinsics.checkNotNullParameter(onRequestLocationPermission, "onRequestLocationPermission");
        Intrinsics.checkNotNullParameter(onOpenPandalDetail, "onOpenPandalDetail");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(-656034790);
        ComposerKt.sourceInformation($composer3, "C(InteractiveGoogleMapDialog)P(!1,5,4,3,2)134@6151L7,135@6185L42,136@6252L44,137@6323L76,138@6422L34,139@6486L45,141@6559L37,176@8087L41,176@8066L62,181@8210L87,181@8187L110,188@8383L34,189@8443L24,191@8494L32,191@8473L53,195@8551L226,204@8802L168,219@9208L18,225@9409L12001,218@9173L12237:InteractiveGoogleMapDialog.kt#qonjpd");
        int $dirty2 = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty2 |= 6;
            initialPandal2 = initialPandal;
        } else if (($changed & 6) == 0) {
            initialPandal2 = initialPandal;
            $dirty2 |= $composer3.changed(initialPandal2) ? 4 : 2;
        } else {
            initialPandal2 = initialPandal;
        }
        if (($changed & 48) == 0) {
            if ((i & 2) == 0) {
                allPandals = list;
                int i3 = $composer3.changedInstance(allPandals) ? 32 : 16;
                $dirty2 |= i3;
            } else {
                allPandals = list;
            }
            $dirty2 |= i3;
        } else {
            allPandals = list;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changedInstance(onRequestLocationPermission) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changedInstance(onOpenPandalDetail) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changedInstance(onDismiss) ? 16384 : 8192;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            modifier2 = modifier;
        } else if ((196608 & $changed) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer3.changed(modifier2) ? 131072 : 65536;
        } else {
            modifier2 = modifier;
        }
        if ((74899 & $dirty2) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            initialPandal4 = initialPandal2;
            list3 = allPandals;
            modifier4 = modifier2;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) != 0 && !$composer3.getDefaultsInvalid()) {
                $composer3.skipToGroupEnd();
                if ((i & 2) != 0) {
                    $dirty2 &= -113;
                }
                PandalItem pandalItem = initialPandal2;
                $dirty = $dirty2;
                initialPandal3 = pandalItem;
                list2 = allPandals;
                modifier3 = modifier2;
            } else {
                if (i2 != 0) {
                    initialPandal2 = null;
                }
                if ((i & 2) != 0) {
                    $dirty2 &= -113;
                    allPandals = PandalRepository.INSTANCE.getAllPandals();
                }
                if (i4 == 0) {
                    PandalItem pandalItem2 = initialPandal2;
                    $dirty = $dirty2;
                    initialPandal3 = pandalItem2;
                    list2 = allPandals;
                    modifier3 = modifier2;
                } else {
                    modifier3 = Modifier.INSTANCE;
                    PandalItem pandalItem3 = initialPandal2;
                    $dirty = $dirty2;
                    initialPandal3 = pandalItem3;
                    list2 = allPandals;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-656034790, $dirty, -1, "com.example.ui.components.InteractiveGoogleMapDialog (InteractiveGoogleMapDialog.kt:133)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 910771204, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            Object objRememberedValue4 = $composer3.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(initialPandal3, null, 2, null);
                $composer3.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue4;
            }
            final MutableState selectedPandal$delegate = (MutableState) objMutableStateOf$default;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 910773350, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            Object objRememberedValue5 = $composer3.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(objMutableStateOf$default2);
            } else {
                objMutableStateOf$default2 = objRememberedValue5;
            }
            final MutableState userLocation$delegate = (MutableState) objMutableStateOf$default2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 910775654, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            Object objRememberedValue6 = $composer3.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(LocationHelper.determineLocationStatus$default(LocationHelper.INSTANCE, context, false, 2, null), null, 2, null);
                $composer3.updateRememberedValue(objMutableStateOf$default3);
            } else {
                objMutableStateOf$default3 = objRememberedValue6;
            }
            MutableState locationStatus$delegate = (MutableState) objMutableStateOf$default3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 910778780, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            Object objRememberedValue7 = $composer3.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(objMutableStateOf$default4);
            } else {
                objMutableStateOf$default4 = objRememberedValue7;
            }
            final MutableState isMapReady$delegate = (MutableState) objMutableStateOf$default4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 910780839, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            Object objRememberedValue8 = $composer3.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(objMutableStateOf$default5);
            } else {
                objMutableStateOf$default5 = objRememberedValue8;
            }
            MutableState googleMapInstance$delegate3 = (MutableState) objMutableStateOf$default5;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 910783167, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            Object objRememberedValue9 = $composer3.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                locationTracker = new LocationTracker(context);
                $composer3.updateRememberedValue(locationTracker);
            } else {
                locationTracker = objRememberedValue9;
            }
            LocationTracker locationTracker4 = (LocationTracker) locationTracker;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 910832067, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            boolean zChangedInstance3 = $composer3.changedInstance(context) | $composer3.changedInstance(locationTracker4);
            Object objRememberedValue10 = $composer3.rememberedValue();
            if (!zChangedInstance3) {
                locationTracker2 = locationTracker4;
                if (objRememberedValue10 != Composer.INSTANCE.getEmpty()) {
                    googleMapInstance$delegate2 = googleMapInstance$delegate3;
                    interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1 = objRememberedValue10;
                    googleMapInstance$delegate = locationStatus$delegate;
                    locationTracker3 = locationTracker2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1, $composer3, 6);
                Unit unit2 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 910836049, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
                zChangedInstance = $composer3.changedInstance(locationTracker3);
                Object objRememberedValue11 = $composer3.rememberedValue();
                if (!zChangedInstance || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$22$lambda$21(locationTracker3, (DisposableEffectScope) obj3);
                        }
                    };
                    $composer3.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue11;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                EffectsKt.DisposableEffect(unit2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) obj, $composer3, 6);
                ComposerKt.sourceInformationMarkerStart($composer3, 910841532, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
                objRememberedValue = $composer3.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf((boolean) r0), null, 2, null);
                    $composer3.updateRememberedValue(objMutableStateOf$default6);
                } else {
                    objMutableStateOf$default6 = objRememberedValue;
                }
                isVisible$delegate = (MutableState) objMutableStateOf$default6;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart($composer3, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue2 = $composer3.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3));
                    $composer3.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                } else {
                    compositionScopedCoroutineScopeCanceller = objRememberedValue2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) compositionScopedCoroutineScopeCanceller).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Unit unit3 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 910845082, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
                objRememberedValue3 = $composer3.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1 = new InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1(isVisible$delegate, null);
                    $composer3.updateRememberedValue(interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1);
                } else {
                    interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1 = objRememberedValue3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                EffectsKt.LaunchedEffect(unit3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1, $composer3, 6);
                if (InteractiveGoogleMapDialog$lambda$24(isVisible$delegate)) {
                    f = 1.0f;
                } else {
                    f = 0.92f;
                }
                final LocationTracker locationTracker5 = locationTracker3;
                final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.spring$default(0.8f, 380.0f, null, 4, null), 0.0f, "map_dialog_spring_scale", null, $composer3, 3120, 20);
                final State<Float> stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(InteractiveGoogleMapDialog$lambda$24(isVisible$delegate) ? 1.0f : 0.0f, AnimationSpecKt.tween$default(190, 0, null, 6, null), 0.0f, "map_dialog_fade_alpha", null, $composer3, 3120, 20);
                ComposerKt.sourceInformationMarkerStart($composer3, 910867916, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
                if ((57344 & $dirty) == 16384) {
                    z = true;
                } else {
                    z = false;
                }
                zChangedInstance2 = $composer3.changedInstance(coroutineScope) | z;
                Object objRememberedValue12 = $composer3.rememberedValue();
                if (!zChangedInstance2 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$30$lambda$29(onDismiss, coroutineScope, isVisible$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue12;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                PandalItem initialPandal5 = initialPandal3;
                final MutableState locationStatus$delegate2 = googleMapInstance$delegate;
                final MutableState locationStatus$delegate3 = googleMapInstance$delegate2;
                final Modifier modifier5 = modifier3;
                final List pandals = list2;
                AndroidDialog_androidKt.Dialog((Function0) obj2, new DialogProperties(true, false, false), ComposableLambdaKt.rememberComposableLambda(-641931151, true, new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70(modifier5, stateAnimateFloatAsState, stateAnimateFloatAsState2, pandals, context, selectedPandal$delegate, locationStatus$delegate3, isMapReady$delegate, userLocation$delegate, onRequestLocationPermission, locationTracker5, onDismiss, coroutineScope, isVisible$delegate, locationStatus$delegate2, onOpenPandalDetail, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer3, 54), $composer3, 432, 0);
                $composer2 = $composer3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                initialPandal4 = initialPandal5;
                modifier4 = modifier3;
                list3 = list2;
            } else {
                locationTracker2 = locationTracker4;
            }
            InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1 interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$2 = new InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1(context, locationTracker2, locationStatus$delegate, userLocation$delegate, googleMapInstance$delegate3, selectedPandal$delegate, null);
            googleMapInstance$delegate = locationStatus$delegate;
            googleMapInstance$delegate2 = googleMapInstance$delegate3;
            locationTracker3 = locationTracker2;
            interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1 = interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$2;
            $composer3.updateRememberedValue(interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$1$1, $composer3, 6);
            Unit unit4 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 910836049, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            zChangedInstance = $composer3.changedInstance(locationTracker3);
            Object objRememberedValue13 = $composer3.rememberedValue();
            if (zChangedInstance) {
                obj = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$22$lambda$21(locationTracker3, (DisposableEffectScope) obj3);
                    }
                };
                $composer3.updateRememberedValue(obj);
            } else {
                obj = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$22$lambda$21(locationTracker3, (DisposableEffectScope) obj3);
                    }
                };
                $composer3.updateRememberedValue(obj);
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.DisposableEffect(unit4, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) obj, $composer3, 6);
            ComposerKt.sourceInformationMarkerStart($composer3, 910841532, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            objRememberedValue = $composer3.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf((boolean) r0), null, 2, null);
                $composer3.updateRememberedValue(objMutableStateOf$default6);
            } else {
                objMutableStateOf$default6 = objRememberedValue;
            }
            isVisible$delegate = (MutableState) objMutableStateOf$default6;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue2 = $composer3.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3));
                $composer3.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            } else {
                compositionScopedCoroutineScopeCanceller = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) compositionScopedCoroutineScopeCanceller).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Unit unit5 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 910845082, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            objRememberedValue3 = $composer3.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1 = new InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1(isVisible$delegate, null);
                $composer3.updateRememberedValue(interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1);
            } else {
                interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1 = objRememberedValue3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.LaunchedEffect(unit5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) interactiveGoogleMapDialogKt$InteractiveGoogleMapDialog$3$1, $composer3, 6);
            if (InteractiveGoogleMapDialog$lambda$24(isVisible$delegate)) {
                f = 1.0f;
            } else {
                f = 0.92f;
            }
            final LocationTracker locationTracker6 = locationTracker3;
            final State stateAnimateFloatAsState3 = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.spring$default(0.8f, 380.0f, null, 4, null), 0.0f, "map_dialog_spring_scale", null, $composer3, 3120, 20);
            final State stateAnimateFloatAsState4 = AnimateAsStateKt.animateFloatAsState(InteractiveGoogleMapDialog$lambda$24(isVisible$delegate) ? 1.0f : 0.0f, AnimationSpecKt.tween$default(190, 0, null, 6, null), 0.0f, "map_dialog_fade_alpha", null, $composer3, 3120, 20);
            ComposerKt.sourceInformationMarkerStart($composer3, 910867916, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            if ((57344 & $dirty) == 16384) {
                z = true;
            } else {
                z = false;
            }
            zChangedInstance2 = $composer3.changedInstance(coroutineScope) | z;
            Object objRememberedValue14 = $composer3.rememberedValue();
            if (zChangedInstance2) {
                obj2 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$30$lambda$29(onDismiss, coroutineScope, isVisible$delegate);
                    }
                };
                $composer3.updateRememberedValue(obj2);
            } else {
                obj2 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$30$lambda$29(onDismiss, coroutineScope, isVisible$delegate);
                    }
                };
                $composer3.updateRememberedValue(obj2);
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            PandalItem initialPandal6 = initialPandal3;
            final MutableState locationStatus$delegate4 = googleMapInstance$delegate;
            final MutableState locationStatus$delegate5 = googleMapInstance$delegate2;
            final Modifier modifier6 = modifier3;
            final List pandals2 = list2;
            AndroidDialog_androidKt.Dialog((Function0) obj2, new DialogProperties(true, false, false), ComposableLambdaKt.rememberComposableLambda(-641931151, true, new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70(modifier6, stateAnimateFloatAsState3, stateAnimateFloatAsState4, pandals2, context, selectedPandal$delegate, locationStatus$delegate5, isMapReady$delegate, userLocation$delegate, onRequestLocationPermission, locationTracker6, onDismiss, coroutineScope, isVisible$delegate, locationStatus$delegate4, onOpenPandalDetail, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer3, 54), $composer3, 432, 0);
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            initialPandal4 = initialPandal6;
            modifier4 = modifier3;
            list3 = list2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$71(initialPandal4, list3, onRequestLocationPermission, onOpenPandalDetail, onDismiss, modifier4, $changed, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final PandalItem InteractiveGoogleMapDialog$lambda$1(MutableState<PandalItem> mutableState) {
        return mutableState.getValue();
    }

    private static final Location InteractiveGoogleMapDialog$lambda$4(MutableState<Location> mutableState) {
        return mutableState.getValue();
    }

    private static final LocationStatus InteractiveGoogleMapDialog$lambda$7(MutableState<LocationStatus> mutableState) {
        return mutableState.getValue();
    }

    private static final void InteractiveGoogleMapDialog$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final GoogleMap InteractiveGoogleMapDialog$lambda$13(MutableState<GoogleMap> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InteractiveGoogleMapDialog$checkAndRefreshLocation(final Context context, LocationTracker locationTracker, MutableState<LocationStatus> mutableState, final MutableState<Location> mutableState2, final MutableState<GoogleMap> mutableState3, final MutableState<PandalItem> mutableState4) {
        LocationStatus status = LocationHelper.determineLocationStatus$default(LocationHelper.INSTANCE, context, false, 2, null);
        mutableState.setValue(status);
        if (LocationHelper.INSTANCE.hasAnyLocationPermission(context) && LocationHelper.INSTANCE.isGpsEnabled(context)) {
            LocationTracker.getCurrentLocation$default(locationTracker, new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$checkAndRefreshLocation$lambda$17(mutableState2, mutableState3, context, mutableState4, (Location) obj);
                }
            }, null, 2, null);
            locationTracker.startLocationUpdates(15000L, new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$checkAndRefreshLocation$lambda$18(mutableState2, (Location) obj);
                }
            });
        }
    }

    static final Unit InteractiveGoogleMapDialog$checkAndRefreshLocation$lambda$17(MutableState $userLocation$delegate, MutableState $googleMapInstance$delegate, Context $context, MutableState $selectedPandal$delegate, Location loc) {
        $userLocation$delegate.setValue(loc);
        GoogleMap googleMapInteractiveGoogleMapDialog$lambda$13 = InteractiveGoogleMapDialog$lambda$13($googleMapInstance$delegate);
        if (googleMapInteractiveGoogleMapDialog$lambda$13 != null) {
            try {
                if (LocationHelper.INSTANCE.hasAnyLocationPermission($context)) {
                    googleMapInteractiveGoogleMapDialog$lambda$13.setMyLocationEnabled(true);
                    googleMapInteractiveGoogleMapDialog$lambda$13.getUiSettings().setMyLocationButtonEnabled(true);
                }
            } catch (SecurityException e) {
            }
            if (InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate) == null && loc != null) {
                googleMapInteractiveGoogleMapDialog$lambda$13.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(loc.getLatitude(), loc.getLongitude()), 14.5f));
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$checkAndRefreshLocation$lambda$18(MutableState $userLocation$delegate, Location loc) {
        Intrinsics.checkNotNullParameter(loc, "loc");
        $userLocation$delegate.setValue(loc);
        return Unit.INSTANCE;
    }

    static final DisposableEffectResult InteractiveGoogleMapDialog$lambda$22$lambda$21(final LocationTracker $locationTracker, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$lambda$22$lambda$21$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $locationTracker.stopLocationUpdates();
            }
        };
    }

    private static final boolean InteractiveGoogleMapDialog$lambda$24(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InteractiveGoogleMapDialog$lambda$25(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final float InteractiveGoogleMapDialog$lambda$27(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float InteractiveGoogleMapDialog$lambda$28(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    static /* synthetic */ void InteractiveGoogleMapDialog$animateClose$default(Function0 function0, CoroutineScope coroutineScope, MutableState mutableState, Function0 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = function0;
        }
        InteractiveGoogleMapDialog$animateClose(function0, coroutineScope, mutableState, function1);
    }

    private static final void InteractiveGoogleMapDialog$animateClose(Function0<Unit> function0, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Function0<Unit> function1) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InteractiveGoogleMapDialogKt$InteractiveGoogleMapDialog$animateClose$1(function1, mutableState, null), 3, null);
    }

    static final Unit InteractiveGoogleMapDialog$lambda$30$lambda$29(Function0 $onDismiss, CoroutineScope $coroutineScope, MutableState $isVisible$delegate) {
        InteractiveGoogleMapDialog$animateClose$default($onDismiss, $coroutineScope, $isVisible$delegate, null, 8, null);
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70(Modifier $modifier, final State $dialogScale$delegate, final State $dialogAlpha$delegate, final List $pandals, final Context $context, final MutableState $selectedPandal$delegate, final MutableState $googleMapInstance$delegate, final MutableState $isMapReady$delegate, final MutableState $userLocation$delegate, final Function0 $onRequestLocationPermission, final LocationTracker $locationTracker, final Function0 $onDismiss, final CoroutineScope $coroutineScope, final MutableState $isVisible$delegate, final MutableState $locationStatus$delegate, final Function1 $onOpenPandalDetail, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C229@9522L141,236@9768L11636,226@9419L11985:InteractiveGoogleMapDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-641931151, $changed, -1, "com.example.ui.components.InteractiveGoogleMapDialog.<anonymous> (InteractiveGoogleMapDialog.kt:226)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default($modifier, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer, 1579458270, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            boolean zChanged = $composer.changed($dialogScale$delegate) | $composer.changed($dialogAlpha$delegate);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$32$lambda$31($dialogScale$delegate, $dialogAlpha$delegate, (GraphicsLayerScope) obj2);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            SurfaceKt.m2543SurfaceT9BRK9s(TestTagKt.testTag(GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default, (Function1) obj), "interactive_google_map_dialog"), null, ColorKt.getDarkBackground(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(63424460, true, new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69($pandals, $context, $selectedPandal$delegate, $googleMapInstance$delegate, $isMapReady$delegate, $userLocation$delegate, $onRequestLocationPermission, $locationTracker, $onDismiss, $coroutineScope, $isVisible$delegate, $locationStatus$delegate, $onOpenPandalDetail, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 12582912, 122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$32$lambda$31(State $dialogScale$delegate, State $dialogAlpha$delegate, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(InteractiveGoogleMapDialog$lambda$27($dialogScale$delegate));
        graphicsLayer.setScaleY(InteractiveGoogleMapDialog$lambda$27($dialogScale$delegate));
        graphicsLayer.setAlpha(InteractiveGoogleMapDialog$lambda$28($dialogAlpha$delegate));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0748  */
    /* JADX WARN: Code duplicated, block: B:104:0x075e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x0830  */
    /* JADX WARN: Code duplicated, block: B:109:0x083c  */
    /* JADX WARN: Code duplicated, block: B:112:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:122:0x0988  */
    /* JADX WARN: Code duplicated, block: B:125:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:127:0x09ec  */
    /* JADX WARN: Code duplicated, block: B:131:0x0a02  */
    /* JADX WARN: Code duplicated, block: B:133:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:141:0x0a7f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0aa5  */
    /* JADX WARN: Code duplicated, block: B:145:0x0aa9  */
    /* JADX WARN: Code duplicated, block: B:147:0x0ad0  */
    /* JADX WARN: Code duplicated, block: B:151:0x0adb  */
    /* JADX WARN: Code duplicated, block: B:153:0x0b01  */
    /* JADX WARN: Code duplicated, block: B:155:0x0b05  */
    /* JADX WARN: Code duplicated, block: B:157:0x0b19  */
    /* JADX WARN: Code duplicated, block: B:159:0x0b40  */
    /* JADX WARN: Code duplicated, block: B:163:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0b6d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:172:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:176:0x0bea  */
    /* JADX WARN: Code duplicated, block: B:177:0x0bed  */
    /* JADX WARN: Code duplicated, block: B:180:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:181:0x0c10  */
    /* JADX WARN: Code duplicated, block: B:184:0x0c3e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0c49  */
    /* JADX WARN: Code duplicated, block: B:188:0x0cc4  */
    /* JADX WARN: Code duplicated, block: B:191:0x0cca  */
    /* JADX WARN: Code duplicated, block: B:36:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:37:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:40:0x0286  */
    /* JADX WARN: Code duplicated, block: B:43:0x0292  */
    /* JADX WARN: Code duplicated, block: B:44:0x0298  */
    /* JADX WARN: Code duplicated, block: B:55:0x0406  */
    /* JADX WARN: Code duplicated, block: B:58:0x0412  */
    /* JADX WARN: Code duplicated, block: B:59:0x0418  */
    /* JADX WARN: Code duplicated, block: B:70:0x0533  */
    /* JADX WARN: Code duplicated, block: B:73:0x053f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0545  */
    /* JADX WARN: Code duplicated, block: B:85:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:88:0x0602  */
    /* JADX WARN: Code duplicated, block: B:89:0x0609  */
    /* JADX WARN: Code duplicated, block: B:93:0x0705  */
    /* JADX WARN: Code duplicated, block: B:96:0x0711  */
    /* JADX WARN: Code duplicated, block: B:97:0x0717  */
    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69(List $pandals, Context $context, final MutableState $selectedPandal$delegate, final MutableState $googleMapInstance$delegate, final MutableState $isMapReady$delegate, final MutableState $userLocation$delegate, final Function0 $onRequestLocationPermission, LocationTracker $locationTracker, final Function0 $onDismiss, final CoroutineScope $coroutineScope, final MutableState $isVisible$delegate, final MutableState $locationStatus$delegate, final Function1 $onOpenPandalDetail, Composer $composer, int $changed) {
        Composer composer;
        Object obj;
        final MutableState mutableState;
        Object objRememberedValue;
        Object obj2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer composerM3652constructorimpl;
        Composer composer2;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function1;
        Composer composerM3652constructorimpl2;
        Composer composer3;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function2;
        Composer composerM3652constructorimpl3;
        boolean zChanged;
        Object objRememberedValue2;
        Composer composer4;
        Composer composer5;
        int currentCompositeKeyHash4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function3;
        Composer composerM3652constructorimpl4;
        String name;
        final LocationTracker locationTracker;
        LocationStatus locationStatusInteractiveGoogleMapDialog$lambda$7;
        final MutableState mutableState2;
        Composer composer6;
        Composer composer7;
        Object objRememberedValue3;
        Object obj3;
        boolean zChangedInstance;
        Object obj4;
        boolean zChangedInstance2;
        Object obj5;
        boolean zChangedInstance3;
        Object obj6;
        boolean z;
        Composer composer8;
        Object objRememberedValue4;
        Object obj7;
        Composer composer9;
        Object objRememberedValue5;
        Object obj8;
        boolean zChanged2;
        Object obj9;
        Object obj10;
        final Context context = $context;
        ComposerKt.sourceInformation($composer, "C237@9782L11612:InteractiveGoogleMapDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(63424460, $changed, -1, "com.example.ui.components.InteractiveGoogleMapDialog.<anonymous>.<anonymous> (InteractiveGoogleMapDialog.kt:237)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierFillMaxSize$default);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor5);
            } else {
                $composer.useNode();
            }
            Composer composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash);
            }
            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i3 = ((6 >> 6) & 112) | 6;
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1757387371, "C242@10065L1744,274@11847L95,239@9916L2044,280@12063L8186,434@20495L6,435@20577L6,440@20800L580,432@20358L1022:InteractiveGoogleMapDialog.kt#qonjpd");
            PandalItem pandalItemInteractiveGoogleMapDialog$lambda$1 = InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 1328778454, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            boolean zChangedInstance4 = $composer.changedInstance(context);
            Composer composer10 = $composer;
            Object objRememberedValue6 = $composer.rememberedValue();
            if (zChangedInstance4) {
                composer = $composer;
            } else {
                composer = $composer;
                if (objRememberedValue6 != Composer.INSTANCE.getEmpty()) {
                    obj = objRememberedValue6;
                    mutableState = $selectedPandal$delegate;
                }
                Function1 function4 = (Function1) obj;
                ComposerKt.sourceInformationMarkerEnd(r3);
                ComposerKt.sourceInformationMarkerStart($composer, 1328833829, r2);
                objRememberedValue = $composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj11) {
                            return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$36$lambda$35(mutableState, (PandalItem) obj11);
                        }
                    };
                    $composer.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                GoogleMapViewContainer($pandals, pandalItemInteractiveGoogleMapDialog$lambda$1, function4, (Function1) obj2, null, $composer, 3072, 16);
                Modifier modifierM670padding3ABfNKs = PaddingKt.m670padding3ABfNKs(WindowInsetsPadding_androidKt.statusBarsPadding(r34.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getTopCenter())), Dp.m6622constructorimpl(14));
                Arrangement.Vertical verticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, r5);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierM670padding3ABfNKs);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i4 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl($composer);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -768479200, "C289@12436L4524:InteractiveGoogleMapDialog.kt#qonjpd");
                composer2 = $composer;
                Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18))), Dp.m6622constructorimpl(14), Dp.m6622constructorimpl(10));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, r5);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierM671paddingVpY3zN4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i7 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor2;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash3);
                }
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i9 = ((432 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                composer3 = $composer;
                ComposerKt.sourceInformationMarkerStart($composer, 971359607, "C299@13002L2360:InteractiveGoogleMapDialog.kt#qonjpd");
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, r5);
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i10 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor3;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash4);
                }
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = (i10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i12 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1969559713, "C304@13252L18,303@13198L858,320@14086L40,322@14156L1180:InteractiveGoogleMapDialog.kt#qonjpd");
                ComposerKt.sourceInformationMarkerStart($composer, 2003196442, r2);
                zChanged = $composer.changed($onDismiss) | $composer.changedInstance($coroutineScope);
                objRememberedValue2 = $composer.rememberedValue();
                if (zChanged) {
                    composer4 = $composer;
                } else {
                    composer4 = $composer;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(38)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_dialog_back_button"), false, null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$503780811$app(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    composer5 = composer4;
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), composer5, 6);
                    ComposerKt.sourceInformationMarkerStart(composer5, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Modifier modifier = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composer5.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer5, modifier);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int i13 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer5.startReusableNode();
                    if (composer5.getInserting()) {
                        function3 = constructor4;
                        composer5.createNode(function3);
                    } else {
                        function3 = constructor4;
                        composer5.useNode();
                    }
                    composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer5);
                    Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash5);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i14 = (i13 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer5, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i15 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer5, 1596681724, "C325@14329L10,323@14197L540,335@14968L10,333@14770L536:InteractiveGoogleMapDialog.kt#qonjpd");
                    TextKt.m2693Text4IGK_g("শারদ ভ্রমণ • Live Map", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer5, 6, 3120, 55294);
                    if (InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate) != null) {
                        PandalItem pandalItemInteractiveGoogleMapDialog$lambda$2 = InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate);
                        Intrinsics.checkNotNull(pandalItemInteractiveGoogleMapDialog$lambda$2);
                        name = pandalItemInteractiveGoogleMapDialog$lambda$2.getName();
                    } else {
                        name = "Kolkata & Kalyani Durga Puja Map";
                    }
                    TextKt.m2693Text4IGK_g(name, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer5, 0, 3120, 55294);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (LocationHelper.INSTANCE.hasAnyLocationPermission(context) || !LocationHelper.INSTANCE.isGpsEnabled(context)) {
                        locationTracker = $locationTracker;
                        composer2 = composer2;
                        composer3 = composer3;
                        $composer.startReplaceGroup(958338614);
                    } else {
                        $composer.startReplaceGroup(973796702);
                        ComposerKt.sourceInformation($composer, "348@15622L576,347@15568L1344");
                        ComposerKt.sourceInformationMarkerStart($composer, -799869332, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
                        boolean zChangedInstance5 = $composer.changedInstance(context) | $composer.changedInstance($locationTracker);
                        Object objRememberedValue7 = $composer.rememberedValue();
                        if (zChangedInstance5 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            locationTracker = $locationTracker;
                            obj10 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$44$lambda$43$lambda$42(context, locationTracker, $locationStatus$delegate, $userLocation$delegate, $googleMapInstance$delegate, $selectedPandal$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj10);
                        } else {
                            locationTracker = $locationTracker;
                            obj10 = objRememberedValue7;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        IconButtonKt.IconButton((Function0) obj10, TestTagKt.testTag(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(38)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getEmberOrangePrimary(), null, 2, null), "map_recenter_button"), false, null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.m6978getLambda$153505420$app(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    locationStatusInteractiveGoogleMapDialog$lambda$7 = InteractiveGoogleMapDialog$lambda$7($locationStatus$delegate);
                    if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.Denied) {
                        composer7 = $composer;
                        composer7.startReplaceGroup(-764010210);
                        ComposerKt.sourceInformation(composer7, "383@17574L163,378@17195L572");
                        ImageVector gpsNotFixed = GpsNotFixedKt.getGpsNotFixed(Icons.Filled.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1410106189, r2);
                        zChanged2 = composer7.changed($onRequestLocationPermission) | composer7.changedInstance(context) | composer7.changedInstance(locationTracker);
                        Object objRememberedValue8 = composer7.rememberedValue();
                        if (!zChanged2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            composer6 = $composer;
                            final LocationTracker locationTracker2 = locationTracker;
                            obj9 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda33
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$46$lambda$45($onRequestLocationPermission, context, locationTracker2, $locationStatus$delegate, $userLocation$delegate, $googleMapInstance$delegate, $selectedPandal$delegate);
                                }
                            };
                            context = context;
                            mutableState2 = $selectedPandal$delegate;
                            composer7.updateRememberedValue(obj9);
                        } else {
                            composer6 = $composer;
                            mutableState2 = $selectedPandal$delegate;
                            obj9 = objRememberedValue8;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        MapStatusBanner(gpsNotFixed, "Location Permission Required", "Grant location permission to view your real-time position on the map.", "Grant Permission", (Function0) obj9, composer7, 3504);
                        composer7.endReplaceGroup();
                    } else {
                        mutableState2 = $selectedPandal$delegate;
                        composer6 = $composer;
                        composer10 = composer10;
                        composer7 = $composer;
                        if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.PermanentlyDenied) {
                            composer7.startReplaceGroup(-763327776);
                            ComposerKt.sourceInformation(composer7, "395@18256L43,390@17887L442");
                            ImageVector settings = SettingsKt.getSettings(Icons.Filled.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer7, -1410084485, r2);
                            zChangedInstance3 = composer7.changedInstance(context);
                            Object objRememberedValue9 = composer7.rememberedValue();
                            if (!zChangedInstance3 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                obj6 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda34
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$48$lambda$47(context);
                                    }
                                };
                                composer7.updateRememberedValue(obj6);
                            } else {
                                obj6 = objRememberedValue9;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            MapStatusBanner(settings, "Location Permission Disabled", "Enable location permission from Settings to see live positioning.", "Open Settings", (Function0) obj6, composer7, 3504);
                            composer7.endReplaceGroup();
                        } else if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.GpsDisabled) {
                            composer7.startReplaceGroup(-762776131);
                            ComposerKt.sourceInformation(composer7, "404@18810L48,399@18443L445");
                            ImageVector gpsOff = GpsOffKt.getGpsOff(Icons.Filled.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer7, -1410066752, r2);
                            zChangedInstance2 = composer7.changedInstance(context);
                            Object objRememberedValue10 = composer7.rememberedValue();
                            if (!zChangedInstance2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                obj5 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda35
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$50$lambda$49(context);
                                    }
                                };
                                composer7.updateRememberedValue(obj5);
                            } else {
                                obj5 = objRememberedValue10;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            MapStatusBanner(gpsOff, "Location Services Turned Off", "Please enable GPS/Location in device settings to view your position.", "Enable GPS", (Function0) obj5, composer7, 3504);
                            composer7.endReplaceGroup();
                        } else if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.Granted) {
                            composer7.startReplaceGroup(-762218658);
                            ComposerKt.sourceInformation(composer7, "");
                            if (((LocationStatus.Granted) locationStatusInteractiveGoogleMapDialog$lambda$7).isPrecise()) {
                                composer7.startReplaceGroup(-781058350);
                            } else {
                                composer7.startReplaceGroup(-762077236);
                                ComposerKt.sourceInformation(composer7, "415@19559L43,410@19150L486");
                                ImageVector gpsFixed = GpsFixedKt.getGpsFixed(Icons.Filled.INSTANCE);
                                ComposerKt.sourceInformationMarkerStart(composer7, -1410042789, r2);
                                zChangedInstance = composer7.changedInstance(context);
                                Object objRememberedValue11 = composer7.rememberedValue();
                                if (!zChangedInstance || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                    obj4 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda36
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$52$lambda$51(context);
                                        }
                                    };
                                    composer7.updateRememberedValue(obj4);
                                } else {
                                    obj4 = objRememberedValue11;
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                MapStatusBanner(gpsFixed, "Approximate Location Active", "Approximate location is active. For best accuracy, enable precise location in Settings.", "Make Precise", (Function0) obj4, composer7, 3504);
                            }
                            composer7.endReplaceGroup();
                            composer7.endReplaceGroup();
                        } else {
                            if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.PlayServicesUnavailable) {
                                composer7.startReplaceGroup(-1410119133);
                                composer7.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composer7.startReplaceGroup(-761439597);
                            ComposerKt.sourceInformation(composer7, "425@20151L2,420@19792L391");
                            ImageVector info = InfoKt.getInfo(Icons.Filled.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer7, -1410023886, r2);
                            objRememberedValue3 = composer7.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                obj3 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composer7.updateRememberedValue(obj3);
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            MapStatusBanner(info, "Google Play Services Required", "Please update Google Play Services for interactive maps & navigation.", null, (Function0) obj3, composer7, 28080);
                            composer7.endReplaceGroup();
                        }
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (InteractiveGoogleMapDialog$lambda$1(mutableState2) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ComposerKt.sourceInformationMarkerStart(composer6, 1329110476, r2);
                    composer8 = composer6;
                    objRememberedValue4 = composer8.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        obj7 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj11) {
                                return Integer.valueOf(InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$57$lambda$56(((Integer) obj11).intValue()));
                            }
                        };
                        composer8.updateRememberedValue(obj7);
                    } else {
                        obj7 = objRememberedValue4;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    EnterTransition enterTransitionPlus = EnterExitTransitionKt.slideInVertically$default(null, (Function1) obj7, 1, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
                    ComposerKt.sourceInformationMarkerStart(composer6, 1329113100, r2);
                    composer9 = composer6;
                    objRememberedValue5 = composer9.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        obj8 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj11) {
                                return Integer.valueOf(InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$59$lambda$58(((Integer) obj11).intValue()));
                            }
                        };
                        composer9.updateRememberedValue(obj8);
                    } else {
                        obj8 = objRememberedValue5;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    Composer composer11 = composer6;
                    AnimatedVisibilityKt.AnimatedVisibility(z, PaddingKt.m670padding3ABfNKs(WindowInsetsPadding_androidKt.navigationBarsPadding(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter())), Dp.m6622constructorimpl(14)), enterTransitionPlus, EnterExitTransitionKt.slideOutVertically$default(null, (Function1) obj8, 1, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)), (String) null, ComposableLambdaKt.rememberComposableLambda(1593478958, true, new Function3() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                            return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$67(mutableState2, $onOpenPandalDetail, context, $userLocation$delegate, (AnimatedVisibilityScope) obj11, (Composer) obj12, ((Integer) obj13).intValue());
                        }
                    }, composer6, 54), composer11, 200064, 16);
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    composer10.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                objRememberedValue2 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$44$lambda$40$lambda$38$lambda$37($onDismiss, $coroutineScope, $isVisible$delegate);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(38)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_dialog_back_button"), false, null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$503780811$app(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                composer5 = composer4;
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), composer5, 6);
                ComposerKt.sourceInformationMarkerStart(composer5, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composer5.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer5, modifier2);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i16 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer5.startReusableNode();
                if (composer5.getInserting()) {
                    function3 = constructor4;
                    composer5.createNode(function3);
                } else {
                    function3 = constructor4;
                    composer5.useNode();
                }
                composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer5);
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl4.getInserting()) {
                }
                composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash6);
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = (i16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer5, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i18 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer5, 1596681724, "C325@14329L10,323@14197L540,335@14968L10,333@14770L536:InteractiveGoogleMapDialog.kt#qonjpd");
                TextKt.m2693Text4IGK_g("শারদ ভ্রমণ • Live Map", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer5, 6, 3120, 55294);
                if (InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate) != null) {
                    PandalItem pandalItemInteractiveGoogleMapDialog$lambda$3 = InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate);
                    Intrinsics.checkNotNull(pandalItemInteractiveGoogleMapDialog$lambda$3);
                    name = pandalItemInteractiveGoogleMapDialog$lambda$3.getName();
                } else {
                    name = "Kolkata & Kalyani Durga Puja Map";
                }
                TextKt.m2693Text4IGK_g(name, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer5, 0, 3120, 55294);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (LocationHelper.INSTANCE.hasAnyLocationPermission(context)) {
                    locationTracker = $locationTracker;
                    composer2 = composer2;
                    composer3 = composer3;
                    $composer.startReplaceGroup(958338614);
                } else {
                    locationTracker = $locationTracker;
                    composer2 = composer2;
                    composer3 = composer3;
                    $composer.startReplaceGroup(958338614);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                locationStatusInteractiveGoogleMapDialog$lambda$7 = InteractiveGoogleMapDialog$lambda$7($locationStatus$delegate);
                if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.Denied) {
                    composer7 = $composer;
                    composer7.startReplaceGroup(-764010210);
                    ComposerKt.sourceInformation(composer7, "383@17574L163,378@17195L572");
                    ImageVector gpsNotFixed2 = GpsNotFixedKt.getGpsNotFixed(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1410106189, r2);
                    zChanged2 = composer7.changed($onRequestLocationPermission) | composer7.changedInstance(context) | composer7.changedInstance(locationTracker);
                    Object objRememberedValue12 = composer7.rememberedValue();
                    if (zChanged2) {
                        composer6 = $composer;
                        final LocationTracker locationTracker3 = locationTracker;
                        obj9 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$46$lambda$45($onRequestLocationPermission, context, locationTracker3, $locationStatus$delegate, $userLocation$delegate, $googleMapInstance$delegate, $selectedPandal$delegate);
                            }
                        };
                        context = context;
                        mutableState2 = $selectedPandal$delegate;
                        composer7.updateRememberedValue(obj9);
                    } else {
                        composer6 = $composer;
                        final LocationTracker locationTracker4 = locationTracker;
                        obj9 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$46$lambda$45($onRequestLocationPermission, context, locationTracker4, $locationStatus$delegate, $userLocation$delegate, $googleMapInstance$delegate, $selectedPandal$delegate);
                            }
                        };
                        context = context;
                        mutableState2 = $selectedPandal$delegate;
                        composer7.updateRememberedValue(obj9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    MapStatusBanner(gpsNotFixed2, "Location Permission Required", "Grant location permission to view your real-time position on the map.", "Grant Permission", (Function0) obj9, composer7, 3504);
                    composer7.endReplaceGroup();
                } else {
                    mutableState2 = $selectedPandal$delegate;
                    composer6 = $composer;
                    composer10 = composer10;
                    composer7 = $composer;
                    if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.PermanentlyDenied) {
                        composer7.startReplaceGroup(-763327776);
                        ComposerKt.sourceInformation(composer7, "395@18256L43,390@17887L442");
                        ImageVector settings2 = SettingsKt.getSettings(Icons.Filled.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1410084485, r2);
                        zChangedInstance3 = composer7.changedInstance(context);
                        Object objRememberedValue13 = composer7.rememberedValue();
                        if (zChangedInstance3) {
                            obj6 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda34
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$48$lambda$47(context);
                                }
                            };
                            composer7.updateRememberedValue(obj6);
                        } else {
                            obj6 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda34
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$48$lambda$47(context);
                                }
                            };
                            composer7.updateRememberedValue(obj6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        MapStatusBanner(settings2, "Location Permission Disabled", "Enable location permission from Settings to see live positioning.", "Open Settings", (Function0) obj6, composer7, 3504);
                        composer7.endReplaceGroup();
                    } else if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.GpsDisabled) {
                        composer7.startReplaceGroup(-762776131);
                        ComposerKt.sourceInformation(composer7, "404@18810L48,399@18443L445");
                        ImageVector gpsOff2 = GpsOffKt.getGpsOff(Icons.Filled.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1410066752, r2);
                        zChangedInstance2 = composer7.changedInstance(context);
                        Object objRememberedValue14 = composer7.rememberedValue();
                        if (zChangedInstance2) {
                            obj5 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda35
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$50$lambda$49(context);
                                }
                            };
                            composer7.updateRememberedValue(obj5);
                        } else {
                            obj5 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda35
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$50$lambda$49(context);
                                }
                            };
                            composer7.updateRememberedValue(obj5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        MapStatusBanner(gpsOff2, "Location Services Turned Off", "Please enable GPS/Location in device settings to view your position.", "Enable GPS", (Function0) obj5, composer7, 3504);
                        composer7.endReplaceGroup();
                    } else if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.Granted) {
                        composer7.startReplaceGroup(-762218658);
                        ComposerKt.sourceInformation(composer7, "");
                        if (((LocationStatus.Granted) locationStatusInteractiveGoogleMapDialog$lambda$7).isPrecise()) {
                            composer7.startReplaceGroup(-762077236);
                            ComposerKt.sourceInformation(composer7, "415@19559L43,410@19150L486");
                            ImageVector gpsFixed2 = GpsFixedKt.getGpsFixed(Icons.Filled.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer7, -1410042789, r2);
                            zChangedInstance = composer7.changedInstance(context);
                            Object objRememberedValue15 = composer7.rememberedValue();
                            if (zChangedInstance) {
                                obj4 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$52$lambda$51(context);
                                    }
                                };
                                composer7.updateRememberedValue(obj4);
                            } else {
                                obj4 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$52$lambda$51(context);
                                    }
                                };
                                composer7.updateRememberedValue(obj4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            MapStatusBanner(gpsFixed2, "Approximate Location Active", "Approximate location is active. For best accuracy, enable precise location in Settings.", "Make Precise", (Function0) obj4, composer7, 3504);
                        } else {
                            composer7.startReplaceGroup(-781058350);
                        }
                        composer7.endReplaceGroup();
                        composer7.endReplaceGroup();
                    } else {
                        if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.PlayServicesUnavailable) {
                            composer7.startReplaceGroup(-1410119133);
                            composer7.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composer7.startReplaceGroup(-761439597);
                        ComposerKt.sourceInformation(composer7, "425@20151L2,420@19792L391");
                        ImageVector info2 = InfoKt.getInfo(Icons.Filled.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1410023886, r2);
                        objRememberedValue3 = composer7.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            obj3 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composer7.updateRememberedValue(obj3);
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        MapStatusBanner(info2, "Google Play Services Required", "Please update Google Play Services for interactive maps & navigation.", null, (Function0) obj3, composer7, 28080);
                        composer7.endReplaceGroup();
                    }
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (InteractiveGoogleMapDialog$lambda$1(mutableState2) != null) {
                    z = true;
                } else {
                    z = false;
                }
                ComposerKt.sourceInformationMarkerStart(composer6, 1329110476, r2);
                composer8 = composer6;
                objRememberedValue4 = composer8.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    obj7 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj11) {
                            return Integer.valueOf(InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$57$lambda$56(((Integer) obj11).intValue()));
                        }
                    };
                    composer8.updateRememberedValue(obj7);
                } else {
                    obj7 = objRememberedValue4;
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                EnterTransition enterTransitionPlus2 = EnterExitTransitionKt.slideInVertically$default(null, (Function1) obj7, 1, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
                ComposerKt.sourceInformationMarkerStart(composer6, 1329113100, r2);
                composer9 = composer6;
                objRememberedValue5 = composer9.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    obj8 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj11) {
                            return Integer.valueOf(InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$59$lambda$58(((Integer) obj11).intValue()));
                        }
                    };
                    composer9.updateRememberedValue(obj8);
                } else {
                    obj8 = objRememberedValue5;
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                Composer composer12 = composer6;
                AnimatedVisibilityKt.AnimatedVisibility(z, PaddingKt.m670padding3ABfNKs(WindowInsetsPadding_androidKt.navigationBarsPadding(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter())), Dp.m6622constructorimpl(14)), enterTransitionPlus2, EnterExitTransitionKt.slideOutVertically$default(null, (Function1) obj8, 1, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)), (String) null, ComposableLambdaKt.rememberComposableLambda(1593478958, true, new Function3() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj11, Object obj12, Object obj13) {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$67(mutableState2, $onOpenPandalDetail, context, $userLocation$delegate, (AnimatedVisibilityScope) obj11, (Composer) obj12, ((Integer) obj13).intValue());
                    }
                }, composer6, 54), composer12, 200064, 16);
                ComposerKt.sourceInformationMarkerEnd(composer12);
                ComposerKt.sourceInformationMarkerEnd($composer);
                composer10.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            mutableState = $selectedPandal$delegate;
            obj = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj11) {
                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$34$lambda$33(context, $googleMapInstance$delegate, $isMapReady$delegate, mutableState, $userLocation$delegate, (GoogleMap) obj11);
                }
            };
            composer.updateRememberedValue(obj);
            Function1 function5 = (Function1) obj;
            ComposerKt.sourceInformationMarkerEnd(r3);
            ComposerKt.sourceInformationMarkerStart($composer, 1328833829, r2);
            objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj11) {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$36$lambda$35(mutableState, (PandalItem) obj11);
                    }
                };
                $composer.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            GoogleMapViewContainer($pandals, pandalItemInteractiveGoogleMapDialog$lambda$1, function5, (Function1) obj2, null, $composer, 3072, 16);
            Modifier modifierM670padding3ABfNKs2 = PaddingKt.m670padding3ABfNKs(WindowInsetsPadding_androidKt.statusBarsPadding(r34.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getTopCenter())), Dp.m6622constructorimpl(14));
            Arrangement.Vertical verticalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_5, Alignment.INSTANCE.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, r5);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap7 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer, modifierM670padding3ABfNKs2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i19 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash7);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = (i19 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i21 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -768479200, "C289@12436L4524:InteractiveGoogleMapDialog.kt#qonjpd");
            composer2 = $composer;
            Modifier modifierM671paddingVpY3zN5 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18))), Dp.m6622constructorimpl(14), Dp.m6622constructorimpl(10));
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically3, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, r5);
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap8 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier($composer, modifierM671paddingVpY3zN5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i22 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash8);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            int i23 = (i22 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i24 = ((432 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            composer3 = $composer;
            ComposerKt.sourceInformationMarkerStart($composer, 971359607, "C299@13002L2360:InteractiveGoogleMapDialog.kt#qonjpd");
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, r5);
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap9 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default2);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i110 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor3;
                $composer.createNode(function2);
            } else {
                function2 = constructor3;
                $composer.useNode();
            }
            composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl3.getInserting()) {
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash9);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
            int i111 = (i110 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i112 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1969559713, "C304@13252L18,303@13198L858,320@14086L40,322@14156L1180:InteractiveGoogleMapDialog.kt#qonjpd");
            ComposerKt.sourceInformationMarkerStart($composer, 2003196442, r2);
            zChanged = $composer.changed($onDismiss) | $composer.changedInstance($coroutineScope);
            objRememberedValue2 = $composer.rememberedValue();
            if (zChanged) {
                composer4 = $composer;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(38)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_dialog_back_button"), false, null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$503780811$app(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                composer5 = composer4;
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), composer5, 6);
                ComposerKt.sourceInformationMarkerStart(composer5, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                CompositionLocalMap currentCompositionLocalMap10 = composer5.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer5, modifier3);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i113 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer5.startReusableNode();
                if (composer5.getInserting()) {
                    function3 = constructor4;
                    composer5.createNode(function3);
                } else {
                    function3 = constructor4;
                    composer5.useNode();
                }
                composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer5);
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl4.getInserting()) {
                }
                composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash10);
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                int i114 = (i113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer5, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i115 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer5, 1596681724, "C325@14329L10,323@14197L540,335@14968L10,333@14770L536:InteractiveGoogleMapDialog.kt#qonjpd");
                TextKt.m2693Text4IGK_g("শারদ ভ্রমণ • Live Map", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer5, 6, 3120, 55294);
                if (InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate) != null) {
                    PandalItem pandalItemInteractiveGoogleMapDialog$lambda$4 = InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate);
                    Intrinsics.checkNotNull(pandalItemInteractiveGoogleMapDialog$lambda$4);
                    name = pandalItemInteractiveGoogleMapDialog$lambda$4.getName();
                } else {
                    name = "Kolkata & Kalyani Durga Puja Map";
                }
                TextKt.m2693Text4IGK_g(name, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer5, 0, 3120, 55294);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (LocationHelper.INSTANCE.hasAnyLocationPermission(context)) {
                    locationTracker = $locationTracker;
                    composer2 = composer2;
                    composer3 = composer3;
                    $composer.startReplaceGroup(958338614);
                } else {
                    locationTracker = $locationTracker;
                    composer2 = composer2;
                    composer3 = composer3;
                    $composer.startReplaceGroup(958338614);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                locationStatusInteractiveGoogleMapDialog$lambda$7 = InteractiveGoogleMapDialog$lambda$7($locationStatus$delegate);
                if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.Denied) {
                    composer7 = $composer;
                    composer7.startReplaceGroup(-764010210);
                    ComposerKt.sourceInformation(composer7, "383@17574L163,378@17195L572");
                    ImageVector gpsNotFixed3 = GpsNotFixedKt.getGpsNotFixed(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1410106189, r2);
                    zChanged2 = composer7.changed($onRequestLocationPermission) | composer7.changedInstance(context) | composer7.changedInstance(locationTracker);
                    Object objRememberedValue16 = composer7.rememberedValue();
                    if (zChanged2) {
                        composer6 = $composer;
                        final LocationTracker locationTracker5 = locationTracker;
                        obj9 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$46$lambda$45($onRequestLocationPermission, context, locationTracker5, $locationStatus$delegate, $userLocation$delegate, $googleMapInstance$delegate, $selectedPandal$delegate);
                            }
                        };
                        context = context;
                        mutableState2 = $selectedPandal$delegate;
                        composer7.updateRememberedValue(obj9);
                    } else {
                        composer6 = $composer;
                        final LocationTracker locationTracker6 = locationTracker;
                        obj9 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$46$lambda$45($onRequestLocationPermission, context, locationTracker6, $locationStatus$delegate, $userLocation$delegate, $googleMapInstance$delegate, $selectedPandal$delegate);
                            }
                        };
                        context = context;
                        mutableState2 = $selectedPandal$delegate;
                        composer7.updateRememberedValue(obj9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    MapStatusBanner(gpsNotFixed3, "Location Permission Required", "Grant location permission to view your real-time position on the map.", "Grant Permission", (Function0) obj9, composer7, 3504);
                    composer7.endReplaceGroup();
                } else {
                    mutableState2 = $selectedPandal$delegate;
                    composer6 = $composer;
                    composer10 = composer10;
                    composer7 = $composer;
                    if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.PermanentlyDenied) {
                        composer7.startReplaceGroup(-763327776);
                        ComposerKt.sourceInformation(composer7, "395@18256L43,390@17887L442");
                        ImageVector settings3 = SettingsKt.getSettings(Icons.Filled.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1410084485, r2);
                        zChangedInstance3 = composer7.changedInstance(context);
                        Object objRememberedValue17 = composer7.rememberedValue();
                        if (zChangedInstance3) {
                            obj6 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda34
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$48$lambda$47(context);
                                }
                            };
                            composer7.updateRememberedValue(obj6);
                        } else {
                            obj6 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda34
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$48$lambda$47(context);
                                }
                            };
                            composer7.updateRememberedValue(obj6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        MapStatusBanner(settings3, "Location Permission Disabled", "Enable location permission from Settings to see live positioning.", "Open Settings", (Function0) obj6, composer7, 3504);
                        composer7.endReplaceGroup();
                    } else if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.GpsDisabled) {
                        composer7.startReplaceGroup(-762776131);
                        ComposerKt.sourceInformation(composer7, "404@18810L48,399@18443L445");
                        ImageVector gpsOff3 = GpsOffKt.getGpsOff(Icons.Filled.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1410066752, r2);
                        zChangedInstance2 = composer7.changedInstance(context);
                        Object objRememberedValue18 = composer7.rememberedValue();
                        if (zChangedInstance2) {
                            obj5 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda35
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$50$lambda$49(context);
                                }
                            };
                            composer7.updateRememberedValue(obj5);
                        } else {
                            obj5 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda35
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$50$lambda$49(context);
                                }
                            };
                            composer7.updateRememberedValue(obj5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        MapStatusBanner(gpsOff3, "Location Services Turned Off", "Please enable GPS/Location in device settings to view your position.", "Enable GPS", (Function0) obj5, composer7, 3504);
                        composer7.endReplaceGroup();
                    } else if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.Granted) {
                        composer7.startReplaceGroup(-762218658);
                        ComposerKt.sourceInformation(composer7, "");
                        if (((LocationStatus.Granted) locationStatusInteractiveGoogleMapDialog$lambda$7).isPrecise()) {
                            composer7.startReplaceGroup(-762077236);
                            ComposerKt.sourceInformation(composer7, "415@19559L43,410@19150L486");
                            ImageVector gpsFixed3 = GpsFixedKt.getGpsFixed(Icons.Filled.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer7, -1410042789, r2);
                            zChangedInstance = composer7.changedInstance(context);
                            Object objRememberedValue19 = composer7.rememberedValue();
                            if (zChangedInstance) {
                                obj4 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$52$lambda$51(context);
                                    }
                                };
                                composer7.updateRememberedValue(obj4);
                            } else {
                                obj4 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$52$lambda$51(context);
                                    }
                                };
                                composer7.updateRememberedValue(obj4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            MapStatusBanner(gpsFixed3, "Approximate Location Active", "Approximate location is active. For best accuracy, enable precise location in Settings.", "Make Precise", (Function0) obj4, composer7, 3504);
                        } else {
                            composer7.startReplaceGroup(-781058350);
                        }
                        composer7.endReplaceGroup();
                        composer7.endReplaceGroup();
                    } else {
                        if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.PlayServicesUnavailable) {
                            composer7.startReplaceGroup(-1410119133);
                            composer7.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composer7.startReplaceGroup(-761439597);
                        ComposerKt.sourceInformation(composer7, "425@20151L2,420@19792L391");
                        ImageVector info3 = InfoKt.getInfo(Icons.Filled.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1410023886, r2);
                        objRememberedValue3 = composer7.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            obj3 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composer7.updateRememberedValue(obj3);
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        MapStatusBanner(info3, "Google Play Services Required", "Please update Google Play Services for interactive maps & navigation.", null, (Function0) obj3, composer7, 28080);
                        composer7.endReplaceGroup();
                    }
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (InteractiveGoogleMapDialog$lambda$1(mutableState2) != null) {
                    z = true;
                } else {
                    z = false;
                }
                ComposerKt.sourceInformationMarkerStart(composer6, 1329110476, r2);
                composer8 = composer6;
                objRememberedValue4 = composer8.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    obj7 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj11) {
                            return Integer.valueOf(InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$57$lambda$56(((Integer) obj11).intValue()));
                        }
                    };
                    composer8.updateRememberedValue(obj7);
                } else {
                    obj7 = objRememberedValue4;
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                EnterTransition enterTransitionPlus3 = EnterExitTransitionKt.slideInVertically$default(null, (Function1) obj7, 1, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
                ComposerKt.sourceInformationMarkerStart(composer6, 1329113100, r2);
                composer9 = composer6;
                objRememberedValue5 = composer9.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    obj8 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj11) {
                            return Integer.valueOf(InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$59$lambda$58(((Integer) obj11).intValue()));
                        }
                    };
                    composer9.updateRememberedValue(obj8);
                } else {
                    obj8 = objRememberedValue5;
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                Composer composer13 = composer6;
                AnimatedVisibilityKt.AnimatedVisibility(z, PaddingKt.m670padding3ABfNKs(WindowInsetsPadding_androidKt.navigationBarsPadding(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter())), Dp.m6622constructorimpl(14)), enterTransitionPlus3, EnterExitTransitionKt.slideOutVertically$default(null, (Function1) obj8, 1, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)), (String) null, ComposableLambdaKt.rememberComposableLambda(1593478958, true, new Function3() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj11, Object obj12, Object obj13) {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$67(mutableState2, $onOpenPandalDetail, context, $userLocation$delegate, (AnimatedVisibilityScope) obj11, (Composer) obj12, ((Integer) obj13).intValue());
                    }
                }, composer6, 54), composer13, 200064, 16);
                ComposerKt.sourceInformationMarkerEnd(composer13);
                ComposerKt.sourceInformationMarkerEnd($composer);
                composer10.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer4 = $composer;
            }
            objRememberedValue2 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$44$lambda$40$lambda$38$lambda$37($onDismiss, $coroutineScope, $isVisible$delegate);
                }
            };
            $composer.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(38)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "map_dialog_back_button"), false, null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$503780811$app(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            composer5 = composer4;
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), composer5, 6);
            ComposerKt.sourceInformationMarkerStart(composer5, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier4 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
            CompositionLocalMap currentCompositionLocalMap11 = composer5.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer5, modifier4);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i116 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer5.startReusableNode();
            if (composer5.getInserting()) {
                function3 = constructor4;
                composer5.createNode(function3);
            } else {
                function3 = constructor4;
                composer5.useNode();
            }
            composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer5);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl4.getInserting()) {
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash11);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
            int i117 = (i116 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer5, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            int i118 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, 1596681724, "C325@14329L10,323@14197L540,335@14968L10,333@14770L536:InteractiveGoogleMapDialog.kt#qonjpd");
            TextKt.m2693Text4IGK_g("শারদ ভ্রমণ • Live Map", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer5, 6, 3120, 55294);
            if (InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate) != null) {
                PandalItem pandalItemInteractiveGoogleMapDialog$lambda$5 = InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate);
                Intrinsics.checkNotNull(pandalItemInteractiveGoogleMapDialog$lambda$5);
                name = pandalItemInteractiveGoogleMapDialog$lambda$5.getName();
            } else {
                name = "Kolkata & Kalyani Durga Puja Map";
            }
            TextKt.m2693Text4IGK_g(name, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer5, 0, 3120, 55294);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (LocationHelper.INSTANCE.hasAnyLocationPermission(context)) {
                locationTracker = $locationTracker;
                composer2 = composer2;
                composer3 = composer3;
                $composer.startReplaceGroup(958338614);
            } else {
                locationTracker = $locationTracker;
                composer2 = composer2;
                composer3 = composer3;
                $composer.startReplaceGroup(958338614);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            locationStatusInteractiveGoogleMapDialog$lambda$7 = InteractiveGoogleMapDialog$lambda$7($locationStatus$delegate);
            if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.Denied) {
                composer7 = $composer;
                composer7.startReplaceGroup(-764010210);
                ComposerKt.sourceInformation(composer7, "383@17574L163,378@17195L572");
                ImageVector gpsNotFixed4 = GpsNotFixedKt.getGpsNotFixed(Icons.Filled.INSTANCE);
                ComposerKt.sourceInformationMarkerStart(composer7, -1410106189, r2);
                zChanged2 = composer7.changed($onRequestLocationPermission) | composer7.changedInstance(context) | composer7.changedInstance(locationTracker);
                Object objRememberedValue110 = composer7.rememberedValue();
                if (zChanged2) {
                    composer6 = $composer;
                    final LocationTracker locationTracker7 = locationTracker;
                    obj9 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$46$lambda$45($onRequestLocationPermission, context, locationTracker7, $locationStatus$delegate, $userLocation$delegate, $googleMapInstance$delegate, $selectedPandal$delegate);
                        }
                    };
                    context = context;
                    mutableState2 = $selectedPandal$delegate;
                    composer7.updateRememberedValue(obj9);
                } else {
                    composer6 = $composer;
                    final LocationTracker locationTracker8 = locationTracker;
                    obj9 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$46$lambda$45($onRequestLocationPermission, context, locationTracker8, $locationStatus$delegate, $userLocation$delegate, $googleMapInstance$delegate, $selectedPandal$delegate);
                        }
                    };
                    context = context;
                    mutableState2 = $selectedPandal$delegate;
                    composer7.updateRememberedValue(obj9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                MapStatusBanner(gpsNotFixed4, "Location Permission Required", "Grant location permission to view your real-time position on the map.", "Grant Permission", (Function0) obj9, composer7, 3504);
                composer7.endReplaceGroup();
            } else {
                mutableState2 = $selectedPandal$delegate;
                composer6 = $composer;
                composer10 = composer10;
                composer7 = $composer;
                if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.PermanentlyDenied) {
                    composer7.startReplaceGroup(-763327776);
                    ComposerKt.sourceInformation(composer7, "395@18256L43,390@17887L442");
                    ImageVector settings4 = SettingsKt.getSettings(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1410084485, r2);
                    zChangedInstance3 = composer7.changedInstance(context);
                    Object objRememberedValue111 = composer7.rememberedValue();
                    if (zChangedInstance3) {
                        obj6 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$48$lambda$47(context);
                            }
                        };
                        composer7.updateRememberedValue(obj6);
                    } else {
                        obj6 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$48$lambda$47(context);
                            }
                        };
                        composer7.updateRememberedValue(obj6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    MapStatusBanner(settings4, "Location Permission Disabled", "Enable location permission from Settings to see live positioning.", "Open Settings", (Function0) obj6, composer7, 3504);
                    composer7.endReplaceGroup();
                } else if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.GpsDisabled) {
                    composer7.startReplaceGroup(-762776131);
                    ComposerKt.sourceInformation(composer7, "404@18810L48,399@18443L445");
                    ImageVector gpsOff4 = GpsOffKt.getGpsOff(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1410066752, r2);
                    zChangedInstance2 = composer7.changedInstance(context);
                    Object objRememberedValue112 = composer7.rememberedValue();
                    if (zChangedInstance2) {
                        obj5 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$50$lambda$49(context);
                            }
                        };
                        composer7.updateRememberedValue(obj5);
                    } else {
                        obj5 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$50$lambda$49(context);
                            }
                        };
                        composer7.updateRememberedValue(obj5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    MapStatusBanner(gpsOff4, "Location Services Turned Off", "Please enable GPS/Location in device settings to view your position.", "Enable GPS", (Function0) obj5, composer7, 3504);
                    composer7.endReplaceGroup();
                } else if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.Granted) {
                    composer7.startReplaceGroup(-762218658);
                    ComposerKt.sourceInformation(composer7, "");
                    if (((LocationStatus.Granted) locationStatusInteractiveGoogleMapDialog$lambda$7).isPrecise()) {
                        composer7.startReplaceGroup(-762077236);
                        ComposerKt.sourceInformation(composer7, "415@19559L43,410@19150L486");
                        ImageVector gpsFixed4 = GpsFixedKt.getGpsFixed(Icons.Filled.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer7, -1410042789, r2);
                        zChangedInstance = composer7.changedInstance(context);
                        Object objRememberedValue113 = composer7.rememberedValue();
                        if (zChangedInstance) {
                            obj4 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$52$lambda$51(context);
                                }
                            };
                            composer7.updateRememberedValue(obj4);
                        } else {
                            obj4 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$52$lambda$51(context);
                                }
                            };
                            composer7.updateRememberedValue(obj4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        MapStatusBanner(gpsFixed4, "Approximate Location Active", "Approximate location is active. For best accuracy, enable precise location in Settings.", "Make Precise", (Function0) obj4, composer7, 3504);
                    } else {
                        composer7.startReplaceGroup(-781058350);
                    }
                    composer7.endReplaceGroup();
                    composer7.endReplaceGroup();
                } else {
                    if (locationStatusInteractiveGoogleMapDialog$lambda$7 instanceof LocationStatus.PlayServicesUnavailable) {
                        composer7.startReplaceGroup(-1410119133);
                        composer7.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer7.startReplaceGroup(-761439597);
                    ComposerKt.sourceInformation(composer7, "425@20151L2,420@19792L391");
                    ImageVector info4 = InfoKt.getInfo(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1410023886, r2);
                    objRememberedValue3 = composer7.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        obj3 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composer7.updateRememberedValue(obj3);
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    MapStatusBanner(info4, "Google Play Services Required", "Please update Google Play Services for interactive maps & navigation.", null, (Function0) obj3, composer7, 28080);
                    composer7.endReplaceGroup();
                }
            }
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (InteractiveGoogleMapDialog$lambda$1(mutableState2) != null) {
                z = true;
            } else {
                z = false;
            }
            ComposerKt.sourceInformationMarkerStart(composer6, 1329110476, r2);
            composer8 = composer6;
            objRememberedValue4 = composer8.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                obj7 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj11) {
                        return Integer.valueOf(InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$57$lambda$56(((Integer) obj11).intValue()));
                    }
                };
                composer8.updateRememberedValue(obj7);
            } else {
                obj7 = objRememberedValue4;
            }
            ComposerKt.sourceInformationMarkerEnd(composer6);
            EnterTransition enterTransitionPlus4 = EnterExitTransitionKt.slideInVertically$default(null, (Function1) obj7, 1, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
            ComposerKt.sourceInformationMarkerStart(composer6, 1329113100, r2);
            composer9 = composer6;
            objRememberedValue5 = composer9.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                obj8 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj11) {
                        return Integer.valueOf(InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$59$lambda$58(((Integer) obj11).intValue()));
                    }
                };
                composer9.updateRememberedValue(obj8);
            } else {
                obj8 = objRememberedValue5;
            }
            ComposerKt.sourceInformationMarkerEnd(composer6);
            Composer composer14 = composer6;
            AnimatedVisibilityKt.AnimatedVisibility(z, PaddingKt.m670padding3ABfNKs(WindowInsetsPadding_androidKt.navigationBarsPadding(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter())), Dp.m6622constructorimpl(14)), enterTransitionPlus4, EnterExitTransitionKt.slideOutVertically$default(null, (Function1) obj8, 1, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)), (String) null, ComposableLambdaKt.rememberComposableLambda(1593478958, true, new Function3() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj11, Object obj12, Object obj13) {
                    return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$67(mutableState2, $onOpenPandalDetail, context, $userLocation$delegate, (AnimatedVisibilityScope) obj11, (Composer) obj12, ((Integer) obj13).intValue());
                }
            }, composer6, 54), composer14, 200064, 16);
            ComposerKt.sourceInformationMarkerEnd(composer14);
            ComposerKt.sourceInformationMarkerEnd($composer);
            composer10.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer10);
            ComposerKt.sourceInformationMarkerEnd(composer10);
            ComposerKt.sourceInformationMarkerEnd(composer10);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$34$lambda$33(Context $context, MutableState $googleMapInstance$delegate, MutableState $isMapReady$delegate, MutableState $selectedPandal$delegate, MutableState $userLocation$delegate, GoogleMap gMap) {
        Intrinsics.checkNotNullParameter(gMap, "gMap");
        $googleMapInstance$delegate.setValue(gMap);
        InteractiveGoogleMapDialog$lambda$11($isMapReady$delegate, true);
        try {
            if (LocationHelper.INSTANCE.hasAnyLocationPermission($context)) {
                gMap.setMyLocationEnabled(true);
                gMap.getUiSettings().setMyLocationButtonEnabled(true);
            } else {
                gMap.setMyLocationEnabled(false);
                gMap.getUiSettings().setMyLocationButtonEnabled(false);
            }
        } catch (SecurityException e) {
            gMap.setMyLocationEnabled(false);
        }
        gMap.getUiSettings().setZoomControlsEnabled(true);
        gMap.getUiSettings().setCompassEnabled(true);
        gMap.getUiSettings().setMapToolbarEnabled(true);
        if (InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate) != null) {
            PandalCoordinates pandalCoordinates = PandalCoordinates.INSTANCE;
            PandalItem pandalItemInteractiveGoogleMapDialog$lambda$1 = InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate);
            Intrinsics.checkNotNull(pandalItemInteractiveGoogleMapDialog$lambda$1);
            LatLng target = pandalCoordinates.getCoordinates(pandalItemInteractiveGoogleMapDialog$lambda$1);
            gMap.moveCamera(CameraUpdateFactory.newLatLngZoom(target, 16.0f));
        } else if (InteractiveGoogleMapDialog$lambda$4($userLocation$delegate) != null) {
            Location locationInteractiveGoogleMapDialog$lambda$4 = InteractiveGoogleMapDialog$lambda$4($userLocation$delegate);
            Intrinsics.checkNotNull(locationInteractiveGoogleMapDialog$lambda$4);
            double latitude = locationInteractiveGoogleMapDialog$lambda$4.getLatitude();
            Location locationInteractiveGoogleMapDialog$lambda$5 = InteractiveGoogleMapDialog$lambda$4($userLocation$delegate);
            Intrinsics.checkNotNull(locationInteractiveGoogleMapDialog$lambda$5);
            LatLng userLatLng = new LatLng(latitude, locationInteractiveGoogleMapDialog$lambda$5.getLongitude());
            gMap.moveCamera(CameraUpdateFactory.newLatLngZoom(userLatLng, 14.5f));
        } else {
            gMap.moveCamera(CameraUpdateFactory.newLatLngZoom(PandalCoordinates.INSTANCE.getKOLKATA_CENTER(), 12.5f));
        }
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$36$lambda$35(MutableState $selectedPandal$delegate, PandalItem clickedPandal) {
        Intrinsics.checkNotNullParameter(clickedPandal, "clickedPandal");
        $selectedPandal$delegate.setValue(clickedPandal);
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$44$lambda$40$lambda$38$lambda$37(Function0 $onDismiss, CoroutineScope $coroutineScope, MutableState $isVisible$delegate) {
        InteractiveGoogleMapDialog$animateClose$default($onDismiss, $coroutineScope, $isVisible$delegate, null, 8, null);
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$44$lambda$43$lambda$42(Context $context, LocationTracker $locationTracker, MutableState $locationStatus$delegate, MutableState $userLocation$delegate, MutableState $googleMapInstance$delegate, MutableState $selectedPandal$delegate) {
        GoogleMap googleMapInteractiveGoogleMapDialog$lambda$13;
        InteractiveGoogleMapDialog$checkAndRefreshLocation($context, $locationTracker, $locationStatus$delegate, $userLocation$delegate, $googleMapInstance$delegate, $selectedPandal$delegate);
        Location locationInteractiveGoogleMapDialog$lambda$4 = InteractiveGoogleMapDialog$lambda$4($userLocation$delegate);
        if (locationInteractiveGoogleMapDialog$lambda$4 != null && (googleMapInteractiveGoogleMapDialog$lambda$13 = InteractiveGoogleMapDialog$lambda$13($googleMapInstance$delegate)) != null) {
            googleMapInteractiveGoogleMapDialog$lambda$13.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(locationInteractiveGoogleMapDialog$lambda$4.getLatitude(), locationInteractiveGoogleMapDialog$lambda$4.getLongitude()), 16.0f));
        }
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$46$lambda$45(Function0 $onRequestLocationPermission, Context $context, LocationTracker $locationTracker, MutableState $locationStatus$delegate, MutableState $userLocation$delegate, MutableState $googleMapInstance$delegate, MutableState $selectedPandal$delegate) {
        $onRequestLocationPermission.invoke();
        InteractiveGoogleMapDialog$checkAndRefreshLocation($context, $locationTracker, $locationStatus$delegate, $userLocation$delegate, $googleMapInstance$delegate, $selectedPandal$delegate);
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$48$lambda$47(Context $context) {
        LocationHelper.INSTANCE.openAppSettings($context);
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$50$lambda$49(Context $context) {
        LocationHelper.INSTANCE.openLocationSettings($context);
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$55$lambda$52$lambda$51(Context $context) {
        LocationHelper.INSTANCE.openAppSettings($context);
        return Unit.INSTANCE;
    }

    static final int InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$57$lambda$56(int it) {
        return it;
    }

    static final int InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$59$lambda$58(int it) {
        return it;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$67(final MutableState $selectedPandal$delegate, final Function1 $onOpenPandalDetail, final Context $context, MutableState $userLocation$delegate, AnimatedVisibilityScope AnimatedVisibility, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C:InteractiveGoogleMapDialog.kt#qonjpd");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1593478958, $changed, -1, "com.example.ui.components.InteractiveGoogleMapDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InteractiveGoogleMapDialog.kt:441)");
        }
        final PandalItem pandalItemInteractiveGoogleMapDialog$lambda$1 = InteractiveGoogleMapDialog$lambda$1($selectedPandal$delegate);
        if (pandalItemInteractiveGoogleMapDialog$lambda$1 == null) {
            $composer.startReplaceGroup(-941830969);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(-941830968);
            ComposerKt.sourceInformation($composer, "*445@21046L30,446@21133L116,449@21289L25,442@20878L462");
            Location locationInteractiveGoogleMapDialog$lambda$4 = InteractiveGoogleMapDialog$lambda$4($userLocation$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, -1579477738, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            boolean zChanged = $composer.changed($onOpenPandalDetail) | $composer.changed(pandalItemInteractiveGoogleMapDialog$lambda$1);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$61$lambda$60($onOpenPandalDetail, pandalItemInteractiveGoogleMapDialog$lambda$1);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            Function0 function0 = (Function0) obj;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, -1579474868, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            boolean zChangedInstance = $composer.changedInstance($context) | $composer.changed(pandalItemInteractiveGoogleMapDialog$lambda$1);
            Object objRememberedValue2 = $composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$63$lambda$62($context, pandalItemInteractiveGoogleMapDialog$lambda$1);
                    }
                };
                $composer.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue2;
            }
            Function0 function1 = (Function0) obj2;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, -1579469967, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            Object objRememberedValue3 = $composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                obj3 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InteractiveGoogleMapDialogKt.InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64($selectedPandal$delegate);
                    }
                };
                $composer.updateRememberedValue(obj3);
            } else {
                obj3 = objRememberedValue3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            SelectedPandalMapCard(pandalItemInteractiveGoogleMapDialog$lambda$1, locationInteractiveGoogleMapDialog$lambda$4, function0, function1, (Function0) obj3, $composer, 24576);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$61$lambda$60(Function1 $onOpenPandalDetail, PandalItem $pandal) {
        $onOpenPandalDetail.invoke($pandal);
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$63$lambda$62(Context $context, PandalItem $pandal) {
        IntentUtils.INSTANCE.openGoogleMaps($context, $pandal.getMapQuery());
        return Unit.INSTANCE;
    }

    static final Unit InteractiveGoogleMapDialog$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64(MutableState $selectedPandal$delegate) {
        $selectedPandal$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final void GoogleMapViewContainer(final List<PandalItem> list, final PandalItem selectedPandal, final Function1<? super GoogleMap, Unit> function1, final Function1<? super PandalItem, Unit> function2, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Object linkedHashMap;
        final Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(190158311);
        ComposerKt.sourceInformation($composer2, "C(GoogleMapViewContainer)P(3,4,1,2)469@21770L7,470@21823L7,471@21849L53,473@21933L32,474@21998L35,475@22054L47,478@22138L11,480@22211L1592,477@22107L1702:InteractiveGoogleMapDialog.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selectedPandal) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
            modifier2 = modifier;
        } else if (($changed & 24576) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i2 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(190158311, $dirty2, -1, "com.example.ui.components.GoogleMapViewContainer (InteractiveGoogleMapDialog.kt:468)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume2;
            final MapView mapView = rememberMapViewWithLifecycle(context, lifecycleOwner, $composer2, 0);
            final State currentOnMapReady$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, ($dirty2 >> 6) & 14);
            final State currentOnMarkerClick$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, ($dirty2 >> 9) & 14);
            ComposerKt.sourceInformationMarkerStart($composer2, -1941439434, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                linkedHashMap = new LinkedHashMap();
                $composer2.updateRememberedValue(linkedHashMap);
            } else {
                linkedHashMap = objRememberedValue;
            }
            final Map markerMap = (Map) linkedHashMap;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, -1941436782, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            boolean zChangedInstance = $composer2.changedInstance(mapView);
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InteractiveGoogleMapDialogKt.GoogleMapViewContainer$lambda$76$lambda$75(mapView, (Context) obj);
                    }
                };
                $composer2.updateRememberedValue(objRememberedValue2);
            }
            Function1 function3 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier2, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -1941432865, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            boolean zChanged = $composer2.changed(currentOnMapReady$delegate) | $composer2.changedInstance(markerMap) | $composer2.changedInstance(list) | (($dirty2 & 112) == 32) | $composer2.changed(currentOnMarkerClick$delegate);
            Object objRememberedValue3 = $composer2.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InteractiveGoogleMapDialogKt.GoogleMapViewContainer$lambda$81$lambda$80(markerMap, list, selectedPandal, currentOnMapReady$delegate, currentOnMarkerClick$delegate, (MapView) obj);
                    }
                };
                $composer2.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier4 = modifier2;
            AndroidView_androidKt.AndroidView(function3, modifierFillMaxSize$default, (Function1) objRememberedValue3, $composer2, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InteractiveGoogleMapDialogKt.GoogleMapViewContainer$lambda$82(list, selectedPandal, function1, function2, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Function1<GoogleMap, Unit> GoogleMapViewContainer$lambda$72(State<? extends Function1<? super GoogleMap, Unit>> state) {
        return (Function1) state.getValue();
    }

    private static final Function1<PandalItem, Unit> GoogleMapViewContainer$lambda$73(State<? extends Function1<? super PandalItem, Unit>> state) {
        return (Function1) state.getValue();
    }

    static final MapView GoogleMapViewContainer$lambda$76$lambda$75(MapView $mapView, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $mapView;
    }

    static final Unit GoogleMapViewContainer$lambda$81$lambda$80(final Map $markerMap, final List $pandals, final PandalItem $selectedPandal, final State $currentOnMapReady$delegate, final State $currentOnMarkerClick$delegate, MapView mv) {
        Intrinsics.checkNotNullParameter(mv, "mv");
        mv.getMapAsync(new OnMapReadyCallback() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda16
            @Override // com.google.android.gms.maps.OnMapReadyCallback
            public final void onMapReady(GoogleMap googleMap) {
                InteractiveGoogleMapDialogKt.GoogleMapViewContainer$lambda$81$lambda$80$lambda$79($markerMap, $pandals, $selectedPandal, $currentOnMapReady$delegate, $currentOnMarkerClick$delegate, googleMap);
            }
        });
        return Unit.INSTANCE;
    }

    static final void GoogleMapViewContainer$lambda$81$lambda$80$lambda$79(final Map $markerMap, List $pandals, PandalItem $selectedPandal, State $currentOnMapReady$delegate, final State $currentOnMarkerClick$delegate, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "googleMap");
        GoogleMapViewContainer$lambda$72($currentOnMapReady$delegate).invoke(googleMap);
        googleMap.clear();
        $markerMap.clear();
        Iterator it = $pandals.iterator();
        while (it.hasNext()) {
            PandalItem pandal = (PandalItem) it.next();
            LatLng latLng = PandalCoordinates.INSTANCE.getCoordinates(pandal);
            boolean isSelected = Intrinsics.areEqual($selectedPandal != null ? $selectedPandal.getId() : null, pandal.getId());
            Marker marker = googleMap.addMarker(new MarkerOptions().position(latLng).title(pandal.getName()).snippet(pandal.getZone()).icon(BitmapDescriptorFactory.defaultMarker(isSelected ? 210.0f : 0.0f)));
            if (marker != null) {
                marker.setTag(pandal.getId());
                $markerMap.put(marker, pandal);
            }
        }
        googleMap.setOnMarkerClickListener(new GoogleMap.OnMarkerClickListener() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda15
            @Override // com.google.android.gms.maps.GoogleMap.OnMarkerClickListener
            public final boolean onMarkerClick(Marker marker2) {
                return InteractiveGoogleMapDialogKt.GoogleMapViewContainer$lambda$81$lambda$80$lambda$79$lambda$78($markerMap, $currentOnMarkerClick$delegate, marker2);
            }
        });
    }

    static final boolean GoogleMapViewContainer$lambda$81$lambda$80$lambda$79$lambda$78(Map $markerMap, State $currentOnMarkerClick$delegate, Marker clickedMarker) {
        Intrinsics.checkNotNullParameter(clickedMarker, "clickedMarker");
        PandalItem pandal = (PandalItem) $markerMap.get(clickedMarker);
        if (pandal != null) {
            GoogleMapViewContainer$lambda$73($currentOnMarkerClick$delegate).invoke(pandal);
            clickedMarker.showInfoWindow();
            return true;
        }
        return false;
    }

    public static final MapView rememberMapViewWithLifecycle(Context context, final LifecycleOwner lifecycleOwner, Composer composer, int i) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ComposerKt.sourceInformationMarkerStart(composer, -1496096619, "C(rememberMapViewWithLifecycle)532@24106L90,538@24244L772,538@24202L814:InteractiveGoogleMapDialog.kt#qonjpd");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1496096619, i, -1, "com.example.ui.components.rememberMapViewWithLifecycle (InteractiveGoogleMapDialog.kt:531)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 1065197967, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            MapView mapView = new MapView(context);
            mapView.onCreate(new Bundle());
            composer.updateRememberedValue(mapView);
            obj = mapView;
        } else {
            obj = objRememberedValue;
        }
        final MapView mapView2 = (MapView) obj;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1065203065, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(mapView2) | composer.changedInstance(lifecycleOwner);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            obj2 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return InteractiveGoogleMapDialogKt.rememberMapViewWithLifecycle$lambda$88$lambda$87(lifecycleOwner, mapView2, (DisposableEffectScope) obj3);
                }
            };
            composer.updateRememberedValue(obj2);
        } else {
            obj2 = objRememberedValue2;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.DisposableEffect(lifecycleOwner, mapView2, (Function1) obj2, composer, (i >> 3) & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return mapView2;
    }

    static final DisposableEffectResult rememberMapViewWithLifecycle$lambda$88$lambda$87(final LifecycleOwner $lifecycleOwner, final MapView $mapView, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver observer = new LifecycleEventObserver() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda20
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                InteractiveGoogleMapDialogKt.rememberMapViewWithLifecycle$lambda$88$lambda$87$lambda$85($mapView, lifecycleOwner, event);
            }
        };
        $lifecycleOwner.getLifecycleRegistry().addObserver(observer);
        return new DisposableEffectResult() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$rememberMapViewWithLifecycle$lambda$88$lambda$87$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $lifecycleOwner.getLifecycleRegistry().removeObserver(observer);
                try {
                    $mapView.onDestroy();
                } catch (Exception e) {
                }
            }
        };
    }

    static final void rememberMapViewWithLifecycle$lambda$88$lambda$87$lambda$85(MapView $mapView, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
            case 1:
                $mapView.onCreate(new Bundle());
                break;
            case 2:
                $mapView.onStart();
                break;
            case 3:
                $mapView.onResume();
                break;
            case 4:
                $mapView.onPause();
                break;
            case 5:
                $mapView.onStop();
                break;
            case 6:
                $mapView.onDestroy();
                break;
        }
    }

    private static final void MapStatusBanner(final ImageVector icon, final String title, final String subtitle, final String actionLabel, final Function0<Unit> function0, Composer $composer, final int $changed) {
        final ImageVector imageVector;
        final String str;
        final String str2;
        String str3;
        final Function0<Unit> function1;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-167660105);
        ComposerKt.sourceInformation($composer3, "C(MapStatusBanner)P(1,4,3)581@25598L2678,575@25344L2932:InteractiveGoogleMapDialog.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            imageVector = icon;
            $dirty |= $composer3.changed(imageVector) ? 4 : 2;
        } else {
            imageVector = icon;
        }
        if (($changed & 48) == 0) {
            str = title;
            $dirty |= $composer3.changed(str) ? 32 : 16;
        } else {
            str = title;
        }
        if (($changed & 384) == 0) {
            str2 = subtitle;
            $dirty |= $composer3.changed(str2) ? 256 : 128;
        } else {
            str2 = subtitle;
        }
        if (($changed & 3072) == 0) {
            str3 = actionLabel;
            $dirty |= $composer3.changed(str3) ? 2048 : 1024;
        } else {
            str3 = actionLabel;
        }
        if (($changed & 24576) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 16384 : 8192;
        } else {
            function1 = function0;
        }
        if (($dirty & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-167660105, $dirty, -1, "com.example.ui.components.MapStatusBanner (InteractiveGoogleMapDialog.kt:574)");
            }
            final String str4 = str3;
            $composer2 = $composer3;
            SurfaceKt.m2543SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14)), androidx.compose.ui.graphics.ColorKt.Color(3943770146L), 0L, 0.0f, Dp.m6622constructorimpl(6), BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl((float) 1.2d), ColorKt.getAutoControlBorder()), ComposableLambdaKt.rememberComposableLambda(3500476, true, new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InteractiveGoogleMapDialogKt.MapStatusBanner$lambda$94(str4, function1, imageVector, str, str2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), $composer2, 14352774, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InteractiveGoogleMapDialogKt.MapStatusBanner$lambda$95(icon, title, subtitle, actionLabel, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0617  */
    /* JADX WARN: Code duplicated, block: B:74:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:77:0x06d9  */
    static final Unit MapStatusBanner$lambda$94(final String $actionLabel, Function0 $onAction, ImageVector $icon, String $title, String $subtitle, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Function0<ComposeUiNode> function3;
        Composer composer;
        ComposerKt.sourceInformation($composer, "C582@25608L2662:InteractiveGoogleMapDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(3500476, $changed, -1, "com.example.ui.components.MapStatusBanner.<anonymous> (InteractiveGoogleMapDialog.kt:582)");
            }
            Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(12), Dp.m6622constructorimpl(10));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM671paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i3 = ((438 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 929999261, "C589@25886L1549:InteractiveGoogleMapDialog.kt#qonjpd");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1799362484, "C593@26034L516,608@26568L40,610@26626L795:InteractiveGoogleMapDialog.kt#qonjpd");
            Modifier modifierM225backgroundbw27NRU$default = BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierM225backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor3;
                $composer.createNode(function2);
            } else {
                function2 = constructor3;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i9 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -691537061, "C600@26310L222:InteractiveGoogleMapDialog.kt#qonjpd");
            IconKt.m2150Iconww6aTOc($icon, (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), ColorKt.getFestiveGold(), $composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), $composer, 6);
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor4;
                $composer.createNode(function3);
            } else {
                function3 = constructor4;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl4 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl4.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = (i10 >> 6) & 14;
                Composer composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i12 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 577779869, "C613@26745L10,611@26655L320,621@27089L10,619@26996L407:InteractiveGoogleMapDialog.kt#qonjpd");
                TextKt.m2693Text4IGK_g($title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                TextKt.m2693Text4IGK_g($subtitle, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(15), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 3120, 55294);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if ($actionLabel != null) {
                    $composer.startReplaceGroup(931525328);
                    ComposerKt.sourceInformation($composer, "633@27492L39,637@27695L147,643@28040L206,634@27548L698");
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), $composer, 6);
                    ButtonKt.Button($onAction, SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 54, 12), null, null, PaddingKt.m664PaddingValuesYgX7TsA(Dp.m6622constructorimpl(10), Dp.m6622constructorimpl(4)), null, ComposableLambdaKt.rememberComposableLambda(669353003, true, new Function3() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return InteractiveGoogleMapDialogKt.MapStatusBanner$lambda$94$lambda$93$lambda$92($actionLabel, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer, 54), $composer, 817889328, 356);
                } else {
                    $composer.startReplaceGroup(904245762);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = (i10 >> 6) & 14;
            Composer composer3 = composer;
            ComposerKt.sourceInformationMarkerStart(composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i14 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, 577779869, "C613@26745L10,611@26655L320,621@27089L10,619@26996L407:InteractiveGoogleMapDialog.kt#qonjpd");
            TextKt.m2693Text4IGK_g($title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer3, 0, 0, 65534);
            TextKt.m2693Text4IGK_g($subtitle, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(15), null, null, null, 0, 0, null, 16646140, null), composer3, 0, 3120, 55294);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if ($actionLabel != null) {
                $composer.startReplaceGroup(931525328);
                ComposerKt.sourceInformation($composer, "633@27492L39,637@27695L147,643@28040L206,634@27548L698");
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), $composer, 6);
                ButtonKt.Button($onAction, SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 54, 12), null, null, PaddingKt.m664PaddingValuesYgX7TsA(Dp.m6622constructorimpl(10), Dp.m6622constructorimpl(4)), null, ComposableLambdaKt.rememberComposableLambda(669353003, true, new Function3() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return InteractiveGoogleMapDialogKt.MapStatusBanner$lambda$94$lambda$93$lambda$92($actionLabel, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer, 54), $composer, 817889328, 356);
            } else {
                $composer.startReplaceGroup(904245762);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MapStatusBanner$lambda$94$lambda$93$lambda$92(String $actionLabel, RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C644@28062L166:InteractiveGoogleMapDialog.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(669353003, $changed, -1, "com.example.ui.components.MapStatusBanner.<anonymous>.<anonymous>.<anonymous> (InteractiveGoogleMapDialog.kt:644)");
            }
            TextKt.m2693Text4IGK_g($actionLabel, (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x024e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0250  */
    /* JADX WARN: Code duplicated, block: B:81:0x025c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0267  */
    /* JADX WARN: Code duplicated, block: B:85:0x0272  */
    /* JADX WARN: Code duplicated, block: B:89:0x02d8  */
    private static final void SelectedPandalMapCard(final PandalItem pandal, final Location userLocation, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, Composer $composer, final int $changed) {
        final PandalItem pandalItem;
        final Location location;
        final Function0<Unit> function3;
        final Function0<Unit> function4;
        Function0<Unit> function5;
        Object compositionScopedCoroutineScopeCanceller;
        Object objAnimatable$default;
        Object obj;
        float f;
        boolean z;
        boolean z2;
        InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1 interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue;
        View view;
        boolean z3;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1519388295);
        ComposerKt.sourceInformation($composer3, "C(SelectedPandalMapCard)P(3,4,1,2)666@28597L7,667@28636L7,668@28669L24,669@28716L27,679@29091L65,680@29184L92,683@29309L1878,724@31194L6692,672@28809L9077:InteractiveGoogleMapDialog.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            pandalItem = pandal;
            $dirty |= $composer3.changed(pandalItem) ? 4 : 2;
        } else {
            pandalItem = pandal;
        }
        if (($changed & 48) == 0) {
            location = userLocation;
            $dirty |= $composer3.changedInstance(location) ? 32 : 16;
        } else {
            location = userLocation;
        }
        if (($changed & 384) == 0) {
            function3 = function0;
            $dirty |= $composer3.changedInstance(function3) ? 256 : 128;
        } else {
            function3 = function0;
        }
        if (($changed & 3072) == 0) {
            function4 = function1;
            $dirty |= $composer3.changedInstance(function4) ? 2048 : 1024;
        } else {
            function4 = function1;
        }
        if (($changed & 24576) == 0) {
            function5 = function2;
            $dirty |= $composer3.changedInstance(function5) ? 16384 : 8192;
        } else {
            function5 = function2;
        }
        if (($dirty & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1519388295, $dirty, -1, "com.example.ui.components.SelectedPandalMapCard (InteractiveGoogleMapDialog.kt:665)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            View view2 = (View) objConsume;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density density = (Density) objConsume2;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, -954367824, "CC(remember):Effects.kt#9igjgp");
            int $dirty2 = $dirty;
            Object objRememberedValue = $composer3.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3));
                $composer3.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            } else {
                compositionScopedCoroutineScopeCanceller = objRememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) compositionScopedCoroutineScopeCanceller).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 156740180, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            Object objRememberedValue2 = $composer3.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objAnimatable$default = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                $composer3.updateRememberedValue(objAnimatable$default);
            } else {
                objAnimatable$default = objRememberedValue2;
            }
            final Animatable dragOffsetY = (Animatable) objAnimatable$default;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            float dismissThresholdPx = density.mo362toPx0680j_4(Dp.m6622constructorimpl(60));
            RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(20));
            long jColor = androidx.compose.ui.graphics.ColorKt.Color(4060551958L);
            BorderStroke borderStrokeM252BorderStrokecXLIe8U = BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl((float) 1.2d), ColorKt.getAutoControlBorder());
            float fM6622constructorimpl = Dp.m6622constructorimpl(12);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 156752218, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            boolean zChangedInstance = $composer3.changedInstance(dragOffsetY);
            Object objRememberedValue3 = $composer3.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return InteractiveGoogleMapDialogKt.SelectedPandalMapCard$lambda$99$lambda$98(dragOffsetY, (Density) obj2);
                    }
                };
                $composer3.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifierOffset = OffsetKt.offset(modifierFillMaxWidth$default, (Function1) obj);
            ComposerKt.sourceInformationMarkerStart($composer3, 156755221, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            boolean zChangedInstance2 = $composer3.changedInstance(dragOffsetY);
            Object objRememberedValue4 = $composer3.rememberedValue();
            if (!zChangedInstance2) {
                f = fM6622constructorimpl;
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierOffset, (Function1) objRememberedValue4);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 156761007, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
                boolean zChangedInstance3 = $composer3.changedInstance(dragOffsetY) | $composer3.changed(dismissThresholdPx) | $composer3.changedInstance(coroutineScope) | $composer3.changedInstance(view2);
                if (($dirty2 & 57344) == 16384) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zChangedInstance3 | z;
                interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue = $composer3.rememberedValue();
                if (!z2) {
                    view = view2;
                    if (interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        z3 = true;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2 = $composer3;
                    SurfaceKt.m2543SurfaceT9BRK9s(SuspendingPointerInputFilterKt.pointerInput(modifierGraphicsLayer, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue), roundedCornerShapeM953RoundedCornerShape0680j_4, jColor, 0L, 0.0f, f, borderStrokeM252BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(1630909844, z3, new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return InteractiveGoogleMapDialogKt.SelectedPandalMapCard$lambda$109(function2, pandalItem, location, function3, function4, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer3, 54), $composer2, 14352768, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    view = view2;
                }
                Function0<Unit> function6 = function5;
                z3 = true;
                interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue = new InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1(dragOffsetY, dismissThresholdPx, coroutineScope, view, function6, null);
                $composer3.updateRememberedValue(interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                SurfaceKt.m2543SurfaceT9BRK9s(SuspendingPointerInputFilterKt.pointerInput(modifierGraphicsLayer, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue), roundedCornerShapeM953RoundedCornerShape0680j_4, jColor, 0L, 0.0f, f, borderStrokeM252BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(1630909844, z3, new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return InteractiveGoogleMapDialogKt.SelectedPandalMapCard$lambda$109(function2, pandalItem, location, function3, function4, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer3, 54), $composer2, 14352768, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                f = fM6622constructorimpl;
            }
            objRememberedValue4 = new Function1() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return InteractiveGoogleMapDialogKt.SelectedPandalMapCard$lambda$101$lambda$100(dragOffsetY, (GraphicsLayerScope) obj2);
                }
            };
            $composer3.updateRememberedValue(objRememberedValue4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(modifierOffset, (Function1) objRememberedValue4);
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 156761007, "CC(remember):InteractiveGoogleMapDialog.kt#9igjgp");
            boolean zChangedInstance4 = $composer3.changedInstance(dragOffsetY) | $composer3.changed(dismissThresholdPx) | $composer3.changedInstance(coroutineScope) | $composer3.changedInstance(view2);
            if (($dirty2 & 57344) == 16384) {
                z = true;
            } else {
                z = false;
            }
            z2 = zChangedInstance4 | z;
            interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue = $composer3.rememberedValue();
            if (!z2) {
                view = view2;
                if (interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    z3 = true;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                SurfaceKt.m2543SurfaceT9BRK9s(SuspendingPointerInputFilterKt.pointerInput(modifierGraphicsLayer2, unit2, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue), roundedCornerShapeM953RoundedCornerShape0680j_4, jColor, 0L, 0.0f, f, borderStrokeM252BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(1630909844, z3, new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return InteractiveGoogleMapDialogKt.SelectedPandalMapCard$lambda$109(function2, pandalItem, location, function3, function4, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer3, 54), $composer2, 14352768, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                view = view2;
            }
            Function0<Unit> function7 = function5;
            z3 = true;
            interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue = new InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1(dragOffsetY, dismissThresholdPx, coroutineScope, view, function7, null);
            $composer3.updateRememberedValue(interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            SurfaceKt.m2543SurfaceT9BRK9s(SuspendingPointerInputFilterKt.pointerInput(modifierGraphicsLayer2, unit2, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1RememberedValue), roundedCornerShapeM953RoundedCornerShape0680j_4, jColor, 0L, 0.0f, f, borderStrokeM252BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(1630909844, z3, new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return InteractiveGoogleMapDialogKt.SelectedPandalMapCard$lambda$109(function2, pandalItem, location, function3, function4, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer2, 14352768, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return InteractiveGoogleMapDialogKt.SelectedPandalMapCard$lambda$110(pandal, userLocation, function0, function1, function2, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final IntOffset SelectedPandalMapCard$lambda$99$lambda$98(Animatable $dragOffsetY, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m6741boximpl(IntOffsetKt.IntOffset(0, RangesKt.coerceAtLeast(MathKt.roundToInt(((Number) $dragOffsetY.getValue()).floatValue()), 0)));
    }

    static final Unit SelectedPandalMapCard$lambda$101$lambda$100(Animatable $dragOffsetY, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(RangesKt.coerceIn(1.0f - (((Number) $dragOffsetY.getValue()).floatValue() / 250.0f), 0.2f, 1.0f));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0907  */
    /* JADX WARN: Code duplicated, block: B:102:0x090a  */
    /* JADX WARN: Code duplicated, block: B:103:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:106:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:109:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0a62  */
    /* JADX WARN: Code duplicated, block: B:113:0x0a93  */
    /* JADX WARN: Code duplicated, block: B:116:0x0aa6  */
    /* JADX WARN: Code duplicated, block: B:117:0x0aa9  */
    /* JADX WARN: Code duplicated, block: B:121:0x0c1f  */
    /* JADX WARN: Code duplicated, block: B:28:0x021a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0226  */
    /* JADX WARN: Code duplicated, block: B:32:0x022c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0344  */
    /* JADX WARN: Code duplicated, block: B:46:0x0350  */
    /* JADX WARN: Code duplicated, block: B:47:0x0356  */
    /* JADX WARN: Code duplicated, block: B:58:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:61:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x0681  */
    /* JADX WARN: Code duplicated, block: B:75:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:76:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0765  */
    /* JADX WARN: Code duplicated, block: B:82:0x0771  */
    /* JADX WARN: Code duplicated, block: B:83:0x0777  */
    /* JADX WARN: Code duplicated, block: B:93:0x08e7  */
    static final Unit SelectedPandalMapCard$lambda$109(Function0 $onClose, PandalItem $pandal, Location $userLocation, Function0 $onOpenDetail, Function0 $onOpenExternalDirections, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        int i;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer composerM3652constructorimpl;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer composerM3652constructorimpl2;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function3;
        Composer composerM3652constructorimpl3;
        String metroNear;
        boolean z;
        Composer composer;
        int currentCompositeKeyHash4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function4;
        Composer composerM3652constructorimpl4;
        int i2;
        Composer composer2;
        float[] fArr;
        float f;
        String str;
        int currentCompositeKeyHash5;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function5;
        Composer composerM3652constructorimpl5;
        ComposerKt.sourceInformation($composer, "C725@31204L6676:InteractiveGoogleMapDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1630909844, $changed, -1, "com.example.ui.components.SelectedPandalMapCard.<anonymous> (InteractiveGoogleMapDialog.kt:725)");
            }
            Modifier modifierM670padding3ABfNKs = PaddingKt.m670padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(16));
            Arrangement.Vertical verticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM670padding3ABfNKs);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor6;
                $composer.createNode(function0);
            } else {
                function0 = constructor6;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl6.getInserting()) {
                i = i3;
            } else {
                i = i3;
                if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i4 = (i >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                int i5 = ((54 >> 6) & 112) | 6;
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1404863687, "C732@31458L269,742@31788L1614,784@33454L2323,839@35825L2045:InteractiveGoogleMapDialog.kt#qonjpd");
                BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(columnScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), Dp.m6622constructorimpl(36)), Dp.m6622constructorimpl(4)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlBorder(), null, 2, null), $composer, 0);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i6 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl($composer);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i8 = ((438 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1001787875, "C747@32006L832,767@32856L532:InteractiveGoogleMapDialog.kt#qonjpd");
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i9 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor2;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash3);
                }
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = (i9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i11 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1997545938, "C750@32163L10,748@32067L422,760@32652L10,758@32510L310:InteractiveGoogleMapDialog.kt#qonjpd");
                TextKt.m2693Text4IGK_g($pandal.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(16.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer, 0, 3120, 55294);
                TextKt.m2693Text4IGK_g("Zone: " + $pandal.getZone() + " • " + $pandal.getTrailType().getBengaliTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), $composer, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                IconButtonKt.IconButton($onClose, BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(32)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), false, null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$2008520317$app(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default2);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i12 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor3;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor3;
                    $composer.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash4);
                }
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = (i12 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i14 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -161871243, "C:InteractiveGoogleMapDialog.kt#qonjpd");
                if ($userLocation != null) {
                    $composer.startReplaceGroup(-161861696);
                    ComposerKt.sourceInformation($composer, "806@34428L819");
                    LatLng coordinates = PandalCoordinates.INSTANCE.getCoordinates($pandal);
                    fArr = new float[1];
                    Location.distanceBetween($userLocation.getLatitude(), $userLocation.getLongitude(), coordinates.latitude, coordinates.longitude, fArr);
                    f = fArr[0] / 1000.0f;
                    if (f < 1.0f) {
                        str = ((int) fArr[0]) + " m away";
                    } else {
                        str = String.format("%.1f km away", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    }
                    String str2 = str;
                    Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifier);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int i15 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function5 = constructor5;
                        $composer.createNode(function5);
                    } else {
                        function5 = constructor5;
                        $composer.useNode();
                    }
                    composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer);
                    Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                        composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i16 = (i15 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i17 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -748589424, "C807@34506L267,813@34798L39,816@34972L10,814@34862L363:InteractiveGoogleMapDialog.kt#qonjpd");
                    IconKt.m2150Iconww6aTOc(LocationOnKt.getLocationOn(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), ColorKt.getEmberOrangeBright(), $composer, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer, 6);
                    TextKt.m2693Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer, 0, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                } else {
                    $composer.startReplaceGroup(-195339681);
                }
                $composer.endReplaceGroup();
                metroNear = $pandal.getMetroNear();
                if (metroNear != null || StringsKt.isBlank(metroNear)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    composer = $composer;
                    composer.startReplaceGroup(-195339681);
                } else {
                    $composer.startReplaceGroup(-160285594);
                    ComposerKt.sourceInformation($composer, "828@35457L10,826@35344L401");
                    String str3 = "Metro: " + $pandal.getMetroNear();
                    TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                    long textSecondary = ColorKt.getTextSecondary();
                    TextKt.m2693Text4IGK_g(str3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall, Color.m4157copywmQWz5c(textSecondary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary) : 0.85f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary) : 0.0f), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), $composer, 0, 3120, 55294);
                    composer = $composer;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_4, Alignment.INSTANCE.getTop(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap currentCompositionLocalMap6 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default3);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i18 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor4;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor4;
                    $composer.useNode();
                }
                composerM3652constructorimpl4 = Updater.m3652constructorimpl($composer);
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl4.getInserting()) {
                    i2 = 54;
                    composer2 = $composer;
                } else {
                    i2 = 54;
                    composer2 = $composer;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i19 = (i18 >> 6) & 14;
                    Composer composer3 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i20 = ((i2 >> 6) & 112) | 6;
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -998672882, "C850@36352L48,843@35981L923,871@37203L147,865@36922L934:InteractiveGoogleMapDialog.kt#qonjpd");
                    ButtonKt.OutlinedButton($onOpenDetail, SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(42)), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer3, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$1311628112$app(), composer3, 806879232, 420);
                    ButtonKt.Button($onOpenExternalDirections, SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.2f, false, 2, null), Dp.m6622constructorimpl(42)), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer3, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$963139986$app(), composer3, 805306368, 484);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash6);
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i110 = (i18 >> 6) & 14;
                Composer composer4 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i21 = ((i2 >> 6) & 112) | 6;
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, -998672882, "C850@36352L48,843@35981L923,871@37203L147,865@36922L934:InteractiveGoogleMapDialog.kt#qonjpd");
                ButtonKt.OutlinedButton($onOpenDetail, SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(42)), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer4, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$1311628112$app(), composer4, 806879232, 420);
                ButtonKt.Button($onOpenExternalDirections, SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.2f, false, 2, null), Dp.m6622constructorimpl(42)), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer4, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$963139986$app(), composer4, 805306368, 484);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
            composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash);
            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i22 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            int i23 = ((54 >> 6) & 112) | 6;
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1404863687, "C732@31458L269,742@31788L1614,784@33454L2323,839@35825L2045:InteractiveGoogleMapDialog.kt#qonjpd");
            BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(columnScope2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), Dp.m6622constructorimpl(36)), Dp.m6622constructorimpl(4)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlBorder(), null, 2, null), $composer, 0);
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(spaceBetween3, centerVertically4, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap7 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i24 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor;
                $composer.createNode(function1);
            } else {
                function1 = constructor;
                $composer.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash7);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            int i25 = (i24 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i26 = ((438 >> 6) & 112) | 6;
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1001787875, "C747@32006L832,767@32856L532:InteractiveGoogleMapDialog.kt#qonjpd");
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScope4, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap8 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i27 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor2;
                $composer.createNode(function2);
            } else {
                function2 = constructor2;
                $composer.useNode();
            }
            composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash8);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            int i111 = (i27 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i112 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1997545938, "C750@32163L10,748@32067L422,760@32652L10,758@32510L310:InteractiveGoogleMapDialog.kt#qonjpd");
            TextKt.m2693Text4IGK_g($pandal.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(16.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer, 0, 3120, 55294);
            TextKt.m2693Text4IGK_g("Zone: " + $pandal.getZone() + " • " + $pandal.getTrailType().getBengaliTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), $composer, 0, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            IconButtonKt.IconButton($onClose, BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(32)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), false, null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$2008520317$app(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal spaceBetween4 = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(spaceBetween4, centerVertically5, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap9 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default5);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i113 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor3;
                $composer.createNode(function3);
            } else {
                function3 = constructor3;
                $composer.useNode();
            }
            composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl3.getInserting()) {
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash9);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
            int i114 = (i113 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            int i115 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -161871243, "C:InteractiveGoogleMapDialog.kt#qonjpd");
            if ($userLocation != null) {
                $composer.startReplaceGroup(-161861696);
                ComposerKt.sourceInformation($composer, "806@34428L819");
                LatLng coordinates2 = PandalCoordinates.INSTANCE.getCoordinates($pandal);
                fArr = new float[1];
                Location.distanceBetween($userLocation.getLatitude(), $userLocation.getLongitude(), coordinates2.latitude, coordinates2.longitude, fArr);
                f = fArr[0] / 1000.0f;
                if (f < 1.0f) {
                    str = ((int) fArr[0]) + " m away";
                } else {
                    str = String.format("%.1f km away", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                }
                String str4 = str;
                Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically6, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap currentCompositionLocalMap10 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier($composer, modifier2);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i116 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function5 = constructor5;
                    $composer.createNode(function5);
                } else {
                    function5 = constructor5;
                    $composer.useNode();
                }
                composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer);
                Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl5.getInserting()) {
                }
                composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash10);
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                int i117 = (i116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                int i118 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -748589424, "C807@34506L267,813@34798L39,816@34972L10,814@34862L363:InteractiveGoogleMapDialog.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(LocationOnKt.getLocationOn(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), ColorKt.getEmberOrangeBright(), $composer, 3504, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer, 6);
                TextKt.m2693Text4IGK_g(str4, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            } else {
                $composer.startReplaceGroup(-195339681);
            }
            $composer.endReplaceGroup();
            metroNear = $pandal.getMetroNear();
            if (metroNear != null) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                $composer.startReplaceGroup(-160285594);
                ComposerKt.sourceInformation($composer, "828@35457L10,826@35344L401");
                String str5 = "Metro: " + $pandal.getMetroNear();
                TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                long textSecondary2 = ColorKt.getTextSecondary();
                TextKt.m2693Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6539getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall2, Color.m4157copywmQWz5c(textSecondary2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary2) : 0.85f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary2) : 0.0f), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), $composer, 0, 3120, 55294);
                composer = $composer;
            } else {
                composer = $composer;
                composer.startReplaceGroup(-195339681);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_5, Alignment.INSTANCE.getTop(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap11 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default6);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i119 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function4 = constructor4;
                $composer.createNode(function4);
            } else {
                function4 = constructor4;
                $composer.useNode();
            }
            composerM3652constructorimpl4 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl4.getInserting()) {
                i2 = 54;
                composer2 = $composer;
                if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                int i1110 = (i119 >> 6) & 14;
                Composer composer5 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer5, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i28 = ((i2 >> 6) & 112) | 6;
                RowScope rowScope5 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer5, -998672882, "C850@36352L48,843@35981L923,871@37203L147,865@36922L934:InteractiveGoogleMapDialog.kt#qonjpd");
                ButtonKt.OutlinedButton($onOpenDetail, SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope5, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(42)), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer5, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$1311628112$app(), composer5, 806879232, 420);
                ButtonKt.Button($onOpenExternalDirections, SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope5, Modifier.INSTANCE, 1.2f, false, 2, null), Dp.m6622constructorimpl(42)), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer5, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$963139986$app(), composer5, 805306368, 484);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                i2 = 54;
                composer2 = $composer;
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash11);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
            int i1111 = (i119 >> 6) & 14;
            Composer composer6 = composer2;
            ComposerKt.sourceInformationMarkerStart(composer6, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i29 = ((i2 >> 6) & 112) | 6;
            RowScope rowScope6 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer6, -998672882, "C850@36352L48,843@35981L923,871@37203L147,865@36922L934:InteractiveGoogleMapDialog.kt#qonjpd");
            ButtonKt.OutlinedButton($onOpenDetail, SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope6, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(42)), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer6, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$1311628112$app(), composer6, 806879232, 420);
            ButtonKt.Button($onOpenExternalDirections, SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope6, Modifier.INSTANCE, 1.2f, false, 2, null), Dp.m6622constructorimpl(42)), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer6, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$InteractiveGoogleMapDialogKt.INSTANCE.getLambda$963139986$app(), composer6, 805306368, 484);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
