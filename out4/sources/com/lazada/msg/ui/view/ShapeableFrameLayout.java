package com.lazada.msg.ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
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
public class ShapeableFrameLayout extends FrameLayout implements p, g.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected final g shapeViewHelper;

    public ShapeableFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781638367")) {
            iSurgeon.surgeon$dispatch("781638367", new Object[]{this, canvas});
            return;
        }
        super.dispatchDraw(canvas);
        drawShape(canvas);
        drawStroke(canvas);
    }

    public void drawShape(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1489668348")) {
            iSurgeon.surgeon$dispatch("1489668348", new Object[]{this, canvas});
        } else {
            this.shapeViewHelper.a(canvas);
        }
    }

    public void drawStroke(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1952943581")) {
            iSurgeon.surgeon$dispatch("1952943581", new Object[]{this, canvas});
        } else {
            this.shapeViewHelper.b(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759185315")) {
            iSurgeon.surgeon$dispatch("759185315", new Object[]{this});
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
        return InstrumentAPI.support(iSurgeon, "-758429241") ? (com.google.android.material.shape.a) iSurgeon.surgeon$dispatch("-758429241", new Object[]{this}) : this.shapeViewHelper.d;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getShapeInterpolation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1739125949") ? ((Float) iSurgeon.surgeon$dispatch("1739125949", new Object[]{this})).floatValue() : this.shapeViewHelper.e;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-935037691") ? (ColorStateList) iSurgeon.surgeon$dispatch("-935037691", new Object[]{this}) : this.shapeViewHelper.f;
    }

    @Dimension
    public float getStrokeWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1881369308") ? ((Float) iSurgeon.surgeon$dispatch("1881369308", new Object[]{this})).floatValue() : this.shapeViewHelper.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075628842")) {
            iSurgeon.surgeon$dispatch("-1075628842", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            setLayerType(2, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "498249337")) {
            iSurgeon.surgeon$dispatch("498249337", new Object[]{this});
        } else {
            setLayerType(0, null);
            super.onDetachedFromWindow();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156658450")) {
            iSurgeon.surgeon$dispatch("1156658450", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        } else {
            super.onSizeChanged(i, i2, i3, i4);
            this.shapeViewHelper.h(i, i2);
        }
    }

    @Override // com.lazada.msg.ui.view.g.a
    public void onUpdateShapeMask(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141910047")) {
            iSurgeon.surgeon$dispatch("-2141910047", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        }
    }

    @Override // oj1.p
    public void setShapeAppearanceModel(@NonNull com.google.android.material.shape.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1645482819")) {
            iSurgeon.surgeon$dispatch("-1645482819", new Object[]{this, aVar});
        } else {
            this.shapeViewHelper.d(aVar);
        }
    }

    public void setShapeInterpolation(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1078351713")) {
            iSurgeon.surgeon$dispatch("-1078351713", new Object[]{this, Float.valueOf(f)});
        } else {
            this.shapeViewHelper.e(f);
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "17071417")) {
            iSurgeon.surgeon$dispatch("17071417", new Object[]{this, colorStateList});
        } else {
            this.shapeViewHelper.f(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115795798")) {
            iSurgeon.surgeon$dispatch("1115795798", new Object[]{this, Integer.valueOf(i)});
        } else {
            setStrokeColor(AppCompatResources.getColorStateList(getContext(), i));
        }
    }

    public void setStrokeWidth(@Dimension float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-887032888")) {
            iSurgeon.surgeon$dispatch("-887032888", new Object[]{this, Float.valueOf(f)});
        } else {
            this.shapeViewHelper.g(f);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1883819207")) {
            iSurgeon.surgeon$dispatch("-1883819207", new Object[]{this, Integer.valueOf(i)});
        } else {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    public ShapeableFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeableFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 2131952767);
    }

    public ShapeableFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.shapeViewHelper = new g(this, this, context, attributeSet, i, i2);
    }
}
