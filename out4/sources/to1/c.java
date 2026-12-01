package to1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815600975")) {
            iSurgeon.surgeon$dispatch("1815600975", new Object[]{this});
            return;
        }
        d dVar = this.a;
        if (dVar.d.isEmpty()) {
            return;
        }
        for (int size = dVar.d.size() - 1; size >= 0; size--) {
            try {
                ((d.a) dVar.d.get(size)).a();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
