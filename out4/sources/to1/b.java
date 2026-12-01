package to1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ e.a a;
    public final /* synthetic */ d b;

    public b(d dVar, e.a aVar) {
        this.b = dVar;
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135542605")) {
            iSurgeon.surgeon$dispatch("1135542605", new Object[]{this});
            return;
        }
        d dVar = this.b;
        ArrayList arrayList = dVar.d;
        e.a aVar = this.a;
        if (arrayList.contains(aVar)) {
            return;
        }
        dVar.d.add(aVar);
    }
}
