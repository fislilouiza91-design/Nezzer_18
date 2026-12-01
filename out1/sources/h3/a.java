package h3;

import anet.channel.k;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements d, Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f13638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f13639b;

    @Override // h3.d
    public final void reSchedule() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "264059111")) {
            iSurgeon.surgeon$dispatch("264059111", new Object[]{this});
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1572399342")) {
            iSurgeon.surgeon$dispatch("1572399342", new Object[]{this});
        } else {
            if (this.f13639b) {
                return;
            }
            k kVar = this.f13638a;
            ALog.f("awcn.DefaultBgAccsHeartbeatImpl", "heartbeat ping", kVar.mSeq, "session", kVar);
            this.f13638a.ping(true);
            t3.b.h(this, 45000L, TimeUnit.MILLISECONDS);
        }
    }

    @Override // h3.d
    public final void start(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923218063")) {
            iSurgeon.surgeon$dispatch("923218063", new Object[]{this, kVar});
        } else {
            this.f13638a = kVar;
            run();
        }
    }

    @Override // h3.d
    public final void stop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933287217")) {
            iSurgeon.surgeon$dispatch("-1933287217", new Object[]{this});
        } else {
            this.f13639b = true;
        }
    }
}
