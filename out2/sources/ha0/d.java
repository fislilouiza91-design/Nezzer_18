package ha0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public b a;

    @Override // ha0.c
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286505114")) {
            iSurgeon.surgeon$dispatch("-286505114", new Object[]{this});
        } else {
            k.j().n(this.a);
        }
    }
}
