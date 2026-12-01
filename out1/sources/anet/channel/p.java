package anet.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p implements Comparator<k> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.util.Comparator
    public final int compare(k kVar, k kVar2) {
        k kVar3 = kVar;
        k kVar4 = kVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608276166")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1608276166", new Object[]{this, kVar3, kVar4})).intValue();
        }
        if (kVar3.getConnType() == null || kVar4.getConnType() == null || kVar3.getConnType().equals(kVar4.getConnType()) || !(kVar3.getConnType().b() || kVar4.getConnType().b())) {
            return 0;
        }
        return kVar3.getConnType().b() ? -1 : 1;
    }
}
