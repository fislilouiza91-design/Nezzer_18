package ha0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
    }

    public static g a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-970169708") ? (g) iSurgeon.surgeon$dispatch("-970169708", new Object[0]) : k.j();
    }

    public abstract c b(ka0.d dVar);
}
