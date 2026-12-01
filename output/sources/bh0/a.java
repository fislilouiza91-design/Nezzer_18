package bh0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f5920a;

    public final long a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316567093")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1316567093", new Object[]{this, Integer.valueOf(i12)})).longValue();
        }
        long[] jArr = this.f5920a;
        if (i12 < jArr.length) {
            return jArr[i12];
        }
        return 0L;
    }

    public final void b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1208237246")) {
            iSurgeon.surgeon$dispatch("1208237246", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        long[] jArr = this.f5920a;
        if (i12 < jArr.length) {
            jArr[i12] = System.currentTimeMillis();
        }
    }
}
