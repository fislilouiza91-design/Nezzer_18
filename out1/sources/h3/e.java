package h3;

import anet.channel.k;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements d, Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f13645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f13646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f13647c;

    @Override // h3.d
    public final void reSchedule() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10147607")) {
            iSurgeon.surgeon$dispatch("10147607", new Object[]{this});
        } else {
            this.f13647c = System.currentTimeMillis() + 45000;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272701118")) {
            iSurgeon.surgeon$dispatch("1272701118", new Object[]{this});
            return;
        }
        if (this.f13646b) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.f13647c - 1000) {
            t3.b.h(this, this.f13647c - jCurrentTimeMillis, TimeUnit.MILLISECONDS);
            return;
        }
        k kVar = this.f13645a;
        ALog.e("awcn.IdleSessionChecker", "close idle session.", kVar.mSeq, "host", kVar.getRealHost(), "isDeprecated", Boolean.valueOf(this.f13645a.isDeprecated));
        this.f13645a.close(false, "idle close");
    }

    @Override // h3.d
    public final void start(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1622390879")) {
            iSurgeon.surgeon$dispatch("1622390879", new Object[]{this, kVar});
            return;
        }
        this.f13645a = kVar;
        this.f13647c = System.currentTimeMillis() + 45000;
        t3.b.h(this, 45000L, TimeUnit.MILLISECONDS);
    }

    @Override // h3.d
    public final void stop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660969727")) {
            iSurgeon.surgeon$dispatch("1660969727", new Object[]{this});
        } else {
            this.f13646b = true;
        }
    }
}
