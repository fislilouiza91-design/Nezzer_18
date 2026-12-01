package o61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.credentials.c f64051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f64052b;

    public q(s sVar, androidx.credentials.c cVar) {
        this.f64052b = sVar;
        this.f64051a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1481406397")) {
            iSurgeon.surgeon$dispatch("1481406397", new Object[]{this});
        } else {
            this.f64052b.f64055a.b(this.f64051a);
        }
    }
}
