package com.alibaba.felin.core.foreground;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ForegroundImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vi.a f11704b;

    public ForegroundImageView(Context context) {
        super(context);
        this.f11703a = 0;
        this.f11704b = new vi.a(this, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableHotspotChanged(float f12, float f13) {
        super.drawableHotspotChanged(f12, f13);
        vi.a aVar = this.f11704b;
        if (aVar != null) {
            aVar.d(f12, f13);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        vi.a aVar = this.f11704b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        vi.a aVar = this.f11704b;
        if (aVar != null) {
            aVar.a(canvas);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        vi.a aVar = this.f11704b;
        if (aVar != null) {
            aVar.f71538f = true;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        vi.a aVar = this.f11704b;
        if (aVar != null) {
            aVar.f71538f = true;
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        vi.a aVar = this.f11704b;
        if (drawable == aVar.f71534b) {
            return;
        }
        this.f11703a = 0;
        aVar.c(drawable);
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        vi.a aVar = this.f11704b;
        return (aVar == null ? null : aVar.f71534b) == drawable || super.verifyDrawable(drawable);
    }

    public ForegroundImageView(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.f11703a = 0;
        this.f11704b = new vi.a(this, null);
        if (attributeSet == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25054m1, 0, 0)) == null) {
            return;
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setForeground(int i12) {
        if (i12 == 0 || i12 != this.f11703a) {
            this.f11703a = i12;
            this.f11704b.c(i12 != 0 ? getResources().getDrawable(i12, getContext().getTheme()) : null);
        }
    }
}
