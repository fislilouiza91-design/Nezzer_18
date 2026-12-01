package com.alibaba.felin.core.progress;

import aj.c;
import aj.d;
import aj.e;
import aj.f;
import aj.g;
import aj.h;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class CircularProgressDrawable extends Drawable implements Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f9853a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f9854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f9855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.alibaba.felin.core.progress.b f9857e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Style {
    }

    public static class a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final LinearInterpolator f9858j = new LinearInterpolator();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final h2.b f9859k = new h2.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f9862c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f9863d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f9866g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f9867h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f9868i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h2.b f9860a = f9859k;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LinearInterpolator f9861b = f9858j;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f9864e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f9865f = 1.0f;

        public a(@NonNull Context context, boolean z10) {
            this.f9862c = context.getResources().getDimension(2131165505);
            if (z10) {
                this.f9863d = new int[]{-16776961};
                this.f9866g = 20;
                this.f9867h = 300;
            } else {
                this.f9863d = new int[]{context.getResources().getColor(2131100078)};
                this.f9866g = context.getResources().getInteger(2131427336);
                this.f9867h = context.getResources().getInteger(2131427335);
            }
            this.f9868i = 1;
        }

        public final CircularProgressDrawable a() {
            return new CircularProgressDrawable(new h(this.f9861b, this.f9860a, this.f9862c, this.f9863d, this.f9864e, this.f9865f, this.f9866g, this.f9867h, this.f9868i));
        }
    }

    public interface b {
    }

    public CircularProgressDrawable(h hVar) {
        this.f9854b = hVar;
        Paint paint = new Paint();
        this.f9855c = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hVar.f135c);
        paint.setStrokeCap(hVar.f141i == 1 ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        paint.setColor(hVar.f136d[0]);
        a();
    }

    public final void a() {
        if (this.f9857e == null) {
            com.alibaba.felin.core.progress.b bVar = new com.alibaba.felin.core.progress.b();
            bVar.f9882i = 0.0f;
            bVar.f9883j = 0.0f;
            bVar.f9884k = 1.0f;
            bVar.f9889p = this;
            h hVar = this.f9854b;
            h2.b bVar2 = hVar.f134b;
            LinearInterpolator linearInterpolator = hVar.f133a;
            bVar.f9880g = 0;
            int[] iArr = hVar.f136d;
            bVar.f9886m = iArr;
            bVar.f9879f = iArr[0];
            int i10 = hVar.f139g;
            bVar.f9887n = i10;
            int i11 = hVar.f140h;
            bVar.f9888o = i11;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
            bVar.f9876c = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setInterpolator(linearInterpolator);
            bVar.f9876c.setDuration((long) (2000.0f / hVar.f138f));
            bVar.f9876c.addUpdateListener(new aj.b(bVar));
            bVar.f9876c.setRepeatCount(-1);
            bVar.f9876c.setRepeatMode(1);
            float f10 = i10;
            float f11 = i11;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f10, f11);
            bVar.f9874a = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setInterpolator(bVar2);
            ValueAnimator valueAnimator = bVar.f9874a;
            long j10 = (long) (600.0f / hVar.f137e);
            valueAnimator.setDuration(j10);
            bVar.f9874a.addUpdateListener(new c(bVar));
            bVar.f9874a.addListener(new d(bVar));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f11, f10);
            bVar.f9875b = valueAnimatorOfFloat3;
            valueAnimatorOfFloat3.setInterpolator(bVar2);
            bVar.f9875b.setDuration(j10);
            bVar.f9875b.addUpdateListener(new e(bVar));
            bVar.f9875b.addListener(new f(bVar));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
            bVar.f9877d = valueAnimatorOfFloat4;
            valueAnimatorOfFloat4.setInterpolator(com.alibaba.felin.core.progress.b.f9873r);
            bVar.f9877d.setDuration(200L);
            bVar.f9877d.addUpdateListener(new g(bVar));
            this.f9857e = bVar;
        }
    }

    public final void c() {
        com.alibaba.felin.core.progress.b bVar = this.f9857e;
        if (!bVar.f9889p.f9856d || bVar.f9877d.isRunning()) {
            return;
        }
        bVar.f9877d.addListener(new com.alibaba.felin.core.progress.a(bVar));
        bVar.f9877d.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f10;
        if (this.f9856d) {
            com.alibaba.felin.core.progress.b bVar = this.f9857e;
            Paint paint = this.f9855c;
            float f11 = bVar.f9883j - bVar.f9882i;
            float f12 = bVar.f9881h;
            if (!bVar.f9878e) {
                f11 += 360.0f - f12;
            }
            float f13 = f11 % 360.0f;
            float f14 = bVar.f9884k;
            if (f14 < 1.0f) {
                float f15 = f14 * f12;
                f13 = ((f12 - f15) + f13) % 360.0f;
                f10 = f15;
            } else {
                f10 = f12;
            }
            canvas.drawArc(bVar.f9889p.getDrawableBounds(), f13, f10, false, paint);
        }
    }

    public Paint getCurrentPaint() {
        return this.f9855c;
    }

    public RectF getDrawableBounds() {
        return this.f9853a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f9856d;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float f10 = this.f9854b.f135c;
        RectF rectF = this.f9853a;
        float f11 = f10 / 2.0f;
        rectF.left = rect.left + f11 + 0.5f;
        rectF.right = (rect.right - f11) - 0.5f;
        rectF.top = rect.top + f11 + 0.5f;
        rectF.bottom = (rect.bottom - f11) - 0.5f;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f9855c.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9855c.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        a();
        com.alibaba.felin.core.progress.b bVar = this.f9857e;
        bVar.f9877d.cancel();
        bVar.f9885l = true;
        bVar.f9884k = 1.0f;
        bVar.f9889p.getCurrentPaint().setColor(bVar.f9879f);
        bVar.f9876c.start();
        bVar.f9874a.start();
        this.f9856d = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f9856d = false;
        com.alibaba.felin.core.progress.b bVar = this.f9857e;
        bVar.getClass();
        try {
            bVar.f9876c.cancel();
            bVar.f9874a.cancel();
            bVar.f9875b.cancel();
            bVar.f9877d.cancel();
        } catch (RuntimeException unused) {
        }
        invalidateSelf();
    }
}
