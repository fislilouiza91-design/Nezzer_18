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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class CircularProgressDrawable extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinearInterpolator f3922g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h2.b f3923h = new h2.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f3924i = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Resources f3927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ValueAnimator f3928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3930f;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface ProgressDrawableSize {
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f3931a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f3932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Paint f3933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Paint f3934d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3935e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3936f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3937g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f3938h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int[] f3939i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3940j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f3941k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f3942l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f3943m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f3944n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Path f3945o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f3946p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f3947q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f3948r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f3949s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f3950t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f3951u;

        public a() {
            Paint paint = new Paint();
            this.f3932b = paint;
            Paint paint2 = new Paint();
            this.f3933c = paint2;
            Paint paint3 = new Paint();
            this.f3934d = paint3;
            this.f3935e = 0.0f;
            this.f3936f = 0.0f;
            this.f3937g = 0.0f;
            this.f3938h = 5.0f;
            this.f3946p = 1.0f;
            this.f3950t = CommonSearchBar.STROKE_ALPHA_OPAQUE;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        public final void a(int i12) {
            this.f3940j = i12;
            this.f3951u = this.f3939i[i12];
        }
    }

    public CircularProgressDrawable(@NonNull Context context) {
        context.getClass();
        this.f3927c = context.getResources();
        a aVar = new a();
        this.f3925a = aVar;
        aVar.f3939i = f3924i;
        aVar.a(0);
        setStrokeWidth(2.5f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this, aVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f3922g);
        valueAnimatorOfFloat.addListener(new c(this, aVar));
        this.f3928d = valueAnimatorOfFloat;
    }

    public static void d(float f12, a aVar) {
        if (f12 <= 0.75f) {
            aVar.f3951u = aVar.f3939i[aVar.f3940j];
            return;
        }
        float f13 = (f12 - 0.75f) / 0.25f;
        int[] iArr = aVar.f3939i;
        int i12 = aVar.f3940j;
        int i13 = iArr[i12];
        int i14 = iArr[(i12 + 1) % iArr.length];
        int i15 = (i13 >> 24) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        int i16 = (i13 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        int i17 = (i13 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        int i18 = i13 & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        aVar.f3951u = ((i15 + ((int) ((((i14 >> 24) & CommonSearchBar.STROKE_ALPHA_OPAQUE) - i15) * f13))) << 24) | ((i16 + ((int) ((((i14 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE) - i16) * f13))) << 16) | ((i17 + ((int) ((((i14 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE) - i17) * f13))) << 8) | (i18 + ((int) (f13 * ((i14 & CommonSearchBar.STROKE_ALPHA_OPAQUE) - i18))));
    }

    private float getRotation() {
        return this.f3926b;
    }

    private void setRotation(float f12) {
        this.f3926b = f12;
    }

    public final void a(float f12, a aVar, boolean z12) {
        float interpolation;
        float interpolation2;
        if (this.f3930f) {
            d(f12, aVar);
            float fFloor = (float) (Math.floor(aVar.f3943m / 0.8f) + 1.0d);
            float f13 = aVar.f3941k;
            float f14 = aVar.f3942l;
            aVar.f3935e = (((f14 - 0.01f) - f13) * f12) + f13;
            aVar.f3936f = f14;
            float f15 = aVar.f3943m;
            aVar.f3937g = androidx.appcompat.graphics.drawable.a.a(fFloor, f15, f12, f15);
            return;
        }
        if (f12 != 1.0f || z12) {
            float f16 = aVar.f3943m;
            h2.b bVar = f3923h;
            if (f12 < 0.5f) {
                interpolation = aVar.f3941k;
                interpolation2 = (bVar.getInterpolation(f12 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f17 = aVar.f3941k + 0.79f;
                interpolation = f17 - (((1.0f - bVar.getInterpolation((f12 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = f17;
            }
            float f18 = (0.20999998f * f12) + f16;
            float f19 = (f12 + this.f3929e) * 216.0f;
            aVar.f3935e = interpolation;
            aVar.f3936f = interpolation2;
            aVar.f3937g = f18;
            setRotation(f19);
        }
    }

    public final void c(float f12, float f13, float f14, float f15) {
        float f16 = this.f3927c.getDisplayMetrics().density;
        float f17 = f13 * f16;
        a aVar = this.f3925a;
        aVar.f3938h = f17;
        aVar.f3932b.setStrokeWidth(f17);
        aVar.f3947q = f12 * f16;
        aVar.a(0);
        aVar.f3948r = (int) (f14 * f16);
        aVar.f3949s = (int) (f15 * f16);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f3926b, bounds.exactCenterX(), bounds.exactCenterY());
        a aVar = this.f3925a;
        RectF rectF = aVar.f3931a;
        float f12 = aVar.f3947q;
        float fMin = (aVar.f3938h / 2.0f) + f12;
        if (f12 <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((aVar.f3948r * aVar.f3946p) / 2.0f, aVar.f3938h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f13 = aVar.f3935e;
        float f14 = aVar.f3937g;
        float f15 = (f13 + f14) * 360.0f;
        float f16 = ((aVar.f3936f + f14) * 360.0f) - f15;
        Paint paint = aVar.f3932b;
        paint.setColor(aVar.f3951u);
        paint.setAlpha(aVar.f3950t);
        float f17 = aVar.f3938h / 2.0f;
        rectF.inset(f17, f17);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, aVar.f3934d);
        float f18 = -f17;
        rectF.inset(f18, f18);
        canvas.drawArc(rectF, f15, f16, false, paint);
        if (aVar.f3944n) {
            Path path = aVar.f3945o;
            if (path == null) {
                Path path2 = new Path();
                aVar.f3945o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f19 = (aVar.f3948r * aVar.f3946p) / 2.0f;
            aVar.f3945o.moveTo(0.0f, 0.0f);
            aVar.f3945o.lineTo(aVar.f3948r * aVar.f3946p, 0.0f);
            Path path3 = aVar.f3945o;
            float f22 = aVar.f3948r;
            float f23 = aVar.f3946p;
            path3.lineTo((f22 * f23) / 2.0f, aVar.f3949s * f23);
            aVar.f3945o.offset((rectF.centerX() + fMin2) - f19, (aVar.f3938h / 2.0f) + rectF.centerY());
            aVar.f3945o.close();
            Paint paint2 = aVar.f3933c;
            paint2.setColor(aVar.f3951u);
            paint2.setAlpha(aVar.f3950t);
            canvas.save();
            canvas.rotate(f15 + f16, rectF.centerX(), rectF.centerY());
            canvas.drawPath(aVar.f3945o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3925a.f3950t;
    }

    public boolean getArrowEnabled() {
        return this.f3925a.f3944n;
    }

    public float getArrowHeight() {
        return this.f3925a.f3949s;
    }

    public float getArrowScale() {
        return this.f3925a.f3946p;
    }

    public float getArrowWidth() {
        return this.f3925a.f3948r;
    }

    public int getBackgroundColor() {
        return this.f3925a.f3934d.getColor();
    }

    public float getCenterRadius() {
        return this.f3925a.f3947q;
    }

    @NonNull
    public int[] getColorSchemeColors() {
        return this.f3925a.f3939i;
    }

    public float getEndTrim() {
        return this.f3925a.f3936f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getProgressRotation() {
        return this.f3925a.f3937g;
    }

    public float getStartTrim() {
        return this.f3925a.f3935e;
    }

    @NonNull
    public Paint.Cap getStrokeCap() {
        return this.f3925a.f3932b.getStrokeCap();
    }

    public float getStrokeWidth() {
        return this.f3925a.f3938h;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f3928d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i12) {
        this.f3925a.f3950t = i12;
        invalidateSelf();
    }

    public void setArrowEnabled(boolean z12) {
        a aVar = this.f3925a;
        if (aVar.f3944n != z12) {
            aVar.f3944n = z12;
        }
        invalidateSelf();
    }

    public void setArrowScale(float f12) {
        a aVar = this.f3925a;
        if (f12 != aVar.f3946p) {
            aVar.f3946p = f12;
        }
        invalidateSelf();
    }

    public void setBackgroundColor(int i12) {
        this.f3925a.f3934d.setColor(i12);
        invalidateSelf();
    }

    public void setCenterRadius(float f12) {
        this.f3925a.f3947q = f12;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3925a.f3932b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setColorSchemeColors(@NonNull int... iArr) {
        a aVar = this.f3925a;
        aVar.f3939i = iArr;
        aVar.a(0);
        aVar.a(0);
        invalidateSelf();
    }

    public void setProgressRotation(float f12) {
        this.f3925a.f3937g = f12;
        invalidateSelf();
    }

    public void setStrokeCap(@NonNull Paint.Cap cap) {
        this.f3925a.f3932b.setStrokeCap(cap);
        invalidateSelf();
    }

    public void setStrokeWidth(float f12) {
        a aVar = this.f3925a;
        aVar.f3938h = f12;
        aVar.f3932b.setStrokeWidth(f12);
        invalidateSelf();
    }

    public void setStyle(int i12) {
        if (i12 == 0) {
            c(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            c(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f3928d.cancel();
        a aVar = this.f3925a;
        float f12 = aVar.f3935e;
        aVar.f3941k = f12;
        float f13 = aVar.f3936f;
        aVar.f3942l = f13;
        aVar.f3943m = aVar.f3937g;
        if (f13 != f12) {
            this.f3930f = true;
            this.f3928d.setDuration(666L);
            this.f3928d.start();
            return;
        }
        aVar.a(0);
        aVar.f3941k = 0.0f;
        aVar.f3942l = 0.0f;
        aVar.f3943m = 0.0f;
        aVar.f3935e = 0.0f;
        aVar.f3936f = 0.0f;
        aVar.f3937g = 0.0f;
        this.f3928d.setDuration(1332L);
        this.f3928d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f3928d.cancel();
        setRotation(0.0f);
        a aVar = this.f3925a;
        if (aVar.f3944n) {
            aVar.f3944n = false;
        }
        aVar.a(0);
        aVar.f3941k = 0.0f;
        aVar.f3942l = 0.0f;
        aVar.f3943m = 0.0f;
        aVar.f3935e = 0.0f;
        aVar.f3936f = 0.0f;
        aVar.f3937g = 0.0f;
        invalidateSelf();
    }
}
