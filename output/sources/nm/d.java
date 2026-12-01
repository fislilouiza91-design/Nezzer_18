package nm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f63150b;

    public d(int i12, String str) {
        this.f63149a = i12;
        this.f63150b = str;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "131978942") ? ((Integer) iSurgeon.surgeon$dispatch("131978942", new Object[]{this})).intValue() : this.f63149a;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "601822511") ? (String) iSurgeon.surgeon$dispatch("601822511", new Object[]{this}) : this.f63150b;
    }
}
