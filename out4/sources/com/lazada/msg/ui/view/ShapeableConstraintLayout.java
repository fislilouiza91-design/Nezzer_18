package com.lazada.msg.ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import oj1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ShapeableConstraintLayout extends ConstraintLayout implements p, g.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected final g shapeViewHelper;

    public ShapeableConstraintLayout(@NonNull Context context) {
        this(context, null);
    }

    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1330928675")) {
            iSurgeon.surgeon$dispatch("-1330928675", new Object[]{this, canvas});
            return;
        }
        super.dispatchDraw(canvas);
        drawShape(canvas);
        drawStroke(canvas);
    }

    public void drawShape(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352096446")) {
            iSurgeon.surgeon$dispatch("352096446", new Object[]{this, canvas});
        } else {
            this.shapeViewHelper.a(canvas);
        }
    }

    public void drawStroke(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1047952987")) {
            iSurgeon.surgeon$dispatch("1047952987", new Object[]{this, canvas});
        } else {
            this.shapeViewHelper.b(canvas);
        }
    }

    public void drawableStateChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1419107611")) {
            iSurgeon.surgeon$dispatch("-1419107611", new Object[]{this});
            return;
        }
        super/*android.view.ViewGroup*/.drawableStateChanged();
        g gVar = this.shapeViewHelper;
        if (gVar == null || !gVar.c(getDrawableState())) {
            return;
        }
        invalidate();
    }

    @Override // oj1.p
    @NonNull
    public com.google.android.material.shape.a getShapeAppearanceModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "522335881") ? (com.google.android.material.shape.a) iSurgeon.surgeon$dispatch("522335881", new Object[]{this}) : this.shapeViewHelper.d;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getShapeInterpolation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1363445317") ? ((Float) iSurgeon.surgeon$dispatch("-1363445317", new Object[]{this})).floatValue() : this.shapeViewHelper.e;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-814894845") ? (ColorStateList) iSurgeon.surgeon$dispatch("-814894845", new Object[]{this}) : this.shapeViewHelper.f;
    }

    @Dimension
    public float getStrokeWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1086232674") ? ((Float) iSurgeon.surgeon$dispatch("-1086232674", new Object[]{this})).floatValue() : this.shapeViewHelper.h;
    }

    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "575733912")) {
            iSurgeon.surgeon$dispatch("575733912", new Object[]{this});
        } else {
            super/*android.view.ViewGroup*/.onAttachedToWindow();
            setLayerType(2, null);
        }
    }

    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1680043589")) {
            iSurgeon.surgeon$dispatch("-1680043589", new Object[]{this});
        } else {
            setLayerType(0, null);
            super/*android.view.ViewGroup*/.onDetachedFromWindow();
        }
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932833552")) {
            iSurgeon.surgeon$dispatch("932833552", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        } else {
            super/*android.view.ViewGroup*/.onSizeChanged(i, i2, i3, i4);
            this.shapeViewHelper.h(i, i2);
        }
    }

    @Override // com.lazada.msg.ui.view.g.a
    public void onUpdateShapeMask(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1805695071")) {
            iSurgeon.surgeon$dispatch("1805695071", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        }
    }

    @Override // oj1.p
    public void setShapeAppearanceModel(@NonNull com.google.android.material.shape.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596469701")) {
            iSurgeon.surgeon$dispatch("-596469701", new Object[]{this, aVar});
        } else {
            this.shapeViewHelper.d(aVar);
        }
    }

    public void setShapeInterpolation(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1526186849")) {
            iSurgeon.surgeon$dispatch("1526186849", new Object[]{this, Float.valueOf(f)});
        } else {
            this.shapeViewHelper.e(f);
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-553467653")) {
            iSurgeon.surgeon$dispatch("-553467653", new Object[]{this, colorStateList});
        } else {
            this.shapeViewHelper.f(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252112596")) {
            iSurgeon.surgeon$dispatch("252112596", new Object[]{this, Integer.valueOf(i)});
        } else {
            setStrokeColor(AppCompatResources.getColorStateList(getContext(), i));
        }
    }

    public void setStrokeWidth(@Dimension float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1606586182")) {
            iSurgeon.surgeon$dispatch("1606586182", new Object[]{this, Float.valueOf(f)});
        } else {
            this.shapeViewHelper.g(f);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547464887")) {
            iSurgeon.surgeon$dispatch("1547464887", new Object[]{this, Integer.valueOf(i)});
        } else {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    public ShapeableConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeableConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 2131952767);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShapeableConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.shapeViewHelper = new g(this, this, context, attributeSet, i, i2);
    }
}
