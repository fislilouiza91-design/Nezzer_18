package com.alibaba.felin.core.progress.horizontal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class i extends Drawable implements h, m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9922b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorFilter f9924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f9925e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuffColorFilter f9927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Paint f9928h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9921a = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9923c = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f9926f = PorterDuff.Mode.SRC_IN;

    public i(Context context) {
        setAutoMirrored(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{2130968945});
        try {
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            setTint(color);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public abstract void a(Canvas canvas, int i10, int i11, Paint paint);

    public abstract void c(Paint paint);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.width() == 0 || bounds.height() == 0) {
            return;
        }
        if (this.f9928h == null) {
            Paint paint = new Paint();
            this.f9928h = paint;
            paint.setAntiAlias(true);
            this.f9928h.setColor(-16777216);
            c(this.f9928h);
        }
        this.f9928h.setAlpha(this.f9923c);
        ColorFilter colorFilter = this.f9924d;
        if (colorFilter == null) {
            colorFilter = this.f9927g;
        }
        this.f9928h.setColorFilter(colorFilter);
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        if (this.f9922b && p1.a.b(this) == 1) {
            canvas.translate(bounds.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        a(canvas, bounds.width(), bounds.height(), this.f9928h);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9923c;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f9924d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean getUseIntrinsicPadding() {
        return this.f9921a;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f9922b;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f9923c != i10) {
            this.f9923c = i10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        if (this.f9922b != z10) {
            this.f9922b = z10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f9924d = colorFilter;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(@ColorInt int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.m
    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.f9925e = colorStateList;
        PorterDuff.Mode mode = this.f9926f;
        this.f9927g = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.m
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.f9926f = mode;
        ColorStateList colorStateList = this.f9925e;
        this.f9927g = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        invalidateSelf();
    }

    public void setUseIntrinsicPadding(boolean z10) {
        if (this.f9921a != z10) {
            this.f9921a = z10;
            invalidateSelf();
        }
    }
}
