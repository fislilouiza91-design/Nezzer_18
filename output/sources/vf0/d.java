package vf0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.antiseptic.aeabtest.RollbackManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Deprecated
    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951722829")) {
            iSurgeon.surgeon$dispatch("-1951722829", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-373819775")) {
            iSurgeon2.surgeon$dispatch("-373819775", new Object[]{Boolean.FALSE});
        } else {
            RollbackManager.f27401e.c();
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587315941")) {
            iSurgeon.surgeon$dispatch("-1587315941", new Object[0]);
        } else {
            RollbackManager.f27401e.c();
        }
    }
}
