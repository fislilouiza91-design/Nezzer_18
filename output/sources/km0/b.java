package km0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.cart.anc.biz.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f57851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f57852b;

    public b(c cVar, p pVar) {
        this.f57852b = cVar;
        this.f57851a = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-339866011")) {
            iSurgeon.surgeon$dispatch("-339866011", new Object[]{this});
        } else {
            this.f57852b.c(this.f57851a);
        }
    }
}
