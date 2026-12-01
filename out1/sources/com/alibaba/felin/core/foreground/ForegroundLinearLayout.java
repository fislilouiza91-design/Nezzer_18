package com.alibaba.felin.core.foreground;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ForegroundLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vi.a f9597b;

    public ForegroundLinearLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        try {
            super.draw(canvas);
            vi.a aVar = this.f9597b;
            if (aVar != null) {
                aVar.a(canvas);
            }
        } catch (Exception | StackOverflowError unused) {
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        vi.a aVar = this.f9597b;
        if (aVar != null) {
            aVar.d(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        vi.a aVar = this.f9597b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        vi.a aVar = this.f9597b;
        if (aVar != null) {
            aVar.f16697f = true;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        vi.a aVar = this.f9597b;
        if (aVar != null) {
            aVar.f16697f = true;
        }
    }

    public void setForeground(Drawable drawable, int i10) {
        vi.a aVar = this.f9597b;
        if (drawable == aVar.f16693b) {
            return;
        }
        this.f9596a = 0;
        setWillNotDraw(false);
        aVar.c(drawable);
        if (i10 > 0) {
            aVar.f16694c = i10;
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        vi.a aVar = this.f9597b;
        return (aVar == null ? null : aVar.f16693b) == drawable || super.verifyDrawable(drawable);
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9596a = 0;
        this.f9597b = new vi.a(this, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.m1, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            if (drawable != null) {
                setForeground(drawable, dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setForeground(int i10) {
        if (i10 == 0 || i10 != this.f9596a) {
            this.f9596a = i10;
            Drawable drawable = i10 != 0 ? getResources().getDrawable(i10, getContext().getTheme()) : null;
            setWillNotDraw(false);
            this.f9597b.c(drawable);
        }
    }
}
