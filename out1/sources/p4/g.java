package p4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15251d;

    public final void f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179136307")) {
            iSurgeon.surgeon$dispatch("179136307", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        this.f15251d = i10;
        if (this.f15247c == null) {
            this.f15247c = new HashMap();
        }
        this.f15247c.put("pageIndex", s4.d.G(i10));
    }
}
