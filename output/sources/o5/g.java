package o5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f63954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f63955c;

    public g(int i12, Runnable runnable) {
        this.f63953a = i12;
        this.f63954b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1973658004")) {
            iSurgeon.surgeon$dispatch("1973658004", new Object[]{this});
        } else {
            this.f63954b.run();
        }
    }
}
