package com.lazada.msg.ui.view;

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
import oj1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ShapeableLinearLayout extends LinearLayout implements p, g.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected final g shapeViewHelper;

    public ShapeableLinearLayout(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NonNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975218011")) {
            iSurgeon.surgeon$dispatch("-1975218011", new Object[]{this, canvas});
            return;
        }
        super.dispatchDraw(canvas);
        drawShape(canvas);
        drawStroke(canvas);
    }

    public void drawShape(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-529524490")) {
            iSurgeon.surgeon$dispatch("-529524490", new Object[]{this, canvas});
        } else {
            this.shapeViewHelper.a(canvas);
        }
    }

    public void drawStroke(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-512492253")) {
            iSurgeon.surgeon$dispatch("-512492253", new Object[]{this, canvas});
        } else {
            this.shapeViewHelper.b(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331869469")) {
            iSurgeon.surgeon$dispatch("331869469", new Object[]{this});
            return;
        }
        super.drawableStateChanged();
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
        return InstrumentAPI.support(iSurgeon, "76827329") ? (com.google.android.material.shape.a) iSurgeon.surgeon$dispatch("76827329", new Object[]{this}) : this.shapeViewHelper.d;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getShapeInterpolation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1377236611") ? ((Float) iSurgeon.surgeon$dispatch("1377236611", new Object[]{this})).floatValue() : this.shapeViewHelper.e;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "627159499") ? (ColorStateList) iSurgeon.surgeon$dispatch("627159499", new Object[]{this}) : this.shapeViewHelper.f;
    }

    @Dimension
    public float getStrokeWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "191970262") ? ((Float) iSurgeon.surgeon$dispatch("191970262", new Object[]{this})).floatValue() : this.shapeViewHelper.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1837889744")) {
            iSurgeon.surgeon$dispatch("1837889744", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            setLayerType(2, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70933491")) {
            iSurgeon.surgeon$dispatch("70933491", new Object[]{this});
        } else {
            setLayerType(0, null);
            super.onDetachedFromWindow();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "696453592")) {
            iSurgeon.surgeon$dispatch("696453592", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        } else {
            super.onSizeChanged(i, i2, i3, i4);
            this.shapeViewHelper.h(i, i2);
        }
    }

    @Override // com.lazada.msg.ui.view.g.a
    public void onUpdateShapeMask(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2017147097")) {
            iSurgeon.surgeon$dispatch("-2017147097", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        }
    }

    @Override // oj1.p
    public void setShapeAppearanceModel(@NonNull com.google.android.material.shape.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522332925")) {
            iSurgeon.surgeon$dispatch("-1522332925", new Object[]{this, aVar});
        } else {
            this.shapeViewHelper.d(aVar);
        }
    }

    public void setShapeInterpolation(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587980697")) {
            iSurgeon.surgeon$dispatch("587980697", new Object[]{this, Float.valueOf(f)});
        } else {
            this.shapeViewHelper.e(f);
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200544051")) {
            iSurgeon.surgeon$dispatch("1200544051", new Object[]{this, colorStateList});
        } else {
            this.shapeViewHelper.f(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1232492956")) {
            iSurgeon.surgeon$dispatch("1232492956", new Object[]{this, Integer.valueOf(i)});
        } else {
            setStrokeColor(AppCompatResources.getColorStateList(getContext(), i));
        }
    }

    public void setStrokeWidth(@Dimension float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718795762")) {
            iSurgeon.surgeon$dispatch("-1718795762", new Object[]{this, Float.valueOf(f)});
        } else {
            this.shapeViewHelper.g(f);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1767122049")) {
            iSurgeon.surgeon$dispatch("-1767122049", new Object[]{this, Integer.valueOf(i)});
        } else {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    public ShapeableLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeableLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 2131952767);
    }

    public ShapeableLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.shapeViewHelper = new g(this, this, context, attributeSet, i, i2);
    }
}
