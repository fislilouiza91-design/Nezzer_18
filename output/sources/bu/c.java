package bu;

import com.alibaba.analytics.core.logbuilder.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-979905433")) {
            return ((Long) iSurgeon.surgeon$dispatch("-979905433", new Object[0])).longValue();
        }
        return System.currentTimeMillis() + g.f11081c.f11082a;
    }
}
