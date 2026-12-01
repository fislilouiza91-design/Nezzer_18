package p4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65491d;

    public final void f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179136307")) {
            iSurgeon.surgeon$dispatch("179136307", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f65491d = i12;
        if (this.f65487c == null) {
            this.f65487c = new HashMap();
        }
        this.f65487c.put("pageIndex", s4.d.G(i12));
    }
}
