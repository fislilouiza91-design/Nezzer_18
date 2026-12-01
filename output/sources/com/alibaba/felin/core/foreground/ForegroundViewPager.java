package com.alibaba.felin.core.foreground;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ForegroundViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vi.a f11712b;

    public ForegroundViewPager(Context context) {
        super(context);
        this.f11711a = 0;
        this.f11712b = new vi.a(this, null);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        vi.a aVar = this.f11712b;
        if (aVar != null) {
            aVar.a(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f12, float f13) {
        super.drawableHotspotChanged(f12, f13);
        vi.a aVar = this.f11712b;
        if (aVar != null) {
            aVar.d(f12, f13);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        vi.a aVar = this.f11712b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException | IndexOutOfBoundsException unused) {
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        vi.a aVar = this.f11712b;
        if (aVar != null) {
            aVar.f71538f = true;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        vi.a aVar = this.f11712b;
        if (aVar != null) {
            aVar.f71538f = true;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException | IndexOutOfBoundsException | Exception unused) {
            return false;
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        vi.a aVar = this.f11712b;
        if (drawable == aVar.f71534b) {
            return;
        }
        this.f11711a = 0;
        setWillNotDraw(false);
        aVar.c(drawable);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        vi.a aVar = this.f11712b;
        return (aVar == null ? null : aVar.f71534b) == drawable || super.verifyDrawable(drawable);
    }

    public ForegroundViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11711a = 0;
        this.f11712b = new vi.a(this, null);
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
        if (i12 == 0 || i12 != this.f11711a) {
            this.f11711a = i12;
            Drawable drawable = i12 != 0 ? getResources().getDrawable(i12, getContext().getTheme()) : null;
            setWillNotDraw(false);
            this.f11712b.c(drawable);
        }
    }
}
