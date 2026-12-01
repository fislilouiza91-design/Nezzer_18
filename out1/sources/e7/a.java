package e7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final com.airbnb.lottie.d f13046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final T f13047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public T f13048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Interpolator f13049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f13050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Float f13051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f13052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13055j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f13056k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f13057l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f13058m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public PointF f13059n;

    public a(com.airbnb.lottie.d dVar, @Nullable T t7, @Nullable T t10, @Nullable Interpolator interpolator, float f10, @Nullable Float f11) {
        this.f13052g = -3987645.8f;
        this.f13053h = -3987645.8f;
        this.f13054i = 784923401;
        this.f13055j = 784923401;
        this.f13056k = Float.MIN_VALUE;
        this.f13057l = Float.MIN_VALUE;
        this.f13058m = null;
        this.f13059n = null;
        this.f13046a = dVar;
        this.f13047b = t7;
        this.f13048c = t10;
        this.f13049d = interpolator;
        this.f13050e = f10;
        this.f13051f = f11;
    }

    public final float a() {
        com.airbnb.lottie.d dVar = this.f13046a;
        if (dVar == null) {
            return 1.0f;
        }
        if (this.f13057l == Float.MIN_VALUE) {
            if (this.f13051f == null) {
                this.f13057l = 1.0f;
            } else {
                this.f13057l = ((this.f13051f.floatValue() - this.f13050e) / (dVar.f6469l - dVar.f6468k)) + b();
            }
        }
        return this.f13057l;
    }

    public final float b() {
        com.airbnb.lottie.d dVar = this.f13046a;
        if (dVar == null) {
            return 0.0f;
        }
        if (this.f13056k == Float.MIN_VALUE) {
            float f10 = dVar.f6468k;
            this.f13056k = (this.f13050e - f10) / (dVar.f6469l - f10);
        }
        return this.f13056k;
    }

    public final boolean c() {
        return this.f13049d == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f13047b + ", endValue=" + this.f13048c + ", startFrame=" + this.f13050e + ", endFrame=" + this.f13051f + ", interpolator=" + this.f13049d + '}';
    }

    public a(T t7) {
        this.f13052g = -3987645.8f;
        this.f13053h = -3987645.8f;
        this.f13054i = 784923401;
        this.f13055j = 784923401;
        this.f13056k = Float.MIN_VALUE;
        this.f13057l = Float.MIN_VALUE;
        this.f13058m = null;
        this.f13059n = null;
        this.f13046a = null;
        this.f13047b = t7;
        this.f13048c = t7;
        this.f13049d = null;
        this.f13050e = Float.MIN_VALUE;
        this.f13051f = Float.valueOf(Float.MAX_VALUE);
    }
}
