package j1;

import androidx.constraintlayout.motion.widget.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f56850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f56851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f56852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f56853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f56854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f56855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f56856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f56857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f56858i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f56859j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f56860k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f56861l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f56862m;

    @Override // androidx.constraintlayout.motion.widget.p
    public final float a() {
        return this.f56860k ? -b(this.f56862m) : b(this.f56862m);
    }

    public final float b(float f12) {
        float f13;
        float f14;
        float f15 = this.f56853d;
        if (f12 <= f15) {
            f13 = this.f56850a;
            f14 = this.f56851b;
        } else {
            int i12 = this.f56859j;
            if (i12 == 1) {
                return 0.0f;
            }
            f12 -= f15;
            f15 = this.f56854e;
            if (f12 >= f15) {
                if (i12 == 2) {
                    return this.f56857h;
                }
                float f16 = f12 - f15;
                float f17 = this.f56855f;
                if (f16 >= f17) {
                    return this.f56858i;
                }
                float f18 = this.f56852c;
                return f18 - ((f16 * f18) / f17);
            }
            f13 = this.f56851b;
            f14 = this.f56852c;
        }
        return (((f14 - f13) * f12) / f15) + f13;
    }

    public final void c(float f12, float f13, float f14, float f15, float f16) {
        if (f12 == 0.0f) {
            f12 = 1.0E-4f;
        }
        this.f56850a = f12;
        float f17 = f12 / f14;
        float f18 = (f17 * f12) / 2.0f;
        if (f12 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f13 - ((((-f12) / f14) * f12) / 2.0f)) * f14);
            if (fSqrt < f15) {
                this.f56859j = 2;
                this.f56850a = f12;
                this.f56851b = fSqrt;
                this.f56852c = 0.0f;
                float f19 = (fSqrt - f12) / f14;
                this.f56853d = f19;
                this.f56854e = fSqrt / f14;
                this.f56856g = ((f12 + fSqrt) * f19) / 2.0f;
                this.f56857h = f13;
                this.f56858i = f13;
                return;
            }
            this.f56859j = 3;
            this.f56850a = f12;
            this.f56851b = f15;
            this.f56852c = f15;
            float f22 = (f15 - f12) / f14;
            this.f56853d = f22;
            float f23 = f15 / f14;
            this.f56855f = f23;
            float f24 = ((f12 + f15) * f22) / 2.0f;
            float f25 = (f23 * f15) / 2.0f;
            this.f56854e = ((f13 - f24) - f25) / f15;
            this.f56856g = f24;
            this.f56857h = f13 - f25;
            this.f56858i = f13;
            return;
        }
        if (f18 >= f13) {
            this.f56859j = 1;
            this.f56850a = f12;
            this.f56851b = 0.0f;
            this.f56856g = f13;
            this.f56853d = (2.0f * f13) / f12;
            return;
        }
        float f26 = f13 - f18;
        float f27 = f26 / f12;
        if (f27 + f17 < f16) {
            this.f56859j = 2;
            this.f56850a = f12;
            this.f56851b = f12;
            this.f56852c = 0.0f;
            this.f56856g = f26;
            this.f56857h = f13;
            this.f56853d = f27;
            this.f56854e = f17;
            return;
        }
        float fSqrt2 = (float) Math.sqrt(((f12 * f12) / 2.0f) + (f14 * f13));
        float f28 = (fSqrt2 - f12) / f14;
        this.f56853d = f28;
        float f29 = fSqrt2 / f14;
        this.f56854e = f29;
        if (fSqrt2 < f15) {
            this.f56859j = 2;
            this.f56850a = f12;
            this.f56851b = fSqrt2;
            this.f56852c = 0.0f;
            this.f56853d = f28;
            this.f56854e = f29;
            this.f56856g = ((f12 + fSqrt2) * f28) / 2.0f;
            this.f56857h = f13;
            return;
        }
        this.f56859j = 3;
        this.f56850a = f12;
        this.f56851b = f15;
        this.f56852c = f15;
        float f32 = (f15 - f12) / f14;
        this.f56853d = f32;
        float f33 = f15 / f14;
        this.f56855f = f33;
        float f34 = ((f12 + f15) * f32) / 2.0f;
        float f35 = (f33 * f15) / 2.0f;
        this.f56854e = ((f13 - f34) - f35) / f15;
        this.f56856g = f34;
        this.f56857h = f13 - f35;
        this.f56858i = f13;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f12) {
        float f13;
        float f14 = this.f56853d;
        if (f12 <= f14) {
            float f15 = this.f56850a;
            f13 = ((((this.f56851b - f15) * f12) * f12) / (f14 * 2.0f)) + (f15 * f12);
        } else {
            int i12 = this.f56859j;
            if (i12 == 1) {
                f13 = this.f56856g;
            } else {
                float f16 = f12 - f14;
                float f17 = this.f56854e;
                if (f16 < f17) {
                    float f18 = this.f56856g;
                    float f19 = this.f56851b;
                    f13 = ((((this.f56852c - f19) * f16) * f16) / (f17 * 2.0f)) + (f19 * f16) + f18;
                } else if (i12 == 2) {
                    f13 = this.f56857h;
                } else {
                    float f22 = f16 - f17;
                    float f23 = this.f56855f;
                    if (f22 < f23) {
                        float f24 = this.f56857h;
                        float f25 = this.f56852c * f22;
                        f13 = (f24 + f25) - ((f25 * f22) / (f23 * 2.0f));
                    } else {
                        f13 = this.f56858i;
                    }
                }
            }
        }
        this.f56862m = f12;
        return this.f56860k ? this.f56861l - f13 : this.f56861l + f13;
    }
}
