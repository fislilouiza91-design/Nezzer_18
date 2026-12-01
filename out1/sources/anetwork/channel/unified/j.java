package anetwork.channel.unified;

import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f4438a;

    public j(k kVar) {
        this.f4438a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412720525")) {
            iSurgeon.surgeon$dispatch("-1412720525", new Object[]{this});
            return;
        }
        if (this.f4438a.f4439a.f4422d.get() || this.f4438a.f4439a.f4425g == null || this.f4438a.f4439a.f4425g.a()) {
            return;
        }
        ALog.f("anet.UnifiedRequestTask", "[submitStandbyReqTask]request is ready to exe standbyReqTask", this.f4438a.f4439a.f4421c, new Object[0]);
        g gVar = this.f4438a.f4439a;
        gVar.f4419a.f4338i.allowStandbyReq = 1;
        t3.b.f16074f.submit(gVar.f4425g);
    }
}
