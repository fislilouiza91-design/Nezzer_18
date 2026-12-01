package anet.channel.session;

import anet.channel.SessionCenter;
import anet.channel.o;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.n;
import anet.channel.strategy.p;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends TnetSpdySession {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SessionCenter f3903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TnetSpdySession f3904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f3905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e3.a f3906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap f3909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RunnableC0037a f3910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f3911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f3912j;

    /* JADX INFO: renamed from: anet.channel.session.a$a, reason: collision with other inner class name */
    public class RunnableC0037a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public RunnableC0037a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-695555156")) {
                iSurgeon.surgeon$dispatch("-695555156", new Object[]{this});
                return;
            }
            a aVar = a.this;
            if (a.a(aVar)) {
                aVar.b();
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1791957677")) {
                iSurgeon.surgeon$dispatch("1791957677", new Object[]{this});
            } else {
                a.a(a.this);
            }
        }
    }

    public class c implements u3.d.InterfaceC0205d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // u3.d.InterfaceC0205d
        public final void background() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2104292418")) {
                iSurgeon.surgeon$dispatch("2104292418", new Object[]{this});
            } else {
                t3.b.g(a.this.f3911i);
            }
        }

        @Override // u3.d.InterfaceC0205d
        public final void forground() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1262330422")) {
                iSurgeon.surgeon$dispatch("-1262330422", new Object[]{this});
            }
        }
    }

    public class d implements anet.channel.j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final anet.channel.j f3916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l3.c f3917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TnetSpdySession f3918c;

        public d(anet.channel.j jVar, l3.c cVar, TnetSpdySession tnetSpdySession) {
            this.f3916a = jVar;
            this.f3917b = cVar;
            this.f3918c = tnetSpdySession;
        }

        @Override // anet.channel.j
        public final void onDataReceive(a3.a aVar, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1083482097")) {
                iSurgeon.surgeon$dispatch("-1083482097", new Object[]{this, aVar, Boolean.valueOf(z10)});
                return;
            }
            anet.channel.j jVar = this.f3916a;
            if (jVar != null) {
                jVar.onDataReceive(aVar, z10);
            }
        }

        @Override // anet.channel.j
        public final void onFinish(int i10, String str, RequestStatistic requestStatistic) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-234171627")) {
                iSurgeon.surgeon$dispatch("-234171627", new Object[]{this, Integer.valueOf(i10), str, requestStatistic});
                return;
            }
            anet.channel.j jVar = this.f3916a;
            if (jVar != null) {
                jVar.onFinish(i10, str, requestStatistic);
            }
            if (i10 == 200) {
                try {
                    SessionRaceManager.j().e(this.f3917b, this.f3918c, requestStatistic);
                } catch (Throwable th2) {
                    ALog.d("awcn.CompositeSession", "calcAndStoreOneRequestScore error", a.this.mSeq, th2, new Object[0]);
                }
            }
        }

        @Override // anet.channel.j
        public final void onResponseCode(int i10, Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "835902305")) {
                iSurgeon.surgeon$dispatch("835902305", new Object[]{this, Integer.valueOf(i10), map});
                return;
            }
            anet.channel.j jVar = this.f3916a;
            if (jVar != null) {
                jVar.onResponseCode(i10, map);
            }
        }
    }

    public static boolean a(a aVar) {
        char c10;
        double dH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "53663485")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("53663485", new Object[]{aVar})).booleanValue();
        }
        if (!aVar.isAvailable() || aVar.isDeprecated) {
            return false;
        }
        TnetSpdySession tnetSpdySession = aVar.f3904b;
        if (tnetSpdySession != null && tnetSpdySession.isAvailable()) {
            try {
                int iM = SessionRaceManager.m(aVar.f3904b);
                HashMap map = aVar.f3909g;
                double dH2 = -1.0d;
                if (iM != 0) {
                    c10 = 5;
                    dH = SessionRaceManager.j().h(iM);
                    if (dH > 0.0d) {
                        map.put(Integer.valueOf(iM), Double.valueOf(dH));
                    }
                } else {
                    c10 = 5;
                    dH = -1.0d;
                }
                int iM2 = SessionRaceManager.m(aVar);
                if (iM2 != 0) {
                    dH2 = SessionRaceManager.j().h(iM2);
                    if (dH2 > 0.0d) {
                        map.put(Integer.valueOf(iM2), Double.valueOf(dH2));
                    }
                }
                if (!map.isEmpty()) {
                    ((p) n.a()).y(aVar.f3904b.getRealHost(), map);
                }
                if (j.i()) {
                    if (dH > 0.0d && dH2 > 0.0d && dH - dH2 > j.g() && !aVar.f3907e) {
                        String str = aVar.mSeq;
                        Double dValueOf = Double.valueOf(dH);
                        Double dValueOf2 = Double.valueOf(dH2);
                        TnetSpdySession tnetSpdySession2 = aVar.f3904b;
                        Object[] objArr = new Object[6];
                        objArr[0] = "secondaryscore";
                        objArr[1] = dValueOf;
                        objArr[2] = "mainScore";
                        objArr[3] = dValueOf2;
                        objArr[4] = "secondarySession";
                        objArr[c10] = tnetSpdySession2;
                        ALog.f("awcn.CompositeSession", "compositeSession 副链接评分更优，切换session.", str, objArr);
                        aVar.f3907e = true;
                        aVar.f3908f++;
                        return true;
                    }
                    if (dH > 0.0d && dH2 > 0.0d && dH2 - dH > j.g() && aVar.f3907e) {
                        String str2 = aVar.mSeq;
                        Double dValueOf3 = Double.valueOf(dH);
                        Double dValueOf4 = Double.valueOf(dH2);
                        Object[] objArr2 = new Object[6];
                        objArr2[0] = "secondaryscore";
                        objArr2[1] = dValueOf3;
                        objArr2[2] = "mainScore";
                        objArr2[3] = dValueOf4;
                        objArr2[4] = "mainSession";
                        objArr2[c10] = aVar;
                        ALog.f("awcn.CompositeSession", "compositeSession 主链接评分更优, 切换session.", str2, objArr2);
                        aVar.f3907e = false;
                        aVar.f3908f++;
                        return true;
                    }
                }
            } catch (Throwable th2) {
                ALog.f("awcn.CompositeSession", "smoothScore计算异常", null, th2);
            }
        }
        return true;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1723228595")) {
            iSurgeon.surgeon$dispatch("1723228595", new Object[]{this});
        } else {
            t3.b.h(this.f3910h, j.a() * 1000, TimeUnit.MILLISECONDS);
        }
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513657682")) {
            iSurgeon.surgeon$dispatch("1513657682", new Object[]{this});
            return;
        }
        ALog.f("awcn.CompositeSession", "CompositeSession close", this.mSeq, "session", this);
        super.close();
        TnetSpdySession tnetSpdySession = this.f3904b;
        if (tnetSpdySession != null) {
            tnetSpdySession.close();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-283115811")) {
            iSurgeon2.surgeon$dispatch("-283115811", new Object[]{this});
        } else {
            t3.b.f16069a.remove(this.f3910h);
        }
        u3.d.f16346a.remove(this.f3912j);
    }

    @Override // anet.channel.k
    public final void handleCallbacks(int i10, e3.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1842837035")) {
            iSurgeon.surgeon$dispatch("-1842837035", new Object[]{this, Integer.valueOf(i10), bVar});
            return;
        }
        super.handleCallbacks(i10, bVar);
        if (i10 == 512) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "722757630")) {
                iSurgeon2.surgeon$dispatch("722757630", new Object[]{this});
                return;
            }
            e3.a aVar = this.f3906d;
            if (aVar != null) {
                TnetSpdySession tnetSpdySession = this.f3904b;
                if (tnetSpdySession == null || !tnetSpdySession.isAvailable()) {
                    TnetSpdySession tnetSpdySession2 = this.f3904b;
                    if (tnetSpdySession2 != null) {
                        tnetSpdySession2.close("not_avai_create");
                    }
                    TnetSpdySession tnetSpdySession3 = new TnetSpdySession(this.mContext, aVar);
                    this.f3904b = tnetSpdySession3;
                    tnetSpdySession3.initConfig(this.f3903a.config);
                    this.f3904b.initSessionInfo(this.f3905c);
                    this.f3904b.setTnetPublicKey(this.tnetPublicKey);
                    this.f3904b.mSessionStat.xqcConnEnv += "-isContainHttp3=true";
                    TnetSpdySession tnetSpdySession4 = this.f3904b;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1118171163")) {
                        iSurgeon3.surgeon$dispatch("1118171163", new Object[]{this, tnetSpdySession4});
                    } else {
                        tnetSpdySession4.registerEventcb(4095, new anet.channel.session.b());
                    }
                    TnetSpdySession tnetSpdySession5 = this.f3904b;
                    tnetSpdySession5.mSessionStat.policyRaceTag = this.mSessionStat.policyRaceTag;
                    tnetSpdySession5.connect();
                }
            }
        }
    }

    @Override // anet.channel.session.TnetSpdySession
    public final void initSessionInfo(o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310412896")) {
            iSurgeon.surgeon$dispatch("1310412896", new Object[]{this, oVar});
        } else {
            super.initSessionInfo(oVar);
            this.f3905c = oVar;
        }
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final boolean isAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-412669585") ? ((Boolean) iSurgeon.surgeon$dispatch("-412669585", new Object[]{this})).booleanValue() : super.isAvailable();
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final boolean isReuse(anet.channel.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2023242364") ? ((Boolean) iSurgeon.surgeon$dispatch("2023242364", new Object[]{this, kVar})).booleanValue() : super.isReuse(kVar);
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final boolean isSupportSmoothReconnect() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1324326720") ? ((Boolean) iSurgeon.surgeon$dispatch("-1324326720", new Object[]{this})).booleanValue() : super.isSupportSmoothReconnect();
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final l3.a request(l3.c cVar, anet.channel.j jVar) {
        Double d10;
        TnetSpdySession tnetSpdySession;
        Double d11;
        TnetSpdySession tnetSpdySession2;
        Double d12;
        Double d13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1752734728")) {
            return (l3.a) iSurgeon.surgeon$dispatch("-1752734728", new Object[]{this, cVar, jVar});
        }
        cVar.f14529r.policyRace = 1;
        boolean zL = j.l(cVar.f14513b);
        int i10 = this.f3908f;
        RequestStatistic requestStatistic = cVar.f14529r;
        requestStatistic.sessionSwitchCount = i10;
        HashMap map = this.f3909g;
        if (zL && (tnetSpdySession2 = this.f3904b) != null && tnetSpdySession2.isAvailable()) {
            requestStatistic.isRatingAPI = 1;
            if (new Random().nextInt(100) >= j.f()) {
                requestStatistic.isPrimarySession = 1;
                int iM = SessionRaceManager.m(this);
                if (iM != 0 && (d12 = (Double) map.get(Integer.valueOf(iM))) != null && d12.doubleValue() > 0.0d) {
                    requestStatistic.policyScore = d12.doubleValue();
                }
                return super.request(cVar, new d(jVar, cVar, this));
            }
            requestStatistic.isPrimarySession = 0;
            int iM2 = SessionRaceManager.m(this.f3904b);
            if (iM2 != 0 && (d13 = (Double) map.get(Integer.valueOf(iM2))) != null && d13.doubleValue() > 0.0d) {
                requestStatistic.policyScore = d13.doubleValue();
            }
            TnetSpdySession tnetSpdySession3 = this.f3904b;
            return tnetSpdySession3.request(cVar, new d(jVar, cVar, tnetSpdySession3));
        }
        if (!j.i() || !this.f3907e || (tnetSpdySession = this.f3904b) == null || !tnetSpdySession.isAvailable()) {
            requestStatistic.isPrimarySession = 1;
            requestStatistic.isSecondSessionMajor = 0;
            int iM3 = SessionRaceManager.m(this);
            if (iM3 != 0 && (d10 = (Double) map.get(Integer.valueOf(iM3))) != null && d10.doubleValue() > 0.0d) {
                requestStatistic.policyScore = d10.doubleValue();
            }
            return super.request(cVar, jVar);
        }
        requestStatistic.isSecondSessionMajor = 1;
        requestStatistic.isPrimarySession = 0;
        int iM4 = SessionRaceManager.m(this.f3904b);
        if (iM4 != 0 && (d11 = (Double) map.get(Integer.valueOf(iM4))) != null && d11.doubleValue() > 0.0d) {
            requestStatistic.policyScore = d11.doubleValue();
        }
        ALog.f("awcn.CompositeSession", "secondarySession性能更优 请求使用副连接", this.mSeq, "session", this.f3904b);
        return this.f3904b.request(cVar, jVar);
    }

    @Override // anet.channel.k
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1191801996")) {
            return (String) iSurgeon.surgeon$dispatch("1191801996", new Object[]{this});
        }
        if (this.f3904b == null) {
            return super.toString();
        }
        return super.toString() + " | " + this.f3904b.toString();
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final void close(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898249060")) {
            iSurgeon.surgeon$dispatch("-898249060", new Object[]{this, str});
            return;
        }
        ALog.f("awcn.CompositeSession", android.taobao.windvane.embed.a.c("CompositeSession close, ", str), this.mSeq, "session", this);
        super.close(str);
        TnetSpdySession tnetSpdySession = this.f3904b;
        if (tnetSpdySession != null) {
            tnetSpdySession.close(str);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-283115811")) {
            iSurgeon2.surgeon$dispatch("-283115811", new Object[]{this});
        } else {
            t3.b.f16069a.remove(this.f3910h);
        }
        u3.d.f16346a.remove(this.f3912j);
    }
}
