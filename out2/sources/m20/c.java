package m20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static long a;
    public static final c b = new c();

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1913228465") ? ((Long) iSurgeon.surgeon$dispatch("-1913228465", new Object[]{this})).longValue() : a;
    }

    public final void b(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730243029")) {
            iSurgeon.surgeon$dispatch("1730243029", new Object[]{this, Long.valueOf(j)});
        } else {
            a = j;
        }
    }
}
