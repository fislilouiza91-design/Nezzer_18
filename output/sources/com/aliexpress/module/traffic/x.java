package com.aliexpress.module.traffic;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile x f38729a;

    public static x d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1092585138")) {
            return (x) iSurgeon.surgeon$dispatch("-1092585138", new Object[0]);
        }
        if (f38729a == null) {
            synchronized (x.class) {
                try {
                    if (f38729a == null) {
                        f38729a = new x();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38729a;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-512098246")) {
            return (String) iSurgeon.surgeon$dispatch("-512098246", new Object[]{this});
        }
        String strN = ib0.a.c().n("traffic_aidl_install_referrer", "");
        return strN == null ? "" : strN;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697564895")) {
            return (String) iSurgeon.surgeon$dispatch("1697564895", new Object[]{this});
        }
        String strN = ib0.a.c().n("traffic_broadcast_install_referrer", "");
        return strN == null ? "" : strN;
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "706092938")) {
            return (String) iSurgeon.surgeon$dispatch("706092938", new Object[]{this});
        }
        String strN = ib0.a.c().n("referrer", "");
        return strN == null ? "" : strN;
    }

    public final void e(String str, IReferrerManager$Source iReferrerManager$Source) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641676912")) {
            iSurgeon.surgeon$dispatch("641676912", new Object[]{this, str, iReferrerManager$Source});
            return;
        }
        if (iReferrerManager$Source == IReferrerManager$Source.AIDL) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1127288237")) {
                iSurgeon2.surgeon$dispatch("1127288237", new Object[]{this, str});
            } else {
                ib0.a.c().A("traffic_aidl_install_referrer", str);
            }
        } else if (iReferrerManager$Source == IReferrerManager$Source.BROADCAST) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1879408462")) {
                iSurgeon3.surgeon$dispatch("1879408462", new Object[]{this, str});
            } else {
                ib0.a.c().A("traffic_broadcast_install_referrer", str);
            }
        }
        ib0.a.c().A("referrer", str);
    }
}
