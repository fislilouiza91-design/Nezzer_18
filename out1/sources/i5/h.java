package i5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f13921a;

    public h(n nVar) {
        this.f13921a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-15484282")) {
            iSurgeon.surgeon$dispatch("-15484282", new Object[]{this});
            return;
        }
        n nVar = this.f13921a;
        if (nVar != null) {
            nVar.d("scrolling");
        }
    }
}
