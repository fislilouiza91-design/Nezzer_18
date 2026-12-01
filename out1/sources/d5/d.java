package d5;

import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f12781a;

    public d(e eVar) {
        this.f12781a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f12781a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1022987697")) {
            iSurgeon.surgeon$dispatch("1022987697", new Object[]{this});
            return;
        }
        try {
            e.a(eVar);
            e.b(eVar);
            e.c(eVar);
        } catch (Throwable th2) {
            if (eVar.f12786e < eVar.f12785d) {
                h hVar = new h("AHE");
                h.a aVar = new h.a("Signal", "Signal_Exception", 110001);
                aVar.f5163e = n4.a.a(th2);
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
                eVar.f12786e++;
            }
        }
    }
}
