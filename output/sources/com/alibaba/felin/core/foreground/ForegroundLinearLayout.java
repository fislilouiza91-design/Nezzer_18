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
    public int f11705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vi.a f11706b;

    public ForegroundLinearLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        try {
            super.draw(canvas);
            vi.a aVar = this.f11706b;
            if (aVar != null) {
                aVar.a(canvas);
            }
        } catch (Exception | StackOverflowError unused) {
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f12, float f13) {
        super.drawableHotspotChanged(f12, f13);
        vi.a aVar = this.f11706b;
        if (aVar != null) {
            aVar.d(f12, f13);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        vi.a aVar = this.f11706b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        vi.a aVar = this.f11706b;
        if (aVar != null) {
            aVar.f71538f = true;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        vi.a aVar = this.f11706b;
        if (aVar != null) {
            aVar.f71538f = true;
        }
    }

    public void setForeground(Drawable drawable, int i12) {
        vi.a aVar = this.f11706b;
        if (drawable == aVar.f71534b) {
            return;
        }
        this.f11705a = 0;
        setWillNotDraw(false);
        aVar.c(drawable);
        if (i12 > 0) {
            aVar.f71535c = i12;
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        vi.a aVar = this.f11706b;
        return (aVar == null ? null : aVar.f71534b) == drawable || super.verifyDrawable(drawable);
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11705a = 0;
        this.f11706b = new vi.a(this, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25054m1, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            if (drawable != null) {
                setForeground(drawable, dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setForeground(int i12) {
        if (i12 == 0 || i12 != this.f11705a) {
            this.f11705a = i12;
            Drawable drawable = i12 != 0 ? getResources().getDrawable(i12, getContext().getTheme()) : null;
            setWillNotDraw(false);
            this.f11706b.c(drawable);
        }
    }
}
