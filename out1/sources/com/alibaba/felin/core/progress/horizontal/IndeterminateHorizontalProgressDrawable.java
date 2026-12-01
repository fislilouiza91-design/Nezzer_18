package com.alibaba.felin.core.progress.horizontal;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class IndeterminateHorizontalProgressDrawable extends c implements j {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final RectF f9895p = new RectF(-180.0f, -1.0f, 180.0f, 1.0f);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final RectF f9896q = new RectF(-180.0f, -5.0f, 180.0f, 5.0f);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final RectF f9897r = new RectF(-144.0f, -1.0f, 144.0f, 1.0f);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final RectTransformX f9898s = new RectTransformX(-522.6f);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final RectTransformX f9899t = new RectTransformX(-197.6f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9903m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public RectTransformX f9904n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RectTransformX f9905o;

    @Override // com.alibaba.felin.core.progress.horizontal.i
    public final void a(Canvas canvas, int i10, int i11, Paint paint) {
        boolean z10 = this.f9921a;
        RectF rectF = f9895p;
        if (z10) {
            RectF rectF2 = f9896q;
            canvas.scale(i10 / rectF2.width(), i11 / rectF2.height());
            canvas.translate(rectF2.width() / 2.0f, rectF2.height() / 2.0f);
        } else {
            canvas.scale(i10 / rectF.width(), i11 / rectF.height());
            canvas.translate(rectF.width() / 2.0f, rectF.height() / 2.0f);
        }
        if (this.f9902l) {
            paint.setAlpha(Math.round(this.f9923c * this.f9903m));
            canvas.drawRect(rectF, paint);
            paint.setAlpha(this.f9923c);
        }
        RectTransformX rectTransformX = this.f9905o;
        int iSave = canvas.save();
        canvas.translate(rectTransformX.f9906a, 0.0f);
        canvas.scale(rectTransformX.f9907b, 1.0f);
        RectF rectF3 = f9897r;
        canvas.drawRect(rectF3, paint);
        canvas.restoreToCount(iSave);
        RectTransformX rectTransformX2 = this.f9904n;
        int iSave2 = canvas.save();
        canvas.translate(rectTransformX2.f9906a, 0.0f);
        canvas.scale(rectTransformX2.f9907b, 1.0f);
        canvas.drawRect(rectF3, paint);
        canvas.restoreToCount(iSave2);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i
    public final void c(Paint paint) {
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f9921a ? this.f9901k : this.f9900j;
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.j
    public boolean getShowTrack() {
        return this.f9902l;
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i, com.alibaba.felin.core.progress.horizontal.h
    public /* bridge */ /* synthetic */ boolean getUseIntrinsicPadding() {
        return super.getUseIntrinsicPadding();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i10) {
        super.setAlpha(i10);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z10) {
        super.setAutoMirrored(z10);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(@Nullable ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.j
    public void setShowTrack(boolean z10) {
        if (this.f9902l != z10) {
            this.f9902l = z10;
            invalidateSelf();
        }
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTint(@ColorInt int i10) {
        super.setTint(i10);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i, android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.m
    public /* bridge */ /* synthetic */ void setTintList(@Nullable ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i, android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.m
    public /* bridge */ /* synthetic */ void setTintMode(@NonNull PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i, com.alibaba.felin.core.progress.horizontal.h
    public /* bridge */ /* synthetic */ void setUseIntrinsicPadding(boolean z10) {
        super.setUseIntrinsicPadding(z10);
    }

    public static class RectTransformX {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f9906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f9907b;

        public RectTransformX(float f10) {
            this.f9906a = f10;
            this.f9907b = 0.1f;
        }

        @Keep
        public void setScaleX(float f10) {
            this.f9907b = f10;
        }

        @Keep
        public void setTranslateX(float f10) {
            this.f9906a = f10;
        }

        public RectTransformX(RectTransformX rectTransformX) {
            this.f9906a = rectTransformX.f9906a;
            this.f9907b = rectTransformX.f9907b;
        }
    }
}
