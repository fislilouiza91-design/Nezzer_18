package hb0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f54532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f54533b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f54534c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f54535d = 0;

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1222543618") ? ((Long) iSurgeon.surgeon$dispatch("-1222543618", new Object[]{this})).longValue() : this.f54533b + this.f54534c + this.f54535d;
    }
}
