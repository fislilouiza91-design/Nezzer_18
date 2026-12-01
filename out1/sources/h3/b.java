package h3;

import anet.channel.entity.ConnType;
import anet.channel.g;
import anet.channel.k;
import anet.channel.statist.H3PreHotStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.n;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements d, Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f13640e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f13641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile long f13642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f13643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f13644d;

    public static final class a implements anet.channel.strategy.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // anet.channel.strategy.e
        public final boolean a(anet.channel.strategy.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "365514197")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("365514197", new Object[]{this, dVar})).booleanValue();
            }
            String str = dVar.getProtocol().protocol;
            return "http3".equals(str) || "http3plain".equals(str) || "http3_1rtt".equals(str);
        }
    }

    public final void a(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1738086238")) {
            iSurgeon.surgeon$dispatch("-1738086238", new Object[]{this, Long.valueOf(j10)});
            return;
        }
        try {
            this.f13642b = System.currentTimeMillis() + j10;
            t3.b.h(this, j10 + 50, TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            ALog.d("awcn.DefaultHeartbeatImpl", "Submit heartbeat task failed.", this.f13641a.mSeq, e10, new Object[0]);
        }
    }

    @Override // h3.d
    public final void reSchedule() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1974516528")) {
            iSurgeon.surgeon$dispatch("-1974516528", new Object[]{this});
        } else {
            this.f13642b = System.currentTimeMillis() + this.f13644d;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076999973")) {
            iSurgeon.surgeon$dispatch("2076999973", new Object[]{this});
            return;
        }
        if (this.f13643c) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.f13642b - 1000) {
            a(this.f13642b - jCurrentTimeMillis);
            return;
        }
        if (anet.channel.b.c0() && (kVar = this.f13641a) != null && kVar.isDeprecated) {
            ALog.e("awcn.DefaultHeartbeatImpl", "close session is deprecated", kVar.mSeq, "session", kVar);
            this.f13641a.close(false, "deprecated");
            return;
        }
        if (g.m()) {
            k kVar2 = this.f13641a;
            ALog.e("awcn.DefaultHeartbeatImpl", "close session in background", kVar2.mSeq, "session", kVar2);
            this.f13641a.close(false, "background close");
            return;
        }
        if ((anet.channel.b.l0() || u3.a.f16332m.booleanValue()) && !this.f13641a.isStandby) {
            boolean z10 = NetworkStatusHelper.f3968a;
            if (!anet.channel.status.b.f3981j) {
                k kVar3 = this.f13641a;
                ALog.f("awcn.DefaultHeartbeatImpl", "heartbeat and isH3HeartbeatOpt=true", kVar3.mSeq, "session", kVar3);
                ConnType connType = this.f13641a.getConnType();
                boolean zQ0 = anet.channel.b.q0();
                boolean zE = k3.a.e();
                if (connType != null && !connType.b() && zQ0 && zE && !n.a().e(this.f13641a.getRealHost(), f13640e).isEmpty()) {
                    k kVar4 = this.f13641a;
                    ALog.e("awcn.DefaultHeartbeatImpl", "close session for not h3 session but has h3 strategy", kVar4.mSeq, "session", kVar4);
                    this.f13641a.close(false, "h2_session background close");
                    H3PreHotStat h3PreHotStat = new H3PreHotStat();
                    h3PreHotStat.host = this.f13641a.getRealHost();
                    h3PreHotStat.preHotType = "stop_h2_heartbeat";
                    y2.a.f17057a.commitStat(h3PreHotStat);
                    return;
                }
            }
        }
        k kVar5 = this.f13641a;
        ALog.f("awcn.DefaultHeartbeatImpl", "heartbeat ping", kVar5.mSeq, "session", kVar5);
        this.f13641a.ping(true);
        a(this.f13644d);
    }

    @Override // h3.d
    public final void start(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "540234694")) {
            iSurgeon.surgeon$dispatch("540234694", new Object[]{this, kVar});
            return;
        }
        this.f13641a = kVar;
        long heartbeat = kVar.getConnStrategy().getHeartbeat();
        this.f13644d = heartbeat;
        if (heartbeat <= 0) {
            this.f13644d = 45000L;
        }
        ALog.f("awcn.DefaultHeartbeatImpl", "heartbeat start", kVar.mSeq, "session", kVar, "interval", Long.valueOf(this.f13644d));
        a(this.f13644d);
    }

    @Override // h3.d
    public final void stop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824430456")) {
            iSurgeon.surgeon$dispatch("824430456", new Object[]{this});
            return;
        }
        k kVar = this.f13641a;
        if (kVar == null) {
            return;
        }
        ALog.f("awcn.DefaultHeartbeatImpl", "heartbeat stop", kVar.mSeq, "session", kVar, "host", kVar.getRealHost());
        this.f13643c = true;
    }
}
