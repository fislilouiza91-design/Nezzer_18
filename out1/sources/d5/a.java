package d5;

import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f12768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f12769b;

    public a(b bVar, c cVar) {
        this.f12769b = bVar;
        this.f12768a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967015991")) {
            iSurgeon.surgeon$dispatch("1967015991", new Object[]{this});
            return;
        }
        b bVar = this.f12769b;
        g gVar = bVar.f12770a;
        if (gVar != null) {
            c cVar = this.f12768a;
            gVar.onNotificationListener(cVar);
            try {
                ArrayList arrayList = bVar.f12777h;
                if (arrayList == null || arrayList.size() <= 0) {
                    return;
                }
                for (int i10 = 0; i10 < bVar.f12777h.size(); i10++) {
                    ((g) bVar.f12777h.get(i10)).onNotificationListener(cVar);
                }
            } catch (Throwable th2) {
                n4.a.b(th2);
                AHEAppMonitor.k("AEHybridX", null, "Signal", "Signal_Exception", 110002, n4.a.a(th2));
            }
        }
    }
}
