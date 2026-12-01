package m20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f61607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f61608b = new c();

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1913228465") ? ((Long) iSurgeon.surgeon$dispatch("-1913228465", new Object[]{this})).longValue() : f61607a;
    }

    public final void b(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730243029")) {
            iSurgeon.surgeon$dispatch("1730243029", new Object[]{this, Long.valueOf(j12)});
        } else {
            f61607a = j12;
        }
    }
}
