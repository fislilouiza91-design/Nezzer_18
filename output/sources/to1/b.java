package to1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e.a f69540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f69541b;

    public b(d dVar, e.a aVar) {
        this.f69541b = dVar;
        this.f69540a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135542605")) {
            iSurgeon.surgeon$dispatch("1135542605", new Object[]{this});
            return;
        }
        d dVar = this.f69541b;
        ArrayList arrayList = dVar.f69547d;
        e.a aVar = this.f69540a;
        if (arrayList.contains(aVar)) {
            return;
        }
        dVar.f69547d.add(aVar);
    }
}
