package ql;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import k61.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile e c;
    public h a;
    public SkyConfigManager b;

    public static e b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761323180")) {
            return (e) iSurgeon.surgeon$dispatch("761323180", new Object[0]);
        }
        if (c == null) {
            synchronized (e.class) {
                try {
                    if (c == null) {
                        c = new e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public final em.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-920381198") ? (em.a) iSurgeon.surgeon$dispatch("-920381198", new Object[]{this}) : this.b;
    }

    public final em.b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-128384521") ? (em.b) iSurgeon.surgeon$dispatch("-128384521", new Object[]{this}) : this.a;
    }

    public final void d(SkyConfigManager skyConfigManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611083834")) {
            iSurgeon.surgeon$dispatch("1611083834", new Object[]{this, skyConfigManager});
        } else {
            this.b = skyConfigManager;
        }
    }

    public final void e(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1641522471")) {
            iSurgeon.surgeon$dispatch("1641522471", new Object[]{this, hVar});
        } else {
            this.a = hVar;
        }
    }
}
