package androidx.swiperefreshlayout.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class CircularProgressDrawable extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinearInterpolator f3394g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h2.b f3395h = new h2.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f3396i = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Resources f3399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ValueAnimator f3400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3402f;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface ProgressDrawableSize {
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f3403a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f3404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Paint f3405c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Paint f3406d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3407e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3408f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3409g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f3410h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int[] f3411i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3412j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f3413k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f3414l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f3415m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f3416n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Path f3417o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f3418p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f3419q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f3420r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f3421s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f3422t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f3423u;

        public a() {
            Paint paint = new Paint();
            this.f3404b = paint;
            Paint paint2 = new Paint();
            this.f3405c = paint2;
            Paint paint3 = new Paint();
            this.f3406d = paint3;
            this.f3407e = 0.0f;
            this.f3408f = 0.0f;
            this.f3409g = 0.0f;
            this.f3410h = 5.0f;
            this.f3418p = 1.0f;
            this.f3422t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        public final void a(int i10) {
            this.f3412j = i10;
            this.f3423u = this.f3411i[i10];
        }
    }

    public CircularProgressDrawable(@NonNull Context context) {
        context.getClass();
        this.f3399c = context.getResources();
        a aVar = new a();
        this.f3397a = aVar;
        aVar.f3411i = f3396i;
        aVar.a(0);
        setStrokeWidth(2.5f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this, aVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f3394g);
        valueAnimatorOfFloat.addListener(new c(this, aVar));
        this.f3400d = valueAnimatorOfFloat;
    }

    public static void d(float f10, a aVar) {
        if (f10 <= 0.75f) {
            aVar.f3423u = aVar.f3411i[aVar.f3412j];
            return;
        }
        float f11 = (f10 - 0.75f) / 0.25f;
        int[] iArr = aVar.f3411i;
        int i10 = aVar.f3412j;
        int i11 = iArr[i10];
        int i12 = iArr[(i10 + 1) % iArr.length];
        int i13 = (i11 >> 24) & 255;
        int i14 = (i11 >> 16) & 255;
        int i15 = (i11 >> 8) & 255;
        int i16 = i11 & 255;
        aVar.f3423u = ((i13 + ((int) ((((i12 >> 24) & 255) - i13) * f11))) << 24) | ((i14 + ((int) ((((i12 >> 16) & 255) - i14) * f11))) << 16) | ((i15 + ((int) ((((i12 >> 8) & 255) - i15) * f11))) << 8) | (i16 + ((int) (f11 * ((i12 & 255) - i16))));
    }

    private float getRotation() {
        return this.f3398b;
    }

    private void setRotation(float f10) {
        this.f3398b = f10;
    }

    public final void a(float f10, a aVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f3402f) {
            d(f10, aVar);
            float fFloor = (float) (Math.floor(aVar.f3415m / 0.8f) + 1.0d);
            float f11 = aVar.f3413k;
            float f12 = aVar.f3414l;
            aVar.f3407e = (((f12 - 0.01f) - f11) * f10) + f11;
            aVar.f3408f = f12;
            float f13 = aVar.f3415m;
            aVar.f3409g = androidx.appcompat.graphics.drawable.a.a(fFloor, f13, f10, f13);
            return;
        }
        if (f10 != 1.0f || z10) {
            float f14 = aVar.f3415m;
            h2.b bVar = f3395h;
            if (f10 < 0.5f) {
                interpolation = aVar.f3413k;
                interpolation2 = (bVar.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f15 = aVar.f3413k + 0.79f;
                interpolation = f15 - (((1.0f - bVar.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = f15;
            }
            float f16 = (0.20999998f * f10) + f14;
            float f17 = (f10 + this.f3401e) * 216.0f;
            aVar.f3407e = interpolation;
            aVar.f3408f = interpolation2;
            aVar.f3409g = f16;
            setRotation(f17);
        }
    }

    public final void c(float f10, float f11, float f12, float f13) {
        float f14 = this.f3399c.getDisplayMetrics().density;
        float f15 = f11 * f14;
        a aVar = this.f3397a;
        aVar.f3410h = f15;
        aVar.f3404b.setStrokeWidth(f15);
        aVar.f3419q = f10 * f14;
        aVar.a(0);
        aVar.f3420r = (int) (f12 * f14);
        aVar.f3421s = (int) (f13 * f14);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f3398b, bounds.exactCenterX(), bounds.exactCenterY());
        a aVar = this.f3397a;
        RectF rectF = aVar.f3403a;
        float f10 = aVar.f3419q;
        float fMin = (aVar.f3410h / 2.0f) + f10;
        if (f10 <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((aVar.f3420r * aVar.f3418p) / 2.0f, aVar.f3410h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f11 = aVar.f3407e;
        float f12 = aVar.f3409g;
        float f13 = (f11 + f12) * 360.0f;
        float f14 = ((aVar.f3408f + f12) * 360.0f) - f13;
        Paint paint = aVar.f3404b;
        paint.setColor(aVar.f3423u);
        paint.setAlpha(aVar.f3422t);
        float f15 = aVar.f3410h / 2.0f;
        rectF.inset(f15, f15);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, aVar.f3406d);
        float f16 = -f15;
        rectF.inset(f16, f16);
        canvas.drawArc(rectF, f13, f14, false, paint);
        if (aVar.f3416n) {
            Path path = aVar.f3417o;
            if (path == null) {
                Path path2 = new Path();
                aVar.f3417o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f17 = (aVar.f3420r * aVar.f3418p) / 2.0f;
            aVar.f3417o.moveTo(0.0f, 0.0f);
            aVar.f3417o.lineTo(aVar.f3420r * aVar.f3418p, 0.0f);
            Path path3 = aVar.f3417o;
            float f18 = aVar.f3420r;
            float f19 = aVar.f3418p;
            path3.lineTo((f18 * f19) / 2.0f, aVar.f3421s * f19);
            aVar.f3417o.offset((rectF.centerX() + fMin2) - f17, (aVar.f3410h / 2.0f) + rectF.centerY());
            aVar.f3417o.close();
            Paint paint2 = aVar.f3405c;
            paint2.setColor(aVar.f3423u);
            paint2.setAlpha(aVar.f3422t);
            canvas.save();
            canvas.rotate(f13 + f14, rectF.centerX(), rectF.centerY());
            canvas.drawPath(aVar.f3417o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3397a.f3422t;
    }

    public boolean getArrowEnabled() {
        return this.f3397a.f3416n;
    }

    public float getArrowHeight() {
        return this.f3397a.f3421s;
    }

    public float getArrowScale() {
        return this.f3397a.f3418p;
    }

    public float getArrowWidth() {
        return this.f3397a.f3420r;
    }

    public int getBackgroundColor() {
        return this.f3397a.f3406d.getColor();
    }

    public float getCenterRadius() {
        return this.f3397a.f3419q;
    }

    @NonNull
    public int[] getColorSchemeColors() {
        return this.f3397a.f3411i;
    }

    public float getEndTrim() {
        return this.f3397a.f3408f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getProgressRotation() {
        return this.f3397a.f3409g;
    }

    public float getStartTrim() {
        return this.f3397a.f3407e;
    }

    @NonNull
    public Paint.Cap getStrokeCap() {
        return this.f3397a.f3404b.getStrokeCap();
    }

    public float getStrokeWidth() {
        return this.f3397a.f3410h;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f3400d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f3397a.f3422t = i10;
        invalidateSelf();
    }

    public void setArrowEnabled(boolean z10) {
        a aVar = this.f3397a;
        if (aVar.f3416n != z10) {
            aVar.f3416n = z10;
        }
        invalidateSelf();
    }

    public void setArrowScale(float f10) {
        a aVar = this.f3397a;
        if (f10 != aVar.f3418p) {
            aVar.f3418p = f10;
        }
        invalidateSelf();
    }

    public void setBackgroundColor(int i10) {
        this.f3397a.f3406d.setColor(i10);
        invalidateSelf();
    }

    public void setCenterRadius(float f10) {
        this.f3397a.f3419q = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3397a.f3404b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setColorSchemeColors(@NonNull int... iArr) {
        a aVar = this.f3397a;
        aVar.f3411i = iArr;
        aVar.a(0);
        aVar.a(0);
        invalidateSelf();
    }

    public void setProgressRotation(float f10) {
        this.f3397a.f3409g = f10;
        invalidateSelf();
    }

    public void setStrokeCap(@NonNull Paint.Cap cap) {
        this.f3397a.f3404b.setStrokeCap(cap);
        invalidateSelf();
    }

    public void setStrokeWidth(float f10) {
        a aVar = this.f3397a;
        aVar.f3410h = f10;
        aVar.f3404b.setStrokeWidth(f10);
        invalidateSelf();
    }

    public void setStyle(int i10) {
        if (i10 == 0) {
            c(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            c(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f3400d.cancel();
        a aVar = this.f3397a;
        float f10 = aVar.f3407e;
        aVar.f3413k = f10;
        float f11 = aVar.f3408f;
        aVar.f3414l = f11;
        aVar.f3415m = aVar.f3409g;
        if (f11 != f10) {
            this.f3402f = true;
            this.f3400d.setDuration(666L);
            this.f3400d.start();
            return;
        }
        aVar.a(0);
        aVar.f3413k = 0.0f;
        aVar.f3414l = 0.0f;
        aVar.f3415m = 0.0f;
        aVar.f3407e = 0.0f;
        aVar.f3408f = 0.0f;
        aVar.f3409g = 0.0f;
        this.f3400d.setDuration(1332L);
        this.f3400d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f3400d.cancel();
        setRotation(0.0f);
        a aVar = this.f3397a;
        if (aVar.f3416n) {
            aVar.f3416n = false;
        }
        aVar.a(0);
        aVar.f3413k = 0.0f;
        aVar.f3414l = 0.0f;
        aVar.f3415m = 0.0f;
        aVar.f3407e = 0.0f;
        aVar.f3408f = 0.0f;
        aVar.f3409g = 0.0f;
        invalidateSelf();
    }
}
