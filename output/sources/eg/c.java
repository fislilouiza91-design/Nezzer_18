package eg;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements d61.b<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // d61.b
    public final void a(d61.a<Object> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459749300")) {
            iSurgeon.surgeon$dispatch("-459749300", new Object[]{this, aVar});
        }
    }

    @Override // d61.b
    public final void b(d61.a<Object> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "348069289")) {
            iSurgeon.surgeon$dispatch("348069289", new Object[]{this, aVar});
        }
    }
}
