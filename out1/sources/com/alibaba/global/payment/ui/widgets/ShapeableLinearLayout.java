package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ShapeableLinearLayout extends LinearLayout implements oj1.p, p1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected final p1 shapeViewHelper;

    public ShapeableLinearLayout(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506415228")) {
            iSurgeon.surgeon$dispatch("-1506415228", new Object[]{this, canvas});
            return;
        }
        super.dispatchDraw(canvas);
        drawShape(canvas);
        drawStroke(canvas);
    }

    public void drawShape(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "836501623")) {
            iSurgeon.surgeon$dispatch("836501623", new Object[]{this, canvas});
        } else {
            this.shapeViewHelper.a(canvas);
        }
    }

    public void drawStroke(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1115355710")) {
            iSurgeon.surgeon$dispatch("-1115355710", new Object[]{this, canvas});
        } else {
            this.shapeViewHelper.b(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135647326")) {
            iSurgeon.surgeon$dispatch("1135647326", new Object[]{this});
            return;
        }
        super.drawableStateChanged();
        p1 p1Var = this.shapeViewHelper;
        if (p1Var == null || !p1Var.c(getDrawableState())) {
            return;
        }
        invalidate();
    }

    @NonNull
    public com.google.android.material.shape.a getShapeAppearanceModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "470004930") ? (com.google.android.material.shape.a) iSurgeon.surgeon$dispatch("470004930", new Object[]{this}) : this.shapeViewHelper.f12434d;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getShapeInterpolation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "524546402") ? ((Float) iSurgeon.surgeon$dispatch("524546402", new Object[]{this})).floatValue() : this.shapeViewHelper.f12435e;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1169442774") ? (ColorStateList) iSurgeon.surgeon$dispatch("-1169442774", new Object[]{this}) : this.shapeViewHelper.f12436f;
    }

    @Dimension
    public float getStrokeWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1303457239") ? ((Float) iSurgeon.surgeon$dispatch("1303457239", new Object[]{this})).floatValue() : this.shapeViewHelper.f12438h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-896466351")) {
            iSurgeon.surgeon$dispatch("-896466351", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            setLayerType(2, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "874711348")) {
            iSurgeon.surgeon$dispatch("874711348", new Object[]{this});
        } else {
            setLayerType(0, null);
            super.onDetachedFromWindow();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192866761")) {
            iSurgeon.surgeon$dispatch("-1192866761", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onSizeChanged(i10, i11, i12, i13);
            this.shapeViewHelper.h(i10, i11);
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.p1.a
    public void onUpdateShapeMask(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-882840122")) {
            iSurgeon.surgeon$dispatch("-882840122", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
    }

    public void setShapeAppearanceModel(@NonNull com.google.android.material.shape.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076238114")) {
            iSurgeon.surgeon$dispatch("2076238114", new Object[]{this, aVar});
        } else {
            this.shapeViewHelper.d(aVar);
        }
    }

    public void setShapeInterpolation(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-75612006")) {
            iSurgeon.surgeon$dispatch("-75612006", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.shapeViewHelper.e(f10);
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340448436")) {
            iSurgeon.surgeon$dispatch("1340448436", new Object[]{this, colorStateList});
        } else {
            this.shapeViewHelper.f(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2135955643")) {
            iSurgeon.surgeon$dispatch("2135955643", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setStrokeColor(AppCompatResources.getColorStateList(getContext(), i10));
        }
    }

    public void setStrokeWidth(@Dimension float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622437843")) {
            iSurgeon.surgeon$dispatch("-1622437843", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.shapeViewHelper.g(f10);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863659362")) {
            iSurgeon.surgeon$dispatch("-863659362", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    public ShapeableLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeableLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ShapeableLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.shapeViewHelper = new p1(this, this, context, attributeSet, i10, i11);
    }
}
