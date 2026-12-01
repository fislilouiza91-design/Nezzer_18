package xd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ i b;

    public h(i iVar, boolean z) {
        this.b = iVar;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1920811995")) {
            iSurgeon.surgeon$dispatch("-1920811995", new Object[]{this});
            return;
        }
        i iVar = this.b;
        if (iVar.e.get() != null) {
            iVar.e.get().s0(this.a);
        }
    }
}
