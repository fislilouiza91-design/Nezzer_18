package anet.channel.strategy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Comparator<IPConnStrategy> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.util.Comparator
    public final int compare(IPConnStrategy iPConnStrategy, IPConnStrategy iPConnStrategy2) {
        IPConnStrategy iPConnStrategy3 = iPConnStrategy;
        IPConnStrategy iPConnStrategy4 = iPConnStrategy2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742239353")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1742239353", new Object[]{this, iPConnStrategy3, iPConnStrategy4})).intValue();
        }
        return (s3.b.c(iPConnStrategy4.f4533ip) && s3.b.d(iPConnStrategy3.f4533ip)) ? -1 : 0;
    }
}
