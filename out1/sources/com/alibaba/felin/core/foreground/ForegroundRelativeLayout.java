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
    public int f9598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vi.a f9599b;

    public ForegroundRelativeLayout(Context context) {
        super(context);
        this.f9598a = 0;
        this.f9599b = new vi.a(this, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        vi.a aVar = this.f9599b;
        if (aVar != null) {
            aVar.a(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        vi.a aVar = this.f9599b;
        if (aVar != null) {
            aVar.d(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        vi.a aVar = this.f9599b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        try {
            super.onLayout(z10, i10, i11, i12, i13);
        } catch (Exception unused) {
        }
        vi.a aVar = this.f9599b;
        if (aVar != null) {
            aVar.f16697f = true;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        vi.a aVar = this.f9599b;
        if (aVar != null) {
            aVar.f16697f = true;
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        vi.a aVar = this.f9599b;
        if (drawable == aVar.f16693b) {
            return;
        }
        this.f9598a = 0;
        setWillNotDraw(false);
        aVar.c(drawable);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        vi.a aVar = this.f9599b;
        return (aVar == null ? null : aVar.f16693b) == drawable || super.verifyDrawable(drawable);
    }

    public ForegroundRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ForegroundRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9598a = 0;
        this.f9599b = new vi.a(this, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.m1, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            if (drawable != null) {
                setForeground(drawable);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setForeground(int i10) {
        if (i10 == 0 || i10 != this.f9598a) {
            this.f9598a = i10;
            Drawable drawable = i10 != 0 ? getResources().getDrawable(i10, getContext().getTheme()) : null;
            setWillNotDraw(false);
            this.f9599b.c(drawable);
        }
    }
}
