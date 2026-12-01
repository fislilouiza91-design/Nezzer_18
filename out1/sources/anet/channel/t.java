package anet.channel;

import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t implements e3.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f4162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f4163b;

    public t(v vVar, k kVar) {
        this.f4163b = vVar;
        this.f4162a = kVar;
    }

    @Override // e3.c
    public final void onEvent(k kVar, int i10, e3.b bVar) {
        int i11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183575079")) {
            iSurgeon.surgeon$dispatch("-1183575079", new Object[]{this, kVar, Integer.valueOf(i10), bVar});
            return;
        }
        ALog.c("awcn.SessionRequest", "Receive session event", null, "eventType", Integer.valueOf(i10));
        anet.channel.strategy.b bVar2 = new anet.channel.strategy.b();
        if (i10 == 512) {
            bVar2.f4029a = true;
        }
        o oVar = this.f4163b.f4176f;
        if (oVar != null) {
            bVar2.f4030b = oVar.f3863c;
        }
        boolean z10 = kVar.mSessionStat.isReported;
        k kVar2 = this.f4162a;
        if (!z10) {
            ALog.e("awcn.SessionRequest", "isReported is false!,we will not report to StrategyCenter", kVar2.mSeq, new Object[0]);
            return;
        }
        if (bVar2.f4029a || bVar == null || !(((i11 = bVar.f13022a) == -2002 || b.w0(i11)) && b.U())) {
            anet.channel.strategy.n.a().n(kVar2.getRealHost(), kVar2.getConnStrategy(), bVar2);
        } else {
            ALog.f("awcn.SessionRequest", "in errorcode list, not notify conn event", kVar2.mSeq, "errorCode", Integer.valueOf(i11));
        }
    }
}
