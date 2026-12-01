package com.alibaba.felin.core.foreground;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ForegroundRelativeLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vi.a f11708b;

    public ForegroundRelativeLayout(Context context) {
        super(context);
        this.f11707a = 0;
        this.f11708b = new vi.a(this, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        vi.a aVar = this.f11708b;
        if (aVar != null) {
            aVar.a(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f12, float f13) {
        super.drawableHotspotChanged(f12, f13);
        vi.a aVar = this.f11708b;
        if (aVar != null) {
            aVar.d(f12, f13);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        vi.a aVar = this.f11708b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        try {
            super.onLayout(z12, i12, i13, i14, i15);
        } catch (Exception unused) {
        }
        vi.a aVar = this.f11708b;
        if (aVar != null) {
            aVar.f71538f = true;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        vi.a aVar = this.f11708b;
        if (aVar != null) {
            aVar.f71538f = true;
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        vi.a aVar = this.f11708b;
        if (drawable == aVar.f71534b) {
            return;
        }
        this.f11707a = 0;
        setWillNotDraw(false);
        aVar.c(drawable);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        vi.a aVar = this.f11708b;
        return (aVar == null ? null : aVar.f71534b) == drawable || super.verifyDrawable(drawable);
    }

    public ForegroundRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ForegroundRelativeLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f11707a = 0;
        this.f11708b = new vi.a(this, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25054m1, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            if (drawable != null) {
                setForeground(drawable);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setForeground(int i12) {
        if (i12 == 0 || i12 != this.f11707a) {
            this.f11707a = i12;
            Drawable drawable = i12 != 0 ? getResources().getDrawable(i12, getContext().getTheme()) : null;
            setWillNotDraw(false);
            this.f11708b.c(drawable);
        }
    }
}
