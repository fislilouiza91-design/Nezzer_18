package y5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w5.c f17095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f17097c;

    public d(e eVar, w5.c cVar, String str) {
        this.f17097c = eVar;
        this.f17095a = cVar;
        this.f17096b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-535659307")) {
            iSurgeon.surgeon$dispatch("-535659307", new Object[]{this});
        } else {
            this.f17097c.c(this.f17096b, this.f17095a);
        }
    }
}
