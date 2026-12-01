package y5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Comparator<w5.c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.util.Comparator
    public final int compare(w5.c cVar, w5.c cVar2) {
        w5.c cVar3 = cVar;
        w5.c cVar4 = cVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "794988731") ? ((Integer) iSurgeon.surgeon$dispatch("794988731", new Object[]{this, cVar3, cVar4})).intValue() : (int) (cVar3.a() - cVar4.a());
    }
}
