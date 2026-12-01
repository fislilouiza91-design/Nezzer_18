package wf0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.antiseptic.utabtest.CountryABTestWrapper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Deprecated
    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633074355")) {
            iSurgeon.surgeon$dispatch("633074355", new Object[0]);
        } else {
            CountryABTestWrapper.f27404b.b();
        }
    }
}
