package hb0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;
    public long b = 0;
    public long c = 0;
    public long d = 0;

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1222543618") ? ((Long) iSurgeon.surgeon$dispatch("-1222543618", new Object[]{this})).longValue() : this.b + this.c + this.d;
    }
}
