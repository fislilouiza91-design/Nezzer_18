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
    public int f9594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vi.a f9595b;

    public ForegroundImageView(Context context) {
        super(context);
        this.f9594a = 0;
        this.f9595b = new vi.a(this, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        vi.a aVar = this.f9595b;
        if (aVar != null) {
            aVar.d(f10, f11);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        vi.a aVar = this.f9595b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        vi.a aVar = this.f9595b;
        if (aVar != null) {
            aVar.a(canvas);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        vi.a aVar = this.f9595b;
        if (aVar != null) {
            aVar.f16697f = true;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        vi.a aVar = this.f9595b;
        if (aVar != null) {
            aVar.f16697f = true;
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        vi.a aVar = this.f9595b;
        if (drawable == aVar.f16693b) {
            return;
        }
        this.f9594a = 0;
        aVar.c(drawable);
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        vi.a aVar = this.f9595b;
        return (aVar == null ? null : aVar.f16693b) == drawable || super.verifyDrawable(drawable);
    }

    public ForegroundImageView(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.f9594a = 0;
        this.f9595b = new vi.a(this, null);
        if (attributeSet == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.m1, 0, 0)) == null) {
            return;
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setForeground(int i10) {
        if (i10 == 0 || i10 != this.f9594a) {
            this.f9594a = i10;
            this.f9595b.c(i10 != 0 ? getResources().getDrawable(i10, getContext().getTheme()) : null);
        }
    }
}
