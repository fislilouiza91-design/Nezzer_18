package n3;

import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f14823a;

    public a(String str) {
        this.f14823a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-642099140")) {
            iSurgeon.surgeon$dispatch("-642099140", new Object[]{this});
            return;
        }
        try {
            b.c(this.f14823a);
        } catch (Exception e10) {
            ALog.d("awcn.OkHttpConnector", "[preBuildConnection]error", null, e10, new Object[0]);
        }
    }
}
