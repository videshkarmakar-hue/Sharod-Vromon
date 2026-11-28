package androidx.compose.foundation;

import androidx.compose.ui.draw.CacheDrawModifierNode;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Border.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ,\u0010\u001e\u001a\u00020\u001f*\u00020 2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002JF\u0010'\u001a\u00020\u001f*\u00020 2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R,\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006/"}, d2 = {"Landroidx/compose/foundation/BorderModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "widthParameter", "Landroidx/compose/ui/unit/Dp;", "brushParameter", "Landroidx/compose/ui/graphics/Brush;", "shapeParameter", "Landroidx/compose/ui/graphics/Shape;", "(FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "borderCache", "Landroidx/compose/foundation/BorderCache;", "value", "brush", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "setBrush", "(Landroidx/compose/ui/graphics/Brush;)V", "drawWithCacheModifierNode", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "shape", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "width", "getWidth-D9Ej5fM", "()F", "setWidth-0680j_4", "(F)V", "F", "drawGenericBorder", "Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/draw/CacheDrawScope;", "outline", "Landroidx/compose/ui/graphics/Outline$Generic;", "fillArea", "", "strokeWidth", "", "drawRoundRectBorder", "Landroidx/compose/ui/graphics/Outline$Rounded;", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "borderSize", "Landroidx/compose/ui/geometry/Size;", "drawRoundRectBorder-JqoCqck", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Outline$Rounded;JJZF)Landroidx/compose/ui/draw/DrawResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BorderModifierNode extends DelegatingNode {
    public static final int $stable = 8;
    private BorderCache borderCache;
    private Brush brush;
    private final CacheDrawModifierNode drawWithCacheModifierNode;
    private Shape shape;
    private float width;

    public /* synthetic */ BorderModifierNode(float f, Brush brush, Shape shape, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, brush, shape);
    }

    private BorderModifierNode(float widthParameter, Brush brushParameter, Shape shapeParameter) {
        this.width = widthParameter;
        this.brush = brushParameter;
        this.shape = shapeParameter;
        this.drawWithCacheModifierNode = (CacheDrawModifierNode) delegate(DrawModifierKt.CacheDrawModifierNode(new Function1<CacheDrawScope, DrawResult>() { // from class: androidx.compose.foundation.BorderModifierNode$drawWithCacheModifierNode$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final DrawResult invoke(CacheDrawScope $this$CacheDrawModifierNode) {
                boolean hasValidBorderParams = $this$CacheDrawModifierNode.mo362toPx0680j_4(this.this$0.getWidth()) >= 0.0f && Size.m3986getMinDimensionimpl($this$CacheDrawModifierNode.m3808getSizeNHjbRc()) > 0.0f;
                if (!hasValidBorderParams) {
                    return BorderKt.drawContentWithoutBorder($this$CacheDrawModifierNode);
                }
                float strokeWidthPx = Math.min(Dp.m6627equalsimpl0(this.this$0.getWidth(), Dp.INSTANCE.m6640getHairlineD9Ej5fM()) ? 1.0f : (float) Math.ceil($this$CacheDrawModifierNode.mo362toPx0680j_4(this.this$0.getWidth())), (float) Math.ceil(Size.m3986getMinDimensionimpl($this$CacheDrawModifierNode.m3808getSizeNHjbRc()) / 2.0f));
                float halfStroke = strokeWidthPx / 2.0f;
                long topLeft = OffsetKt.Offset(halfStroke, halfStroke);
                long borderSize = SizeKt.Size(Size.m3987getWidthimpl($this$CacheDrawModifierNode.m3808getSizeNHjbRc()) - strokeWidthPx, Size.m3984getHeightimpl($this$CacheDrawModifierNode.m3808getSizeNHjbRc()) - strokeWidthPx);
                boolean fillArea = 2.0f * strokeWidthPx > Size.m3986getMinDimensionimpl($this$CacheDrawModifierNode.m3808getSizeNHjbRc());
                Outline outline = this.this$0.getShape().mo273createOutlinePq9zytI($this$CacheDrawModifierNode.m3808getSizeNHjbRc(), $this$CacheDrawModifierNode.getLayoutDirection(), $this$CacheDrawModifierNode);
                if (outline instanceof Outline.Generic) {
                    return this.this$0.drawGenericBorder($this$CacheDrawModifierNode, this.this$0.getBrush(), (Outline.Generic) outline, fillArea, strokeWidthPx);
                }
                if (outline instanceof Outline.Rounded) {
                    return this.this$0.m242drawRoundRectBorderJqoCqck($this$CacheDrawModifierNode, this.this$0.getBrush(), (Outline.Rounded) outline, topLeft, borderSize, fillArea, strokeWidthPx);
                }
                if (outline instanceof Outline.Rectangle) {
                    return BorderKt.m239drawRectBorderNsqcLGU($this$CacheDrawModifierNode, this.this$0.getBrush(), topLeft, borderSize, fillArea, strokeWidthPx);
                }
                throw new NoWhenBranchMatchedException();
            }
        }));
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name and from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: setWidth-0680j_4, reason: not valid java name */
    public final void m244setWidth0680j_4(float value) {
        if (!Dp.m6627equalsimpl0(this.width, value)) {
            this.width = value;
            this.drawWithCacheModifierNode.invalidateDrawCache();
        }
    }

    public final Brush getBrush() {
        return this.brush;
    }

    public final void setBrush(Brush value) {
        if (!Intrinsics.areEqual(this.brush, value)) {
            this.brush = value;
            this.drawWithCacheModifierNode.invalidateDrawCache();
        }
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final void setShape(Shape value) {
        if (!Intrinsics.areEqual(this.shape, value)) {
            this.shape = value;
            this.drawWithCacheModifierNode.invalidateDrawCache();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00f1  */
    /* JADX WARN: Type inference failed for: r42v1, types: [T, androidx.compose.ui.graphics.ImageBitmap] */
    public final DrawResult drawGenericBorder(CacheDrawScope $this$drawGenericBorder, final Brush brush, final Outline.Generic outline, boolean fillArea, float strokeWidth) throws Throwable {
        int config;
        ColorFilter colorFilter;
        boolean z;
        ImageBitmap targetImageBitmap$iv;
        Canvas targetCanvas$iv;
        float top$iv;
        float left$iv;
        DrawContext $this$withTransform_u24lambda_u246$iv$iv;
        long previousSize$iv$iv;
        if (fillArea) {
            return $this$drawGenericBorder.onDrawWithContent(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode.drawGenericBorder.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                    invoke2(contentDrawScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ContentDrawScope $this$onDrawWithContent) {
                    $this$onDrawWithContent.drawContent();
                    DrawScope.m4698drawPathGBMwjPU$default($this$onDrawWithContent, outline.getPath(), brush, 0.0f, null, null, 0, 60, null);
                }
            });
        }
        if (brush instanceof SolidColor) {
            int config2 = ImageBitmapConfig.INSTANCE.m4378getAlpha8_sVssgQ();
            ColorFilter colorFilter2 = ColorFilter.Companion.m4200tintxETnrds$default(ColorFilter.INSTANCE, ((SolidColor) brush).getValue(), 0, 2, null);
            config = config2;
            colorFilter = colorFilter2;
        } else {
            int config3 = ImageBitmapConfig.INSTANCE.m4379getArgb8888_sVssgQ();
            config = config3;
            colorFilter = null;
        }
        final Rect pathBounds = outline.getPath().getBounds();
        if (this.borderCache == null) {
            this.borderCache = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = this.borderCache;
        Intrinsics.checkNotNull(borderCache);
        Path $this$drawGenericBorder_u24lambda_u240 = borderCache.obtainPath();
        $this$drawGenericBorder_u24lambda_u240.reset();
        Path.addRect$default($this$drawGenericBorder_u24lambda_u240, pathBounds, null, 2, null);
        $this$drawGenericBorder_u24lambda_u240.mo4051opN5in7k0($this$drawGenericBorder_u24lambda_u240, outline.getPath(), PathOperation.INSTANCE.m4450getDifferenceb3I0S0c());
        final Ref.ObjectRef cacheImageBitmap = new Ref.ObjectRef();
        final long pathBoundsSize = IntSizeKt.IntSize((int) Math.ceil(pathBounds.getWidth()), (int) Math.ceil(pathBounds.getHeight()));
        BorderCache $this$drawGenericBorder_u24lambda_u244 = this.borderCache;
        Intrinsics.checkNotNull($this$drawGenericBorder_u24lambda_u244);
        ImageBitmap targetImageBitmap$iv2 = $this$drawGenericBorder_u24lambda_u244.imageBitmap;
        Canvas targetCanvas$iv2 = $this$drawGenericBorder_u24lambda_u244.canvas;
        ImageBitmapConfig imageBitmapConfigM4371boximpl = targetImageBitmap$iv2 != null ? ImageBitmapConfig.m4371boximpl(targetImageBitmap$iv2.mo4026getConfig_sVssgQ()) : null;
        if (!(imageBitmapConfigM4371boximpl == null ? false : ImageBitmapConfig.m4374equalsimpl0(imageBitmapConfigM4371boximpl.m4377unboximpl(), ImageBitmapConfig.INSTANCE.m4379getArgb8888_sVssgQ()))) {
            z = ImageBitmapConfig.m4373equalsimpl(config, targetImageBitmap$iv2 != null ? ImageBitmapConfig.m4371boximpl(targetImageBitmap$iv2.mo4026getConfig_sVssgQ()) : null);
        }
        boolean compatibleConfig$iv = z;
        if (targetImageBitmap$iv2 == null || targetCanvas$iv2 == null || Size.m3987getWidthimpl($this$drawGenericBorder.m3808getSizeNHjbRc()) > targetImageBitmap$iv2.getWidth() || Size.m3984getHeightimpl($this$drawGenericBorder.m3808getSizeNHjbRc()) > targetImageBitmap$iv2.getHeight() || !compatibleConfig$iv) {
            ImageBitmap it$iv = ImageBitmapKt.m4384ImageBitmapx__hDU$default(IntSize.m6792getWidthimpl(pathBoundsSize), IntSize.m6791getHeightimpl(pathBoundsSize), config, false, null, 24, null);
            $this$drawGenericBorder_u24lambda_u244.imageBitmap = it$iv;
            Canvas it$iv2 = androidx.compose.ui.graphics.CanvasKt.Canvas(it$iv);
            $this$drawGenericBorder_u24lambda_u244.canvas = it$iv2;
            targetImageBitmap$iv = it$iv;
            targetCanvas$iv = it$iv2;
        } else {
            targetImageBitmap$iv = targetImageBitmap$iv2;
            targetCanvas$iv = targetCanvas$iv2;
        }
        CanvasDrawScope it$iv3 = $this$drawGenericBorder_u24lambda_u244.canvasDrawScope;
        if (it$iv3 == null) {
            it$iv3 = new CanvasDrawScope();
            $this$drawGenericBorder_u24lambda_u244.canvasDrawScope = it$iv3;
        }
        CanvasDrawScope targetDrawScope$iv = it$iv3;
        long drawSize$iv = IntSizeKt.m6804toSizeozmzZPI(pathBoundsSize);
        LayoutDirection layoutDirection$iv$iv = $this$drawGenericBorder.getLayoutDirection();
        CanvasDrawScope.DrawParams drawParams = targetDrawScope$iv.getDrawParams();
        Density prevDensity$iv$iv = drawParams.getDensity();
        LayoutDirection prevLayoutDirection$iv$iv = drawParams.getLayoutDirection();
        Canvas prevCanvas$iv$iv = drawParams.getCanvas();
        long prevSize$iv$iv = drawParams.getSize();
        CanvasDrawScope.DrawParams $this$draw_yzxVdVo_u24lambda_u240$iv$iv = targetDrawScope$iv.getDrawParams();
        $this$draw_yzxVdVo_u24lambda_u240$iv$iv.setDensity($this$drawGenericBorder);
        $this$draw_yzxVdVo_u24lambda_u240$iv$iv.setLayoutDirection(layoutDirection$iv$iv);
        $this$draw_yzxVdVo_u24lambda_u240$iv$iv.setCanvas(targetCanvas$iv);
        $this$draw_yzxVdVo_u24lambda_u240$iv$iv.m4629setSizeuvyYCjk(drawSize$iv);
        targetCanvas$iv.save();
        CanvasDrawScope $this$drawBorderCache_EMwLDEs_u24lambda_u243$iv = targetDrawScope$iv;
        DrawScope.m4703drawRectnJ9OG0$default($this$drawBorderCache_EMwLDEs_u24lambda_u243$iv, Color.INSTANCE.m4185getBlack0d7_KjU(), 0L, drawSize$iv, 0.0f, null, null, BlendMode.INSTANCE.m4074getClear0nO6VwU(), 58, null);
        float left$iv2 = -pathBounds.getLeft();
        float top$iv2 = -pathBounds.getTop();
        $this$drawBorderCache_EMwLDEs_u24lambda_u243$iv.getDrawContext().getTransform().translate(left$iv2, top$iv2);
        try {
            ?? r42 = targetImageBitmap$iv;
            left$iv = left$iv2;
            top$iv = top$iv2;
            Canvas targetCanvas$iv3 = targetCanvas$iv;
            try {
                DrawScope.m4698drawPathGBMwjPU$default($this$drawBorderCache_EMwLDEs_u24lambda_u243$iv, outline.getPath(), brush, 0.0f, new Stroke(strokeWidth * 2.0f, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                float scaleX$iv = (Size.m3987getWidthimpl($this$drawBorderCache_EMwLDEs_u24lambda_u243$iv.mo4709getSizeNHjbRc()) + 1.0f) / Size.m3987getWidthimpl($this$drawBorderCache_EMwLDEs_u24lambda_u243$iv.mo4709getSizeNHjbRc());
                float scaleY$iv = (Size.m3984getHeightimpl($this$drawBorderCache_EMwLDEs_u24lambda_u243$iv.mo4709getSizeNHjbRc()) + 1.0f) / Size.m3984getHeightimpl($this$drawBorderCache_EMwLDEs_u24lambda_u243$iv.mo4709getSizeNHjbRc());
                long pivot$iv = $this$drawBorderCache_EMwLDEs_u24lambda_u243$iv.mo4708getCenterF1C5BW0();
                DrawContext $this$withTransform_u24lambda_u246$iv$iv2 = $this$drawBorderCache_EMwLDEs_u24lambda_u243$iv.getDrawContext();
                long previousSize$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.mo4630getSizeNHjbRc();
                $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().save();
                try {
                    DrawTransform $this$scale_Fgt4K4Q_u24lambda_u242$iv = $this$withTransform_u24lambda_u246$iv$iv2.getTransform();
                    $this$scale_Fgt4K4Q_u24lambda_u242$iv.mo4637scale0AR0LA0(scaleX$iv, scaleY$iv, pivot$iv);
                    try {
                        previousSize$iv$iv = previousSize$iv$iv2;
                        try {
                            DrawScope.m4698drawPathGBMwjPU$default($this$drawBorderCache_EMwLDEs_u24lambda_u243$iv, $this$drawGenericBorder_u24lambda_u240, brush, 0.0f, null, null, BlendMode.INSTANCE.m4074getClear0nO6VwU(), 28, null);
                            try {
                                $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                                $this$withTransform_u24lambda_u246$iv$iv2.mo4631setSizeuvyYCjk(previousSize$iv$iv);
                                $this$drawBorderCache_EMwLDEs_u24lambda_u243$iv.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                                targetCanvas$iv3.restore();
                                CanvasDrawScope.DrawParams $this$draw_yzxVdVo_u24lambda_u241$iv$iv = targetDrawScope$iv.getDrawParams();
                                $this$draw_yzxVdVo_u24lambda_u241$iv$iv.setDensity(prevDensity$iv$iv);
                                $this$draw_yzxVdVo_u24lambda_u241$iv$iv.setLayoutDirection(prevLayoutDirection$iv$iv);
                                $this$draw_yzxVdVo_u24lambda_u241$iv$iv.setCanvas(prevCanvas$iv$iv);
                                $this$draw_yzxVdVo_u24lambda_u241$iv$iv.m4629setSizeuvyYCjk(prevSize$iv$iv);
                                r42.prepareToDraw();
                                cacheImageBitmap.element = r42;
                                final ColorFilter colorFilter3 = colorFilter;
                                return $this$drawGenericBorder.onDrawWithContent(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode.drawGenericBorder.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                                        invoke2(contentDrawScope);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(ContentDrawScope $this$onDrawWithContent) {
                                        $this$onDrawWithContent.drawContent();
                                        ContentDrawScope $this$translate$iv = $this$onDrawWithContent;
                                        float left$iv3 = pathBounds.getLeft();
                                        float top$iv3 = pathBounds.getTop();
                                        Ref.ObjectRef<ImageBitmap> objectRef = cacheImageBitmap;
                                        long j = pathBoundsSize;
                                        ColorFilter colorFilter4 = colorFilter3;
                                        $this$translate$iv.getDrawContext().getTransform().translate(left$iv3, top$iv3);
                                        try {
                                            DrawScope.m4692drawImageAZ2fEMs$default($this$translate$iv, objectRef.element, 0L, j, 0L, 0L, 0.0f, null, colorFilter4, 0, 0, 890, null);
                                        } finally {
                                            $this$translate$iv.getDrawContext().getTransform().translate(-left$iv3, -top$iv3);
                                        }
                                    }
                                });
                            } catch (Throwable th) {
                                th = th;
                                $this$drawBorderCache_EMwLDEs_u24lambda_u243$iv.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                            try {
                                $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                                $this$withTransform_u24lambda_u246$iv$iv.mo4631setSizeuvyYCjk(previousSize$iv$iv);
                                throw th;
                            } catch (Throwable th3) {
                                th = th3;
                                $this$drawBorderCache_EMwLDEs_u24lambda_u243$iv.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                        previousSize$iv$iv = previousSize$iv$iv2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                    previousSize$iv$iv = previousSize$iv$iv2;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            top$iv = top$iv2;
            left$iv = left$iv2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawRoundRectBorder-JqoCqck, reason: not valid java name */
    public final DrawResult m242drawRoundRectBorderJqoCqck(CacheDrawScope $this$drawRoundRectBorder_u2dJqoCqck, final Brush brush, Outline.Rounded outline, final long topLeft, final long borderSize, final boolean fillArea, final float strokeWidth) {
        if (!RoundRectKt.isSimple(outline.getRoundRect())) {
            if (this.borderCache == null) {
                this.borderCache = new BorderCache(null, null, null, null, 15, null);
            }
            BorderCache borderCache = this.borderCache;
            Intrinsics.checkNotNull(borderCache);
            Path path = borderCache.obtainPath();
            final Path roundedRectPath = BorderKt.createRoundRectPath(path, outline.getRoundRect(), strokeWidth, fillArea);
            return $this$drawRoundRectBorder_u2dJqoCqck.onDrawWithContent(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                    invoke2(contentDrawScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ContentDrawScope $this$onDrawWithContent) {
                    $this$onDrawWithContent.drawContent();
                    DrawScope.m4698drawPathGBMwjPU$default($this$onDrawWithContent, roundedRectPath, brush, 0.0f, null, null, 0, 60, null);
                }
            });
        }
        final long cornerRadius = outline.getRoundRect().m3968getTopLeftCornerRadiuskKHJgLs();
        final float halfStroke = strokeWidth / 2.0f;
        final Stroke borderStroke = new Stroke(strokeWidth, 0.0f, 0, 0, null, 30, null);
        return $this$drawRoundRectBorder_u2dJqoCqck.onDrawWithContent(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) throws Throwable {
                invoke2(contentDrawScope);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ContentDrawScope $this$onDrawWithContent) throws Throwable {
                long previousSize$iv$iv;
                $this$onDrawWithContent.drawContent();
                if (fillArea) {
                    DrawScope.m4704drawRoundRectZuiqVtQ$default($this$onDrawWithContent, brush, 0L, 0L, cornerRadius, 0.0f, null, null, 0, 246, null);
                    return;
                }
                if (CornerRadius.m3893getXimpl(cornerRadius) < halfStroke) {
                    ContentDrawScope $this$clipRect_u2drOu3jXo$iv = $this$onDrawWithContent;
                    float left$iv = strokeWidth;
                    float top$iv = strokeWidth;
                    float right$iv = Size.m3987getWidthimpl($this$onDrawWithContent.mo4709getSizeNHjbRc()) - strokeWidth;
                    float bottom$iv = Size.m3984getHeightimpl($this$onDrawWithContent.mo4709getSizeNHjbRc()) - strokeWidth;
                    int clipOp$iv = ClipOp.INSTANCE.m4147getDifferencertfAjoo();
                    Brush brush2 = brush;
                    long j = cornerRadius;
                    DrawContext $this$withTransform_u24lambda_u246$iv$iv = $this$clipRect_u2drOu3jXo$iv.getDrawContext();
                    long previousSize$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv.mo4630getSizeNHjbRc();
                    $this$withTransform_u24lambda_u246$iv$iv.getCanvas().save();
                    try {
                        DrawTransform $this$clipRect_rOu3jXo_u24lambda_u244$iv = $this$withTransform_u24lambda_u246$iv$iv.getTransform();
                        $this$clipRect_rOu3jXo_u24lambda_u244$iv.mo4633clipRectN_I0leg(left$iv, top$iv, right$iv, bottom$iv, clipOp$iv);
                        previousSize$iv$iv = previousSize$iv$iv2;
                        try {
                            DrawScope.m4704drawRoundRectZuiqVtQ$default($this$clipRect_u2drOu3jXo$iv, brush2, 0L, 0L, j, 0.0f, null, null, 0, 246, null);
                            $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u246$iv$iv.mo4631setSizeuvyYCjk(previousSize$iv$iv);
                        } catch (Throwable th) {
                            th = th;
                            $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u246$iv$iv.mo4631setSizeuvyYCjk(previousSize$iv$iv);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        previousSize$iv$iv = previousSize$iv$iv2;
                    }
                } else {
                    DrawScope.m4704drawRoundRectZuiqVtQ$default($this$onDrawWithContent, brush, topLeft, borderSize, BorderKt.m240shrinkKibmq7A(cornerRadius, halfStroke), 0.0f, borderStroke, null, 0, 208, null);
                }
            }
        });
    }
}
