package i5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f13946a;

    public m(n nVar) {
        this.f13946a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "381860423")) {
            iSurgeon.surgeon$dispatch("381860423", new Object[]{this});
        } else {
            n nVar = this.f13946a;
            nVar.e(nVar.f13947a);
        }
    }
}
