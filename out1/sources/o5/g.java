package o5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f15031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15032c;

    public g(int i10, Runnable runnable) {
        this.f15030a = i10;
        this.f15031b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1973658004")) {
            iSurgeon.surgeon$dispatch("1973658004", new Object[]{this});
        } else {
            this.f15031b.run();
        }
    }
}
