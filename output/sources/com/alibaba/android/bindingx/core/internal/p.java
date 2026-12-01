package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Double f11224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Double f11225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Double f11226d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f11228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f11229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f11230h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f11223a = new r(0.0d, 1.0d);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f11227e = new w(0.0d);

    public p(@Nullable Double d12, @Nullable Double d13, @Nullable Double d14) {
        this.f11224b = null;
        this.f11225c = null;
        this.f11226d = null;
        j jVar = new j();
        jVar.f11189b = 0.0d;
        jVar.f11190c = 0.0d;
        jVar.f11191d = 0.0d;
        this.f11228f = jVar;
        this.f11229g = new r();
        this.f11230h = new r(-Math.sqrt(0.5d), Math.sqrt(0.5d));
        this.f11224b = d12;
        this.f11225c = d13;
        this.f11226d = d14;
    }

    public final r a(double d12, double d13, double d14) {
        Double d15 = this.f11224b;
        double radians = Math.toRadians(d15 != null ? d15.doubleValue() : d14 + 0.0d);
        Double d16 = this.f11225c;
        double radians2 = Math.toRadians(d16 != null ? d16.doubleValue() : d12 + 0.0d);
        Double d17 = this.f11226d;
        double d18 = -Math.toRadians(d17 != null ? d17.doubleValue() : d13 + 0.0d);
        j jVar = this.f11228f;
        jVar.f11189b = radians2;
        jVar.f11190c = radians;
        jVar.f11191d = d18;
        jVar.f11188a = TextUtils.isEmpty("YXZ") ? "XYZ" : "YXZ";
        r rVar = this.f11223a;
        double dCos = Math.cos(jVar.f11189b / 2.0d);
        double dCos2 = Math.cos(jVar.f11190c / 2.0d);
        double dCos3 = Math.cos(jVar.f11191d / 2.0d);
        double dSin = Math.sin(jVar.f11189b / 2.0d);
        double dSin2 = Math.sin(jVar.f11190c / 2.0d);
        double dSin3 = Math.sin(jVar.f11191d / 2.0d);
        String str = jVar.f11188a;
        if ("XYZ".equals(str)) {
            double d19 = dSin * dCos2;
            double d22 = dCos * dSin2;
            rVar.f11237a = (d22 * dSin3) + (d19 * dCos3);
            rVar.f11238b = (d22 * dCos3) - (d19 * dSin3);
            double d23 = dCos * dCos2;
            double d24 = dSin * dSin2;
            rVar.f11239c = (d24 * dCos3) + (d23 * dSin3);
            rVar.f11240d = (d23 * dCos3) - (d24 * dSin3);
        } else if ("YXZ".equals(str)) {
            double d25 = dSin * dCos2;
            double d26 = dCos * dSin2;
            rVar.f11237a = (d26 * dSin3) + (d25 * dCos3);
            rVar.f11238b = (d26 * dCos3) - (d25 * dSin3);
            double d27 = dCos * dCos2;
            double d28 = dSin * dSin2;
            rVar.f11239c = (d27 * dSin3) - (d28 * dCos3);
            rVar.f11240d = (d28 * dSin3) + (d27 * dCos3);
        } else if ("ZXY".equals(str)) {
            double d29 = dSin * dCos2;
            double d32 = dCos * dSin2;
            rVar.f11237a = (d29 * dCos3) - (d32 * dSin3);
            rVar.f11238b = (d29 * dSin3) + (d32 * dCos3);
            double d33 = dCos * dCos2;
            double d34 = dSin * dSin2;
            rVar.f11239c = (d34 * dCos3) + (d33 * dSin3);
            rVar.f11240d = (d33 * dCos3) - (d34 * dSin3);
        } else if ("ZYX".equals(str)) {
            double d35 = dSin * dCos2;
            double d36 = dCos * dSin2;
            rVar.f11237a = (d35 * dCos3) - (d36 * dSin3);
            rVar.f11238b = (d35 * dSin3) + (d36 * dCos3);
            double d37 = dCos * dCos2;
            double d38 = dSin * dSin2;
            rVar.f11239c = (d37 * dSin3) - (d38 * dCos3);
            rVar.f11240d = (d38 * dSin3) + (d37 * dCos3);
        } else if ("YZX".equals(str)) {
            double d39 = dSin * dCos2;
            double d42 = dCos * dSin2;
            rVar.f11237a = (d42 * dSin3) + (d39 * dCos3);
            rVar.f11238b = (d39 * dSin3) + (d42 * dCos3);
            double d43 = dCos * dCos2;
            double d44 = dSin * dSin2;
            rVar.f11239c = (d43 * dSin3) - (d44 * dCos3);
            rVar.f11240d = (d43 * dCos3) - (d44 * dSin3);
        } else if ("XZY".equals(str)) {
            double d45 = dSin * dCos2;
            double d46 = dCos * dSin2;
            rVar.f11237a = (d45 * dCos3) - (d46 * dSin3);
            rVar.f11238b = (d46 * dCos3) - (d45 * dSin3);
            double d47 = dCos * dCos2;
            double d48 = dSin * dSin2;
            rVar.f11239c = (d48 * dCos3) + (d47 * dSin3);
            rVar.f11240d = (d48 * dSin3) + (d47 * dCos3);
        }
        rVar.a(this.f11230h);
        r rVar2 = this.f11229g;
        double dSin4 = Math.sin(-0.0d);
        w wVar = this.f11227e;
        rVar2.f11237a = wVar.f11262a * dSin4;
        rVar2.f11238b = wVar.f11263b * dSin4;
        rVar2.f11239c = wVar.f11264c * dSin4;
        rVar2.f11240d = Math.cos(-0.0d);
        rVar.a(rVar2);
        return rVar;
    }
}
