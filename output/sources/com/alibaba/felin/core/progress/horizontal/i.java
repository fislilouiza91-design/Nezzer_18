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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class i extends Drawable implements h, m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12031b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorFilter f12033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f12034e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuffColorFilter f12036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Paint f12037h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12030a = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12032c = CommonSearchBar.STROKE_ALPHA_OPAQUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f12035f = PorterDuff.Mode.SRC_IN;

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

    public abstract void a(Canvas canvas, int i12, int i13, Paint paint);

    public abstract void c(Paint paint);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.width() == 0 || bounds.height() == 0) {
            return;
        }
        if (this.f12037h == null) {
            Paint paint = new Paint();
            this.f12037h = paint;
            paint.setAntiAlias(true);
            this.f12037h.setColor(-16777216);
            c(this.f12037h);
        }
        this.f12037h.setAlpha(this.f12032c);
        ColorFilter colorFilter = this.f12033d;
        if (colorFilter == null) {
            colorFilter = this.f12036g;
        }
        this.f12037h.setColorFilter(colorFilter);
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        if (this.f12031b && p1.a.b(this) == 1) {
            canvas.translate(bounds.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        a(canvas, bounds.width(), bounds.height(), this.f12037h);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f12032c;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f12033d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean getUseIntrinsicPadding() {
        return this.f12030a;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f12031b;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i12) {
        if (this.f12032c != i12) {
            this.f12032c = i12;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z12) {
        if (this.f12031b != z12) {
            this.f12031b = z12;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f12033d = colorFilter;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(@ColorInt int i12) {
        setTintList(ColorStateList.valueOf(i12));
    }

    @Override // android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.m
    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.f12034e = colorStateList;
        PorterDuff.Mode mode = this.f12035f;
        this.f12036g = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.m
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.f12035f = mode;
        ColorStateList colorStateList = this.f12034e;
        this.f12036g = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        invalidateSelf();
    }

    public void setUseIntrinsicPadding(boolean z12) {
        if (this.f12030a != z12) {
            this.f12030a = z12;
            invalidateSelf();
        }
    }
}
