package anetwork.channel.unified;

import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f4437a;

    public i(k kVar) {
        this.f4437a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394733938")) {
            iSurgeon.surgeon$dispatch("394733938", new Object[]{this});
            return;
        }
        if (this.f4437a.f4439a.f4422d.get()) {
            return;
        }
        ALog.e("anet.UnifiedRequestTask", "[submitMultiPathTask]request is in multi path white list.", this.f4437a.f4439a.f4421c, new Object[0]);
        if (this.f4437a.f4439a.f4424f == null || this.f4437a.f4439a.f4424f.a()) {
            return;
        }
        t3.b.f16074f.submit(this.f4437a.f4439a.f4424f);
    }
}
