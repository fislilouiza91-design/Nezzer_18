package com.alibaba.android.bindingx.core.internal;

import android.view.animation.AnimationUtils;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class q implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b.ChoreographerFrameCallbackC0120b f11231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f11232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f11233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f11234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f11235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11236f;

    /* JADX WARN: Code duplicated, block: B:32:0x0126  */
    /* JADX WARN: Code duplicated, block: B:34:0x012c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0135  */
    @Override // com.alibaba.android.bindingx.core.internal.b.a
    public final void b() {
        int i12;
        long j12;
        u.a aVar;
        double dCos;
        double dCos2;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        u uVar = (u) this;
        boolean z12 = uVar.f11248h;
        u.a aVar2 = uVar.f11254n;
        if (!z12) {
            double d12 = uVar.f11234d;
            aVar2.f11260a = d12;
            uVar.f11255o = d12;
            uVar.f11247g = jCurrentAnimationTimeMillis;
            uVar.f11259s = 0.0d;
            uVar.f11248h = true;
        }
        double d13 = (jCurrentAnimationTimeMillis - uVar.f11247g) / 1000.0d;
        if (uVar.a()) {
            j12 = jCurrentAnimationTimeMillis;
            aVar = aVar2;
            i12 = 0;
        } else {
            if (d13 > 0.064d) {
                d13 = 0.064d;
            }
            uVar.f11259s += d13;
            double d14 = uVar.f11250j;
            double d15 = uVar.f11251k;
            i12 = 0;
            double d16 = uVar.f11249i;
            j12 = jCurrentAnimationTimeMillis;
            double d17 = -uVar.f11252l;
            double dSqrt = d14 / (Math.sqrt(d16 * d15) * 2.0d);
            double dSqrt2 = Math.sqrt(d16 / d15);
            double dSqrt3 = Math.sqrt(1.0d - (dSqrt * dSqrt)) * dSqrt2;
            aVar = aVar2;
            double d18 = uVar.f11256p - uVar.f11255o;
            double d19 = uVar.f11259s;
            if (dSqrt < 1.0d) {
                double dExp = Math.exp((-dSqrt) * dSqrt2 * d19);
                double d22 = dSqrt * dSqrt2;
                double d23 = (d22 * d18) + d17;
                double d24 = d19 * dSqrt3;
                dCos2 = uVar.f11256p - (((Math.cos(d24) * d18) + (Math.sin(d24) * (d23 / dSqrt3))) * dExp);
                dCos = (((Math.cos(d24) * d18) + ((Math.sin(d24) * d23) / dSqrt3)) * (d22 * dExp)) - (((Math.cos(d24) * d23) - (Math.sin(d24) * (dSqrt3 * d18))) * dExp);
            } else {
                double dExp2 = Math.exp((-dSqrt2) * d19);
                dCos = ((dSqrt2 * dSqrt2 * d19 * d18) + (((d19 * dSqrt2) - 1.0d) * d17)) * dExp2;
                dCos2 = uVar.f11256p - (((((dSqrt2 * d18) + d17) * d19) + d18) * dExp2);
            }
            double d25 = dCos;
            aVar.f11260a = dCos2;
            aVar.f11261b = d25;
            if (uVar.a()) {
                if (uVar.f11249i > 0.0d) {
                    double d26 = uVar.f11256p;
                    uVar.f11255o = d26;
                    aVar.f11260a = d26;
                } else {
                    double d27 = aVar.f11260a;
                    uVar.f11256p = d27;
                    uVar.f11255o = d27;
                }
                aVar.f11261b = 0.0d;
            } else if (uVar.f11253m && uVar.f11249i > 0.0d) {
                double d28 = uVar.f11255o;
                double d29 = uVar.f11256p;
                if ((d28 < d29 && aVar.f11260a > d29) || (d28 > d29 && aVar.f11260a < d29)) {
                    if (uVar.f11249i > 0.0d) {
                        double d210 = uVar.f11256p;
                        uVar.f11255o = d210;
                        aVar.f11260a = d210;
                    } else {
                        double d211 = aVar.f11260a;
                        uVar.f11256p = d211;
                        uVar.f11255o = d211;
                    }
                    aVar.f11261b = 0.0d;
                }
            }
        }
        uVar.f11247g = j12;
        uVar.f11234d = aVar.f11260a;
        uVar.f11235e = aVar.f11261b;
        if (uVar.a()) {
            uVar.f11236f = true;
        }
        g gVar = this.f11232b;
        if (gVar != null) {
            double d32 = this.f11234d;
            double d33 = this.f11235e;
            if (rh.g.f67437a) {
                Locale locale = Locale.getDefault();
                Double dValueOf = Double.valueOf(d32);
                Double dValueOf2 = Double.valueOf(d33);
                Object[] objArr = new Object[2];
                objArr[i12] = dValueOf;
                objArr[1] = dValueOf2;
                String.format(locale, "animation update, [value: %f, velocity: %f]", objArr);
            }
            try {
                JSMath.applySpringValueToScope(gVar.f11131d, d32, d33);
                if (!gVar.q(gVar.f11137j, gVar.f11131d)) {
                    gVar.p("spring", gVar.f11128a, gVar.f11131d);
                }
            } catch (Exception unused) {
            }
        }
        if (this.f11236f) {
            g gVar2 = this.f11233c;
            if (gVar2 != null) {
                double d34 = this.f11234d;
                double d35 = this.f11235e;
                if (rh.g.f67437a) {
                    Locale locale2 = Locale.getDefault();
                    Double dValueOf3 = Double.valueOf(d34);
                    Double dValueOf4 = Double.valueOf(d35);
                    Object[] objArr2 = new Object[2];
                    objArr2[i12] = dValueOf3;
                    objArr2[1] = dValueOf4;
                    String.format(locale2, "animation end, [value: %f, velocity: %f]", objArr2);
                }
                u uVar2 = gVar2.f11177n;
                gVar2.t("end", uVar2.f11234d, uVar2.f11235e, new Object[i12]);
            }
            b.ChoreographerFrameCallbackC0120b choreographerFrameCallbackC0120b = this.f11231a;
            if (choreographerFrameCallbackC0120b != null) {
                choreographerFrameCallbackC0120b.b();
            }
        }
    }
}
