package e5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51917a;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1865887111") ? ((Integer) iSurgeon.surgeon$dispatch("1865887111", new Object[]{this})).intValue() : this.f51917a;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "911291876")) {
            iSurgeon.surgeon$dispatch("911291876", new Object[]{this});
        } else {
            this.f51917a++;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780104644")) {
            iSurgeon.surgeon$dispatch("1780104644", new Object[]{this});
        } else {
            this.f51917a = 0;
        }
    }
}
