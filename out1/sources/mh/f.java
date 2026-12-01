package mh;

import com.ut.device.UTDevice;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static f f14752e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f14753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f14754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14756d;

    public static synchronized f a() {
        try {
            if (f14752e == null) {
                f fVar = new f();
                fVar.f14755c = 0;
                fVar.f14756d = -1;
                f14752e = fVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f14752e;
    }

    public static void b() {
        int i10;
        int i11;
        int i12;
        int i13 = 2;
        a aVarB = a.b();
        aVarB.getClass();
        String utdid = UTDevice.getUtdid(fh.c.E.f13359b);
        if (utdid == null || utdid.equals("ffffffffffffffffffffffff")) {
            aVarB.f14736d = 0;
        } else {
            aVarB.f14736d = Math.abs(m.c(utdid)) % 10000;
        }
        ph.e.f("SampleSipListener", "sipRandomNumber", Integer.valueOf(aVarB.f14736d));
        aVarB.c(com.alibaba.analytics.core.config.f.g().f("amdc_sip_sample"));
        try {
            i10 = Integer.parseInt(com.alibaba.analytics.core.config.f.g().f("sip_fail_count"));
        } catch (Exception unused) {
            i10 = 2;
        }
        aVarB.f14737e = i10;
        try {
            i11 = Integer.parseInt(com.alibaba.analytics.core.config.f.g().f("amdc_sip_fail_count"));
        } catch (Exception unused2) {
            i11 = 2;
        }
        aVarB.f14738f = i11;
        try {
            i13 = Integer.parseInt(com.alibaba.analytics.core.config.f.g().f("amdc_sip_fail_count_all"));
        } catch (Exception unused3) {
        }
        aVarB.f14739g = i13;
        try {
            i12 = Integer.parseInt(com.alibaba.analytics.core.config.f.g().f("upload_count"));
        } catch (Exception unused4) {
            i12 = 3;
        }
        aVarB.f14733a = i12;
        com.alibaba.analytics.core.sync.b bVarC = com.alibaba.analytics.core.sync.b.c();
        int i14 = aVarB.f14733a;
        bVarC.getClass();
        if (i14 < 1 || i14 > 10) {
            bVarC.f8977a = 3;
        } else {
            bVarC.f8977a = i14;
        }
        com.alibaba.analytics.core.config.f.g().i("amdc_sip_sample", aVarB);
        com.alibaba.analytics.core.config.f.g().i("sip_fail_count", aVarB);
        com.alibaba.analytics.core.config.f.g().i("amdc_sip_fail_count", aVarB);
        com.alibaba.analytics.core.config.f.g().i("amdc_sip_fail_count_all", aVarB);
        com.alibaba.analytics.core.config.f.g().i("upload_count", aVarB);
    }
}
