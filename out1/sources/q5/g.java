package q5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15415a;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1469114442") ? ((Integer) iSurgeon.surgeon$dispatch("1469114442", new Object[]{this})).intValue() : this.f15415a;
    }

    public final void b(String str, int i10, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-455797561")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-455797561", new Object[]{this, str, Integer.valueOf(i10), bVar})).getClass();
        } else {
            bVar.j(i10);
            this.f15415a = bVar.c();
        }
    }
}
