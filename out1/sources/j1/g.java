package j1;

import androidx.constraintlayout.motion.widget.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f14134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f14135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f14136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f14137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f14138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f14139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f14142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14144k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f14145l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f14146m;

    @Override // androidx.constraintlayout.motion.widget.p
    public final float a() {
        return this.f14144k ? -b(this.f14146m) : b(this.f14146m);
    }

    public final float b(float f10) {
        float f11;
        float f12;
        float f13 = this.f14137d;
        if (f10 <= f13) {
            f11 = this.f14134a;
            f12 = this.f14135b;
        } else {
            int i10 = this.f14143j;
            if (i10 == 1) {
                return 0.0f;
            }
            f10 -= f13;
            f13 = this.f14138e;
            if (f10 >= f13) {
                if (i10 == 2) {
                    return this.f14141h;
                }
                float f14 = f10 - f13;
                float f15 = this.f14139f;
                if (f14 >= f15) {
                    return this.f14142i;
                }
                float f16 = this.f14136c;
                return f16 - ((f14 * f16) / f15);
            }
            f11 = this.f14135b;
            f12 = this.f14136c;
        }
        return (((f12 - f11) * f10) / f13) + f11;
    }

    public final void c(float f10, float f11, float f12, float f13, float f14) {
        if (f10 == 0.0f) {
            f10 = 1.0E-4f;
        }
        this.f14134a = f10;
        float f15 = f10 / f12;
        float f16 = (f15 * f10) / 2.0f;
        if (f10 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f11 - ((((-f10) / f12) * f10) / 2.0f)) * f12);
            if (fSqrt < f13) {
                this.f14143j = 2;
                this.f14134a = f10;
                this.f14135b = fSqrt;
                this.f14136c = 0.0f;
                float f17 = (fSqrt - f10) / f12;
                this.f14137d = f17;
                this.f14138e = fSqrt / f12;
                this.f14140g = ((f10 + fSqrt) * f17) / 2.0f;
                this.f14141h = f11;
                this.f14142i = f11;
                return;
            }
            this.f14143j = 3;
            this.f14134a = f10;
            this.f14135b = f13;
            this.f14136c = f13;
            float f18 = (f13 - f10) / f12;
            this.f14137d = f18;
            float f19 = f13 / f12;
            this.f14139f = f19;
            float f20 = ((f10 + f13) * f18) / 2.0f;
            float f21 = (f19 * f13) / 2.0f;
            this.f14138e = ((f11 - f20) - f21) / f13;
            this.f14140g = f20;
            this.f14141h = f11 - f21;
            this.f14142i = f11;
            return;
        }
        if (f16 >= f11) {
            this.f14143j = 1;
            this.f14134a = f10;
            this.f14135b = 0.0f;
            this.f14140g = f11;
            this.f14137d = (2.0f * f11) / f10;
            return;
        }
        float f22 = f11 - f16;
        float f23 = f22 / f10;
        if (f23 + f15 < f14) {
            this.f14143j = 2;
            this.f14134a = f10;
            this.f14135b = f10;
            this.f14136c = 0.0f;
            this.f14140g = f22;
            this.f14141h = f11;
            this.f14137d = f23;
            this.f14138e = f15;
            return;
        }
        float fSqrt2 = (float) Math.sqrt(((f10 * f10) / 2.0f) + (f12 * f11));
        float f24 = (fSqrt2 - f10) / f12;
        this.f14137d = f24;
        float f25 = fSqrt2 / f12;
        this.f14138e = f25;
        if (fSqrt2 < f13) {
            this.f14143j = 2;
            this.f14134a = f10;
            this.f14135b = fSqrt2;
            this.f14136c = 0.0f;
            this.f14137d = f24;
            this.f14138e = f25;
            this.f14140g = ((f10 + fSqrt2) * f24) / 2.0f;
            this.f14141h = f11;
            return;
        }
        this.f14143j = 3;
        this.f14134a = f10;
        this.f14135b = f13;
        this.f14136c = f13;
        float f26 = (f13 - f10) / f12;
        this.f14137d = f26;
        float f27 = f13 / f12;
        this.f14139f = f27;
        float f28 = ((f10 + f13) * f26) / 2.0f;
        float f29 = (f27 * f13) / 2.0f;
        this.f14138e = ((f11 - f28) - f29) / f13;
        this.f14140g = f28;
        this.f14141h = f11 - f29;
        this.f14142i = f11;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float f11;
        float f12 = this.f14137d;
        if (f10 <= f12) {
            float f13 = this.f14134a;
            f11 = ((((this.f14135b - f13) * f10) * f10) / (f12 * 2.0f)) + (f13 * f10);
        } else {
            int i10 = this.f14143j;
            if (i10 == 1) {
                f11 = this.f14140g;
            } else {
                float f14 = f10 - f12;
                float f15 = this.f14138e;
                if (f14 < f15) {
                    float f16 = this.f14140g;
                    float f17 = this.f14135b;
                    f11 = ((((this.f14136c - f17) * f14) * f14) / (f15 * 2.0f)) + (f17 * f14) + f16;
                } else if (i10 == 2) {
                    f11 = this.f14141h;
                } else {
                    float f18 = f14 - f15;
                    float f19 = this.f14139f;
                    if (f18 < f19) {
                        float f20 = this.f14141h;
                        float f21 = this.f14136c * f18;
                        f11 = (f20 + f21) - ((f21 * f18) / (f19 * 2.0f));
                    } else {
                        f11 = this.f14142i;
                    }
                }
            }
        }
        this.f14146m = f10;
        return this.f14144k ? this.f14145l - f11 : this.f14145l + f11;
    }
}
