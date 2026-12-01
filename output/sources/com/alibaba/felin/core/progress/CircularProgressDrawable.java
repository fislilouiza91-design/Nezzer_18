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
    public final RectF f11962a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f11963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f11964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.alibaba.felin.core.progress.b f11966e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Style {
    }

    public static class a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final LinearInterpolator f11967j = new LinearInterpolator();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final h2.b f11968k = new h2.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f11971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f11972d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f11975g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f11976h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f11977i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h2.b f11969a = f11968k;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LinearInterpolator f11970b = f11967j;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f11973e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f11974f = 1.0f;

        public a(@NonNull Context context, boolean z12) {
            this.f11971c = context.getResources().getDimension(2131165505);
            if (z12) {
                this.f11972d = new int[]{-16776961};
                this.f11975g = 20;
                this.f11976h = 300;
            } else {
                this.f11972d = new int[]{context.getResources().getColor(2131100078)};
                this.f11975g = context.getResources().getInteger(2131427336);
                this.f11976h = context.getResources().getInteger(2131427335);
            }
            this.f11977i = 1;
        }

        public final CircularProgressDrawable a() {
            return new CircularProgressDrawable(new h(this.f11970b, this.f11969a, this.f11971c, this.f11972d, this.f11973e, this.f11974f, this.f11975g, this.f11976h, this.f11977i));
        }
    }

    public interface b {
    }

    public CircularProgressDrawable(h hVar) {
        this.f11963b = hVar;
        Paint paint = new Paint();
        this.f11964c = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hVar.f595c);
        paint.setStrokeCap(hVar.f601i == 1 ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        paint.setColor(hVar.f596d[0]);
        a();
    }

    public final void a() {
        if (this.f11966e == null) {
            com.alibaba.felin.core.progress.b bVar = new com.alibaba.felin.core.progress.b();
            bVar.f11991i = 0.0f;
            bVar.f11992j = 0.0f;
            bVar.f11993k = 1.0f;
            bVar.f11998p = this;
            h hVar = this.f11963b;
            h2.b bVar2 = hVar.f594b;
            LinearInterpolator linearInterpolator = hVar.f593a;
            bVar.f11989g = 0;
            int[] iArr = hVar.f596d;
            bVar.f11995m = iArr;
            bVar.f11988f = iArr[0];
            int i12 = hVar.f599g;
            bVar.f11996n = i12;
            int i13 = hVar.f600h;
            bVar.f11997o = i13;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
            bVar.f11985c = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setInterpolator(linearInterpolator);
            bVar.f11985c.setDuration((long) (2000.0f / hVar.f598f));
            bVar.f11985c.addUpdateListener(new aj.b(bVar));
            bVar.f11985c.setRepeatCount(-1);
            bVar.f11985c.setRepeatMode(1);
            float f12 = i12;
            float f13 = i13;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f12, f13);
            bVar.f11983a = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setInterpolator(bVar2);
            ValueAnimator valueAnimator = bVar.f11983a;
            long j12 = (long) (600.0f / hVar.f597e);
            valueAnimator.setDuration(j12);
            bVar.f11983a.addUpdateListener(new c(bVar));
            bVar.f11983a.addListener(new d(bVar));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f13, f12);
            bVar.f11984b = valueAnimatorOfFloat3;
            valueAnimatorOfFloat3.setInterpolator(bVar2);
            bVar.f11984b.setDuration(j12);
            bVar.f11984b.addUpdateListener(new e(bVar));
            bVar.f11984b.addListener(new f(bVar));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
            bVar.f11986d = valueAnimatorOfFloat4;
            valueAnimatorOfFloat4.setInterpolator(com.alibaba.felin.core.progress.b.f11982r);
            bVar.f11986d.setDuration(200L);
            bVar.f11986d.addUpdateListener(new g(bVar));
            this.f11966e = bVar;
        }
    }

    public final void c() {
        com.alibaba.felin.core.progress.b bVar = this.f11966e;
        if (!bVar.f11998p.f11965d || bVar.f11986d.isRunning()) {
            return;
        }
        bVar.f11986d.addListener(new com.alibaba.felin.core.progress.a(bVar));
        bVar.f11986d.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f12;
        if (this.f11965d) {
            com.alibaba.felin.core.progress.b bVar = this.f11966e;
            Paint paint = this.f11964c;
            float f13 = bVar.f11992j - bVar.f11991i;
            float f14 = bVar.f11990h;
            if (!bVar.f11987e) {
                f13 += 360.0f - f14;
            }
            float f15 = f13 % 360.0f;
            float f16 = bVar.f11993k;
            if (f16 < 1.0f) {
                float f17 = f16 * f14;
                f15 = ((f14 - f17) + f15) % 360.0f;
                f12 = f17;
            } else {
                f12 = f14;
            }
            canvas.drawArc(bVar.f11998p.getDrawableBounds(), f15, f12, false, paint);
        }
    }

    public Paint getCurrentPaint() {
        return this.f11964c;
    }

    public RectF getDrawableBounds() {
        return this.f11962a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f11965d;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float f12 = this.f11963b.f595c;
        RectF rectF = this.f11962a;
        float f13 = f12 / 2.0f;
        rectF.left = rect.left + f13 + 0.5f;
        rectF.right = (rect.right - f13) - 0.5f;
        rectF.top = rect.top + f13 + 0.5f;
        rectF.bottom = (rect.bottom - f13) - 0.5f;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i12) {
        this.f11964c.setAlpha(i12);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11964c.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        a();
        com.alibaba.felin.core.progress.b bVar = this.f11966e;
        bVar.f11986d.cancel();
        bVar.f11994l = true;
        bVar.f11993k = 1.0f;
        bVar.f11998p.getCurrentPaint().setColor(bVar.f11988f);
        bVar.f11985c.start();
        bVar.f11983a.start();
        this.f11965d = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f11965d = false;
        com.alibaba.felin.core.progress.b bVar = this.f11966e;
        bVar.getClass();
        try {
            bVar.f11985c.cancel();
            bVar.f11983a.cancel();
            bVar.f11984b.cancel();
            bVar.f11986d.cancel();
        } catch (RuntimeException unused) {
        }
        invalidateSelf();
    }
}
