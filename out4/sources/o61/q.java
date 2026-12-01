package o61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ androidx.credentials.c a;
    public final /* synthetic */ s b;

    public q(s sVar, androidx.credentials.c cVar) {
        this.b = sVar;
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1481406397")) {
            iSurgeon.surgeon$dispatch("1481406397", new Object[]{this});
        } else {
            this.b.a.b(this.a);
        }
    }
}
