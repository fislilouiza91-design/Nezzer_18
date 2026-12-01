package s4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p4.c f15775a;

    public final p4.c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1026183809") ? (p4.c) iSurgeon.surgeon$dispatch("1026183809", new Object[]{this}) : this.f15775a;
    }

    public final void b(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865646765")) {
            iSurgeon.surgeon$dispatch("-865646765", new Object[]{this, cVar});
        } else {
            this.f15775a = cVar;
        }
    }
}
