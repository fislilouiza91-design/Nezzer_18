package anet.channel.session;

import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements e3.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // e3.c
    public final void onEvent(anet.channel.k kVar, int i10, e3.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922468583")) {
            iSurgeon.surgeon$dispatch("1922468583", new Object[]{this, kVar, Integer.valueOf(i10), bVar});
            return;
        }
        if (i10 == 2) {
            ALog.c("awcn.CompositeSession", null, kVar.mSeq, "Session", kVar, "EventType", Integer.valueOf(i10), "Event", bVar);
        } else if (i10 == 256) {
            ALog.c("awcn.CompositeSession", null, kVar.mSeq, "Session", kVar, "EventType", Integer.valueOf(i10), "Event", bVar);
        } else {
            if (i10 != 512) {
                return;
            }
            ALog.c("awcn.CompositeSession", null, kVar.mSeq, "Session", kVar, "EventType", Integer.valueOf(i10), "Event", bVar);
        }
    }
}
