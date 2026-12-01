package e7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final com.airbnb.lottie.d f51942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final T f51943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public T f51944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Interpolator f51945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f51946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Float f51947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f51948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f51949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f51950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f51951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f51952k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f51953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f51954m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public PointF f51955n;

    public a(com.airbnb.lottie.d dVar, @Nullable T t7, @Nullable T t12, @Nullable Interpolator interpolator, float f12, @Nullable Float f13) {
        this.f51948g = -3987645.8f;
        this.f51949h = -3987645.8f;
        this.f51950i = 784923401;
        this.f51951j = 784923401;
        this.f51952k = Float.MIN_VALUE;
        this.f51953l = Float.MIN_VALUE;
        this.f51954m = null;
        this.f51955n = null;
        this.f51942a = dVar;
        this.f51943b = t7;
        this.f51944c = t12;
        this.f51945d = interpolator;
        this.f51946e = f12;
        this.f51947f = f13;
    }

    public final float a() {
        com.airbnb.lottie.d dVar = this.f51942a;
        if (dVar == null) {
            return 1.0f;
        }
        if (this.f51953l == Float.MIN_VALUE) {
            if (this.f51947f == null) {
                this.f51953l = 1.0f;
            } else {
                this.f51953l = ((this.f51947f.floatValue() - this.f51946e) / (dVar.f8573l - dVar.f8572k)) + b();
            }
        }
        return this.f51953l;
    }

    public final float b() {
        com.airbnb.lottie.d dVar = this.f51942a;
        if (dVar == null) {
            return 0.0f;
        }
        if (this.f51952k == Float.MIN_VALUE) {
            float f12 = dVar.f8572k;
            this.f51952k = (this.f51946e - f12) / (dVar.f8573l - f12);
        }
        return this.f51952k;
    }

    public final boolean c() {
        return this.f51945d == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f51943b + ", endValue=" + this.f51944c + ", startFrame=" + this.f51946e + ", endFrame=" + this.f51947f + ", interpolator=" + this.f51945d + '}';
    }

    public a(T t7) {
        this.f51948g = -3987645.8f;
        this.f51949h = -3987645.8f;
        this.f51950i = 784923401;
        this.f51951j = 784923401;
        this.f51952k = Float.MIN_VALUE;
        this.f51953l = Float.MIN_VALUE;
        this.f51954m = null;
        this.f51955n = null;
        this.f51942a = null;
        this.f51943b = t7;
        this.f51944c = t7;
        this.f51945d = null;
        this.f51946e = Float.MIN_VALUE;
        this.f51947f = Float.valueOf(Float.MAX_VALUE);
    }
}
