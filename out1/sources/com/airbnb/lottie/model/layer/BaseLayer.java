package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.d;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.q;
import d7.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import y6.e;
import z6.a;
import z6.c;
import z6.g;
import z6.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class BaseLayer implements e, a.InterfaceC0239a, KeyPathElement {
    private static final int CLIP_SAVE_FLAG = 2;
    private static final int CLIP_TO_LAYER_SAVE_FLAG = 16;
    private static final int MATRIX_SAVE_FLAG = 1;
    private static final int SAVE_FLAGS = 19;
    private final List<a<?, ?>> animations;
    final Matrix boundsMatrix;
    private final Paint clearPaint;
    private final String drawTraceName;
    private final Paint dstInPaint;
    private final Paint dstOutPaint;

    @Nullable
    private c inOutAnimation;
    final Layer layerModel;
    final LottieDrawable lottieDrawable;

    @Nullable
    private g mask;
    private final RectF maskBoundsRect;
    private final RectF matteBoundsRect;

    @Nullable
    private BaseLayer matteLayer;
    private final Paint mattePaint;

    @Nullable
    private BaseLayer parentLayer;
    private List<BaseLayer> parentLayers;
    private final RectF rect;
    private final RectF tempMaskBoundsRect;
    final o transform;
    private boolean visible;
    private final Path path = new Path();
    private final Matrix matrix = new Matrix();
    private final Paint contentPaint = new x6.a(1);

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.BaseLayer$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode;
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public BaseLayer(LottieDrawable lottieDrawable, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.dstInPaint = new x6.a(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.dstOutPaint = new x6.a(mode2);
        x6.a aVar = new x6.a(1);
        this.mattePaint = aVar;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        x6.a aVar2 = new x6.a();
        aVar2.setXfermode(new PorterDuffXfermode(mode3));
        this.clearPaint = aVar2;
        this.rect = new RectF();
        this.maskBoundsRect = new RectF();
        this.matteBoundsRect = new RectF();
        this.tempMaskBoundsRect = new RectF();
        this.boundsMatrix = new Matrix();
        this.animations = new ArrayList();
        this.visible = true;
        this.lottieDrawable = lottieDrawable;
        this.layerModel = layer;
        this.drawTraceName = layer.getName() + "#draw";
        if (layer.getMatteType() == Layer.MatteType.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        o oVarCreateAnimation = layer.getTransform().createAnimation();
        this.transform = oVarCreateAnimation;
        oVarCreateAnimation.b(this);
        if (layer.getMasks() != null && !layer.getMasks().isEmpty()) {
            g gVar = new g(layer.getMasks());
            this.mask = gVar;
            Iterator it = gVar.f17398a.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(this);
            }
            for (a<?, ?> aVar3 : this.mask.f17399b) {
                addAnimation(aVar3);
                aVar3.a(this);
            }
        }
        setupInOutAnimations();
    }

    private void applyAddMask(Canvas canvas, Matrix matrix, Mask mask, a<ShapeData, Path> aVar, a<Integer, Integer> aVar2) {
        this.path.set(aVar.f());
        this.path.transform(matrix);
        this.contentPaint.setAlpha((int) (aVar2.f().intValue() * 2.55f));
        canvas.drawPath(this.path, this.contentPaint);
    }

    private void applyIntersectMask(Canvas canvas, Matrix matrix, Mask mask, a<ShapeData, Path> aVar, a<Integer, Integer> aVar2) {
        i.e(canvas, this.rect, this.dstInPaint);
        this.path.set(aVar.f());
        this.path.transform(matrix);
        this.contentPaint.setAlpha((int) (aVar2.f().intValue() * 2.55f));
        canvas.drawPath(this.path, this.contentPaint);
        canvas.restore();
    }

    private void applyInvertedAddMask(Canvas canvas, Matrix matrix, Mask mask, a<ShapeData, Path> aVar, a<Integer, Integer> aVar2) {
        i.e(canvas, this.rect, this.contentPaint);
        canvas.drawRect(this.rect, this.contentPaint);
        this.path.set(aVar.f());
        this.path.transform(matrix);
        this.contentPaint.setAlpha((int) (aVar2.f().intValue() * 2.55f));
        canvas.drawPath(this.path, this.dstOutPaint);
        canvas.restore();
    }

    private void applyInvertedIntersectMask(Canvas canvas, Matrix matrix, Mask mask, a<ShapeData, Path> aVar, a<Integer, Integer> aVar2) {
        i.e(canvas, this.rect, this.dstInPaint);
        canvas.drawRect(this.rect, this.contentPaint);
        this.dstOutPaint.setAlpha((int) (aVar2.f().intValue() * 2.55f));
        this.path.set(aVar.f());
        this.path.transform(matrix);
        canvas.drawPath(this.path, this.dstOutPaint);
        canvas.restore();
    }

    private void applyInvertedSubtractMask(Canvas canvas, Matrix matrix, Mask mask, a<ShapeData, Path> aVar, a<Integer, Integer> aVar2) {
        i.e(canvas, this.rect, this.dstOutPaint);
        canvas.drawRect(this.rect, this.contentPaint);
        this.dstOutPaint.setAlpha((int) (aVar2.f().intValue() * 2.55f));
        this.path.set(aVar.f());
        this.path.transform(matrix);
        canvas.drawPath(this.path, this.dstOutPaint);
        canvas.restore();
    }

    private void applyMasks(Canvas canvas, Matrix matrix) {
        Matrix matrix2;
        i.f(canvas, this.rect, this.dstInPaint, SAVE_FLAGS);
        if (Build.VERSION.SDK_INT < 28) {
            clearCanvas(canvas);
        }
        com.airbnb.lottie.c.a();
        int i10 = 0;
        while (i10 < this.mask.f17400c.size()) {
            Mask mask = this.mask.f17400c.get(i10);
            a<ShapeData, Path> aVar = (a) this.mask.f17398a.get(i10);
            a<Integer, Integer> aVar2 = (a) this.mask.f17399b.get(i10);
            int i11 = AnonymousClass2.$SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[mask.getMaskMode().ordinal()];
            if (i11 == 1) {
                matrix2 = matrix;
                if (areAllMasksNone()) {
                    this.contentPaint.setAlpha(255);
                    canvas.drawRect(this.rect, this.contentPaint);
                }
            } else if (i11 == 2) {
                matrix2 = matrix;
                if (i10 == 0) {
                    this.contentPaint.setColor(-16777216);
                    this.contentPaint.setAlpha(255);
                    canvas.drawRect(this.rect, this.contentPaint);
                }
                if (mask.isInverted()) {
                    applyInvertedSubtractMask(canvas, matrix2, mask, aVar, aVar2);
                } else {
                    applySubtractMask(canvas, matrix2, mask, aVar, aVar2);
                }
            } else if (i11 == 3) {
                Canvas canvas2 = canvas;
                matrix2 = matrix;
                if (mask.isInverted()) {
                    applyInvertedIntersectMask(canvas2, matrix2, mask, aVar, aVar2);
                } else {
                    applyIntersectMask(canvas2, matrix2, mask, aVar, aVar2);
                }
                canvas = canvas2;
            } else if (i11 != 4) {
                matrix2 = matrix;
            } else if (mask.isInverted()) {
                matrix2 = matrix;
                applyInvertedAddMask(canvas, matrix2, mask, aVar, aVar2);
            } else {
                matrix2 = matrix;
                applyAddMask(canvas, matrix2, mask, aVar, aVar2);
            }
            i10++;
            matrix = matrix2;
        }
        canvas.restore();
        com.airbnb.lottie.c.a();
    }

    private void applySubtractMask(Canvas canvas, Matrix matrix, Mask mask, a<ShapeData, Path> aVar, a<Integer, Integer> aVar2) {
        this.path.set(aVar.f());
        this.path.transform(matrix);
        canvas.drawPath(this.path, this.dstOutPaint);
    }

    private boolean areAllMasksNone() {
        if (!this.mask.f17398a.isEmpty()) {
            for (int i10 = 0; i10 < this.mask.f17400c.size(); i10++) {
                if (this.mask.f17400c.get(i10).getMaskMode() == Mask.MaskMode.MASK_MODE_NONE) {
                }
            }
            return true;
        }
        return false;
    }

    private void buildParentLayerListIfNeeded() {
        if (this.parentLayers != null) {
            return;
        }
        if (this.parentLayer == null) {
            this.parentLayers = Collections.EMPTY_LIST;
            return;
        }
        this.parentLayers = new ArrayList();
        for (BaseLayer baseLayer = this.parentLayer; baseLayer != null; baseLayer = baseLayer.parentLayer) {
            this.parentLayers.add(baseLayer);
        }
    }

    private void clearCanvas(Canvas canvas) {
        RectF rectF = this.rect;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.clearPaint);
        com.airbnb.lottie.c.a();
    }

    @Nullable
    public static BaseLayer forModel(Layer layer, LottieDrawable lottieDrawable, d dVar) {
        switch (AnonymousClass2.$SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[layer.getLayerType().ordinal()]) {
            case 1:
                return new ShapeLayer(lottieDrawable, layer);
            case 2:
                return new CompositionLayer(lottieDrawable, layer, (List) dVar.f6460c.get(layer.getRefId()), dVar);
            case 3:
                return new SolidLayer(lottieDrawable, layer);
            case 4:
                return new ImageLayer(lottieDrawable, layer);
            case 5:
                return new NullLayer(lottieDrawable, layer);
            case 6:
                return new TextLayer(lottieDrawable, layer);
            default:
                d7.e.b("Unknown layer type " + layer.getLayerType());
                return null;
        }
    }

    private void intersectBoundsWithMask(RectF rectF, Matrix matrix) {
        this.maskBoundsRect.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (hasMasksOnThisLayer()) {
            int size = this.mask.f17400c.size();
            for (int i10 = 0; i10 < size; i10++) {
                Mask mask = this.mask.f17400c.get(i10);
                this.path.set((Path) ((a) this.mask.f17398a.get(i10)).f());
                this.path.transform(matrix);
                int i11 = AnonymousClass2.$SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[mask.getMaskMode().ordinal()];
                if (i11 == 1 || i11 == 2) {
                    return;
                }
                if ((i11 == 3 || i11 == 4) && mask.isInverted()) {
                    return;
                }
                this.path.computeBounds(this.tempMaskBoundsRect, false);
                if (i10 == 0) {
                    this.maskBoundsRect.set(this.tempMaskBoundsRect);
                } else {
                    RectF rectF2 = this.maskBoundsRect;
                    rectF2.set(Math.min(rectF2.left, this.tempMaskBoundsRect.left), Math.min(this.maskBoundsRect.top, this.tempMaskBoundsRect.top), Math.max(this.maskBoundsRect.right, this.tempMaskBoundsRect.right), Math.max(this.maskBoundsRect.bottom, this.tempMaskBoundsRect.bottom));
                }
            }
            if (rectF.intersect(this.maskBoundsRect)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void intersectBoundsWithMatte(RectF rectF, Matrix matrix) {
        if (hasMatteOnThisLayer() && this.layerModel.getMatteType() != Layer.MatteType.INVERT) {
            this.matteBoundsRect.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.matteLayer.getBounds(this.matteBoundsRect, matrix, true);
            if (rectF.intersect(this.matteBoundsRect)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void invalidateSelf() {
        this.lottieDrawable.invalidateSelf();
    }

    private void recordRenderTime(float f10) {
        q qVar = this.lottieDrawable.getComposition().f6458a;
        String name = this.layerModel.getName();
        if (!qVar.f6563a) {
            return;
        }
        HashMap map = qVar.f6565c;
        d7.g gVar = (d7.g) map.get(name);
        if (gVar == null) {
            gVar = new d7.g();
            map.put(name, gVar);
        }
        int i10 = gVar.f12836a + 1;
        gVar.f12836a = i10;
        if (i10 == Integer.MAX_VALUE) {
            gVar.f12836a = i10 / 2;
        }
        if (!name.equals("__container")) {
            return;
        }
        Iterator it = qVar.f6564b.iterator();
        while (true) {
            androidx.collection.g.a aVar = (androidx.collection.g.a) it;
            if (!aVar.hasNext()) {
                return;
            } else {
                ((q.a) aVar.next()).a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVisible(boolean z10) {
        if (z10 != this.visible) {
            this.visible = z10;
            invalidateSelf();
        }
    }

    private void setupInOutAnimations() {
        if (this.layerModel.getInOutKeyframes().isEmpty()) {
            setVisible(true);
            return;
        }
        c cVar = new c(this.layerModel.getInOutKeyframes());
        this.inOutAnimation = cVar;
        cVar.f17384b = true;
        cVar.a(new a.InterfaceC0239a() { // from class: com.airbnb.lottie.model.layer.BaseLayer.1
            @Override // z6.a.InterfaceC0239a
            public void onValueChanged() {
                BaseLayer baseLayer = BaseLayer.this;
                baseLayer.setVisible(baseLayer.inOutAnimation.k() == 1.0f);
            }
        });
        setVisible(this.inOutAnimation.f().floatValue() == 1.0f);
        addAnimation(this.inOutAnimation);
    }

    public void addAnimation(@Nullable a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.animations.add(aVar);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    @CallSuper
    public <T> void addValueCallback(T t7, @Nullable e7.c<T> cVar) {
        this.transform.c(t7, cVar);
    }

    @Override // y6.e
    public void draw(Canvas canvas, Matrix matrix, int i10) {
        if (!this.visible || this.layerModel.isHidden()) {
            com.airbnb.lottie.c.a();
            return;
        }
        buildParentLayerListIfNeeded();
        this.matrix.reset();
        this.matrix.set(matrix);
        for (int size = this.parentLayers.size() - 1; size >= 0; size--) {
            this.matrix.preConcat(this.parentLayers.get(size).transform.e());
        }
        com.airbnb.lottie.c.a();
        a<Integer, Integer> aVar = this.transform.f17423j;
        int iIntValue = (int) ((((i10 / 255.0f) * (aVar == null ? 100 : aVar.f().intValue())) / 100.0f) * 255.0f);
        if (!hasMatteOnThisLayer() && !hasMasksOnThisLayer()) {
            this.matrix.preConcat(this.transform.e());
            drawLayer(canvas, this.matrix, iIntValue);
            com.airbnb.lottie.c.a();
            com.airbnb.lottie.c.a();
            recordRenderTime(0.0f);
            return;
        }
        getBounds(this.rect, this.matrix, false);
        intersectBoundsWithMatte(this.rect, matrix);
        this.matrix.preConcat(this.transform.e());
        intersectBoundsWithMask(this.rect, this.matrix);
        if (!this.rect.intersect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight())) {
            this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        com.airbnb.lottie.c.a();
        if (!this.rect.isEmpty()) {
            this.contentPaint.setAlpha(255);
            i.f(canvas, this.rect, this.contentPaint, 31);
            com.airbnb.lottie.c.a();
            clearCanvas(canvas);
            drawLayer(canvas, this.matrix, iIntValue);
            com.airbnb.lottie.c.a();
            if (hasMasksOnThisLayer()) {
                applyMasks(canvas, this.matrix);
            }
            if (hasMatteOnThisLayer()) {
                i.f(canvas, this.rect, this.mattePaint, SAVE_FLAGS);
                com.airbnb.lottie.c.a();
                clearCanvas(canvas);
                this.matteLayer.draw(canvas, matrix, iIntValue);
                canvas.restore();
                com.airbnb.lottie.c.a();
                com.airbnb.lottie.c.a();
            }
            canvas.restore();
            com.airbnb.lottie.c.a();
        }
        com.airbnb.lottie.c.a();
        recordRenderTime(0.0f);
    }

    public abstract void drawLayer(Canvas canvas, Matrix matrix, int i10);

    @Override // y6.e
    @CallSuper
    public void getBounds(RectF rectF, Matrix matrix, boolean z10) {
        this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        buildParentLayerListIfNeeded();
        this.boundsMatrix.set(matrix);
        if (z10) {
            List<BaseLayer> list = this.parentLayers;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.boundsMatrix.preConcat(this.parentLayers.get(size).transform.e());
                }
            } else {
                BaseLayer baseLayer = this.parentLayer;
                if (baseLayer != null) {
                    this.boundsMatrix.preConcat(baseLayer.transform.e());
                }
            }
        }
        this.boundsMatrix.preConcat(this.transform.e());
    }

    public Layer getLayerModel() {
        return this.layerModel;
    }

    @Override // y6.c
    public String getName() {
        return this.layerModel.getName();
    }

    public boolean hasMasksOnThisLayer() {
        g gVar = this.mask;
        return (gVar == null || gVar.f17398a.isEmpty()) ? false : true;
    }

    public boolean hasMatteOnThisLayer() {
        return this.matteLayer != null;
    }

    @Override // z6.a.InterfaceC0239a
    public void onValueChanged() {
        invalidateSelf();
    }

    public void removeAnimation(a<?, ?> aVar) {
        this.animations.remove(aVar);
    }

    public void resolveChildKeyPath(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        if (keyPath.matches(getName(), i10)) {
            if (!"__container".equals(getName())) {
                keyPath2 = keyPath2.addKey(getName());
                if (keyPath.fullyResolvesTo(getName(), i10)) {
                    list.add(keyPath2.resolve(this));
                }
            }
            if (keyPath.propagateToChildren(getName(), i10)) {
                resolveChildKeyPath(keyPath, keyPath.incrementDepthBy(getName(), i10) + i10, list, keyPath2);
            }
        }
    }

    @Override // y6.c
    public void setContents(List<y6.c> list, List<y6.c> list2) {
    }

    public void setMatteLayer(@Nullable BaseLayer baseLayer) {
        this.matteLayer = baseLayer;
    }

    public void setParentLayer(@Nullable BaseLayer baseLayer) {
        this.parentLayer = baseLayer;
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        o oVar = this.transform;
        a<Integer, Integer> aVar = oVar.f17423j;
        if (aVar != null) {
            aVar.i(f10);
        }
        a<?, Float> aVar2 = oVar.f17426m;
        if (aVar2 != null) {
            aVar2.i(f10);
        }
        a<?, Float> aVar3 = oVar.f17427n;
        if (aVar3 != null) {
            aVar3.i(f10);
        }
        a<PointF, PointF> aVar4 = oVar.f17419f;
        if (aVar4 != null) {
            aVar4.i(f10);
        }
        a<?, PointF> aVar5 = oVar.f17420g;
        if (aVar5 != null) {
            aVar5.i(f10);
        }
        a<e7.d, e7.d> aVar6 = oVar.f17421h;
        if (aVar6 != null) {
            aVar6.i(f10);
        }
        a<Float, Float> aVar7 = oVar.f17422i;
        if (aVar7 != null) {
            aVar7.i(f10);
        }
        c cVar = oVar.f17424k;
        if (cVar != null) {
            cVar.i(f10);
        }
        c cVar2 = oVar.f17425l;
        if (cVar2 != null) {
            cVar2.i(f10);
        }
        if (this.mask != null) {
            for (int i10 = 0; i10 < this.mask.f17398a.size(); i10++) {
                ((a) this.mask.f17398a.get(i10)).i(f10);
            }
        }
        if (this.layerModel.getTimeStretch() != 0.0f) {
            f10 /= this.layerModel.getTimeStretch();
        }
        c cVar3 = this.inOutAnimation;
        if (cVar3 != null) {
            cVar3.i(f10 / this.layerModel.getTimeStretch());
        }
        BaseLayer baseLayer = this.matteLayer;
        if (baseLayer != null) {
            this.matteLayer.setProgress(baseLayer.layerModel.getTimeStretch() * f10);
        }
        for (int i11 = 0; i11 < this.animations.size(); i11++) {
            this.animations.get(i11).i(f10);
        }
    }
}
