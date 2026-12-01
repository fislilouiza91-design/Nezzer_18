package anet.channel;

import android.content.Context;
import anet.channel.entity.ConnType;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.SessionStatistic;
import anet.channel.statist.StandbySessionStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile ConcurrentHashMap f4208o = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f4210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SessionCenter f4211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f4212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f4213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TnetSpdySession f4214f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ScheduledFuture f4216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Future f4217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile ScheduledFuture f4218j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public StandbySessionStat f4221m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f4215g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f4219k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f4220l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedList f4222n = new LinkedList();

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4223a;

        public a(String str) {
            this.f4223a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1499739968")) {
                iSurgeon.surgeon$dispatch("-1499739968", new Object[]{this});
                return;
            }
            w wVar = w.this;
            if (wVar.f4220l.get()) {
                ALog.e("awcn.StandbySessionInstance", "Connecting timeout!!! reset status!", this.f4223a, new Object[0]);
                TnetSpdySession tnetSpdySession = wVar.f4214f;
                if (tnetSpdySession != null) {
                    tnetSpdySession.tryNextWhenFail = false;
                    tnetSpdySession.close("Connecting timeout");
                }
                wVar.j(false);
                wVar.f4221m.finishStandby(0);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f4225a;

        public b(k kVar) {
            this.f4225a = kVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-832608300")) {
                iSurgeon.surgeon$dispatch("-832608300", new Object[]{this});
                return;
            }
            w wVar = w.this;
            TnetSpdySession tnetSpdySession = wVar.f4214f;
            if (tnetSpdySession == null || !tnetSpdySession.equals(this.f4225a)) {
                ALog.f("awcn.StandbySessionInstance", "standby session change", null, new Object[0]);
                return;
            }
            if (wVar.f4212d.b(wVar.f4210b, wVar.f4214f)) {
                ALog.e("awcn.StandbySessionInstance", "standby session is already in session poll", null, "host", wVar.f4209a, "connectingStandbySession", wVar.f4214f);
                return;
            }
            if (!wVar.f4214f.isAvailable() || wVar.f4214f.isDeprecated) {
                ALog.f("awcn.StandbySessionInstance", "standby session is isDeprecated", null, "host", wVar.f4209a, "isAvailable", Boolean.valueOf(wVar.f4214f.isAvailable()), "isDeprecated", Boolean.valueOf(wVar.f4214f.isDeprecated));
                return;
            }
            k kVarE = wVar.f4212d.e(wVar.f4210b);
            if (kVarE == null || !kVarE.isAvailable() || kVarE.isDeprecated) {
                ALog.f("awcn.StandbySessionInstance", "60s mainSession check finish, no main session, add standby", wVar.f4214f.mSeq, new Object[0]);
                wVar.k(kVarE, wVar.f4214f);
                return;
            }
            ALog.f("awcn.StandbySessionInstance", "60s mainSession check finish, use main session", wVar.f4214f.mSeq, "mainSession", kVarE);
            if (wVar.f4212d.b(wVar.f4210b, wVar.f4214f)) {
                wVar.f4212d.i(wVar.f4210b, wVar.f4214f);
            }
            wVar.f4214f.close(false, "main_session_ready_close_standby");
            wVar.f4221m.finishStandby(2);
        }
    }

    public class c implements e3.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f4227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e3.a f4228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4229c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f4230d = new AtomicBoolean(false);

        public c(ArrayList arrayList, e3.a aVar) {
            this.f4227a = arrayList;
            this.f4228b = aVar;
        }

        @Override // e3.c
        public final void onEvent(k kVar, int i10, e3.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1464438944")) {
                iSurgeon.surgeon$dispatch("1464438944", new Object[]{this, kVar, Integer.valueOf(i10), bVar});
                return;
            }
            w wVar = w.this;
            TnetSpdySession tnetSpdySession = wVar.f4214f;
            if (tnetSpdySession == null || !tnetSpdySession.equals(kVar)) {
                return;
            }
            int i11 = bVar == null ? 0 : bVar.f13022a;
            AtomicBoolean atomicBoolean = this.f4230d;
            if (i10 == 2) {
                ALog.f("awcn.StandbySessionInstance", null, kVar.mSeq, "StandbySession", kVar, "EventType", Integer.valueOf(i10), "Event", bVar);
                atomicBoolean.set(false);
                wVar.f4215g.set(false);
                if (wVar.f4212d.b(wVar.f4210b, kVar)) {
                    wVar.f4212d.i(wVar.f4210b, kVar);
                    return;
                }
                return;
            }
            e3.a aVar = this.f4228b;
            if (i10 == 128) {
                ALog.f("awcn.StandbySessionInstance", null, kVar.mSeq, "StandbySession", kVar, "EventType", Integer.valueOf(i10), "Event", bVar);
                if (atomicBoolean.compareAndSet(true, false)) {
                    wVar.f4215g.set(true);
                    w.b(wVar, kVar, aVar);
                    return;
                }
                return;
            }
            if (i10 != 256) {
                if (i10 == 512) {
                    ALog.f("awcn.StandbySessionInstance", null, kVar.mSeq, "StandbySession", kVar, "EventType", Integer.valueOf(i10), "Event", bVar);
                    atomicBoolean.set(true);
                    kVar.ping(true, 3000);
                    return;
                } else {
                    if (i10 != 2048) {
                        return;
                    }
                    if (atomicBoolean.compareAndSet(true, false)) {
                        kVar.close(false, "standbyPingTimeout");
                    }
                }
            }
            ALog.f("awcn.StandbySessionInstance", null, kVar.mSeq, "StandbySession", kVar, "EventType", Integer.valueOf(i10), "Event", bVar);
            atomicBoolean.set(false);
            wVar.f4215g.set(false);
            if (wVar.f4212d.b(wVar.f4210b, kVar)) {
                wVar.f4212d.i(wVar.f4210b, kVar);
            }
            if (this.f4229c) {
                return;
            }
            this.f4229c = true;
            if (wVar.f4220l.get()) {
                if (kVar.tryNextWhenFail && NetworkStatusHelper.d()) {
                    ArrayList arrayList = this.f4227a;
                    if (!arrayList.isEmpty()) {
                        ALog.f("awcn.StandbySessionInstance", "use next connInfo to create session", aVar.f13018c, "host", wVar.f4209a);
                        if (aVar.f13019d == aVar.f13020e && (i11 == -2003 || i11 == -2410)) {
                            ListIterator listIterator = arrayList.listIterator();
                            while (listIterator.hasNext()) {
                                if (kVar.getIp().equals(((e3.a) listIterator.next()).f13016a.getIp())) {
                                    listIterator.remove();
                                }
                            }
                        }
                        if (arrayList.isEmpty()) {
                            wVar.f();
                            wVar.f4221m.finishStandby(0);
                            return;
                        } else {
                            e3.a aVar2 = (e3.a) arrayList.remove(0);
                            wVar.f4221m.retryCount++;
                            wVar.e(g.d(), aVar2, arrayList, aVar2.f13018c);
                            return;
                        }
                    }
                }
                wVar.f();
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f4232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<e3.a> f4233b;

        public d(k kVar, List<e3.a> list) {
            this.f4232a = kVar;
            this.f4233b = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-808243436")) {
                iSurgeon.surgeon$dispatch("-808243436", new Object[]{this});
                return;
            }
            w wVar = w.this;
            k kVarE = wVar.f4212d.e(wVar.f4210b);
            if (kVarE != null && kVarE.isAvailable() && !kVarE.isDeprecated) {
                ALog.f("awcn.StandbySessionInstance", "sessionTimeoutTask run, main session is ready", null, "mainSession", kVarE);
                return;
            }
            Boolean boolValueOf = Boolean.valueOf(wVar.f4220l.get());
            Future future = wVar.f4217i;
            ALog.f("awcn.StandbySessionInstance", "sessionTimeoutTask run", null, "mConnecting", boolValueOf, "hasRunningCreateFuture", Boolean.valueOf((future == null || future.isDone()) ? false : true));
            Future future2 = wVar.f4217i;
            if ((future2 == null || future2.isDone()) && !wVar.f4220l.get()) {
                StandbySessionStat standbySessionStat = new StandbySessionStat(wVar.f4209a);
                wVar.f4221m = standbySessionStat;
                standbySessionStat.reasonType = 1;
                k kVar = this.f4232a;
                if (kVar != null) {
                    SessionStatistic sessionStatistic = kVar.mSessionStat;
                    standbySessionStat.errorIp = sessionStatistic.ip;
                    standbySessionStat.errorProtocol = sessionStatistic.conntype;
                }
                standbySessionStat.standbyCreateTime = System.currentTimeMillis();
                wVar.f4217i = t3.b.f16069a.submit(wVar.new e(kVar, this.f4233b));
            }
        }
    }

    public class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f4235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<e3.a> f4236b;

        public e(k kVar, List<e3.a> list) {
            this.f4235a = kVar;
            this.f4236b = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2145897856")) {
                iSurgeon.surgeon$dispatch("-2145897856", new Object[]{this});
                return;
            }
            w wVar = w.this;
            ALog.f("awcn.StandbySessionInstance", "standbyCreateTask run, triggerStandbySession", null, "mConnecting", Boolean.valueOf(wVar.f4220l.get()));
            if (wVar.f4220l.get()) {
                return;
            }
            w.a(wVar, this.f4235a, this.f4236b);
        }
    }

    public w(v vVar) {
        this.f4210b = vVar;
        String strQ = vVar.q();
        this.f4209a = strQ;
        SessionCenter sessionCenterR = vVar.r();
        this.f4211c = sessionCenterR;
        this.f4213e = sessionCenterR.attributeManager.b(strQ);
        this.f4212d = sessionCenterR.sessionPool;
        this.f4221m = new StandbySessionStat(strQ);
    }

    public static void a(w wVar, k kVar, List list) {
        wVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208734377")) {
            iSurgeon.surgeon$dispatch("208734377", new Object[]{wVar, kVar, list});
            return;
        }
        boolean z10 = NetworkStatusHelper.f3968a;
        ArrayList arrayListA = anet.channel.status.b.f3981j ? u3.f.a(kVar, list, 3) : u3.f.a(kVar, list, 2);
        if (arrayListA == null || arrayListA.size() <= 0) {
            return;
        }
        e3.a aVar = (e3.a) arrayListA.remove(0);
        wVar.j(true);
        wVar.f4218j = t3.b.f16069a.schedule(wVar.new a(aVar.f13018c), 45L, TimeUnit.SECONDS);
        wVar.e(g.d(), aVar, arrayListA, aVar.f13018c);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a A[Catch: all -> 0x0030, Exception -> 0x0033, Merged into TryCatch #0 {all -> 0x0030, Exception -> 0x0033, blocks: (B:6:0x001f, B:8:0x0027, B:17:0x003a, B:19:0x0055, B:21:0x005c, B:23:0x0062, B:25:0x006c, B:26:0x0094, B:15:0x0036, B:27:0x00ad, B:30:0x00c1), top: B:35:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0055 A[Catch: all -> 0x0030, Exception -> 0x0033, Merged into TryCatch #0 {all -> 0x0030, Exception -> 0x0033, blocks: (B:6:0x001f, B:8:0x0027, B:17:0x003a, B:19:0x0055, B:21:0x005c, B:23:0x0062, B:25:0x006c, B:26:0x0094, B:15:0x0036, B:27:0x00ad, B:30:0x00c1), top: B:35:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0094 A[Catch: all -> 0x0030, Exception -> 0x0033, Merged into TryCatch #0 {all -> 0x0030, Exception -> 0x0033, blocks: (B:6:0x001f, B:8:0x0027, B:17:0x003a, B:19:0x0055, B:21:0x005c, B:23:0x0062, B:25:0x006c, B:26:0x0094, B:15:0x0036, B:27:0x00ad, B:30:0x00c1), top: B:35:0x0010 }] */
    public static void b(w wVar, k kVar, e3.a aVar) {
        wVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        try {
            if (InstrumentAPI.support(iSurgeon, "331127424")) {
                iSurgeon.surgeon$dispatch("331127424", new Object[]{wVar, kVar, aVar});
                return;
            }
            if (wVar.f4219k.compareAndSet(false, true) && wVar.f4220l.get()) {
                ALog.f("awcn.StandbySessionInstance", "standby session connect and ping Success", kVar.mSeq, "session", kVar);
                if (wVar.f4212d.e(wVar.f4210b) == null) {
                    ALog.f("awcn.StandbySessionInstance", "has main session, submit 60s mainSession check ", kVar.mSeq, new Object[0]);
                    t3.b.h(wVar.new b(kVar), anet.channel.b.p(), TimeUnit.SECONDS);
                } else if (wVar.k(null, kVar) != null) {
                    wVar.f4210b.f4177g.mSessionStat.isReported = false;
                    wVar.f4210b.f4177g.close(false, "standby_session_ready");
                    wVar.f4210b.k();
                    ALog.e("awcn.StandbySessionInstance", "standby session is success, cancel connectingSession!", null, "host", wVar.f4209a);
                }
            } else if (kVar.isCreated) {
                ALog.f("awcn.StandbySessionInstance", "standby session connect and ping Success", kVar.mSeq, "session", kVar);
                if (wVar.f4212d.e(wVar.f4210b) == null) {
                    ALog.f("awcn.StandbySessionInstance", "has main session, submit 60s mainSession check ", kVar.mSeq, new Object[0]);
                    t3.b.h(wVar.new b(kVar), anet.channel.b.p(), TimeUnit.SECONDS);
                } else if (wVar.k(null, kVar) != null && wVar.f4210b.f4177g != null && !wVar.f4210b.f4177g.isAvailable()) {
                    wVar.f4210b.f4177g.mSessionStat.isReported = false;
                    wVar.f4210b.f4177g.close(false, "standby_session_ready");
                    wVar.f4210b.k();
                    ALog.e("awcn.StandbySessionInstance", "standby session is success, cancel connectingSession!", null, "host", wVar.f4209a);
                }
            } else {
                ALog.e("awcn.StandbySessionInstance", "standby session connect already finish", kVar.mSeq, new Object[0]);
                kVar.close(false, "standby_session_already_finish");
            }
        } catch (Exception e10) {
            ALog.d("awcn.StandbySessionInstance", "[onSuccess] exception", aVar.f13018c, e10, new Object[0]);
        } finally {
            wVar.f();
        }
    }

    public static w h(v vVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917957127")) {
            return (w) iSurgeon.surgeon$dispatch("917957127", new Object[]{vVar});
        }
        if (!f4208o.containsKey(vVar)) {
            synchronized (w.class) {
                try {
                    if (!f4208o.containsKey(vVar)) {
                        f4208o.put(vVar, new w(vVar));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return (w) f4208o.get(vVar);
    }

    public final synchronized void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2125740263")) {
            iSurgeon.surgeon$dispatch("-2125740263", new Object[]{this});
            return;
        }
        ScheduledFuture scheduledFuture = this.f4216h;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            ALog.f("awcn.StandbySessionInstance", "main session finish, cancel session timeout check task", null, new Object[0]);
            this.f4216h.cancel(true);
            this.f4216h = null;
        }
    }

    public final synchronized k d(k kVar, List<e3.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212019339")) {
            return (k) iSurgeon.surgeon$dispatch("-1212019339", new Object[]{this, kVar, list});
        }
        ALog.f("awcn.StandbySessionInstance", "checkSessionTimeoutFromSession", null, new Object[0]);
        if (!(kVar instanceof TnetSpdySession)) {
            return null;
        }
        ScheduledFuture scheduledFuture = this.f4216h;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            ALog.f("awcn.StandbySessionInstance", "sessionTimeoutCheckFuture is running", null, new Object[0]);
            return null;
        }
        Future future = this.f4217i;
        if ((future != null && !future.isDone()) || this.f4220l.get()) {
            ALog.f("awcn.StandbySessionInstance", "standbyCreateFuture is running", null, new Object[0]);
            return null;
        }
        int i10 = i();
        if (i10 >= anet.channel.b.n()) {
            ALog.f("awcn.StandbySessionInstance", "checkSessionTimeoutFromSession standbyAddCnt over", null, "standbyAddCnt", Integer.valueOf(i10));
            return null;
        }
        k kVarK = k(kVar, this.f4214f);
        if (kVarK != null) {
            return kVarK;
        }
        int iQ = anet.channel.b.q();
        this.f4216h = t3.b.f16069a.schedule(new d(kVar, list), iQ, TimeUnit.SECONDS);
        ALog.f("awcn.StandbySessionInstance", "standbyTimeoutCheckTask start", null, "delay", Integer.valueOf(iQ));
        return null;
    }

    public final void e(Context context, e3.a aVar, ArrayList arrayList, String str) {
        String str2 = this.f4209a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-504936249")) {
            iSurgeon.surgeon$dispatch("-504936249", new Object[]{this, context, aVar, arrayList, str});
            return;
        }
        ConnType connTypeA = aVar.a();
        if (context == null || connTypeA.c()) {
            return;
        }
        TnetSpdySession tnetSpdySession = new TnetSpdySession(context, aVar);
        SessionCenter sessionCenter = this.f4211c;
        tnetSpdySession.initConfig(sessionCenter.config);
        tnetSpdySession.initSessionInfo(this.f4213e);
        tnetSpdySession.setTnetPublicKey(sessionCenter.attributeManager.a(str2));
        this.f4214f = tnetSpdySession;
        tnetSpdySession.isStandby = true;
        this.f4221m.standbyIp = aVar.b();
        StandbySessionStat standbySessionStat = this.f4221m;
        anet.channel.strategy.d dVar = aVar.f13016a;
        standbySessionStat.standbyProtocol = dVar.getProtocol().toString();
        this.f4221m.standbyIpSourceType = dVar.getIpSource();
        this.f4214f.mSessionStat.isCommitted = true;
        ALog.e("awcn.StandbySessionInstance", "create standby connection...", str, "Host", str2, "Type", aVar.a(), "IP", aVar.b(), "Port", Integer.valueOf(aVar.c()), "heartbeat", Integer.valueOf(dVar != null ? dVar.getHeartbeat() : 45000), "session", this.f4214f);
        this.f4214f.registerEventcb(4095, new c(arrayList, aVar));
        TnetSpdySession tnetSpdySession2 = this.f4214f;
        tnetSpdySession2.mSessionStat.isStandby = true;
        tnetSpdySession2.connect();
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1119184310")) {
            iSurgeon.surgeon$dispatch("1119184310", new Object[]{this});
        } else {
            j(false);
        }
    }

    public final synchronized k g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271805537")) {
            return (k) iSurgeon.surgeon$dispatch("-1271805537", new Object[]{this, str});
        }
        Future future = this.f4217i;
        if ((future != null && !future.isDone()) || this.f4220l.get()) {
            ALog.f("awcn.StandbySessionInstance", "create standby from req standbyCreateFuture is running", str, new Object[0]);
            return null;
        }
        int i10 = i();
        if (i10 >= anet.channel.b.n()) {
            ALog.f("awcn.StandbySessionInstance", "getAndCreateStandbyFromReq standbyAddCnt over", str, "standbyAddCnt", Integer.valueOf(i10));
            return null;
        }
        k kVarE = this.f4212d.e(this.f4210b);
        if (kVarE == null) {
            ALog.f("awcn.StandbySessionInstance", "getAndCreateStandbyFromReq currSession is null", str, new Object[0]);
            return null;
        }
        ALog.f("awcn.StandbySessionInstance", "getAndCreateStandbyFromReq", null, "currSession", kVarE);
        if (!(kVarE instanceof TnetSpdySession)) {
            return null;
        }
        k kVarK = k(kVarE, this.f4214f);
        if (kVarK != null) {
            return kVarK;
        }
        TnetSpdySession tnetSpdySession = this.f4214f;
        if (tnetSpdySession != null && tnetSpdySession.isAvailable() && !this.f4214f.isDeprecated && this.f4215g.get() && !this.f4214f.equals(kVarE)) {
            ALog.f("awcn.StandbySessionInstance", "has ready standby,but use main session now", str, "currSession", kVarE);
            return null;
        }
        List listM = kVarE.isStandby ? this.f4210b.m(this.f4211c.seqNum, this.f4210b.l(1, e3.d.f13024a, u3.o.a(this.f4211c.seqNum))) : kVarE.getConnInfos();
        ALog.f("awcn.StandbySessionInstance", "getAndCreateStandbyFromReq no ready standbySession, run StandbyCreateTask", str, "connInfoList", listM);
        StandbySessionStat standbySessionStat = new StandbySessionStat(this.f4209a);
        this.f4221m = standbySessionStat;
        standbySessionStat.reasonType = 2;
        SessionStatistic sessionStatistic = kVarE.mSessionStat;
        standbySessionStat.errorIp = sessionStatistic.ip;
        standbySessionStat.errorProtocol = sessionStatistic.conntype;
        standbySessionStat.standbyCreateTime = System.currentTimeMillis();
        this.f4217i = t3.b.f16069a.submit(new e(kVarE, listM));
        return null;
    }

    public final int i() {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821276757")) {
            return ((Integer) iSurgeon.surgeon$dispatch("821276757", new Object[]{this})).intValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList linkedList = this.f4222n;
        if (!linkedList.isEmpty()) {
            for (int size = linkedList.size() - 1; size >= 0 && jCurrentTimeMillis - ((Long) linkedList.get(size)).longValue() < FelinCountDownView.HOURS_MILL; size--) {
                i10++;
            }
        }
        return i10;
    }

    public final void j(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973460115")) {
            iSurgeon.surgeon$dispatch("-973460115", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f4220l.set(z10);
        if (z10) {
            return;
        }
        if (this.f4218j != null) {
            this.f4218j.cancel(true);
            this.f4218j = null;
        }
        this.f4219k.set(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    public final k k(k kVar, k kVar2) {
        boolean z10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-117961338")) {
            return (k) iSurgeon.surgeon$dispatch("-117961338", new Object[]{this, kVar, kVar2});
        }
        if (kVar == null || !(kVar instanceof TnetSpdySession)) {
            z10 = false;
        } else {
            long lastReceiveDataTime = ((TnetSpdySession) kVar).getLastReceiveDataTime();
            long j10 = kVar.mSessionStat.createTime;
            long jO = anet.channel.b.o() * 1000;
            if (System.currentTimeMillis() - j10 < jO || System.currentTimeMillis() - lastReceiveDataTime < jO) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (kVar2 == null || !kVar2.isAvailable() || kVar2.isDeprecated || !this.f4215g.get() || kVar2.equals(kVar)) {
            return null;
        }
        q qVar = this.f4212d;
        v vVar = this.f4210b;
        if (qVar.b(vVar, kVar2)) {
            return null;
        }
        ALog.e("awcn.StandbySessionInstance", "connectingStandbySession is ready", kVar2.mSeq, "mainSessionReceiveData", Boolean.valueOf(z10), "standbySession", kVar2, "mainSession", kVar);
        if (z10) {
            return null;
        }
        qVar.a(vVar, kVar2);
        kVar2.mSessionStat.isCommitted = false;
        if (kVar != null) {
            kVar.isDeprecated = true;
        }
        this.f4222n.add(Long.valueOf(System.currentTimeMillis()));
        this.f4221m.finishStandby(1);
        return kVar2;
    }
}
