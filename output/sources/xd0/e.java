package xd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements d61.b<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // d61.b
    public final void a(d61.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066122324")) {
            iSurgeon.surgeon$dispatch("1066122324", new Object[]{this, aVar});
        }
    }

    @Override // d61.b
    public final void b(d61.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988182367")) {
            iSurgeon.surgeon$dispatch("-988182367", new Object[]{this, aVar});
        } else {
            aVar.isCancelled();
        }
    }
}
