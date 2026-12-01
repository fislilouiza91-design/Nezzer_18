package y5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w5.c f73783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f73784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f73785c;

    public d(e eVar, w5.c cVar, String str) {
        this.f73785c = eVar;
        this.f73783a = cVar;
        this.f73784b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-535659307")) {
            iSurgeon.surgeon$dispatch("-535659307", new Object[]{this});
        } else {
            this.f73785c.c(this.f73784b, this.f73783a);
        }
    }
}
