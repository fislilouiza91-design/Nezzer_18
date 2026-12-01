package jr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f57163a = new ArrayList();

    public final synchronized void a(com.aliexpress.module.imsdk.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1174105018")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1174105018", new Object[]{this, fVar})).getClass();
        } else {
            this.f57163a.add(fVar);
        }
    }

    public final List<e> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2137450771") ? (List) iSurgeon.surgeon$dispatch("-2137450771", new Object[]{this}) : this.f57163a;
    }
}
