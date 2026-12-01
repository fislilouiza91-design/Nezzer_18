package to1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f69542a;

    public c(d dVar) {
        this.f69542a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815600975")) {
            iSurgeon.surgeon$dispatch("1815600975", new Object[]{this});
            return;
        }
        d dVar = this.f69542a;
        if (dVar.f69547d.isEmpty()) {
            return;
        }
        for (int size = dVar.f69547d.size() - 1; size >= 0; size--) {
            try {
                ((d.a) dVar.f69547d.get(size)).a();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }
}
