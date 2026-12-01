package com.alibaba.android.bindingx.core.internal;

import android.view.animation.AnimationUtils;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class q implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b.ChoreographerFrameCallbackC0080b f9124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f9125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f9126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f9127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f9128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9129f;

    /* JADX WARN: Code duplicated, block: B:32:0x0126  */
    /* JADX WARN: Code duplicated, block: B:34:0x012c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0135  */
    @Override // com.alibaba.android.bindingx.core.internal.b.a
    public final void b() {
        int i10;
        long j10;
        u.a aVar;
        double dCos;
        double dCos2;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        u uVar = (u) this;
        boolean z10 = uVar.f9141h;
        u.a aVar2 = uVar.f9147n;
        if (!z10) {
            double d10 = uVar.f9127d;
            aVar2.f9153a = d10;
            uVar.f9148o = d10;
            uVar.f9140g = jCurrentAnimationTimeMillis;
            uVar.f9152s = 0.0d;
            uVar.f9141h = true;
        }
        double d11 = (jCurrentAnimationTimeMillis - uVar.f9140g) / 1000.0d;
        if (uVar.a()) {
            j10 = jCurrentAnimationTimeMillis;
            aVar = aVar2;
            i10 = 0;
        } else {
            if (d11 > 0.064d) {
                d11 = 0.064d;
            }
            uVar.f9152s += d11;
            double d12 = uVar.f9143j;
            double d13 = uVar.f9144k;
            i10 = 0;
            double d14 = uVar.f9142i;
            j10 = jCurrentAnimationTimeMillis;
            double d15 = -uVar.f9145l;
            double dSqrt = d12 / (Math.sqrt(d14 * d13) * 2.0d);
            double dSqrt2 = Math.sqrt(d14 / d13);
            double dSqrt3 = Math.sqrt(1.0d - (dSqrt * dSqrt)) * dSqrt2;
            aVar = aVar2;
            double d16 = uVar.f9149p - uVar.f9148o;
            double d17 = uVar.f9152s;
            if (dSqrt < 1.0d) {
                double dExp = Math.exp((-dSqrt) * dSqrt2 * d17);
                double d18 = dSqrt * dSqrt2;
                double d19 = (d18 * d16) + d15;
                double d20 = d17 * dSqrt3;
                dCos2 = uVar.f9149p - (((Math.cos(d20) * d16) + (Math.sin(d20) * (d19 / dSqrt3))) * dExp);
                dCos = (((Math.cos(d20) * d16) + ((Math.sin(d20) * d19) / dSqrt3)) * (d18 * dExp)) - (((Math.cos(d20) * d19) - (Math.sin(d20) * (dSqrt3 * d16))) * dExp);
            } else {
                double dExp2 = Math.exp((-dSqrt2) * d17);
                dCos = ((dSqrt2 * dSqrt2 * d17 * d16) + (((d17 * dSqrt2) - 1.0d) * d15)) * dExp2;
                dCos2 = uVar.f9149p - (((((dSqrt2 * d16) + d15) * d17) + d16) * dExp2);
            }
            double d21 = dCos;
            aVar.f9153a = dCos2;
            aVar.f9154b = d21;
            if (uVar.a()) {
                if (uVar.f9142i > 0.0d) {
                    double d22 = uVar.f9149p;
                    uVar.f9148o = d22;
                    aVar.f9153a = d22;
                } else {
                    double d23 = aVar.f9153a;
                    uVar.f9149p = d23;
                    uVar.f9148o = d23;
                }
                aVar.f9154b = 0.0d;
            } else if (uVar.f9146m && uVar.f9142i > 0.0d) {
                double d24 = uVar.f9148o;
                double d25 = uVar.f9149p;
                if ((d24 < d25 && aVar.f9153a > d25) || (d24 > d25 && aVar.f9153a < d25)) {
                    if (uVar.f9142i > 0.0d) {
                        double d26 = uVar.f9149p;
                        uVar.f9148o = d26;
                        aVar.f9153a = d26;
                    } else {
                        double d27 = aVar.f9153a;
                        uVar.f9149p = d27;
                        uVar.f9148o = d27;
                    }
                    aVar.f9154b = 0.0d;
                }
            }
        }
        uVar.f9140g = j10;
        uVar.f9127d = aVar.f9153a;
        uVar.f9128e = aVar.f9154b;
        if (uVar.a()) {
            uVar.f9129f = true;
        }
        g gVar = this.f9125b;
        if (gVar != null) {
            double d28 = this.f9127d;
            double d29 = this.f9128e;
            if (rh.g.f15682a) {
                Locale locale = Locale.getDefault();
                Double dValueOf = Double.valueOf(d28);
                Double dValueOf2 = Double.valueOf(d29);
                Object[] objArr = new Object[2];
                objArr[i10] = dValueOf;
                objArr[1] = dValueOf2;
                String.format(locale, "animation update, [value: %f, velocity: %f]", objArr);
            }
            try {
                JSMath.applySpringValueToScope(gVar.f9024d, d28, d29);
                if (!gVar.q(gVar.f9030j, gVar.f9024d)) {
                    gVar.p("spring", gVar.f9021a, gVar.f9024d);
                }
            } catch (Exception unused) {
            }
        }
        if (this.f9129f) {
            g gVar2 = this.f9126c;
            if (gVar2 != null) {
                double d30 = this.f9127d;
                double d31 = this.f9128e;
                if (rh.g.f15682a) {
                    Locale locale2 = Locale.getDefault();
                    Double dValueOf3 = Double.valueOf(d30);
                    Double dValueOf4 = Double.valueOf(d31);
                    Object[] objArr2 = new Object[2];
                    objArr2[i10] = dValueOf3;
                    objArr2[1] = dValueOf4;
                    String.format(locale2, "animation end, [value: %f, velocity: %f]", objArr2);
                }
                u uVar2 = gVar2.f9070n;
                gVar2.t("end", uVar2.f9127d, uVar2.f9128e, new Object[i10]);
            }
            b.ChoreographerFrameCallbackC0080b choreographerFrameCallbackC0080b = this.f9124a;
            if (choreographerFrameCallbackC0080b != null) {
                choreographerFrameCallbackC0080b.b();
            }
        }
    }
}
