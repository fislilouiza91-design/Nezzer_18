package af;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a implements ef1.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ef1.c
    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-880657279")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-880657279", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            boolean z12 = obj instanceof a;
            tf1.c cVar = tf1.c.f69168b;
            if (z12) {
                ((a) obj).getClass();
                return true;
            }
            if (obj == null || cVar != obj) {
                return false;
            }
        }
        return true;
    }

    @Override // ef1.c
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1125035464") ? ((Integer) iSurgeon.surgeon$dispatch("-1125035464", new Object[]{this})).intValue() : tf1.c.f69168b.hashCode();
    }
}
