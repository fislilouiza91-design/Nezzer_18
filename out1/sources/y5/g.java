package y5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements Comparator<w5.c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.util.Comparator
    public final int compare(w5.c cVar, w5.c cVar2) {
        w5.c cVar3 = cVar;
        w5.c cVar4 = cVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1103846295") ? ((Integer) iSurgeon.surgeon$dispatch("1103846295", new Object[]{this, cVar3, cVar4})).intValue() : cVar3.b() - cVar4.b();
    }
}
