package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Double f9117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Double f9118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Double f9119d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f9121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f9122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f9123h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f9116a = new r(0.0d, 1.0d);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f9120e = new w(0.0d);

    public p(@Nullable Double d10, @Nullable Double d11, @Nullable Double d12) {
        this.f9117b = null;
        this.f9118c = null;
        this.f9119d = null;
        j jVar = new j();
        jVar.f9082b = 0.0d;
        jVar.f9083c = 0.0d;
        jVar.f9084d = 0.0d;
        this.f9121f = jVar;
        this.f9122g = new r();
        this.f9123h = new r(-Math.sqrt(0.5d), Math.sqrt(0.5d));
        this.f9117b = d10;
        this.f9118c = d11;
        this.f9119d = d12;
    }

    public final r a(double d10, double d11, double d12) {
        Double d13 = this.f9117b;
        double radians = Math.toRadians(d13 != null ? d13.doubleValue() : d12 + 0.0d);
        Double d14 = this.f9118c;
        double radians2 = Math.toRadians(d14 != null ? d14.doubleValue() : d10 + 0.0d);
        Double d15 = this.f9119d;
        double d16 = -Math.toRadians(d15 != null ? d15.doubleValue() : d11 + 0.0d);
        j jVar = this.f9121f;
        jVar.f9082b = radians2;
        jVar.f9083c = radians;
        jVar.f9084d = d16;
        jVar.f9081a = TextUtils.isEmpty("YXZ") ? "XYZ" : "YXZ";
        r rVar = this.f9116a;
        double dCos = Math.cos(jVar.f9082b / 2.0d);
        double dCos2 = Math.cos(jVar.f9083c / 2.0d);
        double dCos3 = Math.cos(jVar.f9084d / 2.0d);
        double dSin = Math.sin(jVar.f9082b / 2.0d);
        double dSin2 = Math.sin(jVar.f9083c / 2.0d);
        double dSin3 = Math.sin(jVar.f9084d / 2.0d);
        String str = jVar.f9081a;
        if ("XYZ".equals(str)) {
            double d17 = dSin * dCos2;
            double d18 = dCos * dSin2;
            rVar.f9130a = (d18 * dSin3) + (d17 * dCos3);
            rVar.f9131b = (d18 * dCos3) - (d17 * dSin3);
            double d19 = dCos * dCos2;
            double d20 = dSin * dSin2;
            rVar.f9132c = (d20 * dCos3) + (d19 * dSin3);
            rVar.f9133d = (d19 * dCos3) - (d20 * dSin3);
        } else if ("YXZ".equals(str)) {
            double d21 = dSin * dCos2;
            double d22 = dCos * dSin2;
            rVar.f9130a = (d22 * dSin3) + (d21 * dCos3);
            rVar.f9131b = (d22 * dCos3) - (d21 * dSin3);
            double d23 = dCos * dCos2;
            double d24 = dSin * dSin2;
            rVar.f9132c = (d23 * dSin3) - (d24 * dCos3);
            rVar.f9133d = (d24 * dSin3) + (d23 * dCos3);
        } else if ("ZXY".equals(str)) {
            double d25 = dSin * dCos2;
            double d26 = dCos * dSin2;
            rVar.f9130a = (d25 * dCos3) - (d26 * dSin3);
            rVar.f9131b = (d25 * dSin3) + (d26 * dCos3);
            double d27 = dCos * dCos2;
            double d28 = dSin * dSin2;
            rVar.f9132c = (d28 * dCos3) + (d27 * dSin3);
            rVar.f9133d = (d27 * dCos3) - (d28 * dSin3);
        } else if ("ZYX".equals(str)) {
            double d29 = dSin * dCos2;
            double d30 = dCos * dSin2;
            rVar.f9130a = (d29 * dCos3) - (d30 * dSin3);
            rVar.f9131b = (d29 * dSin3) + (d30 * dCos3);
            double d31 = dCos * dCos2;
            double d32 = dSin * dSin2;
            rVar.f9132c = (d31 * dSin3) - (d32 * dCos3);
            rVar.f9133d = (d32 * dSin3) + (d31 * dCos3);
        } else if ("YZX".equals(str)) {
            double d33 = dSin * dCos2;
            double d34 = dCos * dSin2;
            rVar.f9130a = (d34 * dSin3) + (d33 * dCos3);
            rVar.f9131b = (d33 * dSin3) + (d34 * dCos3);
            double d35 = dCos * dCos2;
            double d36 = dSin * dSin2;
            rVar.f9132c = (d35 * dSin3) - (d36 * dCos3);
            rVar.f9133d = (d35 * dCos3) - (d36 * dSin3);
        } else if ("XZY".equals(str)) {
            double d37 = dSin * dCos2;
            double d38 = dCos * dSin2;
            rVar.f9130a = (d37 * dCos3) - (d38 * dSin3);
            rVar.f9131b = (d38 * dCos3) - (d37 * dSin3);
            double d39 = dCos * dCos2;
            double d40 = dSin * dSin2;
            rVar.f9132c = (d40 * dCos3) + (d39 * dSin3);
            rVar.f9133d = (d40 * dSin3) + (d39 * dCos3);
        }
        rVar.a(this.f9123h);
        r rVar2 = this.f9122g;
        double dSin4 = Math.sin(-0.0d);
        w wVar = this.f9120e;
        rVar2.f9130a = wVar.f9155a * dSin4;
        rVar2.f9131b = wVar.f9156b * dSin4;
        rVar2.f9132c = wVar.f9157c * dSin4;
        rVar2.f9133d = Math.cos(-0.0d);
        rVar.a(rVar2);
        return rVar;
    }
}
