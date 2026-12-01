package y5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w5.c f17092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f17094c;

    public c(e eVar, w5.c cVar, String str) {
        this.f17094c = eVar;
        this.f17092a = cVar;
        this.f17093b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271795156")) {
            iSurgeon.surgeon$dispatch("1271795156", new Object[]{this});
        } else {
            this.f17094c.a(this.f17093b, this.f17092a);
        }
    }
}
