package anet.channel.session;

import android.content.Context;
import anet.channel.SessionCenter;
import anet.channel.o;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.n;
import anet.channel.strategy.p;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l extends TnetSpdySession {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SessionCenter f3949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f3950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f3951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f3952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f3955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f3956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f3957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f3958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f3959k;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "575386769")) {
                iSurgeon.surgeon$dispatch("575386769", new Object[]{this});
                return;
            }
            l lVar = l.this;
            if (l.a(lVar)) {
                lVar.b();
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
            if (InstrumentAPI.support(iSurgeon, "-1232067694")) {
                iSurgeon.surgeon$dispatch("-1232067694", new Object[]{this});
            } else {
                l.a(l.this);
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
            if (InstrumentAPI.support(iSurgeon, "-1671426115")) {
                iSurgeon.surgeon$dispatch("-1671426115", new Object[]{this});
            } else {
                t3.b.g(l.this.f3958j);
            }
        }

        @Override // u3.d.InterfaceC0205d
        public final void forground() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-275749137")) {
                iSurgeon.surgeon$dispatch("-275749137", new Object[]{this});
            }
        }
    }

    public class d implements anet.channel.j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final anet.channel.j f3963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l3.c f3964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final anet.channel.k f3965c;

        public d(anet.channel.j jVar, l3.c cVar, anet.channel.k kVar) {
            this.f3963a = jVar;
            this.f3964b = cVar;
            this.f3965c = kVar;
        }

        @Override // anet.channel.j
        public final void onDataReceive(a3.a aVar, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1417237708")) {
                iSurgeon.surgeon$dispatch("-1417237708", new Object[]{this, aVar, Boolean.valueOf(z10)});
                return;
            }
            anet.channel.j jVar = this.f3963a;
            if (jVar != null) {
                jVar.onDataReceive(aVar, z10);
            }
        }

        @Override // anet.channel.j
        public final void onFinish(int i10, String str, RequestStatistic requestStatistic) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1224148090")) {
                iSurgeon.surgeon$dispatch("1224148090", new Object[]{this, Integer.valueOf(i10), str, requestStatistic});
                return;
            }
            anet.channel.j jVar = this.f3963a;
            if (jVar != null) {
                jVar.onFinish(i10, str, requestStatistic);
            }
            if (i10 == 200) {
                try {
                    SessionRaceManager.j().e(this.f3964b, this.f3965c, requestStatistic);
                } catch (Throwable th2) {
                    ALog.d("awcn.UcbMultiCompositeSession", "calcAndStoreOneRequestScore error", l.this.mSeq, th2, new Object[0]);
                }
            }
        }

        @Override // anet.channel.j
        public final void onResponseCode(int i10, Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1254991034")) {
                iSurgeon.surgeon$dispatch("-1254991034", new Object[]{this, Integer.valueOf(i10), map});
                return;
            }
            anet.channel.j jVar = this.f3963a;
            if (jVar != null) {
                jVar.onResponseCode(i10, map);
            }
        }
    }

    public l(Context context, SessionCenter sessionCenter, e3.a aVar, ArrayList arrayList) {
        super(context, aVar);
        this.f3950b = new ArrayList();
        this.f3953e = false;
        this.f3954f = 0;
        this.f3955g = new HashMap();
        new ConcurrentHashMap();
        new AtomicInteger();
        this.f3956h = Math.sqrt(2.0d);
        this.f3957i = new a();
        this.f3958j = new b();
        c cVar = new c();
        this.f3959k = cVar;
        this.f3949a = sessionCenter;
        this.f3952d = arrayList;
        b();
        u3.d.e(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae A[Catch: all -> 0x008b, TryCatch #0 {all -> 0x008b, blocks: (B:13:0x0042, B:15:0x0048, B:16:0x0050, B:18:0x0056, B:20:0x005e, B:23:0x0069, B:25:0x0071, B:27:0x007f, B:36:0x00a8, B:38:0x00ae, B:40:0x00ba, B:41:0x00c5, B:43:0x00cb, B:45:0x00d3, B:47:0x00dc, B:46:0x00d8, B:48:0x00df, B:54:0x00ed, B:56:0x00f7, B:58:0x00fb, B:63:0x0129, B:65:0x0133, B:67:0x0137), top: B:72:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba A[Catch: all -> 0x008b, TryCatch #0 {all -> 0x008b, blocks: (B:13:0x0042, B:15:0x0048, B:16:0x0050, B:18:0x0056, B:20:0x005e, B:23:0x0069, B:25:0x0071, B:27:0x007f, B:36:0x00a8, B:38:0x00ae, B:40:0x00ba, B:41:0x00c5, B:43:0x00cb, B:45:0x00d3, B:47:0x00dc, B:46:0x00d8, B:48:0x00df, B:54:0x00ed, B:56:0x00f7, B:58:0x00fb, B:63:0x0129, B:65:0x0133, B:67:0x0137), top: B:72:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb A[Catch: all -> 0x008b, TryCatch #0 {all -> 0x008b, blocks: (B:13:0x0042, B:15:0x0048, B:16:0x0050, B:18:0x0056, B:20:0x005e, B:23:0x0069, B:25:0x0071, B:27:0x007f, B:36:0x00a8, B:38:0x00ae, B:40:0x00ba, B:41:0x00c5, B:43:0x00cb, B:45:0x00d3, B:47:0x00dc, B:46:0x00d8, B:48:0x00df, B:54:0x00ed, B:56:0x00f7, B:58:0x00fb, B:63:0x0129, B:65:0x0133, B:67:0x0137), top: B:72:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3 A[Catch: all -> 0x008b, TryCatch #0 {all -> 0x008b, blocks: (B:13:0x0042, B:15:0x0048, B:16:0x0050, B:18:0x0056, B:20:0x005e, B:23:0x0069, B:25:0x0071, B:27:0x007f, B:36:0x00a8, B:38:0x00ae, B:40:0x00ba, B:41:0x00c5, B:43:0x00cb, B:45:0x00d3, B:47:0x00dc, B:46:0x00d8, B:48:0x00df, B:54:0x00ed, B:56:0x00f7, B:58:0x00fb, B:63:0x0129, B:65:0x0133, B:67:0x0137), top: B:72:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8 A[Catch: all -> 0x008b, TryCatch #0 {all -> 0x008b, blocks: (B:13:0x0042, B:15:0x0048, B:16:0x0050, B:18:0x0056, B:20:0x005e, B:23:0x0069, B:25:0x0071, B:27:0x007f, B:36:0x00a8, B:38:0x00ae, B:40:0x00ba, B:41:0x00c5, B:43:0x00cb, B:45:0x00d3, B:47:0x00dc, B:46:0x00d8, B:48:0x00df, B:54:0x00ed, B:56:0x00f7, B:58:0x00fb, B:63:0x0129, B:65:0x0133, B:67:0x0137), top: B:72:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5  */
    public static boolean a(l lVar) {
        TnetSpdySession tnetSpdySession;
        double d10;
        char c10;
        char c11;
        double dH;
        int iM;
        String realHost;
        lVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205764744")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-205764744", new Object[]{lVar})).booleanValue();
        }
        if (!lVar.isAvailable() || lVar.isDeprecated) {
            return false;
        }
        ArrayList<TnetSpdySession> arrayList = lVar.f3950b;
        HashMap map = lVar.f3955g;
        double dH2 = -1.0d;
        if (arrayList != null) {
            try {
                if (arrayList.isEmpty()) {
                    c10 = 5;
                    c11 = 4;
                    tnetSpdySession = null;
                    d10 = -1.0d;
                } else {
                    tnetSpdySession = null;
                    d10 = -1.0d;
                    for (TnetSpdySession tnetSpdySession2 : arrayList) {
                        if (tnetSpdySession2 != null && tnetSpdySession2.isAvailable()) {
                            int iM2 = SessionRaceManager.m(tnetSpdySession2);
                            if (iM2 != 0) {
                                dH = SessionRaceManager.j().h(iM2);
                                if (dH > 0.0d) {
                                    map.put(Integer.valueOf(iM2), Double.valueOf(dH));
                                }
                            } else {
                                dH = -1.0d;
                            }
                            if (dH > d10) {
                                tnetSpdySession = tnetSpdySession2;
                                d10 = dH;
                            }
                        }
                    }
                    c10 = 5;
                    c11 = 4;
                }
                iM = SessionRaceManager.m(lVar);
                if (iM != 0) {
                    dH2 = SessionRaceManager.j().h(iM);
                    if (dH2 > 0.0d) {
                        map.put(Integer.valueOf(iM), Double.valueOf(dH2));
                    }
                }
                if (!map.isEmpty()) {
                    p pVar = (p) n.a();
                    if (tnetSpdySession != null) {
                        realHost = tnetSpdySession.getRealHost();
                    } else {
                        realHost = lVar.getRealHost();
                    }
                    pVar.y(realHost, map);
                }
                if (j.i()) {
                    if (d10 <= 0.0d && dH2 > 0.0d && d10 - dH2 > j.g() && !lVar.f3953e) {
                        String str = lVar.mSeq;
                        Double dValueOf = Double.valueOf(d10);
                        Double dValueOf2 = Double.valueOf(dH2);
                        Object[] objArr = new Object[6];
                        objArr[0] = "secondaryscore";
                        objArr[1] = dValueOf;
                        objArr[2] = "mainScore";
                        objArr[3] = dValueOf2;
                        objArr[c11] = "secondarySession";
                        objArr[c10] = tnetSpdySession;
                        ALog.f("awcn.UcbMultiCompositeSession", "compositeSession 副链接评分更优，切换session.", str, objArr);
                        lVar.f3953e = true;
                        lVar.f3954f++;
                        return true;
                    }
                    if (d10 > 0.0d && dH2 > 0.0d && dH2 - d10 > j.g() && lVar.f3953e) {
                        String str2 = lVar.mSeq;
                        Double dValueOf3 = Double.valueOf(d10);
                        Double dValueOf4 = Double.valueOf(dH2);
                        Object[] objArr2 = new Object[6];
                        objArr2[0] = "secondaryscore";
                        objArr2[1] = dValueOf3;
                        objArr2[2] = "mainScore";
                        objArr2[3] = dValueOf4;
                        objArr2[c11] = "mainSession";
                        objArr2[c10] = lVar;
                        ALog.f("awcn.UcbMultiCompositeSession", "compositeSession 主链接评分更优, 切换session.", str2, objArr2);
                        lVar.f3953e = false;
                        lVar.f3954f++;
                        return true;
                    }
                }
            } catch (Throwable th2) {
                ALog.f("awcn.UcbMultiCompositeSession", "smoothScore计算异常", null, th2);
            }
        } else {
            c10 = 5;
            c11 = 4;
            tnetSpdySession = null;
            d10 = -1.0d;
            iM = SessionRaceManager.m(lVar);
            if (iM != 0) {
                dH2 = SessionRaceManager.j().h(iM);
                if (dH2 > 0.0d) {
                    map.put(Integer.valueOf(iM), Double.valueOf(dH2));
                }
            }
            if (!map.isEmpty()) {
                p pVar2 = (p) n.a();
                if (tnetSpdySession != null) {
                    realHost = tnetSpdySession.getRealHost();
                } else {
                    realHost = lVar.getRealHost();
                }
                pVar2.y(realHost, map);
            }
            if (j.i()) {
                if (d10 <= 0.0d) {
                }
                if (d10 > 0.0d) {
                    String str3 = lVar.mSeq;
                    Double dValueOf5 = Double.valueOf(d10);
                    Double dValueOf6 = Double.valueOf(dH2);
                    Object[] objArr3 = new Object[6];
                    objArr3[0] = "secondaryscore";
                    objArr3[1] = dValueOf5;
                    objArr3[2] = "mainScore";
                    objArr3[3] = dValueOf6;
                    objArr3[c11] = "mainSession";
                    objArr3[c10] = lVar;
                    ALog.f("awcn.UcbMultiCompositeSession", "compositeSession 主链接评分更优, 切换session.", str3, objArr3);
                    lVar.f3953e = false;
                    lVar.f3954f++;
                    return true;
                }
            }
        }
        return true;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463800366")) {
            iSurgeon.surgeon$dispatch("1463800366", new Object[]{this});
        } else {
            t3.b.h(this.f3957i, j.a() * 1000, TimeUnit.MILLISECONDS);
        }
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1510367689")) {
            iSurgeon.surgeon$dispatch("-1510367689", new Object[]{this});
            return;
        }
        ALog.f("awcn.UcbMultiCompositeSession", "CompositeSession close", this.mSeq, "session", this);
        super.close();
        ArrayList<TnetSpdySession> arrayList = this.f3950b;
        if (arrayList != null) {
            for (TnetSpdySession tnetSpdySession : arrayList) {
                if (tnetSpdySession != null) {
                    tnetSpdySession.close();
                }
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1371083522")) {
            iSurgeon2.surgeon$dispatch("1371083522", new Object[]{this});
        } else {
            t3.b.f16069a.remove(this.f3957i);
        }
        u3.d.f16346a.remove(this.f3959k);
    }

    @Override // anet.channel.k
    public final void handleCallbacks(int i10, e3.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624902406")) {
            iSurgeon.surgeon$dispatch("-624902406", new Object[]{this, Integer.valueOf(i10), bVar});
            return;
        }
        super.handleCallbacks(i10, bVar);
        if (i10 == 512) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1257447005")) {
                iSurgeon2.surgeon$dispatch("-1257447005", new Object[]{this});
                return;
            }
            ArrayList<e3.a> arrayList = this.f3952d;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            ArrayList<TnetSpdySession> arrayList2 = this.f3950b;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                for (TnetSpdySession tnetSpdySession : arrayList2) {
                    if (tnetSpdySession != null && !tnetSpdySession.isAvailable()) {
                        tnetSpdySession.close("not_avai_create");
                    }
                }
                arrayList2.clear();
            }
            for (e3.a aVar : arrayList) {
                if (aVar != null) {
                    TnetSpdySession tnetSpdySession2 = new TnetSpdySession(this.mContext, aVar);
                    tnetSpdySession2.initConfig(this.f3949a.config);
                    tnetSpdySession2.initSessionInfo(this.f3951c);
                    tnetSpdySession2.setTnetPublicKey(this.tnetPublicKey);
                    tnetSpdySession2.mSessionStat.xqcConnEnv += "-isContainHttp3=true";
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "203239488")) {
                        iSurgeon3.surgeon$dispatch("203239488", new Object[]{this, tnetSpdySession2});
                    } else {
                        tnetSpdySession2.registerEventcb(4095, new m());
                    }
                    tnetSpdySession2.mSessionStat.policyRaceTag = this.mSessionStat.policyRaceTag;
                    arrayList2.add(tnetSpdySession2);
                    tnetSpdySession2.connect();
                }
            }
        }
    }

    @Override // anet.channel.session.TnetSpdySession
    public final void initSessionInfo(o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1628998341")) {
            iSurgeon.surgeon$dispatch("1628998341", new Object[]{this, oVar});
        } else {
            super.initSessionInfo(oVar);
            this.f3951c = oVar;
        }
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final boolean isAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "573911700") ? ((Boolean) iSurgeon.surgeon$dispatch("573911700", new Object[]{this})).booleanValue() : super.isAvailable();
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final boolean isReuse(anet.channel.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1829362591") ? ((Boolean) iSurgeon.surgeon$dispatch("-1829362591", new Object[]{this, kVar})).booleanValue() : super.isReuse(kVar);
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final boolean isSupportSmoothReconnect() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1713839035") ? ((Boolean) iSurgeon.surgeon$dispatch("1713839035", new Object[]{this})).booleanValue() : super.isSupportSmoothReconnect();
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final l3.a request(l3.c cVar, anet.channel.j jVar) {
        Double d10;
        TnetSpdySession tnetSpdySession;
        Double d11;
        double dDoubleValue;
        String str;
        char c10;
        double d12;
        double dSqrt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "442738141")) {
            return (l3.a) iSurgeon.surgeon$dispatch("442738141", new Object[]{this, cVar, jVar});
        }
        cVar.f14529r.policyRace = 1;
        boolean zL = j.l(cVar.f14513b);
        int i10 = this.f3954f;
        RequestStatistic requestStatistic = cVar.f14529r;
        requestStatistic.sessionSwitchCount = i10;
        ArrayList<TnetSpdySession> arrayList = this.f3950b;
        HashMap map = this.f3955g;
        if (!zL) {
            if (!j.i() || !this.f3953e) {
                requestStatistic.isPrimarySession = 1;
                requestStatistic.isSecondSessionMajor = 0;
                int iM = SessionRaceManager.m(this);
                if (iM != 0 && (d10 = (Double) map.get(Integer.valueOf(iM))) != null && d10.doubleValue() > 0.0d) {
                    requestStatistic.policyScore = d10.doubleValue();
                }
                return super.request(cVar, jVar);
            }
            if (arrayList == null || arrayList.isEmpty()) {
                tnetSpdySession = null;
            } else {
                double d13 = -1.0d;
                tnetSpdySession = null;
                for (TnetSpdySession tnetSpdySession2 : arrayList) {
                    if (tnetSpdySession2 != null && tnetSpdySession2.isAvailable()) {
                        int iM2 = SessionRaceManager.m(tnetSpdySession2);
                        if (iM2 != 0) {
                            Double d14 = (Double) map.get(Integer.valueOf(iM2));
                            if (d14 == null || d14.doubleValue() <= 0.0d) {
                                double dH = SessionRaceManager.j().h(iM2);
                                Double dValueOf = Double.valueOf(dH);
                                if (dH > 0.0d) {
                                    map.put(Integer.valueOf(iM2), dValueOf);
                                }
                                d14 = dValueOf;
                            }
                            dDoubleValue = d14.doubleValue();
                        } else {
                            dDoubleValue = -1.0d;
                        }
                        if (dDoubleValue > d13) {
                            d13 = dDoubleValue;
                            tnetSpdySession = tnetSpdySession2;
                        }
                    }
                }
            }
            if (tnetSpdySession == null || !tnetSpdySession.isAvailable()) {
                requestStatistic.isPrimarySession = 1;
                requestStatistic.isSecondSessionMajor = 0;
                return super.request(cVar, jVar);
            }
            requestStatistic.isSecondSessionMajor = 1;
            requestStatistic.isPrimarySession = 0;
            int iM3 = SessionRaceManager.m(tnetSpdySession);
            if (iM3 != 0 && (d11 = (Double) map.get(Integer.valueOf(iM3))) != null && d11.doubleValue() > 0.0d) {
                requestStatistic.policyScore = d11.doubleValue();
            }
            ALog.f("awcn.UcbMultiCompositeSession", "secondarySession性能更优 请求使用副连接", this.mSeq, "session", tnetSpdySession);
            return tnetSpdySession.request(cVar, jVar);
        }
        requestStatistic.isRatingAPI = 1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this);
        if (arrayList != null && !arrayList.isEmpty()) {
            for (TnetSpdySession tnetSpdySession3 : arrayList) {
                if (tnetSpdySession3 != null && tnetSpdySession3.isAvailable()) {
                    arrayList2.add(tnetSpdySession3);
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("{");
        Iterator it = arrayList2.iterator();
        double d15 = 0.0d;
        while (it.hasNext()) {
            double dL = SessionRaceManager.j().l((anet.channel.k) it.next());
            if (dL > 0.0d) {
                d15 += dL;
            }
        }
        double dMax = Math.max(1.0d, d15);
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        Iterator it2 = arrayList2.iterator();
        double d16 = Double.NEGATIVE_INFINITY;
        anet.channel.k kVar = this;
        while (true) {
            str = "INF";
            if (!it2.hasNext()) {
                break;
            }
            anet.channel.k kVar2 = (anet.channel.k) it2.next();
            ThreadLocalRandom threadLocalRandom = threadLocalRandomCurrent;
            double dF = SessionRaceManager.j().f(kVar2);
            if (dF <= 0.0d) {
                dF = 0.0d;
            }
            double dL2 = SessionRaceManager.j().l(kVar2);
            if (dL2 <= 0.0d) {
                dL2 = 0.0d;
            }
            if (dL2 <= 0.0d) {
                d12 = dMax;
                dSqrt = Double.POSITIVE_INFINITY;
            } else {
                d12 = dMax;
                dSqrt = Math.sqrt((Math.log(d12) * this.f3956h) / dL2) + dF;
            }
            Iterator it3 = it2;
            if (sb2.length() > 1) {
                sb2.append("; ");
            }
            sb2.append("seq=");
            sb2.append(kVar2 != null ? kVar2.mSeq : null);
            sb2.append(",main=");
            sb2.append(kVar2 == this);
            sb2.append(",avg=");
            sb2.append(String.format("%.4f", Double.valueOf(dF)));
            sb2.append(",sel=");
            sb2.append(String.format("%.4f", Double.valueOf(dL2)));
            sb2.append(",total=");
            sb2.append(String.format("%.4f", Double.valueOf(d12)));
            sb2.append(",ucb=");
            sb2.append(Double.isInfinite(dSqrt) ? "INF" : String.format("%.4f", Double.valueOf(dSqrt)));
            if (dSqrt > d16 || (Double.isInfinite(dSqrt) && Double.isInfinite(d16) && threadLocalRandom.nextBoolean())) {
                kVar = kVar2;
                d16 = dSqrt;
            }
            threadLocalRandomCurrent = threadLocalRandom;
            dMax = d12;
            it2 = it3;
        }
        sb2.append("}");
        boolean z10 = kVar == this;
        String str2 = this.mSeq;
        String string = sb2.toString();
        String str3 = kVar != null ? kVar.mSeq : null;
        Boolean boolValueOf = Boolean.valueOf(z10);
        if (Double.isInfinite(d16)) {
            c10 = 1;
        } else {
            c10 = 1;
            str = String.format("%.4f", Double.valueOf(d16));
        }
        Object[] objArr = new Object[8];
        objArr[0] = "scores";
        objArr[c10] = string;
        objArr[2] = "selectedSeq";
        objArr[3] = str3;
        objArr[4] = "selectedIsMain";
        objArr[5] = boolValueOf;
        objArr[6] = "selectedUcb";
        objArr[7] = str;
        ALog.f("awcn.UcbMultiCompositeSession", "UCB select", str2, objArr);
        if (kVar != this) {
            requestStatistic.isPrimarySession = 0;
            int iM4 = SessionRaceManager.m(kVar);
            Double d17 = iM4 != 0 ? (Double) map.get(Integer.valueOf(iM4)) : null;
            if (d17 != null && d17.doubleValue() > 0.0d) {
                requestStatistic.policyScore = d17.doubleValue();
            }
            return kVar.request(cVar, new d(jVar, cVar, kVar));
        }
        requestStatistic.isPrimarySession = 1;
        int iM5 = SessionRaceManager.m(this);
        Double d18 = iM5 != 0 ? (Double) map.get(Integer.valueOf(iM5)) : null;
        if (d18 != null && d18.doubleValue() > 0.0d) {
            requestStatistic.policyScore = d18.doubleValue();
        }
        return super.request(cVar, new d(jVar, cVar, this));
    }

    @Override // anet.channel.k
    public final String toString() {
        TnetSpdySession tnetSpdySession;
        double dDoubleValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "885659889")) {
            return (String) iSurgeon.surgeon$dispatch("885659889", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1017851336")) {
            tnetSpdySession = (TnetSpdySession) iSurgeon2.surgeon$dispatch("-1017851336", new Object[]{this});
        } else {
            ArrayList<TnetSpdySession> arrayList = this.f3950b;
            TnetSpdySession tnetSpdySession2 = null;
            if (arrayList != null && !arrayList.isEmpty()) {
                double d10 = -1.0d;
                for (TnetSpdySession tnetSpdySession3 : arrayList) {
                    if (tnetSpdySession3 != null && tnetSpdySession3.isAvailable()) {
                        int iM = SessionRaceManager.m(tnetSpdySession3);
                        if (iM != 0) {
                            HashMap map = this.f3955g;
                            Double dValueOf = (Double) map.get(Integer.valueOf(iM));
                            if (dValueOf == null || dValueOf.doubleValue() <= 0.0d) {
                                double dH = SessionRaceManager.j().h(iM);
                                dValueOf = Double.valueOf(dH);
                                if (dH > 0.0d) {
                                    map.put(Integer.valueOf(iM), dValueOf);
                                }
                            }
                            dDoubleValue = dValueOf.doubleValue();
                        } else {
                            dDoubleValue = -1.0d;
                        }
                        if (dDoubleValue > d10) {
                            tnetSpdySession2 = tnetSpdySession3;
                            d10 = dDoubleValue;
                        }
                    }
                }
            }
            tnetSpdySession = tnetSpdySession2;
        }
        if (tnetSpdySession == null) {
            return super.toString();
        }
        return super.toString() + " | " + tnetSpdySession.toString();
    }

    @Override // anet.channel.session.TnetSpdySession, anet.channel.k
    public final void close(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416513601")) {
            iSurgeon.surgeon$dispatch("1416513601", new Object[]{this, str});
            return;
        }
        ALog.f("awcn.UcbMultiCompositeSession", android.taobao.windvane.embed.a.c("CompositeSession close, ", str), this.mSeq, "session", this);
        super.close(str);
        ArrayList<TnetSpdySession> arrayList = this.f3950b;
        if (arrayList != null) {
            for (TnetSpdySession tnetSpdySession : arrayList) {
                if (tnetSpdySession != null) {
                    tnetSpdySession.close(str);
                }
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1371083522")) {
            iSurgeon2.surgeon$dispatch("1371083522", new Object[]{this});
        } else {
            t3.b.f16069a.remove(this.f3957i);
        }
        u3.d.f16346a.remove(this.f3959k);
    }
}
